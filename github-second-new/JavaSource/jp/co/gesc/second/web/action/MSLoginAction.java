package jp.co.gesc.second.web.action;

import java.util.List;
import java.util.regex.Pattern;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.PwdUtil;

import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.UrlUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.MSLoginService;
import jp.co.gesc.second.valueobject.MSLoginVO;
import jp.co.gesc.second.web.form.MDetailsForm;
import jp.co.gesc.second.web.form.MSLoginForm;

/**
 * 
 * File Name: MSLoginAction.java (ログインアクション)
 * 
 * Created: 2008/7/30 Original Author: Zhang Nianwen(DHC)
 * 
 * Classification: GE Confidential
 * 
 * ----------------------------------------------------------- [VSS HISTORY]
 * Last Check In $Date: 2009/07/29 03:25:54 $ Last Modify $Modtime: $ $Workfile: $
 * $Revision: 1.2 $ $Author: dhconadmin $
 * ----------------------------------------------------------- Version When Who
 * Why ----------------------------------------------------------- 1.0 2008/7/30
 * Zhang Nianwen 新規作成 1.1 2008/9/11 Zheng Chengkun 追加
 * ----------------------------------------------------------- Version When Who
 * Why ----------------------------------------------------------- 2.0 2010/6/7
 * JIANGYUN DBLINK対応（ITO）
 * Why ----------------------------------------------------------- 3.0 2011/05/10
 * HUDONG 0008200002_携帯ログイン個体識別番号エラー対応
 */

public class MSLoginAction extends BaseAction {

	/**
	 * doExecuteメソッド
	 */
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// logServiceの宣言
		LogCommandService logService = (LogCommandService) getService(
				"LOGCOMMAND_SERVICE", request);

		// 携帯電話固体番号
		String phoneID = null;

		// 携帯電話種別
		String phoneSyubetu = null;

		// フォームを取得する
		MSLoginForm loginForm = (MSLoginForm) form;
		// サービス取得する
		MSLoginService loginService = (MSLoginService) getService(
				"LOGIN_SERVICE", request);

		if (loginForm.getShimeicd() == null
				|| "".equals(loginForm.getShimeicd())) {
			loginForm.setShimeicd("");
		}
		// ログアウト初期化
		if ("INI".equals(loginForm.getMode())) {
			return mapping.findForward("failure");
		}
		// 画面チェック
		if (!checkForm(loginForm, request)) {
			// チェック失敗、login画面を戻る
			if ("MDETA".equals(loginForm.getMode())) {
				MDetailsForm detailsForm = new MDetailsForm();
				detailsForm.setShimeicd(loginForm.getShimeicd());
				detailsForm.setSeirino(loginForm.getSeirino());
				detailsForm.setMosymd(loginForm.getMosymd());
				request.setAttribute("detailsList", detailsForm);
			}
			return mapping.findForward("failure");
		}
		
		//ADD BY JIANGYUN FOR DBLINK 対応 			20100607  START
		// 検索条件の設定
		MSLoginVO loginVO = new MSLoginVO();
		String userID = loginForm.getUserId();
		
		if (!StringUtil.isBlank(userID)){
			loginVO.setAnkUserId(userID);
		}else{
			loginVO.setAnkUserId("");
		}
		
		String uiPwd = loginForm.getUserPwd();
		if (uiPwd == null) uiPwd ="";
		
		
		//UN2M006からデータを検索し、有効ユーザーを判定する
		loginVO=loginService.getSerachLogin(loginVO);
		
		// LDAP認証
		//SOCertifyUtility sOCertify = new SOCertifyUtility();

