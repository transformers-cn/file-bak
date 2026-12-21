package jp.co.gesc.second.web.action;

import java.math.BigDecimal;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.web.form.LoanCalculateForm;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/** 
*
* File Name: LoanReformAction.java (リフォームアクション)
*　　　　 
* Created: 2008/7/15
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
*	1.0		2008/7/15		Zhang Nianwen		新規作成
**/

public class LoanReformAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		LoanCalculateForm acctForm = (LoanCalculateForm) form;
		String actionForward = "";

		if (null == acctForm.getMode()) {
			actionForward = "success";
		}
		// メニューからのリンク
		if ("INI".equals(acctForm.getMode())) {
			actionForward = "ini";
			// 「計算」ボタンを押す
		} else if ("CALCULATE".equals(acctForm.getMode())) {
			// アドオン方式で計算を行う
			int actionType = calculateAddon(acctForm, request);
			// アドオン方式で計算が成功
			if (actionType == 0) {
				actionForward = "calculate";
				// チェックが失敗
			} else if (actionType == 1) {
				actionForward = "ini";
				// アドオン方式で計算が失敗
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
	 * アドオン方式で計算します。
	 */
	public int calculateAddon(LoanCalculateForm form, HttpServletRequest request)
			throws Exception {

		logger.info("LoanReformAction: @@@ Start calculateAddon");

		// １次入力チェック
		if (!checkOne(form, request)) {
			logger.info("LoanReformAction: @@@ 1次入力チェック");
			logger.info("LoanReformAction: @@@ End calculateAddon");
			return 1;
		}

		// ２次入力チェック
		if (!checkSecond(form, request)) {
			logger.info("LoanReformAction: @@@ 2次入力チェック");
			logger.info("LoanReformAction: @@@ End calculateAddon");
			return 1;
		}

		// アドオン方式の計算をする
		this.returnAddonResult(form, request);

		// 計算結果後の２次入力チェック
		if (NumberUtil.toInt(form.getMonthlyPayment()) < 5000) {
			// 「毎月の分割支払金が､月額5,000円以上になるよう再入力ください｡(支払回数･ﾎﾞｰﾅｽで調整ください｡)」
			addBusinessMessage(request, MessageConstant.L000033E);
			logger.info("LoanReformAction: @@@ 計算結果後の2次入力チェック");
			logger.info("LoanReformAction: @@@ End calculateAddon");
			return 2;
		}

		if ((NumberUtil.toInt(form.getBonusMonthlyPayment())
				* NumberUtil.toInt(form.getBonusPaymentCount()) * 2) >= NumberUtil
				.toInt(form.getTotalPayment())) {
			// 「ﾎﾞｰﾅｽ月加算額は分割支払金合計の半額未満で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000032E);
			logger.info("LoanReformAction: @@@ 計算結果後の2次入力チェック");
			logger.info("LoanReformAction: @@@ End calculateAddon");
			return 2;
		}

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

		logger.info("LoanReformAction: @@@ Start checkSecond");

		// 実質年率が5桁で入力されているかチェック
		if (form.getAnnualRate().toString().length() > 5) {
			// 「実質年率は5桁以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000009E);

			return false;
		}

		// 借入金（差引残高）が8桁で入力されているかチェック
		if (form.getTotalLoan().toString().length() > 8) {
			// 「お借入金額は8桁以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000016E);

			return false;
		}
		
		//＜＜ボーナス月加算額＞＞
		int i_BonusMonthlyPayment = NumberUtil.toInt(form
				.getBonusMonthlyPayment());
		int i_TotalLoan = NumberUtil.toInt(form.getTotalLoan());
		
		// ボーナス併用”有”の場合
		if (form.getBonusOption().equals("2")) {
			if (i_BonusMonthlyPayment == 0
					|| form.getBonusMonthlyPayment().equals("")) {
				// 「ﾎﾞｰﾅｽ併用｢有｣の場合､ﾎﾞｰﾅｽ月加算額は必須入力です｡」
				addBusinessMessage(request, MessageConstant.L000017E);
				return false;
			}
			// ボーナス併用”無”の場合
		} else if (form.getBonusOption().equals("1")
				&& (!form.getBonusMonthlyPayment().equals(""))) {
			if (i_BonusMonthlyPayment != 0) {
				// 「ﾎﾞｰﾅｽ併用｢無｣の場合､ﾎﾞｰﾅｽ月加算額は入力しないでください｡」
				addBusinessMessage(request, MessageConstant.L000018E);
				return false;
			}

		}
		
		// ボーナス加算分の借入金額が8桁で入力されているかチェック
		if (form.getBonusMonthlyPayment().toString().length() > 8) {
			// 「ﾎﾞｰﾅｽ月加算額は8桁以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000019E);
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

		// 実質年率が小数第2位までしか入力されていないかチェック（12.34⇒OK､1.234⇒NG）
		if (form.getAnnualRate().indexOf('.') != -1) {
			if (form.getAnnualRate().substring(
					form.getAnnualRate().indexOf('.')+1,
					form.getAnnualRate().length()).length() > 2) {
				// 「実質年率は小数第2位までしか入力できません｡」
				addBusinessMessage(request, MessageConstant.L000011E);
				return false;
			}
		}
					
		// ＜＜お借入金額＞＞	
		if (i_TotalLoan < 200000 || i_TotalLoan > 10000000) {
			// 「お借入金額は20万円以上1000万円以内で入力してください｡」
			addBusinessMessage(request, MessageConstant.L000014E);

			return false;
		}

		
		logger.info("LoanReformAction: @@@ End checkSecond");

		return true;
	}

	/**
	 * アドオン方式の計算をする
	 */
	private void returnAddonResult(LoanCalculateForm form,
			HttpServletRequest request) throws Exception {

		int i_PaymentCount = NumberUtil.toInt(form.getPaymentCount());

		// 計算用BigDecimal型数値
		BigDecimal b_12 = new BigDecimal(12); // 12
		BigDecimal b_100 = new BigDecimal(100); // 100
		BigDecimal b_1 = new BigDecimal(1); // 1
		BigDecimal b_m1 = new BigDecimal(-1); // -1

		// BigDecimal型に変換
		BigDecimal b_PaymentCount = new BigDecimal(form.getPaymentCount()); // 支払回数
		BigDecimal b_TotalLoan = new BigDecimal(form.getTotalLoan()); // 借入金（差引残高）
		BigDecimal b_AnnualRat = new BigDecimal(form.getAnnualRate()); // 実質年率

		// １．実質月利の算出 実質年率÷12÷100
		BigDecimal b_MonthAnnualRate = (b_AnnualRat.divide(b_12, 10,
				BigDecimal.ROUND_HALF_UP)).divide(b_100, 10,
				BigDecimal.ROUND_HALF_UP);

		// ２．手数料率の算出
		// べき乗部分（（1＋実質月利）＾-支払回数 ）を算出
		BigDecimal b_bekijyo = new BigDecimal(Math.pow(b_1.add(
				b_MonthAnnualRate).doubleValue(), (b_PaymentCount
				.multiply(b_m1)).doubleValue()));
		// 【1】（実質月利×支払回数）／[1-｛（1＋実質月利）＾-支払回数｝] 【2】結果の小数第5位を四捨五入
		BigDecimal value2 = (b_MonthAnnualRate.multiply(b_PaymentCount))
				.divide(b_1.subtract(b_bekijyo), 4, BigDecimal.ROUND_HALF_UP);

		// ３．分割支払金合計を算出 【5】(分割支払金合計)＝差引残高×【3】 1の位を四捨五入
		int i_TotalPayment = NumberUtil.roundHalfUp1(b_TotalLoan.multiply(
				value2).divide(b_1, 10, BigDecimal.ROUND_HALF_UP));
		form.setTotalPayment(i_TotalPayment + "");

		int i_MonthlyPayment = 0;
		int i_FirstPayment = 0;

		// ボーナス併用”無”の場合
		if (form.getBonusOption().equals("1")) {
			// ４．【7】第２回目以降分割金を算出 【7】＝【5】÷支払回数
			i_MonthlyPayment = NumberUtil.roundDown10(new BigDecimal(
					i_TotalPayment).divide(b_PaymentCount, 10,
					BigDecimal.ROUND_HALF_UP));

			// ５．第１回分割金を算出 【5】-（【7】×（支払回数 -１））
			i_FirstPayment = i_TotalPayment
					- (i_MonthlyPayment * (i_PaymentCount - 1));

			// ボーナス併用”有”の場合
		} else if (form.getBonusOption().equals("2")) {

			// 【8】ボーナス回数を算出
			int i_BonusPaymentCount = NumberUtil.roundDownM1(new BigDecimal(
					(i_PaymentCount - 3) / 6)) + 1;

			// 【9】ボーナス支払月加算額算出(ボーナスで支払う全金額)
			int i_AllBonusPayment = NumberUtil.toInt(form
					.getBonusMonthlyPayment())
					* i_BonusPaymentCount;
			// 【10】ボーナス加算額を除いた分割払金算出
			int i_ElseBonusTotalPayment = i_TotalPayment - i_AllBonusPayment;

			// 【12】第２回目以降分割金を算出
			i_MonthlyPayment = NumberUtil.roundDown10(new BigDecimal(
					i_ElseBonusTotalPayment / i_PaymentCount));
			// 第１回分割金を算出
			i_FirstPayment = i_ElseBonusTotalPayment
					- (i_MonthlyPayment * (i_PaymentCount - 1));

			form.setBonusPaymentCount(Integer.toString(i_BonusPaymentCount));
			form.setBonusMonthlyPayment(form.getBonusMonthlyPayment());
		}

		form.setFirstPayment(Integer.toString(i_FirstPayment));
		form.setMonthlyPayment(Integer.toString(i_MonthlyPayment));

		// ６．分割払手数料を算出 【5】- 差引残高（借入金額）
		int i_HandlingCharge = i_TotalPayment
				- NumberUtil.toInt(form.getTotalLoan());
		form.setHandlingCharge(Integer.toString(i_HandlingCharge));
	}

	/**
	 * 一次入力チェック
	 */
	private boolean checkOne(LoanCalculateForm form, HttpServletRequest request)
			throws Exception {

		logger.info("LoanReformAction: @@@ Start checkFirst");
		boolean reValue = true;

		// ボーナス月加算分割支払金チェック
		if (!form.getBonusMonthlyPayment().equals("")) {
			if (!NumberUtil.isDigits(form.getBonusMonthlyPayment())) {
				// 「ﾎﾞｰﾅｽ月加算額は半角数字で入力してください｡」				
				addBusinessMessage(request, MessageConstant.L000003E);
				reValue = false;
			}else if (!NumberUtil.isNumber(form.getBonusMonthlyPayment())) {
				// 「ﾎﾞｰﾅｽ月加算額は半角数字で入力してください｡」
				addBusinessMessage(request, MessageConstant.L000003E);
				reValue = false;
			}
		}

		// 実質年率チェック
		if (form.getAnnualRate() == null || form.getAnnualRate().equals("")) {
			// 「実質年率は必須入力項目です｡」			
			addBusinessMessage(request, MessageConstant.L000004E);
			reValue = false;
		} else if (!NumberUtil.isNumber(form.getAnnualRate())) {
			// 「実質年率は半角小数で入力してください｡」			
			addBusinessMessage(request, MessageConstant.L000001E);
			reValue = false;
		}else if(form.getAnnualRate().charAt(0)=='-'){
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

		logger.info("LoanReformAction: @@@ End checkFirst");
		return reValue;
	}

}