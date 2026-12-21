package jp.co.gesc.base.util ;

import  java.util.* ;
import  java.math.* ;

/**
 *  型変換や文字列の編集を行うクラスです。
 *  <BR>
 *    　主として static のメソッドで構成されます。
 *  <BR>
 *      このため、ほとんどの場合
 *      コンストラクタを呼び出す必要はありません。
 */
public  class ConvertUtility
{
    //------------------- Contsructors ---------------------

    /**
     *  デフォルトコンストラクタ。
     */
    public  ConvertUtility( )
    {
    }

    //---------------------- public ------------------------

    /**
     *  null を空文字列に変換します。
     *    　null でない文字列はそのままです。
     *
     *  @param  argString   変換対象の文字列
     *  @return   変換された文字列 (null 以外)
     */
    public  static  String  notNull ( String argString )
    {
        return( (argString != null) ? argString : "" );
    }
    /**
     *  文字列か空かどうかを判定します。
     *
     *  @param  argString   判定対象の文字列
     *  @return   true：文字列が null または空文字列／
     *            false：文字列は１文字以上
     */
    public  static  boolean isEmptyString ( String argString )
    {
        if ( argString == null )  return  true ;
        return( argString.length() <= 0 );
    }
    /**
     *  文字列か空または全て空白かどうかを判定します。
     *
     *  @param  argString   判定対象の文字列
     *  @return   true：文字列が null、空文字列 または全て空白／
     *            false：文字列は１文字以上
     */
    public  static  boolean isBlankString ( String argString )
    {
        if ( isEmptyString(argString) )   return  true ;

        for ( int idx=0 ;  idx < argString.length() ;  idx ++ )
            if ( ! isBlankCharacter( argString.charAt(idx) ) )
                return  false ;

        return  true ;
    }

    /**
     *  文字が空白かどうかを判定します。
     *  <BR>TAB、改行文字等は空白文字とは判定しません (false となります)。
     *      空白文字と判定されるのは半角スペースおよび全角スペースのみです。
     *  @param  argChar   判定対象の文字
     *  @return   true：空白文字／false：空白以外の文字
     */
    public  static  boolean isBlankCharacter( char argChar )
    {
        return( (argChar == ' ') || (argChar == '　') );
    }

    //------------- Convert integer to string

    /**
     *  int 値を文字列に変換します。
     *  <BR><BR>
     *      toStringFromInt( 20 ) == "20"
     *
     *  @param  argValue    文字列に変換する int 値
     *  @return   数値を変換した文字列 (１０進形式)
     */
    public  static  String  toString( int argValue )
    {
        Integer tempValue = new Integer( argValue );
        return( tempValue.toString() );
    }

    /**
     *  long 値を文字列に変換します。
     *  <BR><BR>
     *      toStringFromInt( 20L ) == "20"
     *
     *  @param  argValue    文字列に変換する long 値
     *  @return   数値を変換した文字列 (１０進形式)
     */
    public  static  String  toString( long argValue )
    {
        BigInteger tempValue = BigInteger.valueOf( argValue );
        return( tempValue.toString() );
    }

    /**
     *  int 値をカンマ文字列に変換します。
     *  <BR><BR>
     *      toStringFromInt( 1234 ) == "1,234"
     *
     *  @param  argValue    文字列に変換する long 値
     *  @return   数値を変換した文字列 (１０進形式)
     */
    public  static  String  toCommaString( int argValue )
    {
        return( toCommaString((long)argValue) );
    }
    /**
     *  long 値をカンマ文字列に変換します。
     *  <BR><BR>
     *      toStringFromInt( 1234L ) == "1,234"
     *
     *  @param  argValue    文字列に変換する long 値
     *  @return   数値を変換した文字列 (１０進形式)
     */
    public  static  String  toCommaString( long argValue )
    {
        BigInteger tempValue = BigInteger.valueOf( argValue );
        return( ((tempValue.signum() < 0) ? "-" : "") +
                insertStringEachColumn( tempValue.abs().toString(), ",", -3) );
    }