		//if (sOCertify.certifySO(loginForm.getUserId(), loginForm.getUserPwd())) {
		uiPwd = PwdUtil.encryptB64(uiPwd);
		if (!StringUtil.isBlank(loginVO) && uiPwd.equals(loginVO.getSecondPWD())){// 画面入力したパスワードをエンコードする
		//ADD BY JIANGYUN FOR DBLINK 対応 			20100607  END

			// 認証成功の場合			
			loginForm.setUserId(loginVO.getAnkUserId());

			//if (logger.isDebugEnabled()) {
			//	logger.debug("LDAP認証Successfully!!!!!!!!!!!!!!!!!!!!!!!!!");
			//}

			// user-agentの情報取得
			String agent = request.getHeader("user-agent");
			// SoftBankの場合
			if (agent.indexOf("J-PHONE") == 0 || agent.indexOf("Vodafone") == 0
					|| agent.indexOf("SoftBank") == 0) {
				// SoftBank携帯電話固体番号の取得
				if (agent.indexOf("J-PHONE/3.0") >= 0) {
					phoneID = "";
				} else if (agent.indexOf("J-PHONE/4.0") >= 0) {// 製造番号「/SN(11桁英数字)」
																// -PHONE/4.0/J-XX00/SN***********
																// ～～
					phoneID = agent.substring(agent.indexOf("SN") + 2, agent
							.indexOf("SN") + 2 + 11);
				} else {
					// 製造番号「/SN(15桁英数字)」
					// J-PHONE/5.0/V801xx/SN*************** ～～
					// Vodafone/1.0/V904SH/SHJ001/SN*************** ～～
					// SoftBank/1.0/910T/TJ001/SN*************** ～～
					phoneID = agent.substring(agent.indexOf("SN") + 2, agent
							.indexOf("SN") + 2 + 15);
				}
				// phoneID = request.getHeader("x-jphone-uid");
				// 種別がSoftBankに設定
				phoneSyubetu = "2";

				if (logger.isInfoEnabled()) {
					logger.info("SoftBank携帯電話固体番号：[" + phoneID + "]");
				}
				// auの場合
			} else if (agent.indexOf("UP.Browser") == 0
					|| agent.indexOf("KDDI") == 0) {
				// AU携帯電話固体番号の取得
				phoneID = request.getHeader("x-up-subno");
				// 種別がauに設定
				phoneSyubetu = "1";

				if (logger.isInfoEnabled()) {
					logger.info("AU携帯電話固体番号：[" + phoneID + "]");
				}
				// テスト用エミュレーターの場合 //2009/07/22 陳新峰 携帯テスト環境対応
			} else if (agent.indexOf("Vemulator") == 0) {
				// 携帯電話固体番号の取得（SoftBankのみ対応）
				// Vemulator/1.0/V903SH/SHJ001/SN*************** ～～
				phoneID = agent.substring(agent.indexOf("SN") + 2, agent
						.indexOf("SN") + 2 + 15);
				// 種別が非対応機種（9）に設定
				phoneSyubetu = "9";

				if (logger.isInfoEnabled()) {
					logger.info("エミュレーター固体番号：[" + phoneID + "]");
				}
			} else {
				// AUとSoftBank以外の機種を非対応とする
				if (logger.isDebugEnabled()) {
					logger.debug("AUとSoftBank以外の携帯電話を非対応とします。");
				}
				// phoneID="1234";//TODO テスト用
				// phoneSyubetu="1";//TODO テスト用
			}

			if (phoneID == null || phoneSyubetu == null) {
				// 「ご利用の端末は使用できません。」
				addBusinessMessage(request, MessageConstant.M000011E);

				// login画面を戻る
				if ("MDETA".equals(loginForm.getMode())) {
					MDetailsForm detailsForm = new MDetailsForm();
					detailsForm.setShimeicd(loginForm.getShimeicd());
					detailsForm.setSeirino(loginForm.getSeirino());
					detailsForm.setMosymd(loginForm.getMosymd());
					request.setAttribute("detailsList", detailsForm);
				}
				loginForm.setUserId(userID);
				return mapping.findForward("failure");
			}

			// 検索条件の設定
			//MSLoginVO loginVO = new MSLoginVO();
			loginVO.setAnkUserId(loginForm.getUserId());
			// 検索を行う
			List items = loginService.getMSLoginInfo(loginVO);

			// 検索条件と一致なデータがある場合
			if ((items != null) && (items.size() > 0)) {

				loginVO = (MSLoginVO) items.get(0);
				// 携帯電話種別は一致
				if (phoneSyubetu.equals(loginVO.getAnkSyubetu())) {
					// 固体識別番号なし
				//	if ("".equals(loginVO.getAnkKotaishikibetuNo())
				//			|| loginVO.getAnkKotaishikibetuNo() == null) {

						// 固体識別番号あり
				//	} else {
						// 固体識別番号は一致
						if (phoneID.equals(loginVO.getAnkKotaishikibetuNo())) {
							if ("MDETA".equals(loginForm.getMode())) {
								// USER不一致、整理番号はNULL照会日選択画面へ遷移
								if (!(loginForm.getUserId()
										.equals(UrlUtil.decryptB64(loginForm
												.getShimeicd())))
										|| loginForm.getSeirino() == null
										|| "".equals(loginForm.getSeirino())) {
									// 「整理番号は存在しません。」

									addBusinessMessage(request,
											MessageConstant.M000009E);
									// 「照会日選択画面より選択してください。」
									addBusinessMessage(request,
											MessageConstant.M000010E);
									request.setAttribute("Shimeicd", loginForm
											.getUserId());
									// ログ出力
									request.getSession().setAttribute("userId",
											loginForm.getUserId());
									request.getSession().setAttribute(
											"SanyoAgent", "0");
									logService.insertLog("MSLogin", "ログイン",
											"携帯のメールURLで(その他ユーザ)登録", request);

									request.getSession().setAttribute("mobile",
											"1");
									return mapping.findForward("success");
									// USER一致、詳細画面へ遷移
								} else {
									request.setAttribute("Seirino", loginForm
											.getSeirino());
									request.setAttribute("Mosymd", loginForm
											.getMosymd());
									// ログ出力
									request.getSession().setAttribute("userId",
											loginForm.getUserId());
									request.getSession().setAttribute(
											"SanyoAgent", "0");
									logService.insertLog("MSLogin", "ログイン",
											"携帯のメールURLで(該当のユーザ)登録", request);

									request.getSession().setAttribute("mobile",
											"1");
									return mapping.findForward("success2");
								}
							} else if ("MSREF".equals(loginForm.getMode())) {
								// 照会日選択画面へ遷移
								request.setAttribute("Shimeicd", loginForm
										.getUserId());
								// ログ出力
								request.getSession().setAttribute("userId",
										loginForm.getUserId());
								request.getSession().setAttribute("SanyoAgent",
										"0");
								logService.insertLog("MSLogin", "ログイン",
										"携帯のブックマックで登録", request);

								request.getSession()
										.setAttribute("mobile", "1");
								return mapping.findForward("success");
							}
							// 固体識別番号は不一致
						} else {
							// 「固体番号認証でエラーの為ログインできません。」
							addBusinessMessage(request,
									MessageConstant.M000003E);
						}
					//}
					// 携帯電話種別は不一致
				} else {
					// 「ご利用の端末は使用できません。」
					addBusinessMessage(request, MessageConstant.M000011E);
				}
				// ユーザ情報不正
			} else {
				// 更新を行う
				loginVO.setAnkKotaishikibetuNo(phoneID);
				loginVO.setAnkSyubetu(phoneSyubetu);
				int insertCount = loginService
						.insertMSLoginInfo(loginVO);
				// 更新成功
				if (insertCount == 1) {
					if ("MDETA".equals(loginForm.getMode())) {
						// USER不一致、整理番号はNULL照会日選択画面へ遷移

						if (!(loginForm.getUserId()
								.equals(UrlUtil.decryptB64(loginForm
										.getShimeicd())))
								|| loginForm.getSeirino() == null
								|| "".equals(loginForm.getSeirino())) {
							// 「整理番号は存在しません。」
							addBusinessMessage(request,
									MessageConstant.M000009E);
							// 「照会日選択画面より選択してください。」
							addBusinessMessage(request,
									MessageConstant.M000010E);
							request.setAttribute("Shimeicd", loginForm
									.getUserId());
							// ログ出力
							request.getSession().setAttribute("userId",
									loginForm.getUserId());
							request.getSession().setAttribute(
									"SanyoAgent", "0");
							logService.insertLog("MSLogin", "ログイン",
									"携帯のメールURLで(その他ユーザ)登録", request);
							request.getSession().setAttribute("mobile",
									"1");
							return mapping.findForward("success");
							// USER一致、詳細画面へ遷移
						} else {
							logger.info("mode is not MDETA, IT IS ===="
									+ loginForm.getMode());
							request.setAttribute("Seirino", loginForm
									.getSeirino());
							request.setAttribute("Mosymd", loginForm
									.getMosymd());
							// ログ出力
							request.getSession().setAttribute("userId",
									loginForm.getUserId());
							request.getSession().setAttribute(
									"SanyoAgent", "0");
							logService.insertLog("MSLogin", "ログイン",
									"携帯のメールURLで(該当のユーザ)登録", request);
							// request.setAttribute("isLogin", "1");
							request.getSession().setAttribute("mobile",
									"1");
							return mapping.findForward("success2");
						}
					} else if ("MSREF".equals(loginForm.getMode())) {
						request.setAttribute("Shimeicd", loginForm
								.getUserId());
						// ログ出力
						request.getSession().setAttribute("userId",
								loginForm.getUserId());
						request.getSession().setAttribute("SanyoAgent",
								"0");
						logService.insertLog("MSLogin", "ログイン",
								"携帯のブックマックで登録", request);
						// request.setAttribute("isLogin", "1");
						return mapping.findForward("success");
					}
				}
				// 「ユーザＩＤまたはパスワードに誤りがあります。」
			//	addBusinessMessage(request, MessageConstant.M000001E);
				// 「正しいユーザＩＤとパスワードを入力してください。」
			//	addBusinessMessage(request, MessageConstant.M000002E);
			}
			// LDAP認証失敗
		} else {
			if (logger.isDebugEnabled()) {
				//logger.debug("LDAP認証failure!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
				logger.debug("User Not Exits!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			}
			// 「ユーザＩＤまたはパスワードに誤りがあります。」
			addBusinessMessage(request, MessageConstant.M000001E);
			// 「正しいユーザＩＤとパスワードを入力してください。」
			addBusinessMessage(request, MessageConstant.M000002E);
		}

		// login画面を戻る
		if ("MDETA".equals(loginForm.getMode())) {
			MDetailsForm detailsForm = new MDetailsForm();
			detailsForm.setShimeicd(loginForm.getShimeicd());
			detailsForm.setSeirino(loginForm.getSeirino());
			detailsForm.setMosymd(loginForm.getMosymd());
			request.setAttribute("detailsList", detailsForm);
		}
		loginForm.setUserId(userID);
		return mapping.findForward("failure");
	}

	/**
	 * 入力チェック
	 */
	private boolean checkForm(MSLoginForm form, HttpServletRequest request)
			throws Exception {
		Pattern patt = Pattern.compile("[0-9a-zA-Z]*");
		// UserIdかNULLチェック
		if (form.getUserId() == null || "".equals(form.getUserId())) {
			addBusinessMessage(request, MessageConstant.M000004E);
			return false;
			//UserPwdかNULLチェック
		} else if (form.getUserPwd() == null || "".equals(form.getUserPwd())) {
			addBusinessMessage(request, MessageConstant.M000005E);
			return false;
			//UserIdか長さチェック
		} else if (form.getUserId().length() > 9) {
			addBusinessMessage(request, MessageConstant.M000006E);
			return false;
			//UserPwdか長さチェック
		} else if (form.getUserPwd().length() > 8) {
			addBusinessMessage(request, MessageConstant.M000007E);
			return false;
			//UserIdか半角英数チェック
		} else if (!patt.matcher(form.getUserId()).matches()) {
			addBusinessMessage(request, MessageConstant.M000008E);
			return false;
		}
		return true;
	}

}
