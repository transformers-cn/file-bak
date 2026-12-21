package jp.co.gesc.second.web.action;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.web.form.LoanCalculateForm;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: LoanUnrepaidAction.java (残債アクション)
*　　　　 
* Created: 2008/7/16
* Original Author: Zhang Nianwen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/07/29 03:26:01 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/16		Zhang Nianwen		新規作成
**/

public class LoanUnrepaidAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		LoanCalculateForm acctForm = (LoanCalculateForm) form;
		// 画面用リストを取得
		showUnrepaidTop(acctForm);
		String actionForward = "";
 
		if (null == acctForm.getMode()) {
			actionForward = "success";
		}
		// メニューからのリンク
		if ("INI".equals(acctForm.getMode())) {
			actionForward = "ini";
			// 「計算」ボタンを押す
		} else if ("CALCULATE".equals(acctForm.getMode())) {
			// 残債方式で計算を行う
			int actionType = calculateUnrepaid(acctForm, request);
			// 残債方式で計算が成功
			if (actionType == 0) {
				actionForward = "calculate";
				// チェックが失敗
			} else if (actionType == 1) {
				actionForward = "ini";
				// 残債方式で計算が失敗
			} else if (actionType == 2) {
				actionForward = "calculate";
			}
			// 「条件を変更」ボタンを押す
		} else if ("RINI".equals(acctForm.getMode())) {
			actionForward = "ini";
			// 「申込書記入例」ボタンを押す
		} else if ("SHOWENTRY".equals(acctForm.getMode())) {
			actionForward = "showentry";
		}
		return mapping.findForward(actionForward);

	}

	/**
	 * 残債方式トップ画面を表示します。
	 */
	public void showUnrepaidTop(LoanCalculateForm form) throws Exception {

		logger.info("LoanUnrepaidAction: @@@ Start showUnrepaidTop");
		// お支払い開始予定月リストを取得
		form.setPaymentStartMonthList(createPaymentStartMonthList());
		// ボーナス月加算開始月リストを取得
		form.setBonusStartMonthList(createBonusStartMonthList());

		logger.info("LoanUnrepaidAction: @@@ End showUnrepaidTop");

	}

	/**
	 * 残債方式で計算します。
	 */
	public int calculateUnrepaid(LoanCalculateForm form,
			HttpServletRequest request) throws Exception {

		logger.info("LoanUnrepaidAction: @@@ Start calculateUnrepaid");

		// １次入力チェック
		if (!checkOne(form, request)) {

			logger.info("LoanUnrepaidAction: @@@ 1次入力チェック");
			logger.info("LoanUnrepaidAction: @@@ End calculateUnrepaid");
			return 1;
		}

		// ２次入力チェック
		if (!checkSecond(form, request)) {

			logger.info("LoanUnrepaidAction: @@@ 2次入力チェック");
			logger.info("LoanUnrepaidAction: @@@ End calculateUnrepaid");
			return 1;
		}

		// 残債の計算をする
		this.returnUnrepaidResult(form, request);

		// 計算結果後の２次入力チェック
		if ((NumberUtil.toInt(form.getBonusLoan()) * 2) >= NumberUtil
				.toInt(form.getTotalPayment())) {
			// 「ﾎﾞｰﾅｽ月加算額は分割支払金合計の半額未満で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000034E);
			logger.info("LoanUnrepaidAction: @@@ 計算結果後の2次入力チェック");
			logger.info("LoanUnrepaidAction: @@@ End calculateUnrepaid");
			return 2;
		}

		logger.info("LoanUnrepaidAction: @@@ End calculateUnrepaid");

		return 0;
	}

	// ***************************************************************************
	// プライベートメソッド
	// ***************************************************************************
	/**
	 * 二次入力チェック
	 */
	private boolean checkSecond(LoanCalculateForm form,
			HttpServletRequest request) throws Exception {

		logger.info("LoanUnrepaidAction: @@@ Start checkSecond");

		// 実質年率が6桁で入力されているかチェック
		if (form.getAnnualRate().toString().length() > 6) {
			// 「実質年率は6桁以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000010E);

			return false;
		}

		// 借入金（差引残高）が8桁で入力されているかチェック
		if (form.getTotalLoan().toString().length() > 8) {
			// 「お借入金額は8桁以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000016E);

			return false;
		}

		// 支払回数が3桁で入力されているかチェック
		if (form.getPaymentCount().toString().length() > 3) {
			// 「お支払回数は3桁以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000023E);

			return false;
		}

		// ＜＜ボーナス月加算額＞＞
		int i_BonusLoan = NumberUtil.toInt(form.getBonusLoan());
		int i_TotalLoan = NumberUtil.toInt(form.getTotalLoan());
		int i_PaymentCount = NumberUtil.toInt(form.getPaymentCount());

		// ボーナス併用”有”の場合
		if (form.getBonusOption().equals("2") ) {
			if (i_BonusLoan == 0 || form.getBonusLoan().equals("")) {
				// 「ﾎﾞｰﾅｽ併用｢有｣の場合､ﾎﾞｰﾅｽ加算分の借入金額は必須入力です｡」
				addBusinessMessage(request, MessageConstant.L000024E);
				return false;
			} else if (form.getBonusStartDate().equals("")) {
				// 「ﾎﾞｰﾅｽ併用｢有｣の場合､ﾎﾞｰﾅｽ月加算開始月は必須入力です｡」
				addBusinessMessage(request, MessageConstant.L000025E);
				return false;
			}
		// ボーナス併用”無”の場合
		} else if (form.getBonusOption().equals("1")) {			
			if (i_BonusLoan != 0 && (!form.getBonusLoan().equals(""))) {
				// 「ﾎﾞｰﾅｽ併用｢無｣の場合､ﾎﾞｰﾅｽ加算分の借入金額は入力しないでください｡」
				addBusinessMessage(request, MessageConstant.L000026E);
				return false;
			}else if (!form.getBonusStartDate().equals("")) {
				// 「ﾎﾞｰﾅｽ併用｢無｣の場合､ﾎﾞｰﾅｽ月加算開始月は入力しないでください｡」
				addBusinessMessage(request, MessageConstant.L000027E);
				return false;
			}
		}

		// ボーナス加算分の借入金額が8桁で入力されているかチェック
		if (form.getBonusLoan().toString().length() > 8) {
			// 「ﾎﾞｰﾅｽ加算分の借入金額は8桁以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000031E);
			return false;
		}

		// ＜＜実質年率＞＞
		BigDecimal b_AnnualRate = new BigDecimal(form.getAnnualRate());
		BigDecimal b_0 = new BigDecimal(0);
		BigDecimal b_16 = new BigDecimal(16);

		// 実質年率が0より大きいかチェック（0は不可）
		if (b_AnnualRate.compareTo(b_0) <= 0) {
			// 「実質年率は0より大きい数字で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000007E);
			return false;
		}

		// 実質年率が16より小さいかチェック
		if (b_AnnualRate.compareTo(b_16) >= 0) {
			// 「実質年率は16より小さい数字で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000008E);
			return false;
		}

		// 実質年率が最大小数第3位までしか入力されていないかチェック（12.345⇒OK､1.2345⇒NG）
		if (form.getAnnualRate().indexOf('.') != -1) {
			if (form.getAnnualRate().substring(
					form.getAnnualRate().indexOf('.') + 1,
					form.getAnnualRate().length()).length() > 3) {
				// 「実質年率は小数第3位までしか入力できません｡」
				addBusinessMessage(request, MessageConstant.L000012E);

				return false;
			}
		}

		// ＜＜お借入金額＞＞
		if (i_TotalLoan < 100000 || i_TotalLoan > 10000000) {
			// 「お借入金額は10万円以上1000万円以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000015E);

			return false;
		}

		// ＜＜支払い回数＞＞
		if (i_PaymentCount < 3 || i_PaymentCount > 180) {
			// 「お支払い回数は3～180回の範囲で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000022E);
			return false;
		}

		// ＜＜ボーナス月加算開始月＞＞

		// ボーナス併用”有”の場合のみ
		if (form.getBonusOption().equals("2")) {
			if (Long.parseLong(form.getBonusStartDate()) < Long.parseLong(form
					.getPaymentStartDate())) {
				// 「ﾎﾞｰﾅｽ月加算開始月はお支払開始予定月以降で入力してください｡」
				addBusinessMessage(request, MessageConstant.L000029E);

				return false;
			}
			if (Long.parseLong((DateUtil.addMonth(form.getPaymentStartDate()
					+ "01", 5))) < Long.parseLong(form.getBonusStartDate()
					+ "01")) {
				// 「ﾎﾞｰﾅｽ月加算開始月はお支払開始予定月の6ヶ月以内で入力してください｡」
				addBusinessMessage(request, MessageConstant.L000028E);
				return false;
			}

			// 支払開始予定月を月数に変換 （年×12）＋月
			int i_PaymentStartMonth = (Integer.parseInt(form
					.getPaymentStartDate().substring(0, 4)) * 12)
					+ Integer.parseInt(form.getPaymentStartDate().substring(4,
							6));
			// ボーナス月加算開始月を月数に変換 （年×12）＋月
			int i_BonusStartMonth = (Integer.parseInt(form.getBonusStartDate()
					.substring(0, 4)) * 12)
					+ Integer
							.parseInt(form.getBonusStartDate().substring(4, 6));
			// ボーナス支払い初回月数が支払い回数より少ない場合（初回ボーナス支払い月が来る前に、支払い期間が終了する）
			if ((i_BonusStartMonth - i_PaymentStartMonth + 1) > NumberUtil
					.toInt(form.getPaymentCount())) {
				// 「初回ﾎﾞｰﾅｽ支払日が到来しません｡」
				addBusinessMessage(request, MessageConstant.L000030E);
				return false;
			}
		}
		

		logger.info("LoanUnrepaidAction: @@@ End checkSecond");

		return true;
	}

	/**
	 * 残債の計算をする
	 */
	private void returnUnrepaidResult(LoanCalculateForm form,
			HttpServletRequest request) throws Exception {

		// 計算用BigDecimal型数値
		BigDecimal b_12 = new BigDecimal(12); // 12
		BigDecimal b_100 = new BigDecimal(100); // 100
		BigDecimal b_1 = new BigDecimal(1); // 1
		BigDecimal b_6 = new BigDecimal(6); // 6

		// BigDecimal型に変換
		BigDecimal b_TotalLoan = new BigDecimal(0); // 差引残高（借入金額）
		BigDecimal b_PaymentCount = new BigDecimal(form.getPaymentCount()); // 支払回数
		BigDecimal b_BonusLoan = new BigDecimal(NumberUtil.toInt(form
				.getBonusLoan())); // ボーナス加算分の借入金額
		BigDecimal b_AnnualRat = new BigDecimal(form.getAnnualRate()); // 実質年率

		// 毎月分の差引残高をボーナス有無で切り分け(ボーナス有の場合、差引残高（借入金額）からボーナス加算分の借入金額を減算)
		// ボーナス併用”無”の場合
		if (form.getBonusOption().equals("1")) {
			b_TotalLoan = new BigDecimal(form.getTotalLoan()); // 差引残高（借入金額）
			// ボーナス併用”有”の場合
		} else if (form.getBonusOption().equals("2")) {
			b_TotalLoan = new BigDecimal(NumberUtil.toInt(form.getTotalLoan())
					- NumberUtil.toInt(form.getBonusLoan())); // 差引残高－ボーナス加算分の借入金額
		}

		// １．実質月利の算出 【1】＝実質年率÷12÷100
		BigDecimal b_MonthAnnualRate = (b_AnnualRat.divide(b_12, 12,
				BigDecimal.ROUND_DOWN))
				.divide(b_100, 10, BigDecimal.ROUND_DOWN);

		// ２．毎月返済額の算出【2】＝(1+【1】)＾支払回数 の値を小数点第10位以下切捨て
		BigDecimal b_MonthPayment1 = new BigDecimal(Math.pow(b_1.add(
				b_MonthAnnualRate).doubleValue(), b_PaymentCount.doubleValue()));
		BigDecimal b_MonthPayment2 = b_MonthPayment1.divide(b_1, 10,
				BigDecimal.ROUND_DOWN);

		// 【3】＝（差引残高 x 【1】 x 【2】）/ （【2】-1） の値を少数以下切捨て
		BigDecimal b_MonthlyPayment = (b_TotalLoan.multiply(b_MonthAnnualRate))
				.multiply(b_MonthPayment2)
				.divide(b_MonthPayment2.subtract(b_1), 0, BigDecimal.ROUND_DOWN);
		form.setMonthlyPayment(Integer.toString(b_MonthlyPayment.intValue()));

		// 計算用項目
		BigDecimal b_RemainderTotalLoan = b_TotalLoan; // 残高計算用(初回前月の残高)
		BigDecimal b_Interest = new BigDecimal(0); // 当月の利息
		BigDecimal b_ThisMonthAppropriation = new BigDecimal(0); // 当月の元本充当額
		BigDecimal b_HandlingCharge = new BigDecimal(0); // 分割払手数料
		BigDecimal b_TotalPayment = new BigDecimal(0); // 分割払合計

		BigDecimal b_RemainderTotalBonusLoan = b_BonusLoan;// ボーナス分残高計算用(初回前月の残高)
		BigDecimal b_BonusInterest = new BigDecimal(0);// ボーナス分当月の利息
		BigDecimal b_ThisMonthBonusAppropriation = new BigDecimal(0);// ボーナス分当月の元本充当額
		BigDecimal b_BonusHandlingCharge = new BigDecimal(0);// ボーナス分分割払手数料
		BigDecimal b_TotalBonusPayment = new BigDecimal(0);// ボーナス分分割払合計

		// ボーナス併用”無”の場合

		// 毎月分の計算
		for (int i = 0; i < (b_PaymentCount.subtract(b_1)).intValue(); i++) {
			// 当月の利息【4】＝前月の残高×【1】実質月利 ※小数点以下切捨て
			b_Interest = (b_RemainderTotalLoan.multiply(b_MonthAnnualRate)
					.divide(b_1, 0, BigDecimal.ROUND_DOWN));

			// 分割払手数料の計算ワーク
			b_HandlingCharge = b_HandlingCharge.add(b_Interest);
			// 当月の元本充当額【5】＝【3】-【4】
			b_ThisMonthAppropriation = b_MonthlyPayment.subtract(b_Interest);

			// 当月の残高
			b_RemainderTotalLoan = b_RemainderTotalLoan
					.subtract(b_ThisMonthAppropriation);

		}
		// 最終回の計算
		// 最終回の利息
		BigDecimal b_LastInterest = new BigDecimal(0);
		b_LastInterest = (b_RemainderTotalLoan.multiply(b_MonthAnnualRate))
				.divide(b_1, 0, BigDecimal.ROUND_DOWN);

		// 最終回の支払額
		BigDecimal b_LastPayment = b_RemainderTotalLoan.add(b_LastInterest);
		form.setLastPayment(Integer.toString(b_LastPayment.intValue()));

		// 分割払手数料
		b_HandlingCharge = b_HandlingCharge.add(b_LastInterest);

		// 分割払合計
		b_TotalPayment = b_TotalLoan.add(b_HandlingCharge);

		// 支払い終了月 ＝ 支払い開始予定月＋（支払回数－1）
		String paymentEndDate = DateUtil.addMonth(
				form.getPaymentStartDate() + "01",
				(NumberUtil.toInt(form.getPaymentCount()) - 1)).substring(0, 6);
		form.setPaymentEndDate(paymentEndDate);

		// ボーナス併用”有”の場合
		if (form.getBonusOption().equals("2")) {

			// ボーナス回数を算出
			// 支払開始予定月を月数に変換 （年×12）＋月
			int i_PaymentStartMonth = (Integer.parseInt(form
					.getPaymentStartDate().substring(0, 4)) * 12)
					+ Integer.parseInt(form.getPaymentStartDate().substring(4,
							6));

			// ボーナス月加算開始月を月数に変換 （年×12）＋月
			int i_BonusStartMonth = (Integer.parseInt(form.getBonusStartDate()
					.substring(0, 4)) * 12)
					+ Integer
							.parseInt(form.getBonusStartDate().substring(4, 6));

			// ボーナス回数【9】＝ 支払回数－（（支払開始予定月－ボーナス支払開始予定月））÷6（小数点以下切捨て）
			int i_BonusCount = (NumberUtil.toInt(form.getPaymentCount()) - (i_BonusStartMonth - i_PaymentStartMonth)) / 6;

			// 上記計算が割り切れない場合1を加算
			if ((NumberUtil.toInt(form.getPaymentCount()) - (i_BonusStartMonth - i_PaymentStartMonth)) % 6 != 0) {
				i_BonusCount = i_BonusCount + 1;
			}
			form.setBonusPaymentCount(Integer.toString(i_BonusCount));

			// ボーナス月利【10】＝【1】×6
			BigDecimal b_BonusAnnualRate = b_MonthAnnualRate.multiply(b_6);

			// 初回までの月数を算出【11】＝ 支払い開始予定月－ボーナス開始予定月
			BigDecimal firstBonusMonthCount = new BigDecimal(i_BonusStartMonth
					- i_PaymentStartMonth + 1);

			// 初回までの手数料を算出【12】＝ ボーナス加算分の借入金額 ボーナス初回までの月数

			// ボーナス月支払額の算出【13】※演算中は小数点以下10桁で計算、計算後に小数点以下切捨て
			BigDecimal work1_BonusMonthPayment = b_BonusLoan
					.multiply(b_BonusAnnualRate);
			BigDecimal work2_BonusMonthPayment = b_1.add((firstBonusMonthCount
					.multiply(b_BonusAnnualRate)).divide(b_6, 10,
					BigDecimal.ROUND_DOWN));
			BigDecimal work3_BonusMonthPayment = b_1.subtract(b_1.divide(
					new BigDecimal(Math.pow((b_1.add(b_BonusAnnualRate))
							.doubleValue(), i_BonusCount)), 10,
					BigDecimal.ROUND_DOWN));
			BigDecimal work4_BonusMonthPayment = b_1.add(b_BonusAnnualRate);
			BigDecimal work5_BonusMonthPayment = (work1_BonusMonthPayment
					.multiply(work2_BonusMonthPayment)
					.divide((work3_BonusMonthPayment
							.multiply(work4_BonusMonthPayment)), 10,
							BigDecimal.ROUND_DOWN));

			BigDecimal b_BonusMonthPayment = work5_BonusMonthPayment.divide(
					b_1, 0, BigDecimal.ROUND_DOWN);
			form.setBonusMonthlyPayment(Integer.toString(b_BonusMonthPayment
					.intValue()));

			// ボーナス回数が１回のみの場合
			// ボーナス回数が１回の場合は、
			if (i_BonusCount == 1) {
				// 初回ボーナス支払金額計算方法で、ボーナス支払金額を計算
				b_BonusHandlingCharge = (b_RemainderTotalBonusLoan
						.multiply(b_MonthAnnualRate
								.multiply(firstBonusMonthCount)).divide(b_1, 0,
						BigDecimal.ROUND_DOWN));
				// 上記で求めたボーナス支払金額を、ボーナス最終支払金額として値をセット
				form.setBonusMonthlyPayment(Integer.toString(0));
				form.setBonusLastPayment(Integer.toString(b_BonusMonthPayment
						.intValue()));
			} else {
				// ボーナス回数が１回以外の場合
				for (int i = 0; i < i_BonusCount - 1; i++) {
					// 初回のみ
					if (i == 0) {
						// 当月の利息【4】＝前月の残高×【11】※小数点以下切捨て
						b_BonusInterest = (b_RemainderTotalBonusLoan
								.multiply(b_MonthAnnualRate
										.multiply(firstBonusMonthCount))
								.divide(b_1, 0, BigDecimal.ROUND_DOWN));
					} else {
						// 当月の利息【4】＝前月の残高×【1】実質月利 ※小数点以下切捨て
						b_BonusInterest = (b_RemainderTotalBonusLoan
								.multiply(b_BonusAnnualRate).divide(b_1, 0,
								BigDecimal.ROUND_DOWN));
					}
					// 分割払手数料の計算ワーク
					b_BonusHandlingCharge = b_BonusHandlingCharge
							.add(b_BonusInterest);
					// 当月の元本充当額【5】＝【3】-【4】
					b_ThisMonthBonusAppropriation = b_BonusMonthPayment
							.subtract(b_BonusInterest);

					// 当月のボーナス分残高
					b_RemainderTotalBonusLoan = b_RemainderTotalBonusLoan
							.subtract(b_ThisMonthBonusAppropriation);

				}

				// 最終回の計算
				// 最終回の利息
				BigDecimal b_LastBonusInterest = new BigDecimal(0);
				;
				b_LastBonusInterest = (b_RemainderTotalBonusLoan
						.multiply(b_BonusAnnualRate)).divide(b_1, 0,
						BigDecimal.ROUND_DOWN);

				// 最終回の支払額
				BigDecimal b_LastBonusPayment = b_RemainderTotalBonusLoan
						.add(b_LastBonusInterest);
				form.setBonusLastPayment(Integer.toString(b_LastBonusPayment
						.intValue()));

				// ボーナス分割払手数料
				b_BonusHandlingCharge = b_BonusHandlingCharge
						.add(b_LastBonusInterest);
			}

			// ボーナス分割払合計
			b_TotalBonusPayment = b_BonusLoan.add(b_BonusHandlingCharge);

			// 分割払手数料（毎月分にボーナス分を加算）
			b_HandlingCharge = b_HandlingCharge.add(b_BonusHandlingCharge);

			// 分割払合計（毎月分にボーナス分を加算）
			b_TotalPayment = b_TotalPayment.add(b_TotalBonusPayment);

			// ボーナス月の組合せ
			String bonusMonthCombination = Integer.parseInt(form
					.getBonusStartDate().substring(4, 6))
					+ "月/"
					+ Integer.parseInt((DateUtil.addMonth(form
							.getBonusStartDate()
							+ "01", 6).substring(4, 6)))+"月";
			form.setBonusMonthCombination(bonusMonthCombination);

		}

		// 分割払手数料を結果ビューアにセット
		form.setHandlingCharge(Integer.toString(b_HandlingCharge.intValue()));
		// 分割払合計を結果ビューアにセット
		form.setTotalPayment(Integer.toString(b_TotalPayment.intValue()));

	}

	/**
	 * お支払い開始予定月リスト（当月を含めた３ヶ月のリスト）を作成
	 */
	private ArrayList createPaymentStartMonthList() throws Exception {

		ArrayList paymentStartMonthList = new ArrayList();
		Date paymentDate;

		Calendar calendar = Calendar.getInstance();

		// 20日以前の場合（20日を含む）
		if (Integer.parseInt(DateUtil.format(calendar.getTime(), "DD")) <= 20) {
			// 翌月から3ヶ月分のリストを表示
			calendar.add(Calendar.MONTH, +1);
			for (int i = 0; i < 3; i++) {
				paymentDate = new Date(calendar.getTime().getTime());
				CTSVO ctsvo = new CTSVO();
				ctsvo.setElementID(DateUtil.format(paymentDate, "YYYYMM"));
				ctsvo.setElementName(DateUtil.formatJapaneseYearMonth(DateUtil
						.format(paymentDate, "YYYYMMDD")));
				paymentStartMonthList.add(ctsvo);
				calendar.add(Calendar.MONTH, +1);
			}
			// 20日を過ぎている場合
		} else {
			// 翌々月から3ヶ月分のリストを表示
			calendar.add(Calendar.MONTH, +2);
			for (int i = 0; i < 3; i++) {
				paymentDate = new Date(calendar.getTime().getTime());
				CTSVO ctsvo = new CTSVO();
				ctsvo.setElementID(DateUtil.format(paymentDate, "YYYYMM"));
				ctsvo.setElementName(DateUtil.formatJapaneseYearMonth(DateUtil
						.format(paymentDate, "YYYYMMDD")));
				paymentStartMonthList.add(ctsvo);
				calendar.add(Calendar.MONTH, +1);
			}
		}

		return paymentStartMonthList;
	}

	/**
	 * ボーナス月加算開始月リストを作成（6,7,8,12,1,2月で当月を含めた8ヶ月以内のリスト）
	 */
	private ArrayList createBonusStartMonthList() throws Exception {

		ArrayList eightMonthList = new ArrayList();
		ArrayList bonusStartMonthList = new ArrayList();
		Date paymentDate;
		Calendar calendar = Calendar.getInstance();

		// 20日以前の場合（20日を含む）
		if (Integer.parseInt(DateUtil.format(calendar.getTime(), "DD")) <= 20) {
			// 翌月から8ヶ月分のリストを表示
			calendar.add(Calendar.MONTH, +1);
			for (int i = 0; i < 8; i++) {
				paymentDate = new Date(calendar.getTime().getTime());
				CTSVO ctsvo = new CTSVO();
				ctsvo.setElementID(DateUtil.format(paymentDate, "YYYYMM"));
				ctsvo.setElementName(DateUtil.formatJapaneseYearMonth(DateUtil
						.format(paymentDate, "YYYYMMDD")));
				eightMonthList.add(ctsvo);
				calendar.add(Calendar.MONTH, +1);
			}
			// 20日を過ぎている場合
		} else {
			// 翌々月から8ヶ月分のリストを表示
			calendar.add(Calendar.MONTH, +2);
			for (int i = 0; i < 8; i++) {
				paymentDate = new Date(calendar.getTime().getTime());
				CTSVO ctsvo = new CTSVO();
				ctsvo.setElementID(DateUtil.format(paymentDate, "YYYYMM"));
				ctsvo.setElementName(DateUtil.formatJapaneseYearMonth(DateUtil
						.format(paymentDate, "YYYYMMDD")));
				eightMonthList.add(ctsvo);
				calendar.add(Calendar.MONTH, +1);
			}
		}
		CTSVO ctsvo = new CTSVO();
		bonusStartMonthList.add(ctsvo);
		// 6、7、8、12,1,2月以外のリストをのぞく
		for (int i = 0; i < eightMonthList.size(); i++) {
			if ((((CTSVO) eightMonthList.get(i)).getElementID())
					.substring(4, 6).equals("06")
					|| (((CTSVO) eightMonthList.get(i)).getElementID())
							.substring(4, 6).equals("07")
					|| (((CTSVO) eightMonthList.get(i)).getElementID())
							.substring(4, 6).equals("08")
					|| (((CTSVO) eightMonthList.get(i)).getElementID())
							.substring(4, 6).equals("12")
					|| (((CTSVO) eightMonthList.get(i)).getElementID())
							.substring(4, 6).equals("01")
					|| (((CTSVO) eightMonthList.get(i)).getElementID())
							.substring(4, 6).equals("02")) {
				bonusStartMonthList.add(eightMonthList.get(i));
				// bonusStartMonthList.remove(i+1);
			}
		}
		return bonusStartMonthList;
	}

	/**
	 * 一次入力チェック
	 */
	private boolean checkOne(LoanCalculateForm form, HttpServletRequest request)
			throws Exception {

		logger.info("LoanUnrepaidAction: @@@ Start checkFirst");
		boolean reValue = true;
		
		// 実質年率チェック
		if (form.getAnnualRate() == null || form.getAnnualRate().equals("")) {
			// 「実質年率は必須入力項目です｡」
			addBusinessMessage(request, MessageConstant.L000004E);
			reValue = false;
		} else if (!NumberUtil.isNumber(form.getAnnualRate())) {
			// 「実質年率は半角小数で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000001E);
			reValue = false;
		} else if (form.getAnnualRate().charAt(0) == '-') {
			// 「実質年率は半角小数で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000001E);
			reValue = false;
		}
		
		// 借入金（差引残高）チェック
		if (form.getTotalLoan() == null || form.getTotalLoan().equals("")) {
			// 「お借入金額は必須入力項目です｡」
			addBusinessMessage(request, MessageConstant.L000005E);
			reValue = false;
		} else if (!NumberUtil.isDigits(form.getTotalLoan())) {
			// 「お借入金額は半角数字で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000002E);
			reValue = false;
		}else if (!NumberUtil.isNumber(form.getTotalLoan())) {
			// 「お借入金額は半角数字で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000002E);
			reValue = false;
		}

		// 支払回数チェック
		if (form.getPaymentCount() == null || form.getPaymentCount().equals("")) {
			// 「お支払回数は必須入力項目です｡」
			addBusinessMessage(request, MessageConstant.L000006E);
			reValue = false;
		} else if (!NumberUtil.isDigits(form.getPaymentCount())) {
			// 「お支払回数は半角数字で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000021E);
			reValue = false;
		}else if (!NumberUtil.isNumber(form.getPaymentCount())) {
			// 「お支払回数は半角数字で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000021E);
			reValue = false;
		}

		// ボーナス加算分の借入金額チェック
		if (!form.getBonusLoan().equals("")) {
			if (!NumberUtil.isDigits(form.getBonusLoan())) {
				// 「ﾎﾞｰﾅｽ加算分の借入金額は半角数字で入力してください｡」
				addBusinessMessage(request, MessageConstant.L000020E);
				reValue = false;
			}else if (!NumberUtil.isNumber(form.getBonusLoan())) {
				// 「ﾎﾞｰﾅｽ加算分の借入金額は半角数字で入力してください｡」
				addBusinessMessage(request, MessageConstant.L000020E);
				reValue = false;
			}
		}

		logger.info("LoanUnrepaidAction: @@@ End checkFirst");
		return reValue;
	}

}