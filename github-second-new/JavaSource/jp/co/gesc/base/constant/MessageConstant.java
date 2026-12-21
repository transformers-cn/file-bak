package jp.co.gesc.base.constant;

/**
 * システム内で共通的に利用される定数群のコンスタンツ
 * を定義するクラス。
 */
public class MessageConstant {
	/** パラメータはヌル */
	public static final String ERROR001 = "ERROR001";
	/** 情報取得できない */
	public static final String ERROR002 = "ERROR002";
	/** ユーザー認証キー取得できない */
	public static final String ERROR003 = "ERROR003";
	/** ファイル操作異常 */
	public static final String ERROR004 = "ERROR004";
	/** 数字への変換に失敗しました */
	public static final String ERROR005 = "ERROR005";
	/** Submitボタンを二回以上押下しました */
	public static final String ERROR006 = "ERROR006";
	/** アップロードファイルのサイズが制限を超過しました。 */
	public static final String ERROR007 = "ERROR007";
	/** PDF帳票出力に失敗しました */
	public static final String ERROR008 = "ERROR008";
	/** 対象データはすでに削除されています。 */
	public static final String ERROR009 = "ERROR009";
	/** 圧縮に失敗しました */
	public static final String ERROR010 = "ERROR010";
	/** 取引カナ名寄せに失敗しました */
	public static final String ERROR011 = "ERROR011";
	/** 取引先名寄せに失敗した */
	public static final String ERROR012 = "ERROR012"; 
	/** 更新成功の場合 */
	public static final String ERROR022 = "ERROR022";
	/** 削除成功の場合 */
	public static final String ERROR023 = "ERROR023";
	/** 初期化成功の場合 */
	public static final String ERROR024 = "ERROR024";
	/** 追加成功の場合 */
	public static final String ERROR025 = "ERROR025";
	/** 該当するストアコードは登録されていません。 */
	public static final String ERROR026 = "ERROR026";
	/** 該当のコードは既に登録済みです。 */
	public static final String ERROR027 = "ERROR027";

	/** アップロードファイルのサイズを超えてしまいました。*/
	public static final String MESSAGE001 = "MESSAGE001";
	/** アップロードファイルのサイズを超えてしまいました。*/
	public static final String MESSAGE002 = "MESSAGE002";


	
	/**	追加　：　｛0｝件　　更新　：　{1}件　　停止日クリア　：　{2}　件*/
	public static final String MSG001 = "MSG001";
	/**	登録更新データに　{0}件　エラーがあります。　内容確認後、再度ファイル読込を行ってください。*/
	public static final String MSG002 = "MSG002";	
	/**	選択されたデータを全て削除します。よろしいですか？*/
	public static final String MSG003 = "MSG003";
	/**	変更したパスワードの有効期限は、{0} までです。*/
	public static final String MSG004 = "MSG004";	
	/**	現在ご利用中のパスワードの有効期限は、{0} までです。\\n「各種変更」よりパスワードの変更を行ってください。*/
	public static final String MSG005 = "MSG005";	
	/**	※想定残高については約定通り返済された場合としての残高です。*/
	public static final String MSG006 = "MSG006";
	/**	*/
	public static final String MSG007 = "MSG007";	
	/**	*/
	public static final String MSG008 = "MSG008";
	/**	*/
	public static final String MSG009 = "MSG009";	
	
