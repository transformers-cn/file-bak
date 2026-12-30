package jp.co.smfl.base.util;

import java.text.DecimalFormat;

import org.springframework.util.StringUtils;

import jp.co.smfl.base.constant.SystemConstant;

/**
 * 文字列操作共通ユーティリティクラス
 */
public final class CommonStringUtil {

    /**
     * コンストラクタ
     */
    private CommonStringUtil() {
    }

    /**
     * nullを空文字に変換する
     * @param value 対象文字列
     * @return 変換後文字列
     */
    public static String nullToBlank(String value) {
        return value == null ? "" : value;
    }

    /**
     * 指定文字数で文字列を切り詰める
     * @param value 対象文字列
     * @param maxLength 最大文字数
     * @return 切り詰め後文字列
     */
    public static String truncate(String value, int maxLength) {
        if (value == null) {
            return "";
        }
        return value.length() > maxLength ? value.substring(0, maxLength) : value;
    }

    /**
     * Windows-31J文字コードでのバイト数を取得する
     * @param value 対象文字列
     * @return バイト数
     */
    public static int byteLengthWin31J(String value) {
        return value == null ? 0 : value.getBytes(SystemConstant.WINDOWS_31J).length;
    }

    /**
     * 文字列を安全にlong値へ変換する
     * @param value 対象文字列
     * @return 変換後数値
     */
    public static long parseLongSafe(String value) {
        if (!StringUtils.hasText(value)) {
            return 0L;
        }
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    /**
     * 数値文字列をカンマ区切り形式へ整形する
     * @param amountStr 金額文字列
     * @return カンマ区切り文字列
     */
    public static String formatAmount(String amountStr) {
        if (!StringUtils.hasText(amountStr)) {
            return "";
        }
        try {
            return new DecimalFormat("###,###").format(Long.parseLong(amountStr.trim()));
        } catch (NumberFormatException e) {
            return amountStr;
        }
    }
    
    /**
	 * ハイフン付き電話番号形式を検証する
	 * @param telNo 電話番号文字列
	 * @return 有効な形式の場合true
	 */
	public static boolean isValidPhoneNumber(String telNo) {
		if (!StringUtils.hasText(telNo) || telNo.length() > 16 || !telNo.contains("-")) {
			return false;
		}
		if (!SystemConstant.TEL_NO_PATTERN.matcher(telNo).matches()) {
			return false;
		}
		String digitsOnly = telNo.replace("-", "");
		return digitsOnly.length() == 10 || digitsOnly.length() == 11;
	}
}
