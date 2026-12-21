package jp.co.smfl.base.util;

import java.util.ArrayList;

/**
 * 概要： AutoArrayList.java (ＷＥＢ申込(申込情報変更-物件)VO)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class AutoArrayList<T> extends ArrayList<T> {

	private static final long serialVersionUID = 1L;

	private Class<T> itemClass;

	public AutoArrayList(Class<T> itemClass) {
		this.itemClass = itemClass;
	}

	public T get(int index) {
		try {
			while (index >= size()) {
				this.add(itemClass.getDeclaredConstructor().newInstance());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return super.get(index);
	}
}