package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.UnicodeConverter;
import jp.co.gesc.base.valueobject.WithdrawalDateVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.service.A026Service;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.A028Service;
import jp.co.gesc.second.service.A029Service;
import jp.co.gesc.second.service.A031Service;
import jp.co.gesc.second.service.KeiyakuSyoPdfService;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.StoreCodeCheckService;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO03;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A029VO01;
import jp.co.gesc.second.valueobject.A031VO;
import jp.co.gesc.second.valueobject.A031VO01;
import jp.co.gesc.second.valueobject.StoreCodeVO;
import jp.co.gesc.second.valueobject.UpdateDateVO;
import jp.co.gesc.second.web.form.SampleRequestForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: SampleRequestAction.java (簡単申込と簡単契約)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/13		Sunjiayang   　新規作成
*　2.0		2014/02/14		Jiangmq		   S0130038 受付日、承認番号、ステータス、取組条件追加表示
*　3.0		2014/02/27		Sunjiayang   　S0130038 画面メニュー制御の変更
*  4.0		2014/03/24		Jiangmq		   GEA3-SECOND No.16:GU引き落とし月のプルダウンの更新を6日ではなく10日に
*  5.0		2014/03/18		SunJiaYang   　GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*  6.0		2014/04/02		Jiangmq		   GEA3-SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます
*  7.0		2015/01/19		SunJiaYang	   ITO案件管理画面→SECONDの契約書出力画面遷移  
**/
public class SampleRequestAction extends BaseAction{
	/**
	 * doExecuteメソッド
	 */
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request, 
			HttpServletResponse response) throws Exception {
		
		String className = getClass().getName();
		// 定義ActionForward
		ActionForward forward = new ActionForward();
		// samplerequestformを取得する
		SampleRequestForm actForm = (SampleRequestForm)form;
		// A026Serviceを取得得する
		A026Service a026Service = (A026Service)getService("A026_SERVICE", request);		
		// A027Serviceを取得得する
		A027Service a027Service = (A027Service)getService("A027_SERVICE", request);
		// A028Serviceを取得得する
		A028Service a028Service = (A028Service)getService("A028_SERVICE", request);
		// A029Serviceを取得得する
		A029Service a029Service = (A029Service)getService("A029_SERVICE", request);
		// A031Serviceを取得得する
		A031Service a031Service = (A031Service)getService("A031_SERVICE", request);
		// secondServiceを取得得する
		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		// StoreCodeCheckServiceを得ます
		StoreCodeCheckService storeCodeCheck = (StoreCodeCheckService)getService("STORECODE_SERVICE", request);

		// 画面に情報を取得する
		A027VO01 a027vo01 = actForm.getKigyouInfo();//企業情報
		A026VO01 a026vo01 = actForm.getTantouInfo();//担当者情報
		
		//画面制御フラグ、1：住所検索の子画面非表示
		String refresh_1 = "1";
		
		//画面制御フラグ、2：住所検索の子画面表示
		String refresh_2 = "2";
		
		// ログインフラグ変数を取得する
		String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
		
		/**テーブルフラグ変数
		 * tableFlag = 1	テーブル利用可能
		 * tableFlag = 0	テーブル利用不可能
		 */
		int tableFlag;
		
		// テーブル名前のリスト
		List tableNameList = new ArrayList();
		tableNameList.add(SystemConstant.TB_WEBMAOWUSHIKOMITAIYAOU);
		
		tableFlag = secondService.IsDBEnale(tableNameList);
		
		// テーブル利用不可能能の場合
		if (tableFlag == 0){
			return mapping.findForward("dbUnable");
		}
		
		// 受付方法（６：WEB申込　０：電話申込）
		String strAnkUkehou = "";
		
		// 社外の場合（WEB申込）
		if("0".equals(SanyoAgent)){
			strAnkUkehou = SystemConstant.ANKUKEHOU_WEB;
		}
		// 社内の場合（電話申込）
		if("1".equals(SanyoAgent)){
			strAnkUkehou = SystemConstant.ANKUKEHOU_TEL;
		}
		// メッセージをクリーン
		actForm.setCheckMessage("");
		
		//userAgentをセッションにセットする。
		String ipad = "";
		if(request.getHeader("user-agent").indexOf("iPad")>=0){
			ipad = "ipad";
		}
		request.getSession().setAttribute("userAgent",ipad);
		logger.debug("userAgent:" + ipad);
		
		// 申込新規と申込変更時、ユーザ情報を取得する
		if (("0".equals(SanyoAgent)) && ("New".equals(actForm.getMode()) || "Change".equals(actForm.getMode()))){
			// ユーザIDを取得する
			String userId = (String) request.getSession().getAttribute("userId");
			if(StringUtil.isNotEmpty(userId)){
				a026vo01.setUserId(userId);
			} else {
				a026vo01.setUserId("");
			}
			
			/** ユーザ情報を取得する
			 検索条件:
			 		  userId     			担当者ID
			 検索用テーブル:
			 		  UN1M001　     			ストアユーザM
			 		  UN2M003　     			ｽﾄｱM
			 検索項目:
			 		  userId     			担当者ID
			 		  userName   			担当者名
			          userMail      		メールアドレス
			          userMail2 			メールアドレス２
			          ankJudgeResultNotice  審査結果メール通知可能フラグ　登録者
			*/
			a026vo01 = a026Service.getUserInfo(a026vo01);
		}
		// 申込新規の場合
		if ("New".equals(actForm.getMode())) {
			
			//担当者情報確認A026Form（actForm）を初期化する。
			HttpSession session = request.getSession();
			
			// 受付方法－WEB申込と電話申込を設定する。
			a026vo01.setAnkUkehou(strAnkUkehou);
			
			// 社外の場合
			if("0".equals(SanyoAgent)){
				// メールアドレスが取得できなかった場合
				if (a026vo01.getUserMail() == null || a026vo01.getUserMail().trim().length() < 1) {
					addBusinessMessage(request, MessageConstant.ERR042);
					a026vo01.setCanPress("0");				
				} else {
					a026vo01.setCanPress("1");
				}
				a026vo01.setUserMailInit(a026vo01.getUserMail());
				a026vo01.setUserMail2Init(a026vo01.getUserMail2());
				
				// Second利用を判断して、契約書出力可能フラグを設定する。		
				String secondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
				if ("2".equals(secondRKbn)) {
					a026vo01.setAnkContractOutputFlg("0");
				} else if (SystemConstant.ANKSECONDRKBN_3.equals(secondRKbn) || SystemConstant.ANKSECONDRKBN_4.equals(secondRKbn)
						|| SystemConstant.ANKSECONDRKBN_5.equals(secondRKbn)
						|| SystemConstant.ANKSECONDRKBN_6.equals(secondRKbn)) {
					a026vo01.setAnkContractOutputFlg("1");
				}
			} 
			// 社内の場合
			if("1".equals(SanyoAgent)){
				// セッションから社員ｺｰﾄﾞと社員名称を取得して、VOにセットする
				a026vo01.setUserId((String)session.getAttribute("userId"));
				a026vo01.setUserName((String)session.getAttribute("UserName"));
				// 「次へ」ボタンは押す可能になる。
				a026vo01.setCanPress("1");
				// 受付方法のﾃﾞﾌｫﾙﾄ値を設定する。
				actForm.setAnkUkehou(a026vo01.getAnkUkehou());	
				// 契約書出力可能フラグ
				a026vo01.setAnkContractOutputFlg("1");
				// 申込コメントをクリック
				a026vo01.setKnjMouCmt("");
			}
			a026vo01.setStoreCode((String)request.getSession().getAttribute("StoreCode"));
			a026vo01.setStoreName((String)request.getSession().getAttribute("StoreName"));
			a026vo01.setCanUseMdfy((String)request.getSession().getAttribute("CanUseMdfy"));
			a026vo01.setCanUseMousikomi((String)request.getSession().getAttribute("CanUseMousikomi"));
			a026vo01.setCanUseShiharai((String)request.getSession().getAttribute("CanUseShiharai"));
			a026vo01.setCanUseWebMousikomi((String)request.getSession().getAttribute("CanUseWebMousikomi"));
			// お取扱店担当者の初期化
			a026vo01.setStoreUserName("");
			a026vo01.setUkeYear("");
			a026vo01.setUkeMonth("");
			a026vo01.setUkeMinute("");
			a026vo01.setUkeHour("");
			a026vo01.setUkeDay("");
			// 画面にユーザ情報に設定する
			actForm.setTantouInfo(a026vo01);
			
			// a027vo01を取得する			
			A027VO01 a027vo02 = new A027VO01();

			// 取引先コードを取得する
			if(request.getParameter("ankKokno") != null){
				a027vo02.setAcc_cd(request.getParameter("ankKokno"));
			} else {
				a027vo02.setAcc_cd("");
			}
			// WEBService－「取引先情報照会」Webサービスを呼び出し、既契約の取引先情報を取得する
			a027vo01 = a027Service.getDataFromWebService(a027vo02);
			
			a027vo01 = a027Service.trimCompanyData(a027vo01);
			
			//処理を初期化します			
			a027vo01 = a028Service.init(a027vo01,strAnkUkehou,a026vo01); 	//電話申込対応
			
			//ＦＡＸ連絡区分flgの追加
			A028VO01 a028vo01 = new A028VO01();
			a028vo01.setAnkStrcd(a026vo01.getStoreCode());
			a027vo01 = a028Service.getAnkFaxRenkbn(a027vo01,a028vo01);
			// ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START
			//物件情報の初期化
			List bukkenList = a027vo01.getBukkenList();
			//物件情報をセットする
			A027VO03 bukken = new A027VO03();
			
			//設置先区分
			bukken.setSechiKbn(SystemConstant.STRMSG_SECHIJUSHO_SAME);
			//設置先区分名称
			bukken.setSechiKbnNm(SystemConstant.STRMSG_SECHIJUSHO_NM_SAME);
			//商品区分
			bukken.setHinKbn(SystemConstant.STRMSG_HINKBN);
			//商品区分名称
			bukken.setHinKbnNm(SystemConstant.STRMSG_HINKBNNM);
			//設置先住所市区以下（詳細）HIDDEN
			
			bukkenList.add(bukken);
			// ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します END
			// 画面に企業情報に設定する
			actForm.setKigyouInfo(a027vo01);
			
			forward =  mapping.findForward("shinki");	
			logger.debug(className + " going out " + actForm.getMode());
		
		// 申込変更の場合
		} else if ("Change".equals(actForm.getMode())){
			
			// 整理番号を取得する
			String ankseirino = request.getParameter("ankseirino");
			if(StringUtil.isEmpty(ankseirino)){
				logger.debug(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.M000009E));
				return mapping.findForward("failure");
			} else {
				// 画面に整理番号をセート
				actForm.setAnkseirino(ankseirino);
			}

			// 画面にユーザ情報に設定する
			actForm.setTantouInfo(a026vo01);
			
			//Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/19
			// 申込整理番号により、「申込照会」Webサービスを呼び出し、申込情報を取得する。
			A031VO a031vo = a031Service.getMousikomiInfo(ankseirino,"");
			
			//ADD 2014/02/14 Jiangmq For S0130038 受付日、承認番号、ステータス、取組条件追加表示 Start
			//ステータス
			a031vo.setAnksts(StringUtil.nullToBlank(actForm.getAnksts()));
			
			//申込受付日
			if (!"".equals(StringUtil.trimAll(StringUtil.nullToBlank(actForm.getAnkmosymd())))) {
				String ankRequestYmd = DateUtil.chgSeirekiToWareki(Integer.parseInt(StringUtil.trimAll(StringUtil.nullToBlank(actForm.getAnkmosymd()))));
				a031vo.setAnkmosymd(ankRequestYmd.substring(0, 3) + "." + ankRequestYmd.substring(3, 5) + "." + ankRequestYmd.substring(5));
			}
			//ADD 2014/02/14 Jiangmq For S0130038 受付日、承認番号、ステータス、取組条件追加表示 End		
			
			String secondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
			// Second利用を判断して、契約書出力可能フラグを設定する。
			if ("2".equals(secondRKbn)) {
				a031vo.setEnableOutputForPdf("0");
			} else if (SystemConstant.ANKSECONDRKBN_3.equals(secondRKbn) || SystemConstant.ANKSECONDRKBN_4.equals(secondRKbn)
					|| SystemConstant.ANKSECONDRKBN_5.equals(secondRKbn)
					|| SystemConstant.ANKSECONDRKBN_6.equals(secondRKbn)) {
				a031vo.setEnableOutputForPdf("1");
			}
			
			// STORE CODE CHECK
			StoreCodeVO storeCodeVO = new StoreCodeVO();
			// SESSIONからストアコード
			storeCodeVO.setStoreCode1((String) request.getSession().getAttribute("StoreCode"));
			// 検索したストアコード
			storeCodeVO.setStoreCode2(a031vo.getStoreCd());
			
			// 金額の表示
			String monthAmt = a031vo.getKetTak();
			if (StringUtil.isEmpty(monthAmt) || "0".equals(monthAmt)) {
				actForm.setMonthAmtFlg("0");
			} else {
				actForm.setMonthAmtFlg("1");
			}
			
			// 「PDF区分」をクリア
			actForm.getMousikomi().setPdfdistinguish("");
			
			String secondKb = (String)request.getSession().getAttribute("SecondRKbn");
			// Mod by SUNJIAYANG for S0130038 画面メニュー制御の変更 2014/02/27 Start
			// 2014/03/04 GU制御条件を変更（至急対応）Start
			// 社内、取引区分=9以外 and 申込電話受付区分≠1の場合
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
			}else{
				actForm.setShowSecomEmFlg("0");
			}
			// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
						
			/** ストアコード件数を取得する
			 検索条件:
			 		  storeCode1    SESSIONからストアコード
			 		  storeCode2    検索したストアコード
			 検索用テーブル:
			 		  UN2M003　     ｽﾄｱM
			 検索項目:
			 		  storeCount     アカウント
			*/
			storeCodeVO = (StoreCodeVO)storeCodeCheck.getStoreCodeCount(storeCodeVO);
			// 該当ストアコードが存在しない場合
			if(storeCodeVO.getStoreCount() == 0) {
				return mapping.findForward("dbUnable");
			}
			// A006VOを初期化
			actForm.setA006VO(null);
			// システムエラーの場合
			if (a031vo == null) {
				forward = mapping.findForward("dbUnable");
			} else {
				// 画面に企業情報と物件情報に設定する
				actForm.setMousikomi(a031vo);
				// 商品区分リストと商品名リストを設定する
				setSelectList(request, actForm, a031Service);
				// gson化
				Gson gson = new Gson();
				request.getSession().removeAttribute("lease_apply_data_original");
				request.getSession().setAttribute("lease_apply_data_original", gson.toJson(actForm));
				// 入力画面へ遷移する
				forward = mapping.findForward("honkou");
			}
		// 変更ボタンをクリックの場合
		} else if("Moushihenkou".equals(actForm.getMode())){
			// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 Start
			List bukkenList= actForm.getMousikomi().getBukkenList();
			//画面で削除された物件をクリアする
			for (int i = bukkenList.size() - 1; i >= 0; i--) {
				A031VO01 bukken = (A031VO01)bukkenList.get(i);
				if (bukken.getHinCd() == null || "".equals(bukken.getBukkenSakujyoHidden())) {
					bukkenList.remove(i);
				} else {
					bukken.setBukkenSakujyoHidden("");
				}
			}
			// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 End
			// セッションから取得された変更担当者コード
			actForm.getMousikomi().setUpdateUserId((String)request.getSession().getAttribute("userId"));
			// セッションから取得された変更担当者名
			actForm.getMousikomi().setUpdateUserName((String)request.getSession().getAttribute("UserName"));
			// セッションから取得されたストアコード
			actForm.getMousikomi().setUpdateStoreCd((String)request.getSession().getAttribute("StoreCode"));
			
			if ("1".equals(actForm.getMousikomi().getPriceRadio())) {
				// 月額リース料（リース）
				actForm.getMousikomi().setKetTak(actForm.getMousikomi().getInputMoney());
				// 物件価額合計（契約額総額-リース）
				actForm.getMousikomi().setKnTak("");
			} else if ("2".equals(actForm.getMousikomi().getPriceRadio())) {
				// 月額リース料（リース）
				actForm.getMousikomi().setKetTak("");
				// 物件価額合計（契約額総額-リース）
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
				actForm.setMode("FAILURE");
				actForm.setCheckMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.M000012E));
				forward = mapping.findForward("honkou");
			//再判断の結果は１あるいは２の場合
			} else {
			    //再判定要
				if ("1".equals(judgeFlag)) {
					actForm.setCheckMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.M000013E));
				//再判定不要
				} else if ("2".equals(judgeFlag)) {
					actForm.setCheckMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.M000014E));
				}
				actForm.setMode("CHK");
				actForm.getMousikomi().setJudgeFlag(judgeFlag);
				forward = mapping.findForward("honkou");
			}
		// 申込変更の場合、webserviceへ更新
		} else if ("KOUSHIN".equals(actForm.getMode())) {
			//セッションから取得された変更担当者コード
			actForm.getMousikomi().setUpdateUserId((String)request.getSession().getAttribute("userId"));
			//セッションから取得された変更担当者名
			actForm.getMousikomi().setUpdateUserName((String)request.getSession().getAttribute("UserName"));
			//セッションから取得されたストアコード
			actForm.getMousikomi().setUpdateStoreCd((String)request.getSession().getAttribute("StoreCode"));
			
			// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START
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
				actForm.setMode("FAILURE");
				actForm.setCheckMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.M000015E));
				forward = mapping.findForward("honkou");
				
			//成功の場合
			} else {
					actForm.getMousikomi().setJudgeFlag(judgeFlag);
					request.setAttribute("successflg", "1");
					forward = mapping.findForward("honkou");
			}
		// 申込変更の場合、住所検索子画面を呼び出す
		} else if ("SELADDR".equals(actForm.getMode())) {
			// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 Start
			List bukkenList= actForm.getMousikomi().getBukkenList();
			//画面で削除された物件をクリアする
			for (int i = bukkenList.size() - 1; i >= 0; i--) {
				A031VO01 bukken = (A031VO01)bukkenList.get(i);
				if (bukken.getHinCd() == null || "".equals(bukken.getBukkenSakujyoHidden())) {
					bukkenList.remove(i);
				} else {
					bukken.setBukkenSakujyoHidden("");
				}
			
			}
			// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 End
			A027VO01 a027vo_child = new A027VO01();
			
			a027vo_child.setZipNo1(actForm.getPostCd1());
			a027vo_child.setZipNo2(actForm.getPostCd2());
			a027vo01 = a027Service.getAddrList(a027vo_child);
			// 住所選択は必要となる
			if ("1".equals(a027vo_child.getIsPopWIn())) {
				request.setAttribute("refresh", refresh_2);
			} else {
				request.setAttribute("refresh", refresh_1);
				a027vo01.operateAddr();
				request.setAttribute("addsechizipNo1", a027vo_child.getZipNo1());
				request.setAttribute("addsechizipNo2", a027vo_child.getZipNo2());
				request.setAttribute("addrValue1", a027vo_child.getKnjAddr1());
				request.setAttribute("addrValue2", a027vo_child.getKnjAddr2());
				request.setAttribute("addrValue4", a027vo_child.getAnkAddr1());
				request.setAttribute("addrValue5", a027vo_child.getAnkAddr2());
				request.setAttribute("shikucd", a027vo_child.getAnkShikucd());
			}			
			//商品区分リストと商品名リストを設定する
			setSelectList(request, actForm, a031Service);
			forward =  mapping.findForward("honkou");	
		// 契約書出力ボタンをクリックの場合
		} else if ("PRT".equals(actForm.getMode())) {

			logger.debug("begin:PdfOutputService ");

			// 社内・社外判断
			actForm.getMousikomi().setSanyoAgent((String) request.getSession().getAttribute("SanyoAgent"));

			// システム日付
			String nowDate = DateUtil.getNowDate();
			// システム日付（日）
			String nowDateDay = StringUtil.substring(nowDate, 6, 8);
			// 引落月
			String hikiOtoshimonth = null;
			//MOD 2014/03/24 Jiangmq For GEA3-SECOND No.16:GU引き落とし月のプルダウンの更新を6日ではなく10日に
			if (nowDateDay.compareTo(SystemConstant.GU_CHANGE_DAY) <= 0) {
				if ("0".equals(actForm.getHikiOtoshimonth())) {
					hikiOtoshimonth = actForm.getHikiOtoshimonth01();
				} else if ("1".equals(actForm.getHikiOtoshimonth())) {
					hikiOtoshimonth = actForm.getHikiOtoshimonth02();
				}
			} else {
				if ("1".equals(actForm.getHikiOtoshimonth())) {
					hikiOtoshimonth = actForm.getHikiOtoshimonth01();
				} else if ("2".equals(actForm.getHikiOtoshimonth())) {
					hikiOtoshimonth = actForm.getHikiOtoshimonth02();
				}
			}
			if (StringUtil.isNotEmpty(hikiOtoshimonth)) {
				// 年月編集
				hikiOtoshimonth = hikiOtoshimonth.replace("年", "").replace("月", "");

				// 解約予定日設定
				actForm.getMousikomi().setGu_finaldate(hikiOtoshimonth);
				// 最終自動振替予定日設定
				actForm.getMousikomi().setGu_finalmonth(hikiOtoshimonth);
				// 解約日設定
				actForm.getMousikomi().setGu_finaldate(hikiOtoshimonth);
				// 解約によるリース料の最終支払日設定
				actForm.getMousikomi().setGu_finalmonth(hikiOtoshimonth);
			}

			// 解約損害金（税抜）設定
			actForm.getMousikomi().setGu_kaiyakukin(actForm.getGu_kaiyakukin());
			// 清算金額合計設定
			actForm.getMousikomi().setGu_allfees(actForm.getGu_allfees());
			// 消費税設定
			actForm.getMousikomi().setGu_kintax(actForm.getGu_kintax());

			// サッビスを取得する
			KeiyakuSyoPdfService pdfOutputService = (KeiyakuSyoPdfService) getService("KEIYAKUSYO_PDF_SERVICE", request);

			// logServiceの宣言
			LogCommandService logService = (LogCommandService) getService("LOGCOMMAND_SERVICE", request);

			// UserIDを取得する,PDFファイルの作成名用
			String userID = (String) request.getSession().getAttribute("userId");

			// PDFのURLパスを取得する
			String pdfPath = pdfOutputService.createPdfFile(this.getServlet().getServletContext().getRealPath("/"), userID,
					actForm.getMousikomi());
			logger.debug("end:PdfOutputService ");

			logService.insertLog("A031", "契約書出力", "PDFで契約書を出力", request);
			return new ActionForward(pdfPath);
		// 解約選択画面へ遷移の場合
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
			forward =  mapping.findForward("honkou");	
		// 申込完了ボタンをクリックの場合	
		} else if("MOUSHIKOMI".equals(actForm.getMode())){
			
			// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start			
			List bukkenList= actForm.getKigyouInfo().getBukkenList();
			//画面で削除された物件をクリアする
			for (int i = bukkenList.size() - 1; i >= 0; i--) {
				A027VO03 bukken = (A027VO03)bukkenList.get(i);
				if (bukken.getHinCd() == null || "".equals(bukken.getBukkenSakujyoHidden())) {
					bukkenList.remove(i);
				} else {
					bukken.setBukkenSakujyoHidden("");
				}
			
			}
			// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End
			
			// リース期間のvalueはKiKanにセート
			if(StringUtil.isNotEmpty(actForm.getKigyouInfo().getShiwarayi())){
				actForm.getKigyouInfo().setKiKan(actForm.getKigyouInfo().getShiwarayi());
			}
			//データをクリーンする
			a027vo01.setSetSuDate("");		// 設立年月日
			a027vo01.setShiHonKin("");		// 資本金
			a027vo01.setNenSho("");			// 年商
			a027vo01.setKokno("");			// 旧顧客番号
			a027vo01.setSechiJuSho1("");	// 都道府県市区のフリガナ
			a027vo01.setSechiJuSho2("");	// 以下住所のフリガナ
			// 受付方法 セット
			// 社外の場合（WEB申込）
			if("0".equals(SanyoAgent)){
				a026vo01.setAnkUkehou(SystemConstant.ANKUKEHOU_WEB);
			}
			// スドア情報の入力チェックを行う
			A026VO01 a026vo01_CHK = actForm.getTantouInfo();
			a026vo01_CHK = a026Service.checkInput(a026vo01);
			
			// 処理を初期化
			a027vo01 = a028Service.initAfter(a027vo01,strAnkUkehou,a026vo01);
			
			// Add by SunJiaYang for 商品区分は「過去6か月の契約物件から選択」へ「過去6か月の契約物件から選択・その他」変更します 2014/06/01 Start
			if(a027vo01.getHinKbn().size()>0){
				List hinKbnList = a027vo01.getHinKbn();
				for(int i=0;i<hinKbnList.size();i++){
					A028VO01 a028vo01 = (A028VO01)hinKbnList.get(i);
					if (a028vo01 != null) {
						if (a028vo01.getKnjCodeName() !=null && "過去6か月の契約物件から選択".equals(a028vo01.getKnjCodeName())){
							a028vo01.setKnjCodeName("過去6か月の契約物件から選択・その他");
						} 
					}
				}
			}
			// Add by SunJiaYang for 商品区分は「過去6か月の契約物件から選択」へ「過去6か月の契約物件から選択・その他」変更します 2014/06/01 end
			
			String errFlag = a027vo01.getErrFlag();
			
			// エラー flag 0:true 1:エラー
			if ("1".equals(errFlag) || "1".equals(a026vo01_CHK.getErrFlag())) {
				return mapping.findForward("shinki");	
			} else {
				a028Service.trimApartmentData(a027vo01);
				// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start
				// 処理を初期化します
				//a027vo01 = a029Service.init(a027vo01,strAnkUkehou);
				String ret = a029Service.checkInput(a026vo01);
				if (!"0".equals(ret)) {
					return mapping.findForward("shinki");
				}
				a027vo01.setAnkAutoFaxFlg(actForm.getAnkFaxRenkbnflgHidden());
				
				// ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) START
				// 社外の場合
				if("0".equals(SanyoAgent)){
				    // ログインユーザID
					String userID = (String) request.getSession().getAttribute("userId");
					// 作成者IDを設定する
					a027vo01.setAnkCreatorCd(userID);
				}
				// 社内の場合
				if("1".equals(SanyoAgent)){
				    // ログインユーザID
					String ssoId= (String)request.getSession().getAttribute("CanUseWebSsoId");
					// 作成者IDを設定する
					a027vo01.setAnkCreatorCd(ssoId);
				}
				//  ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) END
				
				// Oracle登録
				A029VO01 a029vo01 = a029Service.insertRegistinfoA029(a027vo01, a026vo01);
				a026vo01.setWebRequest(true);
				
				// WEBService－「申込情報送信」を呼び出し、申込登録処理を行う
				a027vo01.setSsoID((String)request.getSession().getAttribute("CanUseWebSsoId"));
				// Del by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End			
				a027vo01 = a029Service.getDataFromWebService(a027vo01, a026vo01, a029vo01);
				
				request.getSession().setAttribute(SystemConstant.NUMSEQ, String.valueOf(a029vo01.getNumSeq()));
				request.setAttribute("successflg", "1");
				forward =  mapping.findForward("shinki");
			}
		// 申込新規の場合、住所検索子画面を呼び出す
		} else if ("SEL".equals(actForm.getMode())) {
			logger.debug(className + " going into " + actForm.getMode());
			
			// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start			
			List bukkenList= actForm.getKigyouInfo().getBukkenList();
			//画面で削除された物件をクリアする
			for (int i = bukkenList.size() - 1; i >= 0; i--) {
				A027VO03 bukken = (A027VO03)bukkenList.get(i);
				if (bukken.getHinCd() == null || "".equals(bukken.getBukkenSakujyoHidden())) {
					bukkenList.remove(i);
				} else {
					bukken.setBukkenSakujyoHidden("");
				}
			
			}
			// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End
			
				// 物件情報入力画面で住所検索を呼び出す
				a027vo01.setSelJuShoFlg("A028");
			// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 Start
				//a027vo01 = a027Service.getAddrList(a027vo01);
				a027vo01.setSechizipNo1(actForm.getPostCd1());
				a027vo01.setSechizipNo2(actForm.getPostCd2());
				a027vo01 = a027Service.getAddrList(a027vo01);
				// 住所選択は必要となる
				if ("1".equals(a027vo01.getIsPopWIn())) {
					request.setAttribute("refresh", refresh_2);
				} else {
					request.setAttribute("refresh", refresh_1);
					a027vo01.operateAddr();
					request.setAttribute("addsechizipNo1", a027vo01.getSechizipNo1());
					request.setAttribute("addsechizipNo2", a027vo01.getSechizipNo2());
					request.setAttribute("addrValue1", a027vo01.getKnjAddr1());
					request.setAttribute("addrValue2", a027vo01.getKnjAddr2());
					request.setAttribute("addrValue4", a027vo01.getAnkAddr1());
					request.setAttribute("addrValue5", a027vo01.getAnkAddr2());
					request.setAttribute("shikucd", a027vo01.getAnkShikucd());
				}		
				a027vo01.setSelJuShoFlg("");
				
			//処理を初期化します			
			//a027vo01 = a028Service.init(a027vo01,strAnkUkehou,a026vo01);
			// Mod by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/02 End
			
			actForm.setKigyouInfo(a027vo01);
			
			forward =  mapping.findForward("shinki");
			logger.debug(className + " going out " + actForm.getMode());
		} 
		return forward;
	}
	
	//商品区分リストと商品名リストを設定する
	private void setSelectList(HttpServletRequest request, SampleRequestForm actForm, A031Service a031Service) {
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
	/**
	 * 解約契約情報編集
	 * 
	 * @param a006VO 契約内容照会VO
	 * @param request リクエスト
	 */
	private void editKeiyaku(A006VO a006VO, HttpServletRequest request, SampleRequestForm actForm) {
		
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
	
	/**
	 * 日付を文字列を元に設定する
	 * 
	 * @param ankKanym 年月
	 * @return 編集した年月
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
	private void setPdfDate(SampleRequestForm sampleRequestForm) {
		A031VO a031VO = sampleRequestForm.getMousikomi();
		A006VO a006VO = sampleRequestForm.getA006VO();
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
