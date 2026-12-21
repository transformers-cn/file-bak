package jp.co.gesc.second.web.api;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A02702Service;
import jp.co.gesc.second.valueobject.A027VO01;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: AddressAPIAction.java (住所API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2014/10/23		Tomy   　     新規作成
**/
public class AddressAPIAction extends APIBaseAction {
	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gson化
		Gson gson = new Gson();

		request.getParameter("");
		// 住所Serviceの宣言
		A02702Service a02702Service = (A02702Service) getService(
				"A02702_SERVICE", request);

		
//		住所情報：
//		取得方法：A02702ServiceImplのgetAddrList
//		パラメータ：A027VO01 a027vo01
//		            a027vo01. ZipNo1 (郵便番号 前3位)
//		            a027vo01. ZipNo2 (郵便番号 後4位)
//		            a027vo01. Knjtkk1 (都道府県コード 例：01)
//		            a027vo01. Knjskk1 (市区町村コード 例：01204)
//		            a027vo01. KeiJuSho_N3 (番地、マンション・ビル名 例：１０条通（８～１７丁目）)
//
//		戻る値：List< A027VO02>
//		             A026VO01. ZipNo1                   =>郵便番号 前3位
//		             A026VO01. ZipNo2                   =>郵便番号 後4位
//		             A026VO01. knjTdkanji               =>都道府県漢字地名
//		             A026VO01. ankTdkana                =>都道府県カナ地名
//		             A026VO01. knjSkkanji               =>市区郡町村漢字地名
//		             A026VO01. ankSkkana                =>市区郡町村カナ地名
//		             A026VO01. knjMckanji               =>町域漢字地名
//		             A026VO01. ankMckana                =>町域カナ地名
//		             A026VO01. ankShikucd               =>市区コード
//
//		都道府県、市区町村情報：
//		取得方法：A02702ServiceImplのinit
//		パラメータ：A027VO01 a027vo01(new A027VO01()をセットする)
//
//		戻る値：A027VO01
//		        A027VO01. Knjtkk                        =>List<CTSVO>都道府県
//		                CTSVO. elementID                        =>県コード
//		                CTSVO. elementName                      =>県漢字
//		A027VO01. Knjskk                        => List<CTSVO>市区町村
//		                CTSVO. elementID                        =>県コード
//		                CTSVO. elementCode                      =>市区郡町村コード
//		                CTSVO. elementName                      =>市区郡町村漢字地名

		                
		// a027vo01. ZipNo1 (郵便番号 前3位)
		// a027vo01. ZipNo2 (郵便番号 後4位)
		// a027vo01. Knjtkk1 (都道府県コード 例：01)
		// a027vo01. Knjskk1 (市区町村コード 例：01204)
		// a027vo01. KeiJuSho_N3 (番地、マンション・ビル名 例：１０条通（８～１７丁目）)
		A027VO01 a027vo01 = new A027VO01();
		// a027vo01.getZipNo1();
		// a027vo01.getZipNo2();
		// a027vo01.getKnjtkk1();
		// a027vo01.getKnjskk1();
		// a027vo01.getKeiJuSho_N3();
		a027vo01.setZipNo1("001");
		a027vo01.setZipNo2("0010");
		List addrList = a02702Service.getAddrList(a027vo01);

		WriteJsonString(response,addrList);
		return null;
	}
}
