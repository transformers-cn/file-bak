/**************************************************************
 * 関数名			：displayErrMsg(MessageId){
 * 引数 (type)		：エラーメッセージコード
 * 戻り値			：表示メッセージ
 * 機能説明			：エラーメッセージを取得する。
**************************************************************/
//オブジェクトを作成
var MessageDictionary = new ActiveXObject("Scripting.Dictionary");

MessageDictionary.add("TEST_SECOND","「111」以外のユーザー番号を入力してください。");
MessageDictionary.add("MSG001","ご担当者名を設定して下さい。省略することはできません。");
MessageDictionary.add("MSG002","ご担当者名 は全角文字を設定して下さい。" + "<BR>" +"漢字やカナ、また アルファベット 数字 スペース " + "<BR>" +"なども「全角」文字だけが設定できます。");
MessageDictionary.add("MSG003","メールアドレスを正しく入力してください。");
MessageDictionary.add("MSG004","再入力したメールアドレス は半角のアルファベットか数字を設定して下さい、漢字やカナなどは設定できません。");
MessageDictionary.add("MSG005","メールアドレスが再入力値と等しくありません。");
MessageDictionary.add("MSG006","旧パスワードは半角のアルファベットか数字を設定して下さい、漢字やカナなどは設定できません。");
MessageDictionary.add("MSG007","旧パスワードは省略できません。");
MessageDictionary.add("MSG008","旧パスワードの内容が正しくありません。");
MessageDictionary.add("MSG009","新パスワードは半角のアルファベットか数字を設定して下さい、漢字やカナなどは設定できません。");
MessageDictionary.add("MSG010","新パスワードは省略できません。");
MessageDictionary.add("MSG011","新パスワードは旧パスワードと違う内容を入力して下さい。");
MessageDictionary.add("MSG012","パスワードは英数混在で設定して下さい。");
MessageDictionary.add("MSG013","パスワード は8桁以上 12桁以内で設定して下さい。");
MessageDictionary.add("MSG014","新パスワードは以前設定したパスワードと違う内容を入力してください。");
MessageDictionary.add("MSG015","再入力パスワードは半角のアルファベットか数字を設定して下さい、漢字やカナなどは設定できません。");
MessageDictionary.add("MSG016","新パスワードは同じ内容を再入力して下さい。");
MessageDictionary.add("MSG017","入力内容にエラーがあります。" + "\n\n" +"・市区郡町村名入力時は、都道府県を選択してください。");
MessageDictionary.add("MSG018","ユーザＩＤまたはパスワードに誤りがあります。\n正しいユーザＩＤとパスワードを半角で入力して下さい。");
MessageDictionary.add("MSG019","メールアドレスが再入力値と等しくありません。");
MessageDictionary.add("MSG020","ストアコードは8桁で入力してください。");
MessageDictionary.add("MSG021","再入力パスワードは省略できません。");
MessageDictionary.add("MSG022","ユーザＩＤ（下3桁）は、『数字３桁』で入力してください。　桁数が不足しています。");
MessageDictionary.add("MSG024","明細がチェックされていません。\n\n・出力したい明細行にチェックを入れて下さい。");
MessageDictionary.add("MSG025","お問い合わせ区分が入力されていません。 ");
MessageDictionary.add("MSG026","表題が入力されていません。 ");
MessageDictionary.add("MSG027","内容が入力されていません。");
MessageDictionary.add("MSG028","終了してもよろしいですか？");
MessageDictionary.add("MSG029","該当する住所が見つかりません。");
MessageDictionary.add("MSG030","選択した支払予定実績の明細情報がありません。PDF帳票出力に失敗しました。");
MessageDictionary.add("MSG031","明細がチェックされていません。\n\n・出力したい明細行にチェックを入れて下さい。");
MessageDictionary.add("MSG032","このユーザを削除しますか。");
MessageDictionary.add("MSG033","このストアを削除しますか。");
MessageDictionary.add("MSG034","ユーザＩＤ（下3桁）は、『数字３桁』で入力してください。");
MessageDictionary.add("MSG035","表題は全角50文字以内で入力してください。");
MessageDictionary.add("MSG036","内容は全角1000文字以内で入力してください。");
MessageDictionary.add("MSG037","選択されたデータを全て削除します。よろしいですか？");
MessageDictionary.add("MSG038","該当する取引先情報が見つかりません。");
MessageDictionary.add("MSG039","初期パスワードは半角のアルファベットか数字を設定して下さい、漢字やカナなどは設定できません。");
MessageDictionary.add("MSG040","初期パスワードは省略できません。");
MessageDictionary.add("MSG041","初期パスワードの内容が正しくありません。");
MessageDictionary.add("MSG042","新パスワードは初期パスワードと違う内容を入力して下さい。");
function displayErrMsg(MessageId) {
	//メッセージを取得する
	if (MessageDictionary.Exists(MessageId)) {
		if (arguments.length >1) {
			var strMsg = MessageDictionary.Item(MessageId);
			for (var i=0;i< arguments.length-1 ;i++) {
				strMsg = strMsg.replace("{"+i+"}",arguments[i+1]);
			}
			return strMsg;
		} else{
		return MessageDictionary.Item(MessageId);
		}
		
	} else {
		return MessageId;
		//return "該当メッセージが存在していません。";
	}
}

function displayWarnMsg(MessageId) {
	
	alert(MessageDictionary.Item(MessageId));
	
}

function getMessageByID(MessageId) {
	
	return MessageDictionary.Item(MessageId);
	
}