	/** ｛0｝を追加しました。*/
	public static final String MSG011 = "MSG011";	
	/** ｛0｝の利用権限が変更を保存しました。*/
	public static final String MSG012 = "MSG012";	
	/** ｛0｝のパスワードを初期化しました。*/
	public static final String MSG013 = "MSG013";	
	/** ｛0｝を削除しました。*/
	public static final String MSG014 = "MSG014";	
	/** パスワードを変更しました。*/
	public static final String MSG015 = "MSG015";	
	/** 変更したパスワードの有効期限は、{0} までです。*/
	public static final String MSG016 = "MSG016";	
	/** メールアドレス1を変更しました。*/
	public static final String MSG017 = "MSG017";	
	/** メールアドレス2を変更しました。*/
	public static final String MSG018 = "MSG018";	
	/** メールアドレス1とメールアドレス2を変更しました。*/
	public static final String MSG019 = "MSG019";	
	/** メールアドレス1とメールアドレス2を変更できません。*/
	public static final String MSG020 = "MSG020";	
	// ADD By Jiangmq For GEA2_SECOND-ログイン制御 Start
	/** 日本GE担当の{0}です。 お問合せがございましたらお気軽にご連絡ください。 E-mail：*/
	public static final String MSG021 = "MSG021";	
	// ADD By Jiangmq For GEA2_SECOND-ログイン制御 End
	
	
//   MOD BY SUNJIAYANG FOR SS0130037　エラーメッセージ表示内容変更（有効期限等）2013/06/20 START
	/**	パスワード有効期限を超えたため、現在ご利用を停止させて頂いております。「パスワード紛失・有効期限切れ等の場合はこちら」よりパスワード再設定をお願いします。*/
	//public static final String ERR001 = "ERR001";
	/**	パスワード有効期限を超えたため、現在ご利用を停止させて頂いております。御社ご利用責任者様に初期化を依頼ください。*/
	//public static final String ERR002 = "ERR002";
	
	/** パスワード有効期限を超えたため、現在ご利用を停止させて頂いております。*/
	public static final String ERR001 = "ERR001";
	/** 「パスワード紛失・有効期限切れ等の場合はこちら」よりパスワード再設定をお願いします。*/
	public static final String ERR002 = "ERR002";
//	 MOD BY SUNJIAYANG FOR SS0130037　エラーメッセージ表示内容変更（有効期限等）2013/06/20 END
	/**	新パスワードは以前設定したパスワードと違う内容を入力してください。*/
	public static final String ERR003 = "ERR003";
	/**	Web サービス「{0}」に異常が発生しました*/
	public static final String ERR004 = "ERR004";
	/**	サービスの利用を停止させて頂いております。*/
	public static final String ERR005 = "ERR005";
	/**	ユーザＩＤまたはパスワードに誤りがあります。正しいユーザＩＤとパスワードを半角で入力して下さい。*/
	public static final String ERR006 = "ERR006";
	/**	対象レコードはマスタから既に削除されています。*/
	public static final String ERR007 = "ERR007";
	/** 条件に該当するデータはありません */
	public static final String ERR008 = "ERR008";
	/** ファイルが見つかりません。指定したファイル名が正しいかどうか確認してください。 */
	public static final String ERR009 = "ERR009";
	/**  */
	public static final String ERR010 = "ERR010"; 
	/**  */
	public static final String ERR011 = "ERR011"; 
	
	/** {0}は必須入力項目です。 */
	public static final String ERR012 = "ERR012";
	/** {0}は{1}桁以内で入力ください。 */
	public static final String ERR013 = "ERR013"; 
	/** {0}は全角{1}文字以内で入力ください。 */
	public static final String ERR014 = "ERR014";
	/** {0}に適切な日付を入力してください。 */
	public static final String ERR015 = "ERR015";
	/** {0}は許可されていない文字です。 */
	public static final String ERR016 = "ERR016";
	/** {0}の\"{1}\"は許可されていない文字です。 */
	public static final String ERR017 = "ERR017";
	/** {0}は半角に変換後{1}文字以内で入力ください。 */
	public static final String ERR018 = "ERR018";
	/** {0}に利用できない文字が入力されています。 */
	public static final String ERR019 = "ERR019";
	
	public static final String ERR028 = "ERR028";
	
	/** パスワード変更後、{0}日間は変更できません。 */
	public static final String ERR029 = "ERR029";
//   MOD BY SUNJIAYANG FOR S0130037　エラーメッセージ表示内容変更（有効期限等）2013/06/20 「ERR030」を変更する	
	/** パスワード最大失敗可能回数を超えたためログインできません。SECONDお問い合わせ窓口までご連絡ください。 */
	//public static final String ERR030 = "ERR030";
	
