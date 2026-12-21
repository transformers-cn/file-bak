package jp.co.gesc.base.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.LocalRuntimeException;
import jp.co.gesc.second.valueobject.A006SubVO;
import jp.co.gesc.second.valueobject.A006SumVO;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.EOTGridBukkennListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * CSVファイルのダウンロード処理に関してのクラス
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
	/** 出力文字列をくくる文字 **/
	private String fieldSuffix = "_CSV_FIELD";
	
	// ADD BY HUDONG START ********************************************************************
	/** 出力文字列をくくる文字 **/
	private String header_title_0Suffix = "_CSV_HEADER_TITLE0";	
	private String header_title_1Suffix = "_CSV_HEADER_TITLE1";
	private String header_title_2Suffix = "_CSV_HEADER_TITLE2";
	// ADD BY HUDONG END ********************************************************************
	
	private CsvWriterUtil() {
		
	}
	public CsvWriterUtil(String separator) {
		this.COL_SEPARATOR = separator;
	}
	
	/**
	 * カンマを分割符として、CVSファイルのダウンロード機能を実現
	 *
	 * @param title 出力ファイルTitle
	 * @param column_name データ対象の中に、Columnのキー
	 * @param body 出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response レスポンス
	 */
	public void execute(String jobID, List body, HttpServletResponse response) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
//		String[] title = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + titleSuffix), ",");
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + titleSuffix), ",");  //chenxf 2009.7.9 mod エンコード変換対応
		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
		//レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		String filename = "download";
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition","attachment; filename="+filename);

		StringBuffer output = new StringBuffer();
		//見出しの出力
		if ((title != null)&&(title.length > 0)) {
			for (int i=0; i<title.length; i++) {
				output.append(shift(title[i])+COL_SEPARATOR);
			}
			output.append(ROW_SEPARATOR);
		}
		
		// データを配列に格納する。
		if ((body != null)&&(body.size() > 0)) {
			Object obj = null;
			for (int i=0; i<body.size(); i++) {
				obj = body.get(i);
				if (obj instanceof List) {
					List objList = (List)obj;
					for (int j=0; j<objList.size(); j++) {
						output.append(shift(objList.get(j))+COL_SEPARATOR);
					}
				} else if (obj instanceof Map) {
					for (int j=0; j<field.length; j++) {
						output.append(shift(((Map)obj).get(field[j]))+COL_SEPARATOR);
					}
				} else {
					for (int j=0; j<field.length; j++) {
						try {
							output.append(shift(BeanUtils.getProperty(obj, field[j]))+ COL_SEPARATOR);
						} catch (Exception e) {
							throw new LocalRuntimeException(MessageConstant.ERROR002, "対象GETメソッドが不正です。", e);
						}
					}
				}
				output.append(ROW_SEPARATOR);
			}
		}
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(),"CP943C")).getBytes());
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}
	
	/**
	 * Stringオブジェクトを""でくくられた文字列に変換するメソッド
	 * Nullオブジェクト、Stringクラス以外のオブジェクト、NULL値
	 * が引数として渡された場合は空文字列を戻り値として返す。
	 * 当該メソッドは例外を投げない。
	 *
	 * @param Object obj Objectクラス
	 * @return String ""でくくられた改行つき文字列
	 */
	public String shift(Object obj) {

		if (!(obj instanceof String)) {
			return "";
		}

		// Dateオブジェクトにキャストする
		String stringObj = (String)obj;
		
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
	 * カンマを分割符として、CVSファイルのダウンロード機能を実現
	 *
	 * @param title 出力ファイルTitle
	 * @param column_name データ対象の中に、Columnのキー
	 * @param body 出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response レスポンス
	 */
	public void executeKeiyaku(String jobID, List body, HttpServletResponse response,String userName,Map kensakuJKN,String meisaiTitle) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
//		String[] title = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + titleSuffix), ",");
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + titleSuffix), ",");  //chenxf 2009.7.9 mod エンコード変換対応
// Del By Sunjiayang 2014/04/25 for GEA3-SECOND No.6:契約照会のCSV出力	
//		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
		//レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		String filename = "Keiyaku";
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition","attachment; filename="+filename);

		StringBuffer output = new StringBuffer();
