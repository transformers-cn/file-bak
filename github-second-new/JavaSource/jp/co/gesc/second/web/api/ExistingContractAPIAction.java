package jp.co.gesc.second.web.api;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.valueobject.A006VO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: ExistingContractAPIAction.java (既契約API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2014/10/23		Tomy   　     新規作成
**/
public class ExistingContractAPIAction extends APIBaseAction {
	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gson化
		Gson gson = new Gson();

//		既契約情報：
//		取得方法：A006ServiceImplのgetSerachList
//		パラメータ：A006VO a006VO
//      A006VO. storeCode(ストアコード)
//      A006VO.flag(固定値「1」を設定ください)
//      A006VO. kensakuKeiyakusyaName(契約者名カナ)
//      A006VO. kanryoNengetsu(支払完了)
//		A006VO. ankTelno1(電話番号1)
//		A006VO. ankTelno2(電話番号2)
//		A006VO. ankTelno3(電話番号3)
//		A006VO. ankTyumonNo(承認番号)
//		A006VO. contractState(ステータス)
//		            String mode(固定値「SEL」を設定ください)
//
//		戻る値：List<A006VO>
//		A006VO. knjKeinam                       =>契約者名
//		                A006VO. knjSeido                        =>制度
//		A006VO. numKeikin                       =>支払総額
//		A006VO. numGetgak                       =>月額
//		A006VO. numKeicnt                       =>回数
//		A006VO. ankKanym                        =>支払完了
//		A006VO. numSotzango                     =>想定残高
//		A006VO. ankKeino                        =>契約番号
//		A006VO. anksts_a                        =>ステータス
//		A006VO. itemSub                         =>物件情報(List<A006SubVO>)
//      A006SubVO.Ankbushucd                    =>物件番号
//      A006SubVO.Knjbushukjnm                  =>物件名
//      A006SubVO.Numtaisuu                     =>台数
//      A006SubVO.Knjmekanm                     =>メーカー名
//      A006SubVO.Ankkata                       =>型式
//      A006SubVO.Ankseizaonum                  =>製造番号
//      A006SubVO.Knjsechijusho                 =>物件設置先
//      A006SubVO.anksts_b                      =>ステータス
//		A006VO. knjHinnam                       =>商品名
//		A006VO. ankTyumonNo                     =>承認番号
//		A006VO. ankZipno                        =>郵便番号
//		A006VO. ankTelno                        =>電話番号
//		A006VO. knjJusho                        =>住所

		// 既契約DataServiceの宣言
		A006Service a006Service = (A006Service) getService("A006_SERVICE", request);
		
		A006VO a006VO = new A006VO();
		a006VO.setStoreCode("SSGXXG");
		a006VO.setFlag("1");
		a006VO.setKanryoNengetsu("0");
		List<A006VO> a006voList = a006Service.getSerachList(a006VO, "SEL");
	
		// 既契約
		WriteJsonString(response,a006voList);
		return null;
	}
}
