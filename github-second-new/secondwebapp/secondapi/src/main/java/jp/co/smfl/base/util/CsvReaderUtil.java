package jp.co.smfl.base.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.exception.LocalRuntimeException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;
import org.springframework.web.multipart.MultipartFile;

/**
 * 概要： CsvReaderUtil.java（CSVファイルのアップロード処理に関してのクラス）
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class CsvReaderUtil {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(getClass());
	/** CVSファイルのフィールドの分割符 */
	private String COL_SEPARATOR = null;
	/** 文字列をくくる文字 **/
	private char SHIFT_DELIMITER = '"';

	/** CVSファイルの行分割符 */

	public CsvReaderUtil(String separator) {
		this.COL_SEPARATOR = separator;
	}

	/**
	 * カンマを分割符として、CVSファイルからリストの形に纏まる。
	 *
	 * @param title          出力ファイルTitle
	 * @param column_name    データ対象の中に、Columnのキー
	 * @param body           出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response       レスポンス
	 */
	public List<List<String>> execute(MultipartFile csvFile) {
		List<List<String>> csvList = new ArrayList<>();
		try (InputStream input = csvFile.getInputStream();
				BufferedReader br = new BufferedReader(new InputStreamReader(input));) {
			String line = null;
			List<String> rowList = null;
			String[] row = null;
			while ((line = br.readLine()) != null) {
				rowList = new ArrayList<String>();
				row = StringUtil.splitPreserveAllTokens(line, COL_SEPARATOR);
				for (int i = 0; i < row.length; i++) {
					// ["]を除く
					rowList.add(StringUtil.trimer(SHIFT_DELIMITER, row[i]));
				}
				csvList.add(rowList);
			}
			if (logger.isDebugEnabled()) {
				logger.debug("CSVアップロードのファイル内容：" + csvList);
			}
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータを読む際、エラーが発生します。", e);
		}
		return csvList;
	}

	public List<List<String>> executeExcel(MultipartFile csvFile) {
		List<List<String>> csvList = new ArrayList<>();
		try (InputStream input = csvFile.getInputStream(); HSSFWorkbook wb = new HSSFWorkbook(input);) {
			HSSFSheet sheet = wb.getSheetAt(0);
			HSSFRow row = null;
			HSSFCell cell = null;
			List<String> rowList = null;
			int i = 0;
			int y = 0;
			String value = "";

			for (i = 0; i <= sheet.getLastRowNum(); i++) {
				rowList = new ArrayList<>();
				row = sheet.getRow(i);
				for (y = 0; y < row.getLastCellNum(); y++) {
					value = "";
					cell = row.getCell(y);
					if (cell == null) {
						value = "";
					} else {
						switch (cell.getCellType()) {
						case CellType.NUMERIC:
							value = Double.toString(cell.getNumericCellValue());
							break;
						case CellType.STRING:
							value = cell.getStringCellValue();
							break;
						case CellType.BLANK:
							value = "";
						default:
							value = cell.getStringCellValue();
							break;
						}
					}
					rowList.add(value);
				}
				csvList.add(rowList);
			}
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータを読む際、エラーが発生します。", e);
		}
		return csvList;
	}

}