// Del By Sunjiayang 2014/04/24 for GEA3-SECOND No.6:契約照会のCSV出力 Start
//			
//		output.append(shift(userName));
//		output.append(ROW_SEPARATOR);
//		if((kensakuJKN != null) && (kensakuJKN.size() > 0)){
//			for (int i=0; i<kensakuJKN.size(); i++) {
//				output.append(shift(kensakuJKN.get(i))+COL_SEPARATOR);
//			}
//		}
//		output.append(ROW_SEPARATOR);
//		output.append(shift(meisaiTitle));
//		output.append(ROW_SEPARATOR);
// Del By Sunjiayang 2014/04/24 for GEA3-SECOND No.6:契約照会のCSV出力 Start				
		// システム時間
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());
		output.append(shift(userName));
		output.append(ROW_SEPARATOR);
		output.append(shift(strSysdate));
		output.append(ROW_SEPARATOR);
		
		//output.append(shift("No.")+COL_SEPARATOR);
		//見出しの出力
		if ((title != null)&&(title.length > 0)) {
			for (int i=0; i<title.length; i++) {
				output.append(shift(title[i])+COL_SEPARATOR);
			}
			output.append(ROW_SEPARATOR);
		}
// Mod By Sunjiayang 2014/04/24 for GEA3-SECOND No.6:契約照会のCSV出力 Start			
		// データを配列に格納する。
