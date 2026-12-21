package jp.co.smfl.second.service.impl;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.util.PwdUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A002Dto;
import jp.co.smfl.second.dto.EOTGridKeiyakuListDto;
import jp.co.smfl.second.dto.GuideInfoDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.A001Service;
import jp.co.smfl.second.service.A002Service;
import jp.co.smfl.second.service.A006Service;
import jp.co.smfl.second.service.EOTGridListService;
import jp.co.smfl.second.service.SecondService;

@Service
public class A001ServiceImpl implements A001Service {
	protected final Log logger = LogFactory.getLog(getClass());
	@Autowired
	private A002Service sedA002Service;
	@Autowired
	private SecondService secondService;
	@Autowired
	private A006Service a006Service;
	@Autowired
	private EOTGridListService eotGridListService;
	@Autowired
	private SystemInfoService systemInfoService;

	public LoginResponseInfo createLoginResponseDto(
			String username, 
			String encryptedPwd, 
			HttpServletRequest request) throws Exception {
		A002Dto sedA002VO = new A002Dto();
		sedA002VO.setAnkEmail(username);
		String count = "0";
		count = sedA002Service.getAccountCountByMail(sedA002VO);
		List<A002Dto> accountList = sedA002Service.getAccountListByEmail(sedA002VO);
		
		if(username.contains("@")){
			A002Dto a002VO = null;
			if(Integer.parseInt(count) == 1){
				A002Dto userA002VO = (A002Dto) accountList.get(0);
				sedA002VO.setAnkAccountId(userA002VO.getAnkAccountId());
				sedA002VO.setAnksplhonhancd(userA002VO.getAnksplhonhancd());
				sedA002VO.setAnksplbuegycd(userA002VO.getAnksplbuegycd());
				
			} else if(Integer.parseInt(count) > 1){	
				List<A002Dto> accountListEmail = new ArrayList<A002Dto>();
				for (Object  ojb : accountList) {
					a002VO = (A002Dto) ojb;
					if (a002VO.getAnkUserPwd() == null)
						continue;
					//String uiPwd = "";
					//if (StringUtil.equals(a002VO.getAnkPwdFlg(), "1")) {
					//	uiPwd = PwdUtil.ConvertToHash(a002VO.getAnkUserId(), username, SystemConstant.ALG_SHA256).trim();
					//} else {
					//	uiPwd = PwdUtil.ConvertToHash(a002VO.getAnkAccountId(), username, SystemConstant.ALG_SHA256).trim();
					//}
					if (encryptedPwd != null && encryptedPwd.compareTo(a002VO.getAnkUserPwd()) == 0) {
						sedA002VO.setAnkAccountId(a002VO.getAnkAccountId());
						sedA002VO.setAnksplhonhancd(a002VO.getAnksplhonhancd());
						sedA002VO.setAnksplbuegycd(a002VO.getAnksplbuegycd());
						accountListEmail.add(a002VO);
					}
				}
				if (accountListEmail.size() == 1){
					A002Dto userA002VO = (A002Dto) accountListEmail.get(0);
					sedA002VO.setAnkAccountId(userA002VO.getAnkAccountId());
					sedA002VO.setAnksplhonhancd(userA002VO.getAnksplhonhancd());
					sedA002VO.setAnksplbuegycd(userA002VO.getAnksplbuegycd());
				} else {
					if("1".equals(request.getSession().getAttribute("loginFromA022"))){
						A002Dto voNewAcc = new A002Dto();
						voNewAcc.setAnkAccountId((String)request.getAttribute("newAnkAccountId"));
						voNewAcc = sedA002Service.getUserInfo(voNewAcc);
						sedA002VO.setAnkAccountId(voNewAcc.getAnkAccountId());
						sedA002VO.setAnksplhonhancd(voNewAcc.getAnksplhonhancd());
						sedA002VO.setAnksplbuegycd(voNewAcc.getAnksplbuegycd());
					}
				}
			}
		} else if (!StringUtil.isEmpty(request.getParameter("ankAccountId"))
				&& StringUtil.equals("1", request.getParameter("accSelect"))) {
			A002Dto tmpVo = new A002Dto();
			tmpVo.setAnkAccountId(request.getParameter("ankAccountId"));
			tmpVo = sedA002Service.getUserInfo(tmpVo);
			sedA002VO.setAnkAccountId(tmpVo.getAnkAccountId());
			sedA002VO.setAnksplhonhancd(tmpVo.getAnksplhonhancd());
			sedA002VO.setAnksplbuegycd(tmpVo.getAnksplbuegycd());
		} else {
			A002Dto tmpVo = new A002Dto();
			tmpVo.setAnkUserId(username);
			tmpVo = sedA002Service.getSearchA002VO(tmpVo);
			if (tmpVo != null) {
				sedA002VO.setAnkAccountId(tmpVo.getAnkAccountId());
				sedA002VO.setAnksplhonhancd(tmpVo.getAnksplhonhancd());
				sedA002VO.setAnksplbuegycd(tmpVo.getAnksplbuegycd());
			}
		}
		A002Dto sedA002StoreVO = new A002Dto();
		sedA002StoreVO.setAnksplhonhancd(sedA002VO.getAnksplhonhancd());
		sedA002StoreVO.setAnksplbuegycd(sedA002VO.getAnksplbuegycd());
		sedA002StoreVO = sedA002Service.getSearchStoreA002VO(sedA002StoreVO);
		
		if (sedA002VO.getAnkStatusSecondStarted() == null) {
			sedA002VO.setAnkStatusSecondStarted("");
		}
		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			sedA002StoreVO.setAnkSecondRkbn("");
		}
		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			sedA002StoreVO.setAnkSecondRkbn("");
		}
		if (sedA002StoreVO.getAnkHikiuke() == null) {
			sedA002StoreVO.setAnkHikiuke("");
		}
		
		A002Dto a002Vo = new A002Dto();
		String accountId000 = sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd() + SystemConstant.THREE_ZERO;
		a002Vo.setAnkAccountId(accountId000);
		a002Vo = sedA002Service.getSearchA002VO(a002Vo);
		
		if ("1".equals(a002Vo.getAnkStatusSecondStarted())) {
			// ・取引区分”９”の場合
			if ("9".equals(sedA002StoreVO.getAnkHikiuke())) {
				// 取消理由判断を行う
				a002Vo = sedA002Service.getHikiukeA002VO(a002Vo,sedA002StoreVO);					
				// ・取引理由コードにSECODN項目が”○”の場合、照会のみ可能
				if ("1".equals(a002Vo.getAnkFlg0())) {
					// SECOND利用区分　”１”　・・・・　SECONDの利用は可　（WEB申込み、申込内容一覧照会のリンクなし　利用不可）
					if ("1".equals(sedA002StoreVO.getAnkSecondRkbn())) {
						sedA002VO.setAnkCanUseWebmousikom("0");
						sedA002VO.setAnkCanUseMousikomisy("0");
					// SECOND利用区分　”２”又は”３”、４、５、６　・・・・　SECONDの利用は可　（WEB申込みのリンク、申込内容一覧照会なし　利用不可）
					} else if (SystemConstant.ANKSECONDRKBN_2.equals(sedA002StoreVO.getAnkSecondRkbn()) 
							|| SystemConstant.ANKSECONDRKBN_3.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
						sedA002VO.setAnkCanUseWebmousikom("0");
						sedA002VO.setAnkCanUseMousikomisy("0");
					}
				}					
			// ・取引区分”９”以外の場合	
			} else {
				// ・取消日がブランクの場合
				if (StringUtil.isEmpty(sedA002StoreVO.getAnkTksymd())) {
					// SECOND利用区分　”１”　・・・・　SECONDの利用は可　（WEB申込みのリンクなし）	
					if ("1".equals(sedA002StoreVO.getAnkSecondRkbn())) {
						sedA002VO.setAnkCanUseWebmousikom("0");
					// SECOND利用区分　”２”又は”３”、４、５、６　・・・・　SECONDの利用は可　（WEB申込みのリンクあり）　WEB申込み可
					} else if (SystemConstant.ANKSECONDRKBN_2.equals(sedA002StoreVO.getAnkSecondRkbn()) 
							|| SystemConstant.ANKSECONDRKBN_3.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
						if ("0".equals(sedA002VO.getAnkCanUseWebmousikom())) {
							sedA002VO.setAnkCanUseWebmousikom("2");
						} else {
							sedA002VO.setAnkCanUseWebmousikom(sedA002VO.getAnkCanUseWebmousikom());
						}
						//営業支援のDashBoard表示用設定
						if ("3".equals(sedA002StoreVO.getAnkSecondRkbn()) || SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())) {
							//満了のみ
							sedA002VO.setDashboardOutputFlag("1");
						} else if (SystemConstant.ANKSECONDRKBN_2.equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
							sedA002VO.setDashboardOutputFlag("2");
						}
					} 
				}
			}
		}

		LoginResponseDto loginResponseDto = new LoginResponseDto();
		loginResponseDto.setAccList(accountList);
		this.setLoginResponseDto(sedA002VO, sedA002StoreVO, loginResponseDto);
		this.addLoginResponseDto(sedA002VO, loginResponseDto);
		
		LoginResponseInfo result = new LoginResponseInfo();
		result.setNextPage(accountId000);
		result.setBusinessMessages(null);
		result.setLoginResponseDto(loginResponseDto);
		return result;
	}
		
	/**
	 * メニュー　サービス
	 */
	private void setLoginResponseDto(
			A002Dto sedA002VO, 
			A002Dto sedA002StoreVO,
			LoginResponseDto loginResponseDto) {
		
		//電子契約書利用区分
		//request.getSession().setAttribute("DIGITALCONTRACTFLAG", sedA002StoreVO.getDigitalContractFlag());
		loginResponseDto.setDigitalContractFlag(sedA002StoreVO.getDigitalContractFlag());
		//電子注文書利用区分
		//A006Service a006Service = (A006Service)getService("A006_SERVICE", request);
		List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");
		//itoシステムにのセコムサプライヤ場合：電子注文利用可
		if (secomSplcdList.contains((sedA002StoreVO.getAnksplhonhancd()))) {
			//request.getSession().setAttribute("DIGITALORDERFLAG", "01");
			loginResponseDto.setDigitalOrderFlag("01");
		}else {
			//request.getSession().setAttribute("DIGITALORDERFLAG", sedA002StoreVO.getDigitalOrderFlag());
			loginResponseDto.setDigitalOrderFlag(sedA002StoreVO.getDigitalOrderFlag());
		}
		//request.getSession().setAttribute("userId", userId);
		loginResponseDto.setUserId(sedA002VO.getAnkUserId());
		
		// ユーザ名
		if (sedA002VO.getKnjUserName() == null) {
			sedA002VO.setKnjUserName("");
		}
		//request.getSession().setAttribute("UserName", StringUtil.trimAll(sedA002VO.getKnjUserName()));
		loginResponseDto.setUserName(StringUtil.trimAll(sedA002VO.getKnjUserName()));
		// ストアコード
		if (sedA002VO.getAnkStrCd() == null) {
			sedA002VO.setAnkStrCd("");
		}
		//request.getSession().setAttribute("StoreCode", sedA002StoreVO.getAnkStrCd());
		loginResponseDto.setStoreCode(sedA002StoreVO.getAnkStrCd());
		
		//ユーザ ストアコード
		//request.getSession().setAttribute("userStoreCode", sedA002StoreVO.getAnkStrCd());
		loginResponseDto.setUserStoreCode(sedA002StoreVO.getAnkStrCd());
		
		// ストア名称
		//request.getSession().setAttribute("StoreName", sedA002StoreVO.getKnjStrNamN());
		loginResponseDto.setStoreName(sedA002StoreVO.getKnjStrNamN());
		
		// メールアドレス
		if (sedA002VO.getAnkEmail() == null) {
			sedA002VO.setAnkEmail("");
		}		
		//request.getSession().setAttribute("UserEmail", sedA002VO.getAnkEmail());
		loginResponseDto.setUserEmail(sedA002VO.getAnkEmail());
		// メールアドレス２
		if (sedA002VO.getAnkEmailExtrA() == null) {
			sedA002VO.setAnkEmailExtrA("");
		}
		//request.getSession().setAttribute("UserEmail2", sedA002VO.getAnkEmailExtrA());
		loginResponseDto.setUserEmail2(sedA002VO.getAnkEmailExtrA());
		
		// ストア利用区分
		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			sedA002StoreVO.setAnkSecondRkbn("");
		}
		//request.getSession().setAttribute("SecondRKbn", sedA002StoreVO.getAnkSecondRkbn());
		loginResponseDto.setSecondrkbn(sedA002StoreVO.getAnkSecondRkbn());
		// 支払予定実績照会
		if (sedA002VO.getAnkCanUsePaymentPlan() == null) {
			sedA002VO.setAnkCanUsePaymentPlan("");
		}
		//request.getSession().setAttribute("CanUsePay", sedA002VO.getAnkCanUsePaymentPlan());
		loginResponseDto.setCanUsePay(sedA002VO.getAnkCanUsePaymentPlan());
		// 担当者一括メンテナンス
		if (sedA002VO.getAnkCanUseInchargeModify() == null) {
			sedA002VO.setAnkCanUseInchargeModify("");
		}
		//request.getSession().setAttribute("CanUseMdfy", sedA002VO.getAnkCanUseInchargeModify());
		loginResponseDto.setCanUseMdfy(sedA002VO.getAnkCanUseInchargeModify());
		// 契約内容照会
		if (sedA002VO.getAnkCanUseShiharaisyo() == null) {
			sedA002VO.setAnkCanUseShiharaisyo("");
		}
		//request.getSession().setAttribute("CanUseShiharai", sedA002VO.getAnkCanUseShiharaisyo());
		loginResponseDto.setCanUseShiharai(sedA002VO.getAnkCanUseShiharaisyo());
		// 申込内容一覧照会
		if (sedA002VO.getAnkCanUseMousikomisy() == null) {
			sedA002VO.setAnkCanUseMousikomisy("");
		}
		//request.getSession().setAttribute("CanUseMousikomi", sedA002VO.getAnkCanUseMousikomisy());
		loginResponseDto.setCanUseMousikomi(sedA002VO.getAnkCanUseMousikomisy());
		// ＷＥＢ申込利用
		if (sedA002VO.getAnkCanUseWebmousikom() == null) {
			sedA002VO.setAnkCanUseWebmousikom("");
		}
		//request.getSession().setAttribute("CanUseWebMousikomi", sedA002VO.getAnkCanUseWebmousikom());
		loginResponseDto.setCanUseWebmousikomi(sedA002VO.getAnkCanUseWebmousikom());
		// 起動メニュー制御（SanyoAgent)
		//request.getSession().setAttribute("SanyoAgent", "0");
		loginResponseDto.setSanyoAgent("0");
		// ストアレコード区分 初期情報画面で000ユーザは担当者名編集不可です。
		if (sedA002VO.getAnkStoreFlag() == null) {
			sedA002VO.setAnkStoreFlag("");
		}
		//request.getSession().setAttribute("ankStoreFlag", sedA002VO.getAnkStoreFlag());
		loginResponseDto.setAnkStoreFlag(sedA002VO.getAnkStoreFlag());
		// ストア区分
		if ("1".equals(sedA002VO.getAnkCanUseToriadukai())){
			//request.getSession().setAttribute("canUseToriaduKkai", "1");
			loginResponseDto.setCanUseToriadukkai("1");
		}else{
			//request.getSession().setAttribute("canUseToriaduKkai", "0");
			loginResponseDto.setCanUseToriadukkai("0");
		}
		// 特殊なユーザIDの判断
		//request.getSession().setAttribute("isSpecialUser", "0");
		loginResponseDto.setIsSpecialUser("0");
		// 社員判断		
		//request.getSession().setAttribute("isUser", "0");
		loginResponseDto.setIsUser("0");
		
		// 本店区分
		if (sedA002StoreVO.getAnkHontenCd() == null) {
			sedA002StoreVO.setAnkHontenCd("");
		}
		//本店コード
		if (sedA002StoreVO.getAnkHontenCd() == null || "".equals(sedA002StoreVO.getAnkHontenCd())) {
			//request.getSession().setAttribute("ankHontenCd", sedA002StoreVO.getAnkStrCd());
			loginResponseDto.setAnkhontencd(sedA002StoreVO.getAnkStrCd());
		} else {
			//request.getSession().setAttribute("ankHontenCd", sedA002StoreVO.getAnkHontenCd());
			loginResponseDto.setAnkhontencd(sedA002StoreVO.getAnkHontenCd());
		}
		if (StringUtil.equals(sedA002VO.getAnkmstrflg(), "1") && StringUtil.equals(sedA002VO.getAnkStoreFlag(), "1")) {
			//request.getSession().setAttribute("isHontenAgent", "1");
			loginResponseDto.setIsHontenagent("1");
		} else {
			//request.getSession().setAttribute("isHontenAgent", "0");
			loginResponseDto.setIsHontenagent("0");
		}
		//ログインの場合、データを取得した、CACHEへ保存する
		//SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		secondService.getCacheDataFromDB(
				sedA002StoreVO.getAnksplhonhancd(), 
				sedA002StoreVO.getAnksplbuegycd(), 
				//String.valueOf(request.getSession().getAttribute("userId")));
				sedA002VO.getAnkUserId());
		// 法人格情報を取得した、CACHEへ保存する
		secondService.getCropCacheDataFromDB(
				sedA002StoreVO.getAnksplhonhancd(), 
				sedA002StoreVO.getAnksplbuegycd(), 
				//String.valueOf(request.getSession().getAttribute("userId")));
				sedA002VO.getAnkUserId());
		
		//ログインの場合、AJAXチェック用のtokenを取得する
		// TODO 利用無しとなる
		//String tokenId = AjaxTokenCheck.getTokenId(userId);
		
		//取得したtokenをsessionにセットする
		//request.getSession().setAttribute(SystemConstant.AJAX_TOKEN_ID, tokenId);
		
		//日本GEからの案内情報を取得する
		GuideInfoDto guideInfoVO = secondService.getGuideInfo(
				sedA002StoreVO.getAnksplhonhancd(), 
				sedA002StoreVO.getAnksplbuegycd());
		
		//画面の案内情報をセットする
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_MESSAGE, guideInfoVO.getFormatMessage());
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_PHOTO, guideInfoVO.getPhotoFilePath());
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_HYOUJIFLG, guideInfoVO.getHyujiFlg());
		loginResponseDto.setGuideInfoMessage(guideInfoVO.getFormatMessage());
		loginResponseDto.setGuideInfoPhoto(guideInfoVO.getPhotoFilePath());
		loginResponseDto.setGuideInfoHyoujiflg(guideInfoVO.getHyujiFlg());
		
		//取引区分
		//request.getSession().setAttribute("ankHikiuke", sedA002StoreVO.getAnkHikiuke());
		loginResponseDto.setAnkHikiuke(sedA002StoreVO.getAnkHikiuke());
		//SECONDサービスが稼働状態
		//request.getSession().setAttribute("ankStatusSecondStarted", sedA002VO.getAnkStatusSecondStarted());
		loginResponseDto.setAnkStatussecondstarted(sedA002VO.getAnkStatusSecondStarted());
		//営業支援のDashBoard表示
		//request.getSession().setAttribute("dashboardOutputFlag", sedA002VO.getDashboardOutputFlag());
		loginResponseDto.setDashboardOutputFlag(sedA002VO.getDashboardOutputFlag());
		//SECOND+フラグ
		//request.getSession().setAttribute("ankAcars", sedA002VO.getAnkAcars());
		loginResponseDto.setAnkAcars(sedA002VO.getAnkAcars());
		//ログインフラグ
		String mailPwd = "";
		try {
			// パスワード暗号化区分の通り、暗号化を行う
			// 1：既存暗号化ルール(userid + pwd)
			// 2:新暗号化ルール(accountid + pwd)
			if (StringUtil.equals(sedA002VO.getAnkPwdFlg(), "1")) {
				mailPwd = PwdUtil.ConvertToHash(sedA002VO.getAnkUserId(), sedA002VO.getAnkEmail(), SystemConstant.ALG_SHA256).trim();
			} else {
				mailPwd = PwdUtil.ConvertToHash(sedA002VO.getAnkAccountId(), sedA002VO.getAnkEmail(), SystemConstant.ALG_SHA256).trim();
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		if("1".equals(sedA002VO.getAnkAcars()) && mailPwd.equals(sedA002VO.getAnkUserPwd())){
			//request.getSession().setAttribute("ankUserPwdInitFlg", "1");
			loginResponseDto.setAnkUserPwdInitFlg("1");
		} else {
			//request.getSession().setAttribute("ankUserPwdInitFlg", "0");
			loginResponseDto.setAnkUserPwdInitFlg("0");
		}
		//request.getSession().setAttribute("ankAdminFlg", sedA002VO.getAnkAdminFlg());
		loginResponseDto.setAnkAdminflg(sedA002VO.getAnkAdminFlg());
		// GUP form display flag
		String rkbn = sedA002StoreVO.getAnkSecondRkbn() == null ? ""
				: sedA002StoreVO.getAnkSecondRkbn().trim();
		// 満了予定契約Serviceの宣言
		//EOTGridListService eotGridListService = (EOTGridListService) getService("EOTGRIDLIST_SERVICE", request);
		logger.info("------GUP dispplay-------");
		logger.info("store code: " + sedA002StoreVO.getAnkStrCd());
		logger.info("user id: " + sedA002VO.getAnkUserId());
		logger.info("store GUP FLAG: " + sedA002StoreVO.getGupStoreFlg());
		logger.info("user GUP FLAG: " + sedA002VO.getAnkUserGupFlg());
		logger.info("second KBN IN 3-6: " + rkbn);
		logger.info("user AnkCanUseShiharaisyo FLAG: " + sedA002VO.getAnkCanUseShiharaisyo());
		if ("1".equals(sedA002StoreVO.getGupStoreFlg())) {
			List<EOTGridKeiyakuListDto> eotGridList = eotGridListService.getEotGridList(
					sedA002StoreVO.getAnksplhonhancd(), 
					sedA002StoreVO.getAnksplbuegycd(), 
					"GUP");
			logger.info("data count: " +( eotGridList == null ? 0 : eotGridList.size()));
			if ((SystemConstant.ANKSECONDRKBN_2.equals(rkbn) 
					|| SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
					|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn) 
					|| SystemConstant.ANKSECONDRKBN_5.equals(rkbn)
					|| SystemConstant.ANKSECONDRKBN_6.equals(rkbn)) 
					&& "1".equals(sedA002VO.getAnkCanUseShiharaisyo())
					&& (eotGridList != null && eotGridList.size() > 0)) {
				//request.getSession().setAttribute("ManryoLinkDisplayFlg", "1");
				loginResponseDto.setManryoLinkDisplayFlg("1");
				if ("1".equals(sedA002VO.getAnkUserGupFlg())) {
					//request.getSession().setAttribute("GUPData", eotGridList);
					//request.getSession().setAttribute("gupDisplayFlg", "1");
					loginResponseDto.setGupData(eotGridList);
					loginResponseDto.setGupDisplayFlg("1");
				} else {
					//request.getSession().setAttribute("GUPData", eotGridList);
					//request.getSession().setAttribute("gupDisplayFlg", "0");
					loginResponseDto.setGupData(eotGridList);
					loginResponseDto.setGupDisplayFlg("0");
				}
			} else {
				//request.getSession().removeAttribute("GUPData");
				//request.getSession().setAttribute("gupDisplayFlg", "0");
				loginResponseDto.setGupData(null);
				loginResponseDto.setGupDisplayFlg("0");
			}
		} else {
			//request.getSession().removeAttribute("GUPData");
			//request.getSession().setAttribute("gupDisplayFlg", "0");
			loginResponseDto.setGupData(null);
			loginResponseDto.setGupDisplayFlg("0");
		}
		// セッション管理
		// 1 以降項目を削除
		//String[] delKeys = new String[]{
		//		"userId" // ユーザID
		//		,"StoreCode" // ストアコード
		//		,"userStoreCode" // ユーザ ストアコード
		//		,"StoreName" // ストア名称
		//};
		//for (String per : delKeys) {
		//	request.getSession().removeAttribute(per);
		//}
		loginResponseDto.setUserId(null);
		loginResponseDto.setStoreCode(null);
		loginResponseDto.setUserStoreCode(null);
		loginResponseDto.setStoreName(null);
		// 2 以降項目を修正
		// アカウントIDの番号
		//request.getSession().setAttribute("UseridNum", sedA002VO.getAnkAccountId().substring(sedA002VO.getAnkAccountId().length()-3));
		loginResponseDto.setUserIdNum(sedA002VO.getAnkAccountId().substring(sedA002VO.getAnkAccountId().length()-3));
		// 3 以降項目を追加
		// アカウントID
		//request.getSession().setAttribute("ANKACCOUNTID", sedA002VO.getAnkAccountId());
		loginResponseDto.setAnkAccountId(sedA002VO.getAnkAccountId());
		// サプライヤグループコード（ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLGRPCD", sedA002VO.getAnksplgrpcd());
		loginResponseDto.setAnkSplgrpcd(sedA002VO.getAnksplgrpcd());
		// ダイキングループコード設定
		//SystemInfoService systemInfoService = (SystemInfoService)getService("SYS_INFO_SERVICE", request);
		CTSDto[] tmpCtsVos = systemInfoService.getALLElements("DKG01");
		if (tmpCtsVos != null && tmpCtsVos.length > 1) {
			//request.getSession().setAttribute("CONST_DAIKIN_GROUPCD", tmpCtsVos[1].getElementID());
			loginResponseDto.setConstDaikinGroupcd(tmpCtsVos[1].getElementID());
		} else {
			//request.getSession().setAttribute("CONST_DAIKIN_GROUPCD", "");
			loginResponseDto.setConstDaikinGroupcd("");
		}
		// 付属情報ダイキングループコード設定
		CTSDto[] fuzokuCtsVos = systemInfoService.getALLElements("DKG02");
		if (fuzokuCtsVos != null && fuzokuCtsVos.length > 1) {
			//request.getSession().setAttribute("CONST_DAIKIN_FUZOKU_GROUPCD", fuzokuCtsVos[1].getElementID());
			loginResponseDto.setConstDaikinFuzokuGroupcd(fuzokuCtsVos[1].getElementID());
		} else {
			//request.getSession().setAttribute("CONST_DAIKIN_FUZOKU_GROUPCD", "-1");
			loginResponseDto.setConstDaikinFuzokuGroupcd("-1");
		}
		// サプライヤグループコード （ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLGRPCD", sedA002VO.getAnksplgrpcd());
		loginResponseDto.setUserAnksplgrpcd(sedA002VO.getAnksplgrpcd());
		// サプライヤグループ名（ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLGRPNM", sedA002VO.getAnksplgrpnm());
		loginResponseDto.setAnkSplgrpnm(sedA002VO.getAnksplgrpnm());
		// サプライヤグループ名（ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLGRPNM", sedA002VO.getAnksplgrpnm());
		loginResponseDto.setUserAnksplgrpnm(sedA002VO.getAnksplgrpnm());
		// サプライヤ本社コード（ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLHONHANCD", sedA002VO.getAnksplhonhancd());
		loginResponseDto.setAnkSplhonhancd(sedA002VO.getAnksplhonhancd());
		// サプライヤ本社コード （ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLHONHANCD", sedA002VO.getAnksplhonhancd());
		loginResponseDto.setUserAnksplhonhancd(sedA002VO.getAnksplhonhancd());
		// サプライヤコード（ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLCD", sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd());
		loginResponseDto.setAnkSplcd(sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd());
		// サプライヤコード （ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLCD", sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd());
		loginResponseDto.setUserAnksplcd(sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd());
		// サプライヤ営業所コード （ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLBUEGYCD", sedA002VO.getAnksplbuegycd());
		loginResponseDto.setAnkSplbuegycd(sedA002VO.getAnksplbuegycd());
		// サプライヤ営業所コード （ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLBUEGYCD", sedA002VO.getAnksplbuegycd());
		loginResponseDto.setUserAnksplbuegycd(sedA002VO.getAnksplbuegycd());
		// サプライヤ漢字名 （ログイン時）（C003選択時）
		//request.getSession().setAttribute("KNJSTRNAMN", sedA002VO.getKnjStrNamN());
		loginResponseDto.setKnjstrnamn(sedA002VO.getKnjStrNamN());
		// サプライヤ漢字名 （ログイン時）
		//request.getSession().setAttribute("USER_KNJSTRNAMN", sedA002VO.getKnjStrNamN());
		loginResponseDto.setUserKnjstrnamn(sedA002VO.getKnjStrNamN());
		// 本店フラグ
		//request.getSession().setAttribute("ANKMSTRFLG", sedA002VO.getAnkmstrflg());
		loginResponseDto.setAnkMstrflg(sedA002VO.getAnkmstrflg());
		// 申込情報CSVダウンロード
		//request.getSession().setAttribute("ANKCANDLCSVMOUSIKOMISY", sedA002VO.getAnkcandlcsvmousikomisy());
		loginResponseDto.setAnkCanDlCsvMousikomisy(sedA002VO.getAnkcandlcsvmousikomisy());
		// 契約情報CSVダウンロード
		//request.getSession().setAttribute("ANKCANDLCSVSHIHARAISYO", sedA002VO.getAnkcandlcsvshiharaisyo());
		loginResponseDto.setAnkCanDlCsvsHiharaisyo(sedA002VO.getAnkcandlcsvshiharaisyo());
		// 支払情報CSVダウンロード
		//request.getSession().setAttribute("ANKCANDLCSVPAYMENTPLAN", sedA002VO.getAnkcandlcsvpaymentplan());
		loginResponseDto.setAnkCanDlCsvPaymentplan(sedA002VO.getAnkcandlcsvpaymentplan());
		// CSVダウンロードモバイル利用区分
		//request.getSession().setAttribute("ANKMOBILECSVDL", sedA002VO.getAnkmobilecsvdl());
		loginResponseDto.setAnkMobileCsvdl(sedA002VO.getAnkmobilecsvdl());
		// 参照範囲区分
		//request.getSession().setAttribute("ANKRANGE", sedA002VO.getAnkrange());
		loginResponseDto.setAnkRange(sedA002VO.getAnkrange());
	}
	
	private void addLoginResponseDto(
			A002Dto sedA002VO,
			LoginResponseDto loginResponseDto) {
		// 支払予定実績照会
		if (sedA002VO.getAnkCanUsePaymentPlan() == null) {
			sedA002VO.setAnkCanUsePaymentPlan("");
		}
		//request.getSession().setAttribute("CanUsePay", sedA002VO.getAnkCanUsePaymentPlan());
		loginResponseDto.setCanUsePay(sedA002VO.getAnkCanUsePaymentPlan());
		// 契約内容照会
		if (sedA002VO.getAnkCanUseShiharaisyo() == null) {
			sedA002VO.setAnkCanUseShiharaisyo("");
		}
		//request.getSession().setAttribute("CanUseShiharai", sedA002VO.getAnkCanUseShiharaisyo());
		loginResponseDto.setCanUseShiharai(sedA002VO.getAnkCanUseShiharaisyo());
		// 申込内容一覧照会
		if (sedA002VO.getAnkCanUseMousikomisy() == null) {
			sedA002VO.setAnkCanUseMousikomisy("");
		}
		//request.getSession().setAttribute("CanUseMousikomi", sedA002VO.getAnkCanUseMousikomisy());
		loginResponseDto.setCanUseMousikomi(sedA002VO.getAnkCanUseMousikomisy());
		// ＷＥＢ申込利用
		if (sedA002VO.getAnkCanUseWebmousikom() == null) {
			sedA002VO.setAnkCanUseWebmousikom("");
		}
		//request.getSession().setAttribute("CanUseWebMousikomi", sedA002VO.getAnkCanUseWebmousikom());
		loginResponseDto.setCanUseWebmousikomi(sedA002VO.getAnkCanUseWebmousikom());
		//営業支援のDashBoard表示
		//request.getSession().setAttribute("dashboardOutputFlag", sedA002VO.getDashboardOutputFlag());
		loginResponseDto.setDashboardOutputFlag(sedA002VO.getDashboardOutputFlag());
	}
	
	
	
	
	
	
	
