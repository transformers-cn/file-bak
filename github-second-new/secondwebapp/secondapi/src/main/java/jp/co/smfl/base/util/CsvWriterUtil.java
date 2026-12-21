package jp.co.smfl.base.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.IndyoshiKiDto;
import jp.co.smfl.base.exception.LocalRuntimeException;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.second.dto.A006Dto;
import jp.co.smfl.second.dto.A006SubDto;
import jp.co.smfl.second.dto.A007Dto;
import jp.co.smfl.second.dto.B008Dto;
import jp.co.smfl.second.dto.C006Dto;
import jp.co.smfl.second.dto.EOTGridBukkennListDto;
import jp.co.smfl.second.dto.EOTGridKeiyakuListDto;

/**
 * 概要： CsvWriterUtil.java(CSVファイルのダウンロード処理に関してのクラス)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class CsvWriterUtil {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(getClass());
	/** CVSファイルのフィールドの分割符 */
	private String COL_SEPARATOR = null;
	/** CVSファイルの行分割符 */
	private String ROW_SEPARATOR = "\n";
	/** 出力文字列をくくる文字 **/
	private String SHIFT_DELIMITER = "\"";

	/** 出力文字列をくくる文字 **/
	private String titleSuffix = "_CSV_TITLE";
	private String titleSuffix1 = "_CSV_TITLE1";
	/** 出力文字列をくくる文字 **/
	private String fieldSuffix = "_CSV_FIELD";

	/** 出力文字列をくくる文字 **/
	private String header_title_0Suffix = "_CSV_HEADER_TITLE0";
	private String header_title_1Suffix = "_CSV_HEADER_TITLE1";
	private String header_title_2Suffix = "_CSV_HEADER_TITLE2";
	private String titleSuffix_digitalOrder = "_CSV_TITLE_DENSHIORDER";
	private String fieldSuffix_digitalOrder = "_CSV_FIELD_DENSHIORDER";
	private String titleSuffix_daikindigitalOrder = "_DAIKIN_CSV_TITLE_DENSHIORDER";
	private String fieldSuffix_daikindigitalOrder = "_DAIKIN_CSV_FIELD_DENSHIORDER";
	private String titleSuffix2 = "_CSV_TITLE2";
	private String titleSuffix3 = "_CSV_TITLE3";

	private CsvWriterUtil() {

	}

	public CsvWriterUtil(String separator) {
		this.COL_SEPARATOR = separator;
	}

	private SystemInfoService systemInfoService;

	public SystemInfoService getSystemInfoService() {
		return systemInfoService;
	}

	public void setSystemInfoService(SystemInfoService systemInfoService) {
		this.systemInfoService = systemInfoService;
	}

	/**
	 * 現行ソースにこのmethodが使用されない。 カンマを分割符として、CVSファイルのダウンロード機能を実現
	 *
	 * @param title          出力ファイルTitle
	 * @param column_name    データ対象の中に、Columnのキー
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void execute(String jobID, List<?> body, HttpServletResponse response) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		String filename = "download";
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition", "attachment; filename=" + filename);

		StringBuffer output = new StringBuffer();
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}

		// データを配列に格納する。
		if ((body != null) && (body.size() > 0)) {
			Object obj = null;
			for (int i = 0; i < body.size(); i++) {
				obj = body.get(i);
				if (obj instanceof List<?>) {
					List<?> objList = (List<?>) obj;
					for (int j = 0; j < objList.size(); j++) {
						output.append(shift(objList.get(j)) + COL_SEPARATOR);
					}
				} else if (obj instanceof Map) {
					for (int j = 0; j < field.length; j++) {
						output.append(shift(((Map<?, ?>) obj).get(field[j])) + COL_SEPARATOR);
					}
				} else {
					for (int j = 0; j < field.length; j++) {
						try {
							output.append(shift(BeanUtils.getProperty(obj, field[j])) + COL_SEPARATOR);
						} catch (Exception e) {
							throw new LocalRuntimeException(MessageConstant.ERROR002, "対象GETメソッドが不正です。", e);
						}
					}
				}
				removeLastComma(output);
				output.append(ROW_SEPARATOR);
			}
		}
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * Stringオブジェクトを""でくくられた文字列に変換するメソッド Nullオブジェクト、Stringクラス以外のオブジェクト、NULL値
	 * が引数として渡された場合は空文字列を戻り値として返す。 当該メソッドは例外を投げない。
	 *
	 * @param Object obj Objectクラス
	 * @return String ""でくくられた改行つき文字列
	 */
	public String shift(Object obj) {

		if (!(obj instanceof String)) {
			return "";
		}

		// Dateオブジェクトにキャストする
		String stringObj = (String) obj;

		if (StringUtil.isEmpty(stringObj)) {
			if (logger.isDebugEnabled()) {
				logger.debug("引数のオブジェクトはNULLです。");
			}
			return "";
		}

		StringBuffer strb = new StringBuffer();

		strb.append(SHIFT_DELIMITER);
		strb.append(stringObj);
		strb.append(SHIFT_DELIMITER);
		return strb.toString();
	}

	/**
	 * A006カンマを分割符として、CVSファイルのダウンロード機能を実現
	 *
	 * @param title          出力ファイルTitle
	 * @param column_name    データ対象の中に、Columnのキー
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executeKeiyaku(String jobID, List<?> body, HttpServletResponse response, String userName,
			Map<?, ?> kensakuJKN, String meisaiTitle) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title = null;
		boolean daikinFlag = false;
		for (int i = 0; i < body.size(); i++) {
			A006Dto a006Dto = (A006Dto) body.get(i);
			if ("1".equals(a006Dto.getDaikinFlag())) {
				daikinFlag = true;
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix1), ",");
				break;
			} else {
				daikinFlag = false;
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
			}
		}
		boolean orderFileFlag = false;
		if (StringUtil.equals("1", (String) kensakuJKN.get(5))) {
			orderFileFlag = true;
			if (daikinFlag == true) {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix3), ",");
			} else {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix2), ",");
			}
		}

		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		String filename = "Keiyaku";
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition", "attachment; filename=" + filename);

		StringBuffer output = new StringBuffer();
		// システム時間
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());
		output.append(shift(userName));
		output.append(ROW_SEPARATOR);
		output.append(shift(strSysdate));
		output.append(ROW_SEPARATOR);

		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}
		// データを配列に格納する。
		if ((body != null) && (body.size() > 0)) {
			SearchIndyoshikiUtil sIndyoshikiUtil = new SearchIndyoshikiUtil(systemInfoService);
			for (int i = 0; i < body.size(); i++) {
				A006Dto a006Dto = (A006Dto) body.get(i);

				// No.
				output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
				// ステータス
				output.append(shift(a006Dto.getAnksts_a()) + COL_SEPARATOR);
				// 契約番号
				output.append(shift(a006Dto.getAnkKeino()) + COL_SEPARATOR);
				// 再リース回数
				output.append(shift(a006Dto.getNumleasecnt()) + COL_SEPARATOR);
				// 制度
				IndyoshiKiDto indyoshiKi = sIndyoshikiUtil.getIndyoshiKiDto(a006Dto.getTorihikisyuruikbn(), null,
						a006Dto.getYoshikiNo(), a006Dto.getCoopmsNo());
				output.append(shift(indyoshiKi.getIndYoshikiName()) + COL_SEPARATOR);
				output.append(shift(a006Dto.getDigitalcontractNm()) + COL_SEPARATOR);
				// 契約者名
				output.append(shift(a006Dto.getKnjKeinam()) + COL_SEPARATOR);
				// 住所
				output.append(shift(a006Dto.getKnjJusho()) + COL_SEPARATOR);
				// 物件名(代表)
				output.append(shift(a006Dto.getKnjHinnam()) + COL_SEPARATOR);
				// 契約年月日
				output.append(shift(a006Dto.getAnkKeiymd()) + COL_SEPARATOR);
				// 月額(税抜)／支払総額
				output.append(shift(a006Dto.getMoneyAmt()) + COL_SEPARATOR);
				// 契約期間／契約回数
				output.append(shift(a006Dto.getNumKeicnt()) + COL_SEPARATOR);
				// 満了予定期間指定
				// 「満了予定期間指定」編集
				if ("0".equals(a006Dto.getManriobishitei())) {
					output.append(shift(SystemConstant.SEP_HALFYEAR) + COL_SEPARATOR);
				} else if ("1".equals(a006Dto.getManriobishitei())) {
					output.append(shift(SystemConstant.SEP_HALF2ONEYEAR) + COL_SEPARATOR);
				} else if ("2".equals(a006Dto.getManriobishitei())) {
					output.append(shift(SystemConstant.SEP_ONE2TWOYEAR) + COL_SEPARATOR);
				} else if ("3".equals(a006Dto.getManriobishitei())) {
					output.append(shift(SystemConstant.SEP_TWO2THREEYEAR) + COL_SEPARATOR);
				} else {
					output.append(shift("") + COL_SEPARATOR);
				}
				// 想定残高
				output.append(shift(a006Dto.getNumSotzango()) + COL_SEPARATOR);
				// 支払完了
				output.append(shift(a006Dto.getAnkKanym()) + COL_SEPARATOR);

				List<A006SubDto> a006DtoList = a006Dto.getItemSub();

				if (a006DtoList != null) {
					for (int index = 0; index < 5; index++) {
						if (index < a006DtoList.size()) {
							A006SubDto a006Dto_bukken = a006DtoList.get(index);
							// 物件番号
							output.append(shift(a006Dto_bukken.getAnkbushucd()) + COL_SEPARATOR);
							// ステータス
							output.append(shift(a006Dto_bukken.getAnksts_b()) + COL_SEPARATOR);
							// 物件名
							output.append(shift(a006Dto_bukken.getKnjbushukjnm()) + COL_SEPARATOR);
							// メーカー名
							output.append(shift(a006Dto_bukken.getKnjmekanm()) + COL_SEPARATOR);
							// 型式(品番)
							output.append(shift(a006Dto_bukken.getAnkkata()) + COL_SEPARATOR);
							// 製造番号
							output.append(shift(a006Dto_bukken.getAnkseizaonum()) + "\t" + COL_SEPARATOR);
							// 台数
							output.append(shift(a006Dto_bukken.getNumtaisuu()) + COL_SEPARATOR);
							// 設置先
							output.append(shift(a006Dto_bukken.getKnjsechijusho()) + COL_SEPARATOR);
							// 残価
							if (!"2".equals(a006Dto.getSec_torihikisyuruikbn())
									&& !"3".equals(a006Dto.getSec_torihikisyuruikbn())) {
								output.append(shift(a006Dto_bukken.getAnkzanka()) + COL_SEPARATOR);
							} else {
								output.append(COL_SEPARATOR);
							}
						} else {
							// 物件番号
							output.append(COL_SEPARATOR);
							// ステータス
							output.append(COL_SEPARATOR);
							// 物件名
							output.append(COL_SEPARATOR);
							// メーカー名
							output.append(COL_SEPARATOR);
							// 型式(品番)
							output.append(COL_SEPARATOR);
							// 製造番号
							output.append(COL_SEPARATOR);
							// 台数
							output.append(COL_SEPARATOR);
							// 設置先
							output.append(COL_SEPARATOR);
							// 残価
							output.append(COL_SEPARATOR);
						}
					}
				} else {
					for (int index = 0; index < 5; index++) {
						// 物件番号
						output.append(COL_SEPARATOR);
						// ステータス
						output.append(COL_SEPARATOR);
						// 物件名
						output.append(COL_SEPARATOR);
						// メーカー名
						output.append(COL_SEPARATOR);
						// 型式(品番)
						output.append(COL_SEPARATOR);
						// 製造番号
						output.append(COL_SEPARATOR);
						// 台数
						output.append(COL_SEPARATOR);
						// 設置先
						output.append(COL_SEPARATOR);
						// 残価
						output.append(COL_SEPARATOR);
					}
				}
				// 保守契約区分（メンテ有無）
				output.append(shift(a006Dto.getMfstcntckbnMntpre()) + COL_SEPARATOR);
				// 代理受領
				output.append(shift(a006Dto.getAgencyrecv()) + COL_SEPARATOR);
				if (daikinFlag) {
					// 販売店名
					output.append(shift(a006Dto.getDealernm()) + COL_SEPARATOR);
					// 供給先名１
					output.append(shift(a006Dto.getSupplynm1()) + COL_SEPARATOR);
					// 供給先名２
					output.append(shift(a006Dto.getSupplynm2()) + COL_SEPARATOR);
				}
				// サプライヤコード
				output.append(shift(a006Dto.getSupplierCd()) + COL_SEPARATOR);
				// サプライヤ名
				output.append(shift(a006Dto.getSupplierName()) + COL_SEPARATOR);

				// 検収日
				if (!StringUtil.isEmpty(a006Dto.getAnkKenmd())) {
					output.append(
							DateUtil.formatDate(a006Dto.getAnkKenmd(), DateUtil.getFormatString("0")) + COL_SEPARATOR);
				} else {
					output.append(COL_SEPARATOR);
				}
				// 満了日
				if (!StringUtil.isEmpty(a006Dto.getAnkmanriobi())) {
					output.append(DateUtil.formatDate(a006Dto.getAnkmanriobi(), DateUtil.getFormatString("0"))
							+ COL_SEPARATOR);
				} else {
					output.append(COL_SEPARATOR);
				}
				if (orderFileFlag == true) {
					output.append(shift(a006Dto.getDigitalorderfileNm()) + COL_SEPARATOR);
					if (StringUtil.equals(a006Dto.getDigitalorderfileShowFlag(), "1")) {
						output.append(shift(a006Dto.getOrderfileIssueDate()) + COL_SEPARATOR);
						output.append(shift(a006Dto.getOrderfileAmount()) + COL_SEPARATOR);
						// 消費税
						output.append(
								shift(NumberUtil.formatNumber(String.valueOf(a006Dto.getSumItemPriceTax()), "###,###"))
										+ COL_SEPARATOR);
						// メンテナンス業務手数料
						if ("1".equals(a006Dto.getMf_showFlg()) && !StringUtil.isBlank(a006Dto.getMf_subtotal())) {
							output.append(shift(a006Dto.getMf_subtotal()) + COL_SEPARATOR);
						} else {
							output.append(shift("") + COL_SEPARATOR);
						}

						// 手数料等
						if ("1".equals(a006Dto.getHdl_showFlg()) && !StringUtil.isBlank(a006Dto.getHdl_subtotal())) {
							output.append(shift(a006Dto.getHdl_subtotal()) + COL_SEPARATOR);
						} else {
							output.append(shift("") + COL_SEPARATOR);
						}

						// 他請求
						if ("1".equals(a006Dto.getCxl_showFlg()) && !StringUtil.isBlank(a006Dto.getCxl_subtotal())) {
							output.append(shift(a006Dto.getCxl_subtotal()) + COL_SEPARATOR);
						} else {
							output.append(shift("") + COL_SEPARATOR);
						}
					} else {
						output.append(shift("") + COL_SEPARATOR);
						output.append(shift("") + COL_SEPARATOR);
						output.append(shift("") + COL_SEPARATOR);
						// メンテナンス業務手数料
						output.append(shift("") + COL_SEPARATOR);
						// 手数料等
						output.append(shift("") + COL_SEPARATOR);
						// 他請求
						output.append(shift("") + COL_SEPARATOR);
					}
				}
				// 承認番号
				output.append(shift(a006Dto.getAnkTyumonNo()) + COL_SEPARATOR);
				removeLastComma(output);
				output.append(ROW_SEPARATOR);
			}
		}
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * 現行ソースにこのmethodが使用されない。 カンマを分割符として、CVSファイルのダウンロード機能を実現
	 *
	 * @param title          出力ファイルTitle
	 * @param column_name    データ対象の中に、Columnのキー
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executeCSVKeiTai(String jobID, List<?> body, HttpServletResponse response, Map<?, ?> kensakuJKN,
			String filename) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();

		// ヘッダ0
		String[] title0 = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + header_title_0Suffix),
				",");
		// ヘッダ1
		String[] title1 = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + header_title_1Suffix),
				",");
		// ヘッダ2
		String[] title2 = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + header_title_2Suffix),
				",");

		// ボディのタイトル
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
		// ボディのフィイルド
		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");

		// システム時間
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());

		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");

		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition", "attachment; filename=" + filename);

		StringBuffer output = new StringBuffer();

		// 出力日
		output.append(shift(title0[0]) + COL_SEPARATOR);
		output.append(shift(strSysdate));
		output.append(ROW_SEPARATOR);

		// 検索条件を出力
		if ((kensakuJKN != null) && (kensakuJKN.size() > 0)) {
			for (int i = 0; i < kensakuJKN.size(); i++) {
				output.append(shift(title1[i]) + COL_SEPARATOR);
				output.append(shift(title2[i]) + COL_SEPARATOR);
				output.append(shift(kensakuJKN.get(i)) + COL_SEPARATOR);
				removeLastComma(output);
				output.append(ROW_SEPARATOR);
			}
		}

		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}
		// データを配列に格納する。
		if ((body != null) && (body.size() > 0)) {
			Object obj = null;
			for (int i = 0; i < body.size(); i++) {

				if (body.get(i) == null)
					break;
				obj = body.get(i);
				if (obj instanceof List) {
					List<?> objList = (List<?>) obj;
					for (int j = 0; j < objList.size(); j++) {
						output.append(shift(objList.get(j)) + COL_SEPARATOR);
					}
				} else if (obj instanceof Map) {
					for (int j = 0; j < field.length; j++) {
						output.append(shift(((Map<?, ?>) obj).get(field[j])) + COL_SEPARATOR);
					}
				} else {
					for (int j = 0; j < field.length; j++) {
						try {
							output.append(shift(BeanUtils.getProperty(obj, field[j])) + COL_SEPARATOR);
						} catch (Exception e) {
							throw new LocalRuntimeException(MessageConstant.ERROR002, "対象GETメソッドが不正です。", e);
						}
					}
				}
				removeLastComma(output);
				output.append(ROW_SEPARATOR);
			}
		}

		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}

	}

	/**
	 * A007カンマを分割符として、CVSファイルのダウンロード機能を実現
	 *
	 * @param title          出力ファイルTitle
	 * @param column_name    データ対象の中に、Columnのキー
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executeCSV(String jobID, List<?> body, HttpServletResponse response, String userName,
			Map<?, ?> kensakuJKN, String filename, Boolean daikinFlag, String digitalOrderFlag) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title;
		String[] field;
		if (daikinFlag) {
			// 電子注文利用可
			if ("01".equals(digitalOrderFlag)) {
				title = StringUtil.splitPreserveAllTokens(
						csv.getEncodePropertyCP943C(jobID + titleSuffix_daikindigitalOrder), ",");
				field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix_daikindigitalOrder),
						",");
			} else {
				title = StringUtil.splitPreserveAllTokens(
						csv.getEncodePropertyCP943C(jobID + SystemConstant.DAIKIN_TITLE_SUFFIX), ",");
				field = StringUtil
						.splitPreserveAllTokens(csv.getPropertyString(jobID + SystemConstant.DAIKIN_FIELD_SUFFIX), ",");
			}
		} else {
			// 電子注文利用可
			if ("01".equals(digitalOrderFlag)) {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix_digitalOrder),
						",");
				field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix_digitalOrder), ",");
			} else {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
				field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
			}
		}
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする

		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition", "attachment; filename=" + filename);

		StringBuffer output = new StringBuffer();

		output.append(shift(userName));
		output.append(ROW_SEPARATOR);
		if ((kensakuJKN != null) && (kensakuJKN.size() > 0)) {
			for (int i = 0; i < kensakuJKN.size(); i++) {
				output.append(shift(kensakuJKN.get(i)) + COL_SEPARATOR);
			}
			removeLastComma(output);
		}
		output.append(ROW_SEPARATOR);

		output.append(shift("No.") + COL_SEPARATOR);
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}

		// データを配列に格納する。
		if ((body != null) && (body.size() > 0)) {
			Object obj = null;
			for (int i = 0; i < body.size(); i++) {

				if (body.get(i) == null)
					break;

				output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
				obj = body.get(i);
				if (obj instanceof List) {
					List<?> objList = (List<?>) obj;
					for (int j = 0; j < objList.size(); j++) {
						output.append(shift(objList.get(j)) + COL_SEPARATOR);
					}
				} else if (obj instanceof Map) {
					for (int j = 0; j < field.length; j++) {
						output.append(shift(((Map<?, ?>) obj).get(field[j])) + COL_SEPARATOR);
					}
				} else {
					for (int j = 0; j < field.length; j++) {
						try {
							output.append(shift(BeanUtils.getProperty(obj, field[j])) + COL_SEPARATOR);
						} catch (Exception e) {
							throw new LocalRuntimeException(MessageConstant.ERROR002, "対象GETメソッドが不正です。", e);
						}
					}
				}
				removeLastComma(output);
				output.append(ROW_SEPARATOR);
			}
		}
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * A009「取扱店別一覧」のＣＳＶファイル出力
	 *
	 * @param title          出力ファイルTitle
	 * @param column_name    データ対象の中に、Columnのキー
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executeSyukeyi(String jobID, List<?> body, HttpServletResponse response) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		String filename = "NyuuKin";
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition", "attachment; filename=" + filename);

		StringBuffer output = new StringBuffer();
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}

		// データを配列に格納する。
		if ((body != null) && (body.size() > 0)) {
			Object obj = null;
			for (int i = 0; i < body.size(); i++) {
				obj = body.get(i);
				if (obj instanceof List) {
					List<?> objList = (List<?>) obj;
					for (int j = 0; j < objList.size(); j++) {
						output.append(shift(objList.get(j)) + COL_SEPARATOR);
					}
				} else if (obj instanceof Map) {
					for (int j = 0; j < field.length; j++) {
						output.append(shift(((Map<?, ?>) obj).get(field[j])) + COL_SEPARATOR);
					}
				} else {
					for (int j = 0; j < field.length; j++) {
						try {
							output.append(shift(BeanUtils.getProperty(obj, field[j])) + COL_SEPARATOR);
						} catch (Exception e) {
							throw new LocalRuntimeException(MessageConstant.ERROR002, "対象GETメソッドが不正です。", e);
						}
					}
				}
				removeLastComma(output);
				output.append(ROW_SEPARATOR);
			}
		}
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * IEでPDF表示機能を実現
	 *
	 * @param response
	 * @param fileFullName
	 */
	public static void outPDF(HttpServletResponse response, String fileFullName) {
		InputStream in = null;
		ServletOutputStream ot = null;
		try {

			response.reset();

			ot = response.getOutputStream();
			response.getOutputStream();
			response.setContentType("application/pdf");
			in = new BufferedInputStream(new FileInputStream(fileFullName));

			int ch;

			while ((ch = in.read()) != -1) {
				ot.print((char) ch);

			}
		} catch (Exception e) {

			e.printStackTrace();
		} finally {
			if (in != null) {
				try {
					in.close();
				} catch (IOException e) {

					e.printStackTrace();
				}
			}
			if (ot != null) {
				try {
					ot.flush();
					ot.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}

	}

	/**
	 * IEでPDF表示機能を実現
	 * 
	 * @param response
	 * @param fileFullName
	 */
	public static String getPDF(String srcFile, String destFile) {
		InputStream is = null;
		OutputStream os = null;

		try {
			is = new BufferedInputStream(new FileInputStream(srcFile));
			os = new BufferedOutputStream(new FileOutputStream(destFile));

			byte[] b = new byte[256];
			int len = 0;
			// 現行では使っていないため、コメントアウト
//			String str = null;
//			StringBuilder sb = new StringBuilder();
			try {
				while ((len = is.read(b)) != -1) {
					os.write(b, 0, len);

				}
				os.flush();
			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				if (is != null) {
					try {
						is.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} finally {
			if (os != null) {
				try {
					os.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}

		return destFile;
	}

	/**
	 * 営業支援、満了予定契約CSV出力
	 * 
	 * @param jobID    JobID
	 * @param body     出力データ
	 * @param response レスポンス
	 */
	public void executeCSVManryou(String jobID, List<EOTGridKeiyakuListDto> body, HttpServletResponse response,
			String userName) {
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		// ボディのタイトル
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");

		String fileName = "Keiyaku";
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			fileName = fileName + "_" + DateUtil.getNowDate() + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			fileName = fileName + "_" + DateUtil.getNowDate() + ".txt";
		}

		response.addHeader("Content-Disposition", "attachment; filename=" + fileName);
		// システム時間
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());

		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");

		StringBuffer output = new StringBuffer();

		output.append(shift(userName));
		output.append(ROW_SEPARATOR);
		output.append(shift(strSysdate));
		output.append(ROW_SEPARATOR);

		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}

		// データを配列に格納する。
		if ((body != null) && (body.size() > 0)) {

			for (int i = 0; i < body.size(); i++) {
				EOTGridKeiyakuListDto eotGridKeiyakuListDto = body.get(i);

				// No.
				output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
				// ステータス
				output.append(shift(eotGridKeiyakuListDto.getAnksts_a()) + COL_SEPARATOR);
				// 契約番号
				output.append(shift(eotGridKeiyakuListDto.getAnkkeino()) + COL_SEPARATOR);
				// 契約者名
				output.append(shift(eotGridKeiyakuListDto.getKnjkeinam()) + COL_SEPARATOR);
				// 住所
				output.append(shift(eotGridKeiyakuListDto.getKnjjusho()) + COL_SEPARATOR);
				// 物件名(代表)
				output.append(shift(eotGridKeiyakuListDto.getKnjhinnam()) + COL_SEPARATOR);
				// 月額
				output.append(shift(eotGridKeiyakuListDto.getNumgetgak()) + COL_SEPARATOR);
				// 契約期間
				output.append(shift(eotGridKeiyakuListDto.getNumkeicnt()) + COL_SEPARATOR);
				// 満了予定期間指定
				output.append(shift(eotGridKeiyakuListDto.getManriobishitei()) + COL_SEPARATOR);
				// 想定残高
				output.append(shift(NumberUtil.formatNumber(eotGridKeiyakuListDto.getNumsotzango(), "###,###"))
						+ COL_SEPARATOR);
				// 支払完了
				output.append(shift(eotGridKeiyakuListDto.getAnkkanym()) + COL_SEPARATOR);

				List<EOTGridBukkennListDto> eotGridBukkennList = eotGridKeiyakuListDto.getEotGridBukkennList();

				if (eotGridBukkennList != null) {
					for (int index = 0; index < 5; index++) {
						if (index < eotGridBukkennList.size()) {
							EOTGridBukkennListDto eotGridBukkennListDto = eotGridBukkennList.get(index);
							// 物件番号
							output.append(shift(eotGridBukkennListDto.getAnkbushucd()) + COL_SEPARATOR);
							// ステータス
							output.append(shift(eotGridBukkennListDto.getAnksts_b()) + COL_SEPARATOR);
							// 物件名
							output.append(shift(eotGridBukkennListDto.getKnjbushukjnm()) + COL_SEPARATOR);
							// メーカー名
							output.append(shift(eotGridBukkennListDto.getKnjmekanm()) + COL_SEPARATOR);
							// 型式(品番)
							output.append(shift(eotGridBukkennListDto.getAnkkata()) + COL_SEPARATOR);
							// 製造番号
							output.append(shift(eotGridBukkennListDto.getAnkseizaonum()) + "\t" + COL_SEPARATOR);
							// 台数
							output.append(shift(eotGridBukkennListDto.getNumtaisuu()) + COL_SEPARATOR);
							// 設置先
							output.append(shift(eotGridBukkennListDto.getKnjsechijusho()) + COL_SEPARATOR);
						} else {
							// 物件番号
							output.append(COL_SEPARATOR);
							// ステータス
							output.append(COL_SEPARATOR);
							// 物件名
							output.append(COL_SEPARATOR);
							// メーカー名
							output.append(COL_SEPARATOR);
							// 型式(品番)
							output.append(COL_SEPARATOR);
							// 製造番号
							output.append(COL_SEPARATOR);
							// 台数
							output.append(COL_SEPARATOR);
							// 設置先
							output.append(COL_SEPARATOR);
						}
					}
				} else {
					for (int index = 0; index < 5; index++) {
						// 物件番号
						output.append(COL_SEPARATOR);
						// ステータス
						output.append(COL_SEPARATOR);
						// 物件名
						output.append(COL_SEPARATOR);
						// メーカー名
						output.append(COL_SEPARATOR);
						// 型式(品番)
						output.append(COL_SEPARATOR);
						// 製造番号
						output.append(COL_SEPARATOR);
						// 台数
						output.append(COL_SEPARATOR);
						// 設置先
						output.append(COL_SEPARATOR);
					}
				}

				removeLastComma(output);
				output.append(ROW_SEPARATOR);
			}
		}

		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}

	}

	/**
	 * IEでExcel表示機能を実現
	 *
	 * @param response
	 * @param fileFullName
	 */
	public static void outExcel(HttpServletResponse response, String fileFullName, String fileName) {
		InputStream in = null;
		ServletOutputStream ot = null;
		try {
			response.reset();
			response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
			ot = response.getOutputStream();
			response.getOutputStream();
			response.setContentType("application/xlsx; charset=Shift-JIS");
			in = new BufferedInputStream(new FileInputStream(fileFullName));

			int ch;

			while ((ch = in.read()) != -1) {
				ot.write(ch);
			}
		} catch (Exception e) {

			e.printStackTrace();
		} finally {
			if (in != null) {
				try {
					in.close();
				} catch (IOException e) {

					e.printStackTrace();
				}
			}
			if (ot != null) {
				try {
					ot.flush();
					ot.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}

	}

	/**
	 * C006申込情報CSVファイルダウンロード
	 *
	 * @param filename       ファイル名
	 * @param tableHeader    帳票のタイトル
	 * @param jobID          出力ファイルTitle
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executeApplicationsCsvDownload(String filename, String tableHeader, String jobID, List<A007Dto> body,
			HttpServletResponse response, HttpServletRequest request, C006Dto inputC006Dto, boolean daikinFlag) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		String[] title;
		String[] field;
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		if (daikinFlag) {
			if ("1".equals(inputC006Dto.getDigitalorderfileFlag())) {
				title = StringUtil.splitPreserveAllTokens(
						csv.getEncodePropertyCP943C(jobID + titleSuffix_daikindigitalOrder), ",");
				field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix_daikindigitalOrder),
						",");
			} else {
				title = StringUtil.splitPreserveAllTokens(
						csv.getEncodePropertyCP943C(jobID + SystemConstant.DAIKIN_TITLE_SUFFIX), ",");
				field = StringUtil
						.splitPreserveAllTokens(csv.getPropertyString(jobID + SystemConstant.DAIKIN_FIELD_SUFFIX), ",");
			}
		} else {
			// 電子注文利用可
			if ("1".equals(inputC006Dto.getDigitalorderfileFlag())) {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix_digitalOrder),
						",");
				field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix_digitalOrder), ",");
			} else {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
				field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
			}
		}
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition", "attachment; filename=" + filename);
		StringBuffer output = new StringBuffer();
		output.append(shift(tableHeader));
		output.append(ROW_SEPARATOR);
		Map<Integer, String> para = new HashMap<>();

		// 今時の処理
		String nowDate = DateUtil.getDateString(String.valueOf(DateUtil.getNowDate()), "yyyy/MM/dd HH:mm:ss");

		para.put(0, nowDate);

		para.put(1, "");

		para.put(2, "");

		para.put(3, "");

		if (!StringUtil.isEmpty(DateUtil.chgSeirekiToWareki2(inputC006Dto.getPageMosymdFr().replace("/", "")))) {
			para.put(4, inputC006Dto.getPageMosymdFr());
		} else {
			para.put(4, "");
		}

		if (!StringUtil.isEmpty(DateUtil.chgSeirekiToWareki2(inputC006Dto.getPageMosymdTo().replace("/", "")))) {
			para.put(5, inputC006Dto.getPageMosymdTo());
		} else {
			para.put(5, "");
		}

		if ((para != null) && (para.size() > 0)) {
			for (int i = 0; i < para.size(); i++) {
				output.append(shift(para.get(i)) + COL_SEPARATOR);
			}
			removeLastComma(output);
		}
		output.append(ROW_SEPARATOR);
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}
		// table body start
		try {
			// データを配列に格納する。
			if ((body != null) && (body.size() > 0)) {
				for (int i = 0; i < body.size(); i++) {
					output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
					A007Dto a007Dto = body.get(i);
					for (int j = 0; j < field.length; j++) {
						Method method = a007Dto.getClass()
								.getMethod("get" + field[j].substring(0, 1).toUpperCase() + field[j].substring(1));
						output.append(shift((String) method.invoke(a007Dto)) + COL_SEPARATOR);
					}
					removeLastComma(output);
					output.append(ROW_SEPARATOR);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// table body end
		// CSVファイルダウンロード
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * C006契約情報CSVファイルダウンロード
	 *
	 * @param filename       ファイル名
	 * @param tableHeader    帳票のタイトル
	 * @param jobID          出力ファイルTitle
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executeContractCsvDownload(String filename, String tableHeader, String jobID, List<A006Dto> body,
			HttpServletResponse response, HttpServletRequest request, C006Dto inputC006Dto, boolean daikinFlag) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title = null;
		Boolean orderFileFlag = false;
		if (StringUtil.equals("1", inputC006Dto.getDigitalorderfileFlag())) {
			orderFileFlag = true;
			if (daikinFlag) {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix3), ",");
			} else {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix2), ",");
			}
		} else {
			if (daikinFlag) {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix1), ",");
			} else {
				title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
			}
		}
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition", "attachment; filename=" + filename);
		StringBuffer output = new StringBuffer();
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());
		output.append(shift(tableHeader));
		output.append(ROW_SEPARATOR);
		output.append(shift(strSysdate));
		output.append(ROW_SEPARATOR);
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}
		try {
			// データを配列に格納する。
			if ((body != null) && (body.size() > 0)) {
				for (int i = 0; i < body.size(); i++) {
					A006Dto a006Dto = (A006Dto) body.get(i);
					// No.
					output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
					// ステータス
					output.append(shift(a006Dto.getAnksts_a()) + COL_SEPARATOR);
					// 契約番号
					output.append(shift(a006Dto.getAnkKeino()) + COL_SEPARATOR);
					// 再リース回数
					output.append(shift(a006Dto.getNumleasecnt()) + COL_SEPARATOR);
					// 制度
					output.append(shift(a006Dto.getIndYoshikiName()) + COL_SEPARATOR);
					// 電子契約区分
					output.append(shift(a006Dto.getDigitalcontractNm()) + COL_SEPARATOR);
					// 契約者名
					output.append(shift(a006Dto.getKnjKeinam()) + COL_SEPARATOR);
					// 住所
					output.append(shift(a006Dto.getKnjJusho()) + COL_SEPARATOR);
					// 物件名(代表)
					output.append(shift(a006Dto.getKnjHinnam()) + COL_SEPARATOR);
					// 契約年月日
					if (StringUtil.isBlank(a006Dto.getAnkKeiymd())) {
						output.append(shift("") + COL_SEPARATOR);
					} else {
						output.append(shift(DateUtil.formatDate(a006Dto.getAnkKeiymd(), DateUtil.getFormatString("0")))
								+ COL_SEPARATOR);
					}
					// 月額(税抜)／支払総額
					output.append(shift(a006Dto.getMoneyAmt()) + COL_SEPARATOR);
					// 契約期間／契約回数
					output.append(shift(a006Dto.getNumKeicnt()) + COL_SEPARATOR);
					// 満了予定期間指定
					// 「満了予定期間指定」編集
					if ("0".equals(a006Dto.getManriobishitei())) {
						output.append(shift(SystemConstant.SEP_HALFYEAR) + COL_SEPARATOR);
					} else if ("1".equals(a006Dto.getManriobishitei())) {
						output.append(shift(SystemConstant.SEP_HALF2ONEYEAR) + COL_SEPARATOR);
					} else if ("2".equals(a006Dto.getManriobishitei())) {
						output.append(shift(SystemConstant.SEP_ONE2TWOYEAR) + COL_SEPARATOR);
					} else if ("3".equals(a006Dto.getManriobishitei())) {
						output.append(shift(SystemConstant.SEP_TWO2THREEYEAR) + COL_SEPARATOR);
					} else {
						output.append(shift("") + COL_SEPARATOR);
					}
					// 想定残高
					output.append(shift(a006Dto.getNumSotzango()) + COL_SEPARATOR);
					// 支払完了
					output.append(shift(a006Dto.getAnkKanym()) + COL_SEPARATOR);
					List<A006SubDto> a006DtoList = a006Dto.getItemSub();
					if (a006DtoList != null) {
						for (int index = 0; index < 5; index++) {
							if (index < a006DtoList.size()) {
								A006SubDto a006Dto_bukken = a006DtoList.get(index);
								// 物件番号
								output.append(shift(a006Dto_bukken.getAnkbushucd()) + COL_SEPARATOR);
								// ステータス
								output.append(shift(a006Dto_bukken.getAnksts_b()) + COL_SEPARATOR);
								// 物件名
								output.append(shift(a006Dto_bukken.getKnjbushukjnm()) + COL_SEPARATOR);
								// メーカー名
								output.append(shift(a006Dto_bukken.getKnjmekanm()) + COL_SEPARATOR);
								// 型式(品番)
								output.append(shift(a006Dto_bukken.getAnkkata()) + COL_SEPARATOR);
								// 製造番号
								output.append(shift(a006Dto_bukken.getAnkseizaonum()) + "\t" + COL_SEPARATOR);
								// 台数
								output.append(shift(a006Dto_bukken.getNumtaisuu()) + COL_SEPARATOR);
								// 設置先
								output.append(shift(a006Dto_bukken.getKnjsechijusho()) + COL_SEPARATOR);
								// 残価
								if (!"2".equals(a006Dto.getSec_torihikisyuruikbn())
										&& !"3".equals(a006Dto.getSec_torihikisyuruikbn())) {
									output.append(shift(a006Dto_bukken.getAnkzanka()) + COL_SEPARATOR);
								} else {
									output.append(COL_SEPARATOR);
								}
							} else {
								// 物件番号
								output.append(COL_SEPARATOR);
								// ステータス
								output.append(COL_SEPARATOR);
								// 物件名
								output.append(COL_SEPARATOR);
								// メーカー名
								output.append(COL_SEPARATOR);
								// 型式(品番)
								output.append(COL_SEPARATOR);
								// 製造番号
								output.append(COL_SEPARATOR);
								// 台数
								output.append(COL_SEPARATOR);
								// 設置先
								output.append(COL_SEPARATOR);
								// 残価
								output.append(COL_SEPARATOR);
							}
						}
					} else {
						for (int index = 0; index < 5; index++) {
							// 物件番号
							output.append(COL_SEPARATOR);
							// ステータス
							output.append(COL_SEPARATOR);
							// 物件名
							output.append(COL_SEPARATOR);
							// メーカー名
							output.append(COL_SEPARATOR);
							// 型式(品番)
							output.append(COL_SEPARATOR);
							// 製造番号
							output.append(COL_SEPARATOR);
							// 台数
							output.append(COL_SEPARATOR);
							// 設置先
							output.append(COL_SEPARATOR);
							// 残価
							output.append(COL_SEPARATOR);
						}
					}
					// 保守契約区分（メンテ有無）
					output.append(shift(a006Dto.getMfstcntckbnMntpreNm()) + COL_SEPARATOR);
					// 代理受領
					output.append(shift(a006Dto.getAgencyrecv()) + COL_SEPARATOR);
					if (daikinFlag) {
						// 販売店名
						if (!StringUtil.isEmpty(a006Dto.getDealernm())) {
							output.append(shift(a006Dto.getDealernm()) + COL_SEPARATOR);
						} else {
							output.append(COL_SEPARATOR);
						}
						// 供給先名１
						if (!StringUtil.isEmpty(a006Dto.getSupplynm1())) {
							output.append(shift(a006Dto.getSupplynm1()) + COL_SEPARATOR);
						} else {
							output.append(COL_SEPARATOR);
						}
						// 供給先名２
						if (!StringUtil.isEmpty(a006Dto.getSupplynm2())) {
							output.append(shift(a006Dto.getSupplynm2()) + COL_SEPARATOR);
						} else {
							output.append(COL_SEPARATOR);
						}
					}
					// サプライヤコード
					output.append(shift(a006Dto.getSupplierCd()) + COL_SEPARATOR);
					// サプライヤ名
					output.append(shift(a006Dto.getSupplierName()) + COL_SEPARATOR);
					// 検収日
					if (!StringUtil.isEmpty(a006Dto.getAnkKenmd())) {
						output.append(DateUtil.formatDate(a006Dto.getAnkKenmd(), DateUtil.getFormatString("0"))
								+ COL_SEPARATOR);
					} else {
						output.append(COL_SEPARATOR);
					}
					// 満了日
					if (!StringUtil.isEmpty(a006Dto.getAnkmanriobi())) {
						output.append(DateUtil.formatDate(a006Dto.getAnkmanriobi(), DateUtil.getFormatString("0"))
								+ COL_SEPARATOR);
					} else {
						output.append(COL_SEPARATOR);
					}
					if (orderFileFlag) {
						// 電子注文区分
						output.append(shift(a006Dto.getDigitalorderfileNm()) + COL_SEPARATOR);
						if (StringUtil.equals(a006Dto.getDigitalorderfileShowFlag(), "1")) {
							// 電子注文日
							output.append(shift(a006Dto.getOrderfileIssueDate()) + COL_SEPARATOR);
							// 電子注文金額
							output.append(shift(a006Dto.getOrderfileAmount()) + COL_SEPARATOR);
							// 消費税
							output.append(shift(
									NumberUtil.formatNumber(String.valueOf(a006Dto.getSumItemPriceTax()), "###,###"))
									+ COL_SEPARATOR);
							// メンテナンス業務手数料
							if ("1".equals(a006Dto.getMf_showFlg()) && !StringUtil.isBlank(a006Dto.getMf_subtotal())) {
								output.append(shift(a006Dto.getMf_subtotal()) + COL_SEPARATOR);
							} else {
								output.append(shift("") + COL_SEPARATOR);
							}

							// 手数料等
							if ("1".equals(a006Dto.getHdl_showFlg())
									&& !StringUtil.isBlank(a006Dto.getHdl_subtotal())) {
								output.append(shift(a006Dto.getHdl_subtotal()) + COL_SEPARATOR);
							} else {
								output.append(shift("") + COL_SEPARATOR);
							}

							// 他請求
							if ("1".equals(a006Dto.getCxl_showFlg())
									&& !StringUtil.isBlank(a006Dto.getCxl_subtotal())) {
								output.append(shift(a006Dto.getCxl_subtotal()) + COL_SEPARATOR);
							} else {
								output.append(shift("") + COL_SEPARATOR);
							}
						} else {
							output.append(shift("") + COL_SEPARATOR);
							output.append(shift("") + COL_SEPARATOR);
							output.append(shift("") + COL_SEPARATOR);
							// メンテナンス業務手数料
							output.append(shift("") + COL_SEPARATOR);
							// 手数料等
							output.append(shift("") + COL_SEPARATOR);
							// 他請求
							output.append(shift("") + COL_SEPARATOR);
						}
					}
					// 承認番号
					output.append(shift(a006Dto.getAnkTyumonNo()) + COL_SEPARATOR);
					removeLastComma(output);
					output.append(ROW_SEPARATOR);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// CSVファイルダウンロード
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * C006入金予定実績情報CSVファイルダウンロード
	 *
	 * @param filename       ファイル名
	 * @param tableHeader    帳票のタイトル
	 * @param jobID          出力ファイルTitle
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executePaymentdCsvDownload(String filename, String tableHeader, String jobID, List<C006Dto> body,
			HttpServletResponse response, HttpServletRequest request, C006Dto inputC006Dto) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition", "attachment; filename=" + filename);
		StringBuffer output = new StringBuffer();
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());
		String paymentdFrom = inputC006Dto.getPagePaymentdFr();
		String paymentdTo = inputC006Dto.getPagePaymentdTo();
		output.append(shift(tableHeader));
		output.append(ROW_SEPARATOR);
		output.append(shift(strSysdate));
		output.append(COL_SEPARATOR);
		if (!StringUtil.isBlank(paymentdTo)) {
			output.append(shift("入金開始日"));
			output.append(COL_SEPARATOR);
			output.append(shift(paymentdFrom));
			output.append(COL_SEPARATOR);
		}
		if (!StringUtil.isBlank(paymentdTo)) {
			output.append(shift("入金終了日"));
			output.append(COL_SEPARATOR);
			output.append(shift(paymentdTo));
			output.append(COL_SEPARATOR);
		}
		removeLastComma(output);
		output.append(ROW_SEPARATOR);
		if (body != null && body.size() > 0) {
			String anksvksnymd = body.get(0).getAnksvksnymd();
			anksvksnymd = DateUtil.getYMD(anksvksnymd);
			output.append(shift(anksvksnymd + "点の入金予定実績です。"));
		}
		output.append(ROW_SEPARATOR);
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}

		// table body start
		String strKeiyakuNo = "";

		// 入金予定実績情報CSVファイルダウンロード
		try {
			// データを配列に格納する。
			if ((body != null) && (body.size() > 0)) {
				for (int i = 0; i < body.size(); i++) {
					output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
					C006Dto c006Dto = body.get(i);
					for (int j = 0; j < field.length; j++) {
						Method method = c006Dto.getClass()
								.getMethod("get" + field[j].substring(0, 1).toUpperCase() + field[j].substring(1));

						if ("ankkeino".equals(field[j])) {
							strKeiyakuNo = shift(StringUtil.trimAll((String) method.invoke(c006Dto)));
							if (null != strKeiyakuNo && strKeiyakuNo.length() > 10) {
								strKeiyakuNo = strKeiyakuNo.substring(0, 10) + "-" + strKeiyakuNo.substring(10);
							}
						} else {
							strKeiyakuNo = shift(StringUtil.trimAll((String) method.invoke(c006Dto)));
						}
						output.append(strKeiyakuNo + COL_SEPARATOR);
					}
					removeLastComma(output);

					// 機種番号
					output.append("\t" + ROW_SEPARATOR);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// table body end
		// CSVファイルダウンロード
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * B008入金予定実績照会（入金日別一覧）CSV
	 *
	 * @param filename       ファイル名
	 * @param tableHeader    帳票のタイトル
	 * @param jobID          出力ファイルTitle
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executePaymentDayCsvDownload(String filename, String tableHeader, String jobID, List<B008Dto> body,
			HttpServletResponse response, HttpServletRequest request, B008Dto b008Dto) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		try {
			filename = new String(filename.getBytes("Shift-JIS"), "iso-8859-1");
			response.addHeader("Content-Disposition", "attachment; filename=" + filename);
		} catch (Exception e) {
			e.printStackTrace();
		}
		StringBuffer output = new StringBuffer();
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());
		output.append(shift(tableHeader));
		output.append(ROW_SEPARATOR);
		// CSVダウンロード時点
		output.append(shift("CSVダウンロード時点:" + strSysdate));
		output.append(COL_SEPARATOR);
		// サーバ更新日付
		if (body != null && body.size() > 0) {
			String anksvksnymd = body.get(0).getAnkSvKsnymd();
			anksvksnymd = DateUtil.getYMD(anksvksnymd);
			output.append(shift(anksvksnymd + "時点の入金予定実績です。"));
		}
		output.append(COL_SEPARATOR);
		// 選択された入金日
		output.append(shift("選択された入金日:" + ("1".equals(b008Dto.getSelectAnkShihaymd()) ? "すべて"
				: DateUtil.chgSeirekiToWareki(b008Dto.getSelectAnkShihaymd()).replace("/", "."))));
		output.append(ROW_SEPARATOR);
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}
		// table body start

		// 入金予定実績情報CSVファイルダウンロード
		try {
			// データを配列に格納する。
			if ((body != null) && (body.size() > 0)) {
				for (int i = 0; i < body.size(); i++) {
					output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
					B008Dto b008Dto2 = body.get(i);
					// 支払日を取得
					String ankShihaymd = b008Dto2.getSeyirekikshihaymd();
					// 入金日
					// 入金日/支払日->年号YY.MM.DD
					ankShihaymd = DateUtil.chgSeirekiToWareki(ankShihaymd);
					// 和暦変換
					output.append(shift(ankShihaymd.replace("/", ".")) + COL_SEPARATOR);
					// ステータス
					output.append(shift(StringUtil.trimAll(b008Dto2.getStatus())) + COL_SEPARATOR);
					if ("1".equals(b008Dto2.getAnkShiHoho())) {
						// 入金予定額総額（貴社負担額控除後）①
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getShihagaksum(), "###,###")) + COL_SEPARATOR);
						// 振込手数料②
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getNumFuteryo(), "###,###")) + COL_SEPARATOR);
						// 合計（①-②）
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getNumTtlkin(), "###,###")) + COL_SEPARATOR);
						// 他店等への支払予定額総額
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getHshihagaksum(), "###,###")) + COL_SEPARATOR);
					} else {
						// 入金予定額総額（貴社負担額控除後）①
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getShihagaksum(), "###,###")) + COL_SEPARATOR);
						// 振込手数料②
						output.append(COL_SEPARATOR);
						// 合計（①-②）
						output.append(COL_SEPARATOR);
						// 他店等への支払予定額総額
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getHshihagaksum(), "###,###")) + COL_SEPARATOR);
					}
					removeLastComma(output);
					output.append(ROW_SEPARATOR);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// table body end
		// CSVファイルダウンロード
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * B009入金予定実績照会（取扱店別一覧）CSV
	 *
	 * @param filename       ファイル名
	 * @param tableHeader    帳票のタイトル
	 * @param jobID          出力ファイルTitle
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executePaymentStoreCsvDownload(String filename, String tableHeader, String jobID, List<B008Dto> body,
			HttpServletResponse response, HttpServletRequest request, B008Dto b008Dto) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		try {
			filename = new String(filename.getBytes("Shift-JIS"), "iso-8859-1");
			response.addHeader("Content-Disposition", "attachment; filename=" + filename);
		} catch (Exception e) {
			e.printStackTrace();
		}
		StringBuffer output = new StringBuffer();
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());
		// １行目
		output.append(shift(tableHeader));
		output.append(ROW_SEPARATOR);
		// ２行目
		// CSVダウンロード時点
		output.append(shift("CSVダウンロード時点:" + strSysdate));
		output.append(COL_SEPARATOR);
		// サーバ更新日付
		output.append(shift(DateUtil.getYMD(StringUtil.nullToBlank(b008Dto.getAnkSvKsnymd())) + "時点の入金予定実績です。"));
		output.append(COL_SEPARATOR);
		// 入金日
		output.append(shift("入金日:" + StringUtil.nullToBlank(b008Dto.getWarekiShihaymd())));
		output.append(COL_SEPARATOR);
		// ステータス
		output.append(shift("ステータス:" + StringUtil.nullToBlank(b008Dto.getStatus())));
		output.append(COL_SEPARATOR);
		// 入金先コード
		output.append(shift("入金先:" + StringUtil.nullToBlank(b008Dto.getPaymentCode())));
		output.append(COL_SEPARATOR);
		// 入金先名
		output.append(shift("入金先名:" + StringUtil.nullToBlank(b008Dto.getPaymentName())));
		output.append(ROW_SEPARATOR);
		// ３行目
		if ("1".equals(b008Dto.getAnkShiHoho())) {
			// 金融機関名
			if (!StringUtils.isEmpty(b008Dto.getKnjGinnamN())) {
				output.append(shift("金融機関名:" + StringUtil.nullToBlank(b008Dto.getKnjGinnamN())));
				output.append(COL_SEPARATOR);
			}
			// 支店名
			if (!StringUtils.isEmpty(b008Dto.getKnjGinshinamN())) {
				output.append(shift("支店名:" + StringUtil.nullToBlank(b008Dto.getKnjGinshinamN())));
				output.append(COL_SEPARATOR);
			}
			// 種目
			if (!StringUtils.isEmpty(b008Dto.getYoshu())) {
				output.append(shift("種目:" + StringUtil.nullToBlank(b008Dto.getYoshu())));
				output.append(COL_SEPARATOR);
			}
			// 口座番号
			if (!StringUtils.isEmpty(b008Dto.getAnkKozano())) {
				output.append(shift("口座番号:" + StringUtil.nullToBlank(b008Dto.getAnkKozano())));
				output.append(COL_SEPARATOR);
			}
			// 口座名義人
			if (!StringUtils.isEmpty(b008Dto.getKnjKozamnam())) {
				output.append(shift("口座名義人:" + StringUtil.nullToBlank(b008Dto.getKnjKozamnam())));
			}

		} else if ("2".equals(b008Dto.getAnkShiHoho())) {
			// 手形お支払い期日
			if (!StringUtils.isEmpty(b008Dto.getDraftfixeddateymd())) {
				output.append(
						shift("手形お支払い期日:" + DateUtil.getYMD(StringUtil.nullToBlank(b008Dto.getDraftfixeddateymd()))));
			}
		}
		output.append(ROW_SEPARATOR);
		// ４行目
		if ("1".equals(b008Dto.getAnkShiHoho())) {
			// 入金予定額総額（貴社負担額控除後）
			output.append(shift("入金予定額総額(貴社負担額控除後)①:" + StringUtil.nullToBlank(b008Dto.getShihagaksum()) + "円"));
			output.append(COL_SEPARATOR);
			// 振込手数料
			output.append(shift("振込手数料②:" + StringUtil.nullToBlank(b008Dto.getNumFuteryo()) + "円"));
			output.append(COL_SEPARATOR);
			// 合計
			output.append(shift("合計(①-②):" + StringUtil.nullToBlank(b008Dto.getNumTtlkin()) + "円"));
			output.append(COL_SEPARATOR);
			// 他店等への支払予定額総額
			output.append(shift("他店等への支払予定額総額:" + StringUtil.nullToBlank(b008Dto.getHshihagaksum()) + "円"));

		} else {
			// 入金予定額総額（貴社負担額控除後）
			output.append(shift("入金予定額総額(貴社負担額控除後):" + StringUtil.nullToBlank(b008Dto.getShihagaksum()) + "円"));
			output.append(COL_SEPARATOR);
			// 他店等への支払予定額総額
			output.append(shift("他店等への支払予定額総額:" + StringUtil.nullToBlank(b008Dto.getHshihagaksum()) + "円"));
		}
		output.append(ROW_SEPARATOR);
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}
		// table body start

		// 入金予定実績情報CSVファイルダウンロード
		try {
			// データを配列に格納する。
			if ((body != null) && (body.size() > 0)) {
				for (int i = 0; i < body.size(); i++) {
					output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
					B008Dto b008Dto2 = body.get(i);
					// お取扱店名
					output.append(shift(StringUtil.trimAll(b008Dto2.getKnjStrNamn())) + COL_SEPARATOR);
					// 契約件数
					output.append(shift(StringUtil.trimAll(b008Dto2.getKeiyakukensu())) + COL_SEPARATOR);
					if ("1".equals(b008Dto2.getAnkShiHoho())) {
						// 入金予定額総額（貴社負担額控除後）
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getShihagaksum(), "###,###")) + COL_SEPARATOR);
						// 振込手数料②
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getNumFuteryo(), "###,###")) + COL_SEPARATOR);
						// 合計（①-②）
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getNumTtlkin(), "###,###")) + COL_SEPARATOR);
						// 他店等への支払予定額総額
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getHshihagaksum(), "###,###")) + COL_SEPARATOR);
					} else {
						// 入金予定額総額（貴社負担額控除後）
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getShihagaksum(), "###,###")) + COL_SEPARATOR);
						// 振込手数料②
						output.append(COL_SEPARATOR);
						// 合計（①-②）
						output.append(COL_SEPARATOR);
						// 他店等への支払予定額総額
						output.append(
								shift(NumberUtil.formatNumber(b008Dto2.getHshihagaksum(), "###,###")) + COL_SEPARATOR);
					}
					removeLastComma(output);
					output.append(ROW_SEPARATOR);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// table body end
		// CSVファイルダウンロード
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * B010入金予定実績照会（明細）CSV
	 *
	 * @param filename       ファイル名
	 * @param tableHeader    帳票のタイトル
	 * @param jobID          出力ファイルTitle
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public void executePaymentDetailsCsvDownload(String filename, String tableHeader, String jobID, List<B008Dto> body,
			HttpServletResponse response, HttpServletRequest request, B008Dto b008Dto) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodePropertyCP943C(jobID + titleSuffix), ",");
		// レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		try {
			filename = new String(filename.getBytes("Shift-JIS"), "iso-8859-1");
			response.addHeader("Content-Disposition", "attachment; filename=" + filename);
		} catch (Exception e) {
			e.printStackTrace();
		}
		StringBuffer output = new StringBuffer();
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());
		// １行目
		output.append(shift(tableHeader));
		output.append(ROW_SEPARATOR);
		// ２行目
		// CSVダウンロード時点
		output.append(shift("CSVダウンロード時点:" + strSysdate));
		output.append(COL_SEPARATOR);
		// サーバ更新日付
		output.append(shift(DateUtil.getYMD(StringUtil.nullToBlank(b008Dto.getAnkSvKsnymd())) + "時点の入金予定実績です。"));
		output.append(COL_SEPARATOR);
		// 入金日
		output.append(shift("入金日:" + StringUtil.nullToBlank(b008Dto.getWarekiShihaymd())));
		output.append(COL_SEPARATOR);
		// ステータス
		output.append(shift("ステータス:" + StringUtil.nullToBlank(b008Dto.getStatus())));
		output.append(COL_SEPARATOR);
		// 入金先コード
		output.append(shift("入金先:" + StringUtil.nullToBlank(b008Dto.getPaymentCode())));
		output.append(COL_SEPARATOR);
		// 入金先名
		output.append(shift("入金先名:" + StringUtil.nullToBlank(b008Dto.getPaymentName())));
		output.append(COL_SEPARATOR);
		// お取扱店コード
		output.append(shift("お取扱店コード:" + StringUtil.nullToBlank(b008Dto.getToriatsukaitenCode())));
		output.append(COL_SEPARATOR);
		// お取扱店名
		output.append(shift("お取扱店名:" + StringUtil.nullToBlank(b008Dto.getToriatsukaitenName())));
		output.append(ROW_SEPARATOR);
		// ３行目
		if ("1".equals(b008Dto.getAnkShiHoho())) {
			// 入金予定額総額(貴社負担額控除後) > 0の 場合
			if (StringUtil.isNotEmpty(b008Dto.getShihagaksum()) && !"0".equals(b008Dto.getShihagaksum())) {
				// 金融機関名
				if (!StringUtils.isEmpty(b008Dto.getKnjGinnamN())) {
					output.append(shift("金融機関名:" + StringUtil.nullToBlank(b008Dto.getKnjGinnamN())));
					output.append(COL_SEPARATOR);
				}
				// 支店名
				if (!StringUtils.isEmpty(b008Dto.getKnjGinshinamN())) {
					output.append(shift("支店名:" + StringUtil.nullToBlank(b008Dto.getKnjGinshinamN())));
					output.append(COL_SEPARATOR);
				}
				// 種目
				if (!StringUtils.isEmpty(b008Dto.getAnkYoshu())) {
					output.append(shift("種目:" + StringUtil.nullToBlank(b008Dto.getAnkYoshu())));
					output.append(COL_SEPARATOR);
				}
				// 口座番号
				if (!StringUtils.isEmpty(b008Dto.getAnkKozano())) {
					output.append(shift("口座番号:" + StringUtil.nullToBlank(b008Dto.getAnkKozano())));
					output.append(COL_SEPARATOR);
				}
				// 口座名義人
				if (!StringUtils.isEmpty(b008Dto.getKnjKozamnam())) {
					output.append(shift("口座名義人:" + StringUtil.nullToBlank(b008Dto.getKnjKozamnam())));
				}
				output.append(ROW_SEPARATOR);
			}
		} else if ("2".equals(b008Dto.getAnkShiHoho())) {
			// 手形お支払い期日
			if (!StringUtils.isEmpty(b008Dto.getDraftfixeddateymd())) {
				output.append(
						shift("手形お支払い期日:" + DateUtil.getYMD(StringUtil.nullToBlank(b008Dto.getDraftfixeddateymd()))));
				output.append(ROW_SEPARATOR);
			}
		}
		// ４行目
		if ("1".equals(b008Dto.getAnkShiHoho())) {
			// 入金予定額総額（貴社負担額控除後）
			output.append(shift("入金予定額総額(貴社負担額控除後)①: " + StringUtil.nullToBlank(b008Dto.getShihagaksum()) + "円"));
			output.append(COL_SEPARATOR);
			// 振込手数料
			output.append(shift("振込手数料②:" + StringUtil.nullToBlank(b008Dto.getNumFuteryo()) + "円"));
			output.append(COL_SEPARATOR);
			// 合計
			output.append(shift("合計(①-②):" + StringUtil.nullToBlank(b008Dto.getNumTtlkin()) + "円"));
			output.append(COL_SEPARATOR);
			// 他店等への支払予定額総額
			output.append(shift("他店等への支払予定額総額:" + StringUtil.nullToBlank(b008Dto.getHshihagaksum()) + "円"));
		} else {
			// 入金予定額総額（貴社負担額控除後）
			output.append(shift("入金予定額総額(貴社負担額控除後): " + StringUtil.nullToBlank(b008Dto.getShihagaksum()) + "円"));
			output.append(COL_SEPARATOR);
			// 他店等への支払予定額総額
			output.append(shift("他店等への支払予定額総額:" + StringUtil.nullToBlank(b008Dto.getHshihagaksum()) + "円"));
		}
		output.append(ROW_SEPARATOR);
		// 見出しの出力
		if ((title != null) && (title.length > 0)) {
			for (int i = 0; i < title.length; i++) {
				output.append(shift(title[i]) + COL_SEPARATOR);
			}
			removeLastComma(output);
			output.append(ROW_SEPARATOR);
		}
		// table body start

		// 入金予定実績情報CSVファイルダウンロード
		try {
			// データを配列に格納する。
			if ((body != null) && (body.size() > 0)) {
				for (int i = 0; i < body.size(); i++) {
					// No.
					output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
					B008Dto b010Dto2 = body.get(i);
					// 契約者名
					output.append(shift(StringUtil.trimAll(b010Dto2.getKnjKeinam())) + COL_SEPARATOR);
					// 契約番号
					output.append(shift(StringUtil.trimAll(b010Dto2.getAnkKeino())) + COL_SEPARATOR);
					// 契約日
					output.append(shift(DateUtil.chgSeirekiToWareki(b010Dto2.getAnkKEIYAKYMD()).replace("/", "."))
							+ COL_SEPARATOR);
					// 営業部
					output.append(shift(StringUtil.trimAll(b010Dto2.getAnkurieigyocd())) + COL_SEPARATOR);
					// 物件
					output.append(shift(StringUtil.trimAll(b010Dto2.getKnjsainm())) + COL_SEPARATOR);
					// 制度
					if ("リース".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))
							|| "延払".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))
							|| "立替".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))) {
						output.append(shift(StringUtil.trimAll(b010Dto2.getIndyoshikiname())) + COL_SEPARATOR);
					} else {
						output.append(shift(StringUtil.trimAll(b010Dto2.getKnjseido())) + COL_SEPARATOR);
					}
					if ("リース".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))) {
						// 回数
						output.append(COL_SEPARATOR);
						// 期間
						output.append(shift(
								b010Dto2.getOtsukaFlag() ? "" : StringUtil.trimAll(b010Dto2.getNumKeicnt()) + "ヶ月")
								+ COL_SEPARATOR);
						// 月額リース料(税抜)
						output.append(
								shift(NumberUtil.formatNumber(b010Dto2.getGetgakfst(), "###,###")) + COL_SEPARATOR);
						// 支払総額
						output.append(COL_SEPARATOR);
					} else if ("延払".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))
							|| "立替".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))) {
						// 回数
						output.append(shift(b010Dto2.getOtsukaFlag() ? "" : StringUtil.trimAll(b010Dto2.getNumKeicnt()))
								+ COL_SEPARATOR);
						// 期間
						output.append(COL_SEPARATOR);
						// 月額リース料(税抜)
						output.append(COL_SEPARATOR);
						// 支払総額
						output.append(
								shift(NumberUtil.formatNumber(b010Dto2.getGetgakfst(), "###,###")) + COL_SEPARATOR);
					} else if ("相殺".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))) {
						if ("1".equals(b010Dto2.getSec_torihikisyuruikbn())) {
							// 回数
							output.append(COL_SEPARATOR);
							// 期間
							output.append(shift(
									b010Dto2.getOtsukaFlag() ? "" : StringUtil.trimAll(b010Dto2.getNumKeicnt()) + "ヶ月")
									+ COL_SEPARATOR);
						} else {
							// 回数
							output.append(
									shift(b010Dto2.getOtsukaFlag() ? "" : StringUtil.trimAll(b010Dto2.getNumKeicnt()))
											+ COL_SEPARATOR);
							// 期間
							output.append(COL_SEPARATOR);
							// 月額リース料(税抜)
						}
						// 月額リース料(税抜)
						output.append(COL_SEPARATOR);
						// 支払総額
						output.append(COL_SEPARATOR);
					} else {
						if ("1".equals(b010Dto2.getSec_torihikisyuruikbn())) {
							// 回数
							output.append(COL_SEPARATOR);
							// 期間
							output.append(shift(
									b010Dto2.getOtsukaFlag() ? "" : StringUtil.trimAll(b010Dto2.getNumKeicnt()) + "ヶ月")
									+ COL_SEPARATOR);
							// 月額リース料(税抜)
							output.append(
									shift(NumberUtil.formatNumber(b010Dto2.getGetgakfst(), "###,###")) + COL_SEPARATOR);
							// 支払総額
							output.append(COL_SEPARATOR);
						} else {
							// 回数
							output.append(
									shift(b010Dto2.getOtsukaFlag() ? "" : StringUtil.trimAll(b010Dto2.getNumKeicnt()))
											+ COL_SEPARATOR);
							// 期間
							output.append(COL_SEPARATOR);
							// 月額リース料(税抜)
							output.append(COL_SEPARATOR);
							// 支払総額
							output.append(
									shift(NumberUtil.formatNumber(b010Dto2.getGetgakfst(), "###,###")) + COL_SEPARATOR);
						}
					}
					if ("相殺".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))) {
						// 入金予定額
						output.append(COL_SEPARATOR);
						// 他店等への支払予定額（税込）
						output.append(COL_SEPARATOR);
						// 貴社負担
						output.append(
								shift(NumberUtil.formatNumber(b010Dto2.getNumstrfutan(), "###,###")) + COL_SEPARATOR);
					} else {
						// 入金予定額
						output.append(shift(NumberUtil.formatNumber(b010Dto2.getNyukinyoteigaku(), "###,###"))
								+ COL_SEPARATOR);
						// 他店等への支払予定額（税込）
						output.append(
								shift(NumberUtil.formatNumber(b010Dto2.getHshihagaksum(), "###,###")) + COL_SEPARATOR);
						// 貴社負担
						output.append(COL_SEPARATOR);
					}
					// 備考
					output.append(shift(StringUtil.trimAll(b010Dto2.getKnjBikou())) + COL_SEPARATOR);
					if ("リース".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))
							|| "延払".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))) {
						// 残価
						if ("リース".equals(StringUtil.trimAll(b010Dto2.getKnjseido()))) {
							output.append(
									shift(NumberUtil.formatNumber(b010Dto2.getAnkzanka(), "###,###")) + COL_SEPARATOR);
						} else {
							output.append(COL_SEPARATOR);
						}
						// 保守契約区分（メンテ有無）
						output.append(shift(StringUtil.trimAll(b010Dto2.getMfstcntckbn())) + COL_SEPARATOR);
						// 代理受領
						output.append(shift(StringUtil.trimAll(b010Dto2.getAgencyrecV())) + COL_SEPARATOR);
						// 製造番号
						output.append(shift(StringUtil.trimAll(b010Dto2.getModelno())) + "\t" + COL_SEPARATOR);
					} else {
						// 残価
						output.append(COL_SEPARATOR);
						// 保守契約区分（メンテ有無）
						output.append(COL_SEPARATOR);
						// 代理受領
						output.append(COL_SEPARATOR);
						// 製造番号
						output.append(COL_SEPARATOR);
					}
					removeLastComma(output);
					output.append(ROW_SEPARATOR);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		// table body end
		// CSVファイルダウンロード
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(), "MS932")).getBytes("MS932"));
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}

	/**
	 * StringBufferの最後に「,」を削除
	 * 
	 * @param arg
	 */
	private void removeLastComma(StringBuffer arg) {
		if (StringUtil.equals(COL_SEPARATOR, arg.substring(arg.length() - 1))) {
			arg.deleteCharAt(arg.length() - 1);
		}
	}
}
