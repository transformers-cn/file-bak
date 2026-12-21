//Classification: GE Confidential
package jp.co.gesc.base.util;

/**
*
* File Name: CommonNayose.java (取引名称の名寄せロジック)
*　　　　 
* Created: 2007/03/06
* Original Author: Zhaojiyun(DHC)
* 
* Classification: GE Confidential
*-----------------------------------------------------------
*　Version       When                 Who                     Why
*-----------------------------------------------------------
*	1.0		        2007/03/06		Zhaojiyun(DHC)    　新規作成
**/

/***********************************************************
* 名寄せロジックのアプリケーションからのメソッド定義クラス。

* UtlConverterForNayoseクラスから呼ばれ処理を実行する。

************************************************************/
public class CommonNayose {	

	/*******************************************************
	* 第一引数の中から第二引数に該当する文字（特殊文字、電話番号のハイフンなど）が
	* あった場合は、それらを削除して返すメソッド
	*
	* @param		String			name		文字列
	* @param		String			uniqueChar	対象文字

	* @return		String			name		文字列から対象文字を削除した文字列
	*******************************************************/
	public static String deleteUniqueChar (String name, String uniqueChar) {

		//文字列がnullの場合、そのまま返す
		if(name == null) {
			return name;
		}
		// 文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		// 対象文字列がnullの場合、そのまま返す
		if(uniqueChar == null){
			return name;
		}
		// 対象文字列が""の場合、そのまま返す
		if(uniqueChar.equals("")){
			return name;
		}
		
		int i = -1;
		for (int num = 0; num < uniqueChar.length(); num++) {
			// 対象文字をchar型に一文字ずつ変換
			char charUnique = uniqueChar.charAt(num);
			// 文字列の中に対象文字が含まれているか判定

			i = name.indexOf(charUnique);
			// 含まれている場合の処理

			while(i != -1){
				// 引数の文字列の中から該当する個所を削除する
				name = name.substring(0, i) + name.substring(i + 1);
				// さらに含まれているか判定させる
				i = name.indexOf(charUnique);
			}
		}

		return name;
	}
	
	/*******************************************************
	* String型の文字列第一引数の中から第二引数に該当する文字があった場合は、

	* それらを第三引数の文字に変換して返すメソッド
	*
	* @param		String			name			文字列
	* @param		String			targetChar		対象文字

	* @param		String			convertChar		変換文字

	* @return		String			name			文字列から対象文字を変換した文字列
	*******************************************************/
	public static String convertChar 	(String name, String targetChar, String convertChar) {
				
		// 文字列がnullの場合、そのまま返す
		if(name == null) {
			return name;
		}
		// 文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		// 対象文字列がnullの場合、そのまま返す
		if(targetChar == null){
			return name;
		}
		// 対象文字列が""の場合、そのまま返す
		if(targetChar.equals("")){
			return name;
		}
			
		int i = -1;
		for (int num = 0; num < targetChar.length(); num++) {
			// 対応する対象文字、変換文字をそれぞれchar型に変換
			char charKanaKomoji = targetChar.charAt(num);
			char charKanaOhmoji = convertChar.charAt(num);
			// 文字列の中に対象文字が含まれているか判定

			i = name.indexOf(charKanaKomoji);
			// 含まれている場合の処理

			while(i != -1) {
				// 引数の文字列の中から該当する個所を変換する
				name = name.replace(charKanaKomoji, charKanaOhmoji);
				// さらに含まれているか判定させる
				i = name.indexOf(targetChar);
			}
		}
		
		return name;
	}
	
