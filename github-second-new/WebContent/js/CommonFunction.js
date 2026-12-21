//1 floor
var jsVarChildWindow=null;
var jsVarChildWindow2=null;
//2floor
var jsVarChildWindow3=null;

//multip subWin
var subWinList = new Array();

/**********************************************************************
 * 説明	：Submitボタンを連続クリック禁止のために、パラメーターを追加
 **********************************************************************/
var message = "処理中です｡";
var checkSubmitFlg = false; 

// ポップアップ2重起動禁止判定用フラグ
var subWinFlg = true;
// ポップアップ2重起動禁止判定用フラグ
var subWinFlg2 = true;

/**********************************************************************/


/************************/
/* 文字種バリデーション */
/************************/
/**************************************************************
 * 関数名		：checkCharDoubleByte(word)
 * 引数			：対象文字列(txt)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が、文字種「全角」のみで構成されているかを
 * 				  確認するプログラム。
 *				  半角文字、または全角拡張文字が入力されている場合は、falseを返す。
 **************************************************************/
function checkCharDoubleByte(word) {
	return CheckStringData(word, CSD_CHAR_BLOCK_DOUBLE);
}


/**************************************************************
 * 関数名		：checkCharSingleByte
 * 引数			：対象文字列(word)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が、文字種「半角」のみで構成
 *				  されているかを確認するプログラム。
 *				  半角英字小文字、半角変換可能な全角記号、全角文字が入力されている場合はfalseを返す。
 **************************************************************/
function checkCharSingleByte(word) {
	return CheckStringData(word, CSD_CHAR_BLOCK_HALF );
}


/**************************************************************
 * 関数名		：checkCharSingleByteAll
 * 引数			：対象文字列(word)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が、半角英小文字を含む文字種「半角」のみで構成
 *				  されているかを確認するプログラム。
 *				  半角変換可能な全角記号、全角文字が入力されている場合はfalseを返す。
 **************************************************************/
function checkCharSingleByteAll(word) {
	return CheckStringData(word, CSD_CHAR_BLOCK_HALF_ALL );
}

/**************************************************************
 * 関数名		：checkCharSingleByteNoKana
 * 引数			：対象文字列(word)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が、半角カナ、半角カナ記号を除く文字種「半角」のみで構成
 *				  されているかを確認するプログラム。
 *				  半角変換可能な全角記号、全角文字が入力されている場合はfalseを返す。
 **************************************************************/
function checkCharSingleByteNoKana(word) {
	return CheckStringData(word, CSD_CHAR_BLOCK_HALF_NO_KANA );
}

/**************************************************************
 * 関数名		：checkNoHankakuKana
 * 引数			：対象文字列(word)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が半角カナを含んでいるか確認するプログラム。
 *				  半角半角カナが入力されている場合はfalseを返す。
 **************************************************************/
function checkNoHankakuKana(word) {
	return CheckStringData(word, CSD_CHAR_BLOCK_DOUBLE | CSD_CHAR_BLOCK_HALF_NO_KANA);
}

/**************************************************************
 * 関数名		：checkCharNumerical
 * 引数			：対象文字列(word)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が半角数字のみで構成されているか確認するプログラム。
 *				  半角数字以外の文字種が入力されている場合はfalseを返す。
 **************************************************************/
function checkCharNumerical(word) {
	return CheckStringData(word, CSD_CHAR_BLOCK_SINGLE_DIGIT);
}

/**************************************************************
 * 関数名	 ：checkTextboxNull()
 * 引数 	 ：FORMオブジェクト(txt)
 * 戻り値	 ：Boolean ( true / false )
 * 機能説明  ：テキストボックスフィールドNull値チェック
 *			   テキストボックスフィールドに値が入っていない場合、falseを返す
 **************************************************************/
function checkTextboxNull(txt){
	newstr = txt.value.replace(/^(\s|　)+|(\s|　)+$/g, "");
	if(newstr.length <= 0){
			return false;
	}
	return true;
}

/**************************************************************
 * 関数名	 ：checkSpanTagNull()
 * 引数 	 ：文字列(txt)
 * 戻り値	 ：Boolean ( true / false )
 * 機能説明  ：SPANタグフィールドNull値チェック
 *			   SPANタグフィールドに値が入っていない場合、falseを返す
 **************************************************************/
function checkSpanTagNull(txt){
	newstr = txt.replace(/^(\s|　)+|(\s|　)+$/g, "");
	if(newstr.length <= 0){
		return false;
	}
	return true;
}

/********************************************************
 * 関数名	: checkFormatAmount()
 * 引数		: amount(バリデーションを行う対象文字列)
 * 戻り値	: boolean
 * 機能概要	: 与えられた文字列が当該フォーマットに適合している場合 true、
 *			  適合していない場合 false を返す。
 *********************************************************/
function checkFormatAmount(amount) {
	if (amount != "") {
		// 与えられた文字列を半角に変換する
		amount = changeZenkakuToHankaku(amount);
		// 半角変換が不可能だった場合
		if (amount == "") {
			return false;
		// 変換した数字が正の整数であることを確認する
		} else if (parseInt(amount, 10) != Number(amount) ||
					 parseInt(amount, 10) < 0 || 
					 (amount.charAt(0) == 0 && amount.length > 1)||
					 amount.substring(0,2) == '-0' ) {
			return false;
		}
	}
	return true;
}

/***********************************************************
* ユーティリティ：不許可文字チェック
* 第一引数に与えられた文字列が、第二引数に与えられた不許可
* 文字を含まないことを確認する。
* 
* @param String word バリデーションを行う対象文字列
* @return Boolean 与えられた文字列に不許可文字列を含まない
*	場合 true 含む場合 false を返す。
************************************************************/
function checkUnpermittedChars(text, unpermittedChars) {
	var ret = true;

	for (i = 0; i < text.length; i++) {
		if (unpermittedChars.indexOf(text.charAt(i), 0) != -1) {
			ret = false;
		}
	}
	return ret;
}

/***************************************************************
 * クラス名	：CommonFunction.js
 * 関数名	：getByteForDB2()
 * 引数		：str
 * 戻り値	：count
 * 機能説明	：半角、全角混在の文字列に対して、指定した（AS400データフィードでの）
 *			バイト長を超えていないかチェックする機能。
 *			全角文字に対して半角文字との識別をするために両サイドにシフトコード
 *			（1バイト）を付加する。
 *			全角文字列を一つのかたまりとして処理するため、半角文字の後、もしくは
 *			文字列の先頭か末尾にくる全角文字に1バイトずつ、全角文字の後の半角文字に
 *			1バイトを付加する。
 ****************************************************************/
function getByteForDB2(str) {
	// バイト数を格納する変数
	var count = 0;
	
	// 全角文字の場合のフラグの初期値
	var chkForZenkaku = 0;
	
	// 取得した値がnull値の場合、エラーメッセージを出す
	if(str == null) {
		alert("値を取得できずエラー");
		return;
	}
	
	for (i = 0; i < str.length; i++){
		var checkKana = str.charAt(i);
		// 半角文字の場合
		if ((checkKana >= " " && checkKana <= "~")||(checkKana >= "｡" && checkKana <= "ﾟ")) {
			// 半角文字1バイトを足す
			count+=1;
			// 前の文字が全角文字の場合の処理
			if(chkForZenkaku == 1) {
				// さらに1バイトを足す
				count+=1;
			}
			// 前の文字が半角文字、またはこの半角文字が先頭の場合
			else
			{
				// 処理はなし
			}
			// フラグはそのまま、もしくはデフォルト値を代入
			chkForZenkaku = 0;
		}
			
		// 全角文字の場合
		else{
			// 全角文字2バイトを足す
			count+=2;
			// 前の文字が半角文字、またはこの全角文字が先頭の場合
			if(chkForZenkaku == 0) {
				// さらに1バイトを足す
				count+=1;
			}
			// 前の文字が全角文字の場合
			else {
				// 処理はなし
			}
			// フラグをたてる
			chkForZenkaku = 1;
		}
	}
	// for文を抜けて最終文字が全角文字の場合
	if(chkForZenkaku == 1) {
		// さらに1バイトを足す
		count+=1;
	}
	
	// バイト数を返す
	return count;
}

/******************************************************************
 * 関数名		：mySelected()
 * 引数		：name,value
 * 戻り値	：
 * 機能説明	：ドロップダウンリストの選択値の表示
 *******************************************************************/
function mySelected(name,value) { 
	
	var  varryxx=document.all[name].options; 	
	for (i = 0; i < varryxx.length; i++) { 
		if  (document.all[name][i].value==value) { 
			document.all[name][i].selected="true"; 
			break; 
		}
	}
}

/********************************************************************
 * 関数名	：convertToCapitalLetter()
 * 引数		：word(英語半角を含む文字列)
 * 戻り値	：ret (英語半角小文字を大文字に変換した文字列)
 * 機能説明	：入力された英語半角小文字を英語半角大文字に変換するプログラム。
 *			  英語半角小文字でない場合はそのまま返す。
 *			  引数は、FORMオブジェクトではなくvalue値を受け取る。
 *			  Nullチェック、半角英語チェックは別途行うので対象外。
 *********************************************************************/
function convertToCapitalLetter(word){
	// 返す文字列
	var ret = "";
	// 変換される英語半角小文字
	var smallLettter	= "abcdefghijklmnopqrstuvwxyz";
	// 変換する英語半角大文字
	var capitalLetter	= "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	
	// 入力された文字列に対し検索を行い英語半角小文字が見つかった場合、大文字に変換する
	for(i = 0; i < word.length; i++) {

		// 英語半角小文字が文字列にあるか検索
		pos = smallLettter.indexOf(word.charAt(i));

		if (pos >= 0) {
			// 検索位置に対し英語大文字に変換する
			ret += capitalLetter.charAt(pos);
		}
		else {
			// 大文字、またはその他の文字の場合、そのまま加える
			ret += word.charAt(i);
		}
	}
	return ret;
}


/**********************************************************************
 * 関数名	：checkSpace()
 * 引数		：word(入力文字列)
 * 戻り値	：boolean 
 * 機能説明	：入力された文字列の先頭、最後尾以外に全、半角スペースが一つ含まれて
 *			  いるか確認するプログラム。
 *			  含まれている場合はtrue、含まれていない場合はfalseを返す。
 *			  引数は、FORMオブジェクトではなくvalue値を受け取る。
 *			  Nullチェック、全半角チェックは別途行う。
 **********************************************************************/
function checkSpace(word){
	// 全角スペース
	var zenSpace = "　";
	// 半角スペース
	var hanSpace = " ";
	
	// 全角スペースを半角スペースに変換
	var seiMei = word.replace(zenSpace, hanSpace) 
	// 半角スペースを区切り文字として分割
	if (seiMei.split(hanSpace).length != 2) {
		// 半角スペースが1つでない場合エラー
		return false;
	}
	// 半角スペースが文字列の先頭、もしくは最後尾にあった場合はエラー
	if (seiMei.indexOf(hanSpace) == 0 || seiMei.lastIndexOf(hanSpace) == seiMei.length-1) {
		return false;
	}
	return true;
}

/*****************************************************************************
 * クラス名	：CommonFunction.js
 * 関数名	：getPositionForDB2()
 * 引数		：str,int
 * 戻り値	：iStrLen
 * 機能説明	：str文字列が、int文字バイト内に収まるための文字数を返す関数。
 *            ShiftIn/Outを考慮し、getByteForDB2(str)を利用。
 *****************************************************************************/
function getPositionForDB2(str,int) {
	// バイト数を格納する変数
	var count = 0;
	var intCount = 0;
	
	// 全角文字の場合のフラグの初期値
	var chkForZenkaku = 0;
	
	// 取得した値がnull値の場合、エラーメッセージを出す
	if(str == null) {
		alert("値を取得できずエラー");
		return;
	}
	// 取得した値がnull値の場合、エラーメッセージを出す
	if(int == null || int == 0 ) {
		alert("値を取得できずエラー");
		return;
	}
	
	var iStrLen = 0;
	var tmpStr = "";
	var tmpByte = 0;

	while (iStrLen < str.length){
		tmpStr = str.substring(0,(iStrLen + 1));
		tmpByte = getByteForDB2(tmpStr);
		if (tmpByte > int) {
			break;
		} else {
			iStrLen++;
		}
	}

	return iStrLen;

}

/**********************************************************************
 * 関数名	：delFirstLastSpace()
 * 引数		：文字列：削除する文字列フィールド
 * 戻り値	：文字列：削除した結果の文字列
 * 機能説明	：行首と行末の空白文字を削除する
 *				例： delFirstLastSpace( document.MyForm.Moji.value ) ;
 **********************************************************************/
function delFirstLastSpace( str ){

	var i
	if( str.match("[ 　]$") != null ){
		while(1){
			if( str.match("[ 　]$") == null )break;
			strNew = str.substring(0,(str.length-1));
			str = strNew;
		}
	}
	for(i=0;i<str.length;i++){
		if( str.charAt(i) !=" "&&str.charAt(i) != "　"){
			break;
		}
	}
	str = str.substring(i);
	return str
}

/**********************************************************************
 * 関数名	delEnterKey()
 * 引数		：文字列：削除する文字列フィールド
 * 戻り値	：文字列：削除した結果の文字列
 * 機能説明	：入力された内容にEnter文字列を削除する 
 **********************************************************************/
function delEnterKey(str){

	str=str.replace(/(\n)/g,"");  
	str=str.replace(/(\r)/g,"");
	return str
}

/**********************************************************************
 * 関数名	：popUpWindow()
 * 引数		：URL, window width, window height, toolbar's bool, 
 *			locator's bool, status bar's bool, scroll bar's bool, menu's bool, resize's bool,decodeMode
 * 戻り値	：無し
 * 機能説明	：ポップアップウィンドウを開くための関数
 **********************************************************************/
function popUpWindow(Aurl,Awidth,Aheight,Atoolbar,Alocation,Astatus,Ascroll,Amenu,Aresize,AscreenX,AscreenY,decodeMode){
	Astr = "width=" + Awidth;			// Window Width
	Astr+= ",height=" + Aheight;		// WIndow Height
	if(Atoolbar)Astr+= ",toolbar";		// Toolbar's bool(1:Yes, 0:No)
	if(Alocation)Astr+= ",location";	// Locator's bool(1:Yes, 0:No)
	if(Astatus)Astr+= ",status";		// Status bar's bool(1:Yes, 0:No)
	if(Ascroll)Astr+= ",scrollbars";	// Scroll bar's bool(1:Yes, 0:No)
	if(Amenu)Astr+= ",menubar";			// Menu bar's bool(1:Yes, 0:No)
	if(Aresize)Astr+= ",resizable";		// Resize's bool(1:Yes, 0:No)

	// ポップアップの表示位置を制御したい場合は最後の引数二つで位置を指定する
	// 指定しない場合は、デフォルト値をセットする
    if (arguments.length == 11 || arguments.length == 12) {
		Astr+= ",left=" + AscreenX;	// left	
		Astr+= ",top=" + AscreenY;	// top
    } else {
		Astr+= ",left=100";			// left
		Astr+= ",top=100";			// top
	}
    if (arguments.length == 12) {
		document.all.popUpModeFlg.value = decodeMode;
    }

	// ポップアップ2重起動禁止用ロジック
	if(subWinFlg == true || subWin.closed) {
		subWin = window.open(Aurl,"",Astr);	// Linked URL, Name(Blank, set by own jsp), Width&Height
		jsVarChildWindow3 = subWin;
		this.subWinFlg = false;
	} else {
		closeSubWin();
		subWin = window.open(Aurl,"",Astr);	// Linked URL, Name(Blank, set by own jsp), Width&Height
		jsVarChildWindow3 = subWin;
		this.subWinFlg = false;
	}
	checkSubmitFlg = false;
}

