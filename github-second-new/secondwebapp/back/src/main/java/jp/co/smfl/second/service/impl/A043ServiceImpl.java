package jp.co.smfl.second.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.constant.SystemConstantMessage;
import jp.co.smfl.base.util.DateUtil;
import jp.co.smfl.base.security.config.JwtCookieSettings;
import jp.co.smfl.base.util.JwtTokenUtil;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.StringEdit;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.UnicodeConverter;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.second.dto.A043Dto;
import jp.co.smfl.second.dto.A043RequestDto;
import jp.co.smfl.second.dto.A043ResponseDto;
import jp.co.smfl.second.dto.A044Dto;
import jp.co.smfl.second.dto.A044Dto01;
import jp.co.smfl.second.dto.UN1M058Dto;
import jp.co.smfl.second.mapper.A043Mapper;
import jp.co.smfl.second.service.A002Service;
import jp.co.smfl.second.service.A039Service;
import jp.co.smfl.second.service.A043Service;
import jp.co.smfl.second.service.SecondService;

/**
 * 概要： A043ServiceImpl.java (電子書面手続きログイン画面サービス)
 * 作成者： wd802648
 * 作成日: 2026/12/23
 */
@Service
public class A043ServiceImpl implements A043Service {

	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	
	@Autowired
	private SecondBizMonitor secondBizMonitor;

	@Autowired
	private A043Mapper mapper;
	
	@Autowired
	private A002Service a002Service;
	
	@Autowired
	private A039Service a039Service;
	
	@Autowired
	private SecondService secondService;
	
	// 与信状態
	private static final List<String> CREDIT_STATE_LIST_1TO7 = new ArrayList<String>(
			Arrays.asList("01", "02", "03", "04", "05", "06", "07"));
	
	private final JwtTokenUtil jwtUtil;
	private final JwtCookieSettings jwtCookieService;
	
	public A043ServiceImpl(JwtTokenUtil jwtUtil, JwtCookieSettings jwtCookieService) {
		this.jwtUtil = jwtUtil;
		this.jwtCookieService = jwtCookieService;
	}
	
