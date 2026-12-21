package jp.co.gesc.base.util ;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/**
 *  日付(年月日) を扱うクラスです。
 *  <BR>日付は GregorianCalendar を使用しています。
 *    　そのため、日付の補正などは GregorianCalendar に依存します。
 *  <BR>
 *  <BR>年は西暦４桁で処理されます。
 *    　２桁の年は必要に応じて４桁に補正されます。
 *    　この補正は、このクラスの static メソッドである
 *      convertYear2to4() により行われます。
 *  <BR>
 *  <BR>月は１～１２で表現します。
 *    　GregorianCalendar の表現(０～１１)と異なる点に注意してください。
 *  <BR>
 *  <BR>日付文字列による日付の設定や取得が可能です。
 *    　日付文字列は YYYYMMDD形式です。
 *    　年の部分は４桁未満でも構いませんが、
 *      月、日は前０付きの２桁でなければなりません。
 *  <BR>(例)　2001年５月１日 --> 2001<U>0501</U>
 *  <BR>　　　 794年３月３日 -->  <U>794</U>0303
 */
public  class Hiduke   implements  Serializable
{
    //--------------------- Constant -----------------------

    // 年が２桁の場合の、１９００年代と２０００年代のしきい値
    private static  final   int CENTURY_SHIKIICHI = 50 ;

    //------------------- Contsructors ---------------------

    /**
     *  デフォルトコンストラクタ。
     *  <BR>既定の日付で Hiduke を構築します。
     */
    public  Hiduke( )
    {
        _calendar = new GregorianCalendar( );
        clear( );
    }

    /**
     *  コピーコンストラクタ。
     *  <BR>指定の日付の Hiduke を構築します。
     *
     *  @param  argHiduke   日付
     */
    public  Hiduke( Hiduke argHiduke )
    {
        this( );
        copy( argHiduke );
    }

    /**
     *  コンストラクタ。
     *  <BR>指定の日付文字列で Hiduke を構築します。
     *
     *  @param  argHiduke   日付文字列
     */
    public  Hiduke( String argHiduke )
    {
        this( );
        setHiduke( argHiduke );
    }

    //---------------------- public ------------------------

    //----- 年月日

    /**
     *  日付を設定します。
     *
     *  @param  argHiduke   日付
     */
    public  void  setHiduke( Hiduke argHiduke )
    {
        copy( argHiduke );
    }
    /**
     *  文字列を元に日付を設定します。
     *
     *  @param  argHiduke   日付
     *  @param  separator   年月日の区切り文字
     */
    //public  void  setHiduke( String argHiduke, String separator )
    //{
    //}
    /**
     *  文字列を元に日付を設定します。
     *
     *  @param  argHiduke   日付文字列
     */
    public  void  setHiduke( String argHiduke )
    {
        int length = argHiduke.length( );
        setYear ( argHiduke.substring(0, length-4 ));  // 下４桁を除く部分
        setMonth( argHiduke.substring(length-4, length-2));  // 下３，４桁目
        setDay  ( argHiduke.substring(length-2));            // 最後の２桁
    }
    /**
     *  日付を取得します。
     *
     *  @return   日付
     */
    public  Hiduke  getHiduke( )
    {
        return  this ;
    }

    /**
     *  日付を文字列で取得します。
     *
     *  @param  separatorString   年月日の区切り文字
     *  @return   日付文字列
     */
    public  String  getHidukeString( String separatorString )
    {
        return(
                (separatorString == null)
                                ? getHidukeString("")
                                : (   getYearString ( ) + separatorString
                                    + getMonthString( ) + separatorString
                                    + getDayString  ( )
                                  )
              );
    }
    /**
     *  日付を区切り文字無しの文字列で取得します。
     *
     *  @return   日付文字列
     */
    public  String  getHidukeString( )
    {
        return( getHidukeString(null) );
    }

