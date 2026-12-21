package jp.co.gesc.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.SvfSingleService;
import jp.co.gesc.base.util.ConvertUtility;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringEdit;
import jp.co.gesc.base.util.SvfPropertyUtil;
import jp.co.gesc.second.dao.EigyoshoDao;
import jp.co.gesc.second.service.ShiharaiSakiPdfOutputService;
import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.valueobject.EigyoshoVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: ShiharaiSakiPdfServiceImpl.java (PDFで取扱店別集計を出力)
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
*　Version      When            Who            Why
*-----------------------------------------------------------
*　    1.0       2008/08/10  		Will    　新規作成
*	   2.0       2010/04/08  		JiangYun  リベートを外す
*	   3.0       2013/07/03  		SunJiaYang S0130002 本店集計	  
*-----------------------------------------------------------
**/
public class ShiharaiSakiPdfServiceImpl implements ShiharaiSakiPdfOutputService {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(this.getClass());

	private SvfSingleService svfService;

	private EigyoshoDao eigyoshoDao;

	/**
	 * <p>PDFで取扱店別集計を出力、PDFファイルを作成</p>
	 * 
	 * @param pdfPath					作成したPDFファイルのディレクトリ
	 * @param userID					ログインユーザID
	 * @param shiharaiHeader			支払先ヘッダの情報
	 * @param shiharaiList				出力したい明細行の情報
	 * 
	 * @return 出力するＰＤＦファイルのパス		
	 */
	public String createPdfFile(String pdfPath, String userID,
			A009VO shiharaiHeader, List shiharaiList, String ankSvKsnymd) {
		logger.debug("Start : createPdfFile()");
		
		//ＳＶＦの初期化
		svfService.initialize(userID);
		
		//svf.propertiesから、SVFのフォーム名を取得します
		//mod by sunjiayang for S0130002 本店集計　2013/07/04 start
		String svfFormName = "";
		if("1".equals(shiharaiHeader.getHotenFlag())){
			svfFormName = SvfPropertyUtil.getInstance().getPropertyString(
					SystemConstant.SVF_SHIHARAISAKIBETSUSHITEN_FORM_NAME_KEY);
			
			for (int index = 0;index < shiharaiList.size(); index ++) {
				A009VO shiharaiItem = (A009VO) shiharaiList.get(index);
				shiharaiItem.setHotenFlag("1");
			}
		} else {
			svfFormName = SvfPropertyUtil.getInstance().getPropertyString(
					SystemConstant.SVF_SHIHARAISAKIBETSU_FORM_NAME_KEY);
		}
		//mod by sunjiayang for S0130002 本店集計　2013/07/04 end
		//出力PDFファイルをSVFに設定します
		svfService.VrSetSpoolFileName2(pdfPath, userID, SystemConstant.SVF_SHIHARAISAKIBETSU_PDF_PRENAME_KEY);
		
		//SVFのフォームを設定します
		svfService.VrSetForm(svfFormName, SystemConstant.MODE_REPORTWRITER);
		
		//PDFのヘッダ情報を作成
		List shiharaiHeaderList = new ArrayList();
		shiharaiHeaderList.add(shiharaiHeader);
		
		//PDFファイルを出力
		outputPdfFile(shiharaiHeaderList, shiharaiList, ankSvKsnymd);
		
		//設定完了のフォームを吐き出す
		svfService.VrPrint();
		
		//合わせてSVFの終了処理を行う
		svfService.close();
		logger.debug("Finish: createPdfFile()");
		return svfService.getFileName();
	}

