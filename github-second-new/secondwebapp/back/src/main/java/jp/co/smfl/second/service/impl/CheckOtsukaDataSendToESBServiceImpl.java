package jp.co.smfl.second.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jp.co.smfl.base.constant.ErrorCodeConstants;
import jp.co.smfl.base.constant.OtsukaConstants;
import jp.co.smfl.base.service.CommonSystemService;
import jp.co.smfl.base.util.CommonStringUtil;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.second.dto.GetDataFromOtsukaDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 大塚商会与信依頼データ第2段階検証およびESB非同期送信サービス実装クラス
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CheckOtsukaDataSendToESBServiceImpl {

    private final CommonSystemService commonSystemService;
    private final OtsukaExternalAdapter externalAdapter;

    /**
     * 非同期スレッドで法人案件の整合性チェックおよびESB送信または個人案件のNG返信を実行する
     * @param vo 大塚商会与信依頼VO
     * @param isHoujin 法人フラグ
     */
    @Async
    public void processAsync(GetDataFromOtsukaDto vo, boolean isHoujin) {
        log.info("Step 7 [Async] started on thread={}, iraino={}, isHoujin={}", Thread.currentThread().getName(),
                vo.getIraino(), isHoujin);

        try {
            // 個人案件の場合は審査結果NG登録および大塚コールバックを実行する
            if (!isHoujin) {
                externalAdapter.executeIndividualNgCallback(vo);
                return;
            }

            // 法人案件の第2段階業務整合性チェックを実行する
            List<String> errorMessages = new ArrayList<>();
            if (!checkOtsukaRequestData(vo, errorMessages)) {
                log.error("Step 7 [Async] Stage 2 validation failed. iraino={}", vo.getIraino());
                vo.setErrorflg(OtsukaConstants.ERR_VALIDATION);
                externalAdapter.updateUn1m013Status(vo, false);
                commonSystemService.logErrorsAndNotify(
                        String.valueOf(vo.getNumseq()),
                        vo.getIraino(),
                        "大塚データ整合性チェック",
                        "整合性チェック失敗",
                        errorMessages,
                        OtsukaConstants.MAIL_SALES_ISR_ADMIN,
                        "【要対応・大塚連携】 管理No.：" + vo.getIraino()
                );
                return;
            }

            // ESB送信中フラグを設定しDBを更新する
            vo.setSendesbflg(OtsukaConstants.SEND_ESBFLG_1);
            externalAdapter.updateUn1m013Status(vo, false);

            // ESB申込登録Webサービスを呼び出す
            boolean esbSuccess = externalAdapter.callEsbAplReg(vo);

            if (esbSuccess) {
                vo.setSendesbflg(OtsukaConstants.SEND_ESBFLG_2);
                externalAdapter.updateUn1m013Status(vo, true);
                log.info("Step 7 [Async] ESB transmission succeeded. iraino={}", vo.getIraino());
            } else {
                vo.setErrorflg(OtsukaConstants.ERR_ESB);
                vo.setSendesbflg(OtsukaConstants.SEND_ESBFLG_9);
                externalAdapter.updateUn1m013Status(vo, false);
                commonSystemService.logErrorsAndNotify(
                        String.valueOf(vo.getNumseq()),
                        vo.getIraino(),
                        "ＥＳＢへ送信処理",
                        "ＥＳＢ送信失敗",
                        List.of(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_ESB_CALL_FAILED)),
                        OtsukaConstants.MAIL_ADMIN,
                        "与信調査依頼データESBへ送信失敗（管理No.：" + vo.getIraino() + "）"
                );
            }
        } catch (Exception e) {
            log.error("Step 7 [Async] unexpected error for iraino={}", vo.getIraino(), e);
            commonSystemService.logErrorsAndNotify(
                    String.valueOf(vo.getNumseq()),
                    vo.getIraino(),
                    "与信依頼データ取込処理",
                    "受信データ取込エラー",
                    List.of(e.toString()),
                    isHoujin ? OtsukaConstants.MAIL_ADMIN : null,
                    isHoujin ? "与信データ取込処理調査依頼" : null
            );
        }
    }

    /**
     * ESB送信前の業務整合性および重複チェックを行う
     * @param vo 検証対象VO
     * @param errorMessages エラーメッセージ格納リスト
     * @return 検証正常の場合true
     */
    private boolean checkOtsukaRequestData(GetDataFromOtsukaDto vo, List<String> errorMessages) {
        boolean checkFlg = true;

        // ITO既存申込重複チェック
        if (StringUtils.hasText(vo.getTelno()) && StringUtils.hasText(vo.getAnkhinban1())) {
            String telNoNoHyphen = vo.getTelno().replace("-", "");
            List<String> modelCodes = new ArrayList<>();
            if (vo.getAnkhinban1().length() >= 3) {
                modelCodes.add(vo.getAnkhinban1().substring(0, 3));
            }
            if (StringUtils.hasText(vo.getAnkhinban2()) && vo.getAnkhinban2().length() >= 3) {
                modelCodes.add(vo.getAnkhinban2().substring(0, 3));
            }
            String existAplNo = externalAdapter.findExistingItoAplNo(telNoNoHyphen, modelCodes);
            if (StringUtils.hasText(existAplNo)) {
                errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_ITO_DUP, existAplNo));
                return false;
            }
        }

        // 大塚商会申込情報テーブル内IRAINO重複チェック
        if (StringUtils.hasText(vo.getIraino()) && externalAdapter.countOtsukaRequestByIraiNo(vo.getIraino()) >= 2) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_IRAINO_DUP));
        }

        // 新規区分と変更区分の整合性チェック
        if (OtsukaConstants.HENKOU_MODIFY.equals(vo.getHenkousn()) && StringUtils.hasText(vo.getLastiraino())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_HENKOU_MODIFY));
        }
        if (!StringUtils.hasText(vo.getHenkousn()) && StringUtils.hasText(vo.getLastiraino())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_HENKOU_MODIFY));
        }
        if (!OtsukaConstants.HENKOU_CREATE.equals(vo.getHenkousn()) && StringUtils.hasText(vo.getLastiraino())
                && !StringUtils.hasText(vo.getSeirino())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_HENKOU_NO_SEIRINO));
        }
        if (StringUtils.hasText(vo.getHenkousn())
                && !Arrays.asList(OtsukaConstants.HENKOU_CREATE, OtsukaConstants.HENKOU_MODIFY).contains(vo.getHenkousn())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_HENKOU_INVALID));
        }

        // 店課およびサプライヤマッピングチェック
        if (!StringUtils.hasText(vo.getVenddeptcd())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_VEND_DEP_REQ));
        }
        if (!StringUtils.hasText(vo.getAnksplhonhancd()) || !StringUtils.hasText(vo.getAnksplbuegycd())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_VEND_DEP_MAP));
        }
        if (!StringUtils.hasText(vo.getVendtantonm())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_VEND_TANTO_REQ));
        }

        // 契約区分および金額とリース期間チェック
        if (!OtsukaConstants.KEIYAKUKBN_OTSUKA_LEASE.equals(vo.getKeiyakukbn())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_KEIYAKU_LEASE));
        }
        if (StringUtils.hasText(vo.getMonlamt()) && vo.getMonlamt().length() > 10) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_MONLAMT_LEN));
        }
        if (StringUtils.hasText(vo.getVendamt()) && vo.getVendamt().length() > 10) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_VENDAMT_LEN));
        }
        if (!StringUtils.hasText(vo.getMonlamt()) && !StringUtils.hasText(vo.getVendamt())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_AMT_BOTH_EMPTY));
        }
        if (!StringUtils.hasText(vo.getContmons())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_CONTMONS_REQ));
        } else {
            try {
                if (Integer.parseInt(vo.getContmons()) * 12 > 120) {
                    checkFlg = false;
                    errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_CONTMONS_OVER));
                }
            } catch (NumberFormatException e) {
                checkFlg = false;
                errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_CONTMONS_OVER));
            }
        }

        // 物件種類および法人格と郵便番号マッピングチェック
        if (!StringUtils.hasText(vo.getBukkentype())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_BUKKEN_REQ));
        }
        if (!StringUtils.hasText(vo.getAnkhinban1())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_BUKKEN_MAP));
        }
        if (!StringUtils.hasText(vo.getHoujinkaku())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_HOUJIN_REQ));
        }
        if (!StringUtils.hasText(vo.getSecondhoujin())) {
            checkFlg = false;
            errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_HOUJIN_MAP));
        }
		if (!StringUtils.hasText(vo.getZipcd())) {
			checkFlg = false;
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_ZIP_REQ));
		}
		if (StringUtils.hasText(vo.getAddressMappingErrmsg())) {
			checkFlg = false;
			errorMessages.add(vo.getAddressMappingErrmsg());
		}
		if (!StringUtils.hasText(vo.getCntorknjtdcd())) {
			checkFlg = false;
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_ZIP_PREF));
		}
		if (!StringUtils.hasText(vo.getCntorankshikucd())) {
			checkFlg = false;
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_ZIP_CITY));
		}
		// 契約先名および住所と電話番号とTDBコードチェック
		if (!StringUtils.hasText(vo.getChosanm())) {
			checkFlg = false;
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_CHOSA_NM_REQ));
		}
		if (!StringUtils.hasText(vo.getChosanmkn())) {
			checkFlg = false;
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_CHOSA_KN_REQ));
		}
		if (!StringUtils.hasText(vo.getAddrikanm())) {
			checkFlg = false;
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_ADDR_REQ));
		}
		if (!StringUtils.hasText(vo.getTelno())) {
			checkFlg = false;
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_TEL_REQ));
		} else if (!CommonStringUtil.isValidPhoneNumber(vo.getTelno())) {
			checkFlg = false;
			errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_TEL_INVALID));
		}
		if (StringUtils.hasText(vo.getKigyono())) {
			try {
				Long.parseLong(vo.getKigyono());
			} catch (NumberFormatException e) {
				checkFlg = false;
				errorMessages.add(MessagePropertyUtil.getMessage(ErrorCodeConstants.OTSUKA_ERR_KIGYO_NUMERIC));
			}
		}
		return checkFlg;
	}
}