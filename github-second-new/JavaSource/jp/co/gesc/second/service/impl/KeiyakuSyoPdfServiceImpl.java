	package jp.co.gesc.second.service.impl;

import java.net.MalformedURLException;
import java.net.URL;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.rpc.ServiceException;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.SvfSingleService;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SvfPropertyUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.second.service.KeiyakuSyoPdfService;
import jp.co.gesc.second.valueobject.A031VO;
import jp.co.gesc.second.valueobject.ContractPrintHistoryVO;
//import jp.gecapital.www.schema.ei.EIWSException.EIWSExceptionsType;
//import jp.gecapital.www.schema.ei.ito.cntFile.CntFileDtUpdOutType;
//import jp.gecapital.www.wsdl.ei.ito.cntFileService.CntFilePortType;
//import jp.gecapital.www.wsdl.ei.ito.cntFileService.CntFileService;
//import jp.gecapital.www.wsdl.ei.ito.cntFileService.CntFileServiceLocator;
import jp.co.gesc.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.ito.cntfile.CntFileDtUpdOutType;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.ibm.ws.webservices.engine.client.Stub;

/**
*
* File Name: ShiharaiSakiPdfServiceImpl.java (PDFで契約書を出力)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*　  1.0       2012/10/15  	   Jiangmq    　新規作成
*　  2.0       2013/11/25  	   sunjiayang   GEA2_SECOND　GUの作成
*	 3.0	   2014/04/08	   Jiangmq		GEA3-SECOND No.28:デジタル契約書出力ステータスをITOへ反映
*	 4.0	   2014/06/11  	   sunjiayang   S0140034　デジ契約、約款テキスト対応
*	 5.0	   2014/07/22  	   sunjiayang   GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）
*	 6.0	   2014/07/29  	   sunjiayang   GEA3_SECOND No.26:ローンDC＆個人事業主DC
*	 7.0	   2015/08/10	   ShanYi		WebService 
*-----------------------------------------------------------
**/
public class KeiyakuSyoPdfServiceImpl implements KeiyakuSyoPdfService {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(this.getClass());

