package jp.co.gesc.base.util;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.LocalRuntimeException;

/**
 * CSVファイルのダウンロードクラスのFactory
 */
public class CsvExecutorFactory {

	// HTTP Preview帳票生成用モード
	public static final int COMMA = 0;
	// 直接印刷用モード
	public static final int TAB = 1;
	// PDF生成
	public static final int SPACE = 2;

	/**
	 * コンストラクタ。
	 *
	 */
	private CsvExecutorFactory() {
	}

	/**
	 * CsvWriterUtil具象クラスを生成するメソッド
	 * 
	 * @param repMode  	ファイル区切り符
	 * @exception	LocalException
	 */
	public static CsvWriterUtil createCsvWriter(int repMode) {

		// 生成対象CsvWriterオブジェクト)
		CsvWriterUtil ret = null;

		if (repMode == COMMA) {
			ret = new CsvWriterUtil(SystemConstant.COMMA_SEPARATOR);
		} else if (repMode == TAB) {
			ret = new CsvWriterUtil(SystemConstant.TAB_SEPARATOR);
		}
		//今のところサポートなし
		else {
			throw new LocalRuntimeException("不正なCSV出力モード");
		}
		return ret;
	}
	/**
	 * CsvReaderUtil具象クラスを生成するメソッド
	 * 
	 * @param repMode  	ファイル区切り符
	 * @exception	LocalException
	 */
	public static CsvReaderUtil createCsvReader(int repMode) {

		// 生成対象CsvWriterオブジェクト)
		CsvReaderUtil ret = null;

		if (repMode == COMMA) {
			ret = new CsvReaderUtil(SystemConstant.COMMA_SEPARATOR);
		} else if (repMode == TAB) {
			ret = new CsvReaderUtil(SystemConstant.TAB_SEPARATOR);
		}
		//今のところサポートなし
		else {
			throw new LocalRuntimeException("不正なCSV出力モード");
		}
		return ret;
	}
}
