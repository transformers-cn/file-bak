package jp.co.smfl.base.simple.parser;

import java.util.List;
import java.util.Map;

/**
 * 概要： ContainerFactory.java (Container factory for creating containers for JSON object and JSON array.)
 * @see jp.co.smfl.base.simple.parser.simple.parser.JSONParser#parse(java.io.Reader, ContainerFactory)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public interface ContainerFactory {
	/**
	 * @return A Map instance to store JSON object, or null if you want to use
	 *         org.json.simple.JSONObject.
	 */
	Map<String, Object> createObjectContainer();

	/**
	 * @return A List instance to store JSON array, or null if you want to use
	 *         org.json.simple.JSONArray.
	 */
	List<Object> creatArrayContainer();
}
