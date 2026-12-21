package jp.co.gesc.base.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.exception.LocalRuntimeException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.struts.upload.FormFile;

/**
 * CSVファイルのアップロード処理に関してのクラス
 */
public class CsvReaderUtil {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(getClass());
	/** CVSファイルのフィールドの分割符 */
	private String COL_SEPARATOR = null;
	/** 文字列をくくる文字 **/
	private char SHIFT_DELIMITER = '"';
	/** CVSファイルの行分割符 */
//	private String ROW_SEPARATOR = "\n";

	private CsvReaderUtil() {
		
	}
	public CsvReaderUtil(String separator) {
		this.COL_SEPARATOR = separator;
	}
	/**
	 * カンマを分割符として、CVSファイルからリストの形に纏まる。
	 *
	 * @param title 出力ファイルTitle
	 * @param column_name データ対象の中に、Columnのキー
	 * @param body 出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response レスポンス
	 */
	public List execute(FormFile csvFile) {

		BufferedReader br = null;
		List csvList = new ArrayList();
		try {
			InputStream input = csvFile.getInputStream();
			br = new BufferedReader(new InputStreamReader(input));
			
			String line = null;
			List rowList = null;
			String[] row = null;
			while((line = br.readLine()) != null) {
				rowList = new ArrayList();
				row = StringUtil.splitPreserveAllTokens(line, COL_SEPARATOR);
				for (int i=0; i<row.length; i++) {
					//["]を除く
					rowList.add(StringUtil.trimer(SHIFT_DELIMITER, row[i]));
				}
				csvList.add(rowList);
			}
			if (logger.isDebugEnabled()) {
				logger.debug("CSVアップロードのファイル内容："+csvList);
			}
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータを読む際、エラーが発生します。", e);
		} finally {
			try {
				br.close();
			} catch (IOException e) {
				throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータを読む際、エラーが発生します。", e);
			}
			csvFile.destroy();
		}
		return csvList;
	}
	
	public List executeExcel(FormFile csvFile) {
		List csvList = new ArrayList();
		InputStream input = null;
		try {
			input = csvFile.getInputStream();
			POIFSFileSystem fs = new POIFSFileSystem(input);
			HSSFWorkbook wb = new HSSFWorkbook(fs);
			HSSFSheet sheet = wb.getSheetAt(0);

			HSSFRow row = null;
			HSSFCell cell = null;
			List rowList = null;
			int i = 0;
			int y = 0;
			String value = "";

			for (i = 0; i <= sheet.getLastRowNum(); i++) {
				rowList = new ArrayList();
				row = sheet.getRow(i);
				for (y = 0; y < row.getLastCellNum(); y++) {
					value = "";
					cell = row.getCell(y);
					if (cell == null) {
						value = "";
					} else {
						switch (cell.getCellType()) {
						case HSSFCell.CELL_TYPE_NUMERIC:
							value = Double.toString(cell.getNumericCellValue());
							break;
						case HSSFCell.CELL_TYPE_STRING:
							value = cell.getStringCellValue();
							break;
						case HSSFCell.CELL_TYPE_BLANK:
							value = "";
						default:
							value = cell.getStringCellValue();
							break;
						}
					}
					// System.out.print(value+" ");
					rowList.add(value);
				}
				// System.out.println();
				csvList.add(rowList);
			}
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004,
					"ファイルデータを読む際、エラーが発生します。", e);
		} finally {
			try {
				input.close();
			} catch (IOException e) {
				throw new LocalRuntimeException(MessageConstant.ERROR004,
						"ファイルデータを読む際、エラーが発生します。", e);
			}
			csvFile.destroy();
		}
		return csvList;
	}
	
}
