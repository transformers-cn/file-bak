package jp.co.smfl.base.util;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.constant.SystemConstant;

/**
 * 業務メッセージ設定ヘルパークラス
 */
public final class BusinessMessageHelper {

    /**
     * コンストラクタ
     */
    private BusinessMessageHelper() {
    }

    /**
     * メッセージ取得およびリクエスト属性への追加を行う
     * @param messageId メッセージID
     * @param args 置換パラメータ
     * @return 取得したメッセージ文字列
     */
    @SuppressWarnings("unchecked")
    public static String addBusinessMessage(String messageId, Object... args) {
        // メッセージプロパティから文字列を取得する
        String message = MessagePropertyUtil.getMessage(messageId, args);

        // リクエスト属性の業務メッセージリストへ追加する
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attributes) {
            HttpServletRequest request = attributes.getRequest();

            List<String> businessMessageList;
            if (request.getAttribute(SystemConstant.BUSINESS_MESSAGE) instanceof List<?> existingList) {
                businessMessageList = (List<String>) existingList;
            } else {
                businessMessageList = new ArrayList<>();
                request.setAttribute(SystemConstant.BUSINESS_MESSAGE, businessMessageList);
            }

            businessMessageList.add(message);
        }

        // 取得したメッセージを返却する
        return message;
    }
}
