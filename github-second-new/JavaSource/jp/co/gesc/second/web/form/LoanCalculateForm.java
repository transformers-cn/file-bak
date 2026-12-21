package jp.co.gesc.second.web.form;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import org.apache.struts.action.ActionMapping;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.web.form.BaseActionForm;

/**
 * 
 * File Name: LoanCalculateForm.java (LoanCalculateフォーム)
 * 
 * Created: 2008/7/10 
 * Original Author: Zhang Nianwen(DHC)
 * 
 * Classification: GE Confidential
 * 
 * ----------------------------------------------------------- 
 * [VSS HISTORY]
 * Last Check In $Date: 2009/02/24 07:45:19 $ 
 * Last Modify $Modtime: $ 
 * $Workfile: $ 
 * $Revision: 1.1 $
 * $Author: dhconadmin $ 
 * -----------------------------------------------------------
 * Version 		When 		   Who 			Why
 * ----------------------------------------------------------- 
 *   1.0       2008/7/10   Zhang Nianwen   新規作成
 */

public class LoanCalculateForm extends BaseActionForm {

	// ***************************************************************************
	// プライベートフィールド
	// ***************************************************************************
	private String totalLoan; // 借入金（差引残高）

	private String bonusLoan; // ボーナス加算分の借入金額

	private String annualRate; // 実質年率

	private String handlingCharge; // 分割払手数料

	private String totalPayment; // 分割支払金合計

	private String paymentCount; // 支払回数

	private String firstPayment; // 初回分割支払金

	private String monthlyPayment; // 第2回以降分割支払金(アドオン用)

	private String lastPayment; // 最終分割支払金

	private String bonusMonthlyPayment; // ボーナス月加算分割支払金

	private String bonusPaymentCount; // ボーナス月加算分割支払回数

	private String bonusLastPayment; // ボーナス月加算最終分割支払金

	private String bonusOption; // ボーナス併用区分

	private String bonusStartDate; // ボーナス月加算開始日付

	private ArrayList bonusStartMonthList; // ボーナス月加算開始月リスト

	private String bonusMonthCombination; // ボーナス月の組合せ

	private ArrayList paymentStartMonthList; // お支払い開始予定月リスト

	private String paymentStartDate; // お支払い開始予定日付

	private String paymentEndDate; // お支払い終了予定日付

	/**
	 * 初期化する 画面項目の初期値設定等を行ないます
	 */

	public void reset(ActionMapping mapping, HttpServletRequest request) {
		// 各項目の初期化
		totalLoan = ""; // 借入金（差引残高）
		bonusLoan = ""; // ボーナス加算分の借入金額
		annualRate = ""; // 実質年率
		handlingCharge = ""; // 分割払手数料
		totalPayment = ""; // 分割支払金合計
		paymentCount = ""; // 支払回数
		firstPayment = ""; // 初回分割支払金
		monthlyPayment = ""; // 第2回以降分割支払金
		lastPayment = ""; // 最終分割支払金
		bonusMonthlyPayment = ""; // ボーナス月加算分割支払金
		bonusPaymentCount = ""; // ボーナス月加算分割支払回数
		bonusLastPayment = ""; // ボーナス月加算最終分割支払金
		bonusOption = "1"; // ボーナス併用区分
		bonusStartDate = null; // ボーナス月加算開始日付
		bonusStartMonthList = new ArrayList(); // ボーナス月加算開始月リスト
		bonusMonthCombination = ""; // ボーナス月の組合せ
		paymentStartMonthList = new ArrayList(); // お支払い開始予定月リスト
		paymentStartDate = null; // お支払い開始予定日付
		paymentEndDate = null; // お支払い終了予定日付
	}

	/**
	 * 借入金（差引残高）を返却する
	 * 
	 * @return 借入金（差引残高）
	 */

	public String getTotalLoan() {
		return totalLoan;
	}

	/**
	 * 借入金を設定する
	 */
	public void setTotalLoan(String totalLoan) {
		this.totalLoan = totalLoan;
	}

	/**
	 * ボーナス加算分の借入金額を返却する
	 * 
	 * @return ボーナス加算分の借入金額
	 */
	public String getBonusLoan() {
		return bonusLoan;
	}

	/**
	 * ボーナス加算分の借入金額を設定する
	 */
	public void setBonusLoan(String bonusLoan) {
		this.bonusLoan = bonusLoan;
	}

	/**
	 * 実質年率を返却する
	 * 
	 * @return 実質年率
	 */
	public String getAnnualRate() {
		return annualRate;
	}

