package jp.co.gesc.base.util;

import jp.co.gesc.base.constant.SystemConstant;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * SVFクラスを使い実行環境情報設定ファイルからの読み込み(load)を行うクラス。
 * ファイル内の情報をキーを引数に取得するメソッドを提供する。
 */
public class SvfPropertyUtil extends BasePropertyUtil {

	/** Log4jの配置 */
	private static final Log logger = LogFactory.getLog(SvfPropertyUtil.class);
	/** PDFReportConfigオブジェクト **/
	private static SvfPropertyUtil instance = null;

	private static final String SVF_CONFIG_FILE = SystemConstant.SVF_CONFIG_FILE;

	/**
	 * コンストラクタ。
	 * 
	 */
	private SvfPropertyUtil() {
		init(SVF_CONFIG_FILE);
	}

	/**
	 * SvfPropertyUtilのインスタンスを返すメソッド。
	 * SvfPropertyUtilクラスのオブジェクトを作成する。すでにオブジェクトが作成されている場合はその
	 * 参照を返す。
	 *
	 * @param None 引数なし
	 * 
	 */
	public synchronized static SvfPropertyUtil getInstance() {
		if (instance == null) {
			instance = new SvfPropertyUtil();
			if (logger.isDebugEnabled()) {
				logger.debug("新規オブジェクト(SvfPropertyUtil)作成");
			}
		} else {
			if (logger.isDebugEnabled()) {
				logger.debug("既存オブジェクト(SvfPropertyUtil)を返す");
			}
		} 
		return instance;
	}
}