    /**
     *  日付を和暦文字列で取得します。
     *
     *  @param  addGengou         true＝元号を付加／false＝元号無し(年のみ)
     *  @param  separatorString   年月日の区切り文字
     *  @return   日付文字列(和暦)
     */
    public  String  getHidukeStringByWareki( String separatorString, boolean addGengou )
    {
        return(
                (separatorString == null)
                                ? getHidukeStringByWareki("")
                                : (   getYearStringByWareki ( addGengou )
                                    + separatorString + getMonthString( )
                                    + separatorString + getDayString  ( )
                                  )
              );
    }
    /**
     *  日付を元号無しの和暦文字列で取得します。
     *
     *  @param  separatorString   年月日の区切り文字
     *  @return   日付文字列(和暦)
     */
    public  String  getHidukeStringByWareki( String separatorString )
    {
        return( getHidukeStringByWareki(separatorString, false) );
    }

    /**
     *  日付を設定します。
     *
     *  @param  argDate   日付 (DATE オブジェクト)
     */
    public  void  setTime( Date argDate )
    {
        _calendar.setTime( argDate );
        clearDisableField( );
    }
    /**
     *  日付を設定します。
     *
     *  @return   日付 (DATE オブジェクト)
     */
    public  Date  getTime( )
    {
        return( _calendar.getTime( ) );
    }

    //--------- 年

    /**
     *  年を設定します。
     *  <BR>指定した年が２桁の場合は４桁の西暦年に補正されます。
     *
     *  @param  argYear   西暦年
     */
    public  void  setYear( int argYear )
    {
        setYearNoAdjust( convertYear2to4(argYear) );
    }
    /**
     *  文字列で年を設定します。
     *  　文字列が不正な場合の動作は定義されていません。
     *  <BR>指定した年が２桁の場合は４桁の西暦年に補正されます。
     *
     *  @param  argYear   西暦年を示す文字列
     */
    public  void  setYear( String argYear )
    {
        setYearNoAdjust( convertYear2to4(argYear) );
    }
    /**
     *  年を設定します。
     *  <BR>２桁→４桁の補正は行いません。
     *    　２桁年を指定すると指定した年がそのまま設定されます。
     *
     *  @param  argYear   西暦年
     */
    public  void  setYearNoAdjust( int argYear )
    {
        _calendar.set( Calendar.YEAR, argYear );
    }
    /**
     *  文字列で年を設定します。
     *  　文字列が不正な場合の動作は定義されていません。
     *  <BR>２桁→４桁の補正は行いません。
     *    　２桁年を指定すると指定した年がそのまま設定されます。
     *
     *  @param  argYear   西暦年
     */
    public  void  setYearNoAdjust( String argYear )
    {
        setYearNoAdjust( ConvertUtility.toIntValue(argYear) );
    }
    /**
     *  年を取得します。
     *
     *  @return   西暦年
     */
    public  int getYear( )
    {
        return( _calendar.get( Calendar.YEAR ) );
    }

    /**
     *  年を文字列で取得します。
     *  <BR>４桁未満の年を設定している場合、文字列の長さも４桁未満となります。
     *
     *  @return   西暦年文字列
     */
    public  String  getYearString( )
    {
        return( getYearByNoEditString( ) );
    }
    /**
     *  年を文字列で取得します。
     *  <BR>４桁未満の年を設定している場合、文字列の長さも４桁未満となります。
     *  <BR><BR>
     *  setYear( 794 );<BR>
     *  getYearString( ) == "794"   // != "0794"
     *
     *  @return   西暦年文字列
     */
    public  String  getYearByNoEditString( )
    {
        return( ConvertUtility.toString( getYear() ) );
    }
    /**
     *  年の下２桁を文字列で取得します。
     *  　文字列は前０付きの２桁です。
     *  <BR>注：紀元前(年＜０)の場合、前０は付加されません。
     *  <BR><BR>
     *  setYear( 2001 );<BR>
     *  getYearBy2LetterString( ) == "01"
     *
     *  @return   ２桁の年文字列
     */
    public  String  getYearBy2LetterString( )
    {
        return( ConvertUtility.to0PadString( (getYear() / 100), 2 ) );
    }

    /**
     *  年を増減します。
     *
     *  @param  amount  年の増減量
     */
    public  void  addYear( int amount )
    {
        _calendar.add( Calendar.YEAR, amount );
    }

