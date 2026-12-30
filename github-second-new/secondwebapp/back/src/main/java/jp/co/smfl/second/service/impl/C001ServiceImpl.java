package jp.co.smfl.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.C001RequestDto;
import jp.co.smfl.second.dto.C001ResponseDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.mapper.C001Mapper;
import jp.co.smfl.second.service.C001Service;
import jp.co.smfl.second.service.C002Service;
import jp.co.smfl.second.service.SecondService;

/**
 * 概要： C001ServiceImpl.java (SSO検索サービス実装) 作成者： wd807033 作成日: 2026/09/24 変更履歴：
 * 2026/09/24 wd807033 新規作成
 * 
 */
@Service
public class C001ServiceImpl extends BaseBusinessServiceImpl implements C001Service {

	/** Log4jの配置 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	private C001Mapper sedC001Mapper;
	@Autowired
	private C002Service c002Service;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	@Autowired
	private SecondService secondService;
	@Autowired
	private SecondBizMonitor secondBizMonitor;

	/**
	 * SSOID、ユーザーIDの情報を取得する
	 */
	public C001ResponseDto getSerachSsoidVO(C001ResponseDto sedC001SsoidDto) {

		sedC001SsoidDto = sedC001Mapper.getSerachSsoidVO(sedC001SsoidDto);

		return sedC001SsoidDto;

	}

	/**
	 * 社員ログイン
	 * 
	 * @param request
	 * @param loginResponseDto
	 * @return
	 */
	public LoginResponseInfo c001Login(HttpServletRequest request, LoginResponseDto loginResponseDto) throws Exception {

		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);

		List<BusinessMessage> businessErrors = new ArrayList<>();

		// OKTAから社員コードを取得する
		String ssoUserId = "";
		ssoUserId = StringUtil.nullToBlank(request.getHeader("SM_USER"));
		// SSO ⇒ 社員コードの対応
		if (ssoUserId.length() > 6) {
			// 先頭の"w"を削除する。
			ssoUserId = ssoUserId.substring(1);
		}

		// 社内C000から社員コードを取得する
		String c000InputId = StringUtil.nullToBlank(request.getParameter("C000_INPUT_ID"));

		//
		C001RequestDto c001RequestDto = new C001RequestDto();
		// 社内C000 / OKTAからのみ、下記ロジックを行う
		if (!StringUtils.isEmpty(c000InputId) || !StringUtils.isEmpty(ssoUserId)) {
			if (!StringUtils.isEmpty(c000InputId)) {
				// 社内C000から
				c001RequestDto.setSsoId(c000InputId);
				loginResponseDto.setSsoId(c000InputId);
				loginResponseDto.setIsFromC000("yes");
			} else {
				// OKTAから
				c001RequestDto.setSsoId(ssoUserId);
				loginResponseDto.setSsoId(ssoUserId);
				loginResponseDto.setIsFromC000("no");
			}
		}