//		if ((body != null)&&(body.size() > 0)) {
//			Object obj = null;
//			for (int i=0; i<body.size(); i++) {
//				output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
//				obj = body.get(i);
//				if (obj instanceof List) {
//					List objList = (List)obj;
//					for (int j=0; j<objList.size(); j++) {
//						output.append(shift(objList.get(j))+COL_SEPARATOR);
//					}
//				} else if (obj instanceof Map) {
//					for (int j=0; j<field.length; j++) {
//						output.append(shift(((Map)obj).get(field[j]))+COL_SEPARATOR);
//					}
//				} else {
//					for (int j=0; j<field.length; j++) {
//						try {
//							output.append(shift(BeanUtils.getProperty(obj, field[j]))+ COL_SEPARATOR);
//						} catch (Exception e) {
//							throw new LocalRuntimeException(MessageConstant.ERROR002, "対象GETメソッドが不正です。", e);
//						}
//					}
//				}
//				output.append(ROW_SEPARATOR);
//			}
//		}
		// データを配列に格納する。
		if ((body != null) && (body.size() > 0)) {

			for (int i = 0; i < body.size(); i++) {
				A006VO a006vo = (A006VO)body.get(i);

				// No.
				output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
				// ステータス
				output.append(shift(a006vo.getAnksts_a()) + COL_SEPARATOR);
				// 契約番号
				output.append(shift(a006vo.getAnkKeino()) + COL_SEPARATOR);
				// 契約者名
				output.append(shift(a006vo.getKnjKeinam()) + COL_SEPARATOR);
				//del by LiQiang for 本店集計 2015/01/27 Start
//				//Add by sunjiayang for 本店集計 2014/12/09 Start
//				//支店/営業所名
//				if("1".equals(a006vo.getHotenFlag())){
//					output.append(shift(a006vo.getAnkStrcd()) + COL_SEPARATOR);
//					output.append(shift(a006vo.getKnjjiGyosyonamn()) + COL_SEPARATOR);
//				}
//				//Add by sunjiayang for 本店集計 2014/12/09 End
				//del by LiQiang for 本店集計 2015/01/27 Start
				// 住所
				output.append(shift(a006vo.getKnjJusho()) + COL_SEPARATOR);
				// 物件名(代表)
				output.append(shift(a006vo.getKnjHinnam()) + COL_SEPARATOR);
				// 月額
				output.append(shift(a006vo.getNumGetgak()) + COL_SEPARATOR);
				// 契約期間
				output.append(shift(a006vo.getNumKeicnt()) + COL_SEPARATOR);
				// 満了予定期間指定
				// 「満了予定期間指定」編集
				if ("0".equals(a006vo.getManriobishitei())) {
					output.append(shift(SystemConstant.SEP_HALFYEAR) + COL_SEPARATOR);
				} else if ("1".equals(a006vo.getManriobishitei())) {
					output.append(shift(SystemConstant.SEP_HALF2ONEYEAR) + COL_SEPARATOR);
				} else if ("2".equals(a006vo.getManriobishitei())) {
					output.append(shift(SystemConstant.SEP_ONE2TWOYEAR) + COL_SEPARATOR);
				} else if ("3".equals(a006vo.getManriobishitei())) {
					output.append(shift(SystemConstant.SEP_TWO2THREEYEAR) + COL_SEPARATOR);
				} else {
					output.append(shift("") + COL_SEPARATOR);
				}
				// 想定残高
				output.append(shift(a006vo.getNumSotzango())
						+ COL_SEPARATOR);
				// 支払完了
				output.append(shift(a006vo.getAnkKanym()) + COL_SEPARATOR);

				List<A006SubVO> a006voList = a006vo.getItemSub();

				if (a006voList != null) {
					for (int index = 0; index < 5; index++) {
						if (index < a006voList.size()) {
							A006SubVO a006vo_bukken = a006voList.get(index);
							// 物件番号
							output.append(shift(a006vo_bukken.getAnkbushucd()) + COL_SEPARATOR);
							// ステータス
							output.append(shift(a006vo_bukken.getAnksts_b()) + COL_SEPARATOR);
							// 物件名
							output.append(shift(a006vo_bukken.getKnjbushukjnm()) + COL_SEPARATOR);
							// メーカー名
							output.append(shift(a006vo_bukken.getKnjmekanm()) + COL_SEPARATOR);
							// 型式(品番)
							output.append(shift(a006vo_bukken.getAnkkata()) + COL_SEPARATOR);
							// 製造番号
							output.append(shift(a006vo_bukken.getAnkseizaonum()) + COL_SEPARATOR);
							// 台数
							output.append(shift(a006vo_bukken.getNumtaisuu()) + COL_SEPARATOR);
							// 設置先
							output.append(shift(a006vo_bukken.getKnjsechijusho()) + COL_SEPARATOR);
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

				//ADD 2014/12/28 LiQiang For 本店集計UAT後対応 出力項目追加 Start
				// ストアコード
				output.append(shift(a006vo.getAnkStrcd()) + COL_SEPARATOR);
				//ADD 2015/07/01 Yangyi For RTS Start.
				// ストア名
				//DELETE By YangYi 20150703 
				//output.append(shift(a006vo.getKnjstrnamn()) + COL_SEPARATOR);
				//ADD 2015/07/01 Yangyi For RTS End.
				// 事業所名
				output.append(shift(a006vo.getKnjjiGyosyonamn()) + COL_SEPARATOR);
				//ADD 2014/12/28 LiQiang For 本店集計UAT後対応 出力項目追加 End
				output.append(ROW_SEPARATOR);
			}
		}
// Mod By Sunjiayang 2014/04/24 for GEA3-SECOND No.6:契約照会のCSV出力 End
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(),"CP943C")).getBytes());
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}
	
	/**
	 * カンマを分割符として、CVSファイルのダウンロード機能を実現
	 *
	 * @param title 出力ファイルTitle
	 * @param column_name データ対象の中に、Columnのキー
	 * @param body 出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response レスポンス
	 */
	public void executeCSVKeiTai(String jobID,List body, HttpServletResponse response,Map kensakuJKN,String filename) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		
		// ヘッダ0
		String[] title0 = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + header_title_0Suffix), ",");		
		// ヘッダ1
		String[] title1 = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + header_title_1Suffix), ",");
		// ヘッダ2
		String[] title2 = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + header_title_2Suffix), ",");
		
		// ボディのタイトル
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + titleSuffix), ",");
		// ボディのフィイルド
		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
		
		// システム時間
		String strSysdate = new SimpleDateFormat("yyyy/MM/dd kk:mm:ss").format(new Date());
		
		//レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition","attachment; filename="+filename);

		StringBuffer output = new StringBuffer();
		
		// 出力日
		output.append(shift(title0[0])+COL_SEPARATOR);
		output.append(shift(strSysdate));
		output.append(ROW_SEPARATOR);
		
		// 検索条件を出力
		if((kensakuJKN != null) && (kensakuJKN.size() > 0)){
			for (int i=0; i<kensakuJKN.size(); i++) {
				output.append(shift(title1[i])+COL_SEPARATOR);
				output.append(shift(title2[i])+COL_SEPARATOR);
				output.append(shift(kensakuJKN.get(i))+COL_SEPARATOR);
				output.append(ROW_SEPARATOR);
			}
		}
		
		//見出しの出力
		if ((title != null)&&(title.length > 0)) {
			for (int i=0; i<title.length; i++) {
				output.append(shift(title[i])+COL_SEPARATOR);
			}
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
					List objList = (List) obj;
					for (int j = 0; j < objList.size(); j++) {
						output.append(shift(objList.get(j)) + COL_SEPARATOR);
					}
				} else if (obj instanceof Map) {
					for (int j = 0; j < field.length; j++) {
						output.append(shift(((Map) obj).get(field[j]))
								+ COL_SEPARATOR);
					}
				} else {
					for (int j = 0; j < field.length; j++) {
						try {
							output.append(shift(BeanUtils.getProperty(obj,
									field[j]))
									+ COL_SEPARATOR);
						} catch (Exception e) {
							throw new LocalRuntimeException(
									MessageConstant.ERROR002,
									"対象GETメソッドが不正です。", e);
						}
					}
				}
				output.append(ROW_SEPARATOR);
			}
		}
		
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(),"CP943C")).getBytes());
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}

	}
	
	/**
	 * カンマを分割符として、CVSファイルのダウンロード機能を実現
	 *
	 * @param title 出力ファイルTitle
	 * @param column_name データ対象の中に、Columnのキー
	 * @param body 出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response レスポンス
	 */
	public void executeCSV(String jobID, List body, HttpServletResponse response,String userName,Map kensakuJKN,String filename) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