    /**
     *  int 値を前０付文字列に変換します。
     *  <BR>
     *  <BR>to0PadString(    23, 4 ) ==  "0023"
     *  <BR>to0PadString( 12345, 4 ) == "12345"
     *  <BR>to0PadString(   -23, 4 ) ==  "-023"
     *
     *  @param  argValue    文字列に変換する int 値
     *  @param  argLength   前０を含めた桁数
     *  @return   数値を変換した前０付文字列 (１０進形式)
     */
    public  static  String  toZeroPadString( int argValue, int argLength )
    {
        return( paddingNumeralString( toString(argValue), argLength ) );
    }
    /**
     *  long 値を前０付文字列に変換する
     *      to0PadString(    23L, 4 ) ==  "0023"
     *      to0PadString( 12345L, 4 ) == "12345"
     *      to0PadString(   -23L, 4 ) ==  "-023"
     *
     *  @param  argValue    文字列に変換する int 値
     *  @param  argLength   前０を含めた桁数
     *  @return   数値を変換した前０付文字列 (１０進形式)
     */
    public  static  String  toZeroPadString( long argValue, int argLength )
    {
        return( paddingNumeralString( toString(argValue), argLength ) );
    }
    /**
     *  <B><I>推奨しません</I></B>
     *    　toZeroPadString を使用してください。
     *  <BR>int 値を前０付文字列に変換します。
     *
     *  @param  argValue    文字列に変換する int 値
     *  @param  argLength   前０を含めた桁数
     *  @return   数値を変換した前０付文字列 (１０進形式)
     */
    public  static  String  to0PadString( int argValue, int argLength )
    {
        return( toZeroPadString( argValue, argLength ) );
    }
    /**
     *  <B><I>推奨しません</I></B>
     *    　toZeroPadString を使用してください。
     *  <BR>long 値を前０付文字列に変換します。
     *
     *  @param  argValue    文字列に変換する long 値
     *  @param  argLength   前０を含めた桁数
     *  @return   数値を変換した前０付文字列 (１０進形式)
     */
    public  static  String  to0PadString( long argValue, int argLength )
    {
        return( toZeroPadString( argValue, argLength ) );
    }

    //------------- Convert string to integer

    /**
     *  文字列を int に変換します。
     *  <BR>
     *  <BR>toIntFromString( "46" ) == 46
     *
     *  @param  argString   int値に変換する文字列
     *  @return   変換した数値
     */
    public  static  int toIntValue( String argString )
    {
        return( (int) toLongValue(argString) );
    }
    /**
     *  文字列を long に変換します。
     *  <BR>
     *  <BR>toLongFromString( "46" ) == 46
     *
     *  @param  argString   long値に変換する文字列
     *  @return   変換した数値
     */
    public  static  long  toLongValue( String argString )
    {
        BigInteger tempInteger = new BigInteger( argString );
        return( tempInteger.longValue() );
    }

    //------------- Edit strings

    //----- Padding

    /**
     *  文字列の前方パディングを行います。
     *    　元の文字列の前に、指定の文字列を繰り返し付加して
     *    文字列の長さを指定の文字数にします。
     *  <BR>
     *  <BR>paddingLeft( "ABC",    "*", 5 ) == "**ABC"
     *  <BR>paddingLeft( "ABCDEF", "*", 4 ) == "ABCDEF"
     *
     *  @param  sourceString          元になる文字列
     *  @param  paddingCharacter      追加(パディング)する文字列
     *  @param  lengthOfAfterPadding  パディング後の桁数
     *  @return   変換した数値
     */
    public  static  String  paddingLeft( String sourceString,
                                         String paddingCharacter,
                                         int    lengthOfAfterPadding )
    {
        int   sourceLength = sourceString.length() ;

        // 元文字列が指定された桁数より長ければパディングは行わない
        if ( sourceLength >= lengthOfAfterPadding )
        {
            return  sourceString ;
        }

        // 指定桁以上になるまで、文字列の前にパディング文字列を追加する
        String  workString = new String( sourceString );
        while ( workString.length() < lengthOfAfterPadding )
        {
            workString = paddingCharacter + workString ;
        }

        // 指定桁分のみを返す (パディング文字列が２桁以上の場合に対応)
        return( workString.substring( workString.length() - lengthOfAfterPadding ) );
    }

