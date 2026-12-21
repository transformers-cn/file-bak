package jp.co.smfl.base.service;

import java.util.Map;

/**
 * 概要： SvfSingleService.java (PDF生成、出力クラスのインタフェース。)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public interface SvfSingleService {
	/**
	 * コンストラクタ。 XMLから、form・query・PDFFileのファイル格納ディレクトリ、
	 * 印刷データベースの接続文字列・ユーザ名・パスワードを取得し、 SVF印刷サーバ初期化を行う。
	 */
	void initialize(String userid);

	/**
	 * SVF帳票オブジェクトに対し、値の設定を行うメソッド。
	 *
	 * @param String key セットするフィールド
	 * @param String value セットする値
	 * @return None 返り値なし
	 */
	void VrsOut(String key, String value);

	/**
	 * SVF帳票オブジェクトフィールドに値の設定を行うメソッド。
	 *
	 * @param elements 元素集合
	 * @return None 返り値なし
	 */
	void VrsOut(Map<String, String> elements);

	/**
	 * SVF帳票オブジェクトに対し、テンプレートファイルの設定を行うメソッド。
	 *
	 * @param String value テンプレートファイル
	 * @param String mode 出力形式(PDF)
	 * @return None 返り値なし
	 */
	void VrSetForm(String value, int mode);

	/**
	 * SVF帳票オブジェクトに対し、ページの終了位置を設定するメソッド。 出力したデータの印刷を開始します。この関数はVrSetForm関数の
	 * 出力モードが「０」または「１」のとき有効です。 VrSetForm関数の出力モードが「４」または「５」の時は何もせず 正常（０）を返します。
	 *
	 * @return None 返り値なし
	 */
	void VrEndPage();

	/**
	 * SVF帳票オブジェクトに対し、ページの出力を設定するメソッド。 出力モードが「０」に時、ページを出力しない。 出力モードが「１」に時、ページを出力します。
	 *
	 * @return None 返り値なし
	 */
	void VrPage(String Page);

	/**
	 * 明細レコードにデータを出力しおえたことをSVFに指示します。 この関数はVrSetForm関数の出力モードが「４」または「５」の時に
	 * 有効です。出力モードが「０」または「１」のときは何もしないで正常（０） を返します。
	 *
	 * @return None 返り値なし
	 */
	void VrEndRecord();

	/**
	 * 出力PDFファイルをSVFに設定するメソッド
	 *
	 * @param String value テンプレートファイル
	 * @return None 返り値なし
	 */
	void VrSetSpoolFileName2(String filePath, String uid, String fileName);

	/**
	 * フォームの実行を行う。 設定完了のフォームを吐き出す。
	 */
	void VrPrint();

	/**
	 * レポートライターモードで指定した帳票の印刷を実行する。 合わせてSVFの終了処理を行う。
	 */
	void VrQuit();

	/**
	 * PDFのURLパスを生成する
	 * 
	 * @return PDFのURLパス
	 */
	String getFileName();

	/**
	 * ページ数を取得
	 * 
	 * @return pageNumber ページ数
	 */
	int getPage();

	/**
	 * SVF帳票オブジェクトに対し、値の設定を行うメソッド。
	 * 
	 * @param String key セットするフィールド
	 * @param String value セットする値
	 * @return None 返り値なし
	 */
	void VrsOut(String string, long value);

	/**
	 * 出力フィールドの太字属性を設定します。
	 */
	void setBoldField(String string);

	/**
	 * 太字にした出力フィールドを元に戻します。
	 */
	void resetBoldField(String string);

	/**
	 * ページ当りの明細数を設定します。
	 */
	void setLinePerPage(int i);

	/**
	 * 出力明細数がページ当りの明細数以上になったかどうかを判定します。
	 */
	boolean isLineOverflow();

	/**
	 * 改ページ処理を行います。
	 */
	void nextPage(int mode);

	/**
	 * 明細行番号をインクリメントします。
	 */
	void inclementLine();

	/**
	 * ＰＤＦ出力の終了処理を行います。
	 */
	void close();

	/**
	 * ページの終了を設定します。 <BR>
	 * このメソッドを呼び出すと 次の明細出力前にヘッダ出力が行われます。
	 */
	void restartPage();

}