	/**
	 * 実質年率を設定する
	 */
	public void setAnnualRate(String annualRate) {
		this.annualRate = annualRate;
	}

	/**
	 * 分割払手数料を返却する
	 * 
	 * @return 分割払手数料
	 */
	public String getHandlingCharge() {
		return handlingCharge;
	}

	/**
	 * 分割払手数料を設定する
	 */
	public void setHandlingCharge(String handlingCharge) {
		this.handlingCharge = handlingCharge;
	}

	/**
	 * 分割支払金合計を返却する
	 * 
	 * @return 分割支払金合計
	 */
	public String getTotalPayment() {
		return totalPayment;
	}

	/**
	 * 分割支払金合計を設定する
	 */
	public void setTotalPayment(String totalPayment) {
		this.totalPayment = totalPayment;
	}

	/**
	 * 支払回数を返却する
	 * 
	 * @return 支払い回数
	 */
	public String getPaymentCount() {
		return paymentCount;
	}

	/**
	 * 支払回数を設定する
	 */
	public void setPaymentCount(String paymentCount) {
		this.paymentCount = paymentCount;
	}

	/**
	 * 初回分割支払金を返却する
	 * 
	 * @return 初回分割支払金
	 */
	public String getFirstPayment() {
		return firstPayment;
	}

	/**
	 * 初回分割支払金を設定する
	 */
	public void setFirstPayment(String firstPayment) {
		this.firstPayment = firstPayment;
	}

	/**
	 * 毎月分割支払金を返却する
	 * 
	 * @return 毎月分割支払金
	 */
	public String getMonthlyPayment() {
		return monthlyPayment;
	}

	/**
	 * 毎月分割支払金を設定する
	 */
	public void setMonthlyPayment(String monthlyPayment) {
		this.monthlyPayment = monthlyPayment;
	}

	/**
	 * 最終分割支払金を返却する
	 * 
	 * @return 最終分割支払金
	 */
	public String getLastPayment() {
		return lastPayment;
	}

	/**
	 * 最終分割支払金を設定する
	 */
	public void setLastPayment(String lastPayment) {
		this.lastPayment = lastPayment;
	}

	/**
	 * ボーナス月加算分割支払金を返却する
	 * 
	 * @return ボーナス月加算分割支払金
	 */
	public String getBonusMonthlyPayment() {
		return bonusMonthlyPayment;
	}

	/**
	 * ボーナス月加算分割支払金を設定する
	 */
	public void setBonusMonthlyPayment(String bonusMonthlyPayment) {
		this.bonusMonthlyPayment = bonusMonthlyPayment;
	}

	/**
	 * ボーナス月加算最終分割支払金を返却する
	 * 
	 * @return ボーナス月加算最終分割支払金
	 */
	public String getBonusLastPayment() {
		return bonusLastPayment;
	}

	/**
	 * ボーナス月加算最終分割支払金を設定する
	 */
	public void setBonusLastPayment(String bonusLastPayment) {
		this.bonusLastPayment = bonusLastPayment;
	}

	/**
	 * ボーナス月加算分割支払回数を返却する
	 * 
	 * @return ボーナス月加算分割支払回数
	 */
	public String getBonusPaymentCount() {
		return bonusPaymentCount;
	}

	/**
	 * ボーナス月加算分割支払回数を設定する
	 */
	public void setBonusPaymentCount(String bonusPaymentCount) {
		this.bonusPaymentCount = bonusPaymentCount;
	}

	/**
	 * ボーナス併用区分を返却する
	 * 
	 * @return ボーナス併用区分
	 */
	public String getBonusOption() {
		return bonusOption;
	}

	/**
	 * ボーナス併用区分を設定する
	 */
	public void setBonusOption(String bonusOption) {
		this.bonusOption = bonusOption;
	}

	/**
	 * ボーナス月加算開始日付を返却する
	 * 
	 * @return ボーナス月加算開始日付
	 */
	public String getBonusStartDate() {
		return bonusStartDate;
	}

	/**
	 * ボーナス月加算開始日付を設定する
	 */
	public void setBonusStartDate(String bonusStartDate) {
		this.bonusStartDate = bonusStartDate;
	}

	/**
	 * お支払い開始予定月リストを返却する
	 * 
	 * @return お支払い開始予定月リスト
	 */
	public ArrayList getPaymentStartMonthList() {
		return paymentStartMonthList;
	}

	/**
	 * お支払い開始予定月リストを設定する
	 */
	public void setPaymentStartMonthList(ArrayList paymentStartMonthList) {
		this.paymentStartMonthList = paymentStartMonthList;
	}