	/** パスワード最大失敗可能回数を超えたためログインできません。「パスワード紛失・有効期限切れ等の場合はこちら」よりパスワード再設定をお願いします。*/
	public static final String ERR030 = "ERR030";
//   DEL BY SUNJIAYANG FOR S0130037　エラーメッセージ表示内容変更（有効期限等）2013/06/20 「ERR031」を削除する	
	/** パスワード最大失敗可能回数を超えたためログインできません。御社ご利用責任者様に初期化を依頼ください。 */
	//public static final String ERR031 = "ERR031";
	
	public static final String ERR033 = "ERR033";
	
	public static final String ERR034 = "ERR034";
//	 MOD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 （ERR035）2013/05/11	
	/** 新パスワードは旧パスワードと違う内容を入力して下さい。*/
	public static final String ERR035 = "ERR035";
	
	/** 物件選択が未選択の物件は、{0}を入力することはできません。 */
	public static final String ERR037 = "ERR037";
	/** {0}は{1}以下の値を入力ください。 */
	public static final String ERR038 = "ERR038";
	/** {0}か{1}のいずれか一方を入力ください。 */
	public static final String ERR039 = "ERR039";
	/** 月額リース料、物件価格合計はいずれか一方のみ入力してください */
	public static final String ERR040 = "ERR040";
	/** リース料総額が上限値を超えています。月額リース料を修正ください。 */
	public static final String ERR041 = "ERR041";
	/** 大変申し訳ございませんがメールアドレスの登録が完了しておりません。あなた様のメールアドレスの登録を行った上で、WEB申込を再度行ってください。 */
	public static final String ERR042 = "ERR042";
	/** {0}は半角{1}文字以内で入力ください。 */
	public static final String ERR043 = "ERR043";
	/** {0}は半角数字で入力ください。 */
	public static final String ERR044 = "ERR044";
	/** {0}はそれぞれ{1}桁以内で入力ください。 */
	public static final String ERR045 = "ERR045";
	/** {0}はそれぞれ{1}桁以内で入力ください。 */
	public static final String ERR046 = "ERR046";
//	 ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 （ERR047）2013/05/11
	/** 現在のパスワードが正しくありません。 */
	public static final String ERR047 = "ERR047";
	/** メール送信エラー */
	public static final String ERR048 = "ERR048";
	/** {0}には{1}の数字をインプットして下さい。 */
	public static final String ERR049 = "ERR049";
	/** {0}を入力することはできません。*/
	public static final String ERR050 = "ERR050";
	/** */
	public static final String ERR051 = "ERR051";
	/** */
	public static final String ERR052 = "ERR052";
	/***/
	public static final String ERR053 = "ERR053";
	
	/** 設定年月日を当日以前の日付で設定して下さい。*/
	public static final String ERR054 = "ERR054";
	
	/** 通信異常が発生しました。*/
	public static final String ERR055 = "ERR055";
	
	/** 該当顧客情報が見つかりません。必要項目を入力してください。*/
	public static final String ERR056 = "ERR056";
	
	/** アクセスするURLが存在しません。ブラウザのアドレスバーに正規のURLを入力して下さい。*/
	public static final String ERR057 = "ERR057";
	
	/** {0}には法人呼称を含めることはできません。 */
	public static final String ERR061 = "ERR061";
	
	/** 該当する郵便番号が見つかりません*/
	public static final String ERR062 = "ERR062";
	
	/** 該当するアカウントが見っかりまさん。*/
	public static final String ERR063 = "ERR063";
	
	/** 当該商品に対応する正しいリース期間を選択してください。*/
	public static final String ERR064 = "ERR064";
	
	/** 該当のデータが見当たりません。検索条件を変更して、再検索してください。*/
	public static final String ERR065 = "ERR065";
	
	/** 該当件数が多すぎます。条件を絞り込んでください。*/
	public static final String ERR066 = "ERR066";
	
	/** 選択された企業は個人事業者様ですので、*/
	public static final String ERR067 = "ERR067";
	
	/** 個人情報の利用・収集・提供に関する承諾書を取得頂き、FAXにてお申\込みをお願いいたします。*/
	public static final String ERR068 = "ERR068";
	
	/** お申\込者さまが宗教法人の場合はビジネスローンのお取扱ができません。お手数ですが、再度リースからお申\し込みをお願いします。*/
	public static final String ERR069 = "ERR069";
	
