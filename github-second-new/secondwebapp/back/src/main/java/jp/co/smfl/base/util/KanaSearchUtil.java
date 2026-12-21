package jp.co.smfl.base.util;

import org.apache.commons.lang3.ArrayUtils;

import jp.co.smfl.base.constant.SystemConstant;

/**
 * 概要： KanaSearchUtil.java(カナ名検索の変換)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class KanaSearchUtil {

	// 正式名称法人格を削除
	private static final String[] SESIKIHOJIN = { "（ザイ）", "．ザイ．", "＊ザイ＊", "（ザイ　", "．ザイ　", "＊ザイ　", "（カン）", "（ガク）",
			"．ガク．", "＊ガク＊", "（ガク　", "．ガク　", "＊ガク　", "（シユウ）", "．シユウ．", "＊シユウ＊", "（シユウ　", "．シユウ　", "＊シユウ　", "（カブ）",
			"．カブ．", "＊カブ＊", "（シヤ）", "．シヤ．", "＊シヤ＊", "（シヤ　", "．シヤ　", "＊シヤ　", "（フク）", "．フク．", "＊フク＊", "（フク　", "．フク　",
			"＊フク　", "（カ　", "．カ　", "＊カ　", "（カ）", "．カ．", "＊カ＊", "（ユ　", "．ユ　", "＊ユ　", "（ユ）", "．ユ．", "＊ユ＊", "（メ　", "．メ　",
			"＊メ　", "（メ）", "．メ．", "＊メ＊", "（シ　", "．シ　", "＊シ　", "（シ）", "．シ．", "＊シ＊", "（イ　", "．イ　", "＊イ　", "（イ）", "．イ．",
			"＊イ＊", "（ソウ）", "（ソ　", "．ソ　", "＊ソ　", "（ソ）", "．ソ．", "＊ソ＊", "（キヨウドウクミアイ）", "（キヨウ）", "（キ）" };

	// 前法人格を削除
	private static final String[] ZENHOJIN = { "ザイダン）", "ザイ）", "ザイ．", "ザイ＊", "ガツコウ）", "ガク）", "ガク．", "ガク＊", "シユウキヨウ）",
			"シユウ）", "シユウ．", "シユウ＊", "カブ）", "カブ．", "カブ＊", "シヤ）", "シヤ．", "シヤ＊", "シヤカイフクシ）", "フク）", "フク．", "フク＊", "カンサ）",
			"カン）", "（カ）", "＊カ＊", "カ）", "カ．", "カ＊", "ユ）", "ユ．", "ユ＊", "シ）", "シ．", "シ＊", "ソウ）", "ソ）", "ソ．", "ソ＊", "メ）",
			"メ．", "メ＊", "イリヨウ）シヤダン", "イリヨウ）ザイダン", "イリヨウ）", "イ）", "イ．", "イ＊", "ＫＫ", "カ　", "トツキヨ）", "キ）", "キヨウ）" };

	// 後法人格を削除
	private static final String[] atoCorpKana = { "ロウドソウクミアイ", "ロウドウクミアイ", "ロウドウク", "ロウドウキンコ", "ロウクミ", "ロウキン",
			"ユウゲンガイシヤ", "ユウゲンカイシヤ", "ノウジクミアイホウジン", "ノウジクミアイ", "トツキヨギヨウムホウジン", "ドクリツギヨウセイホウジン", "ソウゴガイシヤ", "ソウゴカイシヤ",
			"ソウゴ", "ゼイリシホウジン", "セイサンクミアイ", "セイサン", "シンリンクミアイ", "シンヨウクミアイ", "シンヨウキンコ", "シンソ", "シンクミ", "シンキン", "シヨウレン",
			"シヨウコウクミアイレンゴウカイ", "シヨウコウクミアイレンゴウカ", "シヨウコウクミアイ", "シヨウコウク", "シヨウコウ", "シユウキヨウホウジン", "シヤダンホウジン",
			"シヤカイフクシホウジン", "シホウシヨシホウジン", "ジダン", "ジギヨウダン", "ジギヨウダ", "ザイダンホウジン", "ゴウメイガイシヤ", "ゴウメイカイシヤ", "ゴウドウガイシヤ",
			"ゴウシガイシヤ", "ゴウシカイシヤ", "ケンコウホケンクミアイ", "ケンコウホケンクミ", "ケンコウホケンＫミアイ", "ケンコウク", "キヨウレン", "キヨウドウクミアイレンゴウカイ",
			"キヨウドウクミアイレンゴウカ", "キヨウドウクミアイレンゴウ", "キヨウドウクミアイレンゴ", "キヨウドウクミアイレンコ", "キヨウドウクミアイレン", "キヨウドウクミアイレ", "キヨウドウクミアイ",
			"キヨウドウクミア", "キヨウドウクミ", "キヨウドウクミ", "キヨウドウ", "ギヨウセイシヨシホウジン", "キヨウサイクミアイ", "キョウサイクミアイ", "キヨウサイ", "キヨウギヨクミアイ",
			"キヨウギヨウクミアイ", "キヨウギヨウ", "キヨウギ", "キギヨウクミアイ", "キウギ", "カンリクミアイホウジン", "カンサホウジン", "カブシキガイシヤ", "カブシキカイシヤ",
			"ガツコウホウジン", "イリヨウホウジン", "イシヤ", "イザイ", "ＹＫ", "ＳＨ", "ＫＲ", "ＫＩＫ", "ＫＧＫ", "ＫＤＫ", "ＧＳＫ", "ＧＫ", "（メイ", "（ナ",
			"（ドウ", "（ソウ", "（シンソ", "（シンクミ", "（シンキン", "（シン", "（ゴ", "（ケンコウク", "（キヨウレン", "（キヨウドウ", "（キヨウクミ", "（キヨウギヨウ",
			"（キヨウアイ", "（キヨウ", "（ギヨウ", "（キギヨウ", "（キ", "（カン", "（カブ" };

	// 全角特殊文字
	private static final String ZENKIGOU = "「」｛｝＜＞［］、。”！＄％＋：；＝？＠＾＿｜～゛゜￥＼｀";

	/** 個別許容している入力文字 */
	/**
	 * \u2019 ’ \u3000 全角スペース \u30fb ・ \u30fc ー \uff03 ＃ \uff06 ＆ \uff08 （ \uff09 ）
	 * \uff0a ＊ \uff0c ， \uff0d － 全角マイナス \uff0e ． \uff0f ／
	 */

	/********************************************************
	 * 法人名を転換.
	 * 
	 * @param strHojin 法人名.
	 * @return String 変換結果.
	 *********************************************************/
	public static String convertHojin(String strHojin) {
		if (StringUtil.isBlank(strHojin)) {
			return SystemConstant.STRING_BLANK;
		} else {
			// カナ小文字をカナ大文字に変換.
			strHojin = toKanaHenkan(strHojin);
			// 特殊文字を削除.
			strHojin = deleteUniqueChar(strHojin, ZENKIGOU);
			// 長音変更
			strHojin = delTyouon(strHojin);
			// 正式名称法人格を削除.
			strHojin = delHojinkaku(strHojin);
			// 前法人格を削除.
			strHojin = delZenHojinkaku(strHojin);
			// 後法人格を削除
			strHojin = deleteAtoCorp(strHojin, atoCorpKana);
			strHojin = deleteAtoCorp2(strHojin, atoCorpKana);
		}
		// 変換後の法人名を戻る
		return strHojin;
	}

	/********************************************************
	 * 個人名を転換.
	 * 
	 * @param strHojin 個人名.
	 * @return String 変換結果.
	 *********************************************************/
	public static String convertKojin(String strKojin) {
		if (StringUtil.isBlank(strKojin)) {
			return SystemConstant.STRING_BLANK;
		} else {
			// カナ小文字をカナ大文字に変換.
			strKojin = toKanaHenkan(strKojin);
			// 特殊文字を削除.
			strKojin = deleteUniqueChar(strKojin, ZENKIGOU);
			// 長音変更
			strKojin = delTyouon(strKojin);
		}

		// 変換後の個人名を戻る.
		return strKojin;
	}

	/********************************************************
	 * 正式名称法人格を削除.
	 * 
	 * @param strHojin 変換前のカナ名
	 * @return String 変換結果.
	 *********************************************************/
	private static String delHojinkaku(String strHojin) {
		for (int i = 0; i < SESIKIHOJIN.length; i++) {
			strHojin = strHojin.replace(SESIKIHOJIN[i], "");
		}
		// 変換後のカナ名を戻る。
		return strHojin;
	}

	/********************************************************
	 * 前法人格を削除.
	 * 
	 * @param strHojin 変換前のカナ名
	 * @return String 変換結果.
	 *********************************************************/
	private static String delZenHojinkaku(String strHojin) {
		for (int i = 0; i < ZENHOJIN.length; i++) {
			strHojin = strHojin.replace(ZENHOJIN[i], "");
		}
		// 変換後のカナ名を戻る。
		return strHojin;
	}

	/*******************************************************
	 * String型の文字列第一引数の末尾に、配列に格納されてある第二引数に該当する 文字列があった場合は、それらを削除して返すメソッド
	 *
	 * @param String   name 文字列
	 * @param String[] targetChar 配列型対象文字列
	 * @return String nayoseName 文字列から対象文字列を削除した文字列
	 *******************************************************/
	public static String deleteAtoCorp(String name, String[] targetString) {

		// 文字列がnullの場合、そのまま返す
		if (name == null) {
			return name;
		}
		// 文字列が""の場合、そのまま返す
		if (name.equals("")) {
			return name;
		}
		// 対象文字列がnullの場合、そのまま返す
		if (targetString == null) {
			return name;
		}
		// 対象文字列が""の場合、そのまま返す
		if (ArrayUtils.isEmpty(targetString)) {
			return name;
		}

		// 文字列の整形を行う
		String nayoseName = name;

		// 配列の長さの分だけループ
		for (int i = 0; i < targetString.length; i++) {
			// 修正対象文字列が修正候補の文字数を下回る場合は無条件で返す
			if (nayoseName.length() < targetString[i].length()) {
				continue;
			}
			// 文字列の最後から対象文字分抜き出す
			String atoCorp = nayoseName.substring(nayoseName.length() - targetString[i].length());

			// 文字列に削除される文字列がない場合、そのままの文字列を返す
			// 文字列に削除される文字列がある場合の処理
			if (atoCorp.equals(targetString[i])) {
				// 文字列から法人格を削除する
				nayoseName = nayoseName.substring(0, nayoseName.length() - targetString[i].length());
				break;
			}
		}

		return nayoseName;
	}

	/*******************************************************
	 * String型の文字列第一引数の先頭に、配列に格納されてある第二引数に該当する 文字列があった場合は、それらを削除して返すメソッド
	 *
	 * @param String   name 文字列
	 * @param String[] targetChar 配列型対象文字列
	 * @return String nayoseName 文字列から対象文字列を削除した文字列
	 *******************************************************/
	public static String deleteAtoCorp2(String name, String[] targetString) {

		// 文字列がnullの場合、そのまま返す
		if (name == null) {
			return name;
		}
		// 文字列が""の場合、そのまま返す
		if (name.equals("")) {
			return name;
		}
		// 対象文字列がnullの場合、そのまま返す
		if (targetString == null) {
			return name;
		}
		// 対象文字列が""の場合、そのまま返す
		if (ArrayUtils.isEmpty(targetString)) {
			return name;
		}

		// 文字列の整形を行う
		String nayoseName = name;

		// 配列の長さの分だけループ
		for (int i = 0; i < targetString.length; i++) {
			// 修正対象文字列が修正候補の文字数を下回る場合は無条件で返す
			if (nayoseName.length() < targetString[i].length()) {
				continue;
			}

			// 文字列に削除される文字列がない場合、そのままの文字列を返す
			// 文字列の先頭から削除される文字列がある場合の処理
			if (nayoseName.startsWith(targetString[i])) {
				// 文字列から法人格を削除する
				nayoseName = nayoseName.substring(targetString[i].length());
				break;
			}
		}

		return nayoseName;
	}

	/********************************************************
	 * 小文字→大文字に変換 （例：小拗音「ャ」⇒ 大文字「ヤ」）
	 * 
	 * @param mojiwk 文字.
	 * @return String 変換結果.
	 *********************************************************/
	private static String toKanaHenkan(String mojiwk) {
		if (!StringUtil.isEmpty(mojiwk)) {
			mojiwk = mojiwk.replaceAll("ァ", "ア");
			mojiwk = mojiwk.replaceAll("ィ", "イ");
			mojiwk = mojiwk.replaceAll("ゥ", "ウ");
			mojiwk = mojiwk.replaceAll("ェ", "エ");
			mojiwk = mojiwk.replaceAll("ォ", "オ");
			mojiwk = mojiwk.replaceAll("ャ", "ヤ");
			mojiwk = mojiwk.replaceAll("ュ", "ユ");
			mojiwk = mojiwk.replaceAll("ョ", "ヨ");
			mojiwk = mojiwk.replaceAll("ッ", "ツ");

			mojiwk = mojiwk.replaceAll("ヵ", "カ");
			mojiwk = mojiwk.replaceAll("ヶ", "ケ");
			mojiwk = mojiwk.replaceAll("ヮ", "ワ");
		}

		// 全角カナ大文字を戻る.
		return mojiwk.toString();
	}

	/********************************************************
	 * 長音を変更(頭部・中間). 全角マイナス:－(0x817C)
	 * 
	 * @param str 文字.
	 * @return String 変換結果.
	 *********************************************************/
	private static String delTyouon(String str) {

		// 全角ハイフン:‐(0x815D) ⇒ 全角マイナス:－(0x817C)
		str = str.replaceAll("‐", "－").trim();

		// 全角長音:ー(0x815B) ⇒ 全角マイナス:－(0x817C)
		str = str.replaceAll("ー", "－").trim();

		// 全角ダッシュー:―(0x815C) ⇒ 全角マイナス:－(0x817C)
		str = str.replaceAll("―", "－").trim();

		return str;
	}

	/********************************************************
	 * サプライヤカナ名検索変換
	 * 
	 * @param str 変換前のカナ名
	 * @return 変換後のカナ名
	 *********************************************************/
	public static String koguchikanahenkan(String str) {
		if (str == null) {
			return str;
		}
		if ("".equals(str)) {
			return str;
		}

		// 長音と全角スペースを削除
		String deletechar = "ー" + "‐" + "－" + "　";
		str = deleteUniqueChar(str, deletechar);

		// 濁音変換 （例：濁音「ズ」 ⇒ 清音「ス」）
		str = str.replaceAll("ヴ", "ウ");
		str = str.replaceAll("ガ", "カ");
		str = str.replaceAll("ギ", "キ");
		str = str.replaceAll("グ", "ク");
		str = str.replaceAll("ゲ", "ケ");
		str = str.replaceAll("ゴ", "コ");
		str = str.replaceAll("ザ", "サ");
		str = str.replaceAll("ジ", "シ");
		str = str.replaceAll("ズ", "ス");
		str = str.replaceAll("ゼ", "セ");
		str = str.replaceAll("ゾ", "ソ");
		str = str.replaceAll("ダ", "タ");
		str = str.replaceAll("ヂ", "チ");
		str = str.replaceAll("ヅ", "ツ");
		str = str.replaceAll("デ", "テ");
		str = str.replaceAll("ド", "ト");
		str = str.replaceAll("バ", "ハ");
		str = str.replaceAll("ビ", "ヒ");
		str = str.replaceAll("ブ", "フ");
		str = str.replaceAll("ベ", "ヘ");
		str = str.replaceAll("ボ", "ホ");
		str = str.replaceAll("パ", "ハ");
		str = str.replaceAll("ピ", "ヒ");
		str = str.replaceAll("プ", "フ");
		str = str.replaceAll("ペ", "ヘ");
		str = str.replaceAll("ポ", "ホ");

		// 小文字→大文字に変換 （例：小拗音「ャ」⇒ 大文字「ヤ」）
		str = toKanaHenkan(str);

		// 特殊文字を削除
		str = deleteUniqueChar(str, ZENKIGOU);

		return str;
	}

	/********************************************************
	 * 指定文字を削除。
	 * 
	 * @param name
	 * @param uniqueChar 指定文字
	 * @return
	 *********************************************************/
	public static String deleteUniqueChar(String name, String uniqueChar) {

		// 文字列がnullの場合、そのまま返す
		if (name == null) {
			return name;
		}
		// 文字列が""の場合、そのまま返す
		if (name.equals("")) {
			return name;
		}
		// 対象文字列がnullの場合、そのまま返す
		if (uniqueChar == null) {
			return name;
		}
		// 対象文字列が""の場合、そのまま返す
		if (uniqueChar.equals("")) {
			return name;
		}

		int i = -1;
		for (int num = 0; num < uniqueChar.length(); num++) {
			// 対象文字をchar型に一文字ずつ変換
			char charUnique = uniqueChar.charAt(num);
			// 文字列の中に対象文字が含まれているか判定

			i = name.indexOf(charUnique);

			// 含まれている場合の処理
			while (i != -1) {
				// 引数の文字列の中から該当する個所を削除する
				name = name.substring(0, i) + name.substring(i + 1);
				// さらに含まれているか判定させる
				i = name.indexOf(charUnique);
			}
		}

		return name;
	}

}