    /**
     *  和暦での年を取得します。
     *  <BR><BR>
     *  setYear( 2001 );<BR>
     *  getYearByWareki( ) == 13    // 2001年＝平成１３年
     *
     *  @return   和暦年文字列
     */
    public  int   getYearByWareki( )
    {
        return( Wareki.convertFromSeireki( getYear(),getMonth(),getDay() ).getYear() );
    }
    /**
     *  和暦での年を文字列で取得します。
     *  　文字列は前０付きの２桁です。　元号は付加されません。
     *  <BR><BR>
     *  setYear( 2001 );<BR>
     *  getYearStringByWareki( ) == "13"    // 2001年＝平成１３年
     *
     *  @return   ２桁の和暦年文字列
     */
    public  String  getYearStringByWareki( )
    {
        return  getYearStringByWareki( false );
    }
    /**
     *  和暦での年を文字列で取得します。
     *  　文字列は前０付きの２桁です。
     *  　元号付加を指定した時、元号は記号(英大文字)で付加されます。
     *  <BR><BR>
     *  setYear( 2001 );<BR>
     *  getYearStringByWareki( true ) == "H13"
     *
     *  @param  addGengou   true＝元号を付加／false＝元号無し(年のみ)
     *  @return   元号＋２桁の和暦年文字列
     */
    public  String  getYearStringByWareki( boolean addGengou )
    {
        Wareki  wrkWareki = Wareki.convertFromSeireki( getYear(), getMonth(), getDay() );
        return( ((addGengou) ? wrkWareki.getGengouKigou() : "")
                + wrkWareki.getYearString() );
    }

    //--------- 月

    /**
     *  月を設定します。
     *
     *  @param  argMonth  月
     */
    public  void  setMonth( int argMonth )
    {
        _calendar.set( Calendar.MONTH, (argMonth - 1) );
    }
    /**
     *  月を取得します。
     *
     *  @return   月
     */
    public  int getMonth( )
    {
        return( _calendar.get( Calendar.MONTH ) + 1 );
    }

    /**
     *  文字列で年を設定します。
     *  　文字列が不正な場合の動作は定義されていません。
     *
     *  @param  argMonth  月を示す文字列
     */
    public  void  setMonth( String argMonth )
    {
        setMonth( ConvertUtility.toIntValue(argMonth) );
    }
    /**
     *  月を数字文字列で取得します。
     *  　文字列は前０付きの２桁です。
     *
     *  @return   ２桁の月文字列
     */
    public  String  getMonthString( )
    {
        return( getMonthBy2LetterString( ) );
    }
    /**
     *  月を数字文字列で取得します。
     *  　前０は付加されません。
     *
     *  @return   月文字列
     */
    public  String  getMonthByNoEditString( )
    {
        return( ConvertUtility.toString( getMonth() ) );
    }
    /**
     *  月を数字文字列で取得します。
     *  　文字列は前０付きの２桁です。
     *
     *  @return   ２桁の月文字列
     */
    public  String  getMonthBy2LetterString( )
    {
        return( ConvertUtility.to0PadString( getMonth(), 2 ) );
    }

    /**
     *  月を増減します。
     *
     *  @param  amount  月の増減量
     */
    public  void  addMonth( int amount )
    {
        _calendar.add( Calendar.MONTH, amount );
    }

    //--------- 日

    /**
     *  日を設定します。
     *
     *  @param  argDay  日
     */
    public  void  setDay( int argDay )
    {
        _calendar.set( Calendar.DAY_OF_MONTH, argDay );
    }
    /**
     *  日を取得します。
     *
     *  @return   日
     */
    public  int getDay( )
    {
        return( _calendar.get( Calendar.DAY_OF_MONTH ) );
    }