	/** お申\込者さまが特定非営利活動法人の場合はビジネスローンのお取扱ができません。お手数ですが、再度リースからお申\し込みをお願いします。*/
	public static final String ERR070 = "ERR070";
	
	/** お申\込者さまが労働組合の場合はビジネスローンのお取扱ができません。お手数ですが、再度リースからお申\し込みをお願いします。*/
	public static final String ERR071 = "ERR071";
	
	/** 電話申込の場合、リースのお取扱ができません */
	public static final String ERR072 = "ERR072";
	/** 条件に該当する申込がありません。 */
	public static final String ERR073 = "ERR073";
	/** 条件に該当する申込がありません。検索条件を変更して、再検索してください。*/
	public static final String ERR074 = "ERR074";
	/** 全角で入力してください。*/
	public static final String ERR075 = "ERR075";
	/** 全角{0}文字以内で入力ください。*/
	public static final String ERR076 = "ERR076";
	/** 全角{0}文字以内で入力してください。*/
	public static final String ERR077 = "ERR077";
	/** 半角数字で入力ください。*/
	public static final String ERR078 = "ERR078";
	/** 半角数字で入力してください。*/
	public static final String ERR079 = "ERR079";
	/** 半角{0}文字以内で入力ください。*/
	public static final String ERR080 = "ERR080";
	/** 半角に変換後30文字以内で入力してください。*/
	public static final String ERR081 = "ERR081";
	/** {0}桁以内半角数字で入力ください。*/
	public static final String ERR082 = "ERR082";
	/** {0}桁以内で入力してください。*/
	public static final String ERR083 = "ERR083";
	/** {0}桁以内で入力ください。*/
	public static final String ERR084 = "ERR084";
	/** 108回以下で入力してください。*/
	public static final String ERR085 = "ERR085";
	/** 適切な日付を入力してください。*/
	public static final String ERR086 = "ERR086";
	/** 将来日時は入力できません。*/
	public static final String ERR087 = "ERR087";
	/** 法人呼称を選択してください。*/
	public static final String ERR088 = "ERR088";
	/** 不明な場合は住所検索を行ってください。*/
	public static final String ERR089 = "ERR089";
	/** 利用できない文字が入力されています。*/
	public static final String ERR090 = "ERR090";
	/** 以下住所を入力して下さい。*/
	public static final String ERR091 = "ERR091";
	/** リース期間を選択してください。*/
	public static final String ERR092 = "ERR092";
	/** {0}に半角数字で入力してください。*/
	public static final String ERR093 = "ERR093";
	/** {0}は空にすることはできません。*/
	public static final String ERR094 = "ERR094";
	/** 半角英数字で入力してください。*/
	public static final String ERR095 = "ERR095";
	/** ユーザーIDは存在しません。*/
// ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 2013/05/11 START
	public static final String ERR096 = "ERR096";
	/** 該当ユーザーIDのメールアドレスと入力のメールアドレスが一致しません。*/
	public static final String ERR097 = "ERR097";
	/** パスワード再設定のメールを送信して、エラーを発生しました。*/
	public static final String ERR098 = "ERR098";
	/** 入力したユーザＩＤのE-mailアドレスは未登録です。ご確認ください。*/
	public static final String ERR099 = "ERR099";
	//Add By Jiangmq 2014/06/27 GEA3 No.36 Start
	/** 入力に誤りがあります。*/
	public static final String ERR100 = "ERR100";
	//Add By Jiangmq 2014/06/27 GEA3 No.36 End
	//ADD BY SunJiaYang For アカウント管理の簡素化 2014/11/10 Start
	/** 重複のメールアドレスが登録されている為、メールアドレスを利用してログインできない。*/
	public static final String ERR101 = "ERR101";
	/** メールアドレスを利用してログインできない。*/
	public static final String ERR102 = "ERR102";
	/** 既に登録されたメールアドレスです。他のメールアドレスを指定してください。*/
	public static final String ERR103 = "ERR103";
	//ADD BY SunJiaYang For アカウント管理の簡素化 2014/11/10 End
// ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 2013/05/11 END	
	/** 承認番号の“XXXX－”は数値４桁で入力してください。 */
	public static final String ERR111 = "ERR111";
	/** 承認番号の“－XXXXXX”は数値６桁で入力してください。 */
	public static final String ERR112 = "ERR112";
	/** 承認番号を正しく入力してください。 */
	public static final String ERR113 = "ERR113";
	/** 該当契約が見つかりません。当社営業担当に問い合わせ下さい。 */
	public static final String ERR114 = "ERR114";