    /**
     *  文字列の後方パディングを行います。
     *    　元の文字列の後に、指定の文字列を繰り返し付加して
     *    文字列の長さを指定の文字数にします。
     *  <BR>
     *  <BR>paddingRight( "ABC",    "*", 5 ) == "ABC**"
     *  <BR>paddingRight( "ABCDEF", "*", 4 ) == "ABCDEF"
     *
     *  @param  sourceString          元になる文字列
     *  @param  paddingCharacter      追加(パディング)する文字列
     *  @param  lengthOfAfterPadding  パディング後の桁数
     *  @return   変換した数値
     */
    public  static  String  paddingRight( String sourceString,
                                          String paddingCharacter,
                                          int    lengthOfAfterPadding )
    {
        int   sourceLength = sourceString.length() ;

        // 元文字列が指定された桁数より長ければパディングは行わない
        if ( sourceLength >= lengthOfAfterPadding )
        {
            return  sourceString ;
        }

        // 指定桁以上になるまで、文字列の後にパディング文字列を追加する
        String  workString = new String( sourceString );
        while ( workString.length() < lengthOfAfterPadding )
        {
            workString = workString + paddingCharacter ;
        }

        // 指定桁分のみを返す (パディング文字列が２桁以上の場合に対応)
        return( workString.substring( 0, lengthOfAfterPadding ) );
    }

    //----- Spearate or concatenate

    /**
     *  文字列の分解を行います。
     *    　文字列を一定文字数毎に分解して String[] にします。
     *  <BR>空文字列や null を指定すると
     *      空文字列が１つだけ含まれる文字列リストが返されます。
     *  <BR>文字数に０を指定すると
     *      指定した文字列だけが含まれる文字列リストが返されます。
     *  <BR>文字数に負の値を指定すると
     *      後から指定文字数毎に分解した文字列リストが返されます。
     *  <BR>
     *  <BR>separateString( "abcdefg", 3 ) == { "abc", "def", "g" }
     *  <BR>separateString( null     , 3 ) == { "" }
     *  <BR>separateString( "abc"    , 0 ) == { "abc" }
     *  <BR>separateString( "abcdefg", 3 ) == { "a", "bcd", "efg" }
     *
     *  @param  argString   分解する文字列
     *  @param  argColumn   文字数 (何文字毎に分解するか)
     *  @return   分解された文字列のリスト
     */
    public  static  String[]  separateString( String  argString,
                                              int     argColumn   )
    {
        // 元文字列が空なら、空文字列１つだけのリストを返す
        if ( argString == null )
        {
            return( new String[] {""} );
        }
        if ( argString.length() <= 0 )  // 空文字列
        {
            return( new String[] {""} );
        }
        // 区切る文字数が０なら、指定文字列だけのリストを返す
        if ( argColumn == 0 )
        {
            return( new String[] { argString } );
        }

        // argColumn の絶対値
        int theColumn = (int) BigInteger.valueOf((long)argColumn).abs().longValue();
        // いくつの文字列に分解されるか
        int numberOfList = (int)( (argString.length() + theColumn - 1) / theColumn );
        // 分解した文字列を設定するリスト
        String[]  separatedString = new String[ numberOfList ];

        int length = argString.length( );

        //----- 前から指定桁毎に分解する
        if ( argColumn > 0 )
        {
            int maxIndexOfField = numberOfList - 1;
            // 各フィールド毎に分解する (最後のフィールドを除く)
            for ( int idx = 0 ;  idx < maxIndexOfField ;  idx++ )
            {
                separatedString[idx] = argString.substring(
                                                    ( idx    * theColumn),
                                                    ((idx+1) * theColumn)  );
            }
            // 最後のフィールドを取り出す
            separatedString[maxIndexOfField]
                    = argString.substring( maxIndexOfField * theColumn );
        }
        //----- 後方から指定桁毎に分解する
        else
        {
            // 最初のフィールドの文字数
            int lengthTop = ((length - 1) % theColumn) + 1 ;

            // 最初のフィールドを取り出す
            separatedString[0] = argString.substring( 0, lengthTop );
            // ２つ目のフィールドから分解する
            for ( int idx = 1 ;  idx < numberOfList  ;  idx++ )
            {
                separatedString[idx] = argString.substring(
                                            ((idx-1) * theColumn + lengthTop),
                                            ( idx    * theColumn + lengthTop)  );
            }
        }

        return  separatedString ;
    }