/**********************************************************************
 * 関数名	：popUpWindow2()
 * 引数		：URL, window width, window height, toolbar's bool, 
 *			locator's bool, status bar's bool, scroll bar's bool, menu's bool, resize's bool,decodeMode
 * 戻り値	：無し
 * 機能説明	：ポップアップウィンドウを開くための関数
 **********************************************************************/
function popUpWindow2(Aurl,Awidth,Aheight,Atoolbar,Alocation,Astatus,Ascroll,Amenu,Aresize,AscreenX,AscreenY,decodeMode){	
	
	Astr = "width=" + Awidth;			// Window Width
	Astr+= ",height=" + Aheight;		// WIndow Height
	if(Atoolbar)Astr+= ",toolbar";		// Toolbar's bool(1:Yes, 0:No)
	if(Alocation)Astr+= ",location";	// Locator's bool(1:Yes, 0:No)
	if(Astatus)Astr+= ",status";		// Status bar's bool(1:Yes, 0:No)
	if(Ascroll)Astr+= ",scrollbars";	// Scroll bar's bool(1:Yes, 0:No)
	if(Amenu)Astr+= ",menubar";			// Menu bar's bool(1:Yes, 0:No)
	if(Aresize)Astr+= ",resizable";		// Resize's bool(1:Yes, 0:No)

	// ポップアップの表示位置を制御したい場合は最後の引数二つで位置を指定する
	// 指定しない場合は、デフォルト値をセットする
    if (arguments.length == 11 || arguments.length == 12) {
		Astr+= ",left=" + AscreenX;	// left	
		Astr+= ",top=" + AscreenY;	// top
    } else {
		Astr+= ",left=100";			// left
		Astr+= ",top=100";			// top
	}
    if (arguments.length == 12) {
		document.all.popUpModeFlg.value = decodeMode;
    }

	// ポップアップ2重起動禁止用ロジック
	jsVarChildWindow=window.open("","jsVarChildWindow",'height=10, width=10, top=0, left=7000, toolbar=no, menubar=no, scrollbars=no,resizable=yes,location=no, status=no');
	jsVarChildWindow.close();
	jsVarChildWindow=window.open(Aurl,"jsVarChildWindow",Astr);
}

/**********************************************************************
 * 関数名	：popUpWindow3()
 * 引数		：
 * 戻り値	：無し
 * 機能説明	：ポップアップウィンドウを開くための関数
 **********************************************************************/
function popUpWindow3(Aurl){	
		jsVarChildWindow2 = window.open(Aurl,"jsVarChildWindow2");		
}

/**********************************************************************
 * 関数名	：popUpWindow3()
 * 引数		：
 * 戻り値	：無し
 * 機能説明	：ポップアップウィンドウを開くための関数
 **********************************************************************/
function popUpWindow4(Aurl){	
		subWinList[subWinList.length] = window.open(Aurl);						
}

/**************************************************************
 * 関数名			：checkTelNum(phoneNum)
 * 引数 (phoneNum)	：対象電話番号文字列
 * 戻り値			：Boolean ( true / false )
 * 機能説明			：引数で与えられた文字列が電話番号のフォーマットに適合しているか調べる
 *					   1) 末尾にハイフンが入力されていない
 *					   2) ハイフンが続けて入力されていない
 *					   3) 先頭にハイフンが入力されていない
 *					   4) ハイフンが 2 個含まれている
 * 修正履歴			：2004/05/20 Li Kezhong
 *					  固定電話番号と携帯電話番号の桁数は12桁に統一します。
 *					  入力フォーマット　固定電話（XX-XXXX-XXXX）携帯電話（XXX-XXXXXXXX）						
 **************************************************************/
function checkTelNum(phoneNum) {
	var separateTel;
	var ret = true;

	if ( phoneNum != "" ) {
		// 入力された電話番号の文字数が１２であることを確認				
		if((phoneNum.length > 13) || (phoneNum.length < 12)) {
			return false;
		}
		
		// 入力された電話番号に「－」もしくは数字以外の文字が含
		// まれる場合はエラーメッセージを表示 
	  	for(i = 0; i < phoneNum.length; i++) {
	        checkchar = phoneNum.charAt(i);
	        if((checkchar != "-") && (isNaN(checkchar)==true)) {
	           return false;
	        }
			// 全角半角空白をチェック
	        if(checkchar == "　"){
	           return false;
		    } 
	    }
	
		// ハイフンを区切り文字として分割
		separateTel = phoneNum.split("-");
		if ((separateTel.length > 3) ||(separateTel.length < 2)) {
			// ハイフン により文字列が 2 つか3 つに分割されたことを確認
			ret = false;
		} else {
			if (separateTel.length == 3) {
				if (separateTel[0] == "" || separateTel[1] == "" || separateTel[2] == "") {
					ret = false;
				}
			}else{
				if (separateTel[0] == "" || separateTel[1] == "") {
					ret = false;
				}
			}
		}
	}
	return ret;
}

/**************************************************************
 * 関数名			：checkFaxNum(faxNum)
 * 引数 (phoneNum)	：対象FAX番号文字列
 * 戻り値			：Boolean ( true / false )
 * 機能説明			：引数で与えられた文字列がFAX番号のフォーマットに適合しているか調べる
 * 					  FAX番号フォーマットチェックは、電話番号チェックと同じバリデーションルールを適用する
 *					   1) 末尾にハイフンが入力されていない
 *					   2) ハイフンが続けて入力されていない
 *					   3) 先頭にハイフンが入力されていない
 *					   4) ハイフンが 2 個含まれている
 **************************************************************/
function checkFaxNum(faxNum) {
	return checkTelNum(faxNum);
}

/**************************************************************
 * 関数名			：displayErrMessage(type, formObjId)
 * 引数 (type)		：画面に表示するエラーメッセージの種別
 * 引数 (formObjId)	：エラーメッセージ表示位置を特定するためのフォームオブジェクトID
 * 戻り値			：なし
 * 機能説明			：引数に与えられた情報を元に、画面にバリデーションエラーメッセージを表示する
**************************************************************/
function displayErrMessage(type, formObjId){
	displayErrMsgOnly(type, formObjId);
	if (type != "clear" && type != "readOnly") {
		// テキストボックスの背景色を黄色に変更
		setBackColor(formObjId.substring(4));
	}
}

/**************************************************************
 * 関数名			：checkLength(word, maxLength)
 * 引数 (word)		：対象文字列
 * 引数 (maxLength)	：文字列最大バイト数
 * 戻り値			：Boolean ( true / false )
 * 機能説明			：第1引数に指定した文字列が、第2引数で指定したバイト数を超えていないか調べる
 *				  	　指定バイト数を超えていえる場合はfalseを返す
 **************************************************************/
function checkLength(word, maxLength) {
	if( getByteForDB2(word) > maxLength ){
		return false;
	}
	return true;
}

/**************************************************************
 * 関数名			：setColorOff(formObjId)
 * 引数 (formObjId)	：画面項目のオブジェクトID
 * 戻り値			：なし
 * 機能説明			：項目の背景色を白に変更
**************************************************************/
function setColorOff(formObjId){
	// テキストボックスの背景色を白色に変更
	formObjId.style.backgroundColor = "#FFFFFF";
}

/**************************************************************
 * 関数名			：setColorOffReadOnly(formObjId)
 * 引数 (formObjId)	：画面項目のオブジェクトID
 * 戻り値			：なし
 * 機能説明			：項目の背景色をReadOnlyに変更
**************************************************************/
function setColorOffReadOnly(formObjId){
	// テキストボックスの背景色をReadOnlyに変更
	formObjId.style.backgroundColor = "#DFDFDF";
}

/**************************************************************
 * 関数名			：setBackColor(formObjId)
 * 引数 (formObjId)	：テキストボックスのオブジェクトID
 * 戻り値			：無し
 * 機能説明			：テキストボックスの背景色を黄色に変更する。
 **************************************************************/
function setBackColor(formObjId) {
	document.all[formObjId].style.backgroundColor = "#FFFF99";
}

/**************************************************************
 * 関数名		：checkCorrectDate()
 * 引数 (year)	：数字
 * 引数 (month)	：数字
 * 引数 (day)	：数字
 * 戻り値    	：Boolean ( true / false )
 * 機能説明  	：入力日付が正規の日付かを確認する。
 * 				  もし、正規の日付でない場合はfalseを返す。
 * 				  この関数の引数は、FORMオブジェクトではなく、value値を渡す。
 **************************************************************/
function checkCorrectDate(year, month, day){
	var yearValue = year.replace(/(\s|　)/g, "");
	var monthValue = month.replace(/(\s|　)/g, "");
	var dayValue = day.replace(/(\s|　)/g, "");
	var dateValue = yearValue + monthValue + dayValue;
	var yearRepValue = "";
	var monthRepValue = "";
	var dayRepValue = "";
	if(dateValue.length > 0){
		// 入力年月日を半角数字に変換。数字でないものはそのまま
		var tmpDate = "";
		var diff = "０".charCodeAt(0) - "0".charCodeAt(0);
		for(i = 0; i < dateValue.length; i++) {
			ch = dateValue.charAt(i);
			if(ch >= '０' && ch <= '９'){
				tmpDate += String.fromCharCode(ch.charCodeAt(0) - diff);
			}else{
				tmpDate += ch;
			}
		}
		// 半角数字に全て変換できたかチェック
		resultCnt = 0;
		if(navigator.appName.indexOf("Netscape")!=-1){
			for(i=0; i<tmpDate.length; i++){
				checkchar=escape(tmpDate.charAt(i));
				if(checkchar.length>3 && checkchar.indexOf("%")!=-1){
					resultCnt++;
				}
			}
		}else{
			if(tmpDate.match(/\W/g) != null){
				resultCnt++;
			}
		}
		// 半角数字に全て変換できなかった場合(数字以外の入力あり)
		if(resultCnt>0){
			return false;
		}else{
			// 半角数字に全て変換できた場合
			if(isNaN(tmpDate)){
				return false;
			}else{
				yearRepValue = changeZenkakuToHankaku(year);
				monthRepValue = changeZenkakuToHankaku(month);
				dayRepValue = changeZenkakuToHankaku(day);

				// 入力された年が正の数であることを確認
				if(Number(yearRepValue)<1 || Number(yearRepValue)>9999){
					return false;
				}
				
				// 入力された年が1868年以上2500年未満であることを確認
				if(Number(yearRepValue)<1868 || Number(yearRepValue)>=2500){
					return false;
				}

				// 入力された月が1～12までの数字であることを確認
				if((Number(monthRepValue)>12) || (Number(monthRepValue)<1)){
					return false;
				}
				
				// 入力された日付が正の整数であることを確認
				parseday = parseInt(dayRepValue, 10);
				if(parseday != Number(dayRepValue)){
					return false;
				}
				if(Number(dayRepValue)<1){
					return false;
				}

				// 存在する日付かをチェック
				if(Number(yearRepValue) == 1)
				{
					if(Number(monthRepValue) ==1)
					{
						if(parseday >= 1 && parseday <=7)
						{
							return false
						}
					}
				}
				
				// 大の月、小の月チェック
				smonth = new Array();
				
				smonth[0] = 4;
				smonth[1] = 6;
				smonth[2] = 9;
				smonth[3] = 11;
				
				mflag = false;
				
				// 入力された月が小の月（2月を除く）である場合、入力された日付が30以下であることを確認
				for(i = 0 ; i < smonth.length ; i++){
					if(Number(monthRepValue) == smonth[i]){
						if(Number(dayRepValue) > 30){
							return false;
						}
						mflag = true;
					}
				}

				// 入力された月が小の月（2月を除く）でない場合、入力された日付が31以下であることを確認
				if((mflag == false) && (Number(monthRepValue) != 2)){
					if(Number(dayRepValue) > 31){
						return false;
					}
					mflag = true;
				}

				// 入力された月が2月である場合、入力された年がうるう年かどうかを確認
				if(mflag == false){
					checkleap = false;
					leapyear = Number(yearRepValue) + 1988;
					// 入力された年が4の倍数である場合「checkleap」をtrueにする
					checkyear = leapyear / 4;
					parsecheck = parseInt(checkyear, 10);
					if(checkyear == parsecheck){
						checkleap = true;
					}
					// 入力された年が100の倍数である場合「checkleap」をfalseにする
					checkyear = leapyear / 100;
					parsecheck = parseInt(checkyear, 10);
					if(checkyear == parsecheck){
						checkleap = false;
					}
					// 入力された年が400の倍数である場合「checkleap」をtrueにする
					checkyear = leapyear / 400;
					parsecheck = parseInt(checkyear, 10);
					if(checkyear == parsecheck){
						checkleap = true;
					}
					if(checkleap==true){
						if(Number(dayRepValue)>29){

							return false;
						}
					}else{
						if(Number(dayRepValue)>28){
							return false;
						}
					}
				}
			}
		}
	}
	return true;
}