	/**
	 * ボーナス月加算開始月リストを返却する
	 * 
	 * @return ボーナス月加算開始月リスト
	 */
	public ArrayList getBonusStartMonthList() {
		return bonusStartMonthList;
	}

	/**
	 * ボーナス月加算開始月リストを設定する
	 */
	public void setBonusStartMonthList(ArrayList bonusStartMonthList) {
		this.bonusStartMonthList = bonusStartMonthList;
	}

	/**
	 * お支払い開始予定日付を返却する
	 * 
	 * @return お支払い開始予定日付
	 */
	public String getPaymentStartDate() {
		return paymentStartDate;
	}

	/**
	 * お支払い開始予定日付を設定する
	 */
	public void setPaymentStartDate(String paymentStartDate) {
		this.paymentStartDate = paymentStartDate;
	}

	/**
	 * お支払い終了予定日付を返却する
	 * 
	 * @return お支払い終了予定日付
	 */
	public String getPaymentEndDate() {
		return paymentEndDate;
	}

	/**
	 * お支払い終了予定日付を設定する
	 */
	public void setPaymentEndDate(String paymentEndDate) {
		this.paymentEndDate = paymentEndDate;
	}

	/**
	 * ボーナス月の組合せを返却する
	 * 
	 * @return ボーナス月の組合せ
	 */
	public String getBonusMonthCombination() {
		return bonusMonthCombination;
	}

	/**
	 * ボーナス月の組合せを設定する
	 */
	public void setBonusMonthCombination(String bonusMonthCombination) {
		this.bonusMonthCombination = bonusMonthCombination;
	}

	// ***************************************************************************
	// ＪＳＰ表示用フォーマッターメソッド
	// ***************************************************************************

	// ＜＜アドオン入力値＞＞

	/**
	 * 借入金（差引残高）を返却する
	 * 
	 * @return 借入金（差引残高）
	 */
	public String getFormatTotalLoan() {

		return NumberUtil.formatNumber(totalLoan, "###,###");

	}

	/**
	 * 支払回数を返却する
	 * 
	 * @return 支払回数
	 */
	public String getFormatPaymentCount() {

		if (NumberUtil.toInt(paymentCount) == 0) {
			return "";
		}
		return paymentCount;

	}

	/**
	 * ボーナス併用区分を返却する
	 * 
	 * @return ボーナス併用区分
	 */
	public String getFormatBonusOption() {

		return bonusOption;

	}

	/**
	 * ボーナス月加算分割支払金を返却する
	 * 
	 * @return ボーナス月加算分割支払金
	 */
	public String getFormatBonusMonthlyPayment() {

		return NumberUtil.formatNumber(bonusMonthlyPayment, "###,###");

	}

	/**
	 * ボーナス加算分の借入金額を返却する
	 * 
	 * @return ボーナス加算分の借入金額
	 */
	public String getFormatBonusLoan() {

		return NumberUtil.formatNumber(bonusLoan, "###,###");

	}

	/**
	 * 分割払手数料を返却する
	 * 
	 * @return 分割払手数料
	 */
	public String getFormatHandlingCharge() {
		if (NumberUtil.toInt(handlingCharge) == 0) {
			return "";
		}
		return NumberUtil.formatNumber(handlingCharge, "###,###");
	}

	/**
	 * 分割支払金合計を返却する
	 * 
	 * @return 分割支払金合計
	 */
	public String getFormatTotalPayment() {
		if (NumberUtil.toInt(totalPayment) == 0) {
			return "";
		}
		return NumberUtil.formatNumber(totalPayment, "###,###");
	}

	/**
	 * 初回分割支払金を返却する
	 * 
	 * @return 初回分割支払金
	 */
	public String getFormatFirstPayment() {
		if (NumberUtil.toInt(firstPayment) == 0) {
			return "";
		}
		return NumberUtil.formatNumber(firstPayment, "###,###");
	}

	/**
	 * 毎月分割支払金を返却する
	 * 
	 * @return 毎月分割支払金
	 */
	public String getFormatMonthlyPayment() {
		if (NumberUtil.toInt(monthlyPayment) == 0) {
			return "";
		}
		return NumberUtil.formatNumber(monthlyPayment, "###,###");
	}

	/**
	 * 最終分割支払金を返却する
	 * 
	 * @return 最終分割支払金
	 */
	public String getFormatLastPayment() {
		if (NumberUtil.toInt(lastPayment) == 0) {
			return "";
		}
		return NumberUtil.formatNumber(lastPayment, "###,###");
	}

