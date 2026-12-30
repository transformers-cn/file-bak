package jp.co.smfl.base.util;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import jp.co.smfl.base.constant.SystemConstant;

/**
 * 概要： MessagePropertyUtil.java(Propertiesクラスを使い実行環境情報設定ファイルからの読み込み(load)を行うクラス。ファイル内の情報をキーを引数に取得するメソッドを提供する。)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
@Component
public class MessagePropertyUtil extends BasePropertyUtil {

	/** Log4jの配置 */
	private static final Log logger = LogFactory.getLog(MessagePropertyUtil.class);
	/** 実行環境設定保持オブジェクト **/
	private static MessagePropertyUtil instance = null;
	/** 環境情報設定ファイル名 **/
	private static final String MESSAGE_FILE = SystemConstant.MESSAGE_FILE;
	/** メッセージソース */
    private static MessageSource messageSource;

	/**
	 * コンストラクタ 他のクラスでnewできない。
	 */
	private MessagePropertyUtil() {
		init(MESSAGE_FILE);
	}

	/**
	 * Environmentクラスのインスタンスを返すメソッド。 このメソッドを呼び出す事により、Environmentクラスのインスタンスを構築する。
	 * 既にオブジェクトが作成されている場合は参照を返す。
	 *
	 * @param None 引数なし
	 * @return Environment 当該クラスのオブジェクト
	 */
	public synchronized static MessagePropertyUtil getInstance() {

		if (instance == null) {
			instance = new MessagePropertyUtil();
			if (logger.isDebugEnabled()) {
				logger.debug("新規オブジェクト(MessagePropertyUtil)を作成");
			}
		} else {
			if (logger.isDebugEnabled()) {
				logger.debug("既存オブジェクト(MessagePropertyUtil)を返す");
			}
		}
		return instance;
	}
	
	/**
     * コンストラクタ
     * @param messageSource メッセージソース
     */
	@Autowired
    public MessagePropertyUtil(MessageSource messageSource) {
        // アプリケーション起動時にMessageSourceを静的フィールドへ設定する
        MessagePropertyUtil.messageSource = messageSource;
    }

    /**
     * メッセージIDに対応するメッセージ文字列を取得する
     * @param messageId メッセージID
     * @param args 置換パラメータ
     * @return メッセージ文字列
     */
    public static String getMessage(String messageId, Object... args) {
        return messageSource.getMessage(messageId, args, LocaleContextHolder.getLocale());
    }
}