//		String[] title = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + titleSuffix), ",");
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + titleSuffix), ","); //chenxf 2009.7.9 mod エンコード変換対応
		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
		//レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする

		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition","attachment; filename="+filename);

		StringBuffer output = new StringBuffer();
		
		output.append(shift(userName));
		output.append(ROW_SEPARATOR);
		if((kensakuJKN != null) && (kensakuJKN.size() > 0)){
			for (int i=0; i<kensakuJKN.size(); i++) {
				output.append(shift(kensakuJKN.get(i))+COL_SEPARATOR);
			}
		}
		output.append(ROW_SEPARATOR);

		output.append(shift("No.")+COL_SEPARATOR);
		//見出しの出力
		if ((title != null)&&(title.length > 0)) {
			for (int i=0; i<title.length; i++) {
				output.append(shift(title[i])+COL_SEPARATOR);
			}
			output.append(ROW_SEPARATOR);
		}
		
		// データを配列に格納する。
		if ((body != null)&&(body.size() > 0)) {
			Object obj = null;
			for (int i=0; i<body.size(); i++) {
				
				if(body.get(i) == null) break;
				
				output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
				obj = body.get(i);
				if (obj instanceof List) {
					List objList = (List)obj;
					for (int j=0; j<objList.size(); j++) {
						output.append(shift(objList.get(j))+COL_SEPARATOR);
					}
				} else if (obj instanceof Map) {
					for (int j=0; j<field.length; j++) {
						output.append(shift(((Map)obj).get(field[j]))+COL_SEPARATOR);
					}
				} else {
					for (int j=0; j<field.length; j++) {
						try {
							output.append(shift(BeanUtils.getProperty(obj, field[j]))+ COL_SEPARATOR);
						} catch (Exception e) {
							throw new LocalRuntimeException(MessageConstant.ERROR002, "対象GETメソッドが不正です。", e);
						}
					}
				}
				output.append(ROW_SEPARATOR);
			}
		}
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(),"CP943C")).getBytes());
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}
	