	/**
	 * PDFを出力します。 <BR>
	 * 
	 * @param shiharaiHeader
	 *            出力するヘッダの情報
	 * @param shiharaiList
	 *            出力する明細の情報
	 */
	private void outputPdfFile(List shiharaiHeader, List shiharaiList, String ankSvKsnymd) {
		logger.debug("Start : outputPdfFile()");

		//明細行存在しないの場合
		if (shiharaiList == null)
			return;

		//ページ当りの明細数を設定します
		svfService.setLinePerPage( 12 );
		
		//すべで明細情報を出力します
		for (int idx = 0; idx < shiharaiList.size(); idx++) {
			logger.debug("outputPdfFile(): Loop: idx=" + idx);

			if (svfService.isLineOverflow() || (svfService.getPage() <= 0)) {
				logger.debug("outputPdfFile : Page feed");
				//改ページ処理を行います
				svfService.nextPage(SystemConstant.MODE_REPORTWRITER);
			}
			
			// ヘッダ情報を出力します
			writeHeader(shiharaiHeader, ankSvKsnymd);

			//ページ番号をインクリメントします
			svfService.inclementLine( );
			
			// 明細情報を出力します
			writeMeisai((A009VO) shiharaiList.get(idx));
			
			//明細レコードにデータを出力
			svfService.VrEndRecord();
		}
		logger.debug("Finish: outputPdfFile()");
	}

	/**
	 * 明細情報を出力します
	 * 
	 * @param argMeisai
	 *            明細の情報 (A009VO)
	 */
	private void writeMeisai(A009VO argMeisai) {
		logger.debug("Start : writeMeisai()");

		
		// 売上ストア～ストア負担はデータそのまま
		svfService.VrsOut("明細売上ストアコード", argMeisai.getAnkUStoreCd());
		svfService.VrsOut("売上ストア名称", argMeisai.getKnjStrnamN());
		svfService.VrsOut("契約件数", argMeisai.getNumKeicnt());
		svfService.VrsOut("差引残高", argMeisai.getNumSshkZandaka().replaceAll(",",
				""));
		svfService.VrsOut("ストア負担", argMeisai.getNumStrFutan().replaceAll(",",
				""));
		//add by sunjiayang for S0130002 本店集計　2013/07/04 start
		if("1".equals(argMeisai.getHotenFlag())){
			int KnjGinshinamNsize = argMeisai.getKnjGinshinamN().length();
			int KnjKozamnamsize = argMeisai.getKnjKozamnam().length();
			//Mod by SunJiaYang for 本店集計の修正 2014/12/03
			svfService.VrsOut("他店等への支払予定額総額", argMeisai.getNumHShihagak().replaceAll(",",""));
			svfService.VrsOut("金融機関名", argMeisai.getKnjGinnamN());
			if(KnjGinshinamNsize<=15){
				svfService.VrsOut("支店名1", argMeisai.getKnjGinshinamN().substring(0,KnjGinshinamNsize));
			} else {
				svfService.VrsOut("支店名1", argMeisai.getKnjGinshinamN().substring(0,15));
				svfService.VrsOut("支店名2", argMeisai.getKnjGinshinamN().substring(15,KnjGinshinamNsize));
			}
			if("futuu".equals(argMeisai.getAnkYoshu())){
				svfService.VrsOut("種目2", "普通");
			} else if("touza".equals(argMeisai.getAnkYoshu())){
				svfService.VrsOut("種目2", "当座");
			} else {
				svfService.VrsOut("種目2", "");
			}
			svfService.VrsOut("口座番号", argMeisai.getAnkKozano());
			
			if(KnjKozamnamsize<=30){
				svfService.VrsOut("口座名義人1", argMeisai.getKnjKozamnam().substring(0,KnjKozamnamsize));
			} else {
				svfService.VrsOut("口座名義人1", argMeisai.getKnjKozamnam().substring(0,30));
				svfService.VrsOut("口座名義人2", argMeisai.getKnjKozamnam().substring(30,KnjKozamnamsize));
			}
		}
		//add by sunjiayang for S0130002 本店集計　2013/07/04 end		
		// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 START
		// リベートは上段／下段の表示を分ける
		
		long numShihagak = NumberUtil.toLong(argMeisai.getNumShihagak()
				.replaceAll(",", ""));
		//	EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 END
		// お支払額
		svfService.VrsOut("お支払額", numShihagak);
		logger.debug("Finish: writeMeisai()");
	}