/*******************************************************************************
 * 関数名	：changeZenkakuToHankaku()
 * 引数		：word(入力文字列)
 * 戻り値	：ret (英語全角大文字を小文字に変換した文字列)
 * 機能説明	：入力された文字列、半角に変換できる文字を半角文字に変換する
 *			  カタカナ/数字/英語
 *******************************************************************************/
 function changeZenkakuToHankaku(word){
	// 返す文字列
	var ret = "";
	//濁音と清音全角
    var zenStr1 = "ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴ";
	//濁音と半濁音半角
    var hanStr1 = "ｶﾞｷﾞｸﾞｹﾞｺﾞｻﾞｼﾞｽﾞｾﾞｿﾞﾀﾞﾁﾞﾂﾞﾃﾞﾄﾞﾊﾞﾋﾞﾌﾞﾍﾞﾎﾞﾊﾟﾋﾟﾌﾟﾍﾟﾎﾟｳﾞ";
	//全角カタカナ、数字、英語（濁音と半濁音全角を除く）
	var zenStr2 = "ー－アイウエオカキクケコサシスセソタチツテトナニヌネノハヒフヘホマミムメモヤユヨラリルレロワヲン"+
				"ＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚ０１２３４５６７８９ァィゥェォャュョッ゛゜　";
    //半角カタカナ、数字、英語（濁音と半濁音半角を除く）
    var hanStr2 = "ｰ-ｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜｦﾝABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789ｧｨｩｪｫｬｭｮｯﾞﾟ ";
    
	for (var i = 0;i < word.length; i++) {
		var c  = word.charAt(i);
		len1 = zenStr1.indexOf(c);
		//濁音或いは半濁音の場合
		if (len1 > -1) {
			ret = ret + hanStr1.charAt(2*len1);
			ret = ret + hanStr1.charAt(2*len1 + 1);
		} 
		//その他場合
		else {
		  len2 = zenStr2.indexOf(c);
		  if (len2 > -1) {
		     ret = ret +hanStr2.charAt(len2);
	   	  } 
		  //変換できない文字の場合
		  else {
		    ret = ret + c;
		  }
		}
    }
	return ret;
}
 /**********************************************************************
  * 関数名	：trimSpace()
  * 引数		：srcStr
  * 戻り値	：String
  * 機能説明	：　ＳＰＡＣＥ処理する。
  **********************************************************************/
 function  trimSpace( srcStr ) {
 	 srcStr = srcStr.replace(/( |[\s　])/g, ""); 
     return  srcStr ;
 }
 
 /**********************************************************************
  * 関数名	：fnTrimSpace()
  * 引数		：srcStr
  * 戻り値	：String
  * 機能説明	：　ＳＰＡＣＥ処理する。
  * 		　　ＳＰＡＣＥ以外の文字と文字の間にＳＰＡＣＥが２文字以上存在する場合は、
  * 		　　それを１文字とし前詰めする。
  **********************************************************************/
 function  fnTrimSpace( srcStr )
 {
     wrkStr = srcStr.replace( /[ 　][ 　]*/g, "　" );
     wrkStr = wrkStr.replace( /^　/, "" );
     wrkStr = wrkStr.replace( /　$/, "" );
     return  wrkStr ;
 } 
 
 /**********************************************************************
  * 関数名	：convertSeionICR030()
  * 引数		：word
  * 戻り値	：String
  * 機能説明	：清音処理する(ICR030)。
  **********************************************************************/
 function convertSeionICR030( wrkStr ) {
	    wrkStr = wrkStr.replace( /ｰ/g, "ー" );
	    
	    wrkStr = wrkStr.replace( /ヂ/g, "ジ" );
	    wrkStr = wrkStr.replace( /ヅ/g, "ズ" );
	        
	    wrkStr = wrkStr.replace( /ガ/g, "カ" );
	    wrkStr = wrkStr.replace( /ギ/g, "キ" );
	    wrkStr = wrkStr.replace( /グ/g, "ク" );
	    wrkStr = wrkStr.replace( /ゲ/g, "ケ" );
	    wrkStr = wrkStr.replace( /ゴ/g, "コ" );
	    wrkStr = wrkStr.replace( /ザ/g, "サ" );
	    wrkStr = wrkStr.replace( /ジ/g, "シ" );
	    wrkStr = wrkStr.replace( /ズ/g, "ス" );
	    wrkStr = wrkStr.replace( /ゼ/g, "セ" );
	    wrkStr = wrkStr.replace( /ゾ/g, "ソ" );
	    wrkStr = wrkStr.replace( /ダ/g, "タ" );
	    wrkStr = wrkStr.replace( /ヂ/g, "チ" );
	    wrkStr = wrkStr.replace( /ヅ/g, "ツ" );
	    wrkStr = wrkStr.replace( /デ/g, "テ" );
	    wrkStr = wrkStr.replace( /ド/g, "ト" );
	    wrkStr = wrkStr.replace( /バ/g, "ハ" );
	    wrkStr = wrkStr.replace( /ビ/g, "ヒ" );
	    wrkStr = wrkStr.replace( /ブ/g, "フ" );
	    wrkStr = wrkStr.replace( /ベ/g, "ヘ" );
	    wrkStr = wrkStr.replace( /ボ/g, "ホ" );
	    wrkStr = wrkStr.replace( /パ/g, "ハ" );
	    wrkStr = wrkStr.replace( /ピ/g, "ヒ" );
	    wrkStr = wrkStr.replace( /プ/g, "フ" );
	    wrkStr = wrkStr.replace( /ペ/g, "ヘ" );
	    wrkStr = wrkStr.replace( /ポ/g, "ホ" );
	    
	    wrkStr = wrkStr.replace( /オオ/g, "オウ" );
	    wrkStr = wrkStr.replace( /コオ/g, "コウ" );
	    wrkStr = wrkStr.replace( /ソオ/g, "ソウ" );
	    wrkStr = wrkStr.replace( /トオ/g, "トウ" );
	    wrkStr = wrkStr.replace( /ノオ/g, "ノウ" );
	    wrkStr = wrkStr.replace( /ホオ/g, "ホウ" );
	    wrkStr = wrkStr.replace( /モオ/g, "モウ" );
	    wrkStr = wrkStr.replace( /ヨオ/g, "ヨウ" );
	    wrkStr = wrkStr.replace( /ロオ/g, "ロウ" );
	  
	    wrkStr = wrkStr.replace( /＊/g, "" );
	    wrkStr = wrkStr.replace( /゛/g, "" );
	    wrkStr = wrkStr.replace( /°/g, "" );
	    wrkStr = wrkStr.replace( /\*/g, "" );
		wrkStr = wrkStr.replace( /ﾞ/g, "" );
		wrkStr = wrkStr.replace( /ﾟ/g, "" );
	     
		return  wrkStr ;
 }
 
 /**********************************************************************
  * 関数名	：convertSeionZenKakuKana()
  * 引数		：word
  * 戻り値	：String
  * 機能説明	：清音処理する。
  **********************************************************************/
 function  convertSeionZenKakuKana( word ) {
     // 長音の清音処理	 
	 word = word.replace( /ー/g, "-" );
	 word = word.replace( /ｰ/g, "-" );
	 
     // 全角の清音処理
     word = word.replace( /ヂ/g, "ジ" );
     word = word.replace( /ヅ/g, "ズ" );
     word = word.replace( /ァ/g, "ア" );
     word = word.replace( /ィ/g, "イ" );
     word = word.replace( /ゥ/g, "ウ" );
     word = word.replace( /ェ/g, "エ" );
     word = word.replace( /ォ/g, "オ" );
     word = word.replace( /ャ/g, "ヤ" );
     word = word.replace( /ュ/g, "ユ" );
     word = word.replace( /ョ/g, "ヨ" );
     word = word.replace( /ッ/g, "ツ" );
     //MOD BY SUNPENG 20110602 FOR 0008200009_CDBの検索文字の濁点半濁点の対応 START
     //word = word.replace( /ガ/g, "カ" );
     //word = word.replace( /ギ/g, "キ" );
     //word = word.replace( /グ/g, "ク" );
     //word = word.replace( /ゲ/g, "ケ" );
     //word = word.replace( /ゴ/g, "コ" );
     //word = word.replace( /ザ/g, "サ" );
     //word = word.replace( /ジ/g, "シ" );
     //word = word.replace( /ズ/g, "ス" );
     //word = word.replace( /ゼ/g, "セ" );
     //word = word.replace( /ゾ/g, "ソ" );
     //word = word.replace( /ダ/g, "タ" );
     //word = word.replace( /ヂ/g, "チ" );
     //word = word.replace( /ヅ/g, "ツ" );
     //word = word.replace( /デ/g, "テ" );
     //word = word.replace( /ド/g, "ト" );
     //word = word.replace( /バ/g, "ハ" );
     //word = word.replace( /ビ/g, "ヒ" );
     //word = word.replace( /ブ/g, "フ" );
     //word = word.replace( /ベ/g, "ヘ" );
     //word = word.replace( /ボ/g, "ホ" );
     //word = word.replace( /パ/g, "ハ" );
     //word = word.replace( /ピ/g, "ヒ" );
     //word = word.replace( /プ/g, "フ" );
     //word = word.replace( /ペ/g, "ヘ" );
     //word = word.replace( /ポ/g, "ホ" );
     //word = word.replace( /オオ/g, "オウ" );
     //word = word.replace( /コオ/g, "コウ" );
     //word = word.replace( /ソオ/g, "ソウ" );
     //word = word.replace( /トオ/g, "トウ" );
     //word = word.replace( /ノオ/g, "ノウ" );
     //word = word.replace( /ホオ/g, "ホウ" );
     //word = word.replace( /モオ/g, "モウ" );
     //word = word.replace( /ヨオ/g, "ヨウ" );
     //word = word.replace( /ロオ/g, "ロウ" );
     //word = word.replace( /オ-/g, "ｵｳ" );
     //word = word.replace( /ト-/g, "ﾄｳ" );
     //word = word.replace( /モ-/g, "ﾓｳ" );
     //word = word.replace( /コ-/g, "ｺｳ" );
     //word = word.replace( /ノ-/g, "ﾉｳ" );
     //word = word.replace( /ヨ-/g, "ﾖｳ" );
     //word = word.replace( /ソ-/g, "ｿｳ" );
     //word = word.replace( /ホ-/g, "ﾎｳ" );
     //word = word.replace( /ロ-/g, "ﾛｳ" );
     //word = word.replace( /ウ-/g, "ｳｳ" );
     //word = word.replace( /ツ-/g, "ﾂｳ" );
     //word = word.replace( /ム-/g, "ﾑｳ" );
     //word = word.replace( /ク-/g, "ｸｳ" );
     //word = word.replace( /ヌ-/g, "ﾇｳ" );
     //word = word.replace( /ユ-/g, "ﾕｳ" );
     //word = word.replace( /ス-/g, "ｽｳ" );
     //word = word.replace( /フ-/g, "ﾌｳ" );
     //word = word.replace( /ル-/g, "ﾙｳ" );   
     // 半角の清音処理
     word = word.replace( /ﾁﾞ/g, "ｼﾞ" );
     word = word.replace( /ﾂﾞ/g, "ｽﾞ" );     
     word = word.replace( /ｧ/g, "ｱ" );
     word = word.replace( /ｨ/g, "ｲ" );
     word = word.replace( /ｩ/g, "ｳ" );
     word = word.replace( /ｪ/g, "ｴ" );
     word = word.replace( /ｫ/g, "ｵ" );
     word = word.replace( /ｬ/g, "ﾔ" );
     word = word.replace( /ゅ/g, "ﾕ" );
     word = word.replace( /ｮ/g, "ﾖ" );
     word = word.replace( /ｯ/g, "ﾂ" );
     //word = word.replace( /ｵｵ/g, "ｵｳ" );
     //word = word.replace( /ｺｵ/g, "ｺｳ" );
     //word = word.replace( /ｿｵ/g, "ｿｳ" );
     //word = word.replace( /ﾄｵ/g, "ﾄｳ" );
     //word = word.replace( /ﾉｵ/g, "ﾉｳ" );
     //word = word.replace( /ﾎｵ/g, "ﾎｳ" );
     //word = word.replace( /ﾓｵ/g, "ﾓｳ" );
     //word = word.replace( /ﾖｵ/g, "ﾖｳ" );
     //word = word.replace( /ﾛｵ/g, "ﾛｳ" );     
     
     //word = word.replace( /ｵ-/g, "ｵｳ" );
     //word = word.replace( /ﾄ-/g, "ﾄｳ" );
     //word = word.replace( /ﾓ-/g, "ﾓｳ" );
     //word = word.replace( /ｺ-/g, "ｺｳ" );
     //word = word.replace( /ﾉ-/g, "ﾉｳ" );
     //word = word.replace( /ﾖ-/g, "ﾖｳ" );
     //word = word.replace( /ｿ-/g, "ｿｳ" );
     //word = word.replace( /ﾎ-/g, "ﾎｳ" );
     //word = word.replace( /ﾛ-/g, "ﾛｳ" );
     //word = word.replace( /ｳ-/g, "ｳｳ" );
     //word = word.replace( /ﾂ-/g, "ﾂｳ" );
     //word = word.replace( /ﾑ-/g, "ﾑｳ" );
     //word = word.replace( /ｸ-/g, "ｸｳ" );
     //word = word.replace( /ﾇ-/g, "ﾇｳ" );
     //word = word.replace( /ﾕ-/g, "ﾕｳ" );
     //word = word.replace( /ｽ-/g, "ｽｳ" );
     //word = word.replace( /ﾌ-/g, "ﾌｳ" );
     //word = word.replace( /ﾙ-/g, "ﾙｳ" );  
     
     // 特殊文字列の清音処理
     //word = word.replace( /＊/g, "" );
     //word = word.replace( /゛/g, "" );
     //word = word.replace( /°/g, "" );
     //word = word.replace( /\*/g, "" );
     //word = word.replace( /ﾞ/g, "" );
     //word = word.replace( /ﾟ/g, "" );
     //MOD BY SUNPENG 20110602 FOR 0008200009_CDBの検索文字の濁点半濁点の対応 END
     return  word ;
 }
/**************************************************************
 * 関数名		：numCommaSet(value)
 * 引数 (value)	：数字
 * 戻り値    	：金額（３桁ごとにカンマが挿入されたもの）
 * 機能説明  	：入力された数字に３桁毎にカンマを挿入する。
 * 				  この関数の引数は、FORMオブジェクトではなく、value値を渡す。
 **************************************************************/
function numCommaSet(value) {

    var str = String(value);	// 入力文字列を取得
	var len = str.length;
    var ret = "";             // ワークバッファをクリア
    // レングスがゼロの場合は、即リターン
    if(len == 0) return '';
    // 文字列の最後からループ
    for(i = len - 1;i >= 0;i--) {
        // １文字を取得
        var ch = str.charAt(i);
        // カンマ？
        if(ch == ',') {
            // カンマなら次の文字のチェックへ
            continue;
        }
        // カンマでないならワークバッファへコピー
        ret = ch + ret;
    }

	value = Number(ret)+"";
//0001500768 数値変換対応 Zhaojy 2007/03/20 数値以外、コンマ編集不要
	if (isNaN(value)) {
		return ret;
	}
	len = value.length;
	if(len == 0) return '';
		
	// 文字列型に変換
    var strNum = "" + value;
	// 小数点の位置を求める
    var pos = strNum.indexOf(".");
	// 小数点が見つからなかった時
    if (pos < 0) {
		// 仮想的な小数点の位置とする
        pos = strNum.length;
    }
	// 小数点の桁と小数点より右側の文字列
    var result = strNum.substring(pos, strNum.length);
	// (10 ^ i) の位について
    for (var i = 0; i < pos; i++) {
		// (10 ^ i) の位のひとつの桁の数字
        var c = strNum.substring(pos - 1 - i, pos - 1 - i + 1);
		// 数字以外のもの(符合など)が見つかった
        if (c < "0" || c > "9") {
			// 残りを全部付加する
            result = strNum.substring(0, pos - i) + result;
            break;
        }
		// 3 桁ごと、ただし初回は除く
        if (i > 0 && i % 3 == 0) {
			// カンマを付加する
            result = "," + result;
        }
		// 数字を一桁追加する。
        result = c + result;
    }
    return result;
}

/**************************************************************
 * 関数名			：checkTextboxHyphen(word)
 * 引数 (formObjId)	：テキストボックスのオブジェクトID
 * 戻り値    		：Boolean ( true / false )
 * 機能説明  		：引数の値が""であるか否かをチェックする
 * 					  必須項目のドロップダウンが選択されたか否かを判定するのに利用する
 * 					  ドロップダウンのデフォルト選択値"-"のコード値は""であることに注意
 **************************************************************/
function checkTextboxHyphen(formObjId) {
	// ハイフンか否かをチェック。ハイフンのコード値は""であることに注意
	if ( document.all[formObjId].options[document.all[formObjId].selectedIndex].value == "" ) {
		return false;
	}
	return true;
}

/**********************************************************************
 * 関数名	：pressKeyboard(url,id,mode,mode1,sortmode)
 * 引数		：
 * 戻り値	：無し
 * 機能説明	：自動的にEnterkeyを感じて、mySubmit方法を呼び出す
 **********************************************************************/
//function pressKeyboard(url,id,mode,mode1,sortmode){
//   if(event.keyCode==13){
//     mySubmit(url,id,mode,mode1,sortmode);
//   } 
//}

/**************************************************************
 * 関数名			：checkTextboxZero(word)
 * 引数 (formObjId)	：テキストボックスのオブジェクトID
 * 戻り値    		：Boolean ( true / false )
 * 機能説明  		：引数の値が"0"であるか否かをチェックする
 * 					  "0"である場合は、falseを返す
 **************************************************************/
function checkTextboxZero(formObjId) {
	// "0"か否かをチェック
	if ( document.all[formObjId].value == "0" ) {
		return false;
	}
	return true;
}

/*******************************************************************
 * 関数名	: checkCharCurrency()
 * 引数		: obj(txt)
 * 戻り値	: boolean
 * 機能概要	: 半角数字、+-以外であればfalseを返す。
 * 			  CheckStringData()と組み合わせれば､半角数字、+-のチェック
********************************************************************/
function checkCharCurrency(value){
	var ret = false;
	ret = CheckStringData(value.replace(/[-+]/g, ""), CSD_CHAR_BLOCK_SINGLE_DIGIT);
	return ret;
	
}

