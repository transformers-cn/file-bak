package jp.co.smfl.second.controller;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.util.AcosToPcUtility;
import jp.co.smfl.base.util.DateUtil;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.UtlElementConverterForNayose;
import jp.co.smfl.second.dto.A006Dto;
import jp.co.smfl.second.dto.A006RequestDto;
import jp.co.smfl.second.dto.A006ResponseDto;
import jp.co.smfl.second.dto.A006ResponseInfo;
import jp.co.smfl.second.dto.A027Dto01;
import jp.co.smfl.second.dto.CropListDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.UpdateDateDto;
import jp.co.smfl.second.service.A006Service;
import jp.co.smfl.second.service.A027Service;
import jp.co.smfl.second.service.SecondService;
import jp.co.smfl.second.service.UpdateDateService;

/**
 * 概要： A006PopupController.java (契約内容照会ポップアップ) 
 * 作成者： wd807033 
 * 作成日: 2026/12/08 
 * 変更履歴：
 *   2026/12/08 wd807033 新規作成
 * 
 */
@RestController
@RequestMapping("/api/a006Popup")
public class A006PopupController extends BaseController {
	
	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	private A006Service a006Service;
	@Autowired
	private UpdateDateService updateDateservice;
	@Autowired
	private SystemInfoService systemInfoService;
	@Autowired
	private SecondService secondService;
//	@Autowired
//	private A027Service a027Service;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	@Autowired
	private SecondBizMonitor secondBizMonitor;
	
	List<BusinessMessage> businessErrors = new ArrayList<>();
	
	/**テーブルフラグ変数
	 * tableFlag = 1	テーブル利用可能
	 * tableFlag = 0	テーブル利用不可能
	 */
	int tableFlag;	

