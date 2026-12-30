package jp.co.smfl.second.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.AjaxTokenCheck;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A002Dto;
import jp.co.smfl.second.dto.A026Dto01;
import jp.co.smfl.second.dto.GuideInfoDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.mapper.C003Mapper;
import jp.co.smfl.second.service.A026Service;
import jp.co.smfl.second.service.C003Service;
import jp.co.smfl.second.service.SecondService;

import java.util.List;

@Service
public class C003ServiceImpl extends BaseBusinessServiceImpl implements C003Service {
	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	C003Mapper c003Mapper;
	@Autowired
	private SecondService secondService;
	@Autowired
	private A026Service a026Service;

	/**
	 * FX本社を判断
	 * 
	 * @param anksplhonhancd
	 * @return
	 */
	public boolean isHonsyaFx(String anksplhonhancd) {
		Integer cnt = c003Mapper.isHonsyaFx(anksplhonhancd);
		return cnt != null && cnt > 0;
	}

	public C003Mapper getSedC003Dao() {
		return c003Mapper;
	}

	public void setSedC003Dao(C003Mapper sedC003Dao) {
		this.c003Mapper = sedC003Dao;
	}

	/**
	 * ストアの情報を取得する
	 */
	public A002Dto getSerachStoreVO(A002Dto a002Dto) {
		a002Dto = c003Mapper.getSerachStoreVO(a002Dto);
		return a002Dto;
	}

	/**
	 * ストアの情報を取得する
	 */
	public List<A002Dto> getSerachList(A002Dto a002Dto) {
		List<A002Dto> list = c003Mapper.getSerachListStore(a002Dto);
		return list;
	}

	/**
	 * 管轄中ストア数を取得する。
	 */
	@Override
	public String getCountKankatuStore(A002Dto a002Dto) {
		return c003Mapper.getCountKankatuStore(a002Dto);
	}

	/**
	 * 管轄中ストアのリストを取得する
	 */
	@Override
	public List<A002Dto> getSerachListFromUn1m062(A002Dto a002Dto) {
		return c003Mapper.getSerachListFromUn1m062(a002Dto);
	}

	/**
	 * 参照範囲区分がGROUPの場合、画面表示情報取得
	 * 
	 * @param sedA002VO
	 * @return
	 */
	public List<A002Dto> selDispInfoByGroup(A002Dto a002Dto) {
		return c003Mapper.selDispInfoByGroup(a002Dto);
	}

	/**
	 * モバイル環境でグループ集計のCSVダウンロード可否を判断
	 * 
	 * @param ankAccountId
	 * @return
	 */
	public boolean isCsvValidOnMobileByGroup(String ankAccountId) {
		Integer cnt = c003Mapper.isCsvValidOnMobileByGroup(ankAccountId);
		if (cnt > 0) {
			return true;
		}
		return false;
	}
	
