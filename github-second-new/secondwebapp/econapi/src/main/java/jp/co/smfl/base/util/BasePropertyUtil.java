package jp.co.smfl.base.util;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Properties;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.exception.LocalRuntimeException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 概要： BasePropertyUtil.java(Propertiesクラスを使い実行環境情報設定ファイルからの読み込み(load)を行うクラス。ファイル内の情報をキーを引数に取得するメソッドを提供する。)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class BasePropertyUtil {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(this.getClass());
	/** PropertiesExインスタンス **/
	private Properties PROPERTIES = new Properties();

	/** propertiesファイル **/
	private String PATH_FILE = "path.properties";

	/**
	 * コンストラクタ 他のクラスでnewできない。
	 */
	protected BasePropertyUtil() {
	}

	/**
	 * 初期化メソッド resources.applicationを検索し、 内容をPropertiesオブジェクトにセットする。
	 */
	protected void init(String propertyFile) {
		InputStream in = null;
		localInit(PATH_FILE);
		String temPathFile = getEncodeProperty("SERVER_PATH") + propertyFile;
		if (isWindows()) {
			temPathFile = getConfigDir() + propertyFile;
		}
		try {
			in = new BufferedInputStream(new FileInputStream(temPathFile));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		if (in == null)
			in = super.getClass().getClassLoader().getResourceAsStream(propertyFile);
		try {
			this.PROPERTIES.clear();
			this.PROPERTIES.load(in);
		} catch (IOException e) {
			throw new LocalRuntimeException("ERROR004", "プロパティファイルは正常にロードできません。", e);
		}
	}

	/**
	 * 初期化メソッド resources.applicationを検索し、 内容をPropertiesオブジェクトにセットする。
	 */
	protected void localInit(String propertyFile) {
		InputStream in = null;
		in = this.getClass().getResourceAsStream(propertyFile);
		if (in == null) {
			in = this.getClass().getClassLoader().getResourceAsStream(propertyFile);
		}
		try {
			PROPERTIES.load(in);
		} catch (IOException e) {
			throw new LocalRuntimeException(MessageConstant.ERROR004, "プロパティファイルは正常にロードできません。", e);
		}
	}

	/**
	 * 実行環境情報設定ファイルの内容を文字列の方式で返す
	 */
	public String getPropertyString(String argKey) {
		// 初期処理（nullオブジェクトのチェック)
		if (argKey == null) {
			return null;
		}
		// 設定値を取得
		String attribute = PROPERTIES.getProperty(argKey);
		if (logger.isDebugEnabled()) {
			logger.debug("【Key】= " + argKey + " 【Value】=" + attribute + "のプロパティが返されます。");
		}
		return attribute;
	}

	/**
	 * 実行環境情報設定ファイルの内容を整数の方式で返す
	 */
	public int getPropertyInt(String argKey) {

		String attribute = getPropertyString(argKey);
		// 初期処理（nullオブジェクトのチェック)
		if (NumberUtil.isNumber(attribute)) {
			return NumberUtil.toInt(attribute);
		} else {
			throw new LocalRuntimeException(MessageConstant.ERROR005, "数字への変換に失敗しました。");
		}
	}

	/**
	 * 実行環境情報設定ファイルの内容を文字列の方式で返す
	 */
	public String getEncodeProperty(String argKey) {
		String message = getPropertyString(argKey);
		if (!StringUtil.isBlank(message)) {
			try {
				message = new String(message.getBytes("8859_1"), "JISAutoDetect");
			} catch (UnsupportedEncodingException e) {
				if (logger.isInfoEnabled()) {
					logger.info("メッセージへの変換に失敗しました。");
				}
			}
		}
		return message == null ? "" : message;
	}

	public Properties getProperties() {
		return PROPERTIES;
	}

	/**
	 * システムはwindowかどうかを判断する
	 * 
	 * @return boolean
	 */
	public static boolean isWindows() {
		boolean flag = false;
		if (System.getProperties().getProperty("os.name").toUpperCase().indexOf("WINDOWS") != -1) {
			flag = true;
		}
		return flag;
	}

	/**
	 * Windowsで開発する時のシステムConfigファイルのPathを取得
	 * 
	 * @return boolean
	 */
	public static String getConfigDir() {
//		String prjRootPath = BasePropertyUtil.class.getResource("").getPath().toString();
//		prjRootPath = prjRootPath.split("WebContent")[0] + "config\\";
		// wd807033 TODO 20260930
		// Mavenでコンパイル後、デフォルトでプロジェクトルートに出力されるため、下記修正案を暫定とする
		String prjRootPath = BasePropertyUtil.class.getResource("/").getPath().toString();
		prjRootPath = prjRootPath + "config\\";
		return prjRootPath;
	}
}