	/**
	 * 初期処理（既契約引用）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/init")
	public A006ResponseInfo selinit(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);

		A006ResponseDto a006ResponseDto = new A006ResponseDto();
		// ログイン情報
		LoginResponseDto loginInfo = a006RequestDto.getLoginInfo();

		// ユーザー権限チェック
		if (!permissionCheck(loginInfo, "mousikomi_INS")) {
			// 権限なし、エラーとする。
			// 共通エラー画面へ遷移
			return new A006ResponseInfo("GlobalError", "ERR03", null, null);
		}

		// 検索条件の設定
		A006Dto a006Dto = new A006Dto();

		// 画面のプルダウン項目はCTSにより設定され
		setCts(a006ResponseDto, loginInfo);

		// 支払完了予定月
		a006Dto.setKanryoNengetsu(SystemConstant.KANRYONENGETSU);

		String search_hojin = StringUtil.isBlank(a006RequestDto.getSearch_hojin())?"":a006RequestDto.getSearch_hojin();
		search_hojin = java.net.URLDecoder.decode(search_hojin, StandardCharsets.UTF_8);

		String search_denwa1 = StringUtil.isBlank(a006RequestDto.getSearch_denwa1())?"":a006RequestDto.getSearch_denwa1();
		String search_denwa2 = StringUtil.isBlank(a006RequestDto.getSearch_denwa2())?"":a006RequestDto.getSearch_denwa2();
		String search_denwa3 = StringUtil.isBlank(a006RequestDto.getSearch_denwa3())?"":a006RequestDto.getSearch_denwa3();
		// 法人名 <br>(全角カナ)
		search_hojin = AcosToPcUtility.acosToPc(search_hojin);
		a006Dto.setKnjKenkeinam(AcosToPcUtility.acosToPc(search_hojin));
		// 電話番号
		if (search_denwa1 != null) {
			search_denwa1 = search_denwa1.replaceAll(" ", "");
		}
		if (search_denwa2 != null) {
			search_denwa2 = search_denwa2.replaceAll(" ", "");
		}
		if (search_denwa3 != null) {
			search_denwa3 = search_denwa3.replaceAll(" ", "");
		}
		a006Dto.setAnkTelno1(search_denwa1);
		a006Dto.setAnkTelno2(search_denwa2);
		a006Dto.setAnkTelno3(search_denwa3);
		a006Dto.setAnkTelno(a006Dto.getAnkTelno1() + a006Dto.getAnkTelno2() + a006Dto.getAnkTelno3());

		String ankKohokbn = StringUtil.isBlank(a006RequestDto.getMowuSikomiKbSelect())?"":a006RequestDto.getMowuSikomiKbSelect();
		A027Dto01 a027Dto01 = a006RequestDto.getA027Dto01();
		a027Dto01.setMowuSikomiKbSelect(ankKohokbn);
		a006RequestDto.setA027Dto01(a027Dto01);

		String isContractFlg = StringUtil.isBlank(a006RequestDto.getIsContractFlg())?"":a006RequestDto.getIsContractFlg();
		a006Dto.setIsContractFlg(isContractFlg);

		// 引用ボタン表示
		a006ResponseDto.setFlag("1");
		a006Dto.setFlag("1");
		// サプライヤ本社コードを取得
		String anksplhonhancd = loginInfo.getAnkSplhonhancd();
		// サプライヤ営業所コード
		String anksplbuegycd = loginInfo.getAnkSplbuegycd();
		a006Dto.setSearchAnkSplCd13(anksplhonhancd + anksplbuegycd);
		List<String> searchAnkSplCd13List = Arrays.stream(a006Dto.getSearchAnkSplCd13().split(",")).map(String::trim).toList();
		a006Dto.setSearchAnkSplCd13List(searchAnkSplCd13List);

		// テーブル名前のリスト
		List<String> tableNameList = new ArrayList<String>();
		tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);
		tableFlag = secondService.IsDBEnale(tableNameList);

		// テーブル利用可能の場合
		List<A006Dto> items = null;
		if (tableFlag == 1) {
			items = a006Service.getSerachList(a006Dto, "SELINI");
		} // テーブル利用不可能能の場合
		else if (tableFlag == 0) {
			// テーブル利用不可能能の場合
			// 閉塞処理（WebServiceEnd）画面へ遷移
			return new A006ResponseInfo("dbUnable", null, null, null);
		}

		// 検索条件保持
		a006ResponseDto.setKanryoNengetsu(a006Dto.getKanryoNengetsu());
		a006ResponseDto.setKensakuKeiyakusyaName(a006Dto.getKensakuKeiyakusyaName());
		a006ResponseDto.setKnjTdkanji(a006Dto.getKnjTdkanji());
		a006ResponseDto.setKnjSkkanji(a006Dto.getKnjSkkanji());
		a006ResponseDto.setContractState(a006Dto.getContractState());
		if (!StringUtil.isBlank(a006RequestDto.getSearchData())) {
//		if (a006RequestDto.getSearchData() != null) {
			// searchDataは、画面からのフラグです、null以外の場合、検索結果を判断する。
			// searchDataResultは、1の場合、検索結果が存在する。
			if (items != null && items.size() > 0) {
				// 検索結果が存在する。
				a006ResponseDto.setSearchDataResult("1");
			} else {
				// 検索結果が存在しない。
				a006ResponseDto.setSearchDataResult("0");
			}
			// A027画面へ遷移
			return new A006ResponseInfo("A027", null, null, null);
		}

		// 検索条件と一致なデータがある場合
		if ((items != null) && (items.size() > 0)) {
			// DB UN1M057から電子注文利用可否を取得。
			List<String> searchSplCdList = Arrays.stream(a006Dto.getSearchAnkSplCd13().split(",")).map(String::trim).toList();
			boolean digitalOrderfileFlagIsON = a006Service.getDigitalOrderfileFlagIsON(searchSplCdList);

			// 1：電子注文利用＝可、0：電子注文利用＝不可
			String orderFileFlag = "0";

			if (digitalOrderfileFlagIsON) {
				orderFileFlag = "1";
			} else {
				// DB UN1M999にSECOMの本社CDを取得。
				List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");

				// 本社CD＝SECOMの本社CD場合、電子注文利用＝可。
				if (secomSplcdList.contains(anksplhonhancd)) {
					orderFileFlag = "1";
				}
			}
			logger.debug("popup init 電子注文flg=" + orderFileFlag);

			// 画面左肩の日付「YYYY/MM/DD 現在」表示フラグ(true日次、false週次)
			boolean ankTblksnymdShowFlg = false;

			Iterator<A006Dto> iterator = items.iterator();
			String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
			UpdateDateDto updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
			while (iterator.hasNext()) {
				a006Dto = iterator.next();
				// 契約年月日は西暦で表示する
				if (StringUtil.isBlank(a006Dto.getAnkKeiymd())) {
					a006Dto.setAnkKeiymd("");
				} else {
					a006Dto.setAnkKeiymd(DateUtil.formatDate(a006Dto.getAnkKeiymd(), DateUtil.getFormatString("0")));
				}

				// 電子注文利用可否フラグ
				a006Dto.setStoreDigitalorderfileFlag(orderFileFlag);
				// 法人場合check
				if (StringUtil.equals(a006Dto.getAnkKohokbn(), "0")
						|| StringUtil.equals(a006Dto.getAnkKohokbn(), "1")) {
					List<CropListDto> corpList = secondService.getCropList(anksplhonhancd, anksplbuegycd);
					if (!UtlElementConverterForNayose.checkCorpNm(corpList, a006Dto.getKnjKeinam())) {
						iterator.remove();
					}
				}
				if (!"0".equals(a006Dto.getAnkSecondRkbn())) {
					// true日次、false週次
					ankTblksnymdShowFlg = true;
				}
			}
			// true日次、false週次
			logger.debug("ankTblksnymdShowFlg=" + ankTblksnymdShowFlg);
			/**
			 * A:SECOND利用先(SECOND利用区分!=0) B:SECOND非利用先(SECOND利用区分=0) true: 全てA or
			 * A,B混在の場合、日次date(UN2M203.ANKTBLKSNYMD)を表示。 false:
			 * 全てBの場合、週次date(UN2M203.ANKTBLKSNYMD_WEEK)を表示。
			 */
			if (ankTblksnymdShowFlg) {
				a006ResponseDto
						.setAnkTblksnymd(DateUtil.getDateString(updateDateVO.getAnkTblKsnymd(), FastDateFormat.LONG));
			} else {
				a006ResponseDto.setAnkTblksnymd(
						DateUtil.getDateString(updateDateVO.getAnkTblKsnymdWeek(), FastDateFormat.LONG));
			}