		C001ResponseDto sedC001SsoidDto = new C001ResponseDto();
		logger.info(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"ログイン社員コード　＞＞＞" + StringUtil.nullToBlank(c001RequestDto.getSsoId())));
		sedC001SsoidDto.setSsO(StringUtil.nullToBlank(c001RequestDto.getSsoId()));

		loginResponseDto.setAnkAccountId(sedC001SsoidDto.getSsO());
		loginResponseDto.setSanyoAgent("1");

		// 社員コードにより社員情報を取得する
		sedC001SsoidDto = getSerachSsoidVO(sedC001SsoidDto);
		loginResponseDto.setIsUser("1");
		// 社員情報を認証
		if (sedC001SsoidDto != null) {
			if (!"".equals(StringUtil.nullToBlank(sedC001SsoidDto.getContact_CD()))) {
				// 認証成功の場合,
				// ユーザ名
				loginResponseDto.setUserName(StringUtil.nullToBlank(sedC001SsoidDto.getContact()));
				// ストアコード入力
				loginResponseDto.setCanUseStoreInput("1");
				// 支払予定実績照会
				loginResponseDto.setCanUsePay("1");
				// 担当者一括メンテナンス
				loginResponseDto.setCanUseMdfy("1");
				// 契約内容照会
				loginResponseDto.setCanUseShiharai("1");
				// 申込内容一覧照会
				loginResponseDto.setCanUseMousikomi("1");
				// ＷＥＢ申込利用
				loginResponseDto.setCanUseWebmousikomi("0");
				// ログイン者のSSOID
				loginResponseDto.setCanUseWebSsoId(c001RequestDto.getSsoId());
				// 特殊なユーザIDの判断
				boolean isSpecial = this.isSpecialUser(sedC001SsoidDto, loginResponseDto);
				// 特権ユーザの判断
				this.isPrivilegeUser(sedC001SsoidDto, loginResponseDto);
				// 本店区分
				if (isSpecial) {
					loginResponseDto.setIsHontenagent("1");
				} else {
					loginResponseDto.setIsHontenagent("0");
				}
				// ストアレコード区分
				loginResponseDto.setAnkStoreFlag("1");
				// ストア選択
				loginResponseDto.setStoreFlg("0");
				// ストア区分
				loginResponseDto.setCanUseToriadukkai("1");
				// ストア利用区分 「Web申込」ボタンを非表示
				loginResponseDto.setSecondrkbn("1");
				// 社員ID 存在する場合
				loginResponseDto.setCanUseStaffMaintain("1");
				// 申込情報CSVダウンロード
				loginResponseDto.setAnkCanDlCsvMousikomisy("1");
				// 契約情報CSVダウンロード
				loginResponseDto.setAnkCanDlCsvsHiharaisyo("1");
				// 支払情報CSVダウンロード
				loginResponseDto.setAnkCanDlCsvPaymentplan("1");

				// 前画面からmodeを取得
				String mode = loginResponseDto.getMode();
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), "mode　＞＞＞" + mode));
				if ("yes".equalsIgnoreCase(loginResponseDto.getIsFromC000())) {
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"特定ログイン画面からログイン　＞＞＞" + c001RequestDto.getSsoId()));
					secondBizMonitor.loadSecondBizAccessInfo(ipAddress, c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null,"C001", "社員ログイン", "特定ログイン画面ログイン");
				} else {
					// ITO案件管理画面からログイン
					if ("ITOclick".equals(mode)) {
						logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"ITO案件管理画面からログイン　＞＞＞" + c001RequestDto.getSsoId()));
						secondBizMonitor.loadSecondBizAccessInfo(ipAddress, c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null, "C001", "社員ログイン","ITO案件管理画面ログイン");
					} else {
						logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"社内ログイン　＞＞＞" + c001RequestDto.getSsoId()));
						secondBizMonitor.loadSecondBizAccessInfo(ipAddress, c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null, "C001", "社員ログイン","ログイン");
					}
				}

				if ("ITOclick".equals(mode)) {
					return c002Service.c002InputStore(loginResponseDto, mode, loginResponseDto.getItoSplHonhanCd(),
							loginResponseDto.getItoSplBuegyCd(), request);
				} else {
					// C002画面へ遷移
					secondBizMonitor.loadSecondBizAccessInfo(ipAddress, c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null, "C002", "社員ログイン","ストアコード入力画面に遷移");
					return new LoginResponseInfo("success", null, loginResponseDto);
				}
			} else {
				// 認証失敗の場合,メッセージに戻ります
				// 社員ID 存在しない場合
				loginResponseDto.setCanUseStaffMaintain("0");
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), "mode＞＞" + loginResponseDto.getMode()));
				if ("ITOclick".equals(loginResponseDto.getMode())) {
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"ITO案件管理画面からログイン、ITOユーザが存在しない　＞＞＞" + c001RequestDto.getSsoId()));
					secondBizMonitor.loadSecondBizAccessInfo(ipAddress, c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null, "C001", "社員ログイン","ITO案件管理画面ログイン失敗（ITOユーザが存在しない）");
				} else {
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"ITOユーザが存在しない　＞＞＞" + c001RequestDto.getSsoId()));
					secondBizMonitor.loadSecondBizAccessInfo(ipAddress, c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null, "C001", "社員ログイン","ログイン失敗（ITOユーザが存在しない）");
				}
				// 共通エラー画面へ遷移
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("","errorThrowable",
						"想定外のエラーが発生しました。"));
				return new LoginResponseInfo("GlobalError", businessErrors, loginResponseDto);
			}

		} else {
			// OKTAログインに成功、ITOユーザが存在しない
			logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), "mode＞＞" + loginResponseDto.getMode()));
			if ("ITOclick".equals(loginResponseDto.getMode())) {
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"ITO案件管理画面からログイン、ITOユーザが存在しない　＞＞＞" + c001RequestDto.getSsoId()));
				secondBizMonitor.loadSecondBizAccessInfo(ipAddress, c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null, "C001", "社員ログイン","ITO案件管理画面ログイン失敗（ITOユーザが存在しない）");
			} else {
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"ITOユーザが存在しない　＞＞＞" + c001RequestDto.getSsoId()));
				secondBizMonitor.loadSecondBizAccessInfo(ipAddress, c001RequestDto.getSsoId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null, "C001", "社員ログイン","ログイン失敗（ITOユーザが存在しない）");
			}
			// 共通エラー画面へ遷移
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage("","errorThrowable",
					"想定外のエラーが発生しました。"));
			return new LoginResponseInfo("GlobalError", businessErrors, loginResponseDto);
		}

	}

	/**
	 * 特殊なユーザIDの判断
	 */
	private boolean isSpecialUser(C001ResponseDto c001ResponseDto, LoginResponseDto loginResponseDto) {
		if ("1".equals(c001ResponseDto.getAnkkk01())) {
			loginResponseDto.setIsSpecialUser("1");
			return true;
		} else {
			loginResponseDto.setIsSpecialUser("0");
			return false;
		}
	}

	/**
	 * 特権ユーザの判断
	 */
	private boolean isPrivilegeUser(C001ResponseDto c001ResponseDto, LoginResponseDto loginResponseDto) {
		if ("1".equals(c001ResponseDto.getAnkkk06())) {
			loginResponseDto.setIsPrivilegeUser("1");
			return true;
		} else {
			loginResponseDto.setIsPrivilegeUser("0");
			return false;
		}
	}

	/*
	 * リクエストからIPアドレスを取得
	 */
	private String getIpAddress(HttpServletRequest request) {
		StringBuffer ipString = new StringBuffer();

		String ipClient = secondService.getIpAddr(request);
		if (!StringUtils.isEmpty(ipClient.toString())) {
			String[] ipArray = ipClient.toString().split(",");
			for (String perId : ipArray) {
				if (perId == null) {
					continue;
				}
				ipString.append("'" + perId.trim() + "',");
			}
		}
		return ipString.substring(0, ipString.length() - 1);
	}

}
