package jp.co.smfl.base.util;

import java.io.UnsupportedEncodingException;

import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.exception.BaseRuntimeException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 概要： CsvPropertyUtil.java（Propertiesクラスを使い実行環境情報設定ファイルからの読み込み(load)を行うクラス。ファイル内の情報をキーを引数に取得するメソッドを提供する。）
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class CsvPropertyUtil extends BasePropertyUtil {

	/** Log4jの配置 */
	private static final Log logger = LogFactory.getLog(CsvPropertyUtil.class);
	/** 環境情報設定ファイル名 **/
	private static final String CSV_FILE = SystemConstant.CSV_CONFIG_FILE;
	/** 実行環境設定保持オブジェクト **/
	private static CsvPropertyUtil instance = null;

	/**
	 * コンストラクタ 他のクラスでnewできない。
	 */
	private CsvPropertyUtil() {
		init(CSV_FILE);
	}

	/**
	 * Environmentクラスのインスタンスを返すメソッド。 このメソッドを呼び出す事により、Environmentクラスのインスタンスを構築する。
	 * 既にオブジェクトが作成されている場合は参照を返す。
	 *
	 * @param None 引数なし
	 * @return Environment 当該クラスのオブジェクト
	 */
	public synchronized static CsvPropertyUtil getInstance() throws BaseRuntimeException {

		if (instance == null) {
			instance = new CsvPropertyUtil();
			if (logger.isDebugEnabled()) {
				logger.debug("新規オブジェクト(EnvPropertyUtil)を作成");
			}
		} else {
			if (logger.isDebugEnabled()) {
				logger.debug("既存オブジェクト(EnvPropertyUtil)を返す");
			}
		}
		return instance;
	}

	/**
	 * CP943Cで実行環境情報設定ファイルの内容を文字列の方式で返す 例えば、 ファイルに①/②などがある場合、このメソッドを利用してください。
	 * 
	 * @param argKey
	 * @return
	 */
	public String getEncodePropertyCP943C(String argKey) {
		String message = getPropertyString(argKey);
		if (!StringUtil.isBlank(message)) {
			try {
				message = new String(message.getBytes("8859_1"), "CP943C");
			} catch (UnsupportedEncodingException e) {
				if (logger.isInfoEnabled()) {
					logger.info("メッセージへの変換に失敗しました。");
				}
			}
		}
		return message == null ? "" : message;
	}
}
