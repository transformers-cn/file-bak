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

public class APIApplicationPutAction extends APIAction {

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

        app.setAplNo(request.getParameter("aplNo"));         //整理番号
        app.setStoreCd(request.getParameter("storeCd"));     //ストアコード
        app.setStyleNo(request.getParameter("styleNo"));     //様式番号

        app.setSecondComment(request.getParameter("secondComment"));     //Secondコメント
        app.setMonthlyCode(request.getParameter("monthlyCode"));         //月額リース料
        app.setMoneyAmount(StringUtil.remove(request.getParameter("moneyAmount"),","));         //月額リース料
        app.setCollectionTimes(request.getParameter("collectionTimes")); //リース期間/支払回数

        app.setRecordVersion(request.getParameter("recordversion"));          //申込レコードバージョン
        app.setSalesRecordversion(request.getParameter("salesRecordversion"));
        app.setDeliveryscheduleDt(request.getParameter("deliveryscheduleDt"));//納品予定日


        String orders = request.getParameter("products");
        if (!StringUtil.isEmpty(orders)) {
            Gson gson = new Gson();
            List <Product> products = gson.fromJson(orders,
                    new TypeToken<List<Product>>() {
                    }.getType());
            app.setProducts(products);
        }

        APIApplicationService api = (APIApplicationService)getService("API_APPLICATION_SERVICE", request);
        APIResponse apiRs =  api.putApplication(reqHeader, app);
        WriteJsonString(response, apiRs);


        return null;
    }

}