/*******************************************************************
 * 関数名	: checkFormatCurrency()
 * 引数		: obj(txt)
 * 戻り値	: boolean
 * 機能概要	: 不正な位置に+-があった場合falseを返す。
 * 			  +-のチェック
********************************************************************/
function checkFormatCurrency(value, valueLength){
	textSign  		= "+-";
	if (value.length > valueLength){
		return false;
	}else if (value.length == 1){
		if(textSign.indexOf(value.charAt(0),0) != -1) {
			return false;
		}	
	}	
	for( i=0; i<value.length; i++ ){
		if (i != 0){
			if(textSign.indexOf(value.charAt(i),0) != -1) {
				return false;
			}
		}
	}
	return true;
}

/**************************************************************
 * 関数名		：checkCharAlphabetLowerCase
 * 引数			：対象文字列(word)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が半角英小文字のみで構成されているか確認するプログラム。
 *				  半角数字以外の文字種が入力されている場合はfalseを返す。
 **************************************************************/
function checkCharAlphabetLowerCase(word) {
	return CheckStringData(word, CSD_CHAR_BLOCK_DOUBLE | CSD_CHAR_BLOCK_HALF);
}

/**************************************************************
 * 関数名		：resetBackColor()
 * 引数			：なし
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：テキストボックスの背景色を青に変更する
**************************************************************/
function resetBackColor(formObjId){
	document.all[formObjId].className = "GEFSReadOnlyField";
}

/**************************************************************
 * 関数名		：checkHankakuKana(word)
 * 引数			：対象文字列(txt)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が、文字種「半角」のみで構成されているかを
 * 				  確認するプログラム。
 *				  半角カナ以外が入力されている場合は、falseを返す。
 **************************************************************/
function checkHankakuKana(word) {

	return CheckStringData(word, CSD_CHAR_BLOCK_SINGLE_KATAKANA | CSD_CHAR_BLOCK_SINGLE_JAPANESE_SYMBOL);
}

/**************************************************************
 * 関数名		：subWinClose(type)
 * 引数			：type	 :CLOSE		-開いているウインドウを閉じる
 *						  ALERT		-ウインドウオープン時にALERT出力
 *						  指定なし	-ウインドウ状態取得のみ
 * 戻り値		：status :true-ウインドウオープン
 *						  false:ウインドウクローズ
 * 機能説明		：ポップアップウインドウが開いている場合に
 *				  ウインドウをクローズする。
 **************************************************************/
function subWinClose(type){

	var status = false;

	switch (type) {
	//ウインドウをクローズする場合
	case "CLOSE":
		if(typeof(subWin) != "undefined"){
			if(!subWin.closed){
				subWin.close();
				status = true;
			}
		}
		break;
			
	//ウインドウオープン時にALERTを出力場合
	case "ALERT":
		if(typeof(subWin) != "undefined"){
			if(!subWin.closed){
				alert("既に開いているポップアップウィンドウを閉じてください。");
				status = true;
			}
		}
		break;
	default:
		if(typeof(subWin) != "undefined"){
			if(!subWin.closed){
				status = true;
			}
		}
		break;
	}
	
	return status; 
}

/**************************************************************/
/*メソッド      ：checkMail(strMail)
/*用途  ：メールアドレスの判断
/*
/*引数  ：strMail,　文字列
/*戻値  ：true：strMail は 正しいメールアドレス、
/*      ：false：strMail は 正しくないメールアドレス、
/***************************************************************/
function checkMail(strMail){
	//var re = /^\w+([-+.]\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/;
	var re = /^(\w+|[-+.])*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/;

	if(strMail != "" && strMail != null && !re.test(strMail)){
		return false;
	}
	return true;
}


//これから、新しく追加のことです。
/**************************************************************
 * 関数名			：グロバール変数を判断することにより、ボタン或いはリンクを連続クリックを防ぐメソッド
 * 引数 (type)		：なし
 * 戻り値			：boolean
 * 機能説明			：処理中の場合、falseを返す　上記以外trueを返す						
**************************************************************/
function checkSubmit() { 
	if (checkSubmitFlg == true) { 
		alert(message);
		return false; 
	} 
	checkSubmitFlg=true; 
	
	return true; 
} 
/**************************************************************
 * 関数名			：画面ダブルクリックイベントのCatch
 * 引数 (type)		：なし
 * 戻り値			：boolean
 * 機能説明			：ダブルイベントの禁止						
**************************************************************/
document.ondblclick = function docondblclick() { 
	window.event.returnValue = false; 
} 

/**************************************************************
 * 関数名			：画面クリックイベントのCatchし、リンクの場合、checkSubmit()をコールする
 * 引数 (type)		：なし
 * 戻り値			：boolean
 * 機能説明			：ボタン或いはリンクを連続クリックを防ぐ					
**************************************************************/
/**document.onclick = function doconclick() {
	if (window.event.srcElement.nodeName == "A") {
		if (checkSubmit() == false) { 
			window.event.returnValue = false; 
		} 
	}
} */
/**************************************************************
 * 関数名			：displayErrMsgOnly(type,formObjId)
 * 引数 (type)		：画面に表示するエラーメッセージの種別
 * 引数 (formObjId)	：テキストボックスのオブジェクトID
 * 戻り値			：なし
 * 機能説明			：エラーメッセージを表示する。
**************************************************************/
function displayErrMsgOnly(type, formObjId){
	var errorMsg = "";
	switch (type) {
		// テキストフィールドNot Nullバリデーション
		case "checkTextBoxNull":
			errorMsg = "必須項目"
			break;			
		// 数字チェックバリデーション
		case "checkCharNumerical":
			errorMsg = "半角数字のみ"
			break;
		// 金額チェックバリデーション
		case "checkCharCurrency":
			errorMsg = "半角数字のみ"
			break;			
		// 4桁入っていないとき			
		case "checkLength4":
			errorMsg = "入力桁不足"
			break;
		// 4桁入っていないとき			
		case "checkLength_4":
			errorMsg = "４桁入力"
			break;
		// 2桁入っていないとき
		case "checkLength2":
			errorMsg = "入力桁不足"
			break;
		// 項目の大小が不正なとき
		case "checkSize":
			errorMsg = "大小不正"
			break;			
		// 年月が不正のとき
		case "kaishuuKijitsu":
			errorMsg = "不正年月日"
			break;			
		// 年月が不正のとき
		case "tekiyoubi":
			errorMsg = "不正年月日"
			break;						
		// 選択が不正のとき
		case "checkshouhizeiFukaFlg":
			errorMsg = "選択不正"
			break;									
		// 内訳件数が超過のとき
		case "checkUchiwakeOver":
			errorMsg = "内訳件数超過"
			break;		
		// 金額が不正のとき
		case "checkFormatCurrency":
			errorMsg = "金額不正"
			break;									
		// 債務区分が複数選択されたとき
		case "checkSaimuKbnCount":
			errorMsg = "複数債務不可"
			break;			
		// 債権区分が重複選択されたとき
		case "checkSaikenOver":
			errorMsg = "債権重複不可"
			break;						
		// 請求合計金額がマイナスとなったとき
		case "checkSummaryOver":
			errorMsg = "金額不正"
			break;						
		// 請求先が存在しないとき
		case "checkSeikyuusakiNull":
			errorMsg = "不正請求先"
			break;
		// 担当者が存在しないとき
		case "checkTantoushaNull":
			errorMsg = "不正担当者"
			break;												
		// 英小文字禁止のとき
		case "checkCharAlphabetLowerCase":
			errorMsg = "半角英小禁止"
			break;			
		// 文字オーバーのとき
		case "checkCharByteOver":
			errorMsg = "文字オーバー"
			break;
		// 先頭に債務が選択されたとき
		case "checkFirstSaimu":
			errorMsg = "先頭債務不可"
			break;
		// 請求先コードチェック
		case "checkSeikyuusakiCode":
			errorMsg = "半数英大文字"
			break;
		// 回収方法チェック
		case "checkKaishuuhouhou":
			errorMsg = "不正回収方法"
			break;
		// 回収方法が口座振替で引落口座が設定されていないとき
		case "checkKaishuuKouzaNull":
			errorMsg = "口座情報不正"
			break;
		// 回収方法が振込で回収口座が設定されていないとき
		case "checkHikiotoshiKouzaNull":
			errorMsg = "口座情報不正"
			break;
		// エラーMsgBoxのクリア
		case "clear":
			errorMsg = ""
			break;
		// 年月チェック
		case "nenngetu":
			errorMsg = "不正年月"
			break;
		// 半角文字列バリデーション
		case "checkCharSingleByte":
			errorMsg = "半角のみ"
			break;
		// 全角文字列バリデーション
		case "checkCharDoubleByte":
			errorMsg = "全角のみ"
			break;
		// 電話番号バリデーション
		case "checkTelNum":
			errorMsg = "半角数字電話"
			break;
		// 半角英数字バリデーション
		case "checkCharAlphabetAndNumerical":
			errorMsg = "半角英数字"
			break;
		// 割引率バリデーション
		case "checkWaribiritu":
			errorMsg = "入力不正"
			break;
		// 金額チェックバリデーション
		case "checkFormatAmount":
			errorMsg = "半角数字のみ"
			break;
		// ３桁小数のみ
		case "checkNiketaSyousuu":
			errorMsg = "２桁小数のみ"
			break;
		// 半角文字列バリデーション
		case "checkCharSingleByteAll":
			errorMsg = "半角のみ"
			break;
		// 不正月
		case "checkMonth":
			errorMsg = "不正月"
			break;
		// 不正日
		case "checkDay":
			errorMsg = "不正日"
			break;
		// 整数
		case "checkSeisuu":
			errorMsg = "整数のみ"
			break;
		// 正は不可
		case "checkSeifuka":
			errorMsg = "正は不可"
			break;
		// 半角カナ
		case "checkHankakuKana":
			errorMsg = "半角カナ"
			break;
		//SBK 0002200057 の対応　wangshuai 20070611 start
		// 無制限不可
		case "checkMuseigenfuka":
			errorMsg = "無制限不可"
			break;
		//1000万円単位
		case "checkSanman":
			errorMsg = "1000万円単位"
			break;
		//100万円単位
		case "checkByakuman":
			errorMsg = "100万円単位"
			break;
		//SBK 0002200057 の対応　wangshuai 20070611 start
		default:
			break;
	}
	// エラーメッセージの表示
	document.all[formObjId].value = errorMsg;
}
/**************************************************************
 * 関数名			：elementToDisabled(form)
 * 引数 (type)		：画面フォームオブジェクト
 * 戻り値			：なし
 * 機能説明			：メイン画面の照会処理の場合、画面のすべて項目はDisableにする
**************************************************************/
function elementToDisabled(form){
	for(i = 0; i < form.length ; i++ ){
		
		if ((form.elements[i].type!="text") && (form.elements[i].type!="hidden") 
				&& (form.elements[i].type!="button") && (form.elements[i].type!="a")) {
			form.elements[i].className = "GEFSReadOnlyField";
			form.elements[i].disabled="true";
		}
		
		if ((form.elements[i].type=="text") && (form.elements[i].className=="")) {
			form.elements[i].className = "GEFSReadOnlyField";
			form.elements[i].readOnly = true;
		}
		
		if ((form.elements[i].type=="text") && (form.elements[i].className=="GEFSDataCurrency")) {
			form.elements[i].className = "GEFSMoney";
			form.elements[i].readOnly = true;
		}
	}
}
/**************************************************************
 * 関数名			：elementToEnabled(form)
 * 引数 (type)		：画面フォームオブジェクト
 * 戻り値			：なし
 * 機能説明			：画面サブミットの時のDisable解除の処理
**************************************************************/
function elementToEnabled(form){
	for(i = 0; i < form.length ; i++ ){
		if(form.elements[i].disabled == true){
			form.elements[i].disabled = false;
		}
	}
}
/*******************************************************************
 * 関数名		：checkPageOver()
 * 引数		：pageOverFlag
 * 戻り値	：
 * 機能説明	：検索結果指定件数オーバー確認
 ********************************************************************/
function checkPageOver(pageOverFlag) { 
	if (pageOverFlag) {
		window.alert("表示最大件数を超えています。指定件数のみ表示されます。");
		return;
	}
}
/*****************************************************************************
 * 関数名			：numCommaDel
 * 引数 (type)		：画面フォームオブジェクト
 * 戻り値			：ret(指定された文字列からカンマを取り除いた文字列を返します。)
 * 機能説明			：非カンマ編集
*****************************************************************************/
function numCommaDel(val) {
    var str = String(val);	// 入力文字列を取得
    var len = str.length;   // 入力文字列長を取得
    var cnt = 0;            // 桁数カウンタをクリア
    var ret = "";             // ワークバッファをクリア
    // レングスがゼロの場合は、即リターン
    if(len == 0) return '';
    // 文字列の最後からループ
    for(i = len - 1;i >= 0;i--) {
        // １文字を取得
        var ch = str.charAt(i);
        // カンマ？
        if(ch == ',') {
            // カンマなら次の文字のチェックへ
            continue;
        }
        // カンマでないならワークバッファへコピー
        ret = ch + ret;
    }
    return ret;
}
/*****************************************************************************
 * 関数名			：displayErrMsgUpRow
 * 引数 (type)		：画面フォームオブジェクト
 * 引数 (formObjId)	：オブジェクトID
 * 戻り値			：なし
 * 機能説明			：動的にエラーTable（TR）を追加する
*****************************************************************************/
function displayErrMsgUpRow(tableObj, errorMessage) {
	var trObj = tableObj.insertRow(0);
	trObj.setAttribute("errorRow","errorRow");
	var tdObj = trObj.insertCell(-1);
	tdObj.colSpan=30;
	tdObj.className = "ErrDataHeader";
	tdObj.innerHTML = "<strong>" + errorMessage + "</strong>";		
}
/*****************************************************************************
 * 関数名			：delErrMsgUpRows
 * 引数 (type)		：なし
 * 戻り値			：なし
 * 機能説明			：動的にエラーTable（TR）を削除する
*****************************************************************************/
function delErrMsgUpRows(tableObj) {
	//業務エラーを削除
	delChildBlock();
	
	if (tableObj == null) {
		return;
	}
	
	var rowCounts = tableObj.rows.length;
	for( var i= rowCounts-1; i>-1; i--) {
		var trObject = tableObj.rows[i];
		if (trObject.getAttribute("errorRow") == "errorRow") {
			var trParent = trObject.parentNode;
			trParent.removeChild(trObject);
		}
	}
}

/**********************************************************************
 * 関数名	：delErrMsgUpRows()
 * 引数		：エラーテーブルID
 * 戻り値	：なし 
 * 機能説明	： エラーメッセージをクリアする。
 **********************************************************************/
function delClientErrMsgUpRows(error) {
	if (typeof(error) != 'undefined') {
		document.getElementById(error).innerHTML = "&nbsp;";
	}	
}

/**************************************************************
 * 関数名		：checkCharAlphabetAndNumerical(word)
 * 引数			：対象文字列(txt)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が、文字種「半角英数字」のみで構成されているかを
 * 				  確認するプログラム。
 *				  半角英数字以外の文字が入力されている場合は、falseを返す。
 **************************************************************/
function checkCharAlphabetAndNumerical(word) {
	return CheckStringData(word, CSD_CHAR_BLOCK_SINGLE_ALPHABET_LOWERCASE | CSD_CHAR_BLOCK_SINGLE_ALPHABET_UPPERCASE | CSD_CHAR_BLOCK_SINGLE_DIGIT);
}
/**************************************************************
 * 関数名		：strConvertUpper(obj)
 * 引数			：フォーム対象
 * 戻り値		：無し
 * 機能説明		：英小文字を大文字にする
 **************************************************************/
