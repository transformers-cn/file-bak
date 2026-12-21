package jp.co.smfl.base.util;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jp.co.smfl.base.constant.SystemConstant;

/**
 * 概要： FreeMarkerPropertyUtil.java
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class FreeMarkerPropertyUtil extends BasePropertyUtil {

	/** Log4jの配置 */
	private static final Log logger = LogFactory.getLog(FreeMarkerPropertyUtil.class);
	/** 実行環境設定保持オブジェクト **/
	private static FreeMarkerPropertyUtil instance = null;
	/** 環境情報設定ファイル名 **/
	private static final String FREEMARKER_FILE = SystemConstant.FREEMARKER_FILE;

	/**
	 * コンストラクタ 他のクラスでnewできない。
	 */
	private FreeMarkerPropertyUtil() {
		init(FREEMARKER_FILE);
	}

	/**
	 * Environmentクラスのインスタンスを返すメソッド。 このメソッドを呼び出す事により、Environmentクラスのインスタンスを構築する。
	 * 既にオブジェクトが作成されている場合は参照を返す。
	 *
	 * @param None 引数なし
	 * @return Environment 当該クラスのオブジェクト
	 */
	public synchronized static FreeMarkerPropertyUtil getInstance() {

		if (instance == null) {
			instance = new FreeMarkerPropertyUtil();
			if (logger.isDebugEnabled()) {
				logger.debug("新規オブジェクト(FreeMarkerPropertyUtil)を作成");
			}
		} else {
			if (logger.isDebugEnabled()) {
				logger.debug("既存オブジェクト(FreeMarkerPropertyUtil)を返す");
			}
		}
		return instance;
	}
}