	@Override
	public A043ResponseDto init(HttpServletRequest request) throws Exception {
		
		A043ResponseDto returnDto = new A043ResponseDto();
		returnDto.setErrorKbn("SECOM_ERR");
		
		String downloadId = request.getParameter("downloadId");

		List<A043Dto> downloadInfoList = mapper.getDownloadInfo2(downloadId);
		// URL不正
		if (downloadInfoList.isEmpty()) {
			logger.debug(writeBizLog("T_UN1M070のデータがない"));
			returnDto.setBusinessMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR132));
			return returnDto;
		}
		A043Dto downloadInfoVo = downloadInfoList.get(0);

		if (!StringUtil.isBlank(downloadInfoVo.getAnkSplHonhanCd()) && !StringUtil.isBlank(downloadInfoVo.getAnkSplBuegyCd())) {

			UN1M058Dto un1m058vo = new UN1M058Dto();
			// サプライヤ本社コード
			un1m058vo.setAnksplhonhancd(downloadInfoVo.getAnkSplHonhanCd());
			// サプライヤ営業所コード
			un1m058vo.setAnksplbuegycd(downloadInfoVo.getAnkSplBuegyCd());

			// 管理画面（SECOND MST）に設定されたIPチェックの有・無を取得。（true：チェック有、false：チェック無）
			if (a039Service.getIPCneckKbnByStore(un1m058vo)) {

				// IPアドレスを取得
				String ipAddressStr = secondService.getIpAddr(request);
				ipAddressStr = StringEdit.toSqlStrFormat(ipAddressStr);
				logger.debug(writeBizLog("IP SQL=" + ipAddressStr));
				// IPアドレスを設定
				un1m058vo.setAnkipaddress(ipAddressStr);
				boolean ipCheckRes = a002Service.isIPCheckByStoreKbn(un1m058vo);
				// IPチェックは失敗
				if (!ipCheckRes) {
					logger.debug(writeBizLog("IP NG"));
					returnDto.setBusinessMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR118));
					return returnDto;
				}
				logger.debug(writeBizLog("IP OK"));
			}
		}

		// SECOND.T_UN1M070の取り消しフラグを判断(1:取り消し、1以外:正常)
		if ("1".equals(downloadInfoVo.getCancelFlag())) {
			logger.debug(writeBizLog("取消flg=1"));
			returnDto.setBusinessMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR153));
			return returnDto;
		}

		// ITO.T_STORE_COOPER_DOC_CTRLの連携ステータスを判断(9:取戻し済)
		if ("9".equals(downloadInfoVo.getSendStatus())) {
			logger.debug(writeBizLog("連携status=9"));
			returnDto.setBusinessMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR575));
			return returnDto;
		}

		// 与信状態01-07チェック
		if (!CREDIT_STATE_LIST_1TO7.contains(downloadInfoVo.getCreditState())) {
			logger.debug(writeBizLog("与信状態<>1~7"));
			returnDto.setBusinessMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR575));
			return returnDto;
		}

		returnDto.setDownUuid(downloadInfoVo.getDownUuid());

		// ブラウザの「←」をクリック、backFlgが存在している。
		String backFlg = returnDto.getBackFlg();
		String cToken = returnDto.getcToken();
		logger.debug(writeBizLog("backFlg=" + backFlg + ",cToken=" + cToken));

		// URL clickの場合、backFlgとcTokenを設定。
		if (StringUtil.isBlank(backFlg) && StringUtil.isBlank(cToken)) {
			returnDto.setBackFlg("1");
			returnDto.setcToken(getToken());
		}

		returnDto.setErrorKbn("");
		returnDto.setNextPage("A043");
		return returnDto;
	}
	
	@Override
	public A043ResponseDto login(A043RequestDto inDto, HttpServletResponse response) throws Exception {
		/** LOGININI:メールのURLからログインボタン押下 */
		
		A043ResponseDto returnDto = new A043ResponseDto();

		logger.debug(writeBizLog("start:LOGININI,login="));

		// CSRFトークンチェック
		if (StringUtil.isBlank(inDto.getcToken())) {
			logger.debug(writeBizLog("CSRF攻撃、エラー画面へ遷移"));
			returnDto.setErrorKbn("ERR05");
			returnDto.setBusinessMessage("ERR05");
			return returnDto;
		}

		// パスワードの必須入力チェック
		if (StringUtil.isBlank(inDto.getPassCode())) {
			returnDto.setBusinessMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR587));
			return returnDto;
		}

		// パスワードの最大失敗入力回数
		int max_errorCnt = Integer.parseInt(SystemConstantMessage.getPropertyString(SystemConstant.MAX_ERROR_CNT));

		// タウンロード情報を取得
		A043Dto a043vo = mapper.getDownloadInfo2(inDto.getDownUuid()).get(0);

		// DBのパスワード失敗回数
		int pwd_errorCnt = StringUtil.isBlank(a043vo.getErrorCnt()) ? 0 : Integer.parseInt(a043vo.getErrorCnt());
		logger.debug(writeBizLog("max_errorCnt=" + max_errorCnt + ",pwd_errorCnt=" + pwd_errorCnt));

		if (pwd_errorCnt >= max_errorCnt) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
			String nowTime = DateUtil.getNowTime();
			double systemTime = sdf.parse(nowTime).getTime();
			double lastErrorTime = sdf.parse(a043vo.getLastErrorTime()).getTime();
			double timeDifference = (systemTime - lastErrorTime) / 60000;
			logger.debug(writeBizLog("nowTime=" + nowTime));
			logger.debug(writeBizLog("lastErrorTime=" + a043vo.getLastErrorTime()));
			logger.debug(writeBizLog("経過時間=" + timeDifference + "分"));
			// 現在日時が「最終エラー日時」から10分経過していない場合
			if (timeDifference <= 10) {
				returnDto.setBusinessMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR604));
				return returnDto;
			} else {
				// DB更新：「エラー回数」=0、「最終エラー日時」=NULL
				mapper.updateClearPwdError(a043vo.getAplNo(), a043vo.getSeqNo());
			}
		}

		// PWD不正の場合
		if (!StringUtil.equals(inDto.getPassCode(), StringUtil.rtrim(a043vo.getPassCode()))) {
			// DB更新：「エラー回数」=現在のエラー回数+1, 「最終エラー日時」=現在日時
			mapper.updatePwdError(a043vo.getAplNo(), a043vo.getSeqNo());
			returnDto.setBusinessMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR588));
			return returnDto;
		} else {
			// PWD正確、DB更新：「エラー回数」=0、「最終エラー日時」=NULL
			mapper.updateClearPwdError(a043vo.getAplNo(), a043vo.getSeqNo());
		}
		// 整理番号
		String aplNo = a043vo.getAplNo();
		logger.debug(writeBizLog("aplNo=" + aplNo));

		returnDto.setNextPage("A044");

		Map<String, Object> a044Data = this.setPageData(aplNo, inDto, null);
		
		// 遷移元画面の区分(A043：メールのURL)
		a044Data.put("fromFlg", "A043");
		
		returnDto.setA044Data(a044Data);

		logger.debug("cToken del=" + inDto.getcToken());
		returnDto.setcToken("");
		
		setJwtCookie("A043", "A043", "A043", response);

		logger.debug(writeBizLog("end:LOGININI"));

		return returnDto;
	}

	/**
	 * 画面データ表示とボタン制御を設定
	 * 
	 * @param aplNo
	 * @param a043Form
	 * @param loginmail
	 */
	public Map<String, Object> setPageData(String aplNo, A043RequestDto a043Form, String loginmail) {
		Map<String, Object> a044Data = new HashMap<String, Object>();

		logger.debug(writeBizLog("setPageData start"));
		// DBから申込情報取得
		A044Dto mousikomiInfoVo = mapper.getSupplierDocMousikomiInfo(aplNo);
		// 取得した申込情報を編集
		mousikomiInfoVo = mousikomiInfoEdit(mousikomiInfoVo);
		// 画面の申込情報を設定
//		a043Form.setA044vo(mousikomiInfoVo);
		a044Data.put("a044vo", mousikomiInfoVo);

		// DBからサプライヤ連携書類Listを取得
		List<A044Dto01> getSupplierDocList = mapper.getSupplierDocList(aplNo);

		// 画面表示用サプライヤ連携書類Listを設定
//		a043Form.setSupplierDocList(supplierDocListEdit(getSupplierDocList));
		a044Data.put("supplierDocList", supplierDocListEdit(getSupplierDocList));

		// 「承認」・「承認取消」ボタンの活性化フラグ（1：活性、0：非活性）を設定
//		a043Form.setSynBtnflg("1");
		a044Data.put("synBtnflg", "1");

		// サプライヤ連携書類が0件
		if (getSupplierDocList.size() <= 0) {
//			a043Form.setSynBtnflg("0");
			a044Data.put("synBtnflg", "0");
		}

		// 与信状態<>01~07
		if (!CREDIT_STATE_LIST_1TO7.contains(mousikomiInfoVo.getCreditState())) {
//			a043Form.setSynBtnflg("0");
			a044Data.put("synBtnflg", "0");
		}

		// A007:申込照会・契約手続画面の場合
		if ("A007".equals(a043Form.getFromFlg())) {

			// 社内（0：社外）
			if (!"0".equals(a043Form.getSanyoAgent())) {
//				a043Form.setSynBtnflg("0");
				a044Data.put("synBtnflg", "0");

			} else {
				// 社外、ログインユーザ（Emailユーザのみ）<>案件担当者のメールアドレス
				if (!loginmail.equals(mousikomiInfoVo.getStoreContactMail())) {
//					a043Form.setSynBtnflg("0");
					a044Data.put("synBtnflg", "0");
				}
			}
		}

		logger.debug(writeBizLog("setPageData end"));
		return a044Data;
	}
	
	public A044Dto mousikomiInfoEdit(A044Dto a044vo) {

		// 発行日：YYYY/MM/DDフォーマット
		if (!StringUtil.isBlank(a044vo.getIssueDate()) && !"0".equals(a044vo.getIssueDate())) {
			a044vo.setIssueDate(DateUtil.getDateString(a044vo.getIssueDate()));
		} else {
			a044vo.setIssueDate("");
		}
		// 承認日：YYYY/MM/DDフォーマット
		if (!StringUtil.isBlank(a044vo.getApprovedDt()) && !"0".equals(a044vo.getApprovedDt())) {
			a044vo.setApprovedDt(DateUtil.getDateString(a044vo.getApprovedDt()));
		} else {
			a044vo.setApprovedDt("");
		}

		// 商号・代表社名（画面表示用）を設定
		String businessNm = "";

		/** 個人法人区分が「3：法人」の場合 */
		if ("3".equals(a044vo.getApplicantCls())) {
			if (StringUtil.equals(a044vo.getClsNm1(), SystemConstant.HOKOKBN_OTHER_NM)) {
				// 契約法人名=申込者氏名漢字
				businessNm = StringUtil.defaultString(a044vo.getApplicantkanjiNm());

			} else if (SystemConstant.HOKOZGKBN_BEF.equals(a044vo.getCorporatedesignationbaCls())) {
				// 法人呼称前後区分=1(後)の場合
				// 商号・代表社名＝法人呼称＋全角スペース＋申込者氏名漢字
				businessNm = StringUtil.defaultString(a044vo.getClsNm1()) + "　"
						+ StringUtil.defaultString(a044vo.getApplicantkanjiNm());

			} else if (SystemConstant.HOKOZGKBN_AFT.equals(a044vo.getCorporatedesignationbaCls())) {
				// 法人呼称前後区分=2(前)の場合
				// 商号・代表社名＝申込者氏名漢字＋全角スペース＋法人呼称
				businessNm = StringUtil.defaultString(a044vo.getApplicantkanjiNm()) + "　"
						+ StringUtil.defaultString(a044vo.getClsNm1());

			} else {
				// 契約法人名=申込者氏名漢字
				businessNm = StringUtil.defaultString(a044vo.getApplicantkanjiNm());
			}

		} else if ("2".equals(a044vo.getApplicantCls())) {
			/** 個人法人区分が「2：個人事業者」の場合 */
			// 勤務先部署名漢字＝ブランクの場合
			if (StringUtil.isBlank(a044vo.getWorkdeptkanjiNm())) {
				// 商号・代表社名＝申込者氏名漢字
				businessNm = StringUtil.defaultString(a044vo.getApplicantkanjiNm());

			} else {
				// 商号・代表社名＝勤務先部署名漢字＋全角スペース＋申込者氏名漢字
				businessNm = StringUtil.defaultString(a044vo.getWorkdeptkanjiNm()) + "　"
						+ StringUtil.defaultString(a044vo.getApplicantkanjiNm());
			}

		} else {
			// 商号・代表社名＝申込者氏名漢字
			businessNm = StringUtil.defaultString(a044vo.getApplicantkanjiNm());
		}
		// 商号・代表者氏名 文字化け対応
		a044vo.setBusinessNm(UnicodeConverter.toEncodedString(businessNm, "MS932"));
		logger.debug(writeBizLog("商号・代表者氏名=" + a044vo.getBusinessNm()));

		// 所在地（画面表示用）を設定
		String businessAddr = "";
		/** 個人法人区分が「2：個人事業者」の場合 */
		if ("2".equals(a044vo.getApplicantCls())) {
			// 勤務先市町村コード＝ブランクの場合
			if (StringUtil.isBlank(a044vo.getWorkMunicipalityCd())) {
				// 本人住所＝ブランクの場合
				if (StringUtil.isBlank(a044vo.getAa01hb00honnin())) {
					// 所在地＝住所以下名
					businessAddr = StringUtil.defaultString(a044vo.getAddresskanjidetailNm());
					// 本人住所≠ブランクの場合
				} else {
					// 所在地＝本人住所＋全角スペース＋住所以下名
					businessAddr = StringUtil.defaultString(a044vo.getAa01hb00honnin()) + "　"
							+ StringUtil.defaultString(a044vo.getAddresskanjidetailNm());
				}

				// 勤務先市町村コード≠ブランクの場合
			} else {
				// 勤務先住所＝ブランクの場合
				if (StringUtil.isBlank(a044vo.getAa01hb00work())) {
					// 所在地＝勤務先住所漢字以下名
					businessAddr = StringUtil.defaultString(a044vo.getWorkaddressdetailNm());

					// 本人住所≠ブランクの場合
				} else {
					// 所在地＝勤務先住所＋全角スペース＋勤務先住所漢字以下名
					businessAddr = StringUtil.defaultString(a044vo.getAa01hb00work()) + "　"
							+ StringUtil.defaultString(a044vo.getWorkaddressdetailNm());
				}
			}
		} else {
			// 本人住所＝ブランクの場合
			if (StringUtil.isBlank(a044vo.getAa01hb00honnin())) {
				// 所在地＝住所以下名
				businessAddr = StringUtil.defaultString(a044vo.getAddresskanjidetailNm());

				// 本人住所≠ブランクの場合
			} else {
				// 所在地＝本人住所＋全角スペース＋住所以下名
				businessAddr = StringUtil.defaultString(a044vo.getAa01hb00honnin()) + "　"
						+ StringUtil.defaultString(a044vo.getAddresskanjidetailNm());
			}
		}
		// 所在地 文字化け対応
		a044vo.setBusinessAddr(UnicodeConverter.toEncodedString(businessAddr, "MS932"));
		logger.debug(writeBizLog("所在地=" + a044vo.getBusinessAddr()));

		return a044vo;
	}
	
	public List<A044Dto01> supplierDocListEdit(List<A044Dto01> supplierDocList) {
		for (A044Dto01 a044vo01 : supplierDocList) {

			// 書類名
			a044vo01.setDocNm(UnicodeConverter.toEncodedString(a044vo01.getDocNm(), "MS932"));

			// ファイル名
			a044vo01.setFileNm(UnicodeConverter.toEncodedString(a044vo01.getFileNm(), "MS932"));

			// 添付コメント
			a044vo01.setAttachComment(UnicodeConverter.toEncodedString(a044vo01.getAttachComment(), "MS932"));

		}
		return supplierDocList;
	}
	
	/**
	 * ログ出力
	 * ビジネスログ出力
	 */
	private String writeBizLog(String msg) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		
		return secondBizMonitor.loadSecondBizAppInfo(
					loggerUserInfo == null ? null : loggerUserInfo.accountId(),
					null,
					loggerUserInfo == null ? null : loggerUserInfo.id(),
					msg);
	}
	
	private void setJwtCookie(String username, String accountId, String jwtUiPwd, HttpServletResponse response) {
		String jti = UUID.randomUUID().toString();
		String csrf = UUID.randomUUID().toString();
		String accessToken = jwtUtil.generateAccessToken(username, accountId, jwtUiPwd, jti, csrf, null);
		String refreshToken = jwtUtil.generateRefreshToken(username, accountId, jwtUiPwd, jti);
		response.addHeader("Set-Cookie", jwtCookieService.createAccessToken(accessToken).toString());
		response.addHeader("Set-Cookie", jwtCookieService.createRefreshToken(refreshToken).toString());
	}
	
	private String getToken() {
		String jti = UUID.randomUUID().toString();
		String csrf = UUID.randomUUID().toString();
		return jwtUtil.generateAccessToken("A043", "A043", "A043", jti, csrf, null);
	}
}
