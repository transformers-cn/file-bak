package jp.co.smfl.base.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jp.co.smfl.second.config.OtsukaProperties;
import jp.co.smfl.second.dto.ErrorLogDto;
import jp.co.smfl.second.mapper.GetDataFromOtsukaMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * IP制限・テーブルロック・エラーログ・通知メールを扱うシステム共通サービスクラス
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CommonSystemService {

    private final GetDataFromOtsukaMapper commonMapper;
    private final OtsukaProperties props;

    /**
     * クライアントIPがファイアウォール許可リストに存在するか判定する
     * @param clientIp クライアントIP
     * @param infoType 汎用マスタ情報区分
     * @return ブロック対象の場合true
     */
    public boolean isBlockedByIpFirewall(String clientIp, String infoType) {
        if (!StringUtils.hasText(clientIp)) {
            return true;
        }
        List<String> allowedIps = props.getPoc().isEnabled()
                ? Arrays.stream(props.getPoc().getAllowedIps().split(","))
                        .map(String::trim)
                        .filter(StringUtils::hasText)
                        .toList()
                : commonMapper.selectCommonMasterParam1List(infoType);

        if (allowedIps == null || allowedIps.isEmpty()) {
            return false;
        }
        return Arrays.stream(clientIp.split(","))
                .map(String::trim)
                .filter(StringUtils::hasText)
                .noneMatch(allowedIps::contains);
    }

    /**
     * 対象テーブルのDB有効フラグを確認する
     * @param tableNames テーブル名リスト
     * @return 利用可能な場合true
     */
    public boolean isTablesEnabled(List<String> tableNames) {
        if (props.getPoc().isEnabled()) {
            return !props.getPoc().isTableLocked();
        }
        return "1".equals(commonMapper.selectDbEnableFlag(tableNames));
    }

    /**
     * エラーログテーブル（UN1M018）へエラー情報を登録する
     * @param numseq シーケンス番号
     * @param iraino 調査依頼管理番号
     * @param syorinm 処理名
     * @param title エラー表題
     * @param msg エラー内容
     */
    public void insertErrorLog(String numseq, String iraino, String syorinm, String title, List<String> messages) {
        if (messages == null || messages.isEmpty()) {
			return;
		}
		StringBuilder sb = new StringBuilder();
		for (String line : messages) {
			if (!line.trim().isEmpty())
			{
				sb.append(System.lineSeparator()).append(line.trim());
			}
		}
		if (sb.length() > 0) {
			log.info("ErrorLog (UN1M018): {} " + sb.toString());
		}
    }

    /**
     * 管理者または担当者へ通知メールを送信する
     * @param targetType 送信先区分
     * @param subject 件名
     * @param body 本文
     */
    public void sendNotificationMail(String targetType, String subject, String body) {
        if (props.getPoc().isEnabled()) {
            log.info("[PoC] Notification Log [{}]: subject={}\n{}", targetType, subject, body);
            return;
        }
        // SMTP有効化時にメール送信処理を実装する
        log.info("Live Mail dispatch [{}]: subject={}", targetType, subject);
    }

    /**
     * エラーログ登録と通知メール送信を一括実行する
     * @param numseq シーケンス番号
     * @param iraino 調査依頼管理番号
     * @param processName 処理名
     * @param errorTitle エラー表題
     * @param messages エラーメッセージリスト
     * @param mailTarget メール送信先区分
     * @param mailSubject メール件名
     */
    public void logErrorsAndNotify(String numseq, String iraino, String processName, String errorTitle,
                                   List<String> messages, String mailTarget, String mailSubject) {
        insertErrorLog(numseq, iraino, processName, errorTitle, messages);
        sendNotificationMail(mailTarget, mailSubject, String.join("\n", messages));
    }
}
