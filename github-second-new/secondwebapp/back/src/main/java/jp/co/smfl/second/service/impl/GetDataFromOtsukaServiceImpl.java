package jp.co.smfl.second.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jp.co.smfl.base.constant.ErrorCodeConstants;
import jp.co.smfl.base.constant.OtsukaConstants;
import jp.co.smfl.base.service.CommonSystemService;
import jp.co.smfl.base.util.CommonStringUtil;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.second.dto.GetDataFromOtsukaReqDto;
import jp.co.smfl.second.dto.GetDataFromOtsukaDto;
import jp.co.smfl.second.service.GetDataFromOtsukaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 大塚商会与信依頼データ取込同期処理サービス実装クラス
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class GetDataFromOtsukaServiceImpl implements GetDataFromOtsukaService {

    private final CommonSystemService commonSystemService;
    private final OtsukaExternalAdapter externalAdapter;
    private final CheckOtsukaDataSendToESBServiceImpl checkOtsukaEsbService;

    /**
     * ステップ1からステップ7までの取込処理を実行し応答用JavaScriptを返却する
     * @param reqDto 大塚商会与信依頼リクエストDTO
     * @param clientIp クライアントIPアドレス
     * @return 応答用JavaScript文字列
     */
    @Override
    public String executeOtsukaIntake(GetDataFromOtsukaReqDto reqDto, String clientIp) {
        log.info("Step 1: Checking IP firewall for clientIp={}", clientIp);

        // ステップ1 IPファイアウォールチェック
        if (commonSystemService.isBlockedByIpFirewall(clientIp, "IP_FIREWALL")) {
            log.warn("Step 1: Request blocked by IP firewall. clientIp={}", clientIp);
            return "";
        }

        String ngScript = CommonStringUtil.nullToBlank(reqDto.getNgJavaScript());
        String okScript = CommonStringUtil.nullToBlank(reqDto.getOkJavaScript());

        // ステップ2 DBテーブルロック状態チェック
        log.info("Step 2: Checking DB table lock status.");
        if (!commonSystemService.isTablesEnabled(List.of("UN1M013", "UN2M004"))) {
            log.warn("Step 2: Otsuka intake tables are locked. Returning NG_JAVA_SCRIPT.");
            return ngScript;
        }

        // ステップ4 DTOからVOへの変換およびマスタコード補完
        log.info("Step 4: Mapping DTO to VO and enriching master data.");
        GetDataFromOtsukaDto vo = mapAndEnrichVo(reqDto);
        boolean isHoujin = OtsukaConstants.HOJIN_KUBUN_HOJIN.equals(vo.getHojinid());

        // ステップ5 第1段階バリデーション
        log.info("Step 5: Running Stage 1 byte-length and numeric validation.");
        List<String> errorMessages = new ArrayList<>();
        if (!checkOtsukaVo(vo, errorMessages)) {
            log.error("Step 5: Validation failed. iraino={}", vo.getIraino());
            String safeIraiNo = CommonStringUtil.byteLengthWin31J(vo.getIraino()) <= 8 ? vo.getIraino() : "";
            commonSystemService.logErrorsAndNotify(
                    "",
                    safeIraiNo,
                    "与信依頼データ取込処理",
                    "第1段階バリデーションエラー",
                    errorMessages,
                    OtsukaConstants.MAIL_ADMIN,
                    "与信調査依頼データ取込失敗（管理No.：" + vo.getIraino() + "）"
            );
            return ngScript;
        }

        // ステップ6 大塚商会申込情報テーブルへの登録
        log.info("Step 6: Registering application into UN1M013.");
        vo.setSendesbflg(OtsukaConstants.ESB_UNSENT);
        vo.setErrorflg(OtsukaConstants.ERR_NONE);
        if (OtsukaConstants.HENKOU_MODIFY.equals(vo.getIraiShinki())) {
            vo.setSeirino(externalAdapter.findSeirinoByLastIraiNo(vo.getLastiraino()));
        }

        int insertCount = externalAdapter.insertIntoUN1M013(vo);
        if (insertCount <= 0) {
            log.error("Step 6: Failed to insert into UN1M013. iraino={}", vo.getIraino());
            commonSystemService.logErrorsAndNotify(
                    "",
                    vo.getIraino(),
                    "与信依頼データ取込処理",
                    "DB登録エラー",
                    List.of(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_DB_INSERT)),
                    OtsukaConstants.MAIL_ADMIN,
                    "与信調査依頼データ取込失敗（管理No.：" + vo.getIraino() + "）"
            );
            return ngScript;
        }

        // ステップ7 非同期バックグラウンド処理の起動
        log.info("Step 7: Triggering @Async background task. iraino={}, isHoujin={}", vo.getIraino(), isHoujin);
        checkOtsukaEsbService.processAsync(vo, isHoujin);

        return okScript;
    }

    /**
     * リクエストDTOを内部VOへ変換し法人案件の場合はマスタ情報を補完する
     * @param dto リクエストDTO
     * @return 補完済VO
     */
    private GetDataFromOtsukaDto mapAndEnrichVo(GetDataFromOtsukaReqDto dto) {
        GetDataFromOtsukaDto vo = new GetDataFromOtsukaDto();
        vo.setVenddeptcd(CommonStringUtil.nullToBlank(dto.getVendDepCd()));
        vo.setVenddeptnm(CommonStringUtil.nullToBlank(dto.getVendDepNm()));
        vo.setVendtantonm(CommonStringUtil.nullToBlank(dto.getVendTantoNm()));
        vo.setVendtantonmkn(CommonStringUtil.nullToBlank(dto.getVendTantoNmKn()));
        vo.setVendtelno(CommonStringUtil.nullToBlank(dto.getVendTelNo()));
        vo.setVendfaxno(CommonStringUtil.nullToBlank(dto.getVendFaxNo()));
        vo.setIraino(CommonStringUtil.nullToBlank(dto.getVendIraiNo()));
        vo.setKeiyakukbn(CommonStringUtil.nullToBlank(dto.getKeiyakuKbn()));
        vo.setVendamt(CommonStringUtil.nullToBlank(dto.getVendAmt()));
        vo.setMonlamt(CommonStringUtil.nullToBlank(dto.getMonLamt()));
        vo.setCalckbn(CommonStringUtil.nullToBlank(dto.getCalcKbn()));
        vo.setContmons(CommonStringUtil.nullToBlank(dto.getContMons()));
        vo.setBukkentype(CommonStringUtil.nullToBlank(dto.getBukkenType()));
        vo.setBukkennm(CommonStringUtil.nullToBlank(dto.getBukkenNm()));
        vo.setCancelcontsn(CommonStringUtil.nullToBlank(dto.getCancelContSn()));
        vo.setCancelcontkbn(CommonStringUtil.nullToBlank(dto.getCancelContKbn()));
        vo.setCancelcontdt(CommonStringUtil.nullToBlank(dto.getCancelContDt()));
        vo.setCancelinfo1(CommonStringUtil.nullToBlank(dto.getCancelInfo1()));
        vo.setCancelinfo2(CommonStringUtil.nullToBlank(dto.getCancelInfo2()));
        vo.setCancelinfo3(CommonStringUtil.nullToBlank(dto.getCancelInfo3()));
        vo.setCancelinfo4(CommonStringUtil.nullToBlank(dto.getCancelInfo4()));
        vo.setCancelinfo5(CommonStringUtil.nullToBlank(dto.getCancelInfo5()));
        vo.setCancelinfo6(CommonStringUtil.nullToBlank(dto.getCancelInfo6()));
        vo.setCancelinfo7(CommonStringUtil.nullToBlank(dto.getCancelInfo7()));
        vo.setInfovendor(CommonStringUtil.nullToBlank(dto.getInfoVendor()));
        vo.setHojinid(CommonStringUtil.nullToBlank(dto.getHojinId()));
        vo.setMaeatokbn(CommonStringUtil.nullToBlank(dto.getMaeAtoKbn()));
        vo.setHoujinkaku(CommonStringUtil.nullToBlank(dto.getHojinkaku()));
        vo.setChosanm(CommonStringUtil.nullToBlank(dto.getChosaNm()));
        vo.setChosanmkn(CommonStringUtil.nullToBlank(dto.getChosaNmKn()));
        vo.setKigyono(CommonStringUtil.nullToBlank(dto.getKigyoNo()));
        vo.setZipcd(CommonStringUtil.nullToBlank(dto.getZipCd()));
        vo.setAddrikanm(CommonStringUtil.nullToBlank(dto.getAddrIkaNm()));
        vo.setSetchiaddrikanm(vo.getAddrikanm());
        vo.setTelno(CommonStringUtil.nullToBlank(dto.getTelNo()));
        vo.setGyoshunm(CommonStringUtil.nullToBlank(dto.getGyoshuNm()));
        vo.setGyorekiyears(CommonStringUtil.nullToBlank(dto.getGyorekiYears()));
        vo.setSetsuritsudt(CommonStringUtil.nullToBlank(dto.getSetsuritsuDt()));
        vo.setEmployee(CommonStringUtil.nullToBlank(dto.getEmployee()));
        vo.setOkjavascript(CommonStringUtil.nullToBlank(dto.getOkJavaScript()));
        vo.setNgjavascript(CommonStringUtil.nullToBlank(dto.getNgJavaScript()));
        vo.setHenkousn(CommonStringUtil.nullToBlank(dto.getHenkouSn()));
        vo.setLastiraino(CommonStringUtil.nullToBlank(dto.getLastIraiNo()));

        boolean isModify = !OtsukaConstants.HENKOU_CREATE.equals(vo.getHenkousn()) && StringUtils.hasText(vo.getLastiraino());
        vo.setIraiShinki(isModify ? OtsukaConstants.HENKOU_MODIFY : OtsukaConstants.HENKOU_CREATE);

        if (OtsukaConstants.HOJIN_KUBUN_HOJIN.equals(vo.getHojinid())) {
            externalAdapter.enrichMisekaMaster(vo);
            externalAdapter.enrichHukkenMaster(vo);
            externalAdapter.enrichHoujinMaster(vo);
            externalAdapter.enrichAddressCodes(vo);
        }

        return vo;
    }

    /**
     * 必須項目・Windows-31Jバイト長・数値形式の第1段階チェックを行う
     * @param vo 検証対象VO
     * @param errorMessages エラーメッセージ格納リスト
     * @return 検証正常の場合true
     */
    private boolean checkOtsukaVo(GetDataFromOtsukaDto vo, List<String> errorMessages) {
        if (!StringUtils.hasText(vo.getIraino())) {
            // 調査依頼管理№必須チェック
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_REQUIRED, "調査依頼管理№"));
        }
        // 調査依頼管理№（VEND_IRAI_NO）
        checkLength("調査依頼管理№", vo.getIraino(), 8, errorMessages);
        // 初回依頼管理№（LAST_IRAI_NO）
        checkLength("初回依頼管理№", vo.getLastiraino(), 8, errorMessages);
        // 変更区分（HENKOU_SN）
        checkLength("変更区分", vo.getHenkousn(), 1, errorMessages);
        // 店課コード（VEND_DEP_CD）
        checkLength("店課コード", vo.getVenddeptcd(), 10, errorMessages);
        // 担当者名漢字（VEND_TANTO_NM）
        checkLength("担当者名（漢字）", vo.getVendtantonm(), 16, errorMessages);
        // 担当者名カナ（VEND_TANTO_NM_KN）
        checkLength("担当者名（カナ）", vo.getVendtantonmkn(), 16, errorMessages);
        // 担当者TEL（VEND_TEL_NO）
        checkLength("担当者TEL", vo.getVendtelno(), 20, errorMessages);
        // 契約区分（KEIYAKU_KBN）
        checkLength("契約区分", vo.getKeiyakukbn(), 1, errorMessages);
        // 担当者FAX（VEND_FAX_NO）
        checkLength("担当者FAX", vo.getVendfaxno(), 20, errorMessages);
        // 購入額物件価格（VEND_AMT）
		checkNumber("購入額（物件価格）", vo.getVendamt(), 11, errorMessages);
		// リース料月額（MON_LAMT）
		checkNumber("リース料（月額）", vo.getMonlamt(), 11, errorMessages);
		// 計算指定区分（CALC_KBN）
		checkLength("計算指定区分", vo.getCalckbn(), 1, errorMessages);
		// リース期間（CONT_MONS）
		checkNumber("リース期間", vo.getContmons(), 3, errorMessages);
		// 物件種類（BUKKEN_TYPE）
		checkLength("物件種類", vo.getBukkentype(), 30, errorMessages);
		// 物件名（BUKKEN_NM）
		checkLength("物件名", vo.getBukkennm(), 50, errorMessages);
		// 解約レベルアップサイン（CANCEL_CONT_SN）
		checkLength("解約レベルアップサイン", vo.getCancelcontsn(), 1, errorMessages);
		// 解約区分（CANCEL_CONT_KBN）
		checkLength("解約区分", vo.getCancelcontkbn(), 1, errorMessages);
		// 解約予定日（CANCEL_CONT_DT）
		checkLength("解約予定日", vo.getCancelcontdt(), 8, errorMessages);
		// 解約情報1（CANCEL_INFO_1）
		checkLength("解約情報1", vo.getCancelinfo1(), 20, errorMessages);
		// 解約情報2（CANCEL_INFO_2）
		checkLength("解約情報2", vo.getCancelinfo2(), 20, errorMessages);
		// 解約情報3（CANCEL_INFO_3）
		checkLength("解約情報3", vo.getCancelinfo3(), 20, errorMessages);
		// 解約情報4（CANCEL_INFO_4）
		checkLength("解約情報4", vo.getCancelinfo4(), 20, errorMessages);
		// 解約情報5（CANCEL_INFO_5）
		checkNumber("解約情報5", vo.getCancelinfo5(), 20, errorMessages);
		// 解約情報6（CANCEL_INFO_6）
		checkNumber("解約情報6", vo.getCancelinfo6(), 20, errorMessages);
		// 解約情報7（CANCEL_INFO_7）
		checkLength("解約情報7", vo.getCancelinfo7(), 20, errorMessages);
		// 連絡事項（INFO_VENDOR）
		checkLength("連絡事項", vo.getInfovendor(), 200, errorMessages);
		// 法人個人区分（HOJIN_ID）
		checkLength("法人個人区分", vo.getHojinid(), 1, errorMessages);
		// 法人格前後区分（MAE_ATO_KBN）
		checkLength("法人格前後区分", vo.getMaeatokbn(), 1, errorMessages);
		// 契約先法人格（HOJINKAKU）
		checkLength("契約先法人格", vo.getHoujinkaku(), 14, errorMessages);
		// 契約先名漢字（CHOSA_NM）
		checkLength("契約先名（法人格除く）", vo.getChosanm(), 60, errorMessages);
		// 契約先名カナ（CHOSA_NM_KN）
		checkLength("契約先名（法人格除く・カナ）", vo.getChosanmkn(), 60, errorMessages);
		// TDB企業番号（KIGYO_NO）
		checkLength("TDB企業番号", vo.getKigyono(), 9, errorMessages);
		// 郵便番号（ZIP_CD）
		checkLength("郵便番号", vo.getZipcd(), 7, errorMessages);
		// 市区町村以下名漢字（ADDR_IKA_NM）
		checkLength("市区町村以下名（漢字）", vo.getAddrikanm(), 200, errorMessages);
		// 電話番号（TEL_NO）
		checkLength("電話番号", vo.getTelno(), 20, errorMessages);
		// 業種名（GYOSHU_NM）
		checkLength("業種名", vo.getGyoshunm(), 30, errorMessages);
		// 業歴（GYOREKI_YEARS）
		checkNumber("業歴", vo.getGyorekiyears(), 4, errorMessages);
		// 設立年月（SETSURITSU_DT）
		checkLength("設立年月", vo.getSetsuritsudt(), 8, errorMessages);
		// 従業員数（EMPLOYEE）
		checkNumber("従業員数", vo.getEmployee(), 7, errorMessages);
		// NG時JavaScript（NG_JAVA_SCRIPT）
		checkLength("NG時JavaScript", vo.getNgjavascript(), 256, errorMessages);
		// OK時JavaScript（OK_JAVA_SCRIPT）
		checkLength("OK時JavaScript", vo.getOkjavascript(), 256, errorMessages);
		return errorMessages.isEmpty();
	}

	/**
	 * Windows-31Jでの最大バイト数超過を検証する
	 * @param fieldLabel    項目論理名
	 * @param src           検証対象文字列
	 * @param maxLength     最大バイト数
	 * @param errorMessages エラーメッセージ格納リスト
	 */
	private void checkLength(String fieldLabel, String src, int maxLength, List<String> errorMessages) {
		if (StringUtils.hasText(src) && CommonStringUtil.byteLengthWin31J(src) > maxLength) {
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_MAX_BYTES, fieldLabel, maxLength, src));
		}
	}

	/**
	 * 数値形式および最大バイト数を検証する
	 * @param fieldLabel    項目論理名
	 * @param src           検証対象文字列
	 * @param maxLength     最大バイト数
	 * @param errorMessages エラーメッセージ格納リスト
	 */
	private void checkNumber(String fieldLabel, String src, int maxLength, List<String> errorMessages) {
		if (!StringUtils.hasText(src)) {
			return;
		}
		if (CommonStringUtil.byteLengthWin31J(src) > maxLength) {
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_MAX_BYTES, fieldLabel, maxLength, src));
			return;
		}
		try {
			new BigDecimal(src);
		} catch (NumberFormatException e) {
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_NUMERIC, fieldLabel, src));
		}
	}
}