	private SvfSingleService svfService;
	//Add 20150810 start.
	private WebserviceManager webserviceManager;
	//Add 20150810 end.
	/**
	 * <p>１つのお取扱店明細を出力、PDFファイルを作成</p>
	 * 
	 * @param pdfPath					作成したPDFファイルのディレクトリ
	 * @param userID					ログインユーザID
	 * @param ankSvKsnymd				サーバ更新日付
	 * @param a031vo					契約書出力用情報
	 * @return 出力するＰＤＦファイルのパス(すべで、選択したの契約書がありませんの場合,return "")		
	 */
	// Mod by sunjiayang for 無効コード削除 2013/12/04
	public String createPdfFile(String pdfPath, String userID, A031VO a031vo) {
		logger.debug("Start : createPdfFile()");
		
		//ADD 2014/04/10 Jiangmq For GEA3-SECOND No.28 Start
		ContractPrintHistoryVO contractPrintHistoryVO = new ContractPrintHistoryVO();
		//整理番号セット
		contractPrintHistoryVO.setAnkseino(a031vo.getAplNo());
		//GUフラグセット
		if ("1".equals(a031vo.getKaiyakuFlg())) {
			contractPrintHistoryVO.setIsGUcd(SystemConstant.CONTRACT_GU_FLG_ISGU);
		} else {
			contractPrintHistoryVO.setIsGUcd(SystemConstant.CONTRACT_GU_FLG_ISNOTGU);
		}
		//社外の場合、ITOのWEBSERVICEへ更新します
		if (!"1".equals(a031vo.getSanyoAgent())) {
			sendGuInfoToIto(contractPrintHistoryVO);
		}
		//ADD 2014/04/10 Jiangmq For GEA3-SECOND No.28 End
		
		//ＳＶＦの初期化
		svfService.initialize(userID);
		String svfFormName = "";
//Mod by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 Start
		//Mod by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定 2014/01/09 Start
		//フォームのページ
		String Spage = setPage(a031vo);
		//表示用ページ
//		String Spage_hyouji = "";
//		if ("1".equals(a031vo.getPdfdistinguish()) && "1".equals(a031vo.getKaiyakuFlg())) {
//			//svf.propertiesから、SVFのフォーム名を取得します
//			//svfFormName = SvfPropertyUtil.getInstance().getPropertyString(SystemConstant.SVF_KEIYAKUSYODISTINGUISH_FORM_NAME_KEY);
//			//出力PDFファイルをSVFに設定します
//			//svfService.VrSetSpoolFileName2(pdfPath, userID, SystemConstant.SVF_KEIYAKUSYODISTINGUISH_FORM_NAME_KEY);
//			
//			Spage = SystemConstant.SVF_PAGE_TEN;
//			Spage_hyouji = SystemConstant.SVF_HYOUJI_PAGE_TEN;
//		} else if(!"1".equals(a031vo.getPdfdistinguish()) && "1".equals(a031vo.getKaiyakuFlg())){
//			//svf.propertiesから、SVFのフォーム名を取得します
//			//svfFormName = SvfPropertyUtil.getInstance().getPropertyString(SystemConstant.SVF_KEIYAKUSYO_FORM_NAME_KEY);
//			//出力PDFファイルをSVFに設定します
//			//svfService.VrSetSpoolFileName2(pdfPath, userID, SystemConstant.SVF_KEIYAKUSYO_FORM_NAME_KEY);
//			Spage = SystemConstant.SVF_PAGE_SIX;
//			Spage_hyouji = SystemConstant.SVF_HYOUJI_PAGE_SIX;
//		} else if("1".equals(a031vo.getPdfdistinguish()) && !"1".equals(a031vo.getKaiyakuFlg())){
//			Spage = SystemConstant.SVF_PAGE_EIGHT;
//			Spage_hyouji = SystemConstant.SVF_HYOUJI_PAGE_EIGHT;
//		} else if(!"1".equals(a031vo.getPdfdistinguish()) && !"1".equals(a031vo.getKaiyakuFlg())){
//			Spage = SystemConstant.SVF_PAGE_FOUR;
//			Spage_hyouji = SystemConstant.SVF_HYOUJI_PAGE_FOUR;
//		}
//		a031vo.setSpage_hyouji(Spage_hyouji);
		//Mod by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定 2014/01/09 End
//Mod by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 End
		
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/11 Start
		//個人の場合、下記のページを表示します
		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
			//svf.propertiesから、SVFのフォーム名を取得します
			svfFormName = SvfPropertyUtil.getInstance().getPropertyString(SystemConstant.SVF_KOJINKEIYAKUSYODISTINGUISH_FORM_NAME_KEY);
			
			//出力PDFファイルをSVFに設定します
			svfService.VrSetSpoolFileName2(pdfPath, userID, SystemConstant.SVF_KOJINKEIYAKUSYODISTINGUISH_FORM_NAME_KEY);
	    //法人の場合、下記のページを表示します	
		} else {
			//svf.propertiesから、SVFのフォーム名を取得します
			svfFormName = SvfPropertyUtil.getInstance().getPropertyString(SystemConstant.SVF_KEIYAKUSYODISTINGUISH_FORM_NAME_KEY);
			
			//出力PDFファイルをSVFに設定します
			svfService.VrSetSpoolFileName2(pdfPath, userID, SystemConstant.SVF_KEIYAKUSYODISTINGUISH_FORM_NAME_KEY);
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/11 End
		
		//SVFのフォームを設定します
		svfService.VrSetForm(svfFormName, SystemConstant.MODE_REPORTWRITER);
		//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/24 Start
		if("1".equals(a031vo.getPdfcoverFlg())){
			ouputPDFKapaPage(a031vo);
		}
		//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/24 End
		// PDFファイルを出力
		ouputPDF(a031vo);
		if ("1".equals(a031vo.getPdfdistinguish())) {
			//PDFファイルを出力
			ouputPDFDistinguish(a031vo);
		}
		//Add by JiangHaoRan for GEA2_SECOND GUの作成 解約書出力 Start
		if ("1".equals(a031vo.getKaiyakuFlg())) {
			// 解約書出力
			ouputPDFKayiyaku(a031vo);
		}
		//Add by JiangHaoRan for GEA2_SECOND GUの作成 解約書出力 End
		//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/24 Start
		if("1".equals(a031vo.getPdfstoreFlg())){
			ouputPDFStoreControl(a031vo);
		}
		//Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/24 End
		//Add by sunjiayang for GEA2_SECOND GUの作成 出力ページ設定
		svfService.VrPage(Spage);
		//設定完了のフォームを吐き出す
		svfService.VrEndRecord();
		svfService.VrPrint();
		
		//合わせてSVFの終了処理を行う
		svfService.close();

		logger.debug("Finish: createPdfFile()");
		return svfService.getFileName();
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
	//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/24 Start	
	private void ouputPDFKapaPage (A031VO a031vo) {
		SvfPropertyUtil config = SvfPropertyUtil.getInstance();
		//カバーページ Start
		String Kabapage = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Kabapage.jpeg";
		svfService.VrsOut("Kabapage", Kabapage);
		
		String storeNm = a031vo.getStoreNm();
		String applicantKanjiNm = a031vo.getApplicantKanjiNm();
		
		if(storeNm.length() > 26){
			svfService.VrsOut("ストア名_l","取扱店　"+storeNm);
		} else if (storeNm.length() <= 26){
			svfService.VrsOut("ストア名_b","取扱店　"+storeNm);
		}
		
		if(applicantKanjiNm.length() > 24 && applicantKanjiNm.length() <= 30){
			//個人の場合
			if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
				svfService.VrsOut("契約者名_l",applicantKanjiNm+"　様");
			//法人の場合	
			} else {
				svfService.VrsOut("契約者名_l",applicantKanjiNm+"　御中");
			}
		} else if (applicantKanjiNm.length() < 24){
			
			//個人の場合
			if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
				svfService.VrsOut("契約者名_b_blank",applicantKanjiNm+"　様");
			//法人の場合	
			} else {
				svfService.VrsOut("契約者名_b_blank",applicantKanjiNm+"　御中");
			}
		} else if (applicantKanjiNm.length() == 24){
			//個人の場合
			if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
				svfService.VrsOut("契約者名_b",applicantKanjiNm+"　様");
			//法人の場合	
			} else {
				svfService.VrsOut("契約者名_b",applicantKanjiNm+"　御中");
			}
		} else if (applicantKanjiNm.length() > 30){
			//個人の場合
			if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
				svfService.VrsOut("契約者名_b_over",applicantKanjiNm+"　様");
			//法人の場合	
			} else {
				svfService.VrsOut("契約者名_b_over",applicantKanjiNm+"　御中");
			}
		}
			
			
		//カバーページ End
		
	}
	//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/24 End
	
	private void ouputPDF (A031VO a031vo) {
		SvfPropertyUtil config = SvfPropertyUtil.getInstance();
		
		//ページ１ Start
		/** リース契約書(主要事項)　イメージ背景が作成する*/
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
		String Risukeyiyakujyo = "";
		//個人の場合
		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
			Risukeyiyakujyo = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Risukeyiyakujyo_kojin.jpeg";
		//法人の場合	
		} else {
			Risukeyiyakujyo = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Risukeyiyakujyo.jpeg";
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End		
		svfService.VrsOut("Risukeyiyakujyo", Risukeyiyakujyo);
		svfService.VrsOut("頁数1","1/"+a031vo.getSpage_hyouji());
		if ("1".equals(a031vo.getSanyoAgent())) {
			//社内
			svfService.VrsOut("契約書識別","Ｂ");
		}else {
			//社外
			svfService.VrsOut("契約書識別","Ａ");  			
		}
		// 解約契約番号
		svfService.VrsOut("前契約番号", a031vo.getGu_ankkeino1());
		svfService.VrsOut("営業部Ｃ1",a031vo.getSaledeptCd());
		svfService.VrsOut("営業部名1",a031vo.getSaledeptNm());
		svfService.VrsOut("承認番号1",a031vo.getSyoninBango());
		//svfService.VrsOut("住所所在地カナ1",a031vo.getTinsyakuAddressKana() + a031vo.getTinsyakuAddressKanaIka());
		svfService.VrsOut("郵便番号1",NumberUtil.editPostNo(a031vo.getTinsyakuPostNo()));
		svfService.VrsOut("住所所在地漢字1",a031vo.getTinsyakuAddressKanzi() + a031vo.getTinsyakuAddressKanziIka());
	// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 Start
	//		String KEIYAKUSYO = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_3 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_4 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_5 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_6 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_7 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_8 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_9 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_10 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_11 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_12 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_13 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_14 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_15 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		String KEIYAKUSYO1_1_16 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
	//		svfService.VrsOut("KEIYAKUSYO", KEIYAKUSYO);
	//		svfService.VrsOut("KEIYAKUSYO1_1_1", KEIYAKUSYO1_1_1);
	//		svfService.VrsOut("KEIYAKUSYO1_1_2", KEIYAKUSYO1_1_2);
	//		svfService.VrsOut("KEIYAKUSYO1_1_3", KEIYAKUSYO1_1_3);
	//		svfService.VrsOut("KEIYAKUSYO1_1_4", KEIYAKUSYO1_1_4);
	//		svfService.VrsOut("KEIYAKUSYO1_1_5", KEIYAKUSYO1_1_5);
	//		svfService.VrsOut("KEIYAKUSYO1_1_6", KEIYAKUSYO1_1_6);
	//		svfService.VrsOut("KEIYAKUSYO1_1_7", KEIYAKUSYO1_1_7);
	//		svfService.VrsOut("KEIYAKUSYO1_1_8", KEIYAKUSYO1_1_8);
	//		svfService.VrsOut("KEIYAKUSYO1_1_9", KEIYAKUSYO1_1_9);
	//		svfService.VrsOut("KEIYAKUSYO1_1_10", KEIYAKUSYO1_1_10);
	//		svfService.VrsOut("KEIYAKUSYO1_1_11", KEIYAKUSYO1_1_11);
	//		svfService.VrsOut("KEIYAKUSYO1_1_12", KEIYAKUSYO1_1_12);
	//		svfService.VrsOut("KEIYAKUSYO1_1_13", KEIYAKUSYO1_1_13);
	//		svfService.VrsOut("KEIYAKUSYO1_1_14", KEIYAKUSYO1_1_14);
	//		svfService.VrsOut("KEIYAKUSYO1_1_15", KEIYAKUSYO1_1_15);
	//		svfService.VrsOut("KEIYAKUSYO1_1_16", KEIYAKUSYO1_1_16);
	// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 Start
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/11 Start
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){
			if ("1".equals(a031vo.getCorporatedesignationbacls())) {
				//svfService.VrsOut("商号カナ1",a031vo.getTinsyakuZyogoKana() + ") " + a031vo.getTinsyakuMosikomiKana());
				svfService.VrsOut("商号漢字1",a031vo.getTinsyakuZyogoKanzi() + "　" + a031vo.getTinsyakuMosikomiKanzi());
			} else if ("2".equals(a031vo.getCorporatedesignationbacls())) {
				//svfService.VrsOut("商号カナ1",a031vo.getTinsyakuMosikomiKana() + " (" + a031vo.getTinsyakuZyogoKana());
				svfService.VrsOut("商号漢字1",a031vo.getTinsyakuMosikomiKanzi() + "　" + a031vo.getTinsyakuZyogoKanzi());
			} else {
				//svfService.VrsOut("商号カナ1",a031vo.getTinsyakuMosikomiKana());
				svfService.VrsOut("商号漢字1",a031vo.getTinsyakuMosikomiKanzi());
			}
			
			svfService.VrsOut("役職名1",a031vo.getYakusyokuKana());
			svfService.VrsOut("代表者名1",a031vo.getYakusyokuKanzi());
			svfService.VrsOut("電話番号1",a031vo.getTinsyakuTel());
		} else {
			svfService.VrsOut("屋号",a031vo.getSyakukinmuKanzi());
			svfService.VrsOut("勤務先住所以下名",a031vo.getSyakukinmuAddressKanzi()+a031vo.getSyakukinmuAddressKanziIka());
			svfService.VrsOut("勤務先郵便番号",a031vo.getSyakukinmuPostNo());
			if(a031vo.getSyakukinmuTel()!=null){
				svfService.VrsOut("勤務先本代電話番号", a031vo.getSyakukinmuTel());
			} else {
				svfService.VrsOut("勤務先本代電話番号", "");
			}
			
			if(a031vo.getSyakukinmuTel()!=null && !"".equals(a031vo.getSyakukinmuTel())){
				String[] arrySyakukinmuTel = a031vo.getSyakukinmuTel().split("-");
				for (int index = 0; index < arrySyakukinmuTel.length; index++) {
					if (index == 3) {break;}
					svfService.VrsOut("勤務先本代電話番号-" + (index + 1)+"_1", arrySyakukinmuTel[index]);
				}
			} else {
				svfService.VrsOut("勤務先本代電話番号-1_1",  "");
				svfService.VrsOut("勤務先本代電話番号-2_1",  "");
				svfService.VrsOut("勤務先本代電話番号-3_1",  "");
			}
			
			if(a031vo.getTinsyakuTel()!=null && !"".equals(a031vo.getTinsyakuTel())){
				String[] arryTinsyakuTel = a031vo.getTinsyakuTel().split("-");
				for (int index = 0; index < arryTinsyakuTel.length; index++) {
					if (index == 3) {break;}
					svfService.VrsOut("電話番号-" + (index + 1)+"_1", arryTinsyakuTel[index]);
				}
			} else {
				svfService.VrsOut("電話番号-1_1",  "");
				svfService.VrsOut("電話番号-2_1",  "");
				svfService.VrsOut("電話番号-3_1",  "");
			}
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/11 End
		if (a031vo.getHosyo1PostNo()!=null) {
			for (int index = 0; index < a031vo.getHosyo1PostNo().length(); index ++) {
				switch (index) {
					case 0:
						svfService.VrsOut("保証人1郵便番号1",a031vo.getHosyo1PostNo().substring(index, index + 1));
					break;
					case 1:
						svfService.VrsOut("保証人1郵便番号2",a031vo.getHosyo1PostNo().substring(index, index + 1));
					break;
					case 2:
						svfService.VrsOut("保証人1郵便番号3",a031vo.getHosyo1PostNo().substring(index, index + 1));
					break;
					case 3:
						svfService.VrsOut("保証人1郵便番号4",a031vo.getHosyo1PostNo().substring(index, index + 1));
					break;
					case 4:
						svfService.VrsOut("保証人1郵便番号5",a031vo.getHosyo1PostNo().substring(index, index + 1));
					break;
					case 5:
						svfService.VrsOut("保証人1郵便番号6",a031vo.getHosyo1PostNo().substring(index, index + 1));
					break;
					case 6:
						svfService.VrsOut("保証人1郵便番号7",a031vo.getHosyo1PostNo().substring(index, index + 1));
					break;
				
				}
			}
		}
		svfService.VrsOut("保証人1住所所在地漢字1",a031vo.getHosyo1AddressKanzi() + "　" + a031vo.getHosyo1AddressKanziIka());
		if ("".equals(a031vo.getHosyo1Tel()) || a031vo.getHosyo1Tel() == null) {
			svfService.VrsOut("保証人1自宅電話番号", "    -    -    ");
		} else {
			String[] arryHosyo1Tel = a031vo.getHosyo1Tel().split("-");
			for (int index = 0; index < arryHosyo1Tel.length; index++) {
				if (index == 3) {break;}
				svfService.VrsOut("保証人1自宅電話番号-" + (index + 1), arryHosyo1Tel[index]);
			}
			svfService.VrsOut("保証人1自宅電話番号", a031vo.getHosyo1Tel());
		}
		if (a031vo.getHosyo2PostNo()!=null) {
			for (int index = 0; index < a031vo.getHosyo2PostNo().length(); index ++) {
				switch (index) {
					case 0:
						svfService.VrsOut("保証人2郵便番号1",a031vo.getHosyo2PostNo().substring(index, index + 1));
					break;
					case 1:
						svfService.VrsOut("保証人2郵便番号2",a031vo.getHosyo2PostNo().substring(index, index + 1));
					break;
					case 2:
						svfService.VrsOut("保証人2郵便番号3",a031vo.getHosyo2PostNo().substring(index, index + 1));
					break;
					case 3:
						svfService.VrsOut("保証人2郵便番号4",a031vo.getHosyo2PostNo().substring(index, index + 1));
					break;
					case 4:
						svfService.VrsOut("保証人2郵便番号5",a031vo.getHosyo2PostNo().substring(index, index + 1));
					break;
					case 5:
						svfService.VrsOut("保証人2郵便番号6",a031vo.getHosyo2PostNo().substring(index, index + 1));
					break;
					case 6:
						svfService.VrsOut("保証人2郵便番号7",a031vo.getHosyo2PostNo().substring(index, index + 1));
					break;
				
				}
			}
		}
		svfService.VrsOut("保証人2住所所在地漢字1",a031vo.getHosyo2AddressKanzi() + "　" + a031vo.getHosyo2AddressKanziIka());
		if ("".equals(a031vo.getHosyo2Tel()) || a031vo.getHosyo2Tel() == null) {
			svfService.VrsOut("保証人2自宅電話番号", "    -    -    ");
		} else {
			String[] arryHosyo2Tel = a031vo.getHosyo2Tel().split("-");
			for (int index = 0; index < arryHosyo2Tel.length; index++) {
				if (index == 3) {break;}
				svfService.VrsOut("保証人2自宅電話番号-" + (index + 1), arryHosyo2Tel[index]);
			}
			svfService.VrsOut("保証人2自宅電話番号", a031vo.getHosyo2Tel());
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/26 Start
		svfService.VrsOut("物件情報1物件名1",a031vo.getBuken1Nm());
		svfService.VrsOut("物件情報1メーカー名1",a031vo.getBuken1MakerNm());
		svfService.VrsOut("物件情報1型式1",a031vo.getBuken1Katasiki());
		svfService.VrsOut("物件情報1製造番号1",a031vo.getBuken1MakeBango());
		svfService.VrsOut("物件情報1台数1",a031vo.getBuken1Daisu());
		svfService.VrsOut("物件情報1設置先住所郵便番号1", editBukkenAddressPostNo(a031vo,a031vo.getBuken1Kubun(),a031vo.getBuken1PostNo()));
		svfService.VrsOut("物件情報1設置先住所1", editBukkenAddress(a031vo,a031vo.getBuken1Kubun(),a031vo.getBuken1instalationmunicipalityKanjiNm(),a031vo.getBuken1AddressIka()));
		svfService.VrsOut("物件情報1設置先住所1-1","TEL:       -       -       ");
		
		svfService.VrsOut("物件情報2物件名1",a031vo.getBuken2Nm());
		svfService.VrsOut("物件情報2メーカー名1",a031vo.getBuken2MakerNm());
		svfService.VrsOut("物件情報2型式1",a031vo.getBuken2Katasiki());
		svfService.VrsOut("物件情報2製造番号1",a031vo.getBuken2MakeBango());
		svfService.VrsOut("物件情報2台数1",a031vo.getBuken2Daisu());
		svfService.VrsOut("物件情報2設置先住所郵便番号1", editBukkenAddressPostNo(a031vo,a031vo.getBuken2Kubun(),a031vo.getBuken2PostNo()));
		svfService.VrsOut("物件情報2設置先住所1", editBukkenAddress(a031vo,a031vo.getBuken2Kubun(),a031vo.getBuken2instalationmunicipalityKanjiNm(),a031vo.getBuken2AddressIka()));
		svfService.VrsOut("物件情報2設置先住所1-1","TEL:       -       -       ");
		
		svfService.VrsOut("物件情報3物件名1",a031vo.getBuken3Nm());
		svfService.VrsOut("物件情報3メーカー名1",a031vo.getBuken3MakerNm());
		svfService.VrsOut("物件情報3型式1",a031vo.getBuken3Katasiki());
		svfService.VrsOut("物件情報3製造番号1",a031vo.getBuken3MakeBango());
		svfService.VrsOut("物件情報3台数1",a031vo.getBuken3Daisu());
		svfService.VrsOut("物件情報3設置先住所郵便番号1", editBukkenAddressPostNo(a031vo,a031vo.getBuken3Kubun(),a031vo.getBuken3PostNo()));
		svfService.VrsOut("物件情報3設置先住所1", editBukkenAddress(a031vo,a031vo.getBuken3Kubun(),a031vo.getBuken3instalationmunicipalityKanjiNm(),a031vo.getBuken3AddressIka()));
		svfService.VrsOut("物件情報3設置先住所1-1","TEL:       -       -       ");
		
		svfService.VrsOut("物件情報4物件名1",a031vo.getBuken4Nm());
		svfService.VrsOut("物件情報4メーカー名1",a031vo.getBuken4MakerNm());
		svfService.VrsOut("物件情報4型式1",a031vo.getBuken4Katasiki());
		svfService.VrsOut("物件情報4製造番号1",a031vo.getBuken4MakeBango());
		svfService.VrsOut("物件情報4台数1",a031vo.getBuken4Daisu());
		svfService.VrsOut("物件情報4設置先住所郵便番号1", editBukkenAddressPostNo(a031vo,a031vo.getBuken4Kubun(),a031vo.getBuken4PostNo()));
		svfService.VrsOut("物件情報4設置先住所1", editBukkenAddress(a031vo,a031vo.getBuken4Kubun(),a031vo.getBuken4instalationmunicipalityKanjiNm(),a031vo.getBuken4AddressIka()));
		svfService.VrsOut("物件情報4設置先住所1-1","TEL:       -       -       ");
		
		svfService.VrsOut("物件情報5物件名1",a031vo.getBuken5Nm());
		svfService.VrsOut("物件情報5メーカー名1",a031vo.getBuken5MakerNm());
		svfService.VrsOut("物件情報5型式1",a031vo.getBuken5Katasiki());
		svfService.VrsOut("物件情報5製造番号1",a031vo.getBuken5MakeBango());
		svfService.VrsOut("物件情報5台数1",a031vo.getBuken5Daisu());
		svfService.VrsOut("物件情報5設置先住所郵便番号1", editBukkenAddressPostNo(a031vo,a031vo.getBuken5Kubun(),a031vo.getBuken5PostNo()));
		svfService.VrsOut("物件情報5設置先住所1", editBukkenAddress(a031vo,a031vo.getBuken5Kubun(),a031vo.getBuken5instalationmunicipalityKanjiNm(),a031vo.getBuken5AddressIka()));
		svfService.VrsOut("物件情報5設置先住所1-1","TEL:       -       -       ");
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/26 End	
		svfService.VrsOut("契約条件月額リース料税抜1","1".equals(a031vo.getNoMoneyFlg()) ? "" : a031vo.getKeiyakuZyoukenLeaseMonth());
		svfService.VrsOut("契約条件リース期間1",a031vo.getKeiyakuZyoukenLeaseTime());
		// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
		if(a031vo.getSecomEmFlg().equals("1")){
			//個人の場合
			if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
				svfService.VrsOut("特約51",SystemConstant.SECOM_EM_1);
				svfService.VrsOut("特約52",SystemConstant.SECOM_EM_2);
			//法人の場合
			}else{
				svfService.VrsOut("特約21",SystemConstant.SECOM_EM_1);
				svfService.VrsOut("特約22",SystemConstant.SECOM_EM_2);
			}
		}
		// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
		svfService.VrsOut("取扱店ストア名称1",a031vo.getStoreNm());
		svfService.VrsOut("取扱店ストア担当者1",a031vo.getStoreTantouNm());
		svfService.VrsOut("取扱店ストアコード1",a031vo.getStoreCd());
		svfService.VrsOut("取扱店郵便番号1",NumberUtil.editPostNo(a031vo.getPostCd()));
		svfService.VrsOut("取扱店住所1",a031vo.getAddress() + "　" + a031vo.getAddressIka());
		if (a031vo.getTelphone() != null) {
			svfService.VrsOut("取扱店電話番号1",a031vo.getTelphone().replaceAll(" ", "-"));
		}
		svfService.VrsOut("バージョン1",a031vo.getVersion());
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 Start		
//		String KEIYAKUSYOP1_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO1.bmp";
//		String KEIYAKUSYOP1_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO1.bmp";
//		String KEIYAKUSYOP1_3 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO2.bmp";
//		String KEIYAKUSYOP1_4 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO3.bmp";
//		svfService.VrsOut("KEIYAKUSYOP1_1", KEIYAKUSYOP1_1);
//		svfService.VrsOut("KEIYAKUSYOP1_2", KEIYAKUSYOP1_2);
//		svfService.VrsOut("KEIYAKUSYOP1_3", KEIYAKUSYOP1_3);
//		svfService.VrsOut("KEIYAKUSYOP1_4", KEIYAKUSYOP1_4);
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 End
		//ページ１ End
		
		//ページ２ Start
		/** リ　ー　ス　契　約　書（契　約　内　容）　イメージ背景が作成する*/
		String Moshikominayiyou_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikominayiyou_1.jpeg";
		svfService.VrsOut("Moshikominayiyou_1", Moshikominayiyou_1);
		//Add by sunjiayang for S0140034　デジ契約、約款テキスト対応 2014/06/11 Start
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 Start
		String Moshikominayiyou_1_bottom = "";
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){
			Moshikominayiyou_1_bottom = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikominayiyou_1_bottom.jpeg";
		//個人の場合	
		} else {
			Moshikominayiyou_1_bottom = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikominayiyou_1_bottom_kojin.jpeg";
		}
		svfService.VrsOut("Moshikominayiyou_1_bottom", Moshikominayiyou_1_bottom);
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 End
		//Add by sunjiayang for S0140034　デジ契約、約款テキスト対応 2014/06/11 End
		svfService.VrsOut("頁数2","2/"+a031vo.getSpage_hyouji());
		svfService.VrsOut("営業部Ｃ2",a031vo.getSaledeptCd());
		svfService.VrsOut("承認番号2",a031vo.getSyoninBango());
		if ("1".equals(a031vo.getCorporatedesignationbacls())) {
			svfService.VrsOut("商号漢字2",a031vo.getTinsyakuZyogoKanzi() + "　" + a031vo.getTinsyakuMosikomiKanzi());
		} else if ("2".equals(a031vo.getCorporatedesignationbacls())) {
			svfService.VrsOut("商号漢字2",a031vo.getTinsyakuMosikomiKanzi() + "　" + a031vo.getTinsyakuZyogoKanzi());
		} else {
			svfService.VrsOut("商号漢字2",a031vo.getTinsyakuMosikomiKanzi());
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 Start
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){
			svfService.VrsOut("役職名2",a031vo.getYakusyokuKana());
			svfService.VrsOut("代表者名2",a031vo.getYakusyokuKanzi());
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 End
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 Start
//		String KEIYAKUSYOP2_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO1.bmp";
//		String KEIYAKUSYOP2_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO2.bmp";
//		String KEIYAKUSYOP2_3 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO3.bmp";
//		svfService.VrsOut("KEIYAKUSYOP2_1", KEIYAKUSYOP2_1);
//		svfService.VrsOut("KEIYAKUSYOP2_2", KEIYAKUSYOP2_2);
//		svfService.VrsOut("KEIYAKUSYOP2_3", KEIYAKUSYOP2_3);
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 End
		//ページ２ End
		
		//ページ３ Start
		/** 個人情報の収集・利用・提供に関する同意条項　イメージ背景が作成する*/
		String Kojinjyouhou_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Kojinjyouhou_1.jpeg";
		svfService.VrsOut("Kojinjyouhou_1", Kojinjyouhou_1);
		//Add by sunjiayang for S0140034　デジ契約、約款テキスト対応 2014/06/11 Start
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 Start
		String Kojinjyouhou_1_bottom = "";
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){
			Kojinjyouhou_1_bottom = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikominayiyou_1_bottom.jpeg";
		//個人の場合	
		} else {
			Kojinjyouhou_1_bottom = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikominayiyou_1_bottom_kojin.jpeg";
		}
		svfService.VrsOut("Kojinjyouhou_1_bottom", Kojinjyouhou_1_bottom);
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 End
		//Add by sunjiayang for S0140034　デジ契約、約款テキスト対応 2014/06/11 End
		svfService.VrsOut("頁数3","3/"+a031vo.getSpage_hyouji());
		svfService.VrsOut("営業部Ｃ3",a031vo.getSaledeptCd());
		svfService.VrsOut("承認番号3",a031vo.getSyoninBango());
		if ("1".equals(a031vo.getCorporatedesignationbacls())) {
			svfService.VrsOut("商号漢字3",a031vo.getTinsyakuZyogoKanzi() + "　" + a031vo.getTinsyakuMosikomiKanzi());
		} else if ("2".equals(a031vo.getCorporatedesignationbacls())) {
			svfService.VrsOut("商号漢字3",a031vo.getTinsyakuMosikomiKanzi() + "　" + a031vo.getTinsyakuZyogoKanzi());
		} else {
			svfService.VrsOut("商号漢字3",a031vo.getTinsyakuMosikomiKanzi());
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 Start
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){
			svfService.VrsOut("役職名3",a031vo.getYakusyokuKana());
			svfService.VrsOut("代表者名3",a031vo.getYakusyokuKanzi());
		}
		//Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/25 End
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 Start
//		String KEIYAKUSYOP3_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO1.bmp";
//		String KEIYAKUSYOP3_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO2.bmp";
//		String KEIYAKUSYOP3_3 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO3.bmp";
//		svfService.VrsOut("KEIYAKUSYOP3_1", KEIYAKUSYOP3_1);
//		svfService.VrsOut("KEIYAKUSYOP3_2", KEIYAKUSYOP3_2);
//		svfService.VrsOut("KEIYAKUSYOP3_3", KEIYAKUSYOP3_3);
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 End
		//ページ３ End		
		//ページ４ Start
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 Start
//		String KEIYAKUSYOP4_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO4.bmp";
//		String KEIYAKUSYOP4_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO5.bmp";
//		String KEIYAKUSYOP4_3 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO6.bmp";
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 End
		/** 金融機関用　イメージ背景が作成する*/
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
		String Kinyuukikan = "";
		//個人の場合
		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
			Kinyuukikan = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Kinyuukikan_kojin.jpeg";
		//法人の場合	
		} else {
			Kinyuukikan = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Kinyuukikan.jpeg";
		}
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End
		svfService.VrsOut("Kinyuukikan", Kinyuukikan);
		svfService.VrsOut("頁数4","4/"+a031vo.getSpage_hyouji());
		svfService.VrsOut("営業部Ｃ4",a031vo.getSaledeptCd());
		svfService.VrsOut("承認番号4",a031vo.getSyoninBango());
		svfService.VrsOut("バージョン4",a031vo.getVersion());
		svfService.VrsOut("営業部名4",a031vo.getSaledeptNm());
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){
			//svfService.VrsOut("住所所在地カナ4",a031vo.getTinsyakuAddressKana() + a031vo.getTinsyakuAddressKanaIka());
			svfService.VrsOut("郵便番号4",NumberUtil.editPostNo(a031vo.getTinsyakuPostNo()));
			svfService.VrsOut("住所所在地漢字4",a031vo.getTinsyakuAddressKanzi() + a031vo.getTinsyakuAddressKanziIka());
			if ("1".equals(a031vo.getCorporatedesignationbacls())) {
				//svfService.VrsOut("商号カナ4",a031vo.getTinsyakuZyogoKana() + ") " + a031vo.getTinsyakuMosikomiKana());
				svfService.VrsOut("商号漢字4",a031vo.getTinsyakuZyogoKanzi() + "　" + a031vo.getTinsyakuMosikomiKanzi());
			} else if ("2".equals(a031vo.getCorporatedesignationbacls())) {
				//svfService.VrsOut("商号カナ4",a031vo.getTinsyakuMosikomiKana() + " (" + a031vo.getTinsyakuZyogoKana());
				svfService.VrsOut("商号漢字4",a031vo.getTinsyakuMosikomiKanzi() + "　" + a031vo.getTinsyakuZyogoKanzi());
			} else {
				//svfService.VrsOut("商号カナ4",a031vo.getTinsyakuMosikomiKana());
				svfService.VrsOut("商号漢字4",a031vo.getTinsyakuMosikomiKanzi());	
			}
			svfService.VrsOut("役職名4",a031vo.getYakusyokuKana());
			svfService.VrsOut("代表者名4",a031vo.getYakusyokuKanzi());
		//個人の場合
		} else {
			svfService.VrsOut("屋号4",a031vo.getSyakukinmuKanzi());
			svfService.VrsOut("自宅住所以下名4",a031vo.getTinsyakuAddressKanzi() + a031vo.getTinsyakuAddressKanziIka());
			svfService.VrsOut("契約者名4",a031vo.getApplicantKanjiNm());
			svfService.VrsOut("自宅郵便番号4",NumberUtil.editPostNo(a031vo.getTinsyakuPostNo()));
		}
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/11 End		
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 Start
//		svfService.VrsOut("KEIYAKUSYOP4_1", KEIYAKUSYOP4_1);
//		svfService.VrsOut("KEIYAKUSYOP4_2", KEIYAKUSYOP4_2);
//		svfService.VrsOut("KEIYAKUSYOP4_3", KEIYAKUSYOP4_3);
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 End
		//ページ４ End KEIYAKUSYO

// Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 Start
		//ページ 動産保険 Start
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
		String Dousanhoken = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Dousanhoken.jpeg";
		
		svfService.VrsOut("Dousanhoken", Dousanhoken);
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End
		
		String Dousanhoken_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikominayiyou_1.jpeg";
		svfService.VrsOut("Dousanhoken_1", Dousanhoken_1);
		
		svfService.VrsOut("動産保険_頁数5","5/"+a031vo.getSpage_hyouji());
		svfService.VrsOut("動産保険_営業部Ｃ5",a031vo.getSaledeptCd());
		svfService.VrsOut("動産保険_承認番号5",a031vo.getSyoninBango());
		//ページ 動産保険 End
// Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 End
	}
	private void ouputPDFDistinguish(A031VO a031vo) {
		SvfPropertyUtil config = SvfPropertyUtil.getInstance();
		//ページ５ Start
		/** リースお申込内容控え　イメージ背景が作成する*/
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
		String Moshikomonayiyou = "";
		//個人の場合
		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
			Moshikomonayiyou = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikomonayiyou_kojin.jpeg";
		//法人の場合	
		} else {
			Moshikomonayiyou = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikomonayiyou.jpeg";
		}
		svfService.VrsOut("Moshikomonayiyou", Moshikomonayiyou);
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End
		svfService.VrsOut("頁数5","5/"+a031vo.getSpage_hyouji());
		svfService.VrsOut("営業部Ｃ5",a031vo.getSaledeptCd());
		svfService.VrsOut("営業部名5",a031vo.getSaledeptNm());
		svfService.VrsOut("承認番号5",a031vo.getSyoninBango());
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){
			//svfService.VrsOut("住所所在地カナ5",a031vo.getTinsyakuAddressKana() + a031vo.getTinsyakuAddressKanaIka());
			svfService.VrsOut("郵便番号5",NumberUtil.editPostNo(a031vo.getTinsyakuPostNo()));
			svfService.VrsOut("住所所在地漢字5",a031vo.getTinsyakuAddressKanzi() + a031vo.getTinsyakuAddressKanziIka());
			if ("1".equals(a031vo.getCorporatedesignationbacls())) {
				//svfService.VrsOut("商号カナ5",a031vo.getTinsyakuZyogoKana() + ") " + a031vo.getTinsyakuMosikomiKana());
				svfService.VrsOut("商号漢字5",a031vo.getTinsyakuZyogoKanzi() + "　" + a031vo.getTinsyakuMosikomiKanzi());
			} else if ("2".equals(a031vo.getCorporatedesignationbacls())) {
				//svfService.VrsOut("商号カナ5",a031vo.getTinsyakuMosikomiKana() + " (" + a031vo.getTinsyakuZyogoKana());
				svfService.VrsOut("商号漢字5",a031vo.getTinsyakuMosikomiKanzi() + "　" + a031vo.getTinsyakuZyogoKanzi());
			} else {
				//svfService.VrsOut("商号カナ5",a031vo.getTinsyakuMosikomiKana());
				svfService.VrsOut("商号漢字5",a031vo.getTinsyakuMosikomiKanzi());
			}
			svfService.VrsOut("電話番号5",a031vo.getTinsyakuTel());
		//個人の場合
		} else {
			svfService.VrsOut("屋号5",a031vo.getSyakukinmuKanzi());
			svfService.VrsOut("勤務先住所以下名5",a031vo.getSyakukinmuAddressKanzi()+a031vo.getSyakukinmuAddressKanziIka());
			svfService.VrsOut("勤務先郵便番号5",a031vo.getSyakukinmuPostNo());
			svfService.VrsOut("契約者名5",a031vo.getApplicantKanjiNm());
			if(a031vo.getSyakukinmuTel()!=null){
				svfService.VrsOut("勤務先本代電話番号5", a031vo.getSyakukinmuTel());
			} else {
				svfService.VrsOut("勤務先本代電話番号5", "");
			}
		}
		svfService.VrsOut("物件情報1物件名5",a031vo.getBuken1Nm());
		svfService.VrsOut("物件情報1メーカー名5",a031vo.getBuken1MakerNm());
		svfService.VrsOut("物件情報1型式5",a031vo.getBuken1Katasiki());
		svfService.VrsOut("物件情報1製造番号5",a031vo.getBuken1MakeBango());
		svfService.VrsOut("物件情報1台数5",a031vo.getBuken1Daisu());
		svfService.VrsOut("物件情報1設置先住所郵便番号5", editBukkenAddressPostNo(a031vo,a031vo.getBuken1Kubun(),a031vo.getBuken1PostNo()));
		svfService.VrsOut("物件情報1設置先住所5", editBukkenAddress(a031vo,a031vo.getBuken1Kubun(),a031vo.getBuken1instalationmunicipalityKanjiNm(),a031vo.getBuken1AddressIka()));
		svfService.VrsOut("物件情報1設置先住所5-1","TEL:       -       -       ");
		
		svfService.VrsOut("物件情報2物件名5",a031vo.getBuken2Nm());
		svfService.VrsOut("物件情報2メーカー名5",a031vo.getBuken2MakerNm());
		svfService.VrsOut("物件情報2型式5",a031vo.getBuken2Katasiki());
		svfService.VrsOut("物件情報2製造番号5",a031vo.getBuken2MakeBango());
		svfService.VrsOut("物件情報2台数5",a031vo.getBuken2Daisu());
		svfService.VrsOut("物件情報2設置先住所郵便番号5", editBukkenAddressPostNo(a031vo,a031vo.getBuken2Kubun(),a031vo.getBuken2PostNo()));
		svfService.VrsOut("物件情報2設置先住所5", editBukkenAddress(a031vo,a031vo.getBuken2Kubun(),a031vo.getBuken2instalationmunicipalityKanjiNm(),a031vo.getBuken2AddressIka()));
		svfService.VrsOut("物件情報2設置先住所5-1","TEL:       -       -       ");
		
		svfService.VrsOut("物件情報3物件名5",a031vo.getBuken3Nm());
		svfService.VrsOut("物件情報3メーカー名5",a031vo.getBuken3MakerNm());
		svfService.VrsOut("物件情報3型式5",a031vo.getBuken3Katasiki());
		svfService.VrsOut("物件情報3製造番号5",a031vo.getBuken3MakeBango());
		svfService.VrsOut("物件情報3台数5",a031vo.getBuken3Daisu());
		svfService.VrsOut("物件情報3設置先住所郵便番号5", editBukkenAddressPostNo(a031vo,a031vo.getBuken3Kubun(),a031vo.getBuken3PostNo()));
		svfService.VrsOut("物件情報3設置先住所5", editBukkenAddress(a031vo,a031vo.getBuken3Kubun(),a031vo.getBuken3instalationmunicipalityKanjiNm(),a031vo.getBuken3AddressIka()));
		svfService.VrsOut("物件情報3設置先住所5-1","TEL:       -       -       ");
		
		svfService.VrsOut("物件情報4物件名5",a031vo.getBuken4Nm());
		svfService.VrsOut("物件情報4メーカー名5",a031vo.getBuken4MakerNm());
		svfService.VrsOut("物件情報4型式5",a031vo.getBuken4Katasiki());
		svfService.VrsOut("物件情報4製造番号5",a031vo.getBuken4MakeBango());
		svfService.VrsOut("物件情報4台数5",a031vo.getBuken4Daisu());
		svfService.VrsOut("物件情報4設置先住所郵便番号5", editBukkenAddressPostNo(a031vo,a031vo.getBuken4Kubun(),a031vo.getBuken4PostNo()));
		svfService.VrsOut("物件情報4設置先住所5", editBukkenAddress(a031vo,a031vo.getBuken4Kubun(),a031vo.getBuken4instalationmunicipalityKanjiNm(),a031vo.getBuken4AddressIka()));		
		svfService.VrsOut("物件情報4設置先住所5-1","TEL:       -       -       ");
		
		svfService.VrsOut("物件情報5物件名5",a031vo.getBuken5Nm());
		svfService.VrsOut("物件情報5メーカー名5",a031vo.getBuken5MakerNm());
		svfService.VrsOut("物件情報5型式5",a031vo.getBuken5Katasiki());
		svfService.VrsOut("物件情報5製造番号5",a031vo.getBuken5MakeBango());
		svfService.VrsOut("物件情報5台数5",a031vo.getBuken5Daisu());
		svfService.VrsOut("物件情報5設置先住所郵便番号5", editBukkenAddressPostNo(a031vo,a031vo.getBuken5Kubun(),a031vo.getBuken5PostNo()));
		svfService.VrsOut("物件情報5設置先住所5", editBukkenAddress(a031vo,a031vo.getBuken5Kubun(),a031vo.getBuken5instalationmunicipalityKanjiNm(),a031vo.getBuken5AddressIka()));
		svfService.VrsOut("物件情報5設置先住所5-1","TEL:       -       -       ");
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End
		svfService.VrsOut("契約条件月額リース料税抜5",a031vo.getKeiyakuZyoukenLeaseMonth());
		svfService.VrsOut("契約条件リース期間5",a031vo.getKeiyakuZyoukenLeaseTime());
		// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
		if(a031vo.getSecomEmFlg().equals("1")){
			//個人の場合
			if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
				svfService.VrsOut("特約41",SystemConstant.SECOM_EM_1);
				svfService.VrsOut("特約42",SystemConstant.SECOM_EM_2);
			//法人の場合
			}else{
				svfService.VrsOut("特約11",SystemConstant.SECOM_EM_1);
				svfService.VrsOut("特約12",SystemConstant.SECOM_EM_2);
			}
		}
		// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
		svfService.VrsOut("取扱店ストア名称5",a031vo.getStoreNm());
		svfService.VrsOut("取扱店ストア担当者5",a031vo.getStoreTantouNm());
		svfService.VrsOut("取扱店ストアコード5",a031vo.getStoreCd());
		svfService.VrsOut("取扱店郵便番号5",NumberUtil.editPostNo(a031vo.getPostCd()));
		svfService.VrsOut("取扱店住所5",a031vo.getAddress() + "　" + a031vo.getAddressIka());
		if (a031vo.getTelphone() != null) {
			svfService.VrsOut("取扱店電話番号5",a031vo.getTelphone().replaceAll(" ", "-"));
		}
		svfService.VrsOut("バージョン5",a031vo.getVersion());
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 Start
//		String KEIYAKUSYOP5_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO7.bmp";
//		String KEIYAKUSYOP5_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO8.bmp";
//		String KEIYAKUSYOP5_3 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO9.bmp";
//		String KEIYAKUSYOP5_4 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO10.bmp";
//		String KEIYAKUSYOP5_5 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO10.bmp";
//		svfService.VrsOut("KEIYAKUSYOP5_1", KEIYAKUSYOP5_1);
//		svfService.VrsOut("KEIYAKUSYOP5_2", KEIYAKUSYOP5_2);
//		svfService.VrsOut("KEIYAKUSYOP5_3", KEIYAKUSYOP5_3);
//		svfService.VrsOut("KEIYAKUSYOP5_4", KEIYAKUSYOP5_4);
//		svfService.VrsOut("KEIYAKUSYOP5_5", KEIYAKUSYOP5_5);
//		String KEIYAKUSYO5_1_1 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO11.bmp";
//		String KEIYAKUSYO5_1_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO11.bmp";
//		String KEIYAKUSYO5_1_3 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO11.bmp";
//		String KEIYAKUSYO5_1_4 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO11.bmp";
//		String KEIYAKUSYO5_1_5 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO11.bmp";
//		String KEIYAKUSYO5_1_6 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO11.bmp";
//		String KEIYAKUSYO5_1_7 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO11.bmp";
//		String KEIYAKUSYO5_1_8 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
//		String KEIYAKUSYO5_1_9 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
//		String KEIYAKUSYO5_1_10 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
//		String KEIYAKUSYO5_1_11 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "\\image\\KEIYAKUSYO.bmp";
//		svfService.VrsOut("KEIYAKUSYO5_1_1", KEIYAKUSYO5_1_1);
//		svfService.VrsOut("KEIYAKUSYO5_1_2", KEIYAKUSYO5_1_2);
//		svfService.VrsOut("KEIYAKUSYO5_1_3", KEIYAKUSYO5_1_3);
//		svfService.VrsOut("KEIYAKUSYO5_1_4", KEIYAKUSYO5_1_4);
//		svfService.VrsOut("KEIYAKUSYO5_1_5", KEIYAKUSYO5_1_5);
//		svfService.VrsOut("KEIYAKUSYO5_1_6", KEIYAKUSYO5_1_6);
//		svfService.VrsOut("KEIYAKUSYO5_1_7", KEIYAKUSYO5_1_7);
//		svfService.VrsOut("KEIYAKUSYO5_1_8", KEIYAKUSYO5_1_8);
//		svfService.VrsOut("KEIYAKUSYO5_1_9", KEIYAKUSYO5_1_9);
//		svfService.VrsOut("KEIYAKUSYO5_1_10", KEIYAKUSYO5_1_10);
//		svfService.VrsOut("KEIYAKUSYO5_1_11", KEIYAKUSYO5_1_11);
// Del by sunjiayang for GEA2_SECOND GUの作成 SVFのフォーム名を取得とSVFに設定の削除 2013/11/25 End
		//ページ5 End
		//ページ6 Start
		/** リ　ー　ス　契　約　書（契　約　内　容）　イメージ背景が作成する*/
		String Moshikominayiyou_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Moshikominayiyou_2.jpeg";
		svfService.VrsOut("Moshikominayiyou_2", Moshikominayiyou_2);
		//Mod by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 Start
		svfService.VrsOut("頁数6","6/"+a031vo.getSpage_hyouji());
		//Mod by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 End
		svfService.VrsOut("営業部Ｃ6",a031vo.getSaledeptCd());
		svfService.VrsOut("承認番号6",a031vo.getSyoninBango());
		//ページ6 End
		//ページ7 Start
		/** 個人情報の収集・利用・提供に関する同意条項　イメージ背景が作成する*/
		String Kojinjyouhou_2 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Kojinjyouhou_2.jpeg";
		svfService.VrsOut("Kojinjyouhou_2", Kojinjyouhou_2);
		//Mod by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 Start
		svfService.VrsOut("頁数7","7/"+a031vo.getSpage_hyouji());
		//Mod by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 End
		svfService.VrsOut("営業部Ｃ7",a031vo.getSaledeptCd());
		svfService.VrsOut("承認番号7",a031vo.getSyoninBango());
		//ページ7 End
		//ページ8 Start
		/** 個人情報の収集・利用・提供に関する同意条項　イメージ背景が作成する*/
		String Kojinjyouhou_3 = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Kojinjyouhou_3.jpeg";
		svfService.VrsOut("Kojinjyouhou_3", Kojinjyouhou_3);
		//Mod by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 Start
		svfService.VrsOut("頁数8","8/"+a031vo.getSpage_hyouji());
		//Mod by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 End
		svfService.VrsOut("営業部Ｃ8",a031vo.getSaledeptCd());
		svfService.VrsOut("承認番号8",a031vo.getSyoninBango());
		//ページ8 End
	}
	//Add by sunjiayang for GEA2_SECOND GUの作成 2013/11/25 Start
	private void ouputPDFKayiyaku(A031VO a031vo) {
		SvfPropertyUtil config = SvfPropertyUtil.getInstance();
		
		SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
		logger.debug("SystemTime is:"+df.format(new Date()));
		// 2018/11/27 mod by gaoyangyang for 解約委任状削除 Start
		// ページ9 Start
//		/** 帳票_委任状 イメージ背景が作成する */
//		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
//		String Kayiyakuyininjyou = "";
//		//個人の場合
//		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
//			Kayiyakuyininjyou = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Kayiyakuyininjyou_kojin.jpeg";
//		//法人の場合
//		} else {
//			Kayiyakuyininjyou = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Kayiyakuyininjyou.jpeg";
//		}
//		svfService.VrsOut("Kayiyakuyininjyou", Kayiyakuyininjyou);
//		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End
//		if(("10").equals(a031vo.getSpage_hyouji()) || ("11").equals(a031vo.getSpage_hyouji())){
//			svfService.VrsOut("頁数9","9/"+a031vo.getSpage_hyouji());
//		} else {
//			svfService.VrsOut("頁数9","6/"+a031vo.getSpage_hyouji());
//		}
//		// 委任日(年)
//		svfService.VrsOut("委任日(年)", StringUtil.substring(df.format(new Date()), 0, 4));
//		// 委任日(月)
//		svfService.VrsOut("委任日(月)", StringUtil.substring(df.format(new Date()), 4, 6));
//		// 委任日(日)
//		svfService.VrsOut("委任日(日)", StringUtil.substring(df.format(new Date()), 6, 8));
//		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
//		//法人の場合
//		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){		
//			// 契約者住所
//			svfService.VrsOut("契約者住所", a031vo.getGu_knjjusho());
//			// 契約者商号
//			svfService.VrsOut("契約者商号", a031vo.getGu_knjkeinam().replaceFirst("　様", ""));
//			// 契約者役職名
//			svfService.VrsOut("役職名", a031vo.getYakusyokuKana());
//			// 契約者代表者名
//			svfService.VrsOut("契約者代表者名", a031vo.getYakusyokuKanzi());
//		//個人の場合
//		} else {
//			svfService.VrsOut("解約屋号",a031vo.getSyakukinmuKanzi());
//			svfService.VrsOut("解約自宅住所以下名",a031vo.getTinsyakuAddressKanzi() + a031vo.getTinsyakuAddressKanziIka());
//			svfService.VrsOut("解約契約者",a031vo.getApplicantKanjiNm());
//		}
//		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End
//		// 最終自動振替予定日(年)
//		svfService.VrsOut("最終自動振替予定日(年)", StringUtil.substring(a031vo.getGu_finalmonth(), 0, 4));
//		// 最終自動振替予定日(月)
//		svfService.VrsOut("最終自動振替予定日(月)", NumberUtil.toInt(StringUtil.substring(a031vo.getGu_finalmonth(), 4, 6)));
//		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
//		//法人の場合
//		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){	
//			// 契約者
//			svfService.VrsOut("契約者1", a031vo.getGu_knjkeinam());
//		} else {
//			// 契約者
//			svfService.VrsOut("解約屋号1", a031vo.getSyakukinmuKanzi());
//			// 契約者
//			svfService.VrsOut("解約契約者1", a031vo.getApplicantKanjiNm());
//		}
//		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End	
//		// 契約日(年)
//		svfService.VrsOut("契約日(年)", StringUtil.substring(a031vo.getGu_ankkeiymd(), 0, 4));
//		// 契約日(月)
//		svfService.VrsOut("契約日(月)", NumberUtil.toInt(StringUtil.substring(a031vo.getGu_ankkeiymd(), 4, 6)));
//		// 契約日(日)
//		svfService.VrsOut("契約日(日)", NumberUtil.toInt(StringUtil.substring(a031vo.getGu_ankkeiymd(), 6, 8)));
//		// 月額リース料（税別）
//		svfService.VrsOut("月額リース料（税別）/回数", a031vo.getGu_numgetgak() + "円/" + a031vo.getGu_numkeicnt() + "回");
//		// リース料総額（税別）
//		svfService.VrsOut("リース料総額（税別）", a031vo.getGu_cnt_amt().replaceAll(",", ""));
//		// 代表リース物件
//		svfService.VrsOut("代表リース物件", a031vo.getGu_knjhinnam());
//		// 解約契約番号
//		svfService.VrsOut("解約契約番号", a031vo.getGu_ankkeino1());
//		// 取扱店商号
//		svfService.VrsOut("取扱店商号", a031vo.getStoreNm());
//		// 取扱店ご担当名
//		svfService.VrsOut("取扱店ご担当名", a031vo.getStoreTantouNm());
//		// 取扱店所在地
//		svfService.VrsOut("取扱店所在地", a031vo.getAddress() + "　" + a031vo.getAddressIka());
//		// 取扱店電話番号
//		if (a031vo.getTelphone() != null) {
//			svfService.VrsOut("取扱店電話番号", a031vo.getTelphone().replaceAll(" ", "-"));
//		}
		// ページ9 End
		// 2018/11/27 mod by gaoyangyang for 解約委任状削除 End
		// ページ10 Start
		/** 帳票_解約申入書 イメージ背景が作成する* */
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
		String Kayiyakumoshikomi = "";
		//個人の場合
		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
			Kayiyakumoshikomi = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY)+ "image/Kayiyakumoshikomi_kojin.jpeg";
		//法人の場合
		} else {
			Kayiyakumoshikomi = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY)+ "image/Kayiyakumoshikomi.jpeg";
		}
		svfService.VrsOut("Kayiyakumoshikomi", Kayiyakumoshikomi);
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End
		// 2018/11/27 mod by gaoyangyang for 解約委任状削除 Start
		if(("10").equals(a031vo.getSpage_hyouji()) || ("9").equals(a031vo.getSpage_hyouji())){
		// 2018/11/27 mod by gaoyangyang for 解約委任状削除 End
			svfService.VrsOut("頁数10","9/"+a031vo.getSpage_hyouji());
		} else {
			svfService.VrsOut("頁数10","6/"+a031vo.getSpage_hyouji());
		}
		// 委任日(年)
		svfService.VrsOut("委任日1(年)", StringUtil.substring(df.format(new Date()), 0, 4));
		// 委任日(月)
		svfService.VrsOut("委任日1(月)", StringUtil.substring(df.format(new Date()), 4, 6));
		// 委任日(日)
		svfService.VrsOut("委任日1(日)", StringUtil.substring(df.format(new Date()), 6, 8));
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 Start
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){	
			// 契約者
			svfService.VrsOut("契約者2", a031vo.getGu_knjkeinam());
		} else {
			// 契約者
			svfService.VrsOut("解約屋号2", a031vo.getSyakukinmuKanzi());
			// 契約者
			svfService.VrsOut("解約契約者2", a031vo.getApplicantKanjiNm());
		}
		// Mod by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/17 End	
		// 契約日(年)
		svfService.VrsOut("契約日1(年)", StringUtil.substring(a031vo.getGu_ankkeiymd(), 0, 4));
		// 契約日(月)
		svfService.VrsOut("契約日1(月)", NumberUtil.toInt(StringUtil.substring(a031vo.getGu_ankkeiymd(), 4, 6)));
		// 契約日(日)
		svfService.VrsOut("契約日1(日)", NumberUtil.toInt(StringUtil.substring(a031vo.getGu_ankkeiymd(), 6, 8)));
		// 月額リース料（税別）/回数
		svfService.VrsOut("月額リース料（税別）/回数1", a031vo.getGu_numgetgak() + "円/" + a031vo.getGu_numkeicnt() + "回");
		// リース料総額（税別）
		svfService.VrsOut("リース料総額（税別）1", a031vo.getGu_cnt_amt().replaceAll(",", ""));
		// 代表リース物件
		svfService.VrsOut("代表リース物件1", a031vo.getGu_knjhinnam());
		// 解約契約番号
		svfService.VrsOut("契約番号1", a031vo.getGu_ankkeino1());
		// 解約損害金（税抜）
		svfService.VrsOut("解約損害金（税抜）", a031vo.getGu_kaiyakukin());
		// 清算金額合計
		svfService.VrsOut("解約損害金", a031vo.getGu_allfees());
		// 消費税
		svfService.VrsOut("消費税", a031vo.getGu_kintax());
		// 解約によるリース料の最終支払日(年)
		svfService.VrsOut("リース料の最終支払日(年)", StringUtil.substring(a031vo.getGu_finaldate(), 0, 4));
		// 解約によるリース料の最終支払日(月)
		svfService.VrsOut("リース料の最終支払日(月)", NumberUtil.toInt(StringUtil.substring(a031vo.getGu_finaldate(), 4, 6)));
		// 支払日(年)
		svfService.VrsOut("支払日1(年)", StringUtil.substring(a031vo.getGu_finaldate(), 0, 4));
		// 支払日(月)
		svfService.VrsOut("支払日1(月)", NumberUtil.toInt(StringUtil.substring(a031vo.getGu_finaldate(), 4, 6)));
		// 支払日(日)
		svfService.VrsOut("支払日1(日)", "15");
		// ページ10 End
	}
	
	//Add by sunjiayang for GEA2_SECOND GUの作成 2013/11/25 End
	
	//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/24 Start	
	private void ouputPDFStoreControl (A031VO a031vo) {
		SvfPropertyUtil config = SvfPropertyUtil.getInstance();
		//ページ ストア控え出力「必要」 Start
		/** リースお申込内容控え　イメージ背景が作成する*/
		String Touriatukayi = "";
		//個人の場合
		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
			Touriatukayi = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Touriatukayi_kojin.jpeg";
		} else {
			Touriatukayi = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/Touriatukayi.jpeg";
		}
		svfService.VrsOut("Touriatukayi", Touriatukayi);
		
		svfService.VrsOut("取扱店_頁数6",a031vo.getSpage_hyouji()+"/"+a031vo.getSpage_hyouji());
		svfService.VrsOut("取扱店_営業部Ｃ6",a031vo.getSaledeptCd());
		svfService.VrsOut("取扱店_営業部名6",a031vo.getSaledeptNm());
		svfService.VrsOut("取扱店_承認番号6",a031vo.getSyoninBango());
		//法人の場合
		if(!"1".equals(a031vo.getApplicantcls()) && !"2".equals(a031vo.getApplicantcls())){
			svfService.VrsOut("取扱店_郵便番号6",NumberUtil.editPostNo(a031vo.getTinsyakuPostNo()));
			svfService.VrsOut("取扱店_住所所在地漢字6",a031vo.getTinsyakuAddressKanzi() + a031vo.getTinsyakuAddressKanziIka());
			if ("1".equals(a031vo.getCorporatedesignationbacls())) {
				svfService.VrsOut("取扱店_商号漢字6",a031vo.getTinsyakuZyogoKanzi() + "　" + a031vo.getTinsyakuMosikomiKanzi());
			} else if ("2".equals(a031vo.getCorporatedesignationbacls())) {
				svfService.VrsOut("取扱店_商号漢字6",a031vo.getTinsyakuMosikomiKanzi() + "　" + a031vo.getTinsyakuZyogoKanzi());
			} else {
				svfService.VrsOut("取扱店_商号漢字6",a031vo.getTinsyakuMosikomiKanzi());
			}
			svfService.VrsOut("取扱店_電話番号6",a031vo.getTinsyakuTel());
		//個人の場合
		} else {
			svfService.VrsOut("取扱店_屋号6",a031vo.getSyakukinmuKanzi());
			svfService.VrsOut("取扱店_勤務先住所以下名6",a031vo.getSyakukinmuAddressKanzi()+a031vo.getSyakukinmuAddressKanziIka());
			svfService.VrsOut("取扱店_勤務先郵便番号6",a031vo.getSyakukinmuPostNo());
			svfService.VrsOut("取扱店_契約者名6",a031vo.getApplicantKanjiNm());
			if(a031vo.getSyakukinmuTel()!=null){
				svfService.VrsOut("取扱店_勤務先本代電話番号6", a031vo.getSyakukinmuTel());
			} else {
				svfService.VrsOut("取扱店_勤務先本代電話番号6", "");
			}
		}
		svfService.VrsOut("取扱店_物件情報1物件名6",a031vo.getBuken1Nm());
		svfService.VrsOut("取扱店_物件情報1メーカー名6",a031vo.getBuken1MakerNm());
		svfService.VrsOut("取扱店_物件情報1型式6",a031vo.getBuken1Katasiki());
		svfService.VrsOut("取扱店_物件情報1製造番号6",a031vo.getBuken1MakeBango());
		svfService.VrsOut("取扱店_物件情報1台数6",a031vo.getBuken1Daisu());
		svfService.VrsOut("取扱店_物件1設置先郵便番号6",editBukkenAddressPostNo(a031vo,a031vo.getBuken1Kubun(),a031vo.getBuken1PostNo()));
		svfService.VrsOut("取扱店_物件情報1設置先住所6",editBukkenAddress(a031vo,a031vo.getBuken1Kubun(),a031vo.getBuken1instalationmunicipalityKanjiNm(),a031vo.getBuken1AddressIka()));
		svfService.VrsOut("取扱店_物件情報1設置先住所6-1","TEL:       -       -       ");
		
		svfService.VrsOut("取扱店_物件情報2物件名6",a031vo.getBuken2Nm());
		svfService.VrsOut("取扱店_物件情報2メーカー名6",a031vo.getBuken2MakerNm());
		svfService.VrsOut("取扱店_物件情報2型式6",a031vo.getBuken2Katasiki());
		svfService.VrsOut("取扱店_物件情報2製造番号6",a031vo.getBuken2MakeBango());
		svfService.VrsOut("取扱店_物件情報2台数6",a031vo.getBuken2Daisu());
		svfService.VrsOut("取扱店_物件2設置先郵便番号6",editBukkenAddressPostNo(a031vo,a031vo.getBuken2Kubun(),a031vo.getBuken2PostNo()));
		svfService.VrsOut("取扱店_物件情報2設置先住所6",editBukkenAddress(a031vo,a031vo.getBuken2Kubun(),a031vo.getBuken2instalationmunicipalityKanjiNm(),a031vo.getBuken2AddressIka()));
		svfService.VrsOut("取扱店_物件情報2設置先住所6-1","TEL:       -       -       ");
		
		svfService.VrsOut("取扱店_物件情報3物件名6",a031vo.getBuken3Nm());
		svfService.VrsOut("取扱店_物件情報3メーカー名6",a031vo.getBuken3MakerNm());
		svfService.VrsOut("取扱店_物件情報3型式6",a031vo.getBuken3Katasiki());
		svfService.VrsOut("取扱店_物件情報3製造番号6",a031vo.getBuken3MakeBango());
		svfService.VrsOut("取扱店_物件情報3台数6",a031vo.getBuken3Daisu());
		svfService.VrsOut("取扱店_物件3設置先郵便番号6",editBukkenAddressPostNo(a031vo,a031vo.getBuken3Kubun(),a031vo.getBuken3PostNo()));
		svfService.VrsOut("取扱店_物件情報3設置先住所6",editBukkenAddress(a031vo,a031vo.getBuken3Kubun(),a031vo.getBuken3instalationmunicipalityKanjiNm(),a031vo.getBuken3AddressIka()));
		svfService.VrsOut("取扱店_物件情報3設置先住所6-1","TEL:       -       -       ");
		
		svfService.VrsOut("取扱店_物件情報4物件名6",a031vo.getBuken4Nm());
		svfService.VrsOut("取扱店_物件情報4メーカー名6",a031vo.getBuken4MakerNm());
		svfService.VrsOut("取扱店_物件情報4型式6",a031vo.getBuken4Katasiki());
		svfService.VrsOut("取扱店_物件情報4製造番号6",a031vo.getBuken4MakeBango());
		svfService.VrsOut("取扱店_物件情報4台数6",a031vo.getBuken4Daisu());
		svfService.VrsOut("取扱店_物件4設置先郵便番号6",editBukkenAddressPostNo(a031vo,a031vo.getBuken4Kubun(),a031vo.getBuken4PostNo()));
		svfService.VrsOut("取扱店_物件情報4設置先住所6",editBukkenAddress(a031vo,a031vo.getBuken4Kubun(),a031vo.getBuken4instalationmunicipalityKanjiNm(),a031vo.getBuken4AddressIka()));
		svfService.VrsOut("取扱店_物件情報4設置先住所6-1","TEL:       -       -       ");
		
		svfService.VrsOut("取扱店_物件情報5物件名6",a031vo.getBuken5Nm());
		svfService.VrsOut("取扱店_物件情報5メーカー名6",a031vo.getBuken5MakerNm());
		svfService.VrsOut("取扱店_物件情報5型式6",a031vo.getBuken5Katasiki());
		svfService.VrsOut("取扱店_物件情報5製造番号6",a031vo.getBuken5MakeBango());
		svfService.VrsOut("取扱店_物件情報5台数6",a031vo.getBuken5Daisu());
		svfService.VrsOut("取扱店_物件5設置先郵便番号6",editBukkenAddressPostNo(a031vo,a031vo.getBuken5Kubun(),a031vo.getBuken5PostNo()));
		svfService.VrsOut("取扱店_物件情報5設置先住所6",editBukkenAddress(a031vo,a031vo.getBuken5Kubun(),a031vo.getBuken5instalationmunicipalityKanjiNm(),a031vo.getBuken5AddressIka()));
		svfService.VrsOut("取扱店_物件情報5設置先住所6-1","TEL:       -       -       ");
		
		svfService.VrsOut("取扱店_契約条件月額料税抜6",a031vo.getKeiyakuZyoukenLeaseMonth());
		svfService.VrsOut("取扱店_契約条件リース期間6",a031vo.getKeiyakuZyoukenLeaseTime());
		// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
		if(a031vo.getSecomEmFlg().equals("1")){
			//個人の場合
			if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
				svfService.VrsOut("特約61",SystemConstant.SECOM_EM_1);
				svfService.VrsOut("特約62",SystemConstant.SECOM_EM_2);
			//法人の場合
			}else{
				svfService.VrsOut("特約31",SystemConstant.SECOM_EM_1);
				svfService.VrsOut("特約32",SystemConstant.SECOM_EM_2);
			}
		}
		// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
		svfService.VrsOut("取扱店_取扱店ストア名称6",a031vo.getStoreNm());
		svfService.VrsOut("取扱店_取扱店ストア担当者6",a031vo.getStoreTantouNm());
		svfService.VrsOut("取扱店_取扱店ストアコード6",a031vo.getStoreCd());
		svfService.VrsOut("取扱店_取扱店郵便番号6",NumberUtil.editPostNo(a031vo.getPostCd()));
		svfService.VrsOut("取扱店_取扱店住所6",a031vo.getAddress() + "　" + a031vo.getAddressIka());
		if (a031vo.getTelphone() != null) {
			svfService.VrsOut("取扱店_取扱店電話番号6",a031vo.getTelphone().replaceAll(" ", "-"));
		}
		svfService.VrsOut("取扱店_バージョン6",a031vo.getVersion());
		//ページ ストア控え出力「必要」 End
		
	}
	//Add by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/24 End
	
	//ADD 2014/09/05 sunjiayang For GEA3-SECOND No.28 Start
	public void sendGuInfoToIto(ContractPrintHistoryVO contractPrintHistoryVO){
		this.logger.debug("Webサービス処理開始＞＞＞＞＞＞＞");
		try {
			
//			URL url = new URL(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.CONTRACT_ITOWS_URL));
//			CntFileService apl = new CntFileServiceLocator();
//	
//			CntFilePortType aplser = apl.getCntFilePortTypeBindingPort(url);
//			Stub stub =(Stub)aplser;
//			stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.CONTRACT_ITOWS_USER));
//			stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.CONTRACT_ITOWS_PASS));
			
			SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
			String printDate = sysdate.format(new Date());
			
			//整理番号
			logger.debug("整理番号　＞＞　"+contractPrintHistoryVO.getAnkseino());
			//GUかどうか判定フラグ(0：GUなし、1：GUあり)
			logger.debug("GUかどうか判定フラグ　＞＞　"+contractPrintHistoryVO.getIsGUcd());
			//出力日時
			logger.debug("出力日時　＞＞　"+printDate);
			
//			CntFileDtUpdOutType re = aplser.cntFileDtUpd(contractPrintHistoryVO.getAnkseino(), contractPrintHistoryVO.getIsGUcd(), printDate);
			boolean flag = webserviceManager.cntFileDtUpd(contractPrintHistoryVO.getAnkseino(), contractPrintHistoryVO.getIsGUcd(), printDate);//TODO
			CntFileDtUpdOutType re = null;
			if(flag){
				re=(CntFileDtUpdOutType) webserviceManager.getResult();
			}
			
			logger.debug("判定フラグ：[" + re.getStatus() + "]");
			
			if("0".equals(re.getStatus())){
				logger.debug("ITOへ送信失敗しました＞＞＞＞＞＞＞　");
				logger.debug("エーラメッセージ：[" + re.getMessage() + "]＞＞＞＞＞＞＞　");
			} else {
				logger.debug("ITOへ送信成功しました＞＞＞＞＞＞＞　");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			logger.debug("Webサービス異常 >> "+e);
		}
//		catch (RemoteException e) {
//			e.printStackTrace();
//			logger.debug("Webサービス異常 >> "+e);
//		} catch (EIWSExceptionsType e) {
//			e.printStackTrace();
//			logger.debug("Webサービス異常 >> "+e);
//		} catch (ServiceException e) {
//			e.printStackTrace();
//			logger.debug("Webサービス異常 >> "+e);
//		} catch (MalformedURLException e) {
//			e.printStackTrace();
//			logger.debug("Webサービス異常 >> "+e);
//		}
		this.logger.debug("Webサービス処理終了＞＞＞＞＞＞＞");
	}
	
	//ADD 2014/09/05 sunjiayang For GEA3-SECOND No.28 End
	
	//ADD by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 Start
	public String setPage(A031VO a031vo){
		// 頁数
		int pageCount = 4;
		
		// 契約書 フォーム　頁数セート用（０：出力しない　１：出力する）
		String Spage = "";
		String pageArray[] = {"0","1","1","1","1","0","0","0","0","0","0","0","0"};
		
		// 契約者控え出力
		if("1".equals(a031vo.getPdfdistinguish())){
			pageArray[5] = "1";
			pageArray[7] = "1";
			pageArray[8] = "1";
			pageArray[9] = "1";
			pageCount += 4;
		} else {
			pageArray[6] = "1";
			pageCount += 1;
		}
		
		// ストア控え出力
		if("1".equals(a031vo.getPdfstoreFlg())){
			pageArray[12] = "1";
			pageCount += 1;
		}
		
		// カバーページ
		if("1".equals(a031vo.getPdfcoverFlg())){
			pageArray[0] = "1";
		}
		
		// グレードアップの解約書類を出力
		if("1".equals(a031vo.getKaiyakuFlg())){
			// 2018/11/27 mod by gaoyangyang for 解約委任状削除 Start
//			pageArray[10] = "1";
			// 2018/11/27 mod by gaoyangyang for 解約委任状削除 End
			pageArray[11] = "1";
			pageCount += 1;
		}
		
		for(int i=0;i<pageArray.length;i++){
			Spage += pageArray[i];
		}
		
		a031vo.setSpage_hyouji(String.valueOf(pageCount));
		
		return Spage;
	}
	
	public String editBukkenAddressPostNo(A031VO a031vo,String bukkenKubun,String bukkentPostNo){
		//個人の場合
		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
			if ("1".equals(bukkenKubun)) {
				bukkentPostNo = "〒" + NumberUtil.editPostNo(a031vo.getTinsyakuPostNo());
			} else if ("2".equals(bukkenKubun)) {
				bukkentPostNo = "〒　　-    ";
			} else if ("3".equals(bukkenKubun)) {
				bukkentPostNo = "〒" + NumberUtil.editPostNo(bukkentPostNo);
			}
		//法人の場合
		} else {
			if ("1".equals(bukkenKubun)) {
				bukkentPostNo = "〒　　-    " ;
			} else if ("3".equals(bukkenKubun)) {
				bukkentPostNo = "〒" + NumberUtil.editPostNo(bukkentPostNo);
			}
		}
		return bukkentPostNo;
	}
	
	public String editBukkenAddress(A031VO a031vo,String bukkenKubun,String bukkenAddressKanzi,String bukkenAddressKanziIka){
		String bukkenAddress = "";
		//個人の場合
		if("1".equals(a031vo.getApplicantcls()) || "2".equals(a031vo.getApplicantcls())){
			if ("1".equals(bukkenKubun)) {
				bukkenAddress = a031vo.getTinsyakuAddressKanzi_shiku() + a031vo.getTinsyakuAddressKanziIka();
			} else if ("2".equals(bukkenKubun)) {
				bukkenAddress = "";
			} else if ("3".equals(bukkenKubun)) {
				bukkenAddress = bukkenAddressKanzi + bukkenAddressKanziIka;
			}
		//法人の場合
		} else {
			if ("1".equals(bukkenKubun)) {
				bukkenAddress = "";
			} else if ("3".equals(bukkenKubun)) {
				bukkenAddress = bukkenAddressKanzi + bukkenAddressKanziIka;
			}
		}
		return bukkenAddress;
	}
	//ADD by sunjiayang for GEA3-SECOND No.21:DCストア控え（その他オプション、契約書チェックリスト、カバーページ）2014/09/11 End

	public WebserviceManager getWebserviceManager() {
		return webserviceManager;
	}

	public void setWebserviceManager(WebserviceManager webserviceManager) {
		this.webserviceManager = webserviceManager;
	}
}