	/** ほかのストアにも重複のメールアドレスが登録されている為、メールアドレスを利用してログインできない。*/
	public static final String ERR115 = "ERR115";
	
	/** メールは存在しません。*/
	public static final String ERR116 = "ERR116";
	
	/** パスワードが正しくありません。 */
	public static final String ERR117 = "ERR117";
	
	// 20160829 Add by YinDedong for FX注文書対応 Start
	/** 指定されたIPアドレス以外のご利用はできません。 */
	public static final String ERR118 = "ERR118";
	/** 条件に該当する注文データがありません。 */
	public static final String ERR119 = "ERR119";
	// 20160829 Add by YinDedong for FX注文書対応 End
	/** ERR120=社内ユーザーは利用できません。 */
	public static final String ERR120 = "ERR120";
	/** ERR121=新パスワードは半角のアルファベットか数字を設定して下さい、漢字やカナなどは設定できません。 */
	public static final String ERR121 = "ERR121";
	/** ERR122=複数アカウントが存在していますので、Secondウェブページにパスワードリセットしてください。 */
	public static final String ERR122 = "ERR122";
	/** ERR123=アカウントが存在していません。 */
	public static final String ERR123 = "ERR123";
	/** ERR124=社外ユーザーは利用できません。 */
	public static final String ERR124 = "ERR124";
	/** ERR125=契約情報が存在しません。 */
	public static final String ERR125 = "ERR125";
	/** ERR126=イメージファイルをアップロードできません */
	public static final String ERR126 = "ERR126";
	/** ERR127=イメージファイルを作成できません */
	public static final String ERR127 = "ERR127";
	/** ERR128=インデックスファイルを作成できません */
	public static final String ERR128 = "ERR128";
	/** ERR129=契約書が出力できません */
	public static final String ERR129 = "ERR129";
	/** ERR130=100以内、A、B、C、D、Eを入力ください */
	public static final String ERR130 = "ERR130";
	/** 該当するストアコードは登録されていません。*/
	public static final String ERR026 ="ERR026";
	/** WEB申込情報は存在していません。*/
	public static final String ERR131 ="ERR131";

	/** 新パスワードは前回パスワードと違う内容を入力して下さい。*/
	public static final String ERR036 ="ERR036";

	/** URLは正しくないです。 */
	public static final String ERR132 = "ERR132";
	/** パスワードは正しくないです。 */
	public static final String ERR133 = "ERR133";
	/** ダウンロード異常終了しました。 */
	public static final String ERR134 = "ERR134";
	/** ファイルダウンロード期間が切れています。 */
	public static final String ERR135 = "ERR135";

	/** メール送信はエラーになりましたが、デジタル契約書を作成しております。 */
	public static final String ERR136 = "ERR136";

	/** パスワードを入力してください。 */
	public static final String ERR137 = "ERR137";

	/** このストアは{0}を利用できません */
	public static final String ERR138 = "ERR138";
	
	//2018/07 add by ShanYi for SECOM注文書ダウンロード start
	/** 当該注文書が取り戻されました。弊社担当者までご連絡ください。 */
	public static final String ERR139 = "ERR139";
	