function strConvertUpper(obj) {
	obj.value = obj.value.toUpperCase();
}
/**************************************************************
 * 関数名		：pressKeyboard()
 * 引数			：無し
 * 戻り値		：無し
 * 機能説明		：[ENTER]を押下した後、自動クリックを行う。
 **************************************************************/
document.onkeypress=function pressKeyboard() { 
	if(event.keyCode==13){
		var obj = document.all['search'];
		if ((obj != null)&&(obj.type == "button")&&(obj.disabled == false)) {
			obj.focus();
		}
	}
}
/**************************************************************
 * 関数名		：checkDateFromTo(fromDate,toDate)
 * 引数			：From、To日付、flg
 * 戻り値		：無し
 * 機能説明		：日付のFrom、Toのチェック
 * 				：日付は正しい書式(yyyy/mm/dd)
 * 				：checkDateFromTo("2006/12/01","2006/12/01") true
 * 				：checkDateFromTo("2006/12/01","2006/12/02") true
 * 				：checkDateFromTo("2006/12/01","2006/11/30") false
 * 				：checkDateFromTo("2006/12/01","2006/12/01","1") false
 * 				：checkDateFromTo("2006/12/01","2006/12/02","1") true
 * 				：checkDateFromTo("2006/12/01","2006/11/30","1") false
 **************************************************************/
function checkDateFromTo(fromDate,toDate,flg) {
	if ( "" == fromDate || "" == toDate ) { 
		return true; 
	}
	fd = fromDate.split("/");
	td = toDate.split("/");
	for( i = 0 ; i < 3 ; i++ ) {
		if ( eval(fd[i]) < eval(td[i]) ) { 
			return true;
		} else if(eval(fd[i]) > eval(td[i])) {
			return false;
		}
	}
	if (arguments.length == 3) {
		return false
	}

	return true;
}
/**************************************************************
 * 関数名		：checkDecimalEx(inputObj, precisionLen, maxValue)
 * 引数			：入力値、小数桁数、最大値
 * 戻り値		：入力エラー：-1 入力OK：0 最大値より大きい:1
 * 機能説明		：入力値、判断
 * 				：入力可能値：[18],[18.],[.18],[18.18]
 * 				：checkDecimalEx(18.1234,3,100)-->18.123
 **************************************************************/
function checkDecimalEx(inputObj, precisionLen, maxValue) { 
 	var strVal  = inputObj.value;
 	var pattern = /^([0-9]{0,}|[0-9]{0,}[\.][0-9]{1,}|[0-9]{1,}[\.][0-9]{0,})$/;
 	if (pattern.test (strVal)) {
 		var prifix;
		var suffix;
		var dotIndex = strVal.indexOf('.');
		if ( dotIndex <0) {
			prifix=strVal;
			suffix="";
		} else if (dotIndex == 0) {
			prifix = "";
			suffix = strVal.substring(1,strVal.length);
		} else {
			prifix = strVal.substring(0,dotIndex);
			suffix = strVal.substring(dotIndex+1,strVal.length);
		}
		if (prifix.length == 0) {
			prifix = "0";
		} else {
			while(prifix.length>1 && prifix.substring(0,1)=='0') prifix = prifix.substring(1,prifix.length);
		}
		if (suffix.length <= parseInt(precisionLen)) {
			var tmpSuffix = "";
			for(var i=0;i<parseInt(precisionLen)-suffix.length;i++) tmpSuffix += "0";
			suffix += tmpSuffix;
		} else {
			suffix = suffix.substring(0,parseInt(precisionLen));
		}
		strVal = prifix+'.'+suffix;
		if (parseFloat(strVal) <= parseFloat(maxValue)) {
			inputObj.value = strVal;
			return 0;
		} else {
			return 1;
		}
	}else {
		return -1;
	}
}
/**********************************************************************
 * 関数名	：setValueJyoukenn()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	： valueをセット。
 **********************************************************************/
function setValueJyoukenn(formObjId, value) {
	if (formObjId != "" ) {
		checkTextOrSpan(formObjId,value);
	}
}
/**************************************************************
 * 関数名	：checkEntireDate()
 * 引数		：formName ブジェクト
 * 引数		：inYearName 年
 * 引数		：inMonthName 月
 * 引数		：inDayName 日
 * 引数		：errMsgName エラーメッセージ
 * 戻り値	：firstErrPosition エラー
 * 機能説明  ：入力日付が正規の日付かを確認する。
 * 				  もし、正規の日付でない場合はfalseを返す。
 * 				  この関数の引数は、FORMオブジェクトではなく、value値を渡す。
 **************************************************************/
function checkEntireDate(formName,inYearName,inMonthName,inDayName,errMsgName,flg) {
	var start_yearErrFlg = false;
	var start_monthErrFlg = false;
	var start_dateErrFlg = false;
	var firstErrPosition = null;
	//特定場合、99999999は正確日付として処理する。
	if (arguments.length == 6) {
		if (document.forms[formName].elements[inYearName].value == "9999"
				&& document.forms[formName].elements[inMonthName].value == "99"
				&& document.forms[formName].elements[inDayName].value == "99") {
			return firstErrPosition;
		}
	}
	
	if (!checkTextboxNull( document.forms[formName].elements[inYearName])
		&& !checkTextboxNull( document.forms[formName].elements[inMonthName])
		&& !checkTextboxNull( document.forms[formName].elements[inDayName]) ) {
		return firstErrPosition;
	}
	//年
	var Obj = document.forms[formName].elements[inYearName];
	// 半角数字チェック
	if (checkTextboxNull(Obj) &&  !checkCharNumerical(Obj.value)) {
		start_yearErrFlg = true;
		setBackColor(inYearName);
		displayErrMsgOnly('checkCharNumerical',errMsgName);
		if(firstErrPosition == null){
			firstErrPosition = Obj;
		}
	}
	// 桁数チェック
	if (start_yearErrFlg == false) {
		if (Obj.value.length != 4  && Obj.value.length != 0 ) {
			start_yearErrFlg = true
			setBackColor(inYearName);
			displayErrMsgOnly('checkLength4',errMsgName);
	
			if(firstErrPosition == null){
				firstErrPosition = Obj;
			}
		}
	}
	
	//月
	Obj = document.forms[formName].elements[inMonthName];
	// 半角数字チェック
	if (checkTextboxNull(Obj) && !checkCharNumerical(Obj.value)) {
		start_monthErrFlg = true;
		setBackColor(inMonthName);
		displayErrMsgOnly('checkCharNumerical',errMsgName);
		if(firstErrPosition == null){
			firstErrPosition = Obj;
		}
	}
	// 桁数補正（月）
	if (start_monthErrFlg == false) {
		var parseMonth = parseInt(Obj.value, 10);
		if ( parseMonth > 0 && parseMonth < 10 && Obj.value.length == 1 ) {
			Obj.value = '0' + Obj.value;
		}
	}
	//桁数チェック
	if (start_monthErrFlg == false) {
		if (Obj.value.length != 2 && Obj.value.length != 0 ) {
			start_monthErrFlg = true;
			setBackColor(inMonthName);
			displayErrMsgOnly('checkLength2',errMsgName);
			if(firstErrPosition == null){
				firstErrPosition = Obj;
			}
		}
	}
	//日
	Obj = document.forms[formName].elements[inDayName];
	// 半角数字チェック
	if (checkTextboxNull(Obj) && !checkCharNumerical(Obj.value)) {
		start_dateErrFlg = true;
		setBackColor(inDayName);
		displayErrMsgOnly('checkCharNumerical',errMsgName);
		if(firstErrPosition == null){
			firstErrPosition = Obj;
		}
	}
	if (start_dateErrFlg == false){
		// 桁数補正（日）
		var parseDate = parseInt(Obj.value, 10);
		if ( parseDate > 0 && parseDate < 10 && Obj.value.length == 1 ) {
			Obj.value = '0' + Obj.value;
		}
	}
	// 桁数チェック
	if (start_dateErrFlg == false){
		if (Obj.value.length != 2 && Obj.value.length != 0 ) {
			start_dateErrFlg = true;
			setBackColor(inDayName);
			displayErrMsgOnly('checkLength2',errMsgName);
			if(firstErrPosition == null){
				firstErrPosition = Obj;
			}
		}
	}

	// 不正日付チェック	
	if (firstErrPosition == null) {
		if (!checkCorrectDate(document.forms[formName].elements[inYearName].value, document.forms[formName].elements[inMonthName].value, document.forms[formName].elements[inDayName].value)) {
			setBackColor(inYearName);
			setBackColor(inMonthName);
			setBackColor(inDayName);
			displayErrMsgOnly('kaishuuKijitsu',errMsgName);		
			if(firstErrPosition == null){
				firstErrPosition = document.forms[formName].elements[inYearName];
			}
		}
	}

	// 戻り値
	return firstErrPosition;
}
/*****************************************************************************
 * 関数名			：delChildBlock(obj)
 * 引数 (type)		：なし
 * 戻り値			：なし
 * 機能説明			：業務エラーを削除する。
*****************************************************************************/
function delChildBlock(obj) {
	if (arguments.length == 0) {
		//引数が指定しない時、業務エラーをクリア
		obj = "obj_valitation_error";
	}
	var obj_valitation = document.getElementById(obj);
	if (obj_valitation != null) {
		var obj_parent = obj_valitation.parentNode;
		obj_parent.removeChild(obj_valitation);
	}
}
/**********************************************************************
 * 関数名	：objToDisableOrReadOnly()
 * 引数		：なし
 * 戻り値	：なし 
 * 機能説明	：画面の項目をReadOnly or Disabledにする。
 **********************************************************************/
function objToDisableOrReadOnly(obj){
	if (obj.style != null) {
		setColorOffReadOnly(obj);
		if ((obj.type != "text") && (obj.type != "button") && (obj.type != "a")) {
			obj.disabled = "true";
		}
	
		if (obj.type == "text") {
			obj.readOnly = true;
		}
	} else {
		if ((obj.type != "text") && (obj.type != "button") && (obj.type != "a")) {
			obj.className = "GEFSReadOnlyField";
			obj.disabled = "true";
		}
		
		if ((obj.type == "text") && (obj.className != "GEFSDataCurrency")) {
			obj.className = "GEFSReadOnlyField";
			obj.readOnly = true;
		}
		
		if ((obj.type == "text") && (obj.className == "GEFSDataCurrency")) {
			obj.className = "GEFSMoney";
			obj.readOnly = true;
		}
	}
}
/**********************************************************************
 * 関数名	：checkMonth()
 * 引数		：月
 * 戻り値	：1～12　true、以外　false
 * 機能説明	：日付の月をチェック
 **********************************************************************/
function checkMonth(word) {
	if (!checkCharNumerical(word)) {
		return false;
	}
	if (eval(word) < 1 || eval(word) > 12) {
		return false;
	}
	return true;
}
/**********************************************************************
 * 関数名	：checkDay()
 * 引数		：月
 * 戻り値	：1～31,99　true、以外　false
 * 機能説明	：日付の日をチェック
 **********************************************************************/
function checkDay(word) {
	if (!checkCharNumerical(word)) {
		return false;
	}
	if (eval(word) < 1 || (eval(word) > 31 && eval(word) != 99) ) {
		return false;
	}
	return true;
}
/**************************************************************
 * 関数名		：checkCharAlphabetAndNumerical(word)
 * 引数			：対象文字列(txt)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が、文字種「半角英数字」、「" "」のみで構成されているかを
 * 				  確認するプログラム。
 *				  半角英数字以外の文字が入力されている場合は、falseを返す。
 **************************************************************/
function checkCharAlphabetAndNumericalAndSpace(str) {
	var checkStr = "";
	var spa=/\040/g;
	checkStr = str.replace(spa,"");
	return checkCharAlphabetAndNumerical(checkStr);
}
//自動計算　start　20070913
/**********************************************************************
 * 関数名	：popUpRmiWindow()
 * 引数		：URL, window width, window height, toolbar's bool, 
 *			locator's bool, status bar's bool, scroll bar's bool, menu's bool, resize's bool,decodeMode
 * 戻り値	：無し
 * 機能説明	：ポップアップウィンドウを開くための関数
 **********************************************************************/
function popUpRmiWindow(Aurl,Awidth,Aheight,Atoolbar,Alocation,Astatus,Ascroll,Amenu,Aresize,AscreenX,AscreenY,decodeMode){
	Astr = "width=" + Awidth;			// Window Width
	Astr+= ",height=" + Aheight;		// WIndow Height
	if(Atoolbar)Astr+= ",toolbar";		// Toolbar's bool(1:Yes, 0:No)
	if(Alocation)Astr+= ",location";	// Locator's bool(1:Yes, 0:No)
	if(Astatus)Astr+= ",status";		// Status bar's bool(1:Yes, 0:No)
	if(Ascroll)Astr+= ",scrollbars";	// Scroll bar's bool(1:Yes, 0:No)
	if(Amenu)Astr+= ",menubar";			// Menu bar's bool(1:Yes, 0:No)
	if(Aresize)Astr+= ",resizable";		// Resize's bool(1:Yes, 0:No)

	// ポップアップの表示位置を制御したい場合は最後の引数二つで位置を指定する
	// 指定しない場合は、デフォルト値をセットする
    if (arguments.length == 11 || arguments.length == 12) {
		Astr+= ",left=" + AscreenX;	// left	
		Astr+= ",top=" + AscreenY;	// top
    } else {
		Astr+= ",left=100";			// left
		Astr+= ",top=100";			// top
	}
    if (arguments.length == 12) {
		document.all.popUpModeFlg.value = decodeMode;
    }
	subWin = window.open(Aurl,"RmiErrorPage",Astr);	// Linked URL, Name(RmiErrorPage, set by own jsp), Width&Height
}
//自動計算　end　20070913

/**********************************************************************
* 関数名	delSpace()
* 引数		：arg 
*             
* 戻り値	：スペースを削除したarg 
* 機能説明	： スペースを削除する。
*         例： delSpace(" 111 222 333 ") ⇒111222333
*         例： delSpace(" 111222333 ") 　⇒111222333
*         例： delSpace(" 111222333")　　⇒111222333
*         例： delSpace("111222333　")　　⇒111222333
**********************************************************************/		
function delSpace(arg) {
	if (arg != null) {
		while(arg.length > 0 && (arg.indexOf("　") != -1 || arg.indexOf(" ") != -1)) {
			arg = arg.replace("　","");
			arg = arg.replace(" ","");
		}	
	}
	return arg;
}

