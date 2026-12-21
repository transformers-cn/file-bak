package jp.co.smfl.base.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.HandlerMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.LogCommandDto;
import jp.co.smfl.base.mapper.LogCommandMapper;
import jp.co.smfl.base.service.LogCommandService;
import jp.co.smfl.base.util.ClassUtilSimplestTime;
import jp.co.smfl.base.util.StringUtil;

/**
 * 概要： LogCommandServiceImpl.java (log実装)
 * 作成者： wd807033
 * 作成日: 2026/09/18
 * 変更履歴： 
 *   2026/09/18 wd807033 新規作成
 * 
 */
@Service
public class LogCommandServiceImpl extends BaseBusinessServiceImpl implements LogCommandService {

	private Logger loger = LogManager.getLogger(LogCommandServiceImpl.class);

	@Autowired
	LogCommandMapper logCommandMapper;

	private ArrayList<String[]> logMap = null;
	// TODO wd807033 20260920 sessionについて、対応方針を継続検討し、方針確定後に修正します。
	private HttpSession session = null;
	private String path = "";
	private String mode = "";
	private String actType = "";
	private String currentAppId = "";
	private String appId = "";
	private HttpServletRequest request = null;
	private String[] tempLoginAppInfo = null;
	private String ce_Type = ""; // 各種変更 照会/変更/追加/削除/パスワード初期化/パスワード/メールアドレス変更 0/1/2/3/4/5/6/7
	private String curCe_AppId = ""; // 各種変更 ' current appid
	private String ce_AppId = ""; // 各種変更 ' appid
	private ArrayList<String[]> ce_Map = null; // 各種変更
	private String storeChangFlag = ""; // in 取扱店選択 , click an storeCode

	public String logDateString = "";
	private String startTimeString = "";

	private void init(HttpServletRequest request) {
		loger.debug("public LogCommandServiceImpl (HttpServletRequest request) ---begin");

		/* get path */
		if (request != null) {
			path = (String) request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE);
		} else {
			loger.warn("WARN:LogCommandServiceImpl mapping is Null!");
		}

		if (request != null) {
			this.request = request;
			/* get logMap if null then create new logMap */
			this.session = request.getSession();

			/* get mode */
			mode = request.getParameter("mode");
			mode = mode != null ? mode : "";

			/* get actType */
			actType = request.getParameter("actType");
			actType = actType != null ? actType : "";

			/* get ceType */
			ce_Type = request.getParameter("ceType");
			ce_Type = ce_Type != null ? ce_Type.trim() : "";

			/* get storeChangFlag */
			storeChangFlag = request.getParameter("StoreChanged");
			storeChangFlag = storeChangFlag != null ? storeChangFlag.trim() : "";

			/* get appId */
			this.appId = this.getAppIdByPath(this.path);
			/* get ce_appId */
			this.ce_AppId = this.getAppIdByPath_CE(this.path);

			if (SystemConstant.APP_LOGIN.equals(this.appId)) {
				request.getSession().removeAttribute(SystemConstant.APP_CURRENTAPPID);
				request.getSession().removeAttribute(SystemConstant.MAP_LOGMAP);
				request.getSession().removeAttribute(SystemConstant.LOG_LOGID);
				request.getSession().removeAttribute(SystemConstant.LOGINTYPE);
				request.getSession().removeAttribute(SystemConstant.CURCEAPPID);
				request.getSession().removeAttribute(SystemConstant.MAP_CEMAP);
			}

			/* get currentAppId */
			this.currentAppId = (String) request.getSession().getAttribute(SystemConstant.APP_CURRENTAPPID);
			this.currentAppId = this.currentAppId != null ? this.currentAppId : "";

			/* get ce currentAppId */
			this.curCe_AppId = (String) request.getSession().getAttribute(SystemConstant.CURCEAPPID);
			this.curCe_AppId = this.curCe_AppId != null ? this.curCe_AppId : "";

			/* get logmap */
			this.logMap = (ArrayList<String[]>) session.getAttribute(SystemConstant.MAP_LOGMAP);
			if (this.logMap == null) {
				loger.debug("public LogCommandServiceImpl (HttpServletRequest request) ++++LogMap is null!");
				this.logMap = new ArrayList<String[]>();
				session.setAttribute(SystemConstant.MAP_LOGMAP, this.logMap);
			}

			/* get ceMap */
			this.ce_Map = (ArrayList<String[]>) session.getAttribute(SystemConstant.MAP_CEMAP);
			if (this.ce_Map == null) {
				loger.debug("public LogCommandServiceImpl (HttpServletRequest request) ++++ce_Map is null!");
				this.ce_Map = new ArrayList<String[]>();
				session.setAttribute(SystemConstant.MAP_CEMAP, this.ce_Map);
			}

		} else {
			loger.warn("WARN:LogCommandServiceImpl request is Null!");
		}

