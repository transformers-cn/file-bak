//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.ITODataNotExistException;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.WithdrawalDateVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.service.A007Service;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.A031Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.StoreCodeCheckService;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.A007VO;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A031VO;
import jp.co.gesc.second.valueobject.A031VO01;
import jp.co.gesc.second.valueobject.StoreCodeVO;
import jp.co.gesc.second.valueobject.UpdateDateVO;
import jp.co.gesc.second.web.form.A031Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: A031Action.java (ＷＥＢ申込(申込情報変更)アクション)
*　　　　 
* Created: 2012/9/15
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/15		CuiShunlin		新規作成
*	2.0		2013/3/15		SunJiaYang		追加した物件の設置先住所は「お客様住所」でプリセット
*   3.0     2013/11/18      LIQIANG         審査結果一覧（既存申込改修)
*   3.0     2013/11/25      JiangHaoRan     GU_OPTION
*   4.0		2014/02/27		Sunjiayang      S0130038 画面メニュー制御の変更
*   5.0		2014/03/24		Jiangmq			GEA3-SECOND No.16:GU引き落とし月のプルダウンの更新を6日ではなく10日に
*   6.0		2014/04/02		Jiangmq			GEA3-SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます
*	7.0		2015/01/06		SunJiaYang		ITO案件管理画面→SECONDの契約書出力画面遷移
**/
public class A031Action extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		/* タイプの転換を強制します*/
		A031Form actForm = (A031Form)form;
		
		/* 定義ActionForward*/
		ActionForward forward = new ActionForward();
		/* A031Serviceを得ます*/
		A031Service a031Service = (A031Service)getService("A031_SERVICE", request);
		
		/* A027Serviceを得ます*/
		A027Service a027Service = (A027Service)getService("A027_SERVICE", request);
		
		/* StoreCodeCheckServiceを得ます*/
		StoreCodeCheckService storeCodeCheck = (StoreCodeCheckService)getService("STORECODE_SERVICE", request);
		
		//画面制御フラグ、1：住所検索の子画面非表示
		String refresh_1 = "1";
		
		//画面制御フラグ、2：住所検索の子画面表示
		String refresh_2 = "2";
		//申込一覧検索画面の変更ボタンを押す場合
		if ("SEL".equals(actForm.getMode())) {
			//iPadの場合、セッションにセットする。
			request.getSession().setAttribute("userAgent", request.getParameter("userAgent"));
			//申込整理番号
			String aplNo = request.getParameter("aplNo");
			
			if (StringUtil.isEmpty(aplNo)) {
				addBusinessMessage(request, MessageConstant.M000009E);
				return mapping.findForward("goBack");
			}
			//Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/19
			A031VO mousikomiInfo = a031Service.getMousikomiInfo(aplNo,"");
			
			// STORE CODE CHECK
			StoreCodeVO storeCodeVO = new StoreCodeVO();
			
			storeCodeVO.setStoreCode1((String) request.getSession().getAttribute("StoreCode"));
			storeCodeVO.setStoreCode2(mousikomiInfo.getStoreCd());
			storeCodeVO = (StoreCodeVO)storeCodeCheck.getStoreCodeCount(storeCodeVO);
			if(storeCodeVO.getStoreCount() == 0) {
				return mapping.findForward("failure");
			}

			//システムエラーの場合
			if (mousikomiInfo == null) {
				forward = mapping.findForward("dbUnable");
			} else {
				//申込情報を取得する
				actForm.setMousikomi(mousikomiInfo);
				//商品区分リストと商品名リストを設定する
				setSelectList(request, actForm, a031Service);
				//入力画面へ遷移する
				forward = mapping.findForward("edit");
			}
		//変更内容を確認ボタンを押す場合
		} else if ("CHK".equals(actForm.getMode())) {
			
			List bukkenList= actForm.getMousikomi().getBukkenList();
			//画面で削除された物件をクリアする
			for (int i = bukkenList.size() - 1; i >= 0; i--) {
				A031VO01 bukken = (A031VO01)bukkenList.get(i);
				if (bukken.getHinCd() == null) {
					bukkenList.remove(i);
				}
			}
			
			//セッションから取得された変更担当者コード
			actForm.getMousikomi().setUpdateUserId((String)request.getSession().getAttribute("userId"));
			//セッションから取得された変更担当者名
			actForm.getMousikomi().setUpdateUserName((String)request.getSession().getAttribute("UserName"));
			//セッションから取得されたストアコード
			actForm.getMousikomi().setUpdateStoreCd((String)request.getSession().getAttribute("StoreCode"));
			
			if ("1".equals(actForm.getMousikomi().getPriceRadio())) {
				actForm.getMousikomi().setKetTak(actForm.getMousikomi().getInputMoney());
			} else if ("2".equals(actForm.getMousikomi().getPriceRadio())) {
				actForm.getMousikomi().setKnTak(actForm.getMousikomi().getInputMoney());
			}
			
			//再判断する
			String judgeFlag = a031Service.judgeAgain(actForm.getMousikomi());
			
			//システムエラーの場合
			if (StringUtil.isEmpty(judgeFlag)) {
				forward = mapping.findForward("dbUnable");
			//再判断の結果は失敗の場合
			} else if ("0".equals(judgeFlag)) {
				//商品区分リストと商品名リストを設定する
				setSelectList(request, actForm, a031Service);
				//入力画面へ遷移する
				forward = mapping.findForward("edit");
			//再判断の結果は１あるいは２の場合
			} else {
			    //再判定要
				if ("1".equals(judgeFlag)) {
					actForm.setCheckMessage("このお申込は再審査が必要となります。内容をご確認の上よろしければ変更依頼ボタンを押してください。内容を修正する場合は戻るボタを押してください。");
				//再判定不要
				} else if ("2".equals(judgeFlag)) {
					//actForm.setCheckMessage("元の申込内容を破棄して、情報を上書きし、元の内容は無効になります。宜しければ変更依頼ボタンを押してください。");
				}
				actForm.getMousikomi().setJudgeFlag(judgeFlag);
				forward = mapping.findForward("confirm");
			}
		//変更確認画面の取消ボタンを押す場合
		} else if ("CNL".equals(actForm.getMode())) {
			//商品区分リストと商品名リストを設定する
			setSelectList(request, actForm, a031Service);
			//入力画面へ遷移する
			forward = mapping.findForward("edit");
			
		//変更依頼ボタンを押す場合
		} else if ("UPD".equals(actForm.getMode())) {
			
			//セッションから取得された変更担当者コード
			actForm.getMousikomi().setUpdateUserId((String)request.getSession().getAttribute("userId"));
			//セッションから取得された変更担当者名
			actForm.getMousikomi().setUpdateUserName((String)request.getSession().getAttribute("UserName"));
			//セッションから取得されたストアコード
			actForm.getMousikomi().setUpdateStoreCd((String)request.getSession().getAttribute("StoreCode"));
			
			// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START
			// ログインフラグ変数を取得する
			String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
			// 社外の場合
			if("0".equals(SanyoAgent)){
				// ログインユーザID
				String userID = (String) request.getSession().getAttribute("userId");
				// 作成者IDを設定する
				actForm.getMousikomi().setAnkCreatorCd(userID);
			}
			// 社内の場合
			if("1".equals(SanyoAgent)){
				// ログインユーザID
				String ssoId= (String)request.getSession().getAttribute("CanUseWebSsoId");
				// 作成者IDを設定する
				actForm.getMousikomi().setAnkCreatorCd(ssoId);
			}
			//  ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) END
			//申込更新を行う
			String judgeFlag = a031Service.updateMousikomiInfo(actForm.getMousikomi());
			
			//システムエラーの場合
			if (StringUtil.isEmpty(judgeFlag)) {
				forward = mapping.findForward("dbUnable");
				
			//失敗の場合
			}else if ("0".equals(judgeFlag)) {
				actForm.setMode("CHK");
				forward = mapping.findForward("confirm");
				
			//成功の場合
			} else {
				//契約書を出力場合
				if ("PDF_outPut".equals(actForm.getFunctionType())) {
					actForm.setMode("REF");
					//変更完了の申込情報を再検索してから、詳細照会画面へ遷移する
					forward = mapping.findForward(getMousikomiInfoAtREF(actForm.getMousikomi().getAplNo(), request, actForm, a031Service,storeCodeCheck));
				} else {
					actForm.getMousikomi().setJudgeFlag(judgeFlag);
					forward = mapping.findForward("updataComplete");
				}
			}
		//申込検索画面へ戻る
		} else if ("BAK".equals(actForm.getMode())) {
			forward = mapping.findForward("goBack");
			
		//申込検索画面のPDFで契約書を出力ボタンを押す場合
		//Mod By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06
		} else if ("REF".equals(actForm.getMode()) || "ITOclick".equals(actForm.getMode())) {
			//申込整理番号
			String aplNo;
			//(契約書を出力場合)入力画面の取消ボタンを押す場合
			if ("PDF_outPut".equals(actForm.getFunctionType())) {
				aplNo = actForm.getMousikomi().getAplNo();
			} else {
				//契約書を出力場合、機能区分を設定
				actForm.setFunctionType("PDF_outPut");
				//Mod By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start
				//申込整理番号
				if(request.getSession().getAttribute("ankseirino") != null && !"".equals(request.getSession().getAttribute("ankseirino"))){
					aplNo = (String) request.getSession().getAttribute("ankseirino");
				} else {
					aplNo = request.getParameter("aplNo");
				}
				//Mod By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End
			}
			//画面遷移
			forward = mapping.findForward(getMousikomiInfoAtREF(aplNo, request, actForm, a031Service,storeCodeCheck));
		} else if ("PRT".equals(actForm.getMode())) {

			// 金額の表示
			String monthAmt = actForm.getMousikomi().getKetTak();
			if (StringUtil.isEmpty(monthAmt) || "0".equals(monthAmt)) {
				actForm.setMonthAmtFlg("0");
			} else {
				actForm.setMonthAmtFlg("1");
			}
			
			// 「PDF区分」をクリア
			actForm.getMousikomi().setPdfdistinguish("");
			
			// ADD BY JIANGHAORAN FOR GU_OPTION START 2013/12/24
			String secondKb = (String) request.getSession().getAttribute("SecondRKbn");
			// Mod by SUNJIAYANG for S0130038 画面メニュー制御の変更 2014/02/27 Start
			// ログインフラグ変数を取得する
			String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
			// 2014/03/04 GU制御条件を変更（至急対応）Start
			// 社内、取引区分=9以外 and 申込電話受付区分=1の場合
			String canUseTELMousikomi = "";
			canUseTELMousikomi = (String)request.getSession().getAttribute("CanUseTELMousikomi");
			if ("1".equals(SanyoAgent) && !"1".equals(canUseTELMousikomi)) {
					// 「グレードアップの解約書類を出力」アリアを表示しない
					actForm.setKaiyakuChkFlg(null);
			// 2014/03/04 GU制御条件を変更（至急対応）End
			// 社外、Second利用区分≠5 and Second利用区分≠6 の場合
			} else if("0".equals(SanyoAgent) && !SystemConstant.ANKSECONDRKBN_5.equals(secondKb) 
					&& !SystemConstant.ANKSECONDRKBN_6.equals(secondKb)){
				actForm.setKaiyakuChkFlg(null);
			} else {
			// Mod by SUNJIAYANG for S0130038 画面メニュー制御の変更 2014/02/27 End
				
				// 2020.03.31 mod by ShanYi for 「グレードアップの解約書類を出力」する機能を停止（非表示） start
//				// 「グレードアップの解約書類を出力」アリアを表示する
//				actForm.setKaiyakuChkFlg("1");
				actForm.setKaiyakuChkFlg(null);
				// 2020.03.31 mod by ShanYi for 「グレードアップの解約書類を出力」する機能を停止（非表示） end

				//MOD 2014/03/24 Jiangmq For GEA3-SECOND No.16:GU引き落とし月のプルダウンの更新を6日ではなく10日に Start
				WithdrawalDateVO withdrawalDateVO = DateUtil.getWithdrawalDateYYYYMM();
				
				actForm.setHikiOtoshimonth01(withdrawalDateVO.getHikiOtoshimonth01());

				actForm.setMonth1(withdrawalDateVO.getMonth1());
				

				actForm.setHikiOtoshimonth02(withdrawalDateVO.getHikiOtoshimonth02());
				
				actForm.setMonth2(withdrawalDateVO.getMonth2());
				//MOD 2014/03/24 Jiangmq For GEA3-SECOND No.16:GU引き落とし月のプルダウンの更新を6日ではなく10日に End
			}
			// ADD BY JIANGHAORAN FOR GU_OPTION END 2013/12/24

			// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
			//社内の場合
			if ("1".equals(SanyoAgent)){
				List secomList = a031Service.getStoreCdbySecom(request.getSession().getAttribute("StoreCode").toString());
				if(null != secomList && secomList.size()>0){
					actForm.setShowSecomEmFlg("1");
				}else{
					actForm.setShowSecomEmFlg("0");
				}
			//社外の場合
			} else {
				actForm.setShowSecomEmFlg("0");
			}
			// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
			
			forward = mapping.findForward("option");
		} else if ("SELADDR".equals(actForm.getMode())) {
			SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			
			List bukkenList= actForm.getMousikomi().getBukkenList();
			//画面で削除された物件をクリアする
			for (int i = bukkenList.size() - 1; i >= 0; i--) {
				A031VO01 bukken = (A031VO01)bukkenList.get(i);
				if (bukken.getHinCd() == null) {
					bukkenList.remove(i);
				}
			
			}
			/**テーブルフラグ変数
			 * tableFlag = 1	テーブル利用可能
			 * tableFlag = 0	テーブル利用不可能
			 */
			int tableFlag;							
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			tableNameList.add(SystemConstant.TB_YUBINNOMASTER);
			
			tableFlag = secondService.IsDBEnale(tableNameList);	
			
			A027VO01 a027vo01 = new A027VO01();
			
			a027vo01.setZipNo1(actForm.getPostCd1());
			a027vo01.setZipNo2(actForm.getPostCd2());
			//テーブル利用可能の場合
			if (tableFlag == 1){			
				a027vo01 = a027Service.getAddrList(a027vo01);
				// 住所選択は必要となる
				if ("1".equals(a027vo01.getIsPopWIn())) {
					request.setAttribute("refresh", refresh_2);
				} else {
					request.setAttribute("refresh", refresh_1);
					a027vo01.operateAddr();
					request.setAttribute("addsechizipNo1", a027vo01.getZipNo1());
					request.setAttribute("addsechizipNo2", a027vo01.getZipNo2());
					request.setAttribute("addrValue1", a027vo01.getKnjAddr1());
					request.setAttribute("addrValue2", a027vo01.getKnjAddr2());
					request.setAttribute("addrValue4", a027vo01.getAnkAddr1());
					request.setAttribute("addrValue5", a027vo01.getAnkAddr2());
					request.setAttribute("shikucd", a027vo01.getAnkShikucd());
				}			
			} //テーブル利用不可能能の場合
			else if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			//商品区分リストと商品名リストを設定する
			setSelectList(request, actForm, a031Service);
			forward =  mapping.findForward("edit");	

		// ADD BY JIANGHAORAN FOR GU_OPTION START 2013/12/24
		} else if ("KAIYAKU".equals(actForm.getMode())) {
			
			// 「引落月」をクリア
			actForm.setHikiOtoshimonth("");
			// 「解約金」をクリア
			actForm.setGu_kaiyakukin("");
			// 「清算金額合計」をクリア
			actForm.setGu_allfees("");
			// 「消費税」をクリア
			actForm.setGu_kintax("");
			// 「表示用解約金」をクリア
			actForm.setGu_kaiyakukin1("");
			
			// 検索条件を取得する
			// 契約営業部コード		
			String ankkeieigcd = request.getParameter("ankkeieigcd");
			// 契約番号		
			String ankkeino = request.getParameter("ankkeino");
			// 業務区分		
			String ankgkbn = request.getParameter("ankgkbn");
			
			// 検索条件を設定
			A006VO a006VO = new A006VO();
			a006VO.setAnkKeieigcd(ankkeieigcd);
			a006VO.setAnkKeino(ankkeino);
			a006VO.setAnkGkbn(ankgkbn);
			a006VO.setStoreCode((String) request.getSession().getAttribute("StoreCode"));
			
			A006Service a006Service = (A006Service)getService("A006_SERVICE", request);
			
			// 解約情報を取得
			List items = a006Service.getKaiyaku(a006VO);
			
			if (items != null && items.size() > 0) {
				
				
				a006VO = (A006VO)items.get(0);
				
				// 解契約情報編集する
				editKeiyaku(a006VO, request, actForm);
				
	        	actForm.setA006VO(a006VO);
	        	
	        	// 解約書出力フラグに"1"を設定する
	        	actForm.getMousikomi().setKaiyakuFlg("1");
				
				// PDF出力用データを取得する。
				setPdfDate(actForm);
			} else {
				// 解約書出力フラグに"0"を設定する
				actForm.getMousikomi().setKaiyakuFlg("0");
			}
			
			forward = mapping.findForward("option");
			
		}
		// ADD BY JIANGHAORAN FOR GU_OPTION END 2013/12/24
		saveToken(request);
		return forward;
	}
	//商品区分リストと商品名リストを設定する
	private void setSelectList(HttpServletRequest request, A031Form actForm, A031Service a031Service) {
		//商品区分リストを取得する
		List<A028VO01> hinKbnList = a031Service.getHinKbnList();
		actForm.setHinKbnCollectionSelect((A028VO01[])hinKbnList.toArray(new A028VO01[hinKbnList.size()]));
		//商品区分リストから「申込済商品」を削除する
		hinKbnList.remove(0);
		actForm.setNewHinKbnCollectionSelect((A028VO01[])hinKbnList.toArray(new A028VO01[hinKbnList.size()]));
		
		//商品名リストを取得する
		List<A028VO01> hinNameList = a031Service.getHinNameList((String)request.getSession().getAttribute("StoreCode"));
		A028VO01[] hinNameArray = (A028VO01[])hinNameList.toArray(new A028VO01[hinNameList.size()]);
		actForm.setHinNameCollectionSelect(hinNameArray);
	}
	//
	private String getMousikomiInfoAtREF(String aplNo, HttpServletRequest request, A031Form actForm, A031Service a031Service, StoreCodeCheckService storeCodeCheck) throws ITODataNotExistException{
		/* A007Serviceを得ます*/
		A007Service sedA007Service = (A007Service)getService("A007_SERVICE", request);
		// Mod By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/16 Start
		String mode = actForm.getMode();
		if (StringUtil.isEmpty(aplNo)) {
			if("ITOclick".equals(mode)){
				throw new ITODataNotExistException("");
			} else {
				addBusinessMessage(request, MessageConstant.M000009E);
				return "goBack";
			}
		}
		//申込情報を取得する
		A031VO mousikomiInfo = a031Service.getMousikomiInfo(aplNo,mode);
		// Mod By SunJiaYang for ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/16 End
		
		// STORE CODE CHECK
		StoreCodeVO storeCodeVO = new StoreCodeVO();
		
		storeCodeVO.setStoreCode1((String) request.getSession().getAttribute("StoreCode"));
		storeCodeVO.setStoreCode2(mousikomiInfo.getStoreCd());
		storeCodeVO = (StoreCodeVO)storeCodeCheck.getStoreCodeCount(storeCodeVO);
		if(storeCodeVO.getStoreCount() == 0) {
			return "failure";
		}
		
		//システムエラーの場合
		if (mousikomiInfo == null) {
			return "dbUnable";
		} else {
			//申込情報
			actForm.setMousikomi(mousikomiInfo);
			
			//電話申込利用可能
			String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
			
			A007VO sedA007VO = new A007VO();
			sedA007VO.setAnkUserId(PcToAcosUtility.pcToAcos((String) request.getSession().getAttribute("StoreCode")));
			
			actForm.setEnableUpdate("");
			actForm.setEnableOutput("");
			
			//社外、及び契約書出力可能フラグ=可の場合
			if ("0".equals(SanyoAgent) && "1".equals(mousikomiInfo.getEnableOutput())) {
				//契約書作成可否フラグ=可の場合変更ボタンは
				if ("1".equals(mousikomiInfo.getEnableUpdate())) {
					//表示
					actForm.setEnableUpdate("1");
				} else {
					//GrayOut
					actForm.setEnableUpdate("0");
				}
				//契約書作成可否フラグ=可の場合契約書出力ボタンは
				if ("1".equals(mousikomiInfo.getEnableOutput())) {
					//表示
					actForm.setEnableOutput("1");
				} else {
					//GrayOut
					actForm.setEnableOutput("0");
				}
			}
			//社内の場合
			if ("1".equals(SanyoAgent)) {
				//契約書出力可能フラグ=可の場合契約書出力ボタンは
				if("1".equals(mousikomiInfo.getEnableOutput())) {
					//表示
					actForm.setEnableOutput("1");
				} else {
					//GrayOut
					actForm.setEnableOutput("0");
				}
			}
			return "confirm";
		}
	}
	

	// ADD BY JIANGHAORAN FOR GU_OPTION START 2013/12/24
	
	/**
	 * 解約契約情報編集
	 * 
	 * @param a006VO 契約内容照会VO
	 * @param request リクエスト
	 */
	private void editKeiyaku(A006VO a006VO, HttpServletRequest request, A031Form actForm) {
		
		UpdateDateService updateDateservice = (UpdateDateService) getService("UpdateDate_SERVICE", request);
		
		String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
		
		UpdateDateVO updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);

    	// 金額を999,999に編集
    	if ("0".equals(a006VO.getNumGetgak())) {
    		a006VO.setNumGetgak("");			// 月額
    	} else {
    		a006VO.setNumGetgak(NumberUtil.formatNumber(a006VO.getNumGetgak(),"###,###"));			// 月額
    	}
    	
    	if ("0".equals(a006VO.getNumKeikin())) {
    		a006VO.setNumKeikin("");	// 契約金額
    	} else {
    		a006VO.setNumKeikin(NumberUtil.formatNumber(a006VO.getNumKeikin(),"###,###"));	// 契約金額
    	}
    	
    	a006VO.setNumSotzangoDb(NumberUtil.formatNumber(a006VO.getNumSotzango(),"###,###")); // 解約金計算用想定残高（DBに「想定残高後」を取得する）
    	
    	a006VO.setNumSotzango(this.getSouteiZandaka(a006VO, updateDateVO));            // 想定残高（画面表示用）

    	a006VO.setNumSotzango(NumberUtil.formatNumber(a006VO.getNumSotzango(),"###,###"));		// 想定残高（画面表示用）
    	
    	// 日付をH99.99に編集
    	String ankKanym = a006VO.getAnkKanym();
    	
    	// ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 Start
    	a006VO.setAnkkanym_DB(ankKanym);
    	
    	//引落日(年月)1
    	String withdrawal01YYYYMM = actForm.getHikiOtoshimonth01().replaceAll("年", "").replaceAll("月", "");
    	//引落日(年月)2
    	String withdrawal02YYYYMM = actForm.getHikiOtoshimonth02().replaceAll("年", "").replaceAll("月", "");
    	
    	//完了年月
    	String payYYYYMMDD = a006VO.getAnkkanym_DB();
    	
    	//option削除フラグ
    	actForm.setOptionDelValue("");
    	
    	if (!StringUtil.isBlank(withdrawal01YYYYMM) && !StringUtil.isBlank(payYYYYMMDD) && withdrawal01YYYYMM.length() == 6 && payYYYYMMDD.length() == 6) {
    		if (NumberUtil.isNumber(withdrawal01YYYYMM) && NumberUtil.isNumber(payYYYYMMDD)) {
    			//引落日(年月)1 >= 完了年月
    			if (NumberUtil.toInt(withdrawal01YYYYMM) >= NumberUtil.toInt(payYYYYMMDD)) {
    				//option削除値
    				if (!StringUtil.isBlank(actForm.getOptionDelValue())) {
    					actForm.setOptionDelValue(actForm.getOptionDelValue() + "," + actForm.getMonth1());
    				} else {
    					actForm.setOptionDelValue(actForm.getMonth1());
    				}
    			}
    		}
    	}
    	
    	if (!StringUtil.isBlank(withdrawal02YYYYMM) && !StringUtil.isBlank(payYYYYMMDD) && withdrawal02YYYYMM.length() == 6 && payYYYYMMDD.length() == 6) {
    		if (NumberUtil.isNumber(withdrawal02YYYYMM) && NumberUtil.isNumber(payYYYYMMDD)) {
    			//引落日(年月)2 >= 完了年月
    			if (NumberUtil.toInt(withdrawal02YYYYMM) >= NumberUtil.toInt(payYYYYMMDD)) {
    				//option削除フラグ=1
    				if (!StringUtil.isBlank(actForm.getOptionDelValue())) {
    					actForm.setOptionDelValue(actForm.getOptionDelValue() + "," + actForm.getMonth2());
    				} else {
    					actForm.setOptionDelValue(actForm.getMonth2());
    				}
    			}
    		}
    		
    	}
    	// ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 End

    	String kanryoYM = DateUtil.chgSeirekiToWareki(this.getDate(ankKanym));	// 支払完了年月
    	
    	if (kanryoYM == null) {
    		a006VO.setAnkKanym("");
    	} else if (kanryoYM.length() < 5) {
    		a006VO.setAnkKanym(kanryoYM);
    	} else {
    		a006VO.setAnkKanym(kanryoYM.substring(0, 3) + "." + kanryoYM.substring(3, 5));
    	}
    	
    	// 郵便番号を999-9999に編集
    	String zipno = a006VO.getAnkZipno();
    	if (zipno == null) {
    		a006VO.setAnkZipno("");
    	} else if (zipno.length() < 3) {
    		a006VO.setAnkZipno(zipno);
    	} else {
    		a006VO.setAnkZipno(zipno.substring(0, 3) + "-" + zipno.substring(3));
    	}
    	//申込日≠ブランク　かつ　整理番号≠ブランクの場合
    	if(!"".equals(a006VO.getAnkMouym()) && a006VO.getAnkMouym() !=null && !"".equals(a006VO.getAnkSeino()) 
    	   && a006VO.getAnkSeino() !=null){
    		//旧契約の場合:承認番号＝申込日の和暦のYYMM－整理番号
    		if(!"".equals(a006VO.getAnkAkeieigcd()) && a006VO.getAnkAkeieigcd() !=null && !"".equals(a006VO.getAnkAkeino()) 
		        	   && a006VO.getAnkAkeino() !=null){
		        kanryoYM = DateUtil.chgSeirekiToWareki(Integer.parseInt(a006VO.getAnkMouym()));
		        a006VO.setAnkTyumonNo(kanryoYM.substring(1,5) + "-" + a006VO.getAnkSeino());// 承認番号
    		//新契約の場合:承認番号＝申込日の西暦の下二桁YYMM整理番号
    		}else{
    			a006VO.setAnkTyumonNo(a006VO.getAnkMouym().substring(2,6) + a006VO.getAnkSeino());// 承認番号
    		}
    	}else{
    		a006VO.setAnkTyumonNo("");//承認番号
    	}

    	// 契約番号表示処理
    	
    	// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
    	a006VO.setAnkKeino1(a006VO.getAnkKeino());
    	String keino = null;
    	if (StringUtil.isBlank(a006VO.getAnkAkeino())) {
    		// 新データの契約番号は　契約番号で表示する
    		keino = a006VO.getAnkKeino();
        // 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
    	} else {
    		// 旧データの契約番号は　相手先契約営業部コード △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
    		keino = StringUtil.nullToBlank(a006VO.getAnkAkeieigcd()) + "　" +a006VO.getAnkAkeino();
    	}
    	a006VO.setAnkKeino(keino);
    	String org_kiyakuName = a006VO.getKnjKeinam();
    	String chg_kiyakuName = convertName(a006VO.getKnjKeinam());
    			        	
    	// 法人個人区分（ankkohokbn）　　０，１ の場合　契約者名（knjkeinam）を表示 (社内と社外、契約者名編集なし)
    	if ("0".equals(a006VO.getAnkKohokbn()) || "1".equals(a006VO.getAnkKohokbn())) {
    		a006VO.setKnjKeinam(org_kiyakuName);		        		
    	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)	
    	} else if ("2".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
    		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
    	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合	
    	} else if ("2".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
    		a006VO.setKnjKeinam(chg_kiyakuName);		        	
    	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)
    	} else if ("3".equals(a006VO.getAnkKohokbn()) && "2".equals(a006VO.getAnkKeinamkbn())) {
    		a006VO.setKnjKeinam(StringUtil.nullToBlank(a006VO.getKnjYago()));		        		
    	// 法人個人区分（ankkohokbn）　　３ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合		        		
    	} else if ("3".equals(a006VO.getAnkKohokbn()) && "1".equals(a006VO.getAnkKeinamkbn())) {
    		a006VO.setKnjKeinam(chg_kiyakuName);
    	}

	}
	
	/**
	 * 想定残高編集
	 * 
	 * @param a006VO 契約内容照会VO
	 * @param updateDateVO 更新したダミー日付VO
	 * 
	 * @return 想定残高
	 */
	private String getSouteiZandaka(A006VO a006VO, UpdateDateVO updateDateVO) {
		
		//int numSotzanzen = Integer.valueOf(a006VO.getNumSotzanzen());
		Long numSotzanzen = Long.valueOf(a006VO.getNumSotzanzen());
        if (a006VO.getNumSotzanzen() == null || "".equals(a006VO.getNumSotzanzen())) {
        	numSotzanzen = 0L;
        }
        
        long souteiZan = numSotzanzen;
        if (updateDateVO.getAnkTblKsnymd() != null && updateDateVO.getAnkTblKsnymd().length() == 8) {
        	int updatebi = Integer.parseInt(updateDateVO.getAnkTblKsnymd());
        	int hikakubi = Integer.parseInt(DateUtil.addDay(updateDateVO.getAnkTblKsnymd(),1).substring(0,6) + a006VO.getAnkShihabi());
        	//OTRにより、更新したダミー日付≧ダミー日付＋１日の年月＋支払日の場合、想定残高は（後）でセットする。
        	if(updatebi >= hikakubi){
        		//souteiZan = Integer.valueOf(a006VO.getNumSotzango());
        		souteiZan = Long.valueOf(a006VO.getNumSotzango());
        	}
        }
        
        return "" + souteiZan;
        
	}
	
	/**
	 * 名前編集
	 * 
	 * @param strName 名前
	 * @return 編集した名前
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
	

	
	/*
	 * 日付を文字列を元に設定する
	 */
	private int getDate(String ankKanym) {
		
		// 日付を保持します
        GregorianCalendar calendar = new GregorianCalendar();
        
    	if (ankKanym == null || "".equals(ankKanym)) {
    		
    		// 年を設定します。
            calendar.set(Calendar.YEAR, 0);

    		// 月を設定します。
            calendar.set(Calendar.MONTH, 0 - 1);
            
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
    	
    	} else if (ankKanym.length() <= 2) {
    		
    		int year = Integer.parseInt(ankKanym);

    		// 年を設定します。
            calendar.set(Calendar.YEAR, year);

    		// 月を設定します。
            calendar.set(Calendar.MONTH, 0 - 1);
            
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
    		
    	} else {
    		
    		int length = ankKanym.length( );
    		
    		int year = Integer.parseInt(ankKanym.substring(0, length-2));
    		
    		int month = Integer.parseInt(ankKanym.substring(length-2));

    		// 既に２桁年の範囲外ならそのままとする
            if (year >= 0 && year < 100) {
            	
            	// ３桁以下ならしきい値で区切って４桁に変換
            	if (year < 50) {
            		
            		year = year + 2000;
            		
            	} else {
            		
            		year = year + 1900;
            		
            	}
            	
            }
            
            // 年を設定します。
            calendar.set(Calendar.YEAR, year);

    		// 月を設定します。
            calendar.set(Calendar.MONTH, month - 1);
            
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
            	
    	}
        
        int month = calendar.get(Calendar.MONTH) + 1;
        
        return Integer.parseInt("" + calendar.get(Calendar.YEAR) + StringUtil.zeroPadding(""+month,2) + calendar.get(Calendar.DATE));
			
	}	
	
	/**
	 * PDF出力用データを取得する
	 * 
	 * @param a031VO
	 *            ＷＥＢ申込(申込情報変更-申込)VO
	 */
	private void setPdfDate(A031Form a031Form) {
		A031VO a031VO = a031Form.getMousikomi();
		A006VO a006VO = a031Form.getA006VO();
		// 契約者住所
		a031VO.setGu_knjjusho(a006VO.getKnjJusho());
		// 契約者商号
		a031VO.setGu_knjkeinam(a006VO.getKnjKeinam());
		// 契約者
		a031VO.setGu_knjkeinam(a006VO.getKnjKeinam());
		// 契約日
		a031VO.setGu_ankkeiymd(a006VO.getAnkKeiymd());
		// 月額リース料（税別）
		a031VO.setGu_numgetgak(a006VO.getNumGetgak());
		// 回数
		a031VO.setGu_numkeicnt(a006VO.getNumKeicnt());
		// リース料総額（税別）
		a031VO.setGu_cnt_amt(a006VO.getNumKeikin());
		// 解約契約番号
		a031VO.setGu_ankkeino(a006VO.getAnkKeino());
		// 解約契約番号
		a031VO.setGu_ankkeino1(a006VO.getAnkKeino1());
		// 代表リース物件
		a031VO.setGu_knjhinnam(a006VO.getKnjHinnam());

	}
	// ADD BY JIANGHAORAN FOR GU_OPTION END 2013/12/24
}