//***** 西暦→和暦変換 ******
function getDateWareki(date){
	if (date == null) return "";
	if (date == "0") return "";
	if (date == "") return "";
	if (date.substring(0,1)=="M") return date;
	if (date.substring(0,1)=="T") return date;
	if (date.substring(0,1)=="S") return date;
	if (date.substring(0,1)=="H") return date;
	if (date.substring(0,1)=="R") return date;	//2019/03 add by ShanYi for 年号変更
	var SeirekiNen = date.toString().substring(0,4);    // 西暦年
	var WarekiTuki = date.toString().substring(4,6);    // 月
	var WarekiNichi = date.toString().substring(6,8);    // 月
	var Nengou = "";    // 年号
	var date_after = "";

	if(date < 18680900){
		//ERROR メッセージ。（明治以前はエラーとする！）
		var applet = null;	// ClientShuPro
		applet = top.message.document.mcom;
		applet.clearErrorMessage();
		applet.showDirectErrorMessage('E0062','入力項目に誤りがあります。再入力して下さい');
	}else if (18680908 <= date && 19120730 > date){
		//明治(18680908～)
		Nengou = "M";
		var WarekiNen = SeirekiNen - 1867;    // 和暦年
		if (WarekiNen < 10){
			date_after = Nengou  + "0" + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}else{
			date_after = Nengou  + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}

	}else if (19120730 <= date && 19261225 > date){
		//大正(19120730～)
		Nengou = "T";
		var WarekiNen = SeirekiNen - 1911;    // 和暦年
		if (WarekiNen < 10){
			date_after = Nengou  + "0" + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}else{
			date_after = Nengou  + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}

	}else if (19261225 <= date && 19890107 > date){
		//昭和(19261225～)
		Nengou = "S";
		var WarekiNen = SeirekiNen - 1925;    // 和暦年
		if (WarekiNen < 10){
			date_after = Nengou  + "0" + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}else{
			date_after = Nengou  + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}
		
	}else if (19890107 <= date && 20190501 > date){	//2019/03 mod by ShanYi for 年号変更
		//平成(198901～20190430)
		Nengou = "H";
		var WarekiNen = SeirekiNen - 1988;    // 和暦年
		if (WarekiNen < 10){
			date_after = Nengou  + "0" + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}else{
			date_after = Nengou  + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}
	//2019/03 add by ShanYi for 年号変更 start
	}else if (20190501 <= date){
		//令和(20190501～)
		Nengou = "R";
		var WarekiNen = SeirekiNen - 2018;    // 和暦年
		if (WarekiNen < 10){
			date_after = Nengou  + "0" + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}else{
			date_after = Nengou  + WarekiNen + "/"  + WarekiTuki + "/" + WarekiNichi;
		}
	//2019/03 add by ShanYi for 年号変更 end
	}
	return date_after;
}

// 和暦→西暦変換
function chgWarekiToSeireki(obj){
	var seireki = obj;
	try{
		var MEIJI = 1867;		// 明治
		var TAISHO = 1911;		// 大正
		var SHOWA = 1925;		// 昭和
		var HEISEI = 1988;		// 平成
		var REIWA = 2018;		// 令和		//2019/03 add by ShanYi for 年号変更
		
		var NENGO = obj.substring(0,1);
		var NEN = obj.substring(1,3);
		var MD = obj.substring(3,7);

		if( NENGO == "M" ){
			seireki = ( parseInt( MEIJI ) + parseInt( NEN ) ).toString() + MD;
		}else if( NENGO == "T" ){
			seireki = ( parseInt( TAISHO ) + parseInt( NEN ) ).toString() + MD;
		}else if( NENGO == "S" ){
			seireki = ( parseInt( SHOWA ) + parseInt( NEN ) ).toString() + MD;
		}else if( NENGO == "H" ){
			seireki = ( parseInt( HEISEI ) + parseInt( NEN ) ).toString() + MD;
		//2019/03 add by ShanYi for 年号変更 start
		}else if( NENGO == "R" ){
			seireki = ( parseInt( REIWA ) + parseInt( NEN ) ).toString() + MD;
		//2019/03 add by ShanYi for 年号変更 end
		}
	}catch(e){
	}
	return seireki;
}

function closeAllSubWin() {
	
	//win1
	if (jsCloseChildWindow(jsVarChildWindow) == null) {
		jsVarChildWindow = window.open("","jsVarChildWindow",'height=10, width=10, top=0, left=7000, toolbar=no, menubar=no, scrollbars=no,resizable=yes,location=no, status=no');
		jsVarChildWindow.close();
	}
	
	//win2
	if(jsCloseChildWindow(jsVarChildWindow2) == null) {
		jsVarChildWindow2 = window.open("","jsVarChildWindow2",'height=10, width=10, top=0, left=7000, toolbar=no, menubar=no, scrollbars=no,resizable=yes,location=no, status=no');
		jsVarChildWindow2.close();
	}

	//close multip subWin
	if (subWinList.length > 0) {
		for (var i =0;i<subWinList.length;i++) {
			jsCloseChildWindow(subWinList[i]);
		}		
	}		
					
}

function closeSubWin() {
	jsCloseChildWindow(jsVarChildWindow3);
}

function jsCloseChildWindow(jsChildWin){
	if(jsChildWin==null)return null;
	jsChildWin.close();
	jsChildWin=null;
}

/********************************************************************************/
/*
/*
/********************************************************************************/
//**    UNICODE中に半角文字と全角文字の対照テーブル　ONE　*/
var BDictionary = new Array( new Array( 0x0020,0x3000),          //         :  　
                        new Array( 0x0021,0xff01 ),          //      !  :  ！

                        new Array( 0x0022,0x2033 ),          //      "  :  ″
                        new Array( 0x0023,0xff03 ),          //      #  :  ＃

                        new Array( 0x0024,0xff04 ),          //      $  :  ＄

                        new Array( 0x0025,0xff05 ),          //      %  :  ％

                        new Array( 0x0026,0xff06 ),          //      &  :  ＆

                        new Array( 0x0027,0x2019 ),          //      '  :  ’

                        new Array( 0x0028,0xff08 ),          //      (  :  （

                        new Array( 0x0029,0xff09 ),          //      )  :  ）

                        new Array( 0x002a,0xff0a ),          //      *  :  ＊

                        new Array( 0x002b,0xff0b ),          //      +  :  ＋

                        new Array( 0x002c,0xff0c ),          //      ,  :  ，

                        new Array( 0x002d,0xff0d ),          //      -  :  －

                        new Array( 0x002e,0xff0e ),          //      .  :  ．

                        new Array( 0x002f,0xff0f ),          //      /  :  ／

                        new Array( 0x0030,0xff10 ),          //      0  :  ０

                        new Array( 0x0031,0xff11 ),          //      1  :  １

                        new Array( 0x0032,0xff12 ),          //      2  :  ２

                        new Array( 0x0033,0xff13 ),          //      3  :  ３

                        new Array( 0x0034,0xff14 ),          //      4  :  ４

                        new Array( 0x0035,0xff15 ),          //      5  :  ５

                        new Array( 0x0036,0xff16 ),          //      6  :  ６

                        new Array( 0x0037,0xff17 ),          //      7  :  ７

                        new Array( 0x0038,0xff18 ),          //      8  :  ８

                        new Array( 0x0039,0xff19 ),          //      9  :  ９

                        new Array( 0x003a,0xff1a ),          //      :  :  ：

                        new Array( 0x003b,0xff1b ),          //      ;  :  ；

                        new Array( 0x003c,0xff1c ),          //      <  :  ＜

                        new Array( 0x003d,0xff1d ),          //      =  :  ＝

                        new Array( 0x003e,0xff1e ),          //      >  :  ＞

                        new Array( 0x003f,0xff1f ),          //      ?  :  ？

                        new Array( 0x0040,0xff20 ),          //      @  :  ＠
                        new Array( 0x0041,0xff21 ),          //      A  :  Ａ
                        new Array( 0x0042,0xff22 ),          //      B  :  Ｂ
                        new Array( 0x0043,0xff23 ),          //      C  :  Ｃ
                        new Array( 0x0044,0xff24 ),          //      D  :  Ｄ
                        new Array( 0x0045,0xff25 ),          //      E  :  Ｅ
                        new Array( 0x0046,0xff26 ),          //      F  :  Ｆ
                        new Array( 0x0047,0xff27 ),          //      G  :  Ｇ
                        new Array( 0x0048,0xff28 ),          //      H  :  Ｈ
                        new Array( 0x0049,0xff29 ),          //      I  :  Ｉ
                        new Array( 0x004a,0xff2a ),          //      J  :  Ｊ
                        new Array( 0x004b,0xff2b ),          //      K  :  Ｋ
                        new Array( 0x004c,0xff2c ),          //      L  :  Ｌ
                        new Array( 0x004d,0xff2d ),          //      M  :  Ｍ
                        new Array( 0x004e,0xff2e ),          //      N  :  Ｎ
                        new Array( 0x004f,0xff2f ),          //      O  :  Ｏ
                        new Array( 0x0050,0xff30 ),          //      P  :  Ｐ
                        new Array( 0x0051,0xff31 ),          //      Q  :  Ｑ
                        new Array( 0x0052,0xff32 ),          //      R  :  Ｒ
                        new Array( 0x0053,0xff33 ),          //      S  :  Ｓ
                        new Array( 0x0054,0xff34 ),          //      T  :  Ｔ
                        new Array( 0x0055,0xff35 ),          //      U  :  Ｕ
                        new Array( 0x0056,0xff36 ),          //      V  :  Ｖ
                        new Array( 0x0057,0xff37 ),          //      W  :  Ｗ
                        new Array( 0x0058,0xff38 ),          //      X  :  Ｘ
                        new Array( 0x0059,0xff39 ),          //      Y  :  Ｙ
                        new Array( 0x005a,0xff3a ),          //      Z  :  Ｚ
                        new Array( 0x005b,0xff3b ),          //      [  :  ［
                        new Array( 0x005c,0xff3c ),          //      \  :  ＼
                        new Array( 0x005d,0xff3d ),          //      ]  :  ］
                        new Array( 0x005e,0xff3e ),          //      ^  :  ＾
                        new Array( 0x005f,0xff3f ),          //      _  :  ＿
                        new Array( 0x0060,0xff40 ),          //      `  :  ｀
                        new Array( 0x0061,0xff41 ),          //      a  :  ａ

                        new Array( 0x0062,0xff42 ),          //      b  :  ｂ

                        new Array( 0x0063,0xff43 ),          //      c  :  ｃ

                        new Array( 0x0064,0xff44 ),          //      d  :  ｄ

                        new Array( 0x0065,0xff45 ),          //      e  :  ｅ

                        new Array( 0x0066,0xff46 ),          //      f  :  ｆ

                        new Array( 0x0067,0xff47 ),          //      g  :  ｇ

                        new Array( 0x0068,0xff48 ),          //      h  :  ｈ

                        new Array( 0x0069,0xff49 ),          //      i  :  ｉ

                        new Array( 0x006a,0xff4a ),          //      j  :  ｊ

                        new Array( 0x006b,0xff4b ),          //      k  :  ｋ

                        new Array( 0x006c,0xff4c ),          //      l  :  ｌ

                        new Array( 0x006d,0xff4d ),          //      m  :  ｍ

                        new Array( 0x006e,0xff4e ),          //      n  :  ｎ

                        new Array( 0x006f,0xff4f ),          //      o  :  ｏ

                        new Array( 0x0070,0xff50 ),          //      p  :  ｐ

                        new Array( 0x0071,0xff51 ),          //      q  :  ｑ

                        new Array( 0x0072,0xff52 ),          //      r  :  ｒ

                        new Array( 0x0073,0xff53 ),          //      s  :  ｓ

                        new Array( 0x0074,0xff54 ),          //      t  :  ｔ

                        new Array( 0x0075,0xff55 ),          //      u  :  ｕ

                        new Array( 0x0076,0xff56 ),          //      v  :  ｖ

                        new Array( 0x0077,0xff57 ),          //      w  :  ｗ

                        new Array( 0x0078,0xff58 ),          //      x  :  ｘ

                        new Array( 0x0079,0xff59 ),          //      y  :  ｙ

                        new Array( 0x007a,0xff5a ),          //      z  :  ｚ

                        new Array( 0x007b,0xff5b ),          //      {  :  ｛

                        new Array( 0x007c,0xff5c ),          //      |  :  ｜

                        new Array( 0x007d,0xff5d ),          //      }  :  ｝

                        new Array( 0x007e,0xff5e ),          //      ~  :  ～

                        new Array( 0xff61,0x3002 ),          //      ｡  :  。

                        new Array( 0xff62,0x300c ),          //      ｢  :  「

                        new Array( 0xff63,0x300d ),          //      ｣  :  」

                        new Array( 0xff64,0x3001 ),          //      ､  :  、

                        new Array( 0xff65,0x30fb ),          //      ･  :  ・
                        new Array( 0xff66,0x30f2 ),          //      ｦ  :  ヲ
                        new Array( 0xff67,0x30a1 ),          //      ｧ  :  ァ
                        new Array( 0xff68,0x30a3 ),          //      ｨ  :  ィ
                        new Array( 0xff69,0x30a5 ),          //      ｩ  :  ゥ
                        new Array( 0xff6a,0x30a7 ),          //      ｪ  :  ェ
                        new Array( 0xff6b,0x30a9 ),          //      ｫ  :  ォ
                        new Array( 0xff6c,0x30e3 ),          //      ｬ  :  ャ
                        new Array( 0xff6d,0x30e5 ),          //      ｭ  :  ュ
                        new Array( 0xff6e,0x30e7 ),          //      ｮ  :  ョ
                        new Array( 0xff6f,0x30c3 ),          //      ｯ  :  ッ

                        new Array( 0xff70,0x30fc ),          //      ｰ  :  ー
                        new Array( 0xff71,0x30a2 ),          //      ｱ  :  ア
                        new Array( 0xff72,0x30a4 ),          //      ｲ  :  イ
                        new Array( 0xff73,0x30a6 ),          //      ｳ  :  ウ
                        new Array( 0xff74,0x30a8 ),          //      ｴ  :  エ
                        new Array( 0xff75,0x30aa ),          //      ｵ  :  オ
                        new Array( 0xff76,0x30ab ),          //      ｶ  :  カ
                        new Array( 0xff77,0x30ad ),          //      ｷ  :  キ
                        new Array( 0xff78,0x30af ),          //      ｸ  :  ク
                        new Array( 0xff79,0x30b1 ),          //      ｹ  :  ケ
                        new Array( 0xff7a,0x30b3 ),          //      ｺ  :  コ
                        new Array( 0xff7b,0x30b5 ),          //      ｻ  :  サ
                        new Array( 0xff7c,0x30b7 ),          //      ｼ  :  シ
                        new Array( 0xff7d,0x30b9 ),          //      ｽ  :  ス
                        new Array( 0xff7e,0x30bb ),          //      ｾ  :  セ
                        new Array( 0xff7f,0x30bd ),          //      ｿ  :  ソ
                        new Array( 0xff80,0x30bf ),          //      ﾀ  :  タ
                        new Array( 0xff81,0x30c1 ),          //      ﾁ  :  チ

                        new Array( 0xff82,0x30c4 ),          //      ﾂ  :  ツ

                        new Array( 0xff83,0x30c6 ),          //      ﾃ  :  テ

                        new Array( 0xff84,0x30c8 ),          //      ﾄ  :  ト

                        new Array( 0xff85,0x30ca ),          //      ﾅ  :  ナ

                        new Array( 0xff86,0x30cb ),          //      ﾆ  :  ニ

                        new Array( 0xff87,0x30cc ),          //      ﾇ  :  ヌ

                        new Array( 0xff88,0x30cd ),          //      ﾈ  :  ネ

                        new Array( 0xff89,0x30ce ),          //      ﾉ  :  ノ

                        new Array( 0xff8a,0x30cf ),          //      ﾊ  :  ハ

                        new Array( 0xff8b,0x30d2 ),          //      ﾋ  :  ヒ

                        new Array( 0xff8c,0x30d5 ),          //      ﾌ  :  フ

                        new Array( 0xff8d,0x30d8 ),          //      ﾍ  :  ヘ

                        new Array( 0xff8e,0x30db ),          //      ﾎ  :  ホ

                        new Array( 0xff8f,0x30de ),          //      ﾏ  :  マ

                        new Array( 0xff90,0x30df ),          //      ﾐ  :  ミ

                        new Array( 0xff91,0x30e0 ),          //      ﾑ  :  ム
                        new Array( 0xff92,0x30e1 ),          //      ﾒ  :  メ
                        new Array( 0xff93,0x30e2 ),          //      ﾓ  :  モ
                        new Array( 0xff94,0x30e4 ),          //      ﾔ  :  ヤ
                        new Array( 0xff95,0x30e6 ),          //      ﾕ  :  ユ
                        new Array( 0xff96,0x30e8 ),          //      ﾖ  :  ヨ
                        new Array( 0xff97,0x30e9 ),          //      ﾗ  :  ラ
                        new Array( 0xff98,0x30ea ),          //      ﾘ  :  リ
                        new Array( 0xff99,0x30eb ),          //      ﾙ  :  ル
                        new Array( 0xff9a,0x30ec ),          //      ﾚ  :  レ
                        new Array( 0xff9b,0x30ed ),          //      ﾛ  :  ロ
                        new Array( 0xff9c,0x30ef ),          //      ﾜ  :  ワ
                        new Array( 0xff9d,0x30f3 ),          //      ﾝ  :  ン
                        new Array( 0xff9e,0x309b ),          //      ﾞ  :  ゛

                        new Array( 0xff9f,0x309c ) );        //      ﾟ  :  ゜

