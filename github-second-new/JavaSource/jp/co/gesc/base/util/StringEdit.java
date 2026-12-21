package jp.co.gesc.base.util;


/**
 * 文字列変換クラス<BR>
 *
 * 文字列の変換を行うための機能をまとめたクラスである。
 *
 * @author      NEC
 * @version     1.0     
 */
public class StringEdit
{
    //-------------------------------------------------------
	// 変数宣言
    //-------------------------------------------------------

	/**
	 * コンストラクタ
	 */
	private StringEdit(){};
	
    /**
     * 前後方１バイト空白削除<BR>
     *
     * 指定された文字列から前後の１バイトの空白を取り除く。
     *
     * @param   strCheck    変換対象の文字列
     * @return  変換後の文字列が返却される。
     */
    public static String trim1Byte(String strCheck)
    {
        // nullなら
        if (strCheck == null)
        {
            return ("");
        }

        return (strCheck.trim());
    }

    /**
     * 左にパディングする<BR>
     *
     * 指定された文字列の左側にパディングを行い、指定された桁
     * 数の文字列を作成する。入力文字列が出力桁数を超えている
     * 場合にはそのまま返却される。空またはnullが指定された場
     * 合には全ての文字がパディング文字となる。
     *
     * @param   strBase     入力文字列
     * @param   cPadChar    パディング文字
     * @param   iOutSize    作成する文字列の桁数
     * @return  変換後の文字列が返却される。
     */
    public static String padLeft(String strBase, char cPadChar, int iOutSize)
    {
        // 入力文字列がnullなら
        if (strBase == null)
        {
            // 空とする
            strBase = "";
        }
        // 入力文字列の桁数を得る
        int iBaseLen = strBase.length();
        // 出力桁数以上なら
        if (iBaseLen >= iOutSize)
        {
            return (strBase);
        }
        // 変換後の文字列
        String strOutValue = "";
        // 出力桁数になるまで
        for (iOutSize -= iBaseLen; iOutSize > 0; iOutSize--)
        {
            // 前にパディング文字を補う
            strOutValue += cPadChar;
        }
        // 元の文字列を結合する
        strOutValue += strBase;

        return (strOutValue);
    }

    /**
     * 右にパディングする<BR>
     *
     * 指定された文字列の右側にパディングを行い、指定された桁
     * 数の文字列を作成する。入力文字列が出力桁数を超えている
     * 場合にはそのまま返却される。空またはnullが指定された場
     * 合には全ての文字がパディング文字となる。
     *
     * @param   strBase     入力文字列
     * @param   cPadChar    パディング文字
     * @param   iOutSize    作成する文字列の桁数
     * @return  変換後の文字列が返却される。
     */
    public static String padRight(String strBase, char cPadChar, int iOutSize)
    {
        // 入力文字列がnullなら
        if (strBase == null)
        {
            // 空とする
            strBase = "";
        }
        // 入力文字列の桁数を得る
        int iBaseLen = strBase.length();
        // 出力桁数以上なら
        if (iBaseLen >= iOutSize)
        {
            return (strBase);
        }
        // 変換後の文字列に元の文字列を設定する
        String strOutValue = strBase;
        // 出力桁数になるまで
        for (iOutSize -= iBaseLen; iOutSize > 0; iOutSize--)
        {
            // 前にパディング文字を補う
            strOutValue += cPadChar;
        }

        return (strOutValue);
    }
}
