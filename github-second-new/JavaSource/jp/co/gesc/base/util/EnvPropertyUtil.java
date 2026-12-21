package jp.co.gesc.base.util;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.BaseRuntimeException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Propertiesクラスを使い実行環境情報設定ファイルからの読み込み(load)を行うクラス。
 * ファイル内の情報をキーを引数に取得するメソッドを提供する。
 */
public class EnvPropertyUtil extends BasePropertyUtil {

	/** Log4jの配置 */
	private static final Log logger = LogFactory.getLog(EnvPropertyUtil.class);
	/** 環境情報設定ファイル名**/
	private static final String ENV_FILE = SystemConstant.ENV_FILE;
	/** 実行環境設定保持オブジェクト **/
	private static EnvPropertyUtil instance = null;
	
	/**
	 *コンストラクタ
	 *他のクラスでnewできない。 
	 */
	private EnvPropertyUtil() {
		init(ENV_FILE);
  	}

	/**
	 * Environmentクラスのインスタンスを返すメソッド。
	 * このメソッドを呼び出す事により、Environmentクラスのインスタンスを構築する。
	 * 既にオブジェクトが作成されている場合は参照を返す。
	 *
	 * @param None 引数なし
	 * @return Environment 当該クラスのオブジェクト
	 */
	public synchronized static EnvPropertyUtil getInstance() throws BaseRuntimeException {
		
		if (instance == null) {
			instance = new EnvPropertyUtil();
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
}