// add by sunjiayang for S0130002 本店集計 2013/07/19 start
	/**
	 * 「取扱店別一覧」のＣＳＶファイル出力
	 *
	 * @param title 出力ファイルTitle
	 * @param column_name データ対象の中に、Columnのキー
	 * @param body 出力対象
	 * @param isDownLoadFlag ファイルをダウンロードする区分
	 * @param response レスポンス
	 */
	public void executeSyukeyi(String jobID, List body, HttpServletResponse response) {
		if (response == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR001, "引数がNullです。");
		}
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
//		String[] title = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + titleSuffix), ",");
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + titleSuffix), ",");  //chenxf 2009.7.9 mod エンコード変換対応
		String[] field = StringUtil.splitPreserveAllTokens(csv.getPropertyString(jobID + fieldSuffix), ",");
		//レスポンスの設定
		response.setContentType("application/x-csv; charset=Shift-JIS");
		// ポップアップ表示用の文字列をヘッダにセットする
		String filename = "NyuuKin";
		if (COL_SEPARATOR.equals(SystemConstant.COMMA_SEPARATOR)) {
			filename = filename + ".csv";
		} else if (COL_SEPARATOR.equals(SystemConstant.TAB_SEPARATOR)) {
			filename = filename + ".txt";
		}
		response.addHeader("Content-Disposition","attachment; filename="+filename);

		StringBuffer output = new StringBuffer();
		//見出しの出力
		if ((title != null)&&(title.length > 0)) {
			for (int i=0; i<title.length; i++) {
				output.append(shift(title[i])+COL_SEPARATOR);
			}
			output.append(ROW_SEPARATOR);
		}
		
		// データを配列に格納する。
		if ((body != null)&&(body.size() > 0)) {
			Object obj = null;
			for (int i=0; i<body.size(); i++) {
				obj = body.get(i);
				if (obj instanceof List) {
					List objList = (List)obj;
					for (int j=0; j<objList.size(); j++) {
						output.append(shift(objList.get(j))+COL_SEPARATOR);
					}
				} else if (obj instanceof Map) {
					for (int j=0; j<field.length; j++) {
						output.append(shift(((Map)obj).get(field[j]))+COL_SEPARATOR);
					}
				} else {
					for (int j=0; j<field.length; j++) {
						try {
							output.append(shift(BeanUtils.getProperty(obj, field[j]))+ COL_SEPARATOR);
						} catch (Exception e) {
							throw new LocalRuntimeException(MessageConstant.ERROR002, "対象GETメソッドが不正です。", e);
						}
					}
				}
				output.append(ROW_SEPARATOR);
			}
		}
		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(),"CP943C")).getBytes());
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "ファイルデータをストリームとして返す際、エラーが発生します。", e);
		}
	}
