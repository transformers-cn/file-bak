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
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import jp.co.smfl.base.exception.ITODataNotExistException;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.KanaSearchUtil;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.StringCheck;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A026Dto01;
import jp.co.smfl.second.dto.C002Dto;
import jp.co.smfl.second.dto.EOTGridKeiyakuListDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.mapper.C002Mapper;
import jp.co.smfl.second.service.A006Service;
import jp.co.smfl.second.service.A026Service;
import jp.co.smfl.second.service.A031Service;
import jp.co.smfl.second.service.C002Service;
import jp.co.smfl.second.service.C003Service;
import jp.co.smfl.second.service.EOTGridListService;
import jp.co.smfl.second.service.SecondService;

/**
 * 概要： C002ServiceImpl.java (社員ログインサービス実装)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
@Service
public class C002ServiceImpl extends BaseBusinessServiceImpl implements C002Service {
	
	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private C002Mapper c002Mapper;
	@Autowired
	private A026Service a026Service;
	@Autowired
	private SystemInfoService systemInfoService;
	@Autowired
	private EOTGridListService eotGridListService;
	@Autowired
	private C003Service c003Service;
	@Autowired
	private A006Service a006Service;
	@Autowired 
	private A031Service a031Service;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	@Autowired
	private SecondService secondService;
	@Autowired
	private SecondBizMonitor secondBizMonitor;

	/**
	 * <p>ストアマスタの情報を取得する</p>
	 * 
	 * @param C002Dto c002Dto
	 * INパラメーター:
	 * ANKSTRCD				ストアコード
	 * OUT:
	 * KNJSTRNAM			ストア名(カナ)
	 * KNJSTRNAMN			ストア名(漢字)
	 * ANKHIKIUKE			引受書有無
	 * ANKTKSYMD			取消日
	 * ANKHOKOKBN			法人呼称区分
	 * ANKHOKOZGKBN			法人呼称前後区分
	 */
	public List<C002Dto> getC002DTOList(C002Dto c002Dto) {
		return c002Mapper.getQueryListC002(c002Dto);
	}
	
	/**
	 * <p>ストアマスタの情報を検索する</p>
	 * 
	 * @param C002Dto c002Dto
	 * INパラメーター:
	 * ANKHONTENCD			本店コード
	 * KNJKENSTRNAM			ストア名（カナ）
	 * ANKKENTELNO			電話番号
	 * OUT:
	 * ANKSTRCD				ストアコード
	 * KNJSTRNAMN			ストア名(漢字)
	 */
	public List<C002Dto> getSearchList(C002Dto c002Dto) {
		if (StringUtil.isNotBlank(c002Dto.getKnjStrnam())) {
			logger.debug("サプライヤカナ名　変換前=" + c002Dto.getKnjStrnam());
			c002Dto.setKnjStrnam(KanaSearchUtil.koguchikanahenkan(c002Dto.getKnjStrnam()));
			logger.debug("サプライヤカナ名　変換後=" + c002Dto.getKnjStrnam());
		}
		// 開発用ログを出力
		if (logger.isDebugEnabled()) {
			logger.debug(c002Dto.toString());
		}
		int intMaxItems = Integer.valueOf(c002Dto.getMaxItems());
		List<C002Dto> rsList = c002Mapper.getSearchListC002(c002Dto, 0, intMaxItems);
		// 検索対象ﾃﾞｰﾀが存在しない場合は、"ERR008"のメッセージを表示する
		if (rsList.size() == 0) {
			addBusinessMessage(MessageConstant.ERR008);
		}

		return rsList;
	}
	
	/**
	 * <p>検索条件の入力チェック関数</p>
	 * 
	 * @param C002Dto c002Dto
	 * @return String
	 */
	public String checkInput(C002Dto c002Dto) {
		String flag = "0";
		if (!StringUtil.isEmpty(c002Dto.getAnkSplgrpCd()) && (c002Dto.getAnkSplgrpCd().getBytes().length != SystemConstant.MAX_GROUPCD || !StringCheck.isANKAlphaNumCheck(c002Dto.getAnkSplgrpCd()))) {
		    addBusinessMessage(MessageConstant.ERR533,SystemConstant.Error_GROUPCD);
		    flag = "1";
		}
		if (!StringUtil.isEmpty(c002Dto.getAnkHontencd()) && ((c002Dto.getAnkHontencd().getBytes().length != 6 && c002Dto.getAnkHontencd().getBytes().length != 9) || !StringCheck.isANKAlphaNumCheck(c002Dto.getAnkHontencd()))) {
		    addBusinessMessage(MessageConstant.ERR511, SystemConstant.Error_HONTENCD);
		    flag = "1";
		}
		if (!StringUtil.isEmpty(c002Dto.getAnkSplgrpNm()) && !StringCheck.isANKCheck2(c002Dto.getAnkSplgrpNm())) {
			addBusinessMessage(MessageConstant.ERR534, SystemConstant.Error_GROUPNM);
			flag = "1";
		}
		if (!StringUtil.isEmpty(c002Dto.getKnjStrnam()) && !StringCheck.isZenkanaCheck(c002Dto.getKnjStrnam())) {
			addBusinessMessage(MessageConstant.ERR518, SystemConstant.Error_SUPPLIERNAME);
			flag = "1";
		}
		return flag;
	}
	
	/**
	 * <p>SAM用ストアマスタの情報を検索する</p>
	 */
	public List<C002Dto> getSearchListStoreForSAM(C002Dto c002Dto) {
		int intMaxItems = Integer.valueOf(c002Dto.getMaxItems());
		return c002Mapper.getSearchListStoreForSAM(c002Dto, 0, intMaxItems);
	}
	
	/**
	 * ストアコード入力
	 * 
	 * @return
	 */
	public LoginResponseInfo c002InputStore(LoginResponseDto loginResponseDto, String mode, String ankSplHonhanCd, String ankSplBuegyCd, HttpServletRequest request) throws Exception {
		
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		
		List<BusinessMessage> businessErrors = new ArrayList<>();
		
		C002Dto c002Dto = new C002Dto();
		// ｽﾄｱ検索画面に遷移する	
		if ("SEL".equals(mode)) {
			// セッションに遷移先(ストア検索画面)を保存する
			loginResponseDto.setC002ForwardTo("C004");
			return new LoginResponseInfo("sel",null,loginResponseDto);
		}
		// サービス開始
		// ITO案件管理画面→SECONDの契約書出力画面遷移
		else if ("BEGIN".equals(mode) || "ITOclick".equals(mode)) {
			// サプライヤ本社コード
			c002Dto.setAnkSplHonhanCd(ankSplHonhanCd);
			loginResponseDto.setAnkSplhonhancd(ankSplHonhanCd);
			// サプライヤ営業所コード
			c002Dto.setAnkSplBuegyCd(ankSplBuegyCd);
			loginResponseDto.setAnkSplbuegycd(ankSplBuegyCd);
	
			// マスタに登録されている担当者情報を取得する
			List<C002Dto> c002DTOList = getC002DTOList(c002Dto);
	
			// 検索条件と一致なデータがある場合
			if ((c002DTOList != null) && (c002DTOList.size() > 0)) {
				c002Dto = c002DTOList.get(0);
				// SJ以外、利用不可
				if (StringUtil.isNotBlank(c002Dto.getAnkSplBuegyCd()) && !c002Dto.getAnkSplBuegyCd().startsWith("SJ")) {
					// C002ストアコード入力画面を遷移する
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",MessageConstant.ERR149,
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR149)));
					// C002画面へ遷移 TODO
					return new LoginResponseInfo("failure",businessErrors,loginResponseDto);
				} 
				
				// サプライヤコード入力 Start
				// サプライヤグループコード
				if(StringUtil.isNotBlank(c002Dto.getAnkSplgrpCd())){
					// サプライヤグループコード
					c002Dto.setAnkSplgrpCd(c002Dto.getAnkSplgrpCd());
				} else {
					// サプライヤグループコード
					c002Dto.setAnkSplgrpCd(StringUtil.EMPTY);
				}
				// サプライヤグループ名
				if(StringUtil.isNotBlank(c002Dto.getAnkSplgrpNm())){
					// サプライヤグループ名
					c002Dto.setAnkSplgrpNm(c002Dto.getAnkSplgrpNm());
				} else {
					// サプライヤグループ名
					c002Dto.setAnkSplgrpNm(StringUtil.EMPTY);
				}
				
				// ITO案件管理画面.サプライヤ本社コード≠空かつ、ITO案件管理画面.サプライヤ営業所コード≠空の場合
				if (StringUtil.isNotBlank(loginResponseDto.getItoSplHonhanCd()) && StringUtil.isNotBlank(loginResponseDto.getItoSplBuegyCd())) {
					// サプライヤ本社コード（C003選択時）
					loginResponseDto.setAnkSplhonhancd(loginResponseDto.getItoSplHonhanCd());
					// サプライヤ本社コード（ログイン時）
					loginResponseDto.setUserAnksplhonhancd(loginResponseDto.getItoSplHonhanCd());
					// サプライヤ営業所コード （C003選択時）
					loginResponseDto.setAnkSplbuegycd(loginResponseDto.getItoSplBuegyCd());
					// サプライヤ営業所コード （ログイン時）
					loginResponseDto.setUserAnksplbuegycd(loginResponseDto.getItoSplBuegyCd());
					// サプライヤコード（C003選択時）
					loginResponseDto.setAnkSplcd(loginResponseDto.getItoSplHonhanCd() + loginResponseDto.getItoSplBuegyCd());
					// サプライヤコード（ログイン時）
					loginResponseDto.setUserAnksplcd(loginResponseDto.getItoSplHonhanCd() + loginResponseDto.getItoSplBuegyCd());
					// 様式フラグ
					loginResponseDto.setYoshikiFlg(checkYoshiki(loginResponseDto.getItoSplHonhanCd(), loginResponseDto.getItoSplBuegyCd()));
					//電子契約書利用区分
					//社内場合、電子契約書は使えます（サプライヤの電子契約書利用区分は判断しません）。
					loginResponseDto.setDigitalContractFlag("01");
				}
				// 取得.サプライヤ本社コード≠空かつ、取得.サプライヤ営業所コード≠空の場合
				else if 
					(StringUtil.isNotBlank(c002Dto.getAnkSplHonhanCd()) && StringUtil.isNotBlank(c002Dto.getAnkSplBuegyCd())) {
						// サプライヤ本社コード（C003選択時）
						loginResponseDto.setAnkSplhonhancd(c002Dto.getAnkSplHonhanCd());
						// サプライヤ本社コード（ログイン時）
						loginResponseDto.setUserAnksplhonhancd(c002Dto.getAnkSplHonhanCd());
						// サプライヤ営業所コード （C003選択時）
						loginResponseDto.setAnkSplbuegycd(c002Dto.getAnkSplBuegyCd());
						// サプライヤ営業所コード （ログイン時）
						loginResponseDto.setUserAnksplbuegycd(c002Dto.getAnkSplBuegyCd());
						// サプライヤコード（C003選択時）
						loginResponseDto.setAnkSplcd(c002Dto.getAnkSplHonhanCd() + c002Dto.getAnkSplBuegyCd());
						// サプライヤコード（ログイン時）
						loginResponseDto.setUserAnksplcd(c002Dto.getAnkSplHonhanCd() + c002Dto.getAnkSplBuegyCd());
						// 様式フラグ
						loginResponseDto.setYoshikiFlg(checkYoshiki(c002Dto.getAnkSplHonhanCd(), c002Dto.getAnkSplBuegyCd()));
						// 電子契約書利用区分
						// 社内場合、電子契約書は使えます（サプライヤの電子契約書利用区分は判断しません）。
						loginResponseDto.setDigitalContractFlag("01");
						
						List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");
						// ITOシステムにのセコムサプライヤ場合：電子注文利用可
						if (secomSplcdList.contains((c002Dto.getAnkSplHonhanCd()))) {
							loginResponseDto.setDigitalOrderFlag("01");
						} else {
							loginResponseDto.setDigitalOrderFlag(c002Dto.getDigitalOrderFlag());
						}
					}
					// 上記以外の場合
					else {
						// サプライヤ本社コード（C003選択時）
						loginResponseDto.setAnkSplhonhancd(StringUtil.EMPTY);
						// サプライヤ本社コード（ログイン時）
						loginResponseDto.setUserAnksplhonhancd(StringUtil.EMPTY);
						// サプライヤ営業所コード （C003選択時）
						loginResponseDto.setAnkSplbuegycd(StringUtil.EMPTY);
						// サプライヤ営業所コード （ログイン時）
						loginResponseDto.setUserAnksplbuegycd(StringUtil.EMPTY);
						// サプライヤコード（C003選択時）
						loginResponseDto.setAnkSplcd(StringUtil.EMPTY);
						// サプライヤコード（ログイン時）
						loginResponseDto.setUserAnksplcd(StringUtil.EMPTY);
					}
				
				
				// ダイキングループコード設定
				CTSDto[] tmpCtsVos = systemInfoService.getALLElements("DKG01");
				if (tmpCtsVos != null && tmpCtsVos.length > 1) {
					loginResponseDto.setConstDaikinGroupcd(tmpCtsVos[1].getElementID());
				} else {
					loginResponseDto.setConstDaikinGroupcd("");
				}
				
				// 付属情報ダイキングループコード設定
				CTSDto[] fuzokuCtsVos = systemInfoService.getALLElements("DKG02");
				if (fuzokuCtsVos != null && fuzokuCtsVos.length > 1) {
					loginResponseDto.setConstDaikinFuzokuGroupcd(fuzokuCtsVos[1].getElementID());
				} else {
					loginResponseDto.setConstDaikinFuzokuGroupcd("-1");
				}
				
				// サプライヤグループコード（ログイン時）
				if (StringUtil.isNotBlank(c002Dto.getAnkSplgrpCd())) {
					// サプライヤグループコード（C003選択時）
					loginResponseDto.setAnkSplgrpcd(c002Dto.getAnkSplgrpCd());
					// サプライヤグループコード（ログイン時）
					loginResponseDto.setUserAnksplgrpcd(c002Dto.getAnkSplgrpCd());
				} else {
					// サプライヤグループコード（C003選択時）
					loginResponseDto.setAnkSplgrpcd(StringUtil.EMPTY);
					// サプライヤグループコード（ログイン時）
					loginResponseDto.setUserAnksplgrpcd(StringUtil.EMPTY);
				}
				
				if (StringUtil.isNotBlank(c002Dto.getAnkSplgrpNm())) {
					// サプライヤグループ名（C003選択時）
					loginResponseDto.setAnkSplgrpnm(c002Dto.getAnkSplgrpNm());
					// サプライヤグループ名（ログイン時）
					loginResponseDto.setUserAnksplgrpnm(c002Dto.getAnkSplgrpNm());
				} else {
					// サプライヤグループ名（C003選択時）
					loginResponseDto.setAnkSplgrpnm(StringUtil.EMPTY);
					// サプライヤグループ名（ログイン時）
					loginResponseDto.setUserAnksplgrpnm(StringUtil.EMPTY);
				}
				
				// サプライヤ漢字名
				if (StringUtil.isNotBlank(c002Dto.getKnjStrnamN())) {
					// サプライヤ漢字名 （C003選択時）
					loginResponseDto.setKnjstrnamn(c002Dto.getKnjStrnamN());
					// サプライヤ漢字名 （ログイン時）
					loginResponseDto.setUserKnjstrnamn(c002Dto.getKnjStrnamN());
				} else {
					// サプライヤ漢字名 （C003選択時）
					loginResponseDto.setKnjstrnamn(StringUtil.EMPTY);
					// サプライヤ漢字名 （ログイン時）
					loginResponseDto.setUserKnjstrnamn(StringUtil.EMPTY);
				}
				
				// 本店フラグ
				if (StringUtil.isNotBlank(c002Dto.getAnkMstrFlg())) {
					// 本店フラグ
					loginResponseDto.setAnkMstrflg(c002Dto.getAnkMstrFlg());
				} else {
					// 本店フラグ
					loginResponseDto.setAnkMstrflg(StringUtil.EMPTY);
				}
				
				// 本店コード
				loginResponseDto.setAnkhontencd(c002Dto.getAnkHontencd());
				
				// Second 利用区分
				if (c002Dto.getAnkSecondRkbn() == null) {
					c002Dto.setAnkSecondRkbn("");
				}
				loginResponseDto.setSecondrkbn(c002Dto.getAnkSecondRkbn());
				// SECOND+フラグ
				loginResponseDto.setAnkAcars(c002Dto.getAnkacars());
				
				// 取引区分”９”の場合
				if ("9".equals(c002Dto.getAnkHikiuke())) {
					// 電話申込利用不可
					loginResponseDto.setCanUseTELMousikomi("0");
					// 申込照会利用不可
					loginResponseDto.setCanUseMousikomi("0");
					// 取引区分が上記以外の場合
				} else {
					// 電話申込利用区分=1
					if ("1".equals(c002Dto.getAnkTelRkbn())) {
						// 電話申込利用可能
						loginResponseDto.setCanUseTELMousikomi("1");
						// 営業支援のDashBoard表示
						loginResponseDto.setDashboardOutputFlag("2");
					} else {
						// 電話申込利用不可
						loginResponseDto.setCanUseTELMousikomi("0");
					}
					// 申込照会利用可
					loginResponseDto.setCanUseMousikomi("1");
				}
	
				// GUP form display flag
				String rkbn = c002Dto.getAnkSecondRkbn() == null ? "" : c002Dto.getAnkSecondRkbn().trim();
				logger.info(secondBizMonitor.loadSecondBizAppInfo(loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"------GUP dispplay-------"));
				logger.info(secondBizMonitor.loadSecondBizAppInfo(loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"本社 code: " + c002Dto.getAnkSplHonhanCd()));
				logger.info(secondBizMonitor.loadSecondBizAppInfo(loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"営業所 code: " + c002Dto.getAnkSplBuegyCd()));
				logger.info(secondBizMonitor.loadSecondBizAppInfo(loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"store GUP FLAG: " + c002Dto.getGupStoreFlg()));
				logger.info(secondBizMonitor.loadSecondBizAppInfo(loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"second KBN IN 3-6: " + rkbn));
				// 満了予定契約を取得
				if ("1".equals(c002Dto.getGupStoreFlg())) {
					List<EOTGridKeiyakuListDto> eotGridList = eotGridListService.getEotGridList(c002Dto.getAnkSplHonhanCd(),
							c002Dto.getAnkSplBuegyCd(), "GUP");
					logger.info(secondBizMonitor.loadSecondBizAppInfo(loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"data count: " + (eotGridList == null ? 0 : eotGridList.size())));
	
					if ((SystemConstant.ANKSECONDRKBN_2.equals(rkbn) || SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
							|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn) || SystemConstant.ANKSECONDRKBN_5.equals(rkbn)
							|| SystemConstant.ANKSECONDRKBN_6.equals(rkbn))
							&& (eotGridList != null && eotGridList.size() > 0)) {
						loginResponseDto.setGupData(eotGridList);
						loginResponseDto.setGupDisplayFlg("1");
						loginResponseDto.setManryoLinkDisplayFlg("1");
					} else {
						loginResponseDto.setGupData(null);
						loginResponseDto.setGupDisplayFlg("0");
						loginResponseDto.setManryoLinkDisplayFlg("0");
					}
				} else {
					loginResponseDto.setGupData(null);
					loginResponseDto.setGupDisplayFlg("0");
					loginResponseDto.setManryoLinkDisplayFlg("0");
				}
				
				secondBizMonitor.loadSecondBizAccessInfo(ipAddress,loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null,"C002", "ストアコード入力", "サービス開始");
				
				loginResponseDto.setAnkOrderFlag(c002Dto.getAnkOrderFlag());
				
				// FX本社を判断
				boolean isHonsyaFx = c003Service.isHonsyaFx(c002Dto.getAnkSplHonhanCd());
				// 上記で取得した件数が0件以外の場合
				if (isHonsyaFx) {
					// A035画面へ遷移
					return new LoginResponseInfo("A035",null,loginResponseDto);
				}
				if ("ITOclick".equals(mode)) {
					// A031Action A031Service TODO
					// A032画面へ遷移
					LoginResponseInfo a031LoginResponseInfo = a031Service.a031getData(ankSplHonhanCd, ankSplBuegyCd, rkbn);
					return new LoginResponseInfo(a031LoginResponseInfo.getNextPage(),null,loginResponseDto);
//					return a031Service.a031getData(splHonhanCd, splBuegyCd, rkbn);
				} else {
					// C002.jsp サービス開始　➡ C003Action C003Service TODO
					secondBizMonitor.loadSecondBizAccessInfo(ipAddress,loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(), null,"TopPageStore", "サービス開始", "ホーム画面に遷移");
					// TopPageStore画面へ遷移
					return new LoginResponseInfo("TopPageStore",null,loginResponseDto);
				}
			} else {
				if ("ITOclick".equals(mode)) {
					// エラーメッセージを確認待ち TODO
					// GlobalError共通エラー画面
					throw new ITODataNotExistException("");
				} else {
					// 結果リストをnullに設定する
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",MessageConstant.ERR026,
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR026)));
					// C002画面へ遷移
					return new LoginResponseInfo("failure",businessErrors,loginResponseDto);
				}
			} // 初期画面に戻る
		} else if ("BACK".equals(mode)) {
			logger.debug(secondBizMonitor.loadSecondBizAppInfo(loggerUserInfo == null ? null : loggerUserInfo.accountId(),null,loggerUserInfo == null ? null : loggerUserInfo.id(),"サプライヤコード入力ボタン押下　＞＞＞" + loginResponseDto.getAnkAccountId()));
			// サプライヤ本社コード設定		
			c002Dto.setAnkSplHonhanCd(loginResponseDto.getSelHonhenCode());
			// 営業所コード設定		
			c002Dto.setAnkSplBuegyCd(loginResponseDto.getSelBuegyCode());
			
			// 本店ｺｰﾄﾞ
			loginResponseDto.setAnkhontencd(null);
			// Second利用区分
			loginResponseDto.setSecondrkbn(null);
			// 電話申込利用可能フラグ
			loginResponseDto.setCanUseTELMousikomi(null);
			// 選択されたサプライヤ本社コード
			loginResponseDto.setSelHonhenCode(null);
			// 選択されたサプライヤ営業所コード
			loginResponseDto.setSelBuegyCode(null);
			// 遷移先(ストア検索画面)
			loginResponseDto.setC002ForwardTo(null);
			// サプライヤ本社コード（C003選択時）
			loginResponseDto.setAnkSplhonhancd(null);
			// サプライヤ本社コード（ログイン時）
			loginResponseDto.setUserAnksplhonhancd(null);
			// サプライヤ営業所コード （C003選択時）
			loginResponseDto.setAnkSplbuegycd(null);
			// サプライヤ営業所コード （ログイン時）
			loginResponseDto.setUserAnksplbuegycd(null);
			// サプライヤコード（C003選択時）
			loginResponseDto.setAnkSplcd(null);
			// サプライヤコード（ログイン時）
			loginResponseDto.setUserAnksplcd(null);
			// サプライヤグループコード（C003選択時）
			loginResponseDto.setAnkSplgrpcd(null);
			// サプライヤグループコード（ログイン時）
			loginResponseDto.setUserAnksplgrpcd(null);
			// サプライヤグループ名（C003選択時）
			loginResponseDto.setAnkSplgrpnm(null);
			// サプライヤグループ名（ログイン時）
			loginResponseDto.setUserAnksplgrpnm(null);
			// サプライヤ漢字名 （C003選択時）
			loginResponseDto.setKnjstrnamn(null);
			// サプライヤ漢字名 （ログイン時）
			loginResponseDto.setUserKnjstrnamn(null);
			// 本店フラグ
			loginResponseDto.setAnkMstrflg(null);
			// 様式フラグ
			loginResponseDto.setYoshikiFlg(null);
			
			return new LoginResponseInfo("back",null,loginResponseDto);
		}
		// CSVダウンロードホーム画面へ遷移する。
		else if("DL".equals(mode)){
			return new LoginResponseInfo("dl",null,loginResponseDto);
		}
		
		return new LoginResponseInfo("C002",null,loginResponseDto);
	}
	
	/**
	 * 様式フラグを設定する
	 * @param ankSplhonhanCd サプライヤ本社コード
	 * @param ankSplbuegyCd サプライヤ営業所コード
	 * @return 様式フラグ
	 */
	private String checkYoshiki(String ankSplhonhanCd, String ankSplbuegyCd){
		String yoshinoFlag = StringUtil.EMPTY;
		A026Dto01 a026Dto01 = new A026Dto01();
		a026Dto01.setAnkSplhonhanCd(ankSplhonhanCd);
		a026Dto01.setAnkSplbuegyCd(ankSplbuegyCd);
		a026Dto01 = a026Service.checkRadio(a026Dto01);
		if(StringUtil.isNotBlank(a026Dto01.getYouSikiLeaseFlag())) {
			yoshinoFlag += a026Dto01.getYouSikiLeaseFlag();
		}
		if(StringUtil.isNotBlank(a026Dto01.getYouSikiDepayFlag())) {
			yoshinoFlag += a026Dto01.getYouSikiDepayFlag();
		}
		if(StringUtil.isNotBlank(a026Dto01.getYouSikiSpotFlag())) {
			yoshinoFlag += a026Dto01.getYouSikiSpotFlag();
		}
		if(StringUtil.isNotBlank(a026Dto01.getYouSikiAllFlag())) {
			yoshinoFlag += a026Dto01.getYouSikiAllFlag();
		}
		return yoshinoFlag;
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