			// CSVファイル出力権限チェック
			if ("1".equals(loginInfo.getIsSpecialUser())) {
				a006ResponseDto.setCsvFlag("1");
			}

			// 検索結果レコード件数
			a006ResponseDto.setItemsCount(items.size());
			// 表示件数
			a006ResponseDto.setPageSize(a006RequestDto.getMaxRows());
			// 総ページ数
			a006ResponseDto
					.setMaxPageCount((int) (((long) a006ResponseDto.getItemsCount() + a006ResponseDto.getPageSize() - 1)
							/ a006ResponseDto.getPageSize()));
			// 検索ページ(表示)
			a006ResponseDto.setPageCountNum(a006ResponseDto.getMaxPageCount() == 0 ? 1
					: Math.min(a006RequestDto.getSearchPage(), a006ResponseDto.getMaxPageCount()));
			// 表示開始ページ
			int fromIndex = (int) ((long) (a006ResponseDto.getPageCountNum() - 1) * a006ResponseDto.getPageSize());
			List<A006Dto> pageList;
			if (fromIndex >= a006ResponseDto.getItemsCount()) {
				pageList = Collections.emptyList();
			} else {
				int toIndex = Math.min(fromIndex + a006ResponseDto.getPageSize(), a006ResponseDto.getItemsCount());
				pageList = items.subList(fromIndex, toIndex);
			}
			a006ResponseDto.setA006List(pageList);
		} else {
			// 結果リストをnullに設定する
			a006ResponseDto.setA006List(null);
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage(MessageConstant.ERR543,
					MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR543)));
			return new A006ResponseInfo("A006Popup", null, businessErrors, a006ResponseDto);

		}

		secondBizMonitor.loadSecondBizAccessInfo(ipAddress, null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), null, "A006Popup", "契約内容一覧照会", "検索");

		return new A006ResponseInfo("A006Popup", null, null, a006ResponseDto);

	}

	/**
	 * 検索処理（既契約引用）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/sel")
	public A006ResponseInfo sel(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);

		List<BusinessMessage> businessErrors = new ArrayList<>();

		A006ResponseDto a006ResponseDto = new A006ResponseDto();
		// ログイン情報
		LoginResponseDto loginInfo = a006RequestDto.getLoginInfo();
		// 参照範囲区分
		String ankRange = loginInfo.getAnkRange();

		// 「契約照会」の権限をチェック
		if (!permissionCheck(loginInfo, "mousikomi_INS")) {
			// 権限なし、エラーとする。
			// 共通エラー画面へ遷移
			return new A006ResponseInfo("GlobalError", "ERR03", null, null);
		}

		// 検索条件の設定
		A006Dto a006Dto = a006RequestDto.getA006Dto();
		// サプライヤ本社コードを取得
		String anksplhonhancd = loginInfo.getAnkSplhonhancd();
		// サプライヤ営業所コード
		String anksplbuegycd = loginInfo.getAnkSplbuegycd();
		// 画面「サプライヤ検索」プルダウンに選択するCD
		// 例：002110000_SJ01,002110000_SJ02,002110000_SJ03
		String searchCD = a006RequestDto.getSelectedSplCd();
		logger.debug("***A006Popup　selectedCD=" + searchCD);
		boolean checkSearchStoreCD = false;
		// 「すべて」を選択、権限あり。
		if ("ALL".equals(searchCD)) {
			checkSearchStoreCD = true;
		} else {
			// 「サプライヤ検索」の全てコードを取得
			Object storeList = a006RequestDto.getStoreListCollectionSelect();
			if (null != storeList) {
				CTSDto[] storeListCTSVO = (CTSDto[]) storeList;
				List<String> allSplList = new ArrayList<String>();
				for (CTSDto ctsvo : storeListCTSVO) {
					allSplList.add(ctsvo.getElementID());
				}
				// 画面選択するサプライヤCD
				String[] searchCDArr = searchCD.split(",");
				for (String selectedCd : searchCDArr) {
					if (null != allSplList && allSplList.size() > 0) {
						if (allSplList.contains(selectedCd)) {
							checkSearchStoreCD = true;
						} else {
							// 選択するCDは権限範囲外、エラーとする。
							checkSearchStoreCD = false;
							break;
						}
					}
				}
			}
		}

		if (!checkSearchStoreCD) {
			logger.debug("セッションのSPLCD=" + anksplhonhancd + anksplbuegycd + ",selectedSplCd=" + searchCD);
			// 権限なし、エラーとする。
			// 共通エラー画面へ遷移
			return new A006ResponseInfo("GlobalError", "ERR03", null, null);
		}

		a006Dto.setFlag(a006RequestDto.getFlag());
		if ("00".equals(ankRange)) {
			// グループの場合、ログインする営業所のみを照会できる。
			// サプライヤ漢字名
			String knjstrnamn = loginInfo.getKnjstrnamn();

			List<CTSDto> list = new ArrayList<CTSDto>();
			CTSDto ctsvo = new CTSDto();
			ctsvo.setElementCode("");
			ctsvo.setElementID(anksplhonhancd + "_" + anksplbuegycd);
			// 部署CD+半角スペース+サプライヤ漢字名
			ctsvo.setElementName(anksplbuegycd + "　" + knjstrnamn);
			list.add(ctsvo);

			a006RequestDto.setStoreListCollectionSelect(systemInfoService.getCompanyStoresByStoreCode(list));

			// DB検索用9+4桁CD
			a006Dto.setSearchAnkSplCd13(anksplhonhancd + anksplbuegycd);
			List<String> searchAnkSplCd13List = Arrays.stream(a006Dto.getSearchAnkSplCd13().split(",")).map(String::trim).toList();
			a006Dto.setSearchAnkSplCd13List(searchAnkSplCd13List);

		} else {
			a006RequestDto
					.setStoreListCollectionSelect(systemInfoService.getAllCompanyStoresByStoreCode2(anksplhonhancd));
			// 「すべて」を選択
			if ("ALL".equals(searchCD)) {
				// 検索区分（searchAnkSplCd13）＝空の場合、すべてに検索
				a006Dto.setSearchAnkSplCd13("");
				a006Dto.setSearchAnkSplCd13List(new ArrayList<String>());
				// ログインする本社CDで検索
				a006Dto.setAnkSplhonhanCd(anksplhonhancd);

			} else {
				// 任意サプライヤ（複数も可能）で検索
				a006Dto.setSearchAnkSplCd13(a006Service.editSearchSplCdForDB(searchCD));
				List<String> searchAnkSplCd13List = Arrays.stream(a006Dto.getSearchAnkSplCd13().split(",")).map(String::trim).toList();
				a006Dto.setSearchAnkSplCd13List(searchAnkSplCd13List);
			}
		}
		a006ResponseDto.setStoreListCollectionSelect(a006RequestDto.getStoreListCollectionSelect());

		// 判定変更 契約者名 <br>(全角カナに変換)
		if ("1".equals(a006Dto.getFlag())) {
			// 契約者名 <br>(半角カナに変換)
			a006Dto.setKnjKenkeinam(AcosToPcUtility.acosToPc(a006Dto.getKnjKenkeinam()));
		} else {
			// 法人名 <br>(半角カナに変換)
			a006Dto.setKensakuKeiyakusyaName(AcosToPcUtility.acosToPc(a006Dto.getKensakuKeiyakusyaName()));
		}

		a006Dto.setAnkKentelno(a006Dto.getAnkTelno1() + a006Dto.getAnkTelno2() + a006Dto.getAnkTelno3());
		if (a006Dto.getAnkKentelno() != null) {
			a006Dto.setAnkKentelno(a006Dto.getAnkKentelno().replaceAll(" ", ""));
		}
		// 電子注文日検索条件,形式：YYYY/MM/DD -> YYYYMMDD
		if (!StringUtil.isEmpty(a006Dto.getOrderfileIssueDateFrom())) {
			a006Dto.setOrderfileIssueDateFrom(a006Dto.getOrderfileIssueDateFrom().replaceAll("/", ""));
		}
		if (!StringUtil.isEmpty(a006Dto.getOrderfileIssueDateTo())) {
			a006Dto.setOrderfileIssueDateTo(a006Dto.getOrderfileIssueDateTo().replaceAll("/", ""));
		}
		// 電子注文金額検索条件,形式：ZZZ,ZZZ,ZZ9 -> ZZZZZZZZ9
		if (!StringUtil.isEmpty(a006Dto.getOrderfileAmountFrom())) {
			a006Dto.setOrderfileAmountFrom(a006Dto.getOrderfileAmountFrom().replaceAll(",", ""));
		}
		if (!StringUtil.isEmpty(a006Dto.getOrderfileAmountTo())) {
			a006Dto.setOrderfileAmountTo(a006Dto.getOrderfileAmountTo().replaceAll(",", ""));
		}
		String digitalorderfileFlag = a006Dto.getStoreDigitalorderfileFlag();

		// SQL検索条件に保守料の有無(1：有、0：無)
		a006Dto.setSearchExists_mf("0");
		// 保守料検索条件,形式：ZZZ,ZZZ,ZZ9 -> ZZZZZZZZ9
		if (!StringUtil.isEmpty(a006Dto.getMf_subtotalFrom())) {
			a006Dto.setMf_subtotalFrom(a006Dto.getMf_subtotalFrom().replaceAll(",", ""));
			a006Dto.setSearchExists_mf("1");
		}
		if (!StringUtil.isEmpty(a006Dto.getMf_subtotalTo())) {
			a006Dto.setMf_subtotalTo(a006Dto.getMf_subtotalTo().replaceAll(",", ""));
			a006Dto.setSearchExists_mf("1");
		}

		// SQL検索条件に手数料の有無(1：有、0：無)
		a006Dto.setSearchExists_hdl("0");
		// 手数料検索条件,形式：ZZZ,ZZZ,ZZ9 -> ZZZZZZZZ9
		if (!StringUtil.isEmpty(a006Dto.getHdl_subtotalFrom())) {
			a006Dto.setHdl_subtotalFrom(a006Dto.getHdl_subtotalFrom().replaceAll(",", ""));
			a006Dto.setSearchExists_hdl("1");
		}
		if (!StringUtil.isEmpty(a006Dto.getHdl_subtotalTo())) {
			a006Dto.setHdl_subtotalTo(a006Dto.getHdl_subtotalTo().replaceAll(",", ""));
			a006Dto.setSearchExists_hdl("1");
		}

		// SQL検索条件に他請求の有無(1：有、0：無)
		a006Dto.setSearchExists_cxl("0");
		// 手数料検索条件,形式：ZZZ,ZZZ,ZZ9 -> ZZZZZZZZ9
		if (!StringUtil.isEmpty(a006Dto.getCxl_subtotalFrom())) {
			a006Dto.setCxl_subtotalFrom(a006Dto.getCxl_subtotalFrom().replaceAll(",", ""));
			a006Dto.setSearchExists_cxl("1");
		}
		if (!StringUtil.isEmpty(a006Dto.getCxl_subtotalTo())) {
			a006Dto.setCxl_subtotalTo(a006Dto.getCxl_subtotalTo().replaceAll(",", ""));
			a006Dto.setSearchExists_cxl("1");
		}

		// チェック
		String errFlag = "";
		errFlag = a006Service.checkErrorInput(a006Dto);
		// エラーになったら
		if ("1".equals(errFlag)) {
			// 結果をクリア
			a006ResponseDto.setA006List(null);
			// 契約照会モード
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage(MessageConstant.ERR082,
					addBusinessMessage(MessageConstant.ERR082,
							new String[] { String.valueOf(SystemConstant.MAX_ANKKENTELNO) },
							SystemConstant.Error_ANKKENTELNO)));
			return new A006ResponseInfo("A006Popup", null, businessErrors, null);
		}

		// テーブル名前のリスト
		List<String> tableNameList = new ArrayList<String>();
		// 既契約引用
		tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);
		tableFlag = secondService.IsDBEnale(tableNameList);

		// テーブル利用可能の場合
		List<A006Dto> items = null;
		if (tableFlag == 1) {
			// 検索実行
			a006Dto.setAnkTelno(a006Dto.getAnkTelno1() + a006Dto.getAnkTelno2() + a006Dto.getAnkTelno3());
			items = a006Service.getSerachList(a006Dto, "SEL");
		} // テーブル利用不可能能の場合
		else if (tableFlag == 0) {
			// 閉塞処理（WebServiceEnd）画面へ遷移
			return new A006ResponseInfo("dbUnable", null, null, null);
		}

		// 検索条件と一致なデータがある場合
		if ((items != null) && (items.size() > 0)) {
			// 画面左肩の日付「YYYY/MM/DD 現在」表示フラグ(true日次、false週次)
			boolean ankTblksnymdShowFlg = false;

			Iterator<A006Dto> iterator = items.iterator();

			String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");

			UpdateDateDto updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);

			while (iterator.hasNext()) {
				a006Dto = (A006Dto) iterator.next();
				// 契約年月日は西暦で表示する
				if (StringUtil.isBlank(a006Dto.getAnkKeiymd())) {
					a006Dto.setAnkKeiymd("");
				} else {
					a006Dto.setAnkKeiymd(DateUtil.formatDate(a006Dto.getAnkKeiymd(), DateUtil.getFormatString("0")));
				}
				a006Dto.setStoreDigitalorderfileFlag(digitalorderfileFlag);
				// 法人場合check
				if (StringUtil.equals(a006Dto.getAnkKohokbn(), "0")
						|| StringUtil.equals(a006Dto.getAnkKohokbn(), "1")) {
					List<CropListDto> corpList = secondService.getCropList(anksplhonhancd, anksplbuegycd);
					if (!UtlElementConverterForNayose.checkCorpNm(corpList, a006Dto.getKnjKeinam())) {
						a006Dto.setCropFlg("0");
					} else {
						a006Dto.setCropFlg("1");
					}

					// 既契約引用
					if ("1".equals(a006RequestDto.getFlag()) && "0".equals(a006Dto.getCropFlg())) {
						iterator.remove();
						// 0件の時エラーを表示しない
						if (items.size() <= 0) {
							businessErrors = new ArrayList<>();
							businessErrors.add(new BusinessMessage(MessageConstant.ERR543,
									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR543)));
							return new A006ResponseInfo("A006Popup", null, businessErrors, null);
						}
					}
				} else {
					a006Dto.setCropFlg("0");
				}
				if (!"0".equals(a006Dto.getAnkSecondRkbn())) {
					// true日次、false週次
					ankTblksnymdShowFlg = true;
				}
			}

			if (items.size() > 0) {
				// true日次、false週次
				logger.debug("ankTblksnymdShowFlg=" + ankTblksnymdShowFlg);
				/**
				 * A:SECOND利用先(SECOND利用区分!=0) B:SECOND非利用先(SECOND利用区分=0) true: 全てA or
				 * A,B混在の場合、日次date(UN2M203.ANKTBLKSNYMD)を表示。 false:
				 * 全てBの場合、週次date(UN2M203.ANKTBLKSNYMD_WEEK)を表示。
				 */
				if (ankTblksnymdShowFlg) {
					a006ResponseDto.setAnkTblksnymd(
							DateUtil.getDateString(updateDateVO.getAnkTblKsnymd(), FastDateFormat.LONG));
				} else {
					a006ResponseDto.setAnkTblksnymd(
							DateUtil.getDateString(updateDateVO.getAnkTblKsnymdWeek(), FastDateFormat.LONG));
				}

				// CSVファイル出力権限チェック
				if ("1".equals(loginInfo.getIsSpecialUser())) {
					a006ResponseDto.setCsvFlag("1");
				}

				// 検索結果レコード件数
				a006ResponseDto.setItemsCount(items.size());
				// 表示件数
				a006ResponseDto.setPageSize(a006RequestDto.getMaxRows());
				// 総ページ数
				a006ResponseDto.setMaxPageCount(
						(int) (((long) a006ResponseDto.getItemsCount() + a006ResponseDto.getPageSize() - 1)
								/ a006ResponseDto.getPageSize()));
				// 検索ページ(表示)
				a006ResponseDto.setPageCountNum(a006ResponseDto.getMaxPageCount() == 0 ? 1
						: Math.min(a006RequestDto.getSearchPage(), a006ResponseDto.getMaxPageCount()));
				// 表示開始ページ
				int fromIndex = (int) ((long) (a006ResponseDto.getPageCountNum() - 1) * a006ResponseDto.getPageSize());
				List<A006Dto> pageList;
				if (fromIndex >= a006ResponseDto.getItemsCount()) {
					pageList = Collections.emptyList();
				} else {
					int toIndex = Math.min(fromIndex + a006ResponseDto.getPageSize(), a006ResponseDto.getItemsCount());
					pageList = items.subList(fromIndex, toIndex);
				}
				a006ResponseDto.setA006List(pageList);

			} else {
				a006ResponseDto.setA006List(null);
				if (!"1".equals(a006ResponseDto.getFlag())) {
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage(MessageConstant.ERR065,
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR065)));
					return new A006ResponseInfo("A006Popup", null, businessErrors, null);
				}
			}
		} else {
			// 結果リストをnullに設定する
			a006ResponseDto.setA006List(null);
			// 引用契約照会モードの場合に、0件の時エラーを表示しない
			if ("1".equals(a006RequestDto.getFlag())) {
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage(MessageConstant.ERR543,
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR543)));
				return new A006ResponseInfo("A006Popup", null, businessErrors, null);
			} else {
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage(MessageConstant.ERR065,
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR065)));
				return new A006ResponseInfo("A006Popup", null, businessErrors, null);
			}
		}

		secondBizMonitor.loadSecondBizAccessInfo(ipAddress, null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), null, "A006Popup", "契約内容一覧照会", "検索");
		return new A006ResponseInfo("A006Popup", null, null, a006ResponseDto);

	}
	
	/**
	 * 引用（既契約引用）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/citation")
	public A006ResponseInfo citation(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(ipAddress, null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), null, "A006Popup", "契約内容一覧照会", "引用");
		
		A006ResponseDto a006ResponseDto = new A006ResponseDto();

		// CHKTIME 開始
		boolean timeflg = false;
		timeflg = DateUtil.isBelongRunTime(systemInfoService);
		a006ResponseDto.setState(true);
		if (!timeflg) {
			a006ResponseDto.setState(false);
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage(MessageConstant.ERR504,
					addAppMessage(MessageConstant.ERR504, new String[] { "" })));
			return new A006ResponseInfo("A006Popup", null, businessErrors, a006ResponseDto);
		}
		// CHKTIME 終了

		// CHK 開始
		A027Dto01 checkVO = new A027Dto01();
		// 顧客取引先番号
		checkVO.setAcc_cd(a006RequestDto.getCuspayNo());
		// 顧客取引先部署番号
		checkVO.setDepartmentCode(a006RequestDto.getCuspayDepNo());
		// 個人法人区分
		checkVO.setMowuSikomiKbSelect(a006RequestDto.getMowuSikomiKbSelect());
		// WebServiceへデータ送信し、WebServiceから値を取得する。
//		checkVO = a027Service.getDataFromWebService(checkVO);

		HashMap<String, Object> data = new HashMap<String, Object>();
		if (!StringUtil.equals("1", checkVO.getTimeFlg())) {
			data = a006Service.checkDataNotNull(checkVO);
			if (!(boolean) data.get("state")) {
				a006ResponseDto.setState(false);
				a006ResponseDto.setMsgflg("1");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage(String.valueOf(data.get("messageCode")),
						String.valueOf(data.get("message"))));
				return new A006ResponseInfo("A006Popup", null, businessErrors, a006ResponseDto);
			}
		} else {
			a006ResponseDto.setState(false);
			a006ResponseDto.setMsgflg("2");
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage(MessageConstant.ERR504,
					addAppMessage(MessageConstant.ERR504, new String[] { "" })));
			return new A006ResponseInfo("A006Popup", null, businessErrors, a006ResponseDto);
		}
		
		// WEB申込DtoをレスポンスのA006ResponseDtoに設定
		a006ResponseDto.setA027Dto01(checkVO);
		// A027画面へ遷移
		return new A006ResponseInfo("A027", null, null, a006ResponseDto);
		// CHK 終了
	}
	
	/**
	 * 注文書出力（既契約引用）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getOrderFileFlag")
	public A006ResponseInfo getOrderFileFlag(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		A006ResponseDto a006ResponseDto = new A006ResponseDto();
		// 画面選択するサプライヤCD
		String SearchStoreCD = a006RequestDto.getSearchStoreCD();
		logger.debug("SearchStoreCD=" + SearchStoreCD);
		// DB検索用条件を編集。
		String searchCd_DB = a006Service.editSearchSplCdForDB(SearchStoreCD);
		List<String> searchSplCdList = Arrays.stream(searchCd_DB.split(",")).map(String::trim).toList();
		// 選択するCDにより、DB UN1M057から電子注文利用可否を取得。
		boolean digitalOrderfileFlagIsON = a006Service.getDigitalOrderfileFlagIsON(searchSplCdList);
		// 1：電子注文利用＝可、0：電子注文利用＝不可
		String orderFileFlag = "0";
		if (digitalOrderfileFlagIsON) {
			orderFileFlag = "1";
		} else {
			// DB UN1M999にSECOMの本社CDを取得。
			List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");
			// 「サプライヤ検索」の選択範囲は同一本社内のため、選択する本社CDは任意レコードの先頭9桁でOK。
			String searchCDRecordFirst = SearchStoreCD.split(",")[0];
			// 本社CD＝SECOMの本社CD場合、電子注文利用＝可。
			if (secomSplcdList.contains((searchCDRecordFirst.split("_"))[0])) {
				orderFileFlag = "1";
			}
		}
		a006ResponseDto.setOrderFileFlag(orderFileFlag);
		return new A006ResponseInfo("A006Popup", null, null, a006ResponseDto);
	}
	
	/**
	 * 注文書出力（既契約引用）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getDigitalorderfileId")
	public A006ResponseInfo getDigitalorderfileId(@RequestBody A006RequestDto a006RequestDto,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		A006ResponseDto a006ResponseDto = new A006ResponseDto();
		String aplNo = a006RequestDto.getAplNo();
		String digitalorderfileId = a006Service.getDigitalorderfileId(aplNo);
		if (StringUtil.isBlank(digitalorderfileId)) {
			a006ResponseDto.setState(false);
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage(MessageConstant.ERR579,
					addAppMessage(MessageConstant.ERR579, new String[] { "" })));
			return new A006ResponseInfo("A006Popup", null, businessErrors, a006ResponseDto);
		}
		a006ResponseDto.setDigitalorderfileId(digitalorderfileId);
		a006ResponseDto.setState(true);
		return new A006ResponseInfo("A006Popup", null, null, a006ResponseDto);
	}
	
	/**
	 * 画面のプルダウン項目はCTSにより設定され
	 * 
	 * @param a006ResponseDto
	 * @param loginInfo
	 */
	private void setCts(A006ResponseDto a006ResponseDto, LoginResponseDto loginInfo) {
		// 画面のプルダウン項目はCTSにより設定され
		// 完了予定月
		a006ResponseDto.setKanryoNengetsuCollectionSelect(systemInfoService.getALLElements(SystemConstant.LIST_KANRYONENGETSU));
		// 都道府県
		a006ResponseDto.setKnjTdkanjiCollectionSelect(systemInfoService.getKnjtdkanjiList());
		// ステータス
		a006ResponseDto.setStateListCollectionSelect(systemInfoService.getStateListForContractSearch());
		// 電子契約区分
		a006ResponseDto.setDigitalcontractListCollectionSelect(systemInfoService.getALLElements(SystemConstant.LIST_DIGITALCONTRACT));
		// 電子注文区分
		a006ResponseDto.setDigitalorderfileListCollectionSelect(systemInfoService.getALLElements(SystemConstant.LIST_DIGITALORDERFILE));
		// 参照範囲区分
		String ankRange = loginInfo.getAnkRange();
		// サプライヤ本社コード
		String ankSplhonhancd = loginInfo.getAnkSplhonhancd();
		// サプライヤ営業所コード
		String ankSplbuegycd = loginInfo.getAnkSplbuegycd();

		// サプライヤ検索
		if ("00".equals(ankRange)) {
			// サプライヤ漢字名
			String knjstrnamn = loginInfo.getKnjstrnamn();
			List<CTSDto> list = new ArrayList<CTSDto>();
			CTSDto ctsvo = new CTSDto();
			ctsvo.setElementCode("");
			ctsvo.setElementID(ankSplhonhancd + "_" + ankSplbuegycd);
			// 部署CD+半角スペース+サプライヤ漢字名
			ctsvo.setElementName(ankSplbuegycd + "　" + knjstrnamn);
			list.add(ctsvo);
			a006ResponseDto.setStoreListCollectionSelect(systemInfoService.getCompanyStoresByStoreCode(list));

		} else {
			a006ResponseDto
					.setStoreListCollectionSelect(systemInfoService.getAllCompanyStoresByStoreCode2(ankSplhonhancd));
		}
		// ログインサプライヤCDは契約データがあるフラグ。1：契約ある、0：契約なし。
		String loginCD_hasKeiyaku = "0";
		CTSDto[] storeList = a006ResponseDto.getStoreListCollectionSelect();
		if (null != storeList) {
			for (CTSDto ctsvo : (CTSDto[]) storeList) {
				if (!"ALL".equals(ctsvo.getElementID())
						&& (ankSplhonhancd + "_" + ankSplbuegycd).equals(ctsvo.getElementID())) {
					loginCD_hasKeiyaku = "1";
				}
			}
		}
		logger.debug("Login契約有無(1:有)=" + loginCD_hasKeiyaku);
		logger.debug("storeList=" + storeList.length);
		a006ResponseDto.setLoginCD_hasKeiyaku(loginCD_hasKeiyaku);
		// 部署選択リストの件数
		a006ResponseDto.setStoreListSize(String.valueOf(storeList.length));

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
				ipString.append("" + perId.trim() + ",");
			}
		}
		return ipString.substring(0, ipString.length() - 1);
	}

}
