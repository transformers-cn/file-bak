package jp.co.gesc.second.api.web;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.model.Application;
import jp.co.gesc.second.api.model.Product;
import jp.co.gesc.second.api.model.RequestHeader;
import jp.co.gesc.second.api.service.APIApplicationService;
import jp.co.gesc.second.api.util.Common;

public class APIApplicationPostAction extends APIAction {

	@Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        RequestHeader reqHeader = new RequestHeader();

        reqHeader.setUserId(request.getParameter("userId"));
        reqHeader.setUsername(request.getParameter("username"));
        reqHeader.setUserDiv(request.getParameter("userDiv"));
        reqHeader.setStoreCode(request.getParameter("storeCode"));
        reqHeader.setStoreName(request.getParameter("storeName"));

        Application app = new Application();

        app.setStoreCd(request.getParameter("storeCd"));                    //ストアコード
        app.setStoreNm(request.getParameter("storeNm"));                    //ストア名
        app.setNumber(request.getParameter("number"));                      //法人番号
        app.setApplicantkanji(request.getParameter("applicantkanji"));       //法人名漢字
        app.setApplicantkana(request.getParameter("applicantkana"));        //法人名カナ
        app.setCorporateCase(request.getParameter("corporateCase"));        //法人呼称区分
        app.setCorporateCaseBorA(request.getParameter("corporateCaseBorA"));//法人呼称前後区分
        app.setTel1(request.getParameter("tel1"));                          //電話番号
        app.setTel2(request.getParameter("tel2"));                          //電話番号
        app.setTel3(request.getParameter("tel3"));                          //電話番号
        app.setPostCode(request.getParameter("postCode"));                  //郵便番号
        app.setCityCode(request.getParameter("cityCode"));                  //市区コード
        //app.setAddresskana(request.getParameter("addresskana"));            //住所
        app.setAddresskanji(request.getParameter("addresskanji"));          //住所

        app.setStyleNo(request.getParameter("styleNo"));               //取引種類(リース、ローン)
        app.setAppType(request.getParameter("appType"));                    //社入替案件チェック(0:チェックしない 1:チェックした)
        app.setDiscussStatusCode(request.getParameter("discussStatusCode"));//商談状態
        app.setOperator(request.getParameter("operator"));                  //担当者名
        app.setAutoFaxNon(request.getParameter("autoFaxNon"));              //AutoFax有無フラグ
        app.setSecondComment(request.getParameter("secondComment"));              //連絡事項

        app.setMonthlyCode(request.getParameter("monthlyCode"));            //月額・物件価額区分
        app.setMoneyAmount(StringUtil.remove(request.getParameter("moneyAmount"), ","));            //金額
        app.setCollectionTimes(request.getParameter("collectionTimes"));    //期間
        
    	// add by ld 2018.03.12 SMART SECOND引用対応  Start
        //住所カナ
        app.setMunicipalityKanaNm(request.getParameter("municipalityKanaNm"));
        //住所以下カナ
        app.setAddresskanadetailNm(request.getParameter("addresskanadetailNm"));
        //住所全名(漢字)
        app.setFullAddress(request.getParameter("fullAddress"));
		//ITO顧客番号
        app.setApplicantNo(request.getParameter("applicantNo"));
		//取引先CD
        app.setPartnersCd(request.getParameter("partnersCd"));
        //本社CD
        app.setSumCd(request.getParameter("sumCd"));
        // add by ld 2018.03.12 SMART SECOND引用対応   End

        app.setTdbcd(request.getParameter("tdbcd"));
        app.setDunsNumber(request.getParameter("dunsNumber"));

        String orders = request.getParameter("products");
        if (!StringUtil.isEmpty(orders)) {
            Gson gson = new Gson();
            List <Product> products = gson.fromJson(orders,
                    new TypeToken<List<Product>>() {
                    }.getType());
            app.setProducts(products);
        }
        APIApplicationService api = (APIApplicationService)getService("API_APPLICATION_SERVICE", request);
        APIResponse apiRs =  api.postApplication(reqHeader, app);
        WriteJsonString(response, apiRs);
        return null;
    }
}