	/**
	 * C003共通方法
	 */
	public LoginResponseInfo c003StoreDo(String mode, LoginResponseDto loginResponseDto) throws Exception {
		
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
//		String userAgent = request.getHeader("User-Agent");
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
		loginResponseDto.setYoshikiFlg(checkYoshiki(ankSplHonhanCdInSess, ankSplBuegyCdInSess));
		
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
		
		if (!"REP".equals(mode) && !"REP2".equals(mode)) {
			// ストアコードにユーザIDをなる。
			sedA002StoreDto.setAnksplhonhancd(ankSplHonhanCdInSessLogin);
			sedA002StoreDto.setAnksplbuegycd(ankSplBuegyCdInSessLogin);
			if ("1".equals(loginResponseDto.getRelogin())) {
				isRELOGIN = true;
				loginResponseDto.setRelogin(null);
			}			
		}
		
//		if ("REF".equals(acctForm.getMode())) {
//
//			// 参照範囲区分は「00：グループ内全て」以外の場合、このチェックを行う
//			if (!StringUtil.equals(ankRange, SystemConstant.ANKRANGE_GROUP)) {
//				StoreCodeVO storeCodeVO = (StoreCodeVO)storeCodeCheck.getStoreCodeCount(ankSplHonhanCdInSess, ankSplBuegyCdInSess, acctForm.getAnksplhonhancd(), acctForm.getAnksplbuegycd());
//				if(storeCodeVO.getStoreCount() == 0) {
//					return mapping.findForward("failure");
//				}
//			}
//			
//			A002VO sedA002VO = new A002VO();
//			// ストア選択場合
//			sedA002VO.setAnkAccountId(ankAccountId);
//			sedA002VO = sedA002Service.getSearchA002VO(sedA002VO);
//			
//			// ストア選択場合
//			sedA002StoreVO.setAnksplhonhancd(acctForm.getAnksplhonhancd());
//			sedA002StoreVO.setAnksplbuegycd(acctForm.getAnksplbuegycd());
//			
//			sedA002StoreVO = sedA002Service.getSearchStoreA002VO(sedA002StoreVO);
//
//			// サプライヤグループコード（ログイン時）（C003選択時）
//			request.getSession().setAttribute("ANKSPLGRPCD", sedA002VO.getAnksplgrpcd());
//			// サプライヤグループ名（ログイン時）（C003選択時）
//			request.getSession().setAttribute("ANKSPLGRPNM", sedA002VO.getAnksplgrpnm());
//			// サプライヤ本社コード
//			request.getSession().setAttribute("ANKSPLHONHANCD", sedA002StoreVO.getAnksplhonhancd());
//			// サプライヤ営業所コード （ログイン時）（C003選択時）
//			request.getSession().setAttribute("ANKSPLBUEGYCD", sedA002StoreVO.getAnksplbuegycd());
//			// サプライヤ漢字名 （ログイン時）（C003選択時）
//			request.getSession().setAttribute("KNJSTRNAMN", sedA002StoreVO.getKnjStrNamN());
//			//電子契約書利用区分（C003選択時）
//			request.getSession().setAttribute("DIGITALCONTRACTFLAG", sedA002StoreVO.getDigitalContractFlag());
//			
//			List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");
//			//itoシステムにのセコムサプライヤ場合：電子注文利用可
//			if (secomSplcdList.contains((sedA002StoreVO.getAnksplhonhancd()))) {
//				request.getSession().setAttribute("DIGITALORDERFLAG", "01");
//			}else {
//				request.getSession().setAttribute("DIGITALORDERFLAG", sedA002StoreVO.getDigitalOrderFlag());
//			}
//			
//			// 様式フラグ
//			request.getSession().setAttribute("YOSHIKIFLG", checkYoshiki(sedA002StoreVO.getAnksplhonhancd(), sedA002StoreVO.getAnksplbuegycd(), request));
//			// 取引区分
//			if (sedA002StoreVO.getAnkHikiuke() == null) {
//				sedA002StoreVO.setAnkHikiuke("");
//			}
//			request.getSession().setAttribute("ankHikiuke", sedA002StoreVO.getAnkHikiuke());
//			if(!StringUtil.isBlank(sedA002StoreVO.getAnkHikiuke()) && "9".equals(sedA002StoreVO.getAnkHikiuke())){
//				// ＷＥＢ申込利用
//				sedA002VO.setAnkCanUseWebmousikom("0");
//
//				// 申込内容一覧照会
//				sedA002VO.setAnkCanUseMousikomisy("0");
//			} else {
//				// login user所属ストアの利用区分
//				String secondRkbnByLogin = request.getSession().getAttribute("SecondRKbn").toString();
//				if ("1".equals(secondRkbnByLogin)) {
//					sedA002VO.setAnkCanUseWebmousikom("0");
//				// SECOND利用区分　”２”又は”３”、４、５、６　・・・・　SECONDの利用は可　（WEB申込みのリンクあり）　WEB申込み可
//				} else if ("2".equals(secondRkbnByLogin) || "3".equals(secondRkbnByLogin)
//						|| SystemConstant.ANKSECONDRKBN_4.equals(secondRkbnByLogin)
//						|| SystemConstant.ANKSECONDRKBN_5.equals(secondRkbnByLogin)
//						|| SystemConstant.ANKSECONDRKBN_6.equals(secondRkbnByLogin)) {
//					if ("0".equals(sedA002VO.getAnkCanUseWebmousikom())) {
//						sedA002VO.setAnkCanUseWebmousikom("2");
//					} else {
//						sedA002VO.setAnkCanUseWebmousikom(sedA002VO.getAnkCanUseWebmousikom());
//					}
//					//営業支援のDashBoard表示用設定
//					if ("3".equals(secondRkbnByLogin) || SystemConstant.ANKSECONDRKBN_5.equals(secondRkbnByLogin)) {
//						//満了のみ
//						sedA002VO.setDashboardOutputFlag("1");
//
//					} else if (SystemConstant.ANKSECONDRKBN_2.equals(secondRkbnByLogin)
//							|| SystemConstant.ANKSECONDRKBN_4.equals(secondRkbnByLogin)
//							|| SystemConstant.ANKSECONDRKBN_6.equals(secondRkbnByLogin)) {
//						//すべて
//						sedA002VO.setDashboardOutputFlag("2");
//					}
//				}
//			}
//			this.setSession(sedA002VO, request);
//			
//			acctForm.setMode("");
//			
//			String stoFlag = request.getParameter("stoFlg");
//			
//			if(stoFlag!=null && "RESET".equals(stoFlag)) {
//				
//			}
//			
//			//本店集計の権限フラグ
//			String displayFlg = request.getParameter("displayFlg");
//			request.getSession().setAttribute("displayFlg", displayFlg);
//			
//			logService.updateLog("C003", "ストア選択", "ストアコード", request);
//
//			// login user所属ストアの利用区分
//			String rkbn = request.getSession().getAttribute("SecondRKbn").toString();
//			// 満了予定契約Serviceの宣言
//			EOTGridListService eotGridListService = (EOTGridListService) getService(
//					"EOTGRIDLIST_SERVICE", request);
//			// mod 2015/06/02 Jiangmq for GUP
//			logger.info("------GUP dispplay-------");
//			logger.info("store code: " + sedA002StoreVO.getAnkStrCd());
//		
//			logger.info("store GUP FLAG: " + sedA002StoreVO.getGupStoreFlg());
//			
//			logger.info("second KBN IN 3-6: " + rkbn);
//			
//			if ("1".equals(sedA002StoreVO.getGupStoreFlg())) {
//				List eotGridList = eotGridListService.getEotGridList(sedA002StoreVO.getAnksplhonhancd(), sedA002StoreVO.getAnksplbuegycd(), "GUP");
//				
//				logger.info("data count: " +( eotGridList == null ? 0 : eotGridList.size()));
//
//				if ((SystemConstant.ANKSECONDRKBN_2.equals(rkbn) || SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
//						|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn) || SystemConstant.ANKSECONDRKBN_5.equals(rkbn)
//						|| SystemConstant.ANKSECONDRKBN_6.equals(rkbn))
//						&& (eotGridList != null && eotGridList.size() > 0)) {
//					request.getSession().setAttribute("GUPData", eotGridList);
//					request.getSession().setAttribute("ManryoLinkDisplayFlg", "1");
//				} else {
//					request.getSession().removeAttribute("GUPData");
//					request.getSession().setAttribute("ManryoLinkDisplayFlg", "0");
//				}
//			} else {
//				request.getSession().removeAttribute("GUPData");
//				request.getSession().setAttribute("ManryoLinkDisplayFlg", "0");
//			}
//			
//			request.getSession().setAttribute("gupDisplayFlg", "0");
//			
//			if (fxOrderChk(request, ankSplHonhanCdInSess, sedA002VO.getAnkOrderFlag(), sedStoreService)) {
//				return mapping.findForward("fxScMenu"); // 注文書処理
//			}
//			
//			if("1".equals(request.getSession().getAttribute("login_is_email"))){
//				//支店count取得
//				String cnt = sedA002Service.getStoreCntByHontenCd(sedA002VO);
//				if(Integer.parseInt(cnt)>0){
//					request.getSession().setAttribute("canBusyoUpdate", "1");
//				} else {
//					request.getSession().setAttribute("canBusyoUpdate", "0");
//				}
//			} else {
//				request.getSession().setAttribute("canBusyoUpdate", "0");
//			}
//			
//			if(StringUtil.isBlank(acctForm.getAplNo())) {
//				return mapping.findForward("success"); // ホーム
//			} else {
//				acctForm.setAplNo("");
//				return getForward("success",request,mapping); 
//			}
//			
//		// 社内の場合、下記処理を行う
//		} else if ("REP".equals(acctForm.getMode())) {
//			acctForm.setMode("");
//
//			if (sedStoreService.isHonsyaFx(acctForm.getAnksplhonhancd())) {
//				return mapping.findForward("fxScMenu");
//			}
//			
//			if(StringUtil.isBlank(acctForm.getAplNo())) {
//				return mapping.findForward("success"); // ホーム
//			} else {
//				acctForm.setAplNo("");
//				return getForward("success",request,mapping); 
//			}
//			
//		} else if ("REP2".equals(acctForm.getMode())) {
//			
//			acctForm.setMode("");
//			
//			request.getSession().setAttribute("page", "1");
//			
//			return mapping.findForward("success");
//			
//		} else if ("NEX".equals(acctForm.getMode()) || "PRE".equals(acctForm.getMode())) {
//			
//			return mapping.findForward("store");
//			
//		}
		
		
		
		return null;
		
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