	/** ダウンロード有効期間が切れています。弊社担当者までご連絡ください。 */
	public static final String ERR140 = "ERR140";
	//2018/07 add by ShanYi for SECOM注文書ダウンロード end
	// 2018/11 add by WangYaoguo for 大和冷機権限追加 start
	public static final String ERR141 = "ERR141";
	// 2018/11 add by WangYaoguo for 大和冷機権限追加 end
	// add by ld 2018.12.17 Web Smart Second対応 Start
	/** スマセコとWebスマセコは同時に利用できません。 */
	public static final String ERR142 = "ERR142";
	// add by ld 2018.12.17 Web Smart Second対応 End
	/** 実質年率は半角小数で入力してください。*/
	public static final String L000001E = "L000001E";
	/** お借入金額は半角数字で入力してください。*/
	public static final String L000002E = "L000002E";
	/** ﾎﾞｰﾅｽ月加算額は半角数字で入力してください。*/
	public static final String L000003E = "L000003E";
	/**	実質年率は必須入力項目です。*/
	public static final String L000004E = "L000004E";
	/**	お借入金額は必須入力項目です。*/
	public static final String L000005E = "L000005E";
	/**	お支払回数は必須入力項目です。*/
	public static final String L000006E = "L000006E";
	/**	実質年率は0より大きい数字で入力してください。*/
	public static final String L000007E = "L000007E";
	/**	実質年率は16より小さい数字で入力してください。*/
	public static final String L000008E = "L000008E";
	/**	実質年率は5桁以内で入力してください。*/
	public static final String L000009E = "L000009E";
	/**	実質年率は6桁以内で入力してください。*/
	public static final String L000010E = "L000010E";
	/**	実質年率は小数第2位までしか入力できません。*/
	public static final String L000011E = "L000011E";
	/**	実質年率は小数第3位までしか入力できません。*/
	public static final String L000012E = "L000012E";
	/**	お借入金額は5万円以上1000万円以内で入力してください。*/
	public static final String L000013E = "L000013E";
	/**	お借入金額は20万円以上1000万円以内で入力してください。*/
	public static final String L000014E = "L000014E";
	/**	お借入金額は10万円以上1000万円以内で入力してください。*/
	public static final String L000015E = "L000015E";
	/**	お借入金額は8桁以内で入力してください。*/
	public static final String L000016E = "L000016E";
	/**	ﾎﾞｰﾅｽ併用｢有｣の場合､ﾎﾞｰﾅｽ月加算額は必須入力です。*/
	public static final String L000017E = "L000017E";
	/**	ﾎﾞｰﾅｽ併用｢無｣の場合､ﾎﾞｰﾅｽ月加算額は入力しないでください。*/
	public static final String L000018E = "L000018E";
	/**	ﾎﾞｰﾅｽ月加算額は8桁以内で入力してください。*/
	public static final String L000019E = "L000019E";
	/**	ﾎﾞｰﾅｽ加算分の借入金額は半角数字で入力してください。*/
	public static final String L000020E = "L000020E";
	/**	お支払回数は半角数字で入力してください。*/
	public static final String L000021E = "L000021E";
	/**	お支払い回数は3～180回の範囲で入力してください。*/
	public static final String L000022E = "L000022E";
	/**	お支払回数は3桁以内で入力してください。*/
	public static final String L000023E = "L000023E";
	/**	ﾎﾞｰﾅｽ併用｢有｣の場合､ﾎﾞｰﾅｽ加算分の借入金額は必須入力です。*/
	public static final String L000024E = "L000024E";
	/**	ﾎﾞｰﾅｽ併用｢有｣の場合､ﾎﾞｰﾅｽ月加算開始月は必須入力です。*/
	public static final String L000025E = "L000025E";
	/**	ﾎﾞｰﾅｽ併用｢無｣の場合､ﾎﾞｰﾅｽ加算分の借入金額は入力しないでください。*/
	public static final String L000026E = "L000026E";
	/**	ﾎﾞｰﾅｽ併用｢無｣の場合､ﾎﾞｰﾅｽ月加算開始月は入力しないでください。*/
	public static final String L000027E = "L000027E";
	/**	ﾎﾞｰﾅｽ月加算開始月はお支払開始予定月の6ヶ月以内で入力してください。*/
	public static final String L000028E = "L000028E";
	/**	ﾎﾞｰﾅｽ月加算開始月はお支払開始予定月以降で入力してください。*/
	public static final String L000029E = "L000029E";
	/**	初回ﾎﾞｰﾅｽ支払日が到来しません。*/
	public static final String L000030E = "L000030E";
	/**	ﾎﾞｰﾅｽ加算分の借入金額は8桁以内で入力してください。*/
	public static final String L000031E = "L000031E";
	/**	ﾎﾞｰﾅｽ月加算額は分割支払金合計の半額未満で入力してください。*/
	public static final String L000032E = "L000032E";
	/**	毎月の分割支払金が､月額5,000円以上になるよう再入力ください｡(支払回数･ﾎﾞｰﾅｽで調整ください｡)*/
	public static final String L000033E = "L000033E";
	/**	ﾎﾞｰﾅｽ加算分の借入金額は分割支払金合計の半額未満で入力してください。*/
	public static final String L000034E = "L000034E";
	/**	ユーザＩＤまたはパスワードに誤りがあります。*/
	public static final String M000001E = "M000001E";
	/**	正しいユーザＩＤとパスワードを入力してください。*/
	public static final String M000002E = "M000002E";
	/**	固体番号認証でエラーの為ログインできません。*/
	public static final String M000003E = "M000003E";
	/**	ユーザＩＤは必須入力項目です。*/
	public static final String M000004E = "M000004E";
	/**	パスワードは必須入力項目です。*/
	public static final String M000005E = "M000005E";
	/**ユーザＩＤは6桁以内で入力してください。*/
	public static final String M000006E = "M000006E";
	/**	パスワードは8桁以内で入力してください。*/
	public static final String M000007E = "M000007E";
	/**	ユーザＩＤは半角のアルファベットか数字を入力してください。*/
	public static final String M000008E = "M000008E";
	/**	整理番号は存在しません。*/
	public static final String M000009E = "M000009E";
	/**	照会日選択画面より選択してください。*/
	public static final String M000010E = "M000010E";
	/**	ご利用の端末は使用できません。*/
	public static final String M000011E = "M000011E";
//	 ADD BY SUNJIAYANG FOR GEA2_SECONDの申込変更用メッセージを追加 2014/01/14 START
	/**	当該お申\込み内容は状態が変更されているか、エラーが発生しています。申\込照会画面に戻りご確認ください。*/
	public static final String M000012E = "M000012E";
	/**	このお申\込は再審査が必要となります。よろしいでしょうか？*/
	public static final String M000013E = "M000013E";
	/**	お申込内容を変更します。よろしいでしょうか？*/
	public static final String M000014E = "M000014E";
	/**	審査が通過しませんでした。原因について、当社営業担当へお問い合わせください。*/
	public static final String M000015E = "M000015E";
	