	/*******************************************************
	* String型の文字列第一引数の中から第二引数に該当する文字列があった場合は、

	* それらを第三引数の文字列に変換して返すメソッド
	*
	* @param		String			name			文字列
	* @param		String			targetChar		対象文字列
	* @param		String			convertChar		変換文字列
	* @return		String			nayoseName		文字列から対象文字列を変換した文字列
	*******************************************************/
	public static String convertString (String name, String targetString, String convertString) {
				
		// 文字列がnullの場合、そのまま返す
		if(name == null) {
			return name;
		}
		// 文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		// 対象文字列がnullの場合、そのまま返す
		if(targetString == null){
				  return name;
		}
		// 対象文字列が""の場合、そのまま返す
		if(targetString.equals("")){
			return name;
		}
		// 修正対象文字列が修正候補の文字数を下回る場合は無条件で返す
		if (name.length() < targetString.length()){
			return name;
		}
		
		//文字列の整形を行う
		String nayoseName = "";
		//対象文字列を判断しCRLFなどの改行コードを考慮してインプリメントするポインタ数を制御。

		int plusPoint = targetString.length();
		int startPoint = 0;
		int endPoint   = name.indexOf(targetString, startPoint);
		
		//文字列に対象文字列がない場合、そのままの文字列を戻す

		//文字列に対象文字列がある間、以下の処理を繰り返す
		while (endPoint != -1){
			//文字列から対象文字列を元に検索行い変換文字列に置換する。

			nayoseName 	= 
				nayoseName + name.substring(startPoint, endPoint) + convertString;
			// 検索位置を再設定

			startPoint  = endPoint + plusPoint;
			// 新たに変換する文字があるか検索
			endPoint    = name .indexOf(targetString, startPoint);
		}
		nayoseName = nayoseName + name.substring(startPoint);
		
		return nayoseName;
	}
	
	/*******************************************************
	* String型の文字列第一引数の中から配列に格納されてある第二引数に該当する

	* 文字列があった場合は、それらを該当する第三引数の文字列に変換して返すメソッド
	*
	* @param		String			name			文字列
	* @param		String[]		targetChar		配列型対象文字列
	* @param		String[]		convertChar		配列型変換文字列
	* @return		String			nayoseName		文字列から対象文字列を変換した文字列
	*******************************************************/
	public static String convertString (String name, String[] targetString, String[] convertString) {

		// 文字列がnullの場合、そのまま返す
		if(name == null) {
			return name;
		}
		//文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		//対象文字列がnullの場合、そのまま返す
		if(targetString == null){
			return name;
		}
		//対象文字列が""の場合、そのまま返す
		if(targetString.equals("")){
			return name;
		}

		// 文字列の整形を行う
		String nayoseName = name;
		// 配列の長さの分だけループ		
		for (int i = 0; i < targetString.length; i++) {
			// 修正対象文字列が修正候補の文字数を下回る場合は無条件で返す
			if (nayoseName.length() < targetString[i].length()){
				return nayoseName;
			}				
			// 検索開始位置の初期化

			int start = 0;
			// 変換される文字の長さ

			int plus = targetString[i].length();
			// 変換される文字が検索された位置
			int end = nayoseName.indexOf(targetString[i]);
			
			// 文字列に変換される文字列がない場合、そのままの文字列を返す
			// 文字列に変換される文字列がある場合、以下の処理を繰り返す
			while(end != -1) { 
				// 新たに文字列を「変換しない部分」+「変換する文字列」+「変換しない部分」に形成する

				nayoseName = nayoseName.substring(0, end) + convertString[i] + 
								nayoseName.substring(end + plus);
				// 検索位置を再設定

				start = end + plus;
				// 新たに変換する文字があるか検索
				end = nayoseName.indexOf(targetString[i], start);	
			}
		}
		
		return nayoseName;
	}
	
	/*******************************************************
	* String型の文字列第一引数の中から、配列に格納されてある第二引数に該当する

	* 文字列があった場合は、それらを削除して返すメソッド
	*
	* @param		String			name			文字列
	* @param		String[]		targetChar		配列型対象文字列
	* @return		String			nayoseName		文字列から対象文字列を削除した文字列
	*******************************************************/
	public static String deleteCorp(String name, String[] targetString) {

		// 文字列がnullの場合、そのまま返す
		if(name == null) {
			return name;
		}
		//文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		//対象文字列がnullの場合、そのまま返す
		if(targetString == null){
			return name;
		}
		//対象文字列が""の場合、そのまま返す
		if(targetString.equals("")){
			return name;
		}

		// 文字列の整形を行う
		String nayoseName = name;
		if (nayoseName.length() < 3) {
					return nayoseName;
		}
		
		// 配列の長さの分だけループ		
		for (int i = 0; i < targetString.length; i++) {
			// 検索開始位置の初期化

			int start = 0;
			// 削除される文字の長さ

			int plus = targetString[i].length();
			// 削除される文字が検索された位置
			int end = nayoseName.indexOf(targetString[i]);
			// 修正対象文字列が修正候補の文字数を下回る場合は無条件で返す
			if (end >= nayoseName.length() || end == nayoseName.length()){
				return nayoseName;
			}
			else{
				// 文字列に削除される文字列がない場合、そのままの文字列を返す
				// 文字列に削除される文字列がある場合、以下の処理を繰り返す
				while(end != -1) { 
					// 新たに文字列を形成する

					nayoseName = nayoseName.substring(0, end) +	nayoseName.substring(end + plus);
					// 検索位置を再設定

					start = end + plus;
					// 新たに削除する文字があるか検索
					end = nayoseName.indexOf(targetString[i], start);	
				}
			}
		}
		
		return nayoseName;
	}
	