	/**
	 * ヘッダ情報を出力します
	 * 
	 * @param argHeader	ヘッダ情報リスト
	 */
	private void writeHeader(List argHeader, String ankSvKsnymd) {
		logger.debug("Start : writeHeader()");
		// ヘッダの情報を取得する
		if (argHeader == null)
			return;
		A009VO a009VO = (A009VO) argHeader.get(0);
		// ２ページ目以降は出力しない項目を出力
		Hiduke shiharaibi = new Hiduke(a009VO.getAnkShihaymd());
		//20151218 Mod by shanyi for page>1場合、PDFHeaderがクリアしない。  start
//		if (svfService.getPage() <= 1) {
		//20151218 Mod by shanyi for page>1場合、PDFHeaderがクリアしない。  end
			svfService.VrsOut("支払年", shiharaibi.getYearStringByWareki(false));
			svfService.VrsOut("支払月", shiharaibi.getMonth());
			svfService.VrsOut("支払日", shiharaibi.getDay());

			long numFurikomi = NumberUtil.toLong(a009VO.getNumFurikomi()
					.replaceAll(",", ""));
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
			
			long numFuteryo = NumberUtil.toLong(a009VO.getNumFuteryo()
					.replaceAll(",", ""));
			if (numFuteryo != 0) {
				svfService.VrsOut("振込手数料", numFuteryo);
			}

			svfService
					.VrsOut("合計金額", a009VO.getNumTtlkin().replaceAll(",", ""));
			//mod by sunjiayang for S0130002 本店集計　2013/07/04 start
			//Add by SunJiaYang for 本店集計の修正 2014/12/03 Start
			long numHShihagak = NumberUtil.toLong(a009VO.getNumHShihagak().replace(",", ""));
			//20151202 Mod by shanyi for PDF出力の修正 start
//			if (numHShihagak != 0) {
//				svfService.VrsOut("本店等への支払", numHShihagak);
//				svfService.VrsOut("本店等への支払１", "(");
//				svfService.VrsOut("本店等への支払２", ")");
//			}
			//20151202 Mod by shanyi for PDF出力の修正 end
			//Add by SunJiaYang for 本店集計の修正 2014/12/03 End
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
			//mod by sunjiayang for S0130002 本店集計　2013/07/04 end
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
		Hiduke hdkSvKsnymd = new Hiduke(ankSvKsnymd);
		
		// 支払日(UN2M051.ankShihaymd)＞サーバ更新日付(un2m051.ankSvKsnymd)の場合"確定"を表示、それ以外については非表示
		if (hdkSvKsnymd.isAfter(shiharaibi)) {
			svfService.VrsOut("確定速報", "確定");
		}
		
		// ストア
		svfService.VrsOut("郵便番号", ConvertUtility.yuubinNoWithHyphen(a009VO
				.getAnkZipno()));
		svfService.VrsOut("住所", a009VO.getKnjJushoN());
		svfService.VrsOut("ストア名", a009VO.getKnjStrnamN());
		
		// EDIT BY JiangYun For 営業所読込ロジックをA009Map.xmｌのgetShiharaiSakibetsuList2に合弁する　　START
		String ankStreigcd = a009VO.getAnkStreigcd();
		
		svfService.VrsOut("営業所名", a009VO.getKnjEignamn());
		svfService.VrsOut("電話番号", a009VO.getAnkTelno());
		// EDIT BY JiangYun For 営業所読込ロジックをA009Map.xmｌのgetShiharaiSakibetsuList2に合弁する　　END
		svfService.VrsOut("ストア管理営業部コード", ankStreigcd);

		svfService.VrsOut("支払ストアコード", a009VO.getAnkShihacd());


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
		//Add by SunJiaYang for 本店集計の修正 2014/12/03 Start
		//20151202 Mod by shanyi for PDF出力の修正 start
//		svfService.VrsOut("本店等への支払", "");
//		svfService.VrsOut("本店等への支払１", "");
//		svfService.VrsOut("本店等への支払２", "");
		//20151202 Mod by shanyi for PDF出力の修正 end
		//Add by SunJiaYang for 本店集計の修正 2014/12/03 End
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
}