/** UNICODE中に半角文字と全角文字の対照テーブル　TWO　*/
var DbDictionary = new Array( new Array( 0x2010,0x002d ),          //      ‐  :  -
                        new Array( 0x2015,0x002d ),          //      ー  :  -
						new Array( 0x2019,0x0027 ),          //      ’  :  '
        				new Array( 0x2033,0x0022 ),          //      ″  :  "
                        new Array( 0x3000,0x0020 ),          //      　  :
                        new Array( 0x3001,0xff64 ),          //      、  :  ､
                        new Array( 0x3002,0xff61 ),          //      。  :  ｡
                        new Array( 0x300c,0xff62 ),          //      「  :  ｢
                        new Array( 0x300d,0xff63 ),          //      」  :  ｣
                        new Array( 0x309b,0xff9e ),          //      ゛  :  ﾞ

                        new Array( 0x309c,0xff9f ),          //      ゜  :  ﾟ

                        new Array( 0x30a1,0xff67 ),          //      ァ  :  ｧ
                        new Array( 0x30a2,0xff71 ),          //      ア  :  ｱ
                        new Array( 0x30a3,0xff68 ),          //      ィ  :  ｨ
                        new Array( 0x30a4,0xff72 ),          //      イ  :  ｲ
                        new Array( 0x30a5,0xff69 ),          //      ゥ  :  ｩ
                        new Array( 0x30a6,0xff73 ),          //      ウ  :  ｳ
                        new Array( 0x30a7,0xff6a ),          //      ェ  :  ｪ
                        new Array( 0x30a8,0xff74 ),          //      エ  :  ｴ
                        new Array( 0x30a9,0xff6b ),          //      ォ  :  ｫ
                        new Array( 0x30aa,0xff75 ),          //      オ  :  ｵ
                        new Array( 0x30ab,0xff76 ),          //      カ  :  ｶ
                        new Array( 0x30ad,0xff77 ),          //      キ  :  ｷ
                        new Array( 0x30af,0xff78 ),          //      ク  :  ｸ
                        new Array( 0x30b1,0xff79 ),          //      ケ  :  ｹ
                        new Array( 0x30b3,0xff7a ),          //      コ  :  ｺ
                        new Array( 0x30b5,0xff7b ),          //      サ  :  ｻ
                        new Array( 0x30b7,0xff7c ),          //      シ  :  ｼ
                        new Array( 0x30b9,0xff7d ),          //      ス  :  ｽ
                        new Array( 0x30bb,0xff7e ),          //      セ  :  ｾ
                        new Array( 0x30bd,0xff7f ),          //      ソ  :  ｿ
                        new Array( 0x30bf,0xff80 ),          //      タ  :  ﾀ
                        new Array( 0x30c1,0xff81 ),          //      チ  :  ﾁ

                        new Array( 0x30c3,0xff6f ),          //      ッ  :  ｯ
                        new Array( 0x30c4,0xff82 ),          //      ツ  :  ﾂ

                        new Array( 0x30c6,0xff83 ),          //      テ  :  ﾃ

                        new Array( 0x30c8,0xff84 ),          //      ト  :  ﾄ

                        new Array( 0x30ca,0xff85 ),          //      ナ  :  ﾅ

                        new Array( 0x30cb,0xff86 ),          //      ニ  :  ﾆ

                        new Array( 0x30cc,0xff87 ),          //      ヌ  :  ﾇ

                        new Array( 0x30cd,0xff88 ),          //      ネ  :  ﾈ

                        new Array( 0x30ce,0xff89 ),          //      ノ  :  ﾉ

                        new Array( 0x30cf,0xff8a ),          //      ハ  :  ﾊ

                        new Array( 0x30d2,0xff8b ),          //      ヒ  :  ﾋ

                        new Array( 0x30d5,0xff8c ),          //      フ  :  ﾌ

                        new Array( 0x30d8,0xff8d ),          //      ヘ  :  ﾍ

                        new Array( 0x30db,0xff8e ),          //      ホ  :  ﾎ

                        new Array( 0x30de,0xff8f ),          //      マ  :  ﾏ

                        new Array( 0x30df,0xff90 ),          //      ミ  :  ﾐ

                        new Array( 0x30e0,0xff91 ),          //      ム  :  ﾑ

                        new Array( 0x30e1,0xff92 ),          //      メ  :  ﾒ

                        new Array( 0x30e2,0xff93 ),          //      モ  :  ﾓ

                        new Array( 0x30e3,0xff6c ),          //      ャ  :  ｬ
                        new Array( 0x30e4,0xff94 ),          //      ヤ  :  ﾔ

                        new Array( 0x30e5,0xff6d ),          //      ュ  :  ｭ
                        new Array( 0x30e6,0xff95 ),          //      ユ  :  ﾕ

                        new Array( 0x30e7,0xff6e ),          //      ョ  :  ｮ
                        new Array( 0x30e8,0xff96 ),          //      ヨ  :  ﾖ

                        new Array( 0x30e9,0xff97 ),          //      ラ  :  ﾗ

                        new Array( 0x30ea,0xff98 ),          //      リ  :  ﾘ

                        new Array( 0x30eb,0xff99 ),          //      ル  :  ﾙ

                        new Array( 0x30ec,0xff9a ),          //      レ  :  ﾚ

                        new Array( 0x30ed,0xff9b ),          //      ロ  :  ﾛ

                        new Array( 0x30ef,0xff9c ),          //      ワ  :  ﾜ

                        new Array( 0x30f2,0xff66 ),          //      ヲ  :  ｦ
                        new Array( 0x30f3,0xff9d ),          //      ン  :  ﾝ

                        new Array( 0x30fb,0xff65 ),          //      ・  :  ･
                        new Array( 0x30fc,0xff70 ),          //      ー  :  ｰ
                        new Array( 0xff01,0x0021 ),          //      ！  :  !
                        new Array( 0xff03,0x0023 ),          //      ＃  :  #
                        new Array( 0xff04,0x0024 ),          //      ＄  :  $
                        new Array( 0xff05,0x0025 ),          //      ％  :  %
                        new Array( 0xff06,0x0026 ),          //      ＆  :  &
                        new Array( 0xff08,0x0028 ),          //      （  :  (
                        new Array( 0xff09,0x0029 ),          //      ）  :  )
                        new Array( 0xff0a,0x002a ),          //      ＊  :  *
                        new Array( 0xff0b,0x002b ),          //      ＋  :  +
                        new Array( 0xff0c,0x002c ),          //      ，  :  ,
                        new Array( 0xff0d,0x002d ),          //      －  :  -
                        new Array( 0xff0e,0x002e ),          //      ．  :  .
                        new Array( 0xff0f,0x002f ),          //      ／  :  /
                        new Array( 0xff10,0x0030 ),          //      ０  :  0
                        new Array( 0xff11,0x0031 ),          //      １  :  1
                        new Array( 0xff12,0x0032 ),          //      ２  :  2
                        new Array( 0xff13,0x0033 ),          //      ３  :  3
                        new Array( 0xff14,0x0034 ),          //      ４  :  4
                        new Array( 0xff15,0x0035 ),          //      ５  :  5
                        new Array( 0xff16,0x0036 ),          //      ６  :  6
                        new Array( 0xff17,0x0037 ),          //      ７  :  7
                        new Array( 0xff18,0x0038 ),          //      ８  :  8
                        new Array( 0xff19,0x0039 ),          //      ９  :  9
                        new Array( 0xff1a,0x003a ),          //      ：  :  :
                        new Array( 0xff1b,0x003b ),          //      ；  :  ;
                        new Array( 0xff1c,0x003c ),          //      ＜  :  <
                        new Array( 0xff1d,0x003d ),          //      ＝  :  =
                        new Array( 0xff1e,0x003e ),          //      ＞  :  >
                        new Array( 0xff1f,0x003f ),          //      ？  :  ?
                        new Array( 0xff20,0x0040 ),          //      ＠  :  @
                        new Array( 0xff21,0x0041 ),          //      Ａ  :  A
                        new Array( 0xff22,0x0042 ),          //      Ｂ  :  B
                        new Array( 0xff23,0x0043 ),          //      Ｃ  :  C
                        new Array( 0xff24,0x0044 ),          //      Ｄ  :  D
                        new Array( 0xff25,0x0045 ),          //      Ｅ  :  E
                        new Array( 0xff26,0x0046 ),          //      Ｆ  :  F
                        new Array( 0xff27,0x0047 ),          //      Ｇ  :  G
                        new Array( 0xff28,0x0048 ),          //      Ｈ  :  H
                        new Array( 0xff29,0x0049 ),          //      Ｉ  :  I
                        new Array( 0xff2a,0x004a ),          //      Ｊ  :  J
                        new Array( 0xff2b,0x004b ),          //      Ｋ  :  K
                        new Array( 0xff2c,0x004c ),          //      Ｌ  :  L
                        new Array( 0xff2d,0x004d ),          //      Ｍ  :  M
                        new Array( 0xff2e,0x004e ),          //      Ｎ  :  N
                        new Array( 0xff2f,0x004f ),          //      Ｏ  :  O
                        new Array( 0xff30,0x0050 ),          //      Ｐ  :  P
                        new Array( 0xff31,0x0051 ),          //      Ｑ  :  Q
                        new Array( 0xff32,0x0052 ),          //      Ｒ  :  R
                        new Array( 0xff33,0x0053 ),          //      Ｓ  :  S
                        new Array( 0xff34,0x0054 ),          //      Ｔ  :  T
                        new Array( 0xff35,0x0055 ),          //      Ｕ  :  U
                        new Array( 0xff36,0x0056 ),          //      Ｖ  :  V
                        new Array( 0xff37,0x0057 ),          //      Ｗ  :  W
                        new Array( 0xff38,0x0058 ),          //      Ｘ  :  X
                        new Array( 0xff39,0x0059 ),          //      Ｙ  :  Y
                        new Array( 0xff3a,0x005a ),          //      Ｚ  :  Z
                        new Array( 0xff3b,0x005b ),          //      ［  :  [
                        new Array( 0xff3c,0x005c ),          //      ＼  :  \
                        new Array( 0xff3d,0x005d ),          //      ］  :  ]
                        new Array( 0xff3e,0x005e ),          //      ＾  :  ^
                        new Array( 0xff3f,0x005f ),          //      ＿  :  _
                        new Array( 0xff40,0x0060 ),          //      ｀  :  `
                        new Array( 0xff41,0x0061 ),          //      ａ  :  a
                        new Array( 0xff42,0x0062 ),          //      ｂ  :  b
                        new Array( 0xff43,0x0063 ),          //      ｃ  :  c
                        new Array( 0xff44,0x0064 ),          //      ｄ  :  d
                        new Array( 0xff45,0x0065 ),          //      ｅ  :  e
                        new Array( 0xff46,0x0066 ),          //      ｆ  :  f
                        new Array( 0xff47,0x0067 ),          //      ｇ  :  g
                        new Array( 0xff48,0x0068 ),          //      ｈ  :  h
                        new Array( 0xff49,0x0069 ),          //      ｉ  :  i
                        new Array( 0xff4a,0x006a ),          //      ｊ  :  j
                        new Array( 0xff4b,0x006b ),          //      ｋ  :  k
                        new Array( 0xff4c,0x006c ),          //      ｌ  :  l
                        new Array( 0xff4d,0x006d ),          //      ｍ  :  m
                        new Array( 0xff4e,0x006e ),          //      ｎ  :  n
                        new Array( 0xff4f,0x006f ),          //      ｏ  :  o
                        new Array( 0xff50,0x0070 ),          //      ｐ  :  p
                        new Array( 0xff51,0x0071 ),          //      ｑ  :  q
                        new Array( 0xff52,0x0072 ),          //      ｒ  :  r
                        new Array( 0xff53,0x0073 ),          //      ｓ  :  s
                        new Array( 0xff54,0x0074 ),          //      ｔ  :  t
                        new Array( 0xff55,0x0075 ),          //      ｕ  :  u
                        new Array( 0xff56,0x0076 ),          //      ｖ  :  v
                        new Array( 0xff57,0x0077 ),          //      ｗ  :  w
                        new Array( 0xff58,0x0078 ),          //      ｘ  :  x
                        new Array( 0xff59,0x0079 ),          //      ｙ  :  y
                        new Array( 0xff5a,0x007a ),          //      ｚ  :  z
                        new Array( 0xff5b,0x007b ),          //      ｛  :  {
                        new Array( 0xff5c,0x007c ),          //      ｜  :  |
                        new Array( 0xff5d,0x007d ),        //      ｝  :  }
                        new Array( 0xff5e,0x007e ) );        //      ～  :  ~

/** UNICODE中に半角文字と全角文字の対照テーブル　THREE　*/
var DbDictionary2 = new Array( new Array( 0x30ac,0xff76,0xff9e ),       //      ガ  :  ｶﾞ
                        new Array( 0x30ae,0xff77,0xff9e ),      //      ギ  :  ｷﾞ
                        new Array( 0x30b0,0xff78,0xff9e ),      //      グ  :  ｸﾞ
                        new Array( 0x30b2,0xff79,0xff9e ),      //      ゲ  :  ｹﾞ
                        new Array( 0x30b4,0xff7a,0xff9e ),      //      ゴ  :  ｺﾞ
                        new Array( 0x30b6,0xff7b,0xff9e ),      //      ザ  :  ｻﾞ
                        new Array( 0x30b8,0xff7c,0xff9e ),      //      ジ  :  ｼﾞ
                        new Array( 0x30ba,0xff7d,0xff9e ),      //      ズ  :  ｽﾞ
                        new Array( 0x30bc,0xff7e,0xff9e ),      //      ゼ  :  ｾﾞ
                        new Array( 0x30be,0xff7f,0xff9e ),      //      ゾ  :  ｿﾞ
                        new Array( 0x30c0,0xff80,0xff9e ),      //      ダ  :  ﾀﾞ
                        new Array( 0x30c2,0xff81,0xff9e ),      //      ヂ  :  ﾁﾞ
                        new Array( 0x30c5,0xff82,0xff9e ),      //      ヅ  :  ﾂﾞ
                        new Array( 0x30c7,0xff83,0xff9e ),      //      デ  :  ﾃﾞ
                        new Array( 0x30c9,0xff84,0xff9e ),      //      ド  :  ﾄﾞ
                        new Array( 0x30d0,0xff8a,0xff9e ),      //      バ  :  ﾊﾞ
                        new Array( 0x30d1,0xff8a,0xff9f ),      //      パ  :  ﾊﾟ
                        new Array( 0x30d3,0xff8b,0xff9e ),      //      ビ  :  ﾋﾞ
                        new Array( 0x30d4,0xff8b,0xff9f ),      //      ピ  :  ﾋﾟ
                        new Array( 0x30d6,0xff8c,0xff9e ),      //      ブ  :  ﾌﾞ
                        new Array( 0x30d7,0xff8c,0xff9f ),      //      プ  :  ﾌﾟ
                        new Array( 0x30d9,0xff8d,0xff9e ),      //      ベ  :  ﾍﾞ
                        new Array( 0x30da,0xff8d,0xff9f ),      //      ペ  :  ﾍﾟ
                        new Array( 0x30dc,0xff8e,0xff9e ),      //      ボ  :  ﾎﾞ
                        new Array( 0x30dd,0xff8e,0xff9f ),      //      ポ  :  ﾎﾟ
                        new Array( 0x30f4,0xff73,0xff9e ));     //      ヴ  :  ｳﾞ
                        