	/*******************************************************
	* String型の文字列第一引数の先頭に、配列に格納されてある第二引数に該当する

	* 文字列があった場合は、それらを削除して返すメソッド
	*
	* @param		String			name			文字列
	* @param		String[]		targetChar		配列型対象文字列
	* @return		String			nayoseName		文字列から対象文字列を削除した文字列
	*******************************************************/
	public static String deleteMaeCorp(String name, String[] targetString) {

		// 文字列がnullの場合、そのまま返す
		if(name == null) {
			return name;
		}
		//文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		//対象文字列がnullの場合、そのまま返す
		if(targetString == null){
			return name;
		}
		//対象文字列が""の場合、そのまま返す
		if(targetString.equals("")){
			return name;
		}

		// 文字列の整形を行う
		String nayoseName = name;
				
		// 配列の長さの分だけループ		
		for (int i = 0; i < targetString.length; i++) {
			// 修正対象文字列が修正候補の文字数を下回る場合は無条件で返す
			if (nayoseName.length() < targetString[i].length()){
				return nayoseName;
			}
			// 文字列の先頭から対象文字分を抜き出す

			String maeCorp = nayoseName.substring(0,targetString[i].length());
			// 文字列に削除される文字列がない場合、そのままの文字列を返す
			// 文字列に削除される文字列がある場合の処理

			if (maeCorp.equals(targetString[i])) { 
				// 文字列から法人格を削除する
				nayoseName = nayoseName.substring(maeCorp.length());
				break;	
			}
		}
		
		return nayoseName;
	}
	
	/*******************************************************
	* String型の文字列第一引数の末尾に、配列に格納されてある第二引数に該当する

	* 文字列があった場合は、それらを削除して返すメソッド
	*
	* @param		String			name			文字列
	* @param		String[]		targetChar		配列型対象文字列
	* @return		String			nayoseName		文字列から対象文字列を削除した文字列
	*******************************************************/
	public static String deleteAtoCorp(String name, String[] targetString) {

		// 文字列がnullの場合、そのまま返す
		if(name == null) {
			return name;
		}
		//文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		//対象文字列がnullの場合、そのまま返す
		if(targetString == null){
			return name;
		}
		//対象文字列が""の場合、そのまま返す
		if(targetString.equals("")){
			return name;
		}

		// 文字列の整形を行う
		String nayoseName = name;
		
		// 配列の長さの分だけループ		
		for (int i = 0; i < targetString.length; i++) {
			// 修正対象文字列が修正候補の文字数を下回る場合は無条件で返す
			if (nayoseName.length() < targetString[i].length()){
				return nayoseName;
			}						
			// 文字列の最後から対象文字分抜き出す

			String atoCorp = nayoseName.substring(nayoseName.length() - targetString[i].length());
			
			// 文字列に削除される文字列がない場合、そのままの文字列を返す
			// 文字列に削除される文字列がある場合の処理

			if (atoCorp.equals(targetString[i])) { 
				// 文字列から法人格を削除する
				nayoseName = nayoseName.substring
								(0, nayoseName.length() - targetString[i].length());
				break;	
			}
		}
		
		return nayoseName;
	}
	
	/*******************************************************
	* 第一引数の文字列が、第二引数のint型で指定されたバイト以上の長さを持つ場合に
	* 余分な部分を削除するメソッド
	*
	* @param		String			name			文字列
	* @param		int				maxLength		最大バイト数を示す数字

	* @return		String			nayoseName		文字列から余分な文字列を削除した文字列
	*******************************************************/
	public static String deleteTailEnd(String name, int maxLength) {

		// 文字列がnullの場合、そのまま返す
		if(name == null) {
			return name;
		}
		//文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}

		// 文字列の整形を行う
		StringBuffer strBuf = new StringBuffer(name);

		// 第二引数で指定された以上の余分な文字列を削除する
		if (strBuf.length() > maxLength) {
			strBuf = strBuf.delete(maxLength,strBuf.length());
		}

		String nayoseName = strBuf.toString();
		
		return nayoseName;
	}
}
