package jp.co.smfl.base.simple;

import java.io.IOException;
import java.io.Writer;

/**
 * 概要： JSONStreamAware.java (Beans that support customized output of JSON text to a writer shall implement this interface.)
 * 作成者： wd807033
 * 作成日: 2026/09/18
 * 変更履歴： 
 *   2026/09/18 wd807033 新規作成
 * 
 */
public interface JSONStreamAware {
	/**
	 * write JSON string to out.
	 */
	void writeJSONString(Writer out) throws IOException;
}
