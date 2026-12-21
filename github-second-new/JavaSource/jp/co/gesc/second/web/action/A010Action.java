package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringEdit;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A009Service;
import jp.co.gesc.second.service.A010Service;
import jp.co.gesc.second.service.CodeMeishoHenkanService;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.StoreCodeCheckService;
import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.valueobject.A010VO;
import jp.co.gesc.second.valueobject.StoreCodeVO;
import jp.co.gesc.second.web.form.A009Form;
import jp.co.gesc.second.web.form.A010Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
/**
*
* File Name: A010Action.java (支払予定実績照会(明細)アクション)
*　　　　 
* Created: 2008/7/28
* Original Author: HeHaiQuan(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/04/15 01:17:58 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/28		HeHaiQuan		新規作成
*	1.1		2008/9/17		Zheng Chengkun	修正
*	1.2     2008/10/07      Will			修正
*	2.0		2010/4/8		JiangYun		リベートを外す
*	3.0		2013/7/19		Jiangmq			S0130002 本店集計
**/
public class A010Action extends BaseAction {
	/**
	 * テーブルフラグ変数 
	 * tableFlag = 1	テーブル利用可能 
	 * tableFlag = 0	テーブル利用不可能
	 */
	private int tableFlag;
	
	//ADD 2013/07/19 Jiangmq S0130002 本店集計 Start
    /** 預金種目が「1」であることを示します。*/
    public  static final  int   YOSHU_FUTSUU = 1;
    /** 預金種目が「2」であることを示します。*/
    public  static final  int   YOSHU_TOUZA  = 2;
    /** 預金種目が未定義または不正であることを示します*/
    public  static final  int   YOSHU_UNKNOWN = -1;

    /** 預金種目名が「普通」であることを示します。*/
    public  static final  String   FUTSUU = "普通";	// 普通預金
    /** 預金種目名が「当座」であることを示します。*/
    public  static final  String   TOUZA  = "当座";	// 当座預金
    /** 預金種目名が空白であることを示します。*/
    public  static final  String   UNKNOWN  = "";		// ""
	//ADD 2013/07/19 Jiangmq S0130002 本店集計 End

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		A010Form acctForm = (A010Form) form;
		A010Service a010Service = (A010Service) getService("A010_SERVICE",
				request);
		CodeMeishoHenkanService codMeishoHenkan = (CodeMeishoHenkanService)getService("CODEMEISHOHENKAN_SERVICE",
				request);
		
		LogCommandService logService = (LogCommandService) getService(
				"LOGCOMMAND_SERVICE", request);
		SecondService secondService = (SecondService) getService(
				"SECOND_SERVICE", request);
		
		/* StoreCodeCheckServiceを得ます*/
		StoreCodeCheckService storeCodeCheck = (StoreCodeCheckService)getService("STORECODE_SERVICE", request);
		
		//ADD 2013/7/19 Jiangmq S0130002 本店集計
		A009Service a009Service = (A009Service) getService("A009_SERVICE", request);
		
