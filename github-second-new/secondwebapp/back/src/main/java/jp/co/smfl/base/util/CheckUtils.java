package jp.co.smfl.base.util;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 概要： CheckUtils.java
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class CheckUtils {

	/**
	 * 耐用年数のチェック
	 * 
	 * @param year      耐用年数
	 * @param yearArray 耐用年数配列
	 * @param kiKan     入力した期間
	 * @param key       一件、複数件の区分 1:一件、2:複数件
	 * 
	 * @return 判定結果 true:エラーがなし、false:エラーがあり。
	 */
	public static boolean checkTaiyouNensu(int year, int[] yearArray, String kiKan, int key) {
		boolean result = true;
		// 入力した期間
		int inputKikan = (kiKan != null && !"".equals(kiKan)) ? Integer.parseInt(kiKan) / 12 : 0;

		if (key == 1) {
			// 最長リース期間
			int leaseLong = (int) Math.ceil(year * 1.2);
			// 最短リース期間
			int leaseShort = 0;
			if (year <= 9) {
				leaseShort = (int) Math.floor(year * 0.7);
			} else if (year >= 10) {
				leaseShort = (int) Math.floor(year * 0.6);
			}
			if (inputKikan < leaseShort || inputKikan > leaseLong) {
				result = false;
			}
		} else {
			int leaseMostShort = 0;
			int leaseMostLong = 0;
			for (int i = 0; i < yearArray.length; i++) {
				// 最短リース期間
				int leaseShort = 0;
				int leaseLong = 0;
				if (yearArray[i] <= 9) {
					leaseShort = (int) Math.floor(yearArray[i] * 0.7);
				} else if (yearArray[i] >= 10) {
					leaseShort = (int) Math.floor(yearArray[i] * 0.6);
				}
				if (leaseShort > leaseMostShort) {
					leaseMostShort = leaseShort;
				}
				leaseLong = (int) Math.ceil(yearArray[i] * 1.2);
				if (i == 0) {
					// 第一件物件のリース期間
					leaseMostLong = leaseLong;
				}
				if (leaseLong < leaseMostLong) {
					leaseMostLong = leaseLong;
				}
			}
			if ((leaseMostShort != 0 && inputKikan < leaseMostShort)
					|| (leaseMostLong != 0 && inputKikan > leaseMostLong)) {
				result = false;
			}
		}
		return result;
	}

	public static boolean isDaikinLogin(HttpServletRequest request) {
		return StringUtil.equals((String) request.getSession().getAttribute("ANKSPLGRPCD"),
				(String) request.getSession().getAttribute("CONST_DAIKIN_GROUPCD"))
				&& !StringUtil.isEmpty((String) request.getSession().getAttribute("CONST_DAIKIN_GROUPCD"));
	}

	public static boolean isDaikinLoginForAdditional(HttpServletRequest request) {
		return StringUtil.equals((String) request.getSession().getAttribute("ANKSPLGRPCD"),
				(String) request.getSession().getAttribute("CONST_DAIKIN_FUZOKU_GROUPCD"))
				&& !StringUtil.isEmpty((String) request.getSession().getAttribute("CONST_DAIKIN_FUZOKU_GROUPCD"));
	}
}
