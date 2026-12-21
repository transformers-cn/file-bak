package jp.co.smfl.base.util;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jp.co.smfl.base.constant.SystemConstant;

/**
 * 概要： SystemConstantPropertyUtil.java(Propertiesクラスを使い実行環境情報設定ファイルからの読み込み(load)を行うクラス。ファイル内の情報をキーを引数に取得するメソッドを提供する。)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class SystemConstantPropertyUtil extends BasePropertyUtil {

	/** Log4jの配置 */
	private static final Log logger = LogFactory.getLog(SystemConstantPropertyUtil.class);
	/** 実行環境設定保持オブジェクト **/
	private static SystemConstantPropertyUtil instance = null;
	/** 環境情報設定ファイル名 **/
	private static final String SYSTEM_CONSTANT_FILE = SystemConstant.SYSTEM_CONSTANT_FILE;

	/**
	 * コンストラクタ 他のクラスでnewできない。
	 */
	private SystemConstantPropertyUtil() {
		init(SYSTEM_CONSTANT_FILE);
	}

	/**
	 * Environmentクラスのインスタンスを返すメソッド。 このメソッドを呼び出す事により、Environmentクラスのインスタンスを構築する。
	 * 既にオブジェクトが作成されている場合は参照を返す。
	 *
	 * @param None 引数なし
	 * @return Environment 当該クラスのオブジェクト
	 */
	public synchronized static SystemConstantPropertyUtil getInstance() {

		if (instance == null) {
			instance = new SystemConstantPropertyUtil();
			if (logger.isDebugEnabled()) {
				logger.debug("新規オブジェクト(SystemConstantPropertyUtil)を作成");
			}
		} else {
			if (logger.isDebugEnabled()) {
				logger.debug("既存オブジェクト(SystemConstantPropertyUtil)を返す");
			}
		}
		return instance;
	}
}