    /**
     *  文字列の連結を行います。
     *  <BR>String[] の文字列リストに含まれる文字列を全て連結します。
     *    　文字列リストの各文字列の間には、指定した区切り文字が挿入されます。
     *  <BR>
     *  <BR>concatenateString( {"abc","123","XYZ"},  "--" ) == "abc--123--XYZ"
     *  <BR>concatenateString( {"Peach","Banana" },  ""   ) == "PeachBanana"
     *
     *  @param  argStringList   連結する文字列のリスト
     *  @param  argDelimiter    文字列間に入れる連結区切り文字
     *  @return   連結さた文字列
     */
    public  static  String  concatenateString(  String[]  argStringList,
                                                String    argDelimiter   )
    {
        // リストに文字列無い場合は、空文字列を返す
        if ( argStringList == null )
        {
            return  "" ;
        }
        if ( argStringList.length <= 0 )
        {
            return  "" ;
        }

        // 連結用文字列が null なら "" として処理を継続する
        String  delimiter = (argDelimiter == null) ? "" : argDelimiter ;

        // 文字列を連結する
        String  concatString = argStringList[0] ;
        for ( int idx = 1 ;  idx < argStringList.length ;  idx ++ )
        {
            concatString = concatString + delimiter + argStringList[idx] ;
        }

        return  concatString ;
    }

    /**
     *  一定文字毎に文字列を挿入します。
     *  <BR>元文字列が空文字列や null の時は空文字列が返されます
     *      (このメソッドが null を返すことはありません)。
     *  <BR>挿入する文字列が空文字列や null の時は
     *      元の文字列がそのまま返されます。
     *  <BR>文字数に０を指定すると元文字列がそのまま返されます。
     *  <BR>文字数に負の値を指定すると
     *      後から指定文字数毎に指定文字列を挿入します。
     *  <BR>
     *  <BR>insertStringEachTime( "ABCDE", "-",  3 ) == "ABC-DE"
     *  <BR>insertStringEachTime( "ABCDE", "-",  0 ) == "ABCDE"
     *  <BR>insertStringEachTime( "ABCDE", "-", -3 ) == "AB-CDE"
     *
     *  @param  argOriginalString   元の文字列
     *  @param  argInsertString     挿入する文字列
     *  @param  argColumnParLine    文字数 (何文字毎に挿入するか)
     *  @return     編集された文字列
     */
    public  static  String  insertStringEachColumn( String  argOriginalString,
                                                    String  argInsertString,
                                                    int     argColumnParLine )
    {
        //  元文字列が null なら、空文字列を返す
        if ( argOriginalString == null )
        {
            return  "" ;
        }
        //  挿入文字列が指定されていないか、挿入周期が不正なら編集はしない
        if ( (argInsertString == null) || (argColumnParLine == 0) )
        {
            return  argOriginalString ;
        }

        return( concatenateString( separateString(argOriginalString, argColumnParLine),
                                   argInsertString ) );
    }

    /**
     *  郵便番号をハイフン入りの形式に編集します。
     */
    public  static  String  yuubinNoWithHyphen( String argYuubin )
    {
    	// ADD BY HUDONG FOR SBK[0006100059] START
    	if (argYuubin == null) {
    		return "";
    	}
    	// ADD BY HUDONG FOR SBK[0006100059] END
        return( (argYuubin.length() <= 3)
                    ? argYuubin
                    : (argYuubin.charAt(3) == '-')
                            ? argYuubin
                            : argYuubin.substring(0,3) +"-"+ argYuubin.substring(3) );
    }
    /**
     *  郵便番号をハイフン入りの形式に編集します。
     *  <BR><B>推奨しません。</B>
     *    　このメソッドは初期の版との互換のために残しています。
     *  <BR>yuubinNoWithHyphen メソッドを使用してください。
     */
    public  static  String  yuubinCodeWithHyphen( String argYuubin )
    {
        return  yuubinNoWithHyphen(argYuubin);
    }

    //---------------------- private -----------------------

    //----- 負値の文字列に、前０を挿入する ("-12" --> "-0012")
    private static  String  paddingNumeralString( String argNumeralString,
                                                  int    lengthOfAfterPadding )
    {
        // 元文字列が指定桁より長ければそのまま返す
        if ( argNumeralString.length() >= lengthOfAfterPadding )
        {
            return  argNumeralString ;
        }

        // "-" 記号を探す (先頭を１とする)
        int   indexOfMinos = argNumeralString.indexOf( "-" ) + 1;
        // "-" 記号が無ければ(正の値なら) 単純に前"0" を付加する
        if ( indexOfMinos <= 0 )
        {
            return( paddingLeft( argNumeralString, "0", lengthOfAfterPadding) );
        }
        // "-" があれば(負の値なら) "-" と 数字との間に "0" を挿入する
        else
        {
            return( argNumeralString.substring(0, indexOfMinos)
                    + paddingLeft( argNumeralString.substring(indexOfMinos),
                                   "0", (lengthOfAfterPadding-indexOfMinos) ) );
        }
    }
}
//----- End of  class ConvertUtility