// add by sunjiayang for S0130002 本店集計 2013/07/19 end
	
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
	public static String getPDF(String srcFile,String destFile) {
		 InputStream is=null;
		  OutputStream os=null;
		  
		  try {
			is = new BufferedInputStream(new FileInputStream(srcFile));
			os = new BufferedOutputStream(new FileOutputStream(destFile));

			byte[] b = new byte[256];
			int len = 0;
			String str = null;
			StringBuilder sb = new StringBuilder();
			try {
				while ((len = is.read(b)) != -1) {
					os.write(b, 0, len);

				}
				os.flush();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} finally {
				if (is != null) {
					try {
						is.close();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (os != null) {
				try {
					os.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
		
		return destFile;
	}	
	
	/**
	 * 満了予定契約CSV出力
	 * 
	 * @param jobID JobID
	 * @param body 出力データ
	 * @param response レスポンス
	 */
	public void executeCSVManryou(String jobID, List<EOTGridKeiyakuListVO> body, HttpServletResponse response,
			String userName) {
		CsvPropertyUtil csv = CsvPropertyUtil.getInstance();
		// ボディのタイトル
		String[] title = StringUtil.splitPreserveAllTokens(csv.getEncodeProperty(jobID + titleSuffix), ",");
		//レスポンスの設定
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
			output.append(ROW_SEPARATOR);
		}

		// データを配列に格納する。
		if ((body != null) && (body.size() > 0)) {

			for (int i = 0; i < body.size(); i++) {
				EOTGridKeiyakuListVO eotGridKeiyakuListVO = body.get(i);

				// No.
				output.append(shift(String.valueOf(i + 1)) + COL_SEPARATOR);
				// ステータス
				output.append(shift(eotGridKeiyakuListVO.getAnksts_a()) + COL_SEPARATOR);
				// 契約番号
				output.append(shift(eotGridKeiyakuListVO.getAnkkeino()) + COL_SEPARATOR);
				// 契約者名
				output.append(shift(eotGridKeiyakuListVO.getKnjkeinam()) + COL_SEPARATOR);
				// 住所
				output.append(shift(eotGridKeiyakuListVO.getKnjjusho()) + COL_SEPARATOR);
				// 物件名(代表)
				output.append(shift(eotGridKeiyakuListVO.getKnjhinnam()) + COL_SEPARATOR);
				// 月額
				output.append(shift(eotGridKeiyakuListVO.getNumgetgak()) + COL_SEPARATOR);
				// Add By Sunjiayang 2014/04/26 for GEA3-SECOND No.6:契約照会のCSV出力 Start
				// 契約期間
				output.append(shift(eotGridKeiyakuListVO.getNumkeicnt()) + COL_SEPARATOR);
				// Add By Sunjiayang 2014/04/26 for GEA3-SECOND No.6:契約照会のCSV出力 End
				// 満了予定期間指定
				output.append(shift(eotGridKeiyakuListVO.getManriobishitei()) + COL_SEPARATOR);
				// 想定残高
				output.append(shift(NumberUtil.formatNumber(eotGridKeiyakuListVO.getNumsotzango(), "###,###"))
						+ COL_SEPARATOR);
				// 支払完了
				output.append(shift(eotGridKeiyakuListVO.getAnkkanym()) + COL_SEPARATOR);

				List<EOTGridBukkennListVO> eotGridBukkennList = eotGridKeiyakuListVO.getEotGridBukkennList();

				if (eotGridBukkennList != null) {
					for (int index = 0; index < 5; index++) {
						if (index < eotGridBukkennList.size()) {
							EOTGridBukkennListVO eotGridBukkennListVO = eotGridBukkennList.get(index);
							// 物件番号
							output.append(shift(eotGridBukkennListVO.getAnkbushucd()) + COL_SEPARATOR);
							// ステータス
							output.append(shift(eotGridBukkennListVO.getAnksts_b()) + COL_SEPARATOR);
							// 物件名
							output.append(shift(eotGridBukkennListVO.getKnjbushukjnm()) + COL_SEPARATOR);
							// メーカー名
							output.append(shift(eotGridBukkennListVO.getKnjmekanm()) + COL_SEPARATOR);
							// 型式(品番)
							output.append(shift(eotGridBukkennListVO.getAnkkata()) + COL_SEPARATOR);
							// 製造番号
							output.append(shift(eotGridBukkennListVO.getAnkseizaonum()) + COL_SEPARATOR);
							// 台数
							output.append(shift(eotGridBukkennListVO.getNumtaisuu()) + COL_SEPARATOR);
							// 設置先
							output.append(shift(eotGridBukkennListVO.getKnjsechijusho()) + COL_SEPARATOR);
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

				output.append(ROW_SEPARATOR);
			}
		}

		OutputStream fileOut;
		try {
			fileOut = response.getOutputStream();
			fileOut.write((UnicodeConverter.toEncodedString(output.toString(),"CP943C")).getBytes());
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
	public static void outExcel(HttpServletResponse response, String fileFullName,String fileName) {
		InputStream in = null;
		ServletOutputStream ot = null;
		try {
			response.reset();
			response.setHeader("Content-Disposition", "attachment;filename="+fileName);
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
}
