package jp.co.smfl.base.simple;

/**
 * 概要： JSONAware.java (Beans that support customized output of JSON text shall implement this interface.)
 * 作成者： wd807033
 * 作成日: 2026/09/18
 * 変更履歴： 
 *   2026/09/18 wd807033 新規作成
 * 
 */
public interface JSONAware {
	/**
	 * @return JSON text
	 */
	String toJSONString();
}
