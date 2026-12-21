package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.ConvertUtility;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.KeiyakuNo;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A011Service;
import jp.co.gesc.second.service.CodeMeishoHenkanService;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A011VO;
import jp.co.gesc.second.web.form.A011Form;
/**
*
* File Name: A011Action.java (支払予定実績照会(決済口座変更)アクション)
*　　　　 
* Created: 2008/7/31
* Original Author: HeHaiQuan(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/06/08 02:18:48 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/31		HeHaiQuan		新規作成
*	1.1		2008/9/17		Zheng Chengkun	修正
*	1.2     2008/10/07	    Will            修正
*	2.0		2010/4/8		JiangYun		リベート、満期日を外す
**/
public class A011Action extends BaseAction {
	/**
	 * テーブルフラグ変数 
	 * tableFlag = 1 	テーブル利用可能 
	 * tableFlag = 0 	テーブル利用不可能
	 */
	private int tableFlag;

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		A011Form acctForm = (A011Form) form;
		A011Service a011Service = (A011Service) getService("A011_SERVICE",
				request);
		CodeMeishoHenkanService codMeishoHenkan = (CodeMeishoHenkanService)getService("CODEMEISHOHENKAN_SERVICE",
				request);
		SecondService secondService = (SecondService) getService(
				"SECOND_SERVICE", request);
		List tableNameList = new ArrayList();
		tableNameList.add(SystemConstant.TB_GINKOMASTER);
		tableNameList.add(SystemConstant.TB_GINKOSHITENMASTER);
		tableNameList.add(SystemConstant.TB_SHIHARAI_MEISAI);
		tableNameList.add(SystemConstant.TB_KESSAIKOZAHENKO);
		tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);
		tableFlag = secondService.IsDBEnale(tableNameList);
		if (tableFlag == 1) {
			if ("BAK".equals(acctForm.getMode())) {
				return mapping.findForward("bak");
			}
			// 支払予定実績照会(決済口座変更)VO
			A011VO a011vo = new A011VO();
			// 支払予定実績照会(決済口座変更)VO01
			A011VO a011vo01 = new A011VO();
			// ストアコードを取得
			String storeCode = (String) request.getSession().getAttribute(
					"StoreCode");
			// 支払日を取得
			String dateTime = (String) request.getSession().getAttribute(
					"ankShihaymdTime");
			// 売上ストアコード
			String ankUStoreCd = (String) request.getSession().getAttribute(
					"ankUStoreCode");
			// 支払方法
			String ankKeino2 = acctForm.getAnkKeino();
			a011vo.setAnkKStoreCd(storeCode);
			a011vo.setAnkShihaymd(dateTime);
			a011vo.setAnkUStoreCd(ankUStoreCd);
			a011vo.setAnkKeino(ankKeino2);
			// データ表示（上段）
			List items = a011Service.getShiharaiHenkouList2(a011vo);
			//add by will 2008/10/07 start
			//画面中段に一行を表示
			if(items.size()>1){
				items = items.subList(0, 1);
			}
			//add by will 2008/10/07 end
			
			Iterator iterator = items.iterator();

			while (iterator.hasNext()) {
				a011vo = (A011VO) iterator.next();
				// 債権営業所コード
				a011vo01.setAnkUriEigyocd(a011vo.getAnkUriEigyocd());
				// 承認No.
				a011vo01.setAnkKeino(a011vo.getAnkKeino());
				
				a011vo01.setAnkKeino2(a011vo.getAnkKeino());
				// 業務区分
				a011vo01.setAnkGyomuKbn(a011vo.getAnkGyomuKbn());
				// EDIT BY JiangYun 契約区分を不要となる 20100408 START
			
				// EDIT BY JiangYun 契約区分を不要となる 20100408 END
				// クレジット料(円)を999,999に編集
				a011vo.setNumCreryo(NumberUtil.formatNumber(a011vo
						.getNumCreryo(), "###,###"));
				// 契約金額(円)
				a011vo.setNumKEIYAKUKIN(NumberUtil.formatNumber(a011vo
						.getNumKEIYAKUKIN(), "###,###"));
				// 頭金(円)
				a011vo.setNumAtamakin(NumberUtil.formatNumber(a011vo
						.getNumAtamakin(), "###,###"));
				// 差引金額(円)
				a011vo.setNumSshkZandaka(NumberUtil.formatNumber(a011vo
						.getNumSshkZandaka(), "###,###"));
				// お支払額(円)2
				a011vo.setNumShihagak2(NumberUtil.formatNumber(NumberUtil.toInt(a011vo.getNumShihagak()) 
						+ NumberUtil.toInt(a011vo.getNumHShihagak()) + "", "###,###"));
				// お支払額(円)
				a011vo.setNumShihagak(NumberUtil.formatNumber(a011vo
						.getNumShihagak(), "###,###"));
				// 他店等への支払
				a011vo.setNumHShihagak(NumberUtil.formatNumber(a011vo
						.getNumHShihagak(), "###,###"));
				// EDIT BY JiangYun リベートは画面で表示しないことになるので、外す 20100408 START
				
				// EDIT BY JiangYun リベートは画面で表示しないことになるので、外す 20100408 END
				// ストア負担(-)
				a011vo.setNumStrFutan(NumberUtil.formatNumber(a011vo
						.getNumStrFutan(), "###,###"));
				// EDIT BY JiangYun 満期日は画面で表示しないことになるので、外す 20100408 START
				
				// EDIT BY JiangYun 満期日は画面で表示しないことになるので、外す 20100408 END
				
				// 契約日の和暦変換
				String ankKEIYAKYMDWareki = DateUtil.chgSeirekiToWareki(a011vo
						.getAnkKEIYAKYMD());
				a011vo.setAnkKEIYAKYMD(ankKEIYAKYMDWareki.replace("/", "."));

				// EDIT BY JiangYun 新契約番号を使ってるので、契約番号変換を外す 2010/03/30 START
				
				// EDIT BY JiangYun 新契約番号を使ってるので、契約番号変換を外す 2010/03/30 END
				// EDIT BY JiangYun 決済データ種別はコードではなくなりますので、ロジックを外す 20100408 START
				// 決済データ種別
				//String strAnkKesDshu = a011vo.getAnkKesDshu();
				// 決済データ種別(int)
				//int intAnkKesDshu = Integer.valueOf(StringUtil.nullToNegative(strAnkKesDshu));
				// EDIT BY JiangYun 決済データ種別はコードではなくなりますので、ロジックを外す 20100408 END
				// EDIT BY JiangYun 制度はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 START
				// 制度の設定
				a011vo.setSeiDo(a011vo.getKnjKeSdShu());
				
				// EDIT BY JiangYun 制度はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 END
				// 商品名の設定
				a011vo.setKnjHinnam(a011vo.getAnkSainm());
				//if (intAnkKesDshu >= 50) {
				// EDIT BY JiangYun 債権外コード→債権外名称に変更されますので、下記ロジックを外し、直接に債権外名称を商品名にセットする。START
					
				
//				 EDIT BY JiangYun 債権外コード→債権外名称に変更されますので、下記ロジックを外し、直接に債権外名称を商品名にセットする。END
				// EDIT BY WangAi FOR GEA_SECOND改善 START
				if ("0".equals(a011vo.getNumGetgak())) {
					a011vo.setNumGetgak("");			// 月額
	        	} else {
	        		a011vo.setNumGetgak(NumberUtil.formatNumber(a011vo.getNumGetgak(),"###,###"));			// 月額
	        	}
				// EDIT BY WangAi FOR GEA_SECOND改善 END
//				MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 START
	        	String org_kiyakuName = a011vo.getKnjKeinam();
	        	String chg_kiyakuName = convertName(a011vo.getKnjKeinam());
	        			        	
	        	// 法人個人区分（ankkohokbn）　　０，１ の場合　契約者名（knjkeinam）を表示 (社内と社外、契約者名編集なし)
	        	if ("0".equals(a011vo.getAnkkohokbn()) || "1".equals(a011vo.getAnkkohokbn())) {
	        		a011vo.setKnjKeinam(org_kiyakuName);        		
	        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)	
	        	} else if ("2".equals(a011vo.getAnkkohokbn()) && "2".equals(a011vo.getAnkkeinamkbn())) {
	        		a011vo.setKnjKeinam(StringUtil.nullToBlank(a011vo.getknjyago()));	        		
	        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合	
	        	} else if ("2".equals(a011vo.getAnkkohokbn()) && "1".equals(a011vo.getAnkkeinamkbn())) {
	        		a011vo.setKnjKeinam(chg_kiyakuName);        	
	        	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)
	        	} else if ("3".equals(a011vo.getAnkkohokbn()) && "2".equals(a011vo.getAnkkeinamkbn())) {
	        		a011vo.setKnjKeinam(StringUtil.nullToBlank(a011vo.getknjyago()));	        		
	        	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合		        		
	        	} else if ("3".equals(a011vo.getAnkkohokbn()) && "1".equals(a011vo.getAnkkeinamkbn())) {
	        		a011vo.setKnjKeinam(chg_kiyakuName);
	        	}
	        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 END
			}

			// データ表示（下段）
			List items2 = a011Service.getShiharaiHenkouList(a011vo01);
			Iterator iterator2 = items2.iterator();
			while (iterator2.hasNext()) {
				a011vo01 = (A011VO) iterator2.next();
				// 金額を999,999に編集
				a011vo01.setNumShihagak(NumberUtil.formatNumber(a011vo01
						.getNumShihagak(), "###,###"));
			}

			// 検索条件と一致なデータがある場合
			if ((items2 != null) && (items2.size() > 0)) {

				// データ（下段）の設定
				acctForm.setListItems2(items2);
				acctForm.setFlag("1");
			} else {
				// データ（下段）表示しません
				acctForm.setFlag("0");
			}
			// データ（上段）の設定
			acctForm.setListItems(items);
			request.setAttribute("acctFormBean", acctForm);
			return mapping.findForward("success");
		}
		// テーブル利用不可能能の場合
		else {
			return mapping.findForward("dbUnable");
		}
	}
	/**
     *  契約内容一覧照会の 検索条件 を扱うクラス
     * 
     */
	private  String convertName(String strName){
			
			
		char[] chars = strName.toCharArray();
		for(int i = 0;i<chars.length;i++)
		{
			if(chars[i]=='　'){
				String[] fruit = strName.split("　");
				strName = fruit[0] + "　様";
				return strName;
			}
		}	
		
		float intLength=0;
		float fltLength =0;
		 
		intLength = strName.length();	
		intLength = intLength/2;
		fltLength =   (float)(Math.round(intLength*1))/1;
		
		strName = (String) strName.subSequence(0,(int)fltLength);
		strName = strName + "　様";
		return strName;
			
	}
}