	/**for API*/
	/**アカント作成メール標題*/
	public static final String ML000001 = "ML000001";
	/**SECOND パスワード再設定のご案内*/
	public static final String ML000002 = "ML000002";
	/**SECOND アカウントのメンテンスのご案内*/
	public static final String ML000003 = "ML000003";
	public static final String ML000004 = "ML000004";
	// 20160926 Add by YinDedong for FX注文書対応 Start
	public static final String ML000005 = "ML000005";
	// 20160926 Add by YinDedong for FX注文書対応 End
	// 2018/05 案内メール統合 add start
	/** メール種類②の標題 */
	public static final String ML000009 = "ML000009";
	/** メール種類③の標題 */
	public static final String ML000010 = "ML000010";
	// 2018/05 案内メール統合 add end
	// 20181211 Add by wangwm for 大和冷機 Start
	/** メール標題 */
	public static final String ML000011 = "ML000011";
	// 20181211 Add by wangwm for 大和冷機 End
	// add by wangwm 2019.02.12 Web Smart Second対応 Start
	public static final String ML000012 = "ML000012";
	public static final String ML000013 = "ML000013";
	public static final String ML000014 = "ML000014";
	public static final String ML000015 = "ML000015";
	// add by wangwm 2019.02.12 Web Smart Second対応 End
	public static final String IF000001 = "IF000001";
	public static final String ES000001 = "ES000001";
	public static final String EB000001 = "EB000001";
	// 20181211 Add by wangwm for 大和冷機 Start
	/** メール標題 */
	public static final String ML000016 = "ML000016";
	/** メール標題 */
	public static final String ML000017 = "ML000017";
	/** メール標題 */
	public static final String ML000018 = "ML000018";
	// 20181211 Add by wangwm for 大和冷機 End
//	 ADD BY SUNJIAYANG FOR GEA2_SECONDの申込変更用メッセージを追加 2014/01/14 END

}