	/**
	 * ボーナス月加算分割支払回数を返却する
	 * 
	 * @return ボーナス月加算分割支払回数
	 */
	public String getFormatBonusPaymentCount() {
		if (NumberUtil.toInt(bonusPaymentCount) == 0) {
			return "";
		}
		return bonusPaymentCount;
	}

	/**
	 * ボーナス月加算分割支払金を返却する
	 * 
	 * @return ボーナス月加算分割支払金
	 */
	public String getFormatBonusLastPayment() {
		return NumberUtil.formatNumber(bonusLastPayment, "###,###");
	}

	/**
	 * お支払開始予定日付を返却する
	 * 
	 * @return お支払開始予定日付
	 */
	public String getFormatPaymentStartDate() {
		if (NumberUtil.toInt(paymentStartDate) == 0) {
			return "";
		}
		return DateUtil.formatJapaneseYearMonth(paymentStartDate + "01");
	}

	/**
	 * お支払終了日付を返却する
	 * 
	 * @return お支払終了日付
	 */
	public String getFormatPaymentEndDate() {
		if (NumberUtil.toInt(paymentEndDate) == 0) {
			return "";
		}
		return DateUtil.formatJapaneseYearMonth(paymentEndDate + "01");
	}

	/**
	 * ボーナス月加算開始日付を返却する
	 * 
	 * @return ボーナス月加算開始日付
	 */
	public String getFormatBonusStartDate() {
		return DateUtil.formatJapaneseYearMonth(bonusStartDate + "01");
	}

	/**
	 * ボーナス月の組合せを返却する
	 * 
	 * @return ボーナス月の組合せ
	 */
	public String getFormatBonusMonthCombination() {
		return bonusMonthCombination;
	}
	
	/**
	 * 実質年率を返却する
	 * 
	 * @return 実質年率
	 */
	public String getFormatAnnualRate() {

		String retAnnualRate = annualRate;
		if (retAnnualRate.indexOf(".") != -1) {
			String decStr = retAnnualRate.substring(
					retAnnualRate.indexOf('.') + 1, retAnnualRate.length());
			String intStr = retAnnualRate.substring(0, retAnnualRate
					.indexOf('.'));

			if (intStr.equals("")) {
				intStr = intStr + "0";
			} else {
				intStr = String.valueOf(Integer.parseInt(intStr));
			}
			decStr = decStr + "000";
			retAnnualRate = intStr + "." + decStr.substring(0, 3);
		} else {
			retAnnualRate = String.valueOf(Integer.parseInt(retAnnualRate));
			retAnnualRate = retAnnualRate + ".000";
		}
		return retAnnualRate;
	}
	
	/**
	 * 実質年率を返却する
	 * 
	 * @return 実質年率
	 */
	public String getIntAnnualRate() {

		String retAnnualRate = annualRate;
		if (retAnnualRate.indexOf(".") != -1) {
			String decStr = retAnnualRate.substring(
					retAnnualRate.indexOf('.') + 1, retAnnualRate.length());
			String intStr = retAnnualRate.substring(0, retAnnualRate
					.indexOf('.'));
			if (intStr.equals("")) {
				intStr = intStr + "0";
			} else {
				intStr = String.valueOf(Integer.parseInt(intStr));
			}
			retAnnualRate = intStr + "." + decStr;
		} else {
			retAnnualRate = String.valueOf(Integer.parseInt(retAnnualRate));
		}
		return retAnnualRate;
	}
	
	/**
	 * 借入金（差引残高）を返却する
	 * 
	 * @return 借入金（差引残高）
	 */
	public String getIntTotalLoan() {

		return String.valueOf(Integer.parseInt(totalLoan));

	}

	/**
	 * 支払回数を返却する
	 * 
	 * @return 支払回数
	 */
	public String getIntPaymentCount() {
		return String.valueOf(Integer.parseInt(paymentCount));
	}
	
	/**
	 * ボーナス月加算分割支払金を返却する
	 * 
	 * @return ボーナス月加算分割支払金
	 */
	public String getIntBonusMonthlyPayment() {
		if (NumberUtil.toInt(bonusMonthlyPayment) == 0) {
			return "";
		}
		return String.valueOf(Integer.parseInt(bonusMonthlyPayment));

	}

	/**
	 * ボーナス加算分の借入金額を返却する
	 * 
	 * @return ボーナス加算分の借入金額
	 */
	public String getIntBonusLoan() {
		if (NumberUtil.toInt(bonusLoan) == 0) {
			return "";
		}
		return String.valueOf(Integer.parseInt(bonusLoan));

	}
}