package jp.co.gesc.second.web.api;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.valueobject.C002VO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: ClientCompaniesAPIAction.java (取引先API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2014/10/21		Tomy   　     新規作成
**/
public class ClientCompaniesAPIAction extends APIBaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
	
		// gson化
		Gson gson = new Gson();
		// サッビスのオブジェックトを取得する
		C002Service c002Service = (C002Service) getService("C002_SERVICE",request);		
		// 入力した検索条件をC002VOに退避
		
		String knjStrnam = request.getParameter("knjStrnam");
		String ankHontencd = request.getParameter("ankHontencd");
		
		C002VO c002VO = new C002VO();
		c002VO.setAnkHontencd(ankHontencd);//本店CODE
		c002VO.setKnjStrnam(knjStrnam);//仮名検索
		c002VO.setMaxItems("10000");
		c002VO.setSort("1");
		c002VO.setAnkSecondRkbn("99");
		c002VO.setAnkacars("1");
		
		// 指定された検索条件で、携帯情報ﾏｽﾀを検索する。
		List item = c002Service.getSearchList(c002VO);
	
		WriteJsonString(response, item);
		return null;
	}

}
