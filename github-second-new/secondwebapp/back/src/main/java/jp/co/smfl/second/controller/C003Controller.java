package jp.co.smfl.second.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.base.util.AjaxTokenCheck;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A002Dto;
import jp.co.smfl.second.dto.A026Dto01;
import jp.co.smfl.second.dto.GuideInfoDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.A002Service;
import jp.co.smfl.second.service.A006Service;
import jp.co.smfl.second.service.A026Service;
import jp.co.smfl.second.service.C003Service;
import jp.co.smfl.second.service.SecondService;
import jp.co.smfl.second.service.StoreCodeCheckService;


@RestController
@RequestMapping("/api")
public class C003Controller {
	
	@Autowired
	private C003Service c003Service;
	@Autowired
	private A002Service a002Service;
	@Autowired
	private A006Service a006Service;
	@Autowired
	private SecondService secondService;
	@Autowired
	private StoreCodeCheckService storeCodeCheck;
	@Autowired
	private A026Service a026Service;
	
	@PostMapping("/store")
	public Result<LoginResponseInfo> c003StoreDo(@RequestBody(required = false) LoginResponseDto loginResponseDto, HttpServletRequest request, HttpServletResponse response) {
		
		// ユーザ情報を取得する
		// サプライヤ本社コード/サプライヤ営業所コード（ログインユーザに対するデータ）
		String ankSplHonhanCdInSessLogin = loginResponseDto.getUserAnksplhonhancd();
		String ankSplBuegyCdInSessLogin = loginResponseDto.getUserAnksplbuegycd();
		String ankSplHonhanCdInSess = loginResponseDto.getAnkSplhonhancd();
		String ankSplBuegyCdInSess = loginResponseDto.getAnkSplbuegycd();
		// ログインのアカウントID
		String ankAccountId = loginResponseDto.getAnkAccountId();
		// 参照範囲区分
		String ankRange = loginResponseDto.getAnkRange();
		// 申込情報CSVダウンロード
		String mousikomiCsv = loginResponseDto.getAnkCanDlCsvMousikomisy();
		// 契約情報CSVダウンロード
		String keiyakuCsv = loginResponseDto.getAnkCanDlCsvsHiharaisyo();
		// 支払情報CSVダウンロード
		String paymentCsv = loginResponseDto.getAnkCanDlCsvPaymentplan();
		// モバイル環境の場合判定
		String userAgent = request.getHeader("User-Agent");
		// CSVダウンロードモバイル利用区分
		String mobileCsvDl = loginResponseDto.getAnkMobileCsvdl();
		// 社外
		String tokenKey = ankAccountId;
		// 社内
		if (StringUtil.isEmpty(tokenKey)) {
			tokenKey = ankSplHonhanCdInSess + ankSplBuegyCdInSess;
		}
		
		// TODO
//		if(request.getSession().getAttribute("digitalContractUpdateAplno") != null) {
//			acctForm.setAplNo((String)request.getSession().getAttribute("digitalContractUpdateAplno"));
//		}
		
		// 様式フラグ
		request.getSession().setAttribute("YOSHIKIFLG", checkYoshiki(ankSplHonhanCdInSess, ankSplBuegyCdInSess));
		
		String canUseToriaduKkai = loginResponseDto.getCanUseToriadukkai();
		
		A002Dto sedA002StoreDto = new A002Dto();
		
		boolean isRELOGIN = false;
		
		String tokenId = AjaxTokenCheck.getTokenId(tokenKey);
		//取得したtokenをsessionにセットする
		loginResponseDto.setAjaxTokenId(tokenId);
		
		//日本GEからの案内情報を取得する
		GuideInfoDto guideInfoDto = secondService.getGuideInfo(ankSplHonhanCdInSess, ankSplBuegyCdInSess);
		//画面の案内情報をセットする
		loginResponseDto.setGuideInfoMessage(guideInfoDto.getFormatMessage());
		loginResponseDto.setGuideInfoPhoto(guideInfoDto.getPhotoFilePath());
		loginResponseDto.setGuideInfoHyoujiflg(guideInfoDto.getHyujiFlg());

		String alert = "";
		if (loginResponseDto.getAlert() != null) {
			alert = loginResponseDto.getAlert();
			loginResponseDto.setAlert("");
		}
		
		// ------------------------------------------------------------------------------------------------------//
		
		
		// ------------------------------------------------------------------------------------------------------//
		
		return Result.success(new LoginResponseInfo("success", null, loginResponseDto));

	}
	
	/**
	 * 様式フラグを設定する
	 * @param ankSplhonhanCd サプライヤ本社コード
	 * @param ankSplbuegyCd サプライヤ営業所コード
	 * @param request 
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
}