    /**
     *  文字列で日を設定します。
     *  　文字列が不正な場合の動作は定義されていません。
     *
     *  @param  argDay  日文字列
     */
    public  void  setDay( String argDay )
    {
        setDay( ConvertUtility.toIntValue(argDay) );
    }
    /**
     *  日を数字文字列で取得します。
     *  　文字列は前０付きの２桁です。
     *
     *  @return   ２桁の日文字列
     */
    public  String  getDayString( )
    {
        return( getDayBy2LetterString( ) );
    }
    /**
     *  日を数字文字列で取得します。
     *  　前０は付加されません。
     *
     *  @return   日文字列
     */
    public  String  getDayByNoEditString( )
    {
        return( ConvertUtility.toString( getDay() ) );
    }
    /**
     *  日を数字文字列で取得します。
     *  　文字列は前０付きの２桁です。
     *
     *  @return   ２桁の日文字列
     */
    public  String  getDayBy2LetterString( )
    {
        return( ConvertUtility.to0PadString( getDay(), 2 ) );
    }

    /**
     *  日を増減します。
     *
     *  @param  amount  日の増減量
     */
    public  void  addDay( int amount )
    {
        _calendar.add( Calendar.DAY_OF_MONTH, amount );
    }

    //--------- static methods

    /**
     *  ２桁の西暦年を４桁に変換します。
     *  <BR>２桁以外の年を指定しても変換は行いません。
     *    　つまり０～９９年を指定した場合に限り変換を行います。
     *
     *  @param  argYear   西暦年
     *  @return           ４桁に補正した西暦年
     */
    public  static  int convertYear2to4( int argYear )
    {
        // 既に２桁年の範囲外ならそのままとする
        if ( (argYear >= 100) || (0 > argYear) )
            return  argYear ;
        // ３桁以下ならしきい値で区切って４桁に変換
        return( (argYear < CENTURY_SHIKIICHI)
                            ? (argYear + 2000) : (argYear + 1900) );
    }
    /**
     *  ２桁の西暦年文字列を４桁に変換します。
     *  <BR>２桁以外の年を指定しても変換は行いません。
     *    　つまり０～９９年を指定した場合に限り変換を行います。
     *
     *  @param  argYear   西暦年文字列
     *  @return           ４桁の西暦年 (int)
     */
    public  static  int convertYear2to4( String argYear )
    {
        return( convertYear2to4( ConvertUtility.toIntValue(argYear) ) );
    }

    /**
     *  <B><I>推奨しません<I><B>
     *    　将来、このメソッドは削除されます。
     *  <BR>日付文字列の連結を行います。
     *
     *  @param  sourceString    元文字列
     *                          この文字列の後に次の日付文字列が連結される
     *  @param  appendString    targetString に続く日付文字列
     *  @param  separatorString 年月日の間の区切り文字
     */
    public  static  String  concatHidukeString( String  sourceString,
                                                String  appendString,
                                                String  separatorString )
    {
        if ( sourceString.length() > 0 )
        {
            return( sourceString.concat(separatorString).concat(appendString) );
        }
        else
        {
            return( sourceString.concat(appendString) );
        }
    }

    //------------- 日付の比較

    /**
     *  年が同じかどうか判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true：年が同じ／false：年が異なる
     */
    public  boolean equalYear( Hiduke argHiduke )
    {
        return( equalYear( argHiduke.getYear() ) );
    }
    /**
     *  年が同じかどうか判定します。
     *
     *  @param  argYear     年
     *  @return   true：年が同じ／false：年が異なる
     */
    public  boolean equalYear( int argYear )
    {
        return( getYear() == argYear );
    }
    /**
     *  月が同じかどうか判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true：月が同じ／false：月が異なる
     */
    public  boolean equalMonth( Hiduke argHiduke )
    {
        return( equalMonth( argHiduke.getMonth() ) );
    }
    /**
     *  月が同じかどうか判定します。
     *
     *  @param  argMonth    月
     *  @return   true：月が同じ／false：月が異なる
     */
    public  boolean equalMonth( int argMonth )
    {
        return( getMonth() == argMonth );
    }
    /**
     *  日が同じかどうか判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true：日が同じ／false：日が異なる
     */
    public  boolean equalDay( Hiduke argHiduke )
    {
        return( equalDay( argHiduke.getDay() ) );
    }
    /**
     *  日が同じかどうか判定します。
     *
     *  @param  argDay      日
     *  @return   true：日が同じ／false：日が異なる
     */
    public  boolean equalDay( int argDay )
    {
        return( getDay() == argDay );
    }

