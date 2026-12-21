package jp.co.gesc.second.web.api;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A029Service;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO03;
import jp.co.gesc.second.valueobject.A029VO01;
import jp.co.gesc.second.web.form.MoshikomiForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: MoshikomiAPIAction.java (申込新規API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2014/10/21		Tomy   　     新規作成
**/
public class MoshikomiAPIAction extends APIBaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// 検索条件を取得
//		String storeCode = (String) request.getSession().getAttribute("StoreCode");
		// gson化
		Gson gson = new Gson();
		
		MoshikomiForm moshikomiForm = (MoshikomiForm) form;
		
		String paramString = gson.toJson(moshikomiForm);
		System.out.println(paramString);
		
        // token チェック Start
/*		String tokenIdFromPage = (String) request.getParameter("token");
		String tokenIdFromSession = (String) request.getSession().getAttribute(SystemConstant.AJAX_TOKEN_ID);
		if (AjaxTokenCheck.checkTokenId(tokenIdFromPage, tokenIdFromSession)) {
			ApproveDataVO approveDataVO = new ApproveDataVO();
			response.getWriter().println(gson.toJson(approveDataVO));
			return null;
		}*/
		// token チェック end
		
		// 申込新規Serviceの宣言
		A029Service a029Service = (A029Service)getService("A029_SERVICE", request);
		
		A027VO01 a027vo01 = new A027VO01();  
		A027VO03 a027vo03 = new A027VO03();  
		A026VO01 a026vo01 = new A026VO01();
		A029VO01 a029vo01 = new A029VO01();
		
		a026vo01.setStoreCode("SSGXXF");
		a026vo01.setStoreName("株式会社　にこにこ電化ストア１");
		a027vo01.setAnkAutoFaxFlg("0");
		a027vo01.setAcc_cd("SHPXUL");
		a027vo01.setApplicantNo("SDEBLP");
		a027vo01.setSumCd("SCGHGJ");
		a027vo01.setSsoID("999989671");
		a027vo01.setHiKoKbn("01");
		a027vo01.setHoKoZgKbn("1");
		a027vo01.setKeiNam("ﾀｶｼﾏｷｶｸ");
		a027vo01.setKeiNam_N("曽テスト１");
		a027vo01.setStrTanCd("担当部署名");
		a027vo01.setSteTanNm("担当部署名	");
		a027vo01.setZipNo("1540016");
		a027vo01.setShikucd("25012");
		a027vo01.setKeiJuSho2("弦巻");
		a027vo01.setKeiJuSho3("１");
		a027vo01.setDaiNam("ﾂﾙﾏｷ1");
		a027vo01.setDaiNam_N("弦巻１");
		a027vo03.setHinCd("STJ002");
		a027vo03.setFreeInput("電子秤");
		a027vo03.setHinNm("1");
		a027vo03.setKata("111");
		a027vo03.setHinNum("1");
		a027vo03.setMakerNm("メーカーあ");
		a027vo03.setManufacturingNo("1111");
		a027vo03.setSechiKbn("1");
		a027vo03.setSechizipNo1("1540");
		a027vo03.setSechizipNo2("016");
		a027vo03.setSechishikucd("25012");
		a027vo03.setSechiJuShoDetail("弦巻１");
		a027vo01.setKiKan("12");
		a027vo01.setKetTak("10000");
		a027vo01.setKnTak("0");
		a027vo01.setSoGak("120000");
		a027vo01.setNouDt("20141002");
		a027vo01.setBusCmt("テスト１");
		a026vo01.setUserId("SSGXXF000");
		a026vo01.setStoreUserName("曽成１");
		a026vo01.setAnkUkehou("6");
		a026vo01.setKnjMouCmt("申込コメントテスト１");
		a026vo01.setAnkUkehou("6");
		a026vo01.setUkeMonth("");
		a026vo01.setUkeDay("");
		a026vo01.setUkeHour("");
		a026vo01.setUkeMinute("");
		a029vo01.setNumSeq(123456);
		A027VO01 resultA027VO01 = null;
		resultA027VO01 = a029Service.getDataFromWebService(a027vo01, a026vo01, a029vo01);
		System.out.println(gson.toJson(resultA027VO01));
		
		WriteJsonString(response,resultA027VO01);
		return null;
	}

}
