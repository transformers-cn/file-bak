package jp.co.gesc.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.SvfSingleService;
import jp.co.gesc.base.util.ConvertUtility;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringEdit;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SvfPropertyUtil;
import jp.co.gesc.second.dao.EigyoshoDao;
import jp.co.gesc.second.service.A010Service;
import jp.co.gesc.second.service.A011Service;
import jp.co.gesc.second.service.CodeMeishoHenkanService;
import jp.co.gesc.second.service.ShiharaiMeisaiPdfOutputService;
import jp.co.gesc.second.service.ShiharaiMeisaiSummaryService;
import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.valueobject.A010VO;
import jp.co.gesc.second.valueobject.A011VO;
import jp.co.gesc.second.valueobject.EigyoshoVO;
import jp.co.gesc.second.valueobject.MeisaiSummaryVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: ShiharaiMeisaiPdfServiceImpl.java (PDFで明細を出力)
*　　　　 
* Created: 2008/08/10
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision: 
* $Author: 
*-----------------------------------------------------------
*　Version      When             Who            Why
*-----------------------------------------------------------
*　    1.0       2008/08/10  		Will    　	新規作成
*　    1.1       2008/09/17  	Zheng Chengkun	修正
*	   2.0		 2010/4/8		JiangYun		契約番号変換、制度設定を外す
*	   3.0		 2013/7/4		SunJiaYang		S0130002 本店集計
*-----------------------------------------------------------
**/
public class ShiharaiMeisaiPdfServiceImpl implements
		ShiharaiMeisaiPdfOutputService {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(this.getClass());

	private SvfSingleService svfService;

	private EigyoshoDao eigyoshoDao;

	private A010Service a010Service;

	private A011Service a011Service;

	private ShiharaiMeisaiSummaryService summaryService;
	
	private CodeMeishoHenkanService codeMeishoHenkanService;
	/**
	 * <p>１つのお取扱店明細を出力、PDFファイルを作成</p>
	 * 
	 * @param pdfPath					作成したPDFファイルのディレクトリ
	 * @param userID					ログインユーザID
	 * @param a009ShiharaiHeader		お支払先ヘッダの情報
	 * @param a010ShiharaiHeader		お取扱店ヘッダの情報
	 * @param a010ShiharaiMeisaiList	出力したいお取扱店の明細行の情報
	 * 
	 * @return 出力するＰＤＦファイルのパス(すべで、選択したのお取扱店の明細情報がありませんの場合,return "")		
	 */
	public String createOneMeisaiPdfFile(String pdfPath, String userID,
			A009VO a009ShiharaiHeader, A010VO a010ShiharaiHeader,
			List a010ShiharaiMeisaiList) {
		logger.debug("Start : createPdfFile()");
		
		//ＳＶＦの初期化
		svfService.initialize(userID);
		
		//svf.propertiesから、SVFのフォーム名を取得します
		String svfFormName = SvfPropertyUtil.getInstance().getPropertyString(SystemConstant.SVF_SHIHARAIMEISAI_FORM_NAME_KEY);
		
		//出力PDFファイルをSVFに設定します
		svfService.VrSetSpoolFileName2(pdfPath, userID, SystemConstant.SVF_SHIHARAIMEISAI_PDF_PRENAME_KEY);
		
		//SVFのフォームを設定します
		svfService.VrSetForm(svfFormName, SystemConstant.MODE_REPORTWRITER);

		// すべで、選択したのお取扱店の明細情報がありませんの場合、noMeisai = true
		boolean noMeisai = true;//default
		
		//PDFのヘッダ情報を作成、リストに追加する
		List pdfHeaderList = new ArrayList();
		pdfHeaderList.add(a009ShiharaiHeader);
		pdfHeaderList.add(a010ShiharaiHeader);

		// PDFファイルを出力
		outputPdfFile(pdfHeaderList, a010ShiharaiMeisaiList, "0");
		
		//設定完了のフォームを吐き出す
		svfService.VrPrint();
		
		// 支払予定実績の明細情報があります
		if (a010ShiharaiMeisaiList != null && a010ShiharaiMeisaiList.size() > 0)
			noMeisai = false;

		//合わせてSVFの終了処理を行う
		svfService.VrQuit();

		logger.debug("Finish: createPdfFile()");
		return noMeisai ? "" : svfService.getFileName();
	}

	
	/**
	 * <p>多数のお取扱店明細を出力、PDFファイルを作成</p>
	 * 
	 * @param pdfPath					作成したPDFファイルのディレクトリ
	 * @param userID					ログインユーザID
	 * @param a009ShiharaiHeader		お支払先ヘッダの情報
	 * @param argShiharaiList			出力したいお取扱店の情報
	 * 
	 * @return 出力するＰＤＦファイルのパス(すべで、選択したのお取扱店の明細情報がありませんの場合,return "")		
	 */
	public String createMultiMeisaiPdfFile(String pdfPath, String userID,
			A009VO argShiharaiHeader, List argShiharaiList) {
		logger.debug("Start : createPdfFile()");
		
		//ＳＶＦの初期化
		svfService.initialize(userID);
		
		//svf.propertiesから、SVFのフォーム名を取得します
		//mod by sunjiayang for S0130002 本店集計 2013/07/04 start
		String svfFormName = "";
		if("1".equals(argShiharaiHeader.getHotenFlag())){
			svfFormName = SvfPropertyUtil.getInstance().getPropertyString(SystemConstant.SVF_SHIHARAIMEISAISHITEN_FORM_NAME_KEY);
		} else {
			svfFormName = SvfPropertyUtil.getInstance().getPropertyString(SystemConstant.SVF_SHIHARAIMEISAI_FORM_NAME_KEY);
		}
		//mod by sunjiayang for S0130002 本店集計 2013/07/04 end
		//出力PDFファイルをSVFに設定します
		svfService.VrSetSpoolFileName2(pdfPath, userID, SystemConstant.SVF_SHIHARAIMEISAI_PDF_PRENAME_KEY);
		
		//SVFのフォームを設定します
		svfService.VrSetForm(svfFormName, SystemConstant.MODE_REPORTWRITER);

		// すべで、選択したの支払予定実績の明細情報がありませんの場合。
		boolean noMeisai = true;
		for (int i = 0; i < argShiharaiList.size(); i++) {
			
			//【支払予定実績照会(取扱店別)】画面の　お取扱店の明細情報を取得
			A009VO a009VO = (A009VO) argShiharaiList.get(i);
			
			A010VO a010VO = new A010VO();
			// ストアコードを取得
			a010VO.setAnkKStoreCd(a009VO.getAnkKStoreCd());
			// 支払日を取得
			a010VO.setAnkShihaymd(a009VO.getAnkShihaymd());
			// 売上ストアコード
			a010VO.setAnkUStoreCd(a009VO.getAnkUStoreCd());

			//PDFのヘッダ情報
			List pdfShiharaiHeader = new ArrayList();
			
			// お取扱店のヘッダ情報を取得(PDFファイルのヘッダ用)
			List items2 = a010Service.getShiharaiMeisaiList2(a010VO);
			A010VO argShiharaiHeader1 = (A010VO) items2.get(0);

			//お支払先のヘッダ情報を追加
			pdfShiharaiHeader.add(argShiharaiHeader);
			
			//お取扱店のヘッダ情報を追加
			pdfShiharaiHeader.add(argShiharaiHeader1);

			// 【支払予定実績照会(明細)】画面　のお取扱店の明細情報を取得(PDFファイルのレコード用)
			List a010ShiharaiList = new ArrayList();
			a010ShiharaiList = a010Service.getShiharaiMeisaiList(a010VO);
			
			//PDFファイルを出力
			outputPdfFile(pdfShiharaiHeader, a010ShiharaiList,"1");
			
			//SVFのフォームを設定します
			svfService.VrSetForm(svfFormName, SystemConstant.MODE_REPORTWRITER);
			
			//設定完了のフォームを吐き出す
			svfService.VrPrint();
			
			// お取扱店の明細情報があります
			if (a010ShiharaiList != null && a010ShiharaiList.size() > 0)
				noMeisai = false;
		}

		//合わせてSVFの終了処理を行う
		svfService.close();

		logger.debug("Finish: createPdfFile()");
		return noMeisai ? "" : svfService.getFileName();
	}

	/**
	 * PDFを出力します。 <BR>
	 * 
	 * @param shiharaiHeader
	 *            出力するヘッダの情報
	 * @param shiharaiList
	 *            出力する明細の情報
	 */
	private void outputPdfFile(List shiharaiHeader, List shiharaiList, String flg) {
		
		//ページ当りの明細数を設定します
		svfService.setLinePerPage( 12 );
		
		//集計情報をsumListに格納
		ArrayList sumList = new ArrayList();

		//ページの終了を設定します
		svfService.restartPage();
		
		if (shiharaiList != null && shiharaiList.size() > 0) {
			for (int idx = 0; idx < shiharaiList.size(); idx++) {
				logger.debug("outputPdfFile(): Loop: idx=" + idx);
				
				A010VO a010VOShiharaiMeisai = (A010VO) shiharaiList.get(idx);
				
				// 決済データ種別の値がnullでも空（空白文字）でもないなら
				// 契約№／承認№の値がnullでも空（空白文字）でもないなら
				// 会員№／契約区分の値がnullでも空（空白文字）でもないなら
				// EDIT BY JiangYun 会員№／契約区分はいらないるので、判断条件から外す 20100408 START
				if("".equals(StringEdit.trim1Byte(a010VOShiharaiMeisai.getAnkKesDshu())) 
						&& "".equals(StringEdit.trim1Byte(a010VOShiharaiMeisai.getAnkKeino()))) {
				// EDIT BY JiangYun 会員№／契約区分はいらないるので、判断条件から外す 20100408 START
					continue;
				}
				
				if (svfService.isLineOverflow() || (svfService.getPage() <= 0)) {
					logger.debug("outputPdfFile : Page feed");
					//改ページ処理を行います
					svfService.nextPage(SystemConstant.MODE_REPORTWRITER);
				}
				
				//ヘッダ情報を出力します
				writeHeader(shiharaiHeader);
				
				//ページ番号をインクリメントします
				svfService.inclementLine( );
				
				// 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 Start
				if (shiharaiHeader != null && shiharaiHeader.size() >= 2){
					A010VO a010VOHeader = (A010VO) shiharaiHeader.get(1);
					a010VOShiharaiMeisai.setAnkHontenCd(a010VOHeader.getAnkHontenCd());
					a010VOShiharaiMeisai.setKnjStrnamN(a010VOHeader.getKnjStrnamN());
				}
				// 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 End
				
				//お取扱店の明細情報を出力します
				writeShiharaiMeisai(a010VOShiharaiMeisai, flg);

				//集計情報分類、加算
				summaryService.summaryMeisai(sumList, a010VOShiharaiMeisai);

				// ヘッダの情報を取得する
				if (shiharaiHeader == null || shiharaiHeader.size() < 2)
					return;
				
				//決済口座変更情報を取得条件を設定します
				A010VO a010VOShiharaiHeader = (A010VO) shiharaiHeader.get(1);
				A011VO a011vo = new A011VO();
				a011vo.setAnkKStoreCd(a010VOShiharaiHeader.getAnkKStoreCd());
				a011vo.setAnkShihaymd(a010VOShiharaiHeader.getAnkShihaymd());
				a011vo.setAnkUStoreCd(a010VOShiharaiHeader.getAnkUStoreCd());
				a011vo.setAnkKeino(((A010VO) shiharaiList.get(idx))
						.getAnkKeino2());

				// 決済口座変更情報を取得する(債権営業所コード,承認No.,業務区分,契約区分,)
				List kouhenList01 = a011Service.getShiharaiHenkouList2(a011vo);
				A011VO a011vo01 = new A011VO();
				if (kouhenList01.size() > 0) {
					a011vo01 = (A011VO) kouhenList01.get(0);
				}
				
				a011vo = new A011VO();
				// 債権営業所コード
				a011vo.setAnkUriEigyocd(a011vo01.getAnkUriEigyocd());
				// 承認No.
				a011vo.setAnkKeino(a011vo01.getAnkKeino());
				// 業務区分
				a011vo.setAnkGyomuKbn(a011vo01.getAnkGyomuKbn());
				//	 EDIT BY JiangYun 契約区分を不要となる 20100408 START

				//   EDIT BY JiangYun 契約区分を不要となる 20100408 END
				// 決済口座変更情報を取得する
				List kouhenList02 = a011Service.getShiharaiHenkouList(a011vo);

				
				/*
				 * 決済口座変更情報を出力すべきかどうかを判定します。 <BR>
				 * 次の条件の時、口座変更情報を扱います。 <BR>
				 *  ・支払方法が『分割』 <BR>
				 *  ・ 決済口座変更情報が存在する
				 */
				if (kouhenList02 != null && kouhenList02.size() > 0
						&& "9".equals(a010VOShiharaiMeisai.getAnkShiHohoho())) {

					for (int idxKouhen = 0; idxKouhen < kouhenList02.size(); idxKouhen++) {
						logger.debug("outputPdfFile(): Loop(Kouhen): idx="
								+ idxKouhen);
						
						if (svfService.isLineOverflow() || (svfService.getPage() <= 0)) {
							logger.debug("outputPdfFile : Page feed");
							//改ページ処理を行います
							svfService.nextPage(SystemConstant.MODE_REPORTWRITER);
						}
						
						A011VO kouhenItem = (A011VO) kouhenList02
								.get(idxKouhen);
						if (idxKouhen == 0)
							//決済口座変更情報のタイトルを設定します
							svfService.VrsOut("お支払いの調整", "お支払の調整");
						
						//ヘッダ情報を出力します
						writeHeader(shiharaiHeader);
						
						//ページ番号をインクリメントします
						svfService.inclementLine( );
						
						//決済口座変更情報を出力します
						writeShiharaiKouhen(kouhenItem);
					}

				}
			}
			
			//集計情報のタイトル　出力フラグ
			boolean firstSummary = true;
			
			for (int idx = 0; idx < sumList.size(); idx++) {
				MeisaiSummaryVO summary = (MeisaiSummaryVO) sumList.get(idx);
				
				/*
				 * 内訳として出力すべき集計かどうかを判定します。
				 * 次の条件をすべて満たす場合に出力対象となります。
				 *  	集計キー(債権外コード)が設定されていて "00" 以外
				 *      内訳の金額が０でない
				 *      消費税の合計が０でない
				 */
				if (summaryService.isPrintSummary(summary)) {
					
					if (svfService.isLineOverflow() || (svfService.getPage() <= 0)) {
						logger.debug("outputPdfFile : Page feed");
						//改ページ処理を行います
						svfService.nextPage(SystemConstant.MODE_REPORTWRITER);
					}
					
					if (firstSummary) {
						summary.setTitlePrint(true);
					} else {
						summary.setTitlePrint(false);
					}
					
					firstSummary = false;
					
					//ヘッダ情報を出力します
					writeHeader(shiharaiHeader);
					
					//ページ番号をインクリメントします
					svfService.inclementLine( );
					
					//集計情報を出力します
					writeSummary(summary);
					
				}
			}
		}
		logger.debug("Finish: outputPdfFile()");
	}

	/**
	 * お取扱店の明細情報を出力します
	 * 
	 * @param argMeisai
	 *            明細の情報 (A010VO)
	 */
	private void writeShiharaiMeisai(A010VO argMeisai, String flg) {
		logger.debug("Start : writeShiharaiMeisai()");
		// 業務区分
		String strAnkGyomuKbn = argMeisai.getAnkGyomuKbn();
		// 業務区分(int)
		int intAnkGyomuKbn = Integer.valueOf(StringUtil.nullToNegative(strAnkGyomuKbn));
		
		if ("1".equals(flg)) {
			// EDIT BY JiangYun 新契約番号を使ってるので、契約番号変換を外す 2010/03/30 START
			
			// 契約番号
			String ankKeino = argMeisai.getAnkKeino();
			
			argMeisai.setAnkKeino2(ankKeino);
			
			// EDIT BY JiangYun 新契約番号を使ってるので、契約番号変換を外す 2010/03/30 END
			// EDIT BY JiangYun 決済データ種別はコードではなくなりますので、ロジックを外す 20100408 START
			// 決済データ種別
			//String strAnkKesDshu = argMeisai.getAnkKesDshu();
			// 決済データ種別(int)
			//int intAnkKesDshu = Integer.valueOf(StringUtil.nullToNegative(strAnkKesDshu));
			// EDIT BY JiangYun 決済データ種別はコードではなくなりますので、ロジックを外す 20100408 START
			//	 EDIT BY JiangYun 制度はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 START
			// 制度の設定
			argMeisai.setSeiDo(argMeisai.getKnjKeSdShu());
			
			// EDIT BY JiangYun 制度はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 END
			// 商品名の設定
			//if (intAnkKesDshu >= 50) {
				//EDIT BY JiangYun 債権外コード→債権外名称に変更されますので、下記ロジックを外し、直接に債権外名称を商品名にセットする。START
				argMeisai.setKnjHinnam(argMeisai.getAnkSainm());
				
			//	EDIT BY JiangYun 債権外コード→債権外名称に変更されますので、下記ロジックを外し、直接に債権外名称を商品名にセットする。END
			//	EDIT BY JiangYun 備考はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 START
			
			//	EDIT BY JiangYun 備考はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 END
		}
		
		svfService.VrsOut("契約番号",argMeisai.getAnkKeino());

		svfService.VrsOut("契約者名", argMeisai.getKnjKeinam());

		svfService.VrsOut("商品名", argMeisai.getKnjHinnam());

		svfService.VrsOut("制度", argMeisai.getSeiDo());

		int numKeicnt = NumberUtil.toInt(argMeisai.getNumKeicnt());
		// 2017/09/19 MOD by ShanYi for 大塚商会へ送る支払い明細の件 Start
		if (numKeicnt != 0){
			// SSBGWS大塚商会とりまとめ配下のドット無しストアのみ、支払い明細の回数、期間項目をブランクに表示。
			String otsukaHontenCode = SystemConstantMessage.getPropertyString("OTSUKA_HONTEN_CODE");
			if(!otsukaHontenCode.equals(argMeisai.getAnkHontenCd()) || (otsukaHontenCode.equals(argMeisai.getAnkHontenCd()) && argMeisai.getKnjStrnamN().endsWith("．"))){
				svfService.VrsOut("回数", numKeicnt);
			}
		}
		// 2017/09/19 MOD by ShanYi for 大塚商会へ送る支払い明細の件 End

		int ankKesDshu = NumberUtil.toInt(argMeisai.getAnkKesDshu());
		if (ankKesDshu >= 0 && ankKesDshu < 50) {
			// 決済データ種別が一定値より低い場合のみ印刷する
			if ("1".equals(flg)) {
				
				svfService.VrsOut("クレジット料", NumberUtil.formatNumber(argMeisai.getNumCreryo(), "###,###"));
				svfService.VrsOut("契約金額", NumberUtil.formatNumber(argMeisai.getNumKEIYAKUKIN(), "###,###"));
				svfService.VrsOut("頭金", NumberUtil.formatNumber(argMeisai.getNumAtamakin(), "###,###"));
				svfService.VrsOut("差引残高", NumberUtil.formatNumber(argMeisai.getNumSshkZandaka(), "###,###"));
				
			} else {
				
				svfService.VrsOut("クレジット料", argMeisai.getNumCreryo());
				svfService.VrsOut("契約金額", argMeisai.getNumKEIYAKUKIN());
				svfService.VrsOut("頭金", argMeisai.getNumAtamakin());
				svfService.VrsOut("差引残高", argMeisai.getNumSshkZandaka());

			}

		}
		
		if ("1".equals(flg)) {
			// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 START
			
			// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 END
			argMeisai.setNumStrFutan(NumberUtil.formatNumber(argMeisai.getNumStrFutan(), "###,###"));
			
			argMeisai.setNumShihagak(NumberUtil.formatNumber(argMeisai.getNumShihagak(), "###,###"));
			
			argMeisai.setNumHShihagak(NumberUtil.formatNumber(argMeisai.getNumHShihagak(), "###,###"));
			
		}
		// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 START
		
		// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 END
		svfService.VrsOut("ストア負担", argMeisai.getNumStrFutan());
		svfService.VrsOut("お支払金額", argMeisai.getNumShihagak());
		svfService.VrsOut("本店等への支払金額", argMeisai.getNumHShihagak());

		//支払方法が『分割』 の場合、太字を表示
		if ("9".equals(argMeisai.getAnkShiHohoho()))
			svfService.setBoldField("支払方法");
		else
			svfService.resetBoldField("支払方法");

		svfService.VrsOut("支払方法", covertPayMethod(argMeisai.getAnkShiHohoho()));
		svfService.VrsOut("営業所", argMeisai.getAnkUriEigyocd());
		
		// EDIT BY JiangYun 満期日を表示しないことになるので、外す 20100408 START
		
		// EDIT BY JiangYun 満期日を表示しないことになるので、外す 20100408 END
		
		if (!StringUtil.isBlank(argMeisai.getAnkKEIYAKYMD())) {
			
			logger.debug("契約日　＞＞＞　" + argMeisai.getAnkKEIYAKYMD());
			
			if (NumberUtil.isNumber(argMeisai.getAnkKEIYAKYMD())) {
				//和暦変換
				Hiduke keiyakubi = new Hiduke(argMeisai.getAnkKEIYAKYMD());
				svfService.VrsOut("契約日", ((keiyakubi != null) ? keiyakubi
						.getHidukeStringByWareki(".") : ""));
			//和暦（平成）の場合
			}else if(argMeisai.getAnkKEIYAKYMD().indexOf("H")==0){
				svfService.VrsOut("契約日",argMeisai.getAnkKEIYAKYMD().replaceFirst("H", ""));

			// 2019/03 add by ShanYi for 年号変更 Start
			//和暦（令和）の場合
			}else if(argMeisai.getAnkKEIYAKYMD().indexOf("R")==0){
				svfService.VrsOut("契約日",argMeisai.getAnkKEIYAKYMD().replaceFirst("R", ""));
			}
			// 2019/03 add by ShanYi for 年号変更 end
		}
		

		svfService.VrsOut("備考", argMeisai.getKnjBikou());

		//明細レコードにデータを出力
		svfService.VrEndRecord();
		logger.debug("Finish: writeShiharaiMeisai()");
	}

	/**
	 * 決済口座変更情報を出力します
	 * 
	 * @param kouhenItem (決済口座変更情報) 
	 */
	private void writeShiharaiKouhen(A011VO kouhenItem) {
		logger.debug("Start : writeShiharaiKouhen()");

		svfService.VrsOut("方法", kouhenItem.getAnkBuShiHoho());
		svfService.VrsOut("金額", NumberUtil.formatNumber(kouhenItem.getNumShihagak(), "###,###"));
		
		logger.debug("kouhenItem.getAnkShiHoho()="+kouhenItem.getAnkShiHoho());
		//支払方法が手形の場合は
		if("3".equals(kouhenItem.getAnkShiHoho())){
			// EDIT BY JiangYun 手形名義人、手形名期日は画面で表示しないことになるので、スペースにする 20100408 START  
			svfService.VrsOut("名宛人", "");
			svfService.VrsOut("手形期日","");
			
			// EDIT BY JiangYun 手形名義人、手形名期日は画面で表示しないことになるので、スペースにする 20100408 END  
		}
		//支払方法が現金の場合は		
		if("1".equals(kouhenItem.getAnkShiHoho())){
			svfService.VrsOut("手形名義人", kouhenItem.getKnjKozaMNam());
			svfService.VrsOut("銀行", kouhenItem.getKnjGinnamN());
			svfService.VrsOut("支店", kouhenItem.getKnjGinshinamN());
			svfService.VrsOut("明細種目", kouhenItem.getAnkYoshu());
			svfService.VrsOut("口座No.", kouhenItem.getAnkKozano());
		}

		
		
		//明細レコードにデータを出力
		svfService.VrEndRecord();
		logger.debug("Finish: writeShiharaiKouhen()");
	}

	/**
	 * ＋－内訳の集計結果を出力します
	 * 
	 * @param argSummary (集計情報)
	 */
	private void writeSummary(MeisaiSummaryVO argSummary) {
		logger.debug("Start : writeSummary()");

		logger.debug("argSummary.isTitlePrint()=" + argSummary.isTitlePrint());
		svfService.VrsOut("内訳", (argSummary.isTitlePrint() ? "＋-の内訳" : ""));
		//	EDIT BY JiangYun 債権外コードを外し、DBの債権外名を直接に表示する 20100408 START  
	
		//	EDIT BY JiangYun 債権外コードを外し、DBの債権外名を直接に表示する 20100408 START
		svfService.VrsOut("名称", argSummary.getSummaryName());
		if (argSummary.getUchiwake() != 0) {
			svfService.VrsOut("合計額", NumberUtil.formatNumber("" + argSummary.getUchiwake(), "###,###"));
			svfService.VrsOut("合計額左", "(");
			svfService.VrsOut("合計額右", ")");
		}
		if (argSummary.isShouhiZeiKasan()) {
			svfService.VrsOut("消費税", "消費税");
			svfService.VrsOut("消費税額", argSummary.getShouhiZei());
		}

		//明細レコードにデータを出力
		svfService.VrEndRecord();
		logger.debug("Finish: writeSummary()");
	}

	/**
	 * ヘッダ情報を出力します
	 * 
	 * @param argHeader
	 * in parameter
	 * A009VO	お支払先のヘッダの情報
	 * A010VO	お取扱店のヘッダの情報
	 */
	private void writeHeader(List argHeader) {
		logger.debug("Start : writeHeader()");
		// ヘッダの情報を取得する
		if (argHeader == null || argHeader.size() < 2)
			return;
		A009VO a009VO = (A009VO) argHeader.get(0);
		A010VO a010VO = (A010VO) argHeader.get(1);
		
		// ２ページ目以降は出力しない項目を出力
		Hiduke shiharaibi = new Hiduke(a009VO.getAnkShihaymd());
		//20151218 Mod by shanyi for page>1場合、PDFHeaderがクリアしない。  start
//		if (svfService.getPage() <= 1) {
		//20151218 Mod by shanyi for page>1場合、PDFHeaderがクリアしない。  end

			svfService.VrsOut("支払年", shiharaibi.getYearStringByWareki(false));
			svfService.VrsOut("支払月", shiharaibi.getMonth());
			svfService.VrsOut("支払日", shiharaibi.getDay());

			long numFurikomi = NumberUtil.toLong(a010VO.getNumFurikomi().replaceAll(",", ""));
			if (numFurikomi != 0) {
				svfService.VrsOut("振込", numFurikomi);
				svfService.VrsOut("振込文字", "振込");
			}
			
			// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、固定値０で設定 20100408 START  

			long numTegata = 0;
			
			svfService.VrsOut("手形", numTegata);
			svfService.VrsOut("手形文字", "手形");
			
			long numSihaKen = 0;
			
			svfService.VrsOut("支払券", numSihaKen);
			svfService.VrsOut("支払券文字", "支払券");
					
			// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、固定値０で設定 20100408 END
			
			long numFuteryo = NumberUtil.toLong(a010VO.getNumFuteryo().replaceAll(",", ""));
			if (numFuteryo != 0) {
				svfService.VrsOut("振込手数料", numFuteryo);
			}

			svfService.VrsOut("合計金額", a010VO.getNumTtlkin().replaceAll(",", ""));

			long numHShihagak = NumberUtil.toLong(a010VO.getNumHShihagak().replace(",", ""));
			//20151202 Mod by shanyi for PDF出力の修正 start
//			if (numHShihagak != 0) {
//				svfService.VrsOut("本店等への支払", numHShihagak);
//				svfService.VrsOut("本店等への支払１", "(");
//				svfService.VrsOut("本店等への支払２", ")");
//			}
			//20151202 Mod by shanyi for PDF出力の修正 end
			// mod by sunjiayang for S0130002 本店集計 2013/07/04 start
			if(!"1".equals(a009VO.getHotenFlag())){
				if ((numFurikomi != 0) || (numTegata == 0 && numSihaKen == 0)) {
			
					svfService.VrsOut("金融機関銀行名", a009VO.getKnjGinnamN());
					svfService.VrsOut("金融機関支店名", a009VO.getKnjGinshinamN());
					if ("1".equals(a009VO.getAnkYoshu())) {
						svfService.VrsOut("種目", "普通");
					} else if ("2".equals(a009VO.getAnkYoshu())) {
						svfService.VrsOut("種目", "当座");
					}else {
						svfService.VrsOut("種目", "");
					}
	
					svfService.VrsOut("振込口座", a009VO.getAnkKozano());
					svfService.VrsOut("口座名義人", a009VO.getKnjKozamnam());
				}
			}
			// mod by sunjiayang for S0130002 本店集計 2013/07/04 end
		//20151218 Mod by shanyi for page>1場合、PDFHeaderがクリアしない。  start
//		} else {
//			clearHeader();
//		}
		//20151218 Mod by shanyi for page>1場合、PDFHeaderがクリアしない。  end

		// ----- ページに関係なく出力する内容

		// ページを出力
		svfService.VrsOut("ページ", svfService.getPage());

		// 作成日に今日の日付を出力する
		Hiduke today = new Hiduke();
		today.setToday();
		svfService.VrsOut("作成日年", today.getYearStringByWareki(false));
		svfService.VrsOut("作成日月", today.getMonth());
		svfService.VrsOut("作成日日", today.getDay());

		// サーバ更新日付を取得する
		Hiduke ankSvKsnymd = new Hiduke(a010VO.getAnkSvKsnymd());
		
		// 支払日(UN2M051.ankShihaymd)＞サーバ更新日付(un2m051.ankSvKsnymd)の場合"確定"を表示、それ以外については非表示
		if (ankSvKsnymd.isAfter(shiharaibi)) {
			svfService.VrsOut("確定速報", "確定");
		}

		// ストア
		svfService.VrsOut("郵便番号", ConvertUtility.yuubinNoWithHyphen(a009VO.getAnkZipno()));
		svfService.VrsOut("住所", a009VO.getKnjJushoN());
		svfService.VrsOut("ストア名", a009VO.getKnjStrnamN2()); //2008/10/14 modified by chenxf
		//svfService.VrsOut("ストア名", a010VO.getKnjStrnamN()); 
		svfService.VrsOut("ストアコード", a009VO.getAnkShihacd2());  
		//svfService.VrsOut("ストアコード", a010VO.getAnkKStoreCd());  
		
		//EDIT BY JiangYun For 営業所読込ロジックをA009Map.xmｌのgetShiharaiSakibetsuList2に合弁する　　START
		String ankStreigcd = a009VO.getAnkStreigcd();

		svfService.VrsOut("営業所名", a009VO.getKnjEignamn());
		svfService.VrsOut("電話番号", a009VO.getAnkTelno());
		// EDIT BY JiangYun For 営業所読込ロジックをA009Map.xmｌのgetShiharaiSakibetsuList2に合弁する　　END
		
		svfService.VrsOut("ストア管理営業部コード", ankStreigcd);

		svfService.VrsOut("支払ストアコード", a009VO.getAnkShihacd());
		svfService.VrsOut("支払ストア名", a009VO.getKnjStrnamN());

		svfService.VrsOut("売上ストアコード", a010VO.getAnkUStoreCd());
		svfService.VrsOut("売上ストア名", a010VO.getKnjStrnamN());


		logger.debug("Finish: writeHeader()");
	}

	/**
	 * 出力するヘッダ情報をクリアします。
	 */
	private void clearHeader() {
		logger.debug("Start : clearHeader()");

		svfService.VrsOut("郵便番号", "");
		svfService.VrsOut("住所", "");
		svfService.VrsOut("ストア名", "");
		svfService.VrsOut("支払年", "");
		svfService.VrsOut("支払月", "");
		svfService.VrsOut("支払日", "");
		svfService.VrsOut("振込", "");
		svfService.VrsOut("振込文字", "");
		svfService.VrsOut("手形", "");
		svfService.VrsOut("手形文字", "");
		svfService.VrsOut("支払券", "");
		svfService.VrsOut("支払券文字", "");
		svfService.VrsOut("振込手数料", "");
		svfService.VrsOut("合計金額", "");
		//20151202 Mod by shanyi for PDF出力の修正 start
//		svfService.VrsOut("本店等への支払", "");
//		svfService.VrsOut("本店等への支払１", "");
//		svfService.VrsOut("本店等への支払２", "");
		//20151202 Mod by shanyi for PDF出力の修正 end
		svfService.VrsOut("営業所名", "");
		svfService.VrsOut("電話番号", "");
		svfService.VrsOut("ストア管理営業部コード", "");
		svfService.VrsOut("売上ストアコード", "");
		svfService.VrsOut("支払ストアコード", "");

		logger.debug("Finish: clearHeader()");
	}

	/**
	 * @return the svfService
	 */
	public SvfSingleService getSvfService() {
		return svfService;
	}

	/**
	 * @param svfService
	 *            the svfService to set
	 */
	public void setSvfService(SvfSingleService svfService) {
		this.svfService = svfService;
	}

	/**
	 * @return the eigyoshoDao
	 */
	public EigyoshoDao getEigyoshoDao() {
		return eigyoshoDao;
	}

	/**
	 * @param eigyoshoDao
	 *            the eigyoshoDao to set
	 */
	public void setEigyoshoDao(EigyoshoDao eigyoshoDao) {
		this.eigyoshoDao = eigyoshoDao;
	}

	/**
	 * @return the a010Service
	 */
	public A010Service getA010Service() {
		return a010Service;
	}

	/**
	 * @param service
	 *            the a010Service to set
	 */
	public void setA010Service(A010Service service) {
		a010Service = service;
	}

	/**
	 * @return the a011Service
	 */
	public A011Service getA011Service() {
		return a011Service;
	}

	/**
	 * @param service
	 *            the a011Service to set
	 */
	public void setA011Service(A011Service service) {
		a011Service = service;
	}

	/**
	 * @return the summaryService
	 */
	public ShiharaiMeisaiSummaryService getSummaryService() {
		return summaryService;
	}

	/**
	 * @param summaryService
	 *            the summaryService to set
	 */
	public void setSummaryService(ShiharaiMeisaiSummaryService summaryService) {
		this.summaryService = summaryService;
	}
	
	/**
	 * @return the codeMeishoHenkanService
	 */
	public CodeMeishoHenkanService getCodeMeishoHenkanService() {
		return codeMeishoHenkanService;
	}

	/**
	 * @param codeMeishoHenkanService
	 *            the codeMeishoHenkanService to set
	 */
	public void setCodeMeishoHenkanService(
			CodeMeishoHenkanService codeMeishoHenkanService) {
		this.codeMeishoHenkanService = codeMeishoHenkanService;
	}
	
	public String covertPayMethod(String paycode){
		if("1".equals(paycode)){
			return "現金";
		}else if("2".equals(paycode)
				||"4".equals(paycode) || "6".equals(paycode)){
			return "支払券";
		}else if ("3".equals(paycode)){
			return "手形";
		}else if ("5".equals(paycode)){
			return "期日送金";
		}else if ("9".equals(paycode)){
			return "分割";
		}
		return "";
	}
}