//	public LoginResponseInfo createLoginResponseDto(String username, HttpServletRequest request) throws Exception {
//		
//		LoginResponseInfo loginResponseInfo = null;
//		LoginResponseDto loginResponseDto = new LoginResponseDto();
//		List<BusinessMessage> businessErrors = new ArrayList<>();
//		
//		boolean isEmail = false;
//		String ankSecondPlusKbn = "";
//		A002Dto sedA002VO = new A002Dto();
//		
//		StringBuffer ipString = new StringBuffer();
//		String ipClient = secondService.getIpAddr(request);
//		if (!StringUtils.isEmpty(ipClient.toString())) {
//			String[] ipArray = ipClient.toString().split(",");
//			for (String perId : ipArray) {
//				if (perId == null) {
//					continue;
//				}
//				ipString.append("'" + perId.trim() + "',");
//			}
//		}
//		boolean ipChkFlg = false;
//		logger.info("Request IP Address:" + ipString.toString().substring(0, ipString.toString().length() - 1));
//		String inEmail = username;
//		// メールを入力の場合
//		if (username.contains("@")) {
//			boolean isDaikinLogin = false;
//			// String inEmail = acctForm.getUserId();
//			
//			if (a002Service.isDaikinGroupByMail(inEmail)) {
//				isDaikinLogin = true;
//				// TODO Sessionがなくなったので、新では下記Check不要
//				//if (!StringUtil.equals(request.getSession().getId(), (String) request.getParameter("sessionid"))) {
//					// sedA002Service.setMessage(MessageConstant.ERR501);
//					//body.setUsername("");
//					//body.setPassword("");
//					//return new LoginResponse("ng",
//					//		List.of(new jp.co.gesc.second.controller.A001Controller.ApiError(
//					//				MessageConstant.ERR501, 
//					//				MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR501))),
//					//		loginResponseDto);
//				//}
//			}
//			isEmail = true;
//			// 現行A022Actionから渡されたパラメータ、getParameterで取得
//			//if (!StringUtil.isBlank(request.getAttribute("newUserPwdNormal"))) {
//			if (!StringUtil.isBlank(request.getParameter("newUserPwdNormal"))) {
//				// acctForm.setUserPwd(request.getAttribute("newUserPwdNormal").toString());
//				loginResponseDto.setUserPwd(request.getParameter("newUserPwdNormal"));
//			}
//			//request.getSession().setAttribute("login_is_email", "1");
//			//request.getSession().setAttribute("login_email", inEmail);
//			//request.getSession().setAttribute("login_pwd", inPassword);
//			loginResponseDto.setLoginIsEmail("1");
//			loginResponseDto.setLoginEmail(inEmail);
//			loginResponseDto.setLoginPwd(loginResponseDto.getUserPwd());
//			logger.info("login email:" + inEmail);
//			sedA002VO.setAnkEmail(inEmail);
//			// 遡及データには、サプライヤ本社―営業所に読み替えないアカウントについて、ログイン時下記のメッセージを出力してください。
//			Integer tmpNoSplCnt = a002Service.getNoSplCount(inEmail);
//			if (tmpNoSplCnt > 0) {
//				//a002Service.setMessage(MessageConstant.ERR505);
//				loginResponseDto.setUserId("");
//				loginResponseDto.setUserPwd("");
//				businessErrors = new ArrayList<>();
//				businessErrors.add(new BusinessMessage(
//						MessageConstant.ERR505, 
//						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR505)));
//				//return new LoginResponse("ng", businessErrors, loginResponseDto));	
//			}
//
//			// 別ストア（本）にあるかチェック
//			String count = a002Service.getStoreCountByMail(sedA002VO);
//			if (Integer.parseInt(count) > 1) {
//				//a002Service.setMessage(MessageConstant.ERR115);
//				loginResponseDto.setUserId("");
//				loginResponseDto.setUserPwd("");
//				businessErrors = new ArrayList<>();
//				businessErrors.add(new BusinessMessage(
//						MessageConstant.ERR115, 
//						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR115)));
//				//return new LoginResponse("ng", businessErrors, loginResponseDto));	
//			}
//
//			// 重複のメールアドレスのチェック
//			count = "0";
//			count = a002Service.getAccountCountByMail(sedA002VO);
//			List<A002Dto> accountList = a002Service.getAccountListByEmail(sedA002VO);
//
//			A002Dto a002VO = null;
//			Boolean isSecondPlus = false;
//			for (Object ojb : accountList) {
//				a002VO = (A002Dto) ojb;
//				if ("1".equals(a002VO.getAnkAcars())) {
//					isSecondPlus = true;
//					break;
//				}
//			}
//
//			if (!isSecondPlus) {
//				//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
//				loginResponseDto.setUserId("");
//				loginResponseDto.setUserPwd("");
//				businessErrors = new ArrayList<>();
//				businessErrors.add(new BusinessMessage(
//						MessageConstant.ERR006, 
//						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
//				//return new LoginResponse("ng", businessErrors, loginResponseDto));
//			}
//
//			if (Integer.parseInt(count) == 1) {
//				A002Dto userA002VO = (A002Dto) accountList.get(0);
//				sedA002VO.setAnkAccountId(userA002VO.getAnkAccountId());
//				sedA002VO.setAnksplhonhancd(userA002VO.getAnksplhonhancd());
//				sedA002VO.setAnksplbuegycd(userA002VO.getAnksplbuegycd());
//				ankSecondPlusKbn = "";
//				ankSecondPlusKbn = a002Service.getSecondPlusKbn(
//						userA002VO.getAnksplhonhancd(),
//						userA002VO.getAnksplbuegycd());
//				if ("0".equals(ankSecondPlusKbn)) {
//					//a002Service.setMessage(MessageConstant.ERR141);
//					loginResponseDto.setUserId("");
//					loginResponseDto.setUserPwd("");
//					businessErrors = new ArrayList<>();
//					businessErrors.add(new BusinessMessage(
//							MessageConstant.ERR141, 
//							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
//					return new LoginResponseInfo("ng", businessErrors, loginResponseDto);
//				}
//				logger.info("login ID from email:" + inEmail);
//				//request.getSession().setAttribute("login_id_from_email", inEmail);
//				loginResponseDto.setLoginIdFromEmail(inEmail);
//				logger.debug("ankFxStoreFlag: " + userA002VO.getAnkipchkkbn());
//				logger.debug("ankIpAppKbn: " + userA002VO.getAnkIpAppKbn());
//				if (!"0".equals(userA002VO.getAnkipchkkbn())
//						// IPアプリ区分 1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
//						&& ("1".equals(userA002VO.getAnkIpAppKbn()) || "2".equals(userA002VO.getAnkIpAppKbn()))) {
//					UN1M058Dto un1m058dto = new UN1M058Dto();
//					un1m058dto.setAnkkobetukb(userA002VO.getAnkkobetukb());
//					un1m058dto.setAnksplhonhancd(userA002VO.getAnksplhonhancd());
//					un1m058dto.setAnksplbuegycd(userA002VO.getAnksplbuegycd());
//					un1m058dto.setAnkipaddress(ipString.substring(0, ipString.length() - 1));
//					if (!a002Service.isIPCheckByStoreKbn(un1m058dto)) {
//						// ダイキンアカウントの場合、ダイキン専用エラー画面に遷移する。（ＶＰＮ接続エラー画面を参照）
//						// 以外は既存ソースの通り
//						if (isDaikinLogin) {
//							return new LoginResponseInfo("iperr_daikin", null, loginResponseDto);
//						} else {
//							//a002Service.setMessage(MessageConstant.ERR118);
//							loginResponseDto.setUserId("");
//							loginResponseDto.setUserPwd("");
//							businessErrors = new ArrayList<>();
//							businessErrors.add(new BusinessMessage(
//									MessageConstant.ERR118, 
//									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR118)));
//							return new LoginResponseInfo("acc_sel", businessErrors, loginResponseDto);
//						}
//					}
//				}
//
//			// 重複のメールアドレスの場合				
//			// 同じメールアドレスのユーザが複数で、同じサプライヤ本社コード(例：002205000)、異なった部署コード(例：SJ10とSJ11)
//			// アカウント選択(Account_selection)画面へ遷移
//			} else if (Integer.parseInt(count) > 1) {
//				// PWD check
//				String uiPwd = "";
//				List<A002Dto> accountListEmail = new ArrayList<A002Dto>();
//				int loginMaxFailCount = 0;
//				UN1M058Dto un1m058Dto = new UN1M058Dto();
//				for (Object ojb : accountList) {
//					a002VO = (A002Dto) ojb;
//					logger.debug("ankFxStoreFlag: " + a002VO.getAnkipchkkbn());
//					logger.debug("ankIpAppKbn: " + a002VO.getAnkIpAppKbn());
//					if (!"0".equals(a002VO.getAnkipchkkbn())
//							// IPアプリ区分 1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
//							&& ("1".equals(a002VO.getAnkIpAppKbn()) || "2".equals(a002VO.getAnkIpAppKbn()))) {
//						ipChkFlg = true;
//						un1m058Dto.setAnkkobetukb(a002VO.getAnkkobetukb());
//						un1m058Dto.setAnksplhonhancd(a002VO.getAnksplhonhancd());
//						un1m058Dto.setAnksplbuegycd(a002VO.getAnksplbuegycd());
//						un1m058Dto.setAnkipaddress(ipString.substring(0, ipString.length() - 1));
//					}
//					if (a002VO.getAnkUserPwd() == null)
//						continue;
//					uiPwd = "";
//					// 画面入力したパスワードを新アルゴリズムでエンコードする
//					if (StringUtil.equals(a002VO.getAnkPwdFlg(), "1")) {
//						uiPwd = PwdUtil
//								.ConvertToHash(a002VO.getAnkUserId(), loginResponseDto.getUserPwd(), SystemConstant.ALG_SHA256)
//								.trim();
//					} else {
//						uiPwd = PwdUtil.ConvertToHash(a002VO.getAnkAccountId(), loginResponseDto.getUserPwd(),
//								SystemConstant.ALG_SHA256).trim();
//					}
//					if (uiPwd.compareTo(a002VO.getAnkUserPwd()) == 0) {
//						sedA002VO.setAnkAccountId(a002VO.getAnkAccountId());
//						sedA002VO.setAnksplhonhancd(a002VO.getAnksplhonhancd());
//						sedA002VO.setAnksplbuegycd(a002VO.getAnksplbuegycd());
//						accountListEmail.add(a002VO);
//						ankSecondPlusKbn = "";
//						ankSecondPlusKbn = a002Service.getSecondPlusKbn(
//								a002VO.getAnksplhonhancd(),
//								a002VO.getAnksplbuegycd());
//						if ("0".equals(ankSecondPlusKbn)) {
//							//a002Service.setMessage(MessageConstant.ERR141);
//							loginResponseDto.setUserId("");
//							loginResponseDto.setUserPwd("");
//							businessErrors = new ArrayList<>();
//							businessErrors.add(new BusinessMessage(
//									MessageConstant.ERR141, 
//									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
//							return new LoginResponseInfo("acc_sel", businessErrors, loginResponseDto);
//						}
//					}
//					// get max fail count
//					if ("1".equals(a002VO.getAnkUserPwdInitFlg())) {
//						int tempCnt = StringUtil.isBlank(a002VO.getAnkpwdfailedcnt()) ? 0
//								: Integer.parseInt(a002VO.getAnkpwdfailedcnt());
//						loginMaxFailCount = tempCnt > loginMaxFailCount ? tempCnt : loginMaxFailCount;
//					}
//				}
//				// プロパーティファイルからパスワードの最大失敗入力回数を取得
//				String maxPwdFailedCNT = SystemConstantMessage.getPropertyString(SystemConstant.MAX_PWD_FAILED_CNT);
//				// 最大失敗入力回数はヌル、ゼロ以外の場合、チェックを行う
//				if (!StringUtil.isBlank(maxPwdFailedCNT) && !"0".equals(maxPwdFailedCNT)) {
//					// パスワード入力失敗回数 >= 最大失敗回数 ⇒ ログイン不可
//					if (loginMaxFailCount >= Integer.parseInt(maxPwdFailedCNT)) {
//						// set fail count = maxPwdFailedCNT
//						for (Object ojb : accountList) {
//							a002VO = (A002Dto) ojb;
//							// 失敗回数=最大失敗回数、DBに書き込む。
//							a002VO.setAnkpwdfailedcnt(maxPwdFailedCNT);
//							a002Service.updatePwdFailedCNT(a002VO);
//						}
//						// パスワード誤り、アカウントロック共通メッセージ
//						//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
//						loginResponseDto.setUserId("");
//						loginResponseDto.setUserPwd("");
//						businessErrors = new ArrayList<>();
//						businessErrors.add(new BusinessMessage(
//								MessageConstant.ERR006, 
//								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
//						return new LoginResponseInfo("acc_sel", businessErrors, loginResponseDto);
//					}
//				}
//				if (ipChkFlg) {
//					if (!a002Service.isIPCheckByStoreKbn(un1m058Dto)) {
//						// ダイキンアカウントの場合、ダイキン専用エラー画面に遷移する。（ＶＰＮ接続エラー画面を参照）
//						// 以外は既存ソースの通り
//						if (isDaikinLogin) {
//							return new LoginResponseInfo("iperr_daikin", null, loginResponseDto);
//						} else {
//							//a002Service.setMessage(MessageConstant.ERR118);
//							loginResponseDto.setUserId("");
//							loginResponseDto.setUserPwd("");
//							businessErrors = new ArrayList<>();
//							businessErrors.add(new BusinessMessage(
//									MessageConstant.ERR118, 
//									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR118)));
//							return new LoginResponseInfo("acc_sel", businessErrors, loginResponseDto);
//						}
//					}
//				}
//				// PWD unmatched
//				if (accountListEmail.size() == 0) {
//					// update fail count
//					// パスワードは間違ったら、且つ 入力失敗回数は99より小さいの場合、入力失敗回数＋１、DBに書き込む。
//					if (99 > loginMaxFailCount) {
//						// アカウントロック初回
//						if (loginMaxFailCount + 1 == Integer.parseInt(maxPwdFailedCNT)) {
//							A002Dto userInfoVo = (A002Dto) accountList.get(0);
//							if (!StringUtil.isBlank(userInfoVo.getAnkEmail())) {
//								// アカウントロック通知メールを送信する。
//								// TODO
//								System.out.println("アカウントロック通知メールを送信");
//								//this.pwdFirstLockedSendmail(userInfoVo, sendPasswordResetService, logCommandService);
//							}
//						}
//						// set fail count+1
//						for (Object ojb : accountList) {
//							a002VO = (A002Dto) ojb;
//							// 入力したパスワードが間違っています、失敗回数+1、DBに書き込む。
//							a002VO.setAnkpwdfailedcnt(String.valueOf(loginMaxFailCount + 1));
//							a002Service.updatePwdFailedCNT(a002VO);
//						}
//					}
//					// パスワード誤り、アカウントロック共通メッセージ
//					//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
//					loginResponseDto.setUserId("");
//					loginResponseDto.setUserPwd("");
//					businessErrors = new ArrayList<>();
//					businessErrors.add(new BusinessMessage(
//							MessageConstant.ERR006, 
//							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
//					return new LoginResponseInfo("acc_sel", businessErrors, loginResponseDto);
//				// single email
//				} else if (accountListEmail.size() == 1) {
//					A002Dto userA002VO = (A002Dto) accountListEmail.get(0);
//					sedA002VO.setAnkAccountId(userA002VO.getAnkAccountId());
//					sedA002VO.setAnksplhonhancd(userA002VO.getAnksplhonhancd());
//					sedA002VO.setAnksplbuegycd(userA002VO.getAnksplbuegycd());
//					ankSecondPlusKbn = "";
//					ankSecondPlusKbn = a002Service.getSecondPlusKbn(
//							userA002VO.getAnksplhonhancd(),
//							userA002VO.getAnksplbuegycd());
//					if ("0".equals(ankSecondPlusKbn)) {
//						//a002Service.setMessage(MessageConstant.ERR141);
//						loginResponseDto.setUserId("");
//						loginResponseDto.setUserPwd("");
//						businessErrors = new ArrayList<>();
//						businessErrors.add(new BusinessMessage(
//								MessageConstant.ERR141, 
//								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
//						return new LoginResponseInfo("acc_sel", businessErrors, loginResponseDto);
//					}
//					logger.info("login ID from email:" + inEmail);
//					//request.getSession().setAttribute("login_id_from_email", inEmail);
//					loginResponseDto.setLoginIdFromEmail(inEmail);
//					if ("0".equals(userA002VO.getAnkUserPwdInitFlg())) {
//						// 初期ログインの場合、正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
//						sedA002VO.setAnkpwdfailedcnt("0");
//						a002Service.updatePwdFailedCNT(sedA002VO);
//					}
//					// パスワードAESCODEを更新する。
//					userA002VO.setAnkUserAESPwd(PwdUtil.encryptB64(loginResponseDto.getUserPwd()).trim());
//					a002Service.updateAnkUserAESPwd(userA002VO);
//					// 支店count取得
//					String cnt = a002Service.getStoreCntByHontenCd(userA002VO);
//					if (Integer.parseInt(cnt) > 0) {
//						//request.getSession().setAttribute("canBusyoUpdate", "1");
//						loginResponseDto.setCanBusyoUpdate("1");
//					} else {
//						//request.getSession().setAttribute("canBusyoUpdate", "0");
//						loginResponseDto.setCanBusyoUpdate("0");
//					}
//				// more then one
//				} else {
//					// clear fail count
//					for (Object ojb : accountList) {
//						a002VO = (A002Dto) ojb;
//						// 正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
//						a002VO.setAnkpwdfailedcnt("0");
//						a002Service.updatePwdFailedCNT(a002VO);
//					}
//					// アカント選択画面へ
//					//request.getSession().setAttribute("is_account_sel", "1");
//					loginResponseDto.setIsAccountSel("1");
//					logger.info("have to select one for login:");
//					// TODO request.setAttributeの対応方法？
//					//request.setAttribute("accList", accountListEmail);
//					loginResponseDto.setAccList(accountListEmail);
//					
//					//if ("1".equals(request.getSession().getAttribute("loginFromA022"))) {
//					if ("1".equals(loginResponseDto.getLoginFromA022())) {
//						A002Dto voNewAcc = new A002Dto();
//						//voNewAcc.setAnkAccountId((String) request.getAttribute("newAnkAccountId"));
//						voNewAcc.setAnkAccountId((String) request.getParameter("newAnkAccountId"));
//						voNewAcc = a002Service.getUserInfo(voNewAcc);
//						sedA002VO.setAnkAccountId(voNewAcc.getAnkAccountId());
//						sedA002VO.setAnksplhonhancd(voNewAcc.getAnksplhonhancd());
//						sedA002VO.setAnksplbuegycd(voNewAcc.getAnksplbuegycd());
//						ankSecondPlusKbn = "";
//						ankSecondPlusKbn = a002Service.getSecondPlusKbn(
//								a002VO.getAnksplhonhancd(),
//								a002VO.getAnksplbuegycd());
//						if ("0".equals(ankSecondPlusKbn)) {
//							//a002Service.setMessage(MessageConstant.ERR141);
//							loginResponseDto.setUserId("");
//							loginResponseDto.setUserPwd("");
//							businessErrors = new ArrayList<>();
//							businessErrors.add(new BusinessMessage(
//									MessageConstant.ERR141, 
//									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
//							return new LoginResponseInfo("acc_sel", businessErrors, loginResponseDto);
//						}
//					} else {
//						return new LoginResponseInfo("acc_sel", null, loginResponseDto);
//					}
//				}
//			}
//		// アカウント選択から遷移の場合
//		} else if (!StringUtil.isEmpty(request.getParameter("ankAccountId")) 
//				&& StringUtil.equals("1", request.getParameter("accSelect"))) {
//			ankSecondPlusKbn = "";
//			A002Dto tmpVo = new A002Dto();
//			tmpVo.setAnkAccountId(request.getParameter("ankAccountId"));
//			tmpVo = a002Service.getUserInfo(tmpVo);
//			if (tmpVo != null) {
//				ankSecondPlusKbn = tmpVo.getAnksecondpluskbn();
//			} else {
//				// パスワード誤り、アカウントロック共通メッセージ
//				//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
//				loginResponseDto.setUserId("");
//				loginResponseDto.setUserPwd("");
//				businessErrors = new ArrayList<>();
//				businessErrors.add(new BusinessMessage(
//						MessageConstant.ERR006, 
//						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
//				return new LoginResponseInfo("ng", businessErrors, loginResponseDto);
//			}
//			if ("0".equals(ankSecondPlusKbn)) {
//				//a002Service.setMessage(MessageConstant.ERR141);
//				loginResponseDto.setUserId("");
//				loginResponseDto.setUserPwd("");
//				businessErrors = new ArrayList<>();
//				businessErrors.add(new BusinessMessage(
//						MessageConstant.ERR141, 
//						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
//				return new LoginResponseInfo("ng", businessErrors, loginResponseDto);
//			}
//			sedA002VO.setAnkAccountId(tmpVo.getAnkAccountId());
//			sedA002VO.setAnksplhonhancd(tmpVo.getAnksplhonhancd());
//			sedA002VO.setAnksplbuegycd(tmpVo.getAnksplbuegycd());
//
//		// ユーザーIDを入力の場合
//		} else {
//			// 遡及データには、サプライヤ本社―営業所に読み替えないアカウントについて、ログイン時下記のメッセージを出力してください。
//			Integer tmpNoSplCnt = a002Service.getNoSplCount(inEmail);
//			if (tmpNoSplCnt > 0) {
//				//a002Service.setMessage(MessageConstant.ERR505);
//				loginResponseDto.setUserId("");
//				loginResponseDto.setUserPwd("");
//				businessErrors = new ArrayList<>();
//				businessErrors.add(new BusinessMessage(
//						MessageConstant.ERR505, 
//						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR505)));
//				return new LoginResponseInfo("ng", businessErrors, loginResponseDto);
//			}
//			ankSecondPlusKbn = "";
//			if (inEmail.length() >= 6) {
//				A002Dto tmpVo = new A002Dto();
//				tmpVo.setAnkUserId(inEmail);
//				tmpVo = a002Service.getUserInfo(tmpVo);
//				if (tmpVo != null) {
//					ankSecondPlusKbn = tmpVo.getAnksecondpluskbn();
//				}
//			}
//			if ("0".equals(ankSecondPlusKbn)) {
//				//a002Service.setMessage(MessageConstant.ERR141);
//				loginResponseDto.setUserId("");
//				loginResponseDto.setUserPwd("");
//				businessErrors = new ArrayList<>();
//				businessErrors.add(new BusinessMessage(
//						MessageConstant.ERR141, 
//						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
//				return new LoginResponseInfo("ng", businessErrors, loginResponseDto);
//			}
//
//			//request.getSession().setAttribute("login_is_email", "0");
//			//request.getSession().setAttribute("login_email", "");
//			loginResponseDto.setLoginIsEmail("0");
//			loginResponseDto.setLoginEmail("");
//
//			A002Dto a002VO = new A002Dto();
//			a002VO.setAnkUserId(inEmail);
//			a002VO = a002Service.getSearchA002VO(a002VO);
//			if (a002VO != null) {
//				sedA002VO.setAnkAccountId(a002VO.getAnkAccountId());
//				sedA002VO.setAnksplhonhancd(a002VO.getAnksplhonhancd());
//				sedA002VO.setAnksplbuegycd(a002VO.getAnksplbuegycd());
//				if ("1".equals(a002VO.getAnkAcars()) && !"1".equals(request.getParameter("accSelect"))) {
//					// パスワード誤り、アカウントロック共通メッセージ
//					//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
//					loginResponseDto.setUserId("");
//					loginResponseDto.setUserPwd("");
//					businessErrors = new ArrayList<>();
//					businessErrors.add(new BusinessMessage(
//							MessageConstant.ERR006, 
//							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
//					return new LoginResponseInfo("ng", businessErrors, loginResponseDto);
//				}
//			} else {
//				// パスワード誤り、アカウントロック共通メッセージ
//				//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
//				loginResponseDto.setUserId("");
//				loginResponseDto.setUserPwd("");
//				businessErrors = new ArrayList<>();
//				businessErrors.add(new BusinessMessage(
//						MessageConstant.ERR006, 
//						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
//				return new LoginResponseInfo("ng", businessErrors, loginResponseDto);
//			}
//		}
//		
//		return loginResponseInfo;
//	}
}