		List tableNameList = new ArrayList();
		tableNameList.add(SystemConstant.TB_GINKOMASTER);
		tableNameList.add(SystemConstant.TB_GINKOSHITENMASTER);
		tableNameList.add(SystemConstant.TB_STOREMASTER);
		tableNameList.add(SystemConstant.TB_SHIHARAI_STORESHUKEI);
		tableNameList.add(SystemConstant.TB_SHIHARAI_MEISAI);
		tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);
		tableFlag = secondService.IsDBEnale(tableNameList);
		if (tableFlag == 1) {
			// 支払予定実績照会(明細)VO
			A010VO a010vo = new A010VO();
			A010VO a010vo01 = new A010VO();
			// ストアコードを取得
			String storeCode = (String) request.getSession().getAttribute(
					"StoreCode");
			// 支払日を取得
			String dateTime = (String) request.getSession().getAttribute(
					"ankShihaymdTime");
			// 売上ストアコード
			String ankUStoreCd = acctForm.getStoreCd();
			// add by sunjiayang for S0130002 本店集計 start
			String ankKStoreCd = "";
			if("1".equals(request.getParameter("hontenFlag"))){
				ankKStoreCd = request.getParameter("storeCd2");
			}
			// add by sunjiayang for S0130002 本店集計 end
			// 一件の場合、照会の画面で直接明細を表示
			String isTanyi = (String) request.getAttribute("isTanyi");
			
			String uStoreCd = (String) request.getAttribute("uStoreCd");

			if (ankUStoreCd != null && !"1".equals(isTanyi)) {
				// STORE CODE CHECK
				StoreCodeVO storeCodeVO = new StoreCodeVO();
				
				storeCodeVO.setStoreCode1(storeCode);
				storeCodeVO.setStoreCode2(ankUStoreCd);
				storeCodeVO = (StoreCodeVO)storeCodeCheck.getStoreCodeCount(storeCodeVO);
				if(storeCodeVO.getStoreCount() == 0) {
					return mapping.findForward("failure");
				}
			}

			if ("1".equals(isTanyi)) {
				
				ankUStoreCd = uStoreCd;
				
			}

			a010vo.setAnkKStoreCd(storeCode);
			a010vo.setAnkShihaymd(dateTime);
			a010vo.setAnkUStoreCd(ankUStoreCd);
			//ADD 2013/07/19 Jiangmq S0130002 本店集計 Start
			if("1".equals(request.getParameter("hontenFlag"))){
				if("1".equals(isTanyi)){
					a010vo.setAnkKStoreCd(ankUStoreCd);
				} else {
					a010vo.setAnkKStoreCd(ankKStoreCd);
				}
			}
			//ADD 2013/07/19 Jiangmq S0130002 本店集計 End
			request.getSession().setAttribute("ankUStoreCode", ankUStoreCd);
			// データ表示（下段）
			List<A010VO> items = new ArrayList<A010VO>();
			List itemsTemp = a010Service.getShiharaiMeisaiList(a010vo);
			Iterator iterator = itemsTemp.iterator();
			while (iterator.hasNext()) {
				a010vo = (A010VO) iterator.next();
				
				// 決済データ種別の値がnullでも空（空白文字）でもないなら
				// 契約№／承認№の値がnullでも空（空白文字）でもないなら
				// 会員№／契約区分の値がnullでも空（空白文字）でもないなら
				// EDIT BY JiangYun 会員№／契約区分はいらないるので、判断条件から外す 20100408 START

				if("".equals(StringEdit.trim1Byte(a010vo.getAnkKesDshu())) 
						&& "".equals(StringEdit.trim1Byte(a010vo.getAnkKeino()))) {
				// EDIT BY JiangYun 会員№／契約区分はいらないるので、判断条件から外す 20100408 END
					continue;
				}
				
				// クレジット料(円)を999,999に編集
				a010vo.setNumCreryo(NumberUtil.formatNumber(a010vo
						.getNumCreryo(), "###,###"));
				// 契約金額(円)を999,999に編集
				a010vo.setNumKEIYAKUKIN(NumberUtil.formatNumber(a010vo
						.getNumKEIYAKUKIN(), "###,###"));
				// 頭金(円)を999,999に編集
				a010vo.setNumAtamakin(NumberUtil.formatNumber(a010vo
						.getNumAtamakin(), "###,###"));
				// 差引金額(円)を999,999に編集
				a010vo.setNumSshkZandaka(NumberUtil.formatNumber(a010vo
						.getNumSshkZandaka(), "###,###"));
				// お支払額(円)を999,999に編集
				a010vo.setNumShihagak(NumberUtil.formatNumber(a010vo
						.getNumShihagak(), "###,###"));
				// 他店等への支払を999,999に編集
				a010vo.setNumHShihagak(NumberUtil.formatNumber(a010vo
						.getNumHShihagak(), "###,###"));
				//	 EDIT BY JiangYun リベートは画面で表示しないことになるので、外す 20100408 START

				// EDIT BY JiangYun リベートは画面で表示しないことになるので、外す 20100408 END
				// ストア負担(-)を999,999に編集
				a010vo.setNumStrFutan(NumberUtil.formatNumber(a010vo
						.getNumStrFutan(), "###,###"));
				
				// EDIT BY JiangYun 手形、支払券、満期日は画面で表示しないことになるので、外す 20100408 START
				
				// EDIT BY JiangYun 手形、支払券、満期日は画面で表示しないことになるので、外す 20100408 END
				
				// 契約日の和暦変換
				String ankKEIYAKYMDWareki = DateUtil.chgSeirekiToWareki(a010vo
						.getAnkKEIYAKYMD());
				a010vo.setAnkKEIYAKYMD(ankKEIYAKYMDWareki.replace("/", "."));

				// EDIT BY JiangYun 新契約番号を使ってるので、契約番号変換を外す 2010/03/30 START
				a010vo.setAnkKeino2(a010vo.getAnkKeino());
				
				// EDIT BY JiangYun 新契約番号を使ってるので、契約番号変換を外す 2010/03/30 END
				// EDIT BY JiangYun 決済データ種別はコードではなくなりますので、ロジックを外す 20100408 START
				
				// EDIT BY JiangYun 決済データ種別はコードではなくなりますので、ロジックを外す 20100408 END
				// EDIT BY JiangYun 制度はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 START
				// 制度の設定
				a010vo.setSeiDo(a010vo.getKnjKeSdShu());
				
				// EDIT BY JiangYun 制度はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 END
				// 商品名の設定
				//if (intAnkKesDshu >= 50) {
				// EDIT BY JiangYun 債権外コード→債権外名称に変更されますので、下記ロジックを外し、直接に債権外名称を商品名にセットする。START
					a010vo.setKnjHinnam(a010vo.getAnkSainm());
				
				// EDIT BY JiangYun 債権外コード→債権外名称に変更されますので、下記ロジックを外し、直接に債権外名称を商品名にセットする。END
				// EDIT BY JiangYun 備考はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 START
				
				// EDIT BY JiangYun 備考はDBから直接に取得することになるので、下記判断ロジックを外す 20100408 END
				// EDIT BY WangAi FOR GEA_SECOND改善 START
					if ("0".equals(a010vo.getNumGetgak())) {
						a010vo.setNumGetgak("");			// 月額
		        	} else {
		        		a010vo.setNumGetgak(NumberUtil.formatNumber(a010vo.getNumGetgak(),"###,###"));			// 月額
		        	}
				// EDIT BY WangAi FOR GEA_SECOND改善 END
					
					//MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 START
		        	String org_kiyakuName = a010vo.getKnjKeinam();
		        	String chg_kiyakuName = convertName(a010vo.getKnjKeinam());
		        			        	
		        	// 法人個人区分（ankkohokbn）　　０，１ の場合　契約者名（knjkeinam）を表示 (社内と社外、契約者名編集なし)
		        	if ("0".equals(a010vo.getAnkkohokbn()) || "1".equals(a010vo.getAnkkohokbn())) {
		        		a010vo.setKnjKeinam(org_kiyakuName);		        		
		        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)	
		        	} else if ("2".equals(a010vo.getAnkkohokbn()) && "2".equals(a010vo.getankkeinamkbn())) {
		        		a010vo.setKnjKeinam(StringUtil.nullToBlank(a010vo.getknjyago()));		        		
		        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合	
		        	} else if ("2".equals(a010vo.getAnkkohokbn()) && "1".equals(a010vo.getankkeinamkbn())) {
		        		a010vo.setKnjKeinam(chg_kiyakuName);        	
		        	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)
		        	} else if ("3".equals(a010vo.getAnkkohokbn()) && "2".equals(a010vo.getankkeinamkbn())) {
		        		a010vo.setKnjKeinam(StringUtil.nullToBlank(a010vo.getknjyago()));		        		
		        	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合		        		
		        	} else if ("3".equals(a010vo.getAnkkohokbn()) && "1".equals(a010vo.getankkeinamkbn())) {
		        		a010vo.setKnjKeinam(chg_kiyakuName);
		        	}
		        	// MOD BY WANGSHUAI FOR 『契約照会画面の契約者名変更』20130221 END	
				items.add(a010vo);
				
			}

			// データ表示（中段）
			a010vo01.setAnkKStoreCd(storeCode);
			a010vo01.setAnkShihaymd(dateTime);
			a010vo01.setAnkUStoreCd(ankUStoreCd);
			//ADD 2013/07/19 Jiangmq S0130002 本店集計 Start
			if("1".equals(request.getParameter("hontenFlag"))){
				if("1".equals(isTanyi)){
					a010vo01.setAnkKStoreCd(ankUStoreCd);
				} else {
					a010vo01.setAnkKStoreCd(ankKStoreCd);
				}
			}
			//ADD 2013/07/19 Jiangmq S0130002 本店集計 End
			List items2 = a010Service.getShiharaiMeisaiList2(a010vo01);
			//add by will 2008/10/07 start
			//画面中段に一行を表示
			if(items2.size()>1){
				items2 = items2.subList(0, 1);
			}
			//add by will 2008/10/07 end
			Iterator iterator2 = items2.iterator();
			while (iterator2.hasNext()) {
				a010vo01 = (A010VO) iterator2.next();
				// 現金を999,999に編集
				a010vo01.setNumSshkZandaka(NumberUtil.formatNumber(a010vo01
						.getNumSshkZandaka(), "###,###"));
				// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START

				// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END
				// 振込手数料を999,999に編集
				a010vo01.setNumFuteryo(NumberUtil.formatNumber(a010vo01
						.getNumFuteryo(), "###,###"));
				a010vo01.setNumFurikomi(NumberUtil.formatNumber(a010vo01
						.getNumFurikomi(), "###,###"));
				// 合計を999,999に編集
				a010vo01.setNumShihagak(NumberUtil.formatNumber(a010vo01
						.getNumShihagak(), "###,###"));
				a010vo01.setNumTtlkin(NumberUtil.formatNumber(a010vo01
						.getNumTtlkin(), "###,###"));
				// 他店等への支払を999,999に編集
				a010vo01.setNumHShihagak(NumberUtil.formatNumber(a010vo01
						.getNumHShihagak(), "###,###"));											
			}

			// 検索条件と一致なデータがある場合
			if ((items != null) && (items.size() > 0)) {

				// 画面一覧対象の設定
				acctForm.setListItems(items);
				acctForm.setFlag("1");
			} else {
				// データ表示（下段）nullに設定する
				acctForm.setFlag("0");
			}
			acctForm.setListItems2(items2);
			
			request.setAttribute("shiharaiMeisaiList", items2);
			
			request.setAttribute("acctFormBean", acctForm);
			logService.updateLog("A010", "支払予定実績照会(明細)", "支払方法", request);
			
			//ADD 2013/07/19 Jiangmq S0130002 本店集計 Start
			if("1".equals(request.getParameter("hontenFlag"))){
				A009Form a009 = (A009Form) request.getSession().getAttribute("A009Form");
				
				A009VO a009vo = new A009VO();
				
				String a009dateTime = a009.getDateTime();
				
				// 支払日を取得
				String ankShihaymd = DateUtil.chgWarekiToSeireki2(a009dateTime.replace(
						".", ""));
				
				a009vo.setAnkShihacd(ankUStoreCd);
				a009vo.setAnkShihaymd(ankShihaymd);
				
				List a009items2 = a009Service.getShiharaiSakibetsuList2(a009vo);
				
				if(a009items2.size()>1){
					a009items2 = a009items2.subList(0, 1);
				}
				
				Iterator a009iterator2 = a009items2.iterator();
				while (a009iterator2.hasNext()) {
					A009VO a009vo01 = (A009VO) a009iterator2.next();
					
					// ストア負担
					a009vo01.setNumStrFutan(a009.getStrNumStrFutan());
					// 現金を999,999に編集
					a009vo01.setNumFurikomi(NumberUtil.formatNumber(a009vo01
							.getNumFurikomi(), "###,###"));
					// 振込手数料を999,999に編集
					a009vo01.setNumFuteryo(NumberUtil.formatNumber(a009vo01
							.getNumFuteryo(), "###,###"));
	
					// 合計を999,999に編集
					a009vo01.setNumTtlkin(NumberUtil.formatNumber(a009vo01
							.getNumTtlkin(), "###,###"));
					// 支払日
					String wareki = DateUtil.chgSeirekiToWareki(a009vo01
							.getAnkShihaymd());
					// 和暦変換
					a009vo01.setAnkShihaymd(wareki.replace("/", "."));
	
					// 預金種目名
					int intAnkYoshu = NumberUtil.toInt(a009vo01.getAnkYoshu());
					switch (intAnkYoshu)
					{
					case YOSHU_FUTSUU:
						// 預金種目が「1」である場合、預金種目名を「普通」に設定する
						a009vo01.setAnkYoshuname(FUTSUU);
						break;
					case YOSHU_TOUZA:
						// 預金種目が「2」である場合、預金種目名を「普通」に設定する
						a009vo01.setAnkYoshuname(TOUZA);
						break;
					case YOSHU_UNKNOWN:		// no break
					default:
						// 預金種目が未定義または不正である場合、預金種目名を「普通」に設定する
						a009vo01.setAnkYoshuname(UNKNOWN);
						break;
					}
				}
				a009.setListItems2(a009items2);
				
				request.getSession().setAttribute("A009Form", a009);
				
			}
			//ADD 2013/07/19 Jiangmq S0130002 本店集計 End
			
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