		loger.debug("public LogCommandServiceImpl (HttpServletRequest request) ---end");
	}

	/**
	 * 開始宣言をＤＢに登録する
	 */
	public void insertLog(String appID, String appName, String reserved1, HttpServletRequest request) {

		String reqPath = "";
		if (request != null) {
			reqPath = (String) request.getAttribute("reqPath");
			reqPath = reqPath != null ? reqPath.trim() : "";
		}

		if (reqPath.startsWith(SystemConstant.PATH_MOBILE)) {

			LogCommandDto logCommandDto = new LogCommandDto();

			if (request != null) {
				logCommandDto.setAnksplhonhancd((String) request.getSession().getAttribute("ANKSPLHONHANCD"));
				logCommandDto.setAnksplbuegycd((String) request.getSession().getAttribute("ANKSPLBUEGYCD"));
				logCommandDto.setAnkUserId((String) request.getSession().getAttribute("ANKACCOUNTID"));

				// 社内区分
				logCommandDto.setAnkOutSideFlag((String) request.getSession().getAttribute("SanyoAgent"));

				// ご販売店様名
				logCommandDto.setKnjStoreName((String) request.getSession().getAttribute("KNJSTRNAMN"));

				// ご担当者名
				logCommandDto.setKnjUserName((String) request.getSession().getAttribute("UserName"));

				// ご利用開始時刻
				startTimeString = (String) request.getAttribute("startTime");
			}

			// ご利用日
			SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");

			Date currentTime = new Date();

			String dateString = formatter.format(currentTime);

			logDateString = dateString;

			logCommandDto.setAnkLogDate(dateString);

			// ご利用開始時刻
			startTimeString = startTimeString != null ? startTimeString : "";
			logCommandDto.setAnkStartTime(startTimeString);

			// ご利用終了時刻
			String endTime = ClassUtilSimplestTime.StampNow6();

			logCommandDto.setAnkEndTime(endTime);

			// ご利用時間
			String timeSum = ClassUtilSimplestTime.PassedMinutes(dateString, startTimeString);

			logCommandDto.setAnkTimeSum(timeSum);

			// ご利用業務ＩＤ
			logCommandDto.setAnkAppId(appID);

			// ご利用業務名称
			logCommandDto.setKnjAppName(appName);

			logCommandDto.setAnkUsing("1");

			// ごボタン名
			logCommandDto.setAnkReserved1(reserved1);

			// 宣言を行う
			logCommandMapper.insertLog(logCommandDto);
		}
	}

	/**
	 * 開始宣言をＤＢに登録する
	 */
	public void insertLogToDB(String[] appInfo, HttpServletRequest request) {

		LogCommandDto logCommandDto = new LogCommandDto();

		if (request != null) {
			logCommandDto.setAnksplhonhancd((String) request.getSession().getAttribute("ANKSPLHONHANCD"));
			logCommandDto.setAnksplbuegycd((String) request.getSession().getAttribute("ANKSPLBUEGYCD"));
			logCommandDto.setAnkUserId((String) request.getSession().getAttribute("ANKACCOUNTID"));
			// 社内区分
			logCommandDto.setAnkOutSideFlag((String) request.getSession().getAttribute("SanyoAgent"));

			// ご販売店様名
			logCommandDto.setKnjStoreName((String) request.getSession().getAttribute("KNJSTRNAMN"));

			// ご担当者名
			logCommandDto.setKnjUserName((String) request.getSession().getAttribute("UserName"));
		}

		// ご利用日
		logCommandDto.setAnkLogDate(appInfo[1]);

		// ご利用開始時刻
		logCommandDto.setAnkStartTime(appInfo[2]);

		// ご利用終了時刻
		logCommandDto.setAnkEndTime(appInfo[4]);

		// ご利用時間
		String timeSum = ClassUtilSimplestTime.PassedMinutes(appInfo[1], appInfo[2]);

		logCommandDto.setAnkTimeSum(timeSum);

		// ご利用業務ＩＤ
		logCommandDto.setAnkAppId(appInfo[0]);

		// ご利用業務名称
		logCommandDto.setKnjAppName(this.getAppNameById(appInfo[0]));

		logCommandDto.setAnkUsing("1");

		// ごボタン名
		String appId = appInfo[0];
		if (appId != null && SystemConstant.APP_LOGIN.equals(appId)) {
			String strLogId = SystemConstant.LOG_PREFIX + this.getLogId();
			request.getSession().setAttribute(SystemConstant.LOG_LOGID, strLogId);

			if (!StringUtil.isBlank(request.getSession().getAttribute("oldUserID"))) {
				strLogId = strLogId + "　旧ストアユーザーID：" + request.getSession().getAttribute("oldUserID");
				request.getSession().removeAttribute("oldUserID");
			}

			logCommandDto.setAnkReserved1(strLogId);
		} else if (SystemConstant.APP_A030.equals(appId)) {
			if (request.getSession().getAttribute(SystemConstant.NUMSEQ) != null) {
				logCommandDto.setAnkReserved1(SystemConstant.WEB_NUMSEQ
						+ String.valueOf(request.getSession().getAttribute(SystemConstant.NUMSEQ)));
				request.getSession().removeAttribute(SystemConstant.NUMSEQ);
			}
		} else {
			logCommandDto.setAnkReserved1("");
		}

		// 宣言を行う
		logCommandMapper.insertLog(logCommandDto);

		this.updateLoginEndTimeNotInLogOut(appInfo, request);
	}

	/**
	 * 終了宣言を行う ()
	 */
	public void updateLog(String appID, String appName, String reserved1, HttpServletRequest request) {

		String reqPath = "";
		if (request != null) {
			reqPath = (String) request.getAttribute("reqPath");
			reqPath = reqPath != null ? reqPath.trim() : "";
		}

		if (reqPath.startsWith(SystemConstant.PATH_MOBILE)) {

			LogCommandDto logCommandDto = new LogCommandDto();

			if (request != null) {
				logCommandDto.setAnksplhonhancd((String) request.getSession().getAttribute("ANKSPLHONHANCD"));
				logCommandDto.setAnksplbuegycd((String) request.getSession().getAttribute("ANKSPLBUEGYCD"));
				logCommandDto.setAnkUserId((String) request.getSession().getAttribute("ANKACCOUNTID"));

				// 社内区分
				logCommandDto.setAnkOutSideFlag((String) request.getSession().getAttribute("SanyoAgent"));

				// ご販売店様名
				logCommandDto.setKnjStoreName((String) request.getSession().getAttribute("KNJSTRNAMN"));

				// ご担当者名
				logCommandDto.setKnjUserName((String) request.getSession().getAttribute("UserName"));

				// ご利用開始時刻
				startTimeString = (String) request.getAttribute("startTime");
			}

			// ご利用日
			SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");

			Date currentTime = new Date();

			String dateString = formatter.format(currentTime);

			logDateString = dateString;

			logCommandDto.setAnkLogDate(dateString);

			// ご利用開始時刻
			startTimeString = startTimeString != null ? startTimeString : "";
			logCommandDto.setAnkStartTime(startTimeString);

			// ご利用終了時刻
			String endTime = ClassUtilSimplestTime.StampNow6();

			logCommandDto.setAnkEndTime(endTime);

			// ご利用時間
			String timeSum = ClassUtilSimplestTime.PassedMinutes(logDateString, startTimeString);

			logCommandDto.setAnkTimeSum(timeSum);
			// ご利用業務ＩＤ
			logCommandDto.setAnkAppId(appID);
			// ご利用業務名称
			logCommandDto.setKnjAppName(appName);
			logCommandDto.setAnkUsing("1");
			// ごボタン名
			logCommandDto.setAnkReserved1(reserved1);

			// 宣言を行う
			logCommandMapper.insertLog(logCommandDto);
		}
	}

	/**
	 * 終了宣言を行う
	 */
	public void updateLogToDb(String[] appInfo, HttpServletRequest request) {

		LogCommandDto logCommandDto = new LogCommandDto();

		if (request != null) {
			logCommandDto.setAnksplhonhancd((String) request.getSession().getAttribute("ANKSPLHONHANCD"));
			logCommandDto.setAnksplbuegycd((String) request.getSession().getAttribute("ANKSPLBUEGYCD"));
			logCommandDto.setAnkUserId((String) request.getSession().getAttribute("ANKACCOUNTID"));
			// 社内区分
			logCommandDto.setAnkOutSideFlag((String) request.getSession().getAttribute("SanyoAgent"));
		}

		if (appInfo != null && appInfo.length == 5) {

			// ご利用日
			logCommandDto.setAnkLogDate(appInfo[1]);

			// ご利用開始時刻
			logCommandDto.setAnkStartTime(appInfo[2]);

			// ご利用終了時刻
			logCommandDto.setAnkEndTime(appInfo[4]);

			// ご利用時間
			String timeSum = ClassUtilSimplestTime.PassedMinutes(appInfo[1], appInfo[2]);

			logCommandDto.setAnkTimeSum(timeSum);

			// ご利用業務ＩＤ
			logCommandDto.setAnkAppId(appInfo[0]);
		}

		// 宣言を行う
		logCommandMapper.updateLog(logCommandDto);
	}

	/**
	 * 終了宣言を行う
	 */
	private void updateLogToDbByLogId(String[] appInfo, HttpServletRequest request) {

		LogCommandDto logCommandDto = new LogCommandDto();
		String logId = "";
		String isLogOut = "";
		if (request != null) {
			// ご販売店
			logCommandDto.setAnkStoreCode((String) request.getSession().getAttribute("StoreCode"));

			// ご担当者
			logCommandDto.setAnkUserId((String) request.getSession().getAttribute("userId"));

			// 社内区分
			logCommandDto.setAnkOutSideFlag((String) request.getSession().getAttribute("SanyoAgent"));

			logId = (String) request.getSession().getAttribute(SystemConstant.LOG_LOGID);
			isLogOut = (String) request.getAttribute(SystemConstant.PARAM_ISLOGOUT);
			request.removeAttribute(SystemConstant.PARAM_ISLOGOUT);
		}

		if (appInfo != null && appInfo.length == 5) {

			// ご利用日
			logCommandDto.setAnkLogDate(appInfo[1]);

			// ご利用開始時刻
			logCommandDto.setAnkStartTime(appInfo[2]);

			// ご利用終了時刻
			logCommandDto.setAnkEndTime(appInfo[4]);

			// ご利用時間
			String timeSum = ClassUtilSimplestTime.PassedMinutes(appInfo[1], appInfo[2]);

			logCommandDto.setAnkTimeSum(timeSum);

			// ご利用業務ＩＤ
			logCommandDto.setAnkAppId(appInfo[0]);
		}

		logId = logId != null ? logId : "";

		logCommandDto.setAnkReserved1(logId);

		isLogOut = isLogOut != null ? isLogOut : "";

		if ("1".equals(isLogOut)) { // update login's endTime with current time ,but not logout
			logCommandMapper.updateLoginEndTimeByLogId(logCommandDto);
		} else {
			// 宣言を行う
			logCommandMapper.updateLogByLogId(logCommandDto); // update login's endTime with current time ,when logout
		}

	}

	public void logAppInfoBeforeExecute(HttpServletRequest request) {

		try {
			loger.debug("LogCommandServiceImpl.logAppInfoBeforeExecute path=" + this.path);
			String loginType = (String) request.getSession().getAttribute(SystemConstant.LOGINTYPE);
			// init
			this.init(request);
			if (SystemConstant.APP_LOGIN.equals(this.appId) || (loginType != null && "1".equals(loginType))) {
				// curerntapp end
				if (SystemConstant.APP_APPEND.equals(this.appId)
						&& !SystemConstant.APP_LOGIN.equals(this.currentAppId)) {
					// insert log to db
					String[] appInfoTemp = this.getEndAppInfo(this.currentAppId);
					this.updateLogToDb(appInfoTemp, request);
					// update login's endTime with current time ,but not logout
					this.updateLoginEndTimeNotInLogOut(appInfoTemp, request);

					// del ed appinfo from Map
					this.delAppInfoFromMap(this.currentAppId);
					// chang currentAppId to login
					this.currentAppId = SystemConstant.APP_LOGIN;
					request.getSession().setAttribute(SystemConstant.APP_CURRENTAPPID, this.currentAppId);
				}

				// treat 各種変更
				this.treatChangeEvent();

				// 取扱店選択
				this.treatStoreChangedEvent();

				// jdust if nedd treat
				if (this.isNeedTreat(this.path)) {
					// is a new app start
					if (this.isNewAppStart(this.path)) {

						if (!SystemConstant.APP_LOGIN.equals(this.appId)) {
							if (!SystemConstant.APP_LOGOUT.equals(this.appId)) {

								if (!"".equals(this.currentAppId)
										&& !SystemConstant.APP_LOGIN.equals(this.currentAppId)) {
									// insert log to db
									this.updateLogToDb(this.getEndAppInfo(this.currentAppId), request);
									// del ed appinfo from Map
									this.delAppInfoFromMap(this.currentAppId);
								}

								// add newAppinfo to Map and insert temp log to db
								this.insertLogToDB(this.addAppInfoToMap(this.path), request);

							} else {
								String endDate = this.getCurrentDate();
								String endTime = this.getCurrentTime();

								if (this.logMap != null && this.logMap.size() > 0) {
									for (int i = 0; i < this.logMap.size(); i++) {
										String[] _appInfo = (String[]) this.logMap.get(i);
										_appInfo[3] = endDate; // set enddate
										_appInfo[4] = endTime; // set endtime
										// insert log to db
										if (SystemConstant.APP_LOGIN.equals(_appInfo[0])) {
											this.updateLogToDbByLogId(_appInfo, request);
										} else {
											this.updateLogToDb(_appInfo, request);
										}
									}

									// clear logMap
									this.logMap.clear();
									this.logMap = null;
									// clear currentAppId
									this.currentAppId = "";
								}
							}
						} else {
							// add newAppinfo to Map
							this.tempLoginAppInfo = this.addAppInfoToMap(this.path);
						}

						// set currentAppId
						if (!SystemConstant.APP_LOGOUT.equals(this.appId)) {
							this.currentAppId = this.appId;
							request.getSession().setAttribute(SystemConstant.APP_CURRENTAPPID, this.currentAppId);
						} else {
							request.getSession().removeAttribute(SystemConstant.APP_CURRENTAPPID);
							request.getSession().removeAttribute(SystemConstant.MAP_LOGMAP);
							request.getSession().removeAttribute(SystemConstant.LOG_LOGID);
						}
					} else {
						loger.debug("info: app doing!");
					}
				} else {
					loger.debug("LogCommandServiceImpl.logAppInfo path=" + this.path + "is not Treat! appid= "
							+ this.appId);
				}
			}
		} catch (Exception e) {
			loger.error("LogCommandServiceImpl.logAppInfoBeforeExecute  EXCEPTION " + e.getMessage());
			e.printStackTrace();
		}
	}

	public void logAppInfoAfterExecute(HttpServletRequest request) {

		try {
			String mappingPath = (String) request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE);
			// TODO wd807033 20260918 forwardについて、対応方針を継続検討し、方針確定後に修正します。
			String forwardName = (String) request.getAttribute("FORWARD_NAME");
			// jdust if nedd treat
			if (this.isNeedTreat(this.path)) {

				if (SystemConstant.APP_LOGIN.equals(this.currentAppId)) {
					if ((SystemConstant.PATH_LOGIN.equals(mappingPath)
							&& (SystemConstant.FORWARD_SUCCESS.equals(forwardName)
									|| SystemConstant.FORWARD_MENU.equals(forwardName)))) {
						// insert temp login log (BeforeExecute can not get user info so do insert
						// here!);
						if (this.tempLoginAppInfo != null) {
							this.insertLogToDB(tempLoginAppInfo, request);
							request.getSession().setAttribute(SystemConstant.LOGINTYPE, "1");
						} else {
							loger.warn("WARN:LogCommandServiceImpl.logAppInfoAfterExecute  tempLoginAppInfo is null!");
						}
					} else if (SystemConstant.PATH_LOGIN.equals(mappingPath)
							&& SystemConstant.FORWARD_NG.equals(forwardName)) { // link login but password only
																				// have 10 day or <10 day,jumpt
																				// to mian page
						String alertStr = (String) request.getAttribute("ALERT");
						alertStr = alertStr != null ? alertStr : "";
						if (alertStr.indexOf("redisplay") > 0) {
							// insert temp login log (BeforeExecute can not get user info so do insert
							// here!);
							String[] loginApInfoTemp = this.getAppInfoByAppId(SystemConstant.APP_LOGIN);
							if (loginApInfoTemp != null) {
								this.insertLogToDB(loginApInfoTemp, request);
								request.getSession().setAttribute(SystemConstant.LOGINTYPE, "1");
							} else {
								loger.warn(
										"WARN:LogCommandServiceImpl.logAppInfoAfterExecute  tempLoginAppInfo is null!");
							}
						}
					}
				}
				// 制御A007 csvファイル出力の場合 ヌルのforward
			} else if ((SystemConstant.PATH_A004.equals(mappingPath)
					&& SystemConstant.FORWARD_INDEX.equals(forwardName))
					|| (SystemConstant.PATH_A007.equals(mappingPath) && !StringUtil.isBlank(forwardName)
							&& SystemConstant.FORWARD_SUCCESS2.equals(forwardName))
					|| (SystemConstant.PATH_STORE.equals(mappingPath)
							&& SystemConstant.FORWARD_RELOGIN.equals(forwardName))
					|| (SystemConstant.PATH_STORE.equals(mappingPath)
							&& SystemConstant.FORWARD_RELOGINTOINDEX.equals(forwardName))) {
				// insert temp login log (BeforeExecute can not get user info so do insert
				// here!);
				String[] loginApInfoTemp = this.getAppInfoByAppId(SystemConstant.APP_LOGIN);
				if (loginApInfoTemp != null) {
					this.insertLogToDB(loginApInfoTemp, request);
					request.getSession().setAttribute(SystemConstant.LOGINTYPE, "1");
				} else {
					loger.warn("WARN:LogCommandServiceImpl.logAppInfoAfterExecute  tempLoginAppInfo is null!");
				}
			} else if ((SystemConstant.PATH_A023.equals(mappingPath) && SystemConstant.FORWARD_UPD.equals(forwardName))
					|| (SystemConstant.PATH_A024.equals(mappingPath)
							&& SystemConstant.FORWARD_UPD.equals(forwardName))) { // 各種変更 パスワード and メールアドレス変更
																					// sucess ,page closed
				// inset end ceInfo to db
				String[] appInfoTemp = this.getEndAppInfo_CE(this.curCe_AppId);
				this.updateLogToDb(appInfoTemp, request);
				// update login's endTime with current time ,but not logout
				this.updateLoginEndTimeNotInLogOut(appInfoTemp, request);
				// delete end ceInfo form Map
				this.delAppInfoFromMap_CE(this.curCe_AppId);

				// chang current appid
				this.curCe_AppId = "";
				request.getSession().setAttribute(SystemConstant.CURCEAPPID, this.curCe_AppId);

				// set ceMap to session
				request.getSession().setAttribute(SystemConstant.MAP_CEMAP, this.ce_Map);

			}

		} catch (Exception e) {
			loger.error("LogCommandServiceImpl.logAppInfoAfterExecute  EXCEPTION " + e.getMessage());
			e.printStackTrace();
		}

	}

	// treat 各種変更
	private void treatChangeEvent() {
		try {
			// treat 各種変更 begin
			if (!"".equals(this.ce_AppId) && !SystemConstant.APP_7.equals(this.ce_AppId)) {
				if ("".equals(this.curCe_AppId)) { // in to 各種変更
					// ADD LOG TO MAP
					String[] tempCeLogInfo = this.addAppInfoToMap_CE(this.path);

					if (tempCeLogInfo != null && tempCeLogInfo.length == 5) {
						// insert to db
						this.insertLogToDB(tempCeLogInfo, request);
					}

				} else if (!this.curCe_AppId.equals(this.ce_AppId)) { // chang app in 各種変更

					// inset end ceInfo to db
					this.updateLogToDb(this.getEndAppInfo_CE(this.curCe_AppId), request);
					// delete end ceInfo form Map
					this.delAppInfoFromMap_CE(this.curCe_AppId);

					// ADD LOG TO MAP
					String[] tempCeLogInfo = this.addAppInfoToMap_CE(this.path);

					// insert to db
					if (tempCeLogInfo != null && tempCeLogInfo.length == 5) {
						// insert to db
						this.insertLogToDB(tempCeLogInfo, request);
					}

				} else {
					loger.debug("LogCommandServiceImpl.logAppInfo path=" + this.path + "is not Treat! ce_appid= "
							+ this.ce_AppId);
				}

				// chang current appid
				this.curCe_AppId = this.ce_AppId;
				request.getSession().setAttribute(SystemConstant.CURCEAPPID, this.curCe_AppId);

				// set ceMap to session
				request.getSession().setAttribute(SystemConstant.MAP_CEMAP, this.ce_Map);

			}

			// treat 各種変更 end ce_Type = "7" || logout finish app 各種変更
			if (SystemConstant.APP_7.equals(this.ce_AppId) || SystemConstant.APP_LOGOUT.equals(this.appId)) {

				String endDate = this.getCurrentDate();
				String endTime = this.getCurrentTime();

				// update end time to db
				if (this.ce_Map != null && this.ce_Map.size() > 0) {

					String[] tempCeLogInfo = (String[]) this.ce_Map.get(0);
					if (tempCeLogInfo != null && tempCeLogInfo.length == 5) {

						tempCeLogInfo[3] = endDate; // set enddate
						tempCeLogInfo[4] = endTime; // set endtime

						// insert to db
						this.updateLogToDb(tempCeLogInfo, request);
					}
				}

				// clear
				this.curCe_AppId = "";
				this.ce_Map = null;
				request.getSession().removeAttribute(SystemConstant.MAP_CEMAP);
				request.getSession().removeAttribute(SystemConstant.CURCEAPPID);
			}
		} catch (Exception e) {
			loger.error("LogCommandServiceImpl.treatChangeEvent  EXCEPTION " + e.getMessage());
			e.printStackTrace();
		}

	}

	// 取扱店選択
	private void treatStoreChangedEvent() {

		try {
			if ("1".equals(this.storeChangFlag)) {

				// get end time and date
				String endDate = this.getCurrentDate();
				String endTime = this.getCurrentTime();

				// not 各種変更
				if (this.logMap != null && this.logMap.size() > 0) {
					for (int i = 0; i < this.logMap.size(); i++) {
						String[] _appInfo = (String[]) this.logMap.get(i);
						_appInfo[3] = endDate; // set enddate
						_appInfo[4] = endTime; // set endtime
						// insert log to db
						if (!SystemConstant.APP_LOGIN.equals(_appInfo[0])) {
							this.updateLogToDb(_appInfo, request);
						}
					}
				}

				// 各種変更
				if (this.ce_Map != null && this.ce_Map.size() > 0) {

					for (int i = 0; i < this.ce_Map.size(); i++) {

						String[] _ceAppInfo = (String[]) this.ce_Map.get(i);

						// set end time and date
						_ceAppInfo[3] = endDate;
						_ceAppInfo[4] = endTime;

						// update log to db
						this.updateLogToDb(_ceAppInfo, request);
					}
				}

				// Set Current AppId With Login
				this.currentAppId = SystemConstant.APP_LOGIN;
				request.getSession().setAttribute(SystemConstant.APP_CURRENTAPPID, this.currentAppId);

				// clean Map Without login Info
				String[] tempAppInfo = (String[]) this.getAppInfoByAppId(SystemConstant.APP_LOGIN);
				this.logMap = new ArrayList<String[]>();
				this.logMap.add(tempAppInfo);
				// set loginMap to session
				request.getSession().setAttribute(SystemConstant.MAP_LOGMAP, this.logMap);

				// set ce Current AppId
				this.curCe_AppId = "";
				request.getSession().setAttribute(SystemConstant.CURCEAPPID, this.curCe_AppId);
				// remove ceMap from session
				request.getSession().removeAttribute(SystemConstant.MAP_CEMAP);
			}
		} catch (Exception e) {
			loger.error("LogCommandServiceImpl.treatStoreChangedEvent  EXCEPTION " + e.getMessage());
			e.printStackTrace();
		}
	}

	private boolean isNeedTreat(String _path) {
		boolean isNeedTreat = false;

		if (!"".equals(this.appId) && !"AppEnd".equals(this.appId)) {
			isNeedTreat = true;
		}

		return isNeedTreat;
	}

	// update login's endTime with current time ,but not logout
	private void updateLoginEndTimeNotInLogOut(String[] _appInfo, HttpServletRequest request) {

		String[] tempLoginInfo = this.getAppInfoByAppId(SystemConstant.APP_LOGIN);

		if (tempLoginInfo != null && tempLoginInfo.length == 5) {
			// set end date and time
			tempLoginInfo[3] = _appInfo[3];
			tempLoginInfo[4] = _appInfo[4];
			// set flag to 1
			request.setAttribute(SystemConstant.PARAM_ISLOGOUT, "1");
			// update login end time, not in logout
			this.updateLogToDbByLogId(tempLoginInfo, request);
		} else {
			loger.debug("updateLoginEndTimeNotInLogOut appinfo not right!");
		}
	}

	private String[] addAppInfoToMap(String _path) {

		String[] _appInfo = new String[5];

		_appInfo[0] = this.appId; // appId
		_appInfo[1] = this.getCurrentDate(); // start Date
		_appInfo[2] = this.getCurrentTime(); // start time
		_appInfo[3] = this.getCurrentDate(); // end Date
		_appInfo[4] = ClassUtilSimplestTime.UpMinuteNow6(5); // end time

		// add appInfo to logMap
		this.logMap.add(_appInfo);

		return _appInfo;
	}

	// 各種変更
	private String[] addAppInfoToMap_CE(String _path) {

		String[] _appInfo = new String[5];

		_appInfo[0] = this.ce_AppId; // appId
		_appInfo[1] = this.getCurrentDate(); // start Date
		_appInfo[2] = this.getCurrentTime(); // start time
		_appInfo[3] = this.getCurrentDate(); // end Date
		_appInfo[4] = ClassUtilSimplestTime.UpMinuteNow6(5); // end time

		// add appInfo to logMap
		this.ce_Map.add(_appInfo);

		return _appInfo;
	}

	private void delAppInfoFromMap(String _appId) {

		if ((_appId != null && !"".equals(_appId)) && (this.logMap != null)) {

			for (int i = 0; i < logMap.size(); i++) {
				String[] _appInfoTemp = (String[]) logMap.get(i);

				if (_appInfoTemp != null && _appInfoTemp.length == 5) {
					if (_appId.equals(_appInfoTemp[0])) {
						this.logMap.remove(i);
					}
				} else {
					loger.debug("LogCommandServiceImpl.getAppInfo AppInfo not right!");
				}
			}
		}
	}

	// 各種変更
	private void delAppInfoFromMap_CE(String _ceAppId) {

		if ((_ceAppId != null && !"".equals(_ceAppId)) && (this.ce_Map != null)) {

			for (int i = 0; i < this.ce_Map.size(); i++) {
				String[] _appInfoTemp = (String[]) this.ce_Map.get(i);

				if (_appInfoTemp != null && _appInfoTemp.length == 5) {
					if (_ceAppId.equals(_appInfoTemp[0])) {
						this.ce_Map.remove(i);
					}
				} else {
					loger.debug("LogCommandServiceImpl.delAppInfoFromMap_CE AppInfo not right!");
				}
			}
		}
	}

	private String getAppIdByPath(String _path) {

		String _appId = "";
		if (SystemConstant.PATH_A026.equals(_path) && SystemConstant.PARAM_INI.equals(this.mode)) {
			_appId = SystemConstant.APP_A026;
		} else if (SystemConstant.PATH_A006L.equals(_path)) {
			_appId = SystemConstant.APP_A006;
		} else if (SystemConstant.PATH_A007L.equals(_path)) {
			_appId = SystemConstant.APP_A007;
		} else if (SystemConstant.PATH_A008L.equals(_path)) {
			_appId = SystemConstant.APP_A008;
		} else if (SystemConstant.PATH_A025.equals(_path) && SystemConstant.PARAM_INI.equals(this.mode)) {
			_appId = SystemConstant.APP_A025;
		} else if ((SystemConstant.PATH_LOGIN.equals(_path) || SystemConstant.PATH_C001.equals(_path))
				&& SystemConstant.ACTTYPE_LOGIN.equals(this.actType)) {
			_appId = SystemConstant.APP_LOGIN;
		} else if ((SystemConstant.PATH_INDEX.equals(_path) || SystemConstant.PATH_STAFFMEMBER.equals(_path))
				&& SystemConstant.ACTTYPE_LOGOUT.equals(this.actType)) {
			_appId = SystemConstant.APP_LOGOUT;
		} else if (SystemConstant.PATH_APPEND.equals(_path)) {
			_appId = SystemConstant.APP_APPEND;
		} else if (SystemConstant.PATH_STORE.equals(_path) && SystemConstant.ACTTYPE_APPEND.equals(this.actType)) {
			_appId = SystemConstant.APP_APPEND;
		} else if (SystemConstant.PATH_OVERMOSIKOMI.equals(_path)) {
			_appId = SystemConstant.APP_OVERMOSIKOMI;
		} else if (SystemConstant.PATH_A030.equals(_path)) {
			_appId = SystemConstant.APP_A030;
		} else if (SystemConstant.PATH_A027.equals(_path)) {
			_appId = SystemConstant.APP_A027;
		} else {
			_appId = "";
		}

		return _appId;
	}

	// 各種変更 照会/変更/追加/削除/パスワード初期化/パスワード/メールアドレス変更 0/1/2/3/4/5/6
	private String getAppIdByPath_CE(String _path) {

		String _CEappId = "";
		if ("0".equals(this.ce_Type)) { // 照 会
			_CEappId = SystemConstant.APP_0;
		} else if ("1".equals(this.ce_Type)) { // 変 更
			_CEappId = SystemConstant.APP_1;
		} else if ("2".equals(this.ce_Type)) { // 追 加
			_CEappId = SystemConstant.APP_2;
		} else if ("3".equals(this.ce_Type)) { // 削 除
			_CEappId = SystemConstant.APP_3;
		} else if ("4".equals(this.ce_Type)) { // パスワード初期化
			_CEappId = SystemConstant.APP_4;
		} else if ("5".equals(this.ce_Type)) { // スワード
			_CEappId = SystemConstant.APP_5;
		} else if ("6".equals(this.ce_Type)) { // メールアドレス変更
			_CEappId = SystemConstant.APP_6;
		} else if ("7".equals(this.ce_Type)) { // ce end
			_CEappId = SystemConstant.APP_7;
		} else {
			_CEappId = "";
		}

		return _CEappId;
	}

	// _path of appid not in map then true
	private boolean isNewAppStart(String _path) {
		boolean _isAppStart = false;

		String[] _appInfo = this.getAppInfo(_path);
		if (_appInfo == null) {
			_isAppStart = true;
		}

		return _isAppStart;
	}

	private String[] getAppInfo(String _path) {

		String[] _appinfo = null;

		if ((this.appId != null && !"".equals(this.appId)) && (this.logMap != null && this.logMap.size() > 0)) {

			for (int i = 0; i < logMap.size(); i++) {
				String[] _appInfoTemp = (String[]) logMap.get(i);

				if (_appInfoTemp != null && _appInfoTemp.length == 5) {
					if (this.appId.equals(_appInfoTemp[0])) {
						_appinfo = _appInfoTemp;
						break;
					}
				} else {
					loger.warn("warn:LogCommandServiceImpl.getAppInfo AppInfo not right!");
				}

			}
		}

		return _appinfo;
	}

	private String[] getAppInfoByAppId(String _appId) {

		String[] _appinfo = null;

		if ((_appId != null && !"".equals(_appId)) && (this.logMap != null && this.logMap.size() > 0)) {

			for (int i = 0; i < logMap.size(); i++) {
				String[] _appInfoTemp = (String[]) logMap.get(i);

				if (_appInfoTemp != null && _appInfoTemp.length == 5) {
					if (_appId.equals(_appInfoTemp[0])) {
						_appinfo = _appInfoTemp;
						break;
					}
				} else {
					loger.warn("warn:LogCommandServiceImpl.getAppInfoByAppId AppInfo not right!");
				}

			}
		}

		return _appinfo;
	}

	private String[] getEndAppInfo(String _appId) {

		String[] _appinfo = null;

		if ((_appId != null && !"".equals(_appId)) && (this.logMap != null)) {

			for (int i = 0; i < logMap.size(); i++) {
				String[] _appInfoTemp = (String[]) logMap.get(i);

				if (_appInfoTemp != null && _appInfoTemp.length == 5) {
					if (_appId.equals(_appInfoTemp[0])) {
						_appinfo = _appInfoTemp;
						break;
					}
				} else {
					loger.warn("warn:LogCommandServiceImpl.getAppInfo AppInfo not right!");
				}

			}
		}
		if (_appinfo != null) {
			// set end date
			_appinfo[3] = this.getCurrentDate();
			// set end time
			_appinfo[4] = this.getCurrentTime();
		}
		return _appinfo;
	}

	// 各種変更
	private String[] getEndAppInfo_CE(String _ceAppId) {

		String[] _ceAppinfo = null;

		if ((_ceAppId != null && !"".equals(_ceAppId)) && (this.ce_Map != null)) {

			for (int i = 0; i < this.ce_Map.size(); i++) {
				String[] _appInfoTemp = (String[]) this.ce_Map.get(i);

				if (_appInfoTemp != null && _appInfoTemp.length == 5) {
					if (_ceAppId.equals(_appInfoTemp[0])) {
						_ceAppinfo = _appInfoTemp;
						break;
					}
				} else {
					loger.warn("warn:LogCommandServiceImpl.getEndAppInfo_CE AppInfo not right!");
				}

			}
		}

		if (_ceAppinfo != null) {
			// set end date
			_ceAppinfo[3] = this.getCurrentDate();
			// set end time
			_ceAppinfo[4] = this.getCurrentTime();
		}
		return _ceAppinfo;
	}

	private String getAppNameById(String _appId) {

		String _appName = "";
		if (SystemConstant.APP_A026.equals(_appId)) {
			_appName = SystemConstant.APPNAME_A026;
		} else if (SystemConstant.APP_A006.equals(_appId)) {
			_appName = SystemConstant.APPNAME_A006;
		} else if (SystemConstant.APP_A007.equals(_appId)) {
			_appName = SystemConstant.APPNAME_A007;
		} else if (SystemConstant.APP_A008.equals(_appId)) {
			_appName = SystemConstant.APPNAME_A008;
		} else if (SystemConstant.APP_A025.equals(_appId)) {
			_appName = SystemConstant.APPNAME_A025;
		} else if (SystemConstant.APP_LOGIN.equals(_appId)) {
			_appName = SystemConstant.APPNAME_LGOIN;
		} else if (SystemConstant.APP_0.equals(_appId)) { // 各種変更 照会
			_appName = SystemConstant.APPNAME_0;
		} else if (SystemConstant.APP_1.equals(_appId)) { // 各種変更 変更
			_appName = SystemConstant.APPNAME_1;
		} else if (SystemConstant.APP_2.equals(_appId)) { // 各種変更 追加
			_appName = SystemConstant.APPNAME_2;
		} else if (SystemConstant.APP_3.equals(_appId)) { // 各種変更 削除
			_appName = SystemConstant.APPNAME_3;
		} else if (SystemConstant.APP_4.equals(_appId)) { // パスワード初期化
			_appName = SystemConstant.APPNAME_4;
		} else if (SystemConstant.APP_5.equals(_appId)) { // パスワード変更
			_appName = SystemConstant.APPNAME_5;
		} else if (SystemConstant.APP_6.equals(_appId)) { // メールアドレス変更
			_appName = SystemConstant.APPNAME_6;
			// ADD BY HUDONG FOR 電話申込（共通改修） START
		} else if (SystemConstant.APP_OVERMOSIKOMI.equals(_appId)) { // 申込終了
			_appName = SystemConstant.APPNAME_overMosikomi;
		} else if (SystemConstant.APP_A030.equals(_appId)) {
			_appName = SystemConstant.APPNAME_A030;
		} else if (SystemConstant.APP_A027.equals(_appId)) {
			_appName = SystemConstant.APPNAME_A027;
		} else {
			_appName = "";
		}

		return _appName;
	}

	private String getLogId() {
		String logId = "";
		LogCommandDto logIdDto = (LogCommandDto) logCommandMapper.getLogId(new LogCommandDto());
		if (logIdDto != null) {
			logId = logIdDto.getAnkReserved1();
			logId = logId != null ? logId : "";
		}
		return logId;
	}

	private String getCurrentDate() {

		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
		Date currentTime = new Date();

		return formatter.format(currentTime);
	}

	private String getCurrentTime() {
		return ClassUtilSimplestTime.StampNow6();
	}

	/**
	 * LOGをＤＢに登録する。
	 * 
	 * @author ShanYi 2016/09/26
	 */
	public void insertLogIntoDB(String appID, String appName, String reserved1, HttpServletRequest request) {

		LogCommandDto logCommandDto = new LogCommandDto();

		if (request != null) {
			logCommandDto.setAnksplhonhancd((String) request.getSession().getAttribute("ANKSPLHONHANCD"));
			logCommandDto.setAnksplbuegycd((String) request.getSession().getAttribute("ANKSPLBUEGYCD"));
			logCommandDto.setAnkUserId((String) request.getSession().getAttribute("ANKACCOUNTID"));

			// 社内区分
			logCommandDto.setAnkOutSideFlag((String) request.getSession().getAttribute("SanyoAgent"));

			// ご販売店様名
			logCommandDto.setKnjStoreName((String) request.getSession().getAttribute("KNJSTRNAMN"));

			// ご担当者名
			logCommandDto.setKnjUserName((String) request.getSession().getAttribute("UserName"));

			// ご利用開始時刻
			startTimeString = (String) request.getAttribute("startTime");
		}

		// ご利用日
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");

		Date currentTime = new Date();

		String dateString = formatter.format(currentTime);

		logDateString = dateString;

		logCommandDto.setAnkLogDate(dateString);

		// ご利用開始時刻
		startTimeString = startTimeString != null ? startTimeString : "";
		logCommandDto.setAnkStartTime(startTimeString);

		// ご利用終了時刻
		String endTime = ClassUtilSimplestTime.StampNow6();

		logCommandDto.setAnkEndTime(endTime);

		// ご利用時間
		String timeSum = ClassUtilSimplestTime.PassedMinutes(dateString, startTimeString);

		logCommandDto.setAnkTimeSum(timeSum);

		// ご利用業務ＩＤ
		logCommandDto.setAnkAppId(appID);

		// ご利用業務名称
		logCommandDto.setKnjAppName(appName);

		logCommandDto.setAnkUsing("1");

		// ごボタン名
		logCommandDto.setAnkReserved1(reserved1);

		// 宣言を行う
		logCommandMapper.insertLog(logCommandDto);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void insertAccessLog(LogCommandDto logCommandDto) {

		// ご利用日
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
		Date currentTime = new Date();
		String dateString = formatter.format(currentTime);
		logCommandDto.setAnkLogDate(dateString);

		// システム時刻
		String sysTime = ClassUtilSimplestTime.StampNow6();

		// ご利用開始時刻
		logCommandDto.setAnkStartTime(sysTime);

		// ご利用終了時刻
		logCommandDto.setAnkEndTime(sysTime);

		// ご利用時間
		String timeSum = ClassUtilSimplestTime.PassedMinutes(dateString, sysTime);
		logCommandDto.setAnkTimeSum(timeSum);

		// 使用フラグ
		logCommandDto.setAnkUsing("1");

		logCommandMapper.insertLog(logCommandDto);

	}

}