/********************************************************************************
 *関数名   ：DoubleByteToByte(StrVariable)
 *用途    ：半角文字と全角文字の混在する文字列を半角文字の文字列に転換する。
 *引数    ：StrVariable,　文字列
 *戻値    ：転換後の半角文字文字列
 *備考    ：転換できない文字をそのままに戻る
 ********************************************************************************/
function DoubleByteToByte(StrVariable) {
    var ReturnValue = "";
    for(i = 0; i < StrVariable.length; i++) {
        ReturnValue = ReturnValue + SearchSingle(StrVariable.charAt(i));
    }
    //戻る値
    return(ReturnValue);
}

/**************************************************************
/*メソッド ：SearchSingle(charA)
 *用途    ：全角文字を半角文字に転換すること
 *
 *引数    ：charA,　文字
 *戻値    ：完全な半角文字 (Type is String)
 *
 *備考    ：転換できない文字を「?」で換えること
 *        ：「ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴ」の時
 *        ：　「ｶﾞｷﾞｸﾞｹﾞｺﾞｻﾞｼﾞｽﾞｾﾞｿﾞﾀﾞﾁﾞﾂﾞﾃﾞﾄﾞﾊﾞﾋﾞﾌﾞﾍﾞﾎﾞﾊﾟﾋﾟﾌﾟﾍﾟﾎﾟｳﾞ」に転換する
 ***************************************************************/
function SearchSingle(charA) {
    var low = 0;
    var high = DbDictionary.length;
    var mid =  Math.floor(high / 2);
    var tempChar;
    tempChar =  charA.charCodeAt(0);
    //半角文字ならば、直接に戻す
    if(isByteChar(charA))
        return(charA);
    //全角文字は対応の半角文字があれば転換する
    while(low <= high && mid < DbDictionary.length) {
        if( tempChar < DbDictionary[mid][0]) {
            high = mid - 1;
            mid =  Math.floor((low + high) / 2);
        }
        else if( tempChar > DbDictionary[mid][0]) {
            low = mid + 1;
            mid =  Math.floor((low + high) / 2);
        }
        else {
            return(String.fromCharCode(DbDictionary[mid][1]));
        }
    }
    
    //「ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴ」の時
    //「ｶﾞｷﾞｸﾞｹﾞｺﾞｻﾞｼﾞｽﾞｾﾞｿﾞﾀﾞﾁﾞﾂﾞﾃﾞﾄﾞﾊﾞﾋﾞﾌﾞﾍﾞﾎﾞﾊﾟﾋﾟﾌﾟﾍﾟﾎﾟｳﾞ」に転換する
    low = 0;
    high = DbDictionary2.length;
    mid = Math.floor(high / 2);
    tempChar =  charA.charCodeAt(0);
    while(low <= high && mid < DbDictionary2.length) {
        if( tempChar < DbDictionary2[mid][0]) {
            high = mid - 1;
            mid =  Math.floor((low + high) / 2);
        }
        else if( tempChar > DbDictionary2[mid][0]) {
            low = mid + 1;
            mid =  Math.floor((low + high) / 2);
        }
        else {
            return(String.fromCharCode(DbDictionary2[mid][1]) + String.fromCharCode(DbDictionary2[mid][2]));
        }
    }
    
    //全角文字は対応の半角文字がなければ "?" を戻す
    return(charA);
}

/**************************************************************
 *メソッド ：isByteChar(charA)
 *用途    ：半角文字であるかどうかの判断
 *
 *引数    ：charA,　文字
 *戻値    ：true：charA は 半角文字である、
 *        ：false：charA は 半角文字ではない
 ***************************************************************/
function isByteChar(charA) {
    var low = 0;
    var high = BDictionary.length;
    var mid =  Math.floor(high / 2);
    var tempChar =  charA.charCodeAt(0);
    while(low <= high && mid < BDictionary.length) {
        if( tempChar < BDictionary[mid][0]) {
            high = mid - 1;
            mid =  Math.floor((low + high) / 2);
        }
        else if( tempChar > BDictionary[mid][0]) {
            low = mid + 1;
            mid =  Math.floor((low + high) / 2);
        }
        else {
            return(true);
        }
    }
    return(false);
}

/********************************************************************************
 *関数名   ：onblurSmallKana(obj)
 *用途    ： カタカナ、英字の小文字⇒大文字変換
 *引数    ：obj
 *戻値    ：なし
 *備考    ：onblurアクション
 ********************************************************************************/
function onblurSmallKana(obj) {
    var beforeWords = "ｧｨｩｪｫヶｯｬｭｮｰ";
    var afterWords = "ｱｲｳｴｵｹﾂﾔﾕﾖ-";
    var objValue = obj.value.toUpperCase();
    // 変換しなければならない文字列を指定文字列に変換する
    objValue = replaceWord(objValue, beforeWords, afterWords);
    obj.value = objValue;
}

/********************************************************************************
 *関数名   ：onblurSmallKana(obj)
 *用途    ： 小文字⇒大文字変換
 *引数    ：obj
 *戻値    ：なし
 *備考    ：onblurアクション
 ********************************************************************************/
function onblurSmallMoji(obj) {
    var beforeWords = "ぁぃぅぇぉゃゅょっァィゥェォャュョッｧｨｩｪｫヶｯｬｭｮ";
    var afterWords = "あいうえおやゆよつアイウエオヤユヨツアイウエオケツヤユヨ";
    var objValue = obj.value.toUpperCase();
    // 変換しなければならない文字列を指定文字列に変換する
    objValue = replaceWord(objValue, beforeWords, afterWords);
    obj.value = objValue;
}


/*******************************************************************************
 * 関数名 ：replaceWord() 
 * 引数 ：word(入力文字列) 
 *      ：beforeWord(変換しなければならない文字列)
 *      ：afterWord(指定文字列) 戻り値 ：ret (英語全角大文字を小文字に変換した文字列) 
 * 機能説明：変換しなければならない文字列を指定文字列に変換する
 ******************************************************************************/
function replaceWord(word, beforeWord, afterWord) {
    for ( var i = 0; i < word.length; i++) {
        var c = word.charAt(i);
        len1 = beforeWord.indexOf(c);
        if (len1 > -1) {
            word = word.replace(c, afterWord.charAt(len1));
        }
    }
    return word;
}

/*******************************************************************************
 * 関数名：moveCursorToEnd(obj)
 * 引数  ：obj
 * 機能説明：カーソルをテキストボックスの最後に移動する。
 ******************************************************************************/
function moveCursorToEnd(obj) {
	var bro=$.browser;
	obj.focus();
    if(bro.msie) {
    	var range = obj.createTextRange();
    	range.collapse(false);
		range.select();
    } else {
		var end =obj.selectionEnd;
	}
}

/********************************************************************************
 *関数名   ：ByteToDoubleByte(StrVariable)
 *用途    ：半角文字と全角文字の混在する文字列を全角文字の文字列に転換する。
 *引数    ：StrVariable,　文字列
 *戻値    ：転換後の全角文字列
 *備考    ：転換できない文字をそのままに戻る
 ********************************************************************************/
function ByteToDoubleByte(StrVariable) {
    var ReturnValue = "";
    for(i = 0; i < StrVariable.length; i++) {
        ReturnValue = ReturnValue + SearchDouble(StrVariable.charAt(i));
    }
    //入力内容は全角の”～”時，”～”から”－”になります。
//    ReturnValue = ReturnValue.replace(/～/g,"－");
	ReturnValue = ModifyDouble(ReturnValue);
    //戻る値
    return(ReturnValue);
}

/**************************************************************
 *メソッド  ：SearchDouble(charA)
 *用途    ：半角文字を全角文字に転換すること
 *引数    ：charA,　文字
 *戻値    ：完全な全角文字 (Type is String)
 ***************************************************************/
function SearchDouble(charA) {
    var low = 0;
    var high = BDictionary.length;
    var mid =   Math.floor(high / 2);
    var tempChar;
    tempChar =  charA.charCodeAt(0);
    
    //半角文字は対応の全角文字があれば転換する
    while(low <= high && mid < BDictionary.length) {
        if( tempChar < BDictionary[mid][0]) {
            high = mid - 1;
            mid =  Math.floor((low + high) / 2);
        }
        else if( tempChar > BDictionary[mid][0]) {
            low = mid + 1;
            mid =  Math.floor((low + high) / 2);
        }
        else {
            return(String.fromCharCode(BDictionary[mid][1]));
        }
    }
    //全角文字である時直接に戻す
    return(charA);
}

/**************************************************************
 *メソッド  ：ModifyDouble(StrVariable)
 *用途    ：濁点と半濁点（全角）の変換
 *引数    ：文字列
 *戻値    ：変換された完全な全角文字 (Type is String)
 ***************************************************************/
 function ModifyDouble(StrVariable) {
	StrVariable = StrVariable.replace(/カ゛/g,"ガ");
	StrVariable = StrVariable.replace(/キ゛/g,"ギ");
	StrVariable = StrVariable.replace(/ク゛/g,"グ");
	StrVariable = StrVariable.replace(/ケ゛/g,"ゲ");
	StrVariable = StrVariable.replace(/コ゛/g,"ゴ");
	StrVariable = StrVariable.replace(/サ゛/g,"ザ");
	StrVariable = StrVariable.replace(/シ゛/g,"ジ");
	StrVariable = StrVariable.replace(/ス゛/g,"ズ");
	StrVariable = StrVariable.replace(/セ゛/g,"ゼ");
	StrVariable = StrVariable.replace(/ソ゛/g,"ゾ");
	StrVariable = StrVariable.replace(/タ゛/g,"ダ");
	StrVariable = StrVariable.replace(/チ゛/g,"ヂ");
	StrVariable = StrVariable.replace(/ツ゛/g,"ヅ");
	StrVariable = StrVariable.replace(/テ゛/g,"デ");
	StrVariable = StrVariable.replace(/ト゛/g,"ド");
	StrVariable = StrVariable.replace(/ハ゛/g,"バ");
	StrVariable = StrVariable.replace(/ハ゜/g,"パ");
	StrVariable = StrVariable.replace(/ヒ゛/g,"ビ");
	StrVariable = StrVariable.replace(/ヒ゜/g,"ピ");
	StrVariable = StrVariable.replace(/フ゛/g,"ブ");
	StrVariable = StrVariable.replace(/フ゜/g,"プ");
	StrVariable = StrVariable.replace(/ヘ゛/g,"ベ");
	StrVariable = StrVariable.replace(/ヘ゜/g,"ペ");
	StrVariable = StrVariable.replace(/ホ゛/g,"ボ");
	StrVariable = StrVariable.replace(/ホ゜/g,"ポ");
	StrVariable = StrVariable.replace(/ウ゛/g,"ヴ");
	
	return StrVariable;		
 }

function spaceReplaceHan(obj) {
	var reg = /\s+/g;
	obj.value = obj.value.replace(reg,' ');
}

function spaceReplaceZen(obj) {
	var reg = /[\u3000]+/g;
	obj.value = obj.value.replace(reg,'　');
}

/**************************************************************/
/*メソッド      ：ChkZenkakuAll(strValue)
/*用途  ：全角文字列であるかどうかの判断
/*
/*引数  ：strValue,　文字列
/*戻値  ：true：strValue は 全角文字列である、
/*              ：false：strValue は 半角文字含んでいる
/***************************************************************/
function ChkZenkakuAll(strValue){
    strLength = strValue.length;
    for ( j = 0; j < strLength; j++ )
    {
      c = strValue.charAt(j);
      if (isByteChar(c))
      {
        return false;
      }
    }
	return true;
}

/**************************************************************/
/*メソッド      ：ChkCharAlphabetAndNumerical(strValue)
/*用途  ：半角英数字の判断
/*
/*引数  ：strValue,　文字列
/*戻値  ：true：strValue は 半角英数字である、
/*              ：false：strValue は 全角文字含んでいる
/***************************************************************/
function ChkCharAlphabetAndNumerical(strValue){
    strLength = strValue.length;
    for ( j = 0; j < strLength; j++ ) {
		c = strValue.charAt(j);
		if (isByteChar(c) && strValue.match(/^[0-9A-Za-z]+$/)) {
			return true;
		} else {
			return false;
		}
    } 
}


/**************************************************************/
/*メソッド      ：loadingWrapper(strValue)
/*用途  ：データ送信中画面ロック
/*
/*引数  ：
/*戻値  ：
/***************************************************************/
function loadingWrapper(){
    $("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
	$('#loading-wrapper').height($("body").height());
		setTimeout(function(){
	}, 1000);
}

/**************************************************************/
/*メソッド      ：hira2kata(strValue)
/*用途  ：ひらがなをカタカナに変換する
/***************************************************************/
function hira2kata(strValue) {
	return strValue.replace(/[\u3041-\u3096]/g, function(idx){
		return String.fromCharCode(idx.charCodeAt(0) + 0x60);
	});
}

/**************************************************************/
/*メソッド      ：ChkFormatDate(strValue)
/*用途  ：日付の判断
/*
/*引数  ：strValue,　文字列
/*戻値  ：
/***************************************************************/
function ChkFormatDate(strDate) {
	var errInfo = "正しい日付で入力してください:\n"
			 + "例：\n"
			 + "- YYYY/MM/DD\n"
			 + "- YYYY-MM-DD\n"
			 + "- YYYYMMDD\n";
	if(strDate !=""){
		strDate = strDate.replace(/[^0-9]/g,"");
		var year = strDate.substring(0,4);
		var month = strDate.substring(4,6);
		var day = strDate.substring(6);
		//MOD 2014/11/05 Jiangmq For 納品予定日チェック修正
		if(year != "" && month != "" && day != "" && year.length == 4 && month.length == 2 && day.length == 2){
			if(checkCorrectDate(year,month,day)){
				return(year+"/"+month+"/"+day);
			} else {
				alert(errInfo);
				return("");
			}
		} else {
			alert(errInfo);
			return("");
		}
	} else {
		return("");
	}
}

/**************************************************************/
/*メソッド      ：ChkFormatDate(strValue)
/*用途  ：当日以降の判断
/*
/*引数  ：strValue,　文字列
/*戻値  ：
/***************************************************************/
function ChkFutureDate(strDate) {
	var date = new Date();
	var year = date.getFullYear();
	var month = date.getMonth() + 1;
	var day = date.getDate();
	if(day.toString().length < 2){
		day = "0"+day;
	}
	
	var nowDate = String(year)+String(month)+String(day);
	
	while( strDate.indexOf("/") > -1 ){
		strDate=strDate.replace("/","");
	}
	
	if(parseInt(nowDate) <= parseInt(strDate)){
		return true;
	} else {
		return false;
	}
}

/**************************************************************
 * 20180525 add by ShanYi
 * 関数名		：checkCharSingleByteAll
 * 用途  		：英字入力のみ
 * 引数			：対象文字列(word)
 * 戻り値			：Boolean ( true / false )
 **************************************************************/
function checkEnglishLetterOnly(str){
	var parent=/^[A-Za-z]+$/;
	if(parent.test(str)){
		return true
	}else{
		return false
	}
}