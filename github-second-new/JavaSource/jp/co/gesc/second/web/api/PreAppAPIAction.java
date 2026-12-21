package jp.co.gesc.second.web.api;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.AcdRequestService;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.AcdRequestVO;
import jp.co.gesc.second.valueobject.C002VO;
import jp.co.gesc.second.valueobject.EOTGridListVO;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class PreAppAPIAction extends APIBaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gson化
		Gson gson = new Gson();
		AcdRequestService acdRequestService = (AcdRequestService) getService("ACD_REQUEST_SERVICE", request);
		A027Service a027Service = (A027Service) getService("A027_SERVICE", request);
		C002Service c002Service = (C002Service) getService("C002_SERVICE", request);
		
		A027VO01 a027vo01 = new A027VO01();
		
		String storeCD = "SSGXXG";
		
		String preAppExpiringContractData = "[{'anksts_a':'一次部分解約有','ankkeino':'KEI00007','knjkeinam':'右ロ省ロ税ロ士ロ務ロ','knjhinnam':'電話機','knjjusho':'鹿児島県鹿児島市鴨ロ２ロ１ロ１ロ','numgetgak':'10500','numkeicnt':'84','numsotzango':'240000','ankkanym':'H23.09','ankkokno':'SAQBRS','closeflg':'0','taxkbn':'0.05','ankmanriobi':'20160823','manriobishitei':'1?2年以内','ankkohokbn':'2','ankstrcd':'SSGXXG','eotGridBukkennList':[{'anksts_b':'実行中','ankbushucd':'001','knjbushukjnm':'複写機','knjmekanm':'富士ゼロックス','ankkata':'7501','numtaisuu':'35','knjsechijusho':'大阪府守口市京ロ本ロ２ロ５ロ５','ankseizaonum':'060150005'}],'anktkkana':'ｶｺﾞｼﾏｹﾝ','knjtkkanji':'鹿児島県','anktelno':'099-254-9999'},{'anksts_a':'一次リース中','ankkeino':'KEI00008','knjkeinam':'有ロ会ロ　ロ木ロ自ロ車ロ備ロ場','knjhinnam':'自動車整備設備','knjjusho':'秋田県仙北市生ロ内ロ宮ロ後ロロ','numgetgak':'41250','numkeicnt':'84','numsotzango':'250000','ankkanym':'H23.12','ankkokno':'SAMFLA','closeflg':'0','taxkbn':'0.05','ankmanriobi':'20161208','manriobishitei':'1?2年以内','ankakeino':'1612094033','ankkohokbn':'0','ankstrcd':'SSGXXG','eotGridBukkennList':[{'anksts_b':'実行中','ankbushucd':'001','knjbushukjnm':'複写機','knjmekanm':'富士ゼロックス','ankkata':'7501','numtaisuu':'35','knjsechijusho':'大阪府守口市京ロ本ロ２ロ５ロ５','ankseizaonum':'060150005'},{'anksts_b':'処分済','ankbushucd':'002','knjbushukjnm':'電子黒板','knjmekanm':'ソノタトリヒキサキ','numtaisuu':'11','knjsechijusho':'東京都台東区．','ankseizaonum':'060150006'}],'anktkkana':'ｱｷﾀｹﾝ','knjtkkanji':'秋田県','anktelno':'0187-43-9999'}]";
		
		ArrayList<EOTGridListVO> preAppExpiringContractList = gson.fromJson(preAppExpiringContractData, new TypeToken<List<EOTGridListVO>>(){}.getType());
		
		ArrayList<EOTGridListVO> failedUserList = new ArrayList<EOTGridListVO>();
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		int i = 0;
		for (EOTGridListVO preAppExpiringContractVO : preAppExpiringContractList) {
			AcdRequestVO acdRequestVO = new AcdRequestVO();
			a027vo01.setAcc_cd(preAppExpiringContractVO.getAnkkokno());
			A027VO01 a027vo01Result = a027Service.getDataFromWebService(a027vo01);
			
			acdRequestVO.setAplNo(preAppExpiringContractVO.getAplNo());
			acdRequestVO.setApplicantNo(preAppExpiringContractVO.getAplNo());
			acdRequestVO.setApplicationId(preAppExpiringContractVO.getAplNo());
			acdRequestVO.setPartnersCd(preAppExpiringContractVO.getAnkkokno());
			
			acdRequestVO.setCorpkanaNm(preAppExpiringContractVO.getAnktkkana());
			acdRequestVO.setCorpkanjiNm(preAppExpiringContractVO.getKnjtkkanji());
			acdRequestVO.setCorpPhoneNo(preAppExpiringContractVO.getAnktelno());
			
			// ストアコード
			acdRequestVO.setStoreCd(preAppExpiringContractVO.getAnkstrcd());
			// 法人格コード 
//			UN2M003 ANKHOKOKBN	VARCHAR2	2				法人呼称区分
			C002VO c002vo = new C002VO();
			c002vo.setAnkStrcd(preAppExpiringContractVO.getAnkstrcd());
			List c002VOList = c002Service.getC002VOList(c002vo);
			if ((c002VOList != null) && (c002VOList.size() > 0)) {
				c002vo = (C002VO) c002VOList.get(0);
			}
			acdRequestVO.setCorporatedesignationCls(c002vo.getAnkHokoKbn());
			// 取引先CD 確認？
//			acdRequestVO.setPartnersCd(preAppExpiringContractVO.getAnkkokno());
			// 本社CD
			acdRequestVO.setSumCd(preAppExpiringContractVO.getAnkhonsyacd());
			// 本社郵便番号
			acdRequestVO.setSumZip(a027vo01Result.getZipNo());
			// スコアリングタイプ
//			3	既存顧客且つ帝国データバンクあり
//			4	既存顧客且つ帝国データバンクなし
			if (StringUtils.isEmpty(a027vo01.getEmploymentTdbCd())) {
				acdRequestVO.setScoreType("4");
			} else {
				acdRequestVO.setScoreType("3");
			}
			// 業種
			acdRequestVO.setIndustry(a027vo01Result.getIndustry());
			// 法人名カナ
			acdRequestVO.setCorpkanaNm(a027vo01Result.getKeiNam());
			// 法人名漢字
			acdRequestVO.setCorpkanjiNm(a027vo01Result.getKeiNam_N());
			// 法人電話番号
			acdRequestVO.setCorpPhoneNo(a027vo01Result.getDenwa1());
			// 本社代表電話
			acdRequestVO.setCorpRepPhoneNo(a027vo01Result.getKeiTelNo());
			// 法人住所（郵便番号）
			acdRequestVO.setCorpPostalCd(a027vo01Result.getZipNo());
			// 営業年数
//			原契約の契約期間は実際の業歴と乖離がある可能性があります。
//			業歴不明の場合に契約期間を最低の業歴としてみなす、ということです。
//			算出方法は、現在の時間マイナス契約日でOKです。
			preAppExpiringContractVO.getAnkkeiymd();
			acdRequestVO.setBusinessyears("53");
			// 帝国企業CD
			acdRequestVO.setTdbCd(a027vo01Result.getTdbcd());
			acdRequestVO.setFailedCount("0");
			acdRequestService.insertIntoSecondRequestTable(acdRequestVO);
			i++;
		}
		
		if (failedUserList.size()>0) {
			WriteJsonString(response,failedUserList);
		}
		return null;
	}
	
}