    /**
     *  日付が同じかどうか判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true：日付が同じ／false：日付が異なる
     */
    public  boolean equals( Hiduke argHiduke )
    {
        return(    equalYear ( argHiduke )
                && equalMonth( argHiduke )
                && equalDay  ( argHiduke ) );
    }

    /**
     *  今日の日付を取得します。
     *
     *  @return   今日の日付が設定された Hiduke
     */
    public  static  Hiduke  getToday( )
    {
        Hiduke  today = new Hiduke( );
        today.setToday( );
        return  today ;
    }
    /**
     *  今日の日付を設定します。
     */
    public  void  setToday( )
    {
        setTime( new Date() );
    }

    /**
     *  日付の比較を行います。
     *    　設定されている日付が指定の日付より後かどうかを判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true： 日付が指定の日より後      <BR>
     *            false：日付が同じか指定の日より前
     */
    public  boolean isAfter( Hiduke argHiduke )
    {
        if ( getYear() != argHiduke.getYear() )
            return( getYear() > argHiduke.getYear() );
        if ( getMonth() != argHiduke.getMonth() )
            return( getMonth() > argHiduke.getMonth() );
        return( getDay() > argHiduke.getDay() );
        //return( getYear() > _calendar.after( argHiduke.getTime() ) );
    }
    /**
     *  日付の比較を行います。
     *    　設定されている日付が指定の日付より前かどうかを判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true： 日付が指定の日より前      <BR>
     *            false：日付が同じか指定の日より後
     */
    public  boolean isBefore( Hiduke argHiduke )
    {
        if ( getYear() != argHiduke.getYear() )
            return( getYear() < argHiduke.getYear() );
        if ( getMonth() != argHiduke.getMonth() )
            return( getMonth() < argHiduke.getMonth() );
        return( getDay() < argHiduke.getDay() );
        //return( _calendar.before( argHiduke.getTime() ) );
    }

    /**
     *  日付が今日より後の日かどうかを判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true： 日付が明日以降の日      <BR>
     *            false：日付が今日か昨日以前の日
     */
    public  boolean isToday( )
    {
        return( equals( getToday() ) );
    }

    /**
     *  日付が今日より後の日かどうかを判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true： 日付が明日以降の日      <BR>
     *            false：日付が今日か昨日以前の日
     */
    public  boolean isAfterToday( )
    {
        return( isAfter( getToday() ) );
    }
    /**
     *  日付が今日より後の日かどうかを判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true： 日付が明日以降の日      <BR>
     *            false：日付が今日か昨日以前の日
     */
    public  boolean isFutuer( )
    {
        return  isAfterToday( );
    }
    /**
     *  日付が今日より前の日かどうかを判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true： 日付が昨日以前の日      <BR>
     *            false：日付が今日か明日以降の日
     */
    public  boolean isBeforeToday( )
    {
        return( isBefore( getToday() ) );
    }
    /**
     *  日付が今日より前の日かどうかを判定します。
     *
     *  @param  argHiduke   日付
     *  @return   true： 日付が昨日以前の日      <BR>
     *            false：日付が今日か明日以降の日
     */
    public  boolean isPast( )
    {
        return  isBeforeToday( );
    }

    //--------------------- protected ----------------------

    /**
     *  指定の Hiduke を設定します。
     */
    protected void  copy( Hiduke argHiduke )
    {
        setTime( argHiduke.getTime() );
    }

    /**
     *  このオブジェクトを初期状態にクリアします。
     */
    protected void  clear( )
    {
        _calendar.clear( );
        this.setYear ( 1900 );
        this.setMonth(    1 );
        this.setDay  (    1 );
        this.clearDisableField( );
    }
    /**
     *  このクラスで使用しない項目をクリアします。
     *  　Hiduke クラスでは時、分、秒がクリア対象となります。
     */
    protected void  clearDisableField( )
    {
        _calendar.set( Calendar.HOUR_OF_DAY,0 );
        _calendar.set( Calendar.MINUTE,     0 );
        _calendar.set( Calendar.SECOND,     0 );
    }

    //---------------------- private -----------------------

    /**
     *  日付を保持します  */
    private GregorianCalendar   _calendar ;

}
//----- End of  class Hiduke
