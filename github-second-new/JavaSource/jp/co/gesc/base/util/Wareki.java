package jp.co.gesc.base.util ;

import  java.util.* ;
import  java.io.Serializable ;

/**
 *  和暦(元号＋年) を扱うクラス
 */
public  class Wareki    extends     Gengou
                        implements  Serializable
{
    //--------------------- Constant -----------------------

    /**
     *  元号指定が無い和暦年の、昭和と平成のしきい値 <BR>
     *  このしきい値より大きい年は元号指定がない時は昭和として扱われます
     */
    private static  final   int WAREKI_SHIKIICHI  = 20 ;

    // int を返すメソッドのエラー時の戻り値
    private static  final   int WAREKI_ERROR_VALUE = -1 ;

    //------------------- Contsructors ---------------------

    /**
     *  デフォルトコンストラクタ
     */
    public  Wareki( )
    {
        super();
        _Year   = WAREKI_ERROR_VALUE ;
    }
    /**
     *  和暦を設定したオブジェクトを作成するコンストラクタ
     *
     *  @param  argGengou   元号 (GENGOU_* 定数を指定する)
     *  @param  argYear     和暦の年
     */
    public  Wareki( int argGengou, int argYear )
    {
        this();
        setWareki( argGengou, argYear );
    }
    /**
     *  和暦を設定したオブジェクトを作成するコンストラクタ
     *
     *  @param  argGengou   和暦オブジェクト
     */
    public  Wareki( Wareki argWareki )
    {
        this();
        setWareki( argWareki );
    }

    //---------------------- public ------------------------

    //------------------------------
    //  和暦オブジェクト自身を扱うメソッド
    //------------------------------

    /**
     *  和暦を設定します <BR>
     *  元号が不正な場合は値は設定されず、元の値が保持されまる
     *
     *  @param  argGengou   元号 (GENGOU_* 定数)
     *  @param  argYear     和暦の年
     */
    public  void  setWareki( int argGengou, int argYear )
    {
        if ( enableGengou( argGengou ) )
        {
            setGengou( argGengou );
            setYear  ( argYear   );
        }
    }
    /**
     *  和暦を設定します
     *
     *  @param  argWareki   和暦オブジェクト
     */
    public  void  setWareki( Wareki argWareki )
    {
        setWareki( argWareki.getGengou(), argWareki.getYear() );
    }
    
    
    /** unused 2019/03 del by ShanYi for 年号変更 start */
//    /**
//     *  和暦を設定します
//     *  元号は、和暦年を基にした既定の元号が適用されます
//     *
//     *  @param  argYear   和暦の年
//     */
//    public  void  setWareki( int argYear )
//    {
//        setWareki( getDefaultGengou(argYear), argYear );
//    }
    /** unused 2019/03 del by ShanYi for 年号変更 end */
    

    /**
     *  和暦を取得します
     *
     *  @return   和暦オブジェクト
     */
    public  Wareki  getWareki( )
    {
        return( new Wareki(this) );
    }

    //------------------------------
    //  和暦の年を扱うメソッド
    //------------------------------

    /**
     *  和暦の年を設定します。　元号はそのままです <BR>
     *  元号にそぐわない年であっても設定されます
     *
     *  @param  argYear   和暦の年
     */
    public  void  setYear( int argYear )
    {
        _Year = argYear ;
    }
    /**
     *  和暦年を取得します
     *
     *  @return   和暦の年
     */
    public  int getYear( )
    {
        return( _Year );
    }
    /**
     *  和暦年を文字列で取得します
     *
     *  @return   和暦年の２桁文字列
     */
    public  String  getYearString( )
    {
        return( (_Year > 0) ? ConvertUtility.to0PadString(_Year, 2) : null );
    }

    /**
     *  設定されている和暦の西暦年を取得します
     *
     *  @return   ４桁の西暦年
     */
    public  int getYearBySeireki( )
    {
        return( convertToSeireki( getGengou(), getYear() ) );
    }

    //------------------------------
    //  和暦～西暦変換関係のメソッド
    //------------------------------

    //------------- 和暦→西暦
    
    /** unused 2019/03 del by ShanYi for 年号変更 start */
//    /**
//     *  和暦年を西暦年に変換します <BR>
//     *  元号は、和暦年を基にした既定の元号が適用されます
//     *
//     *  @param  argYear     和暦の年
//     *  @return   ４桁の西暦年
//     */
//    public  static  int convertToSeireki( int argYear )
//    {
//        return( convertToSeireki( getDefaultGengou(argYear), argYear ) );
//    }
    /** unused 2019/03 del by ShanYi for 年号変更 end */
    
    
    /**
     *  和暦年を西暦年に変換します
     *
     *  @param  argGengou   元号 (GENGOU_* 定数)
     *  @param  argYear     和暦の年
     *  @return   ４桁の西暦年
     */
    public  static  int convertToSeireki( int argGengou, int argYear )
    {
        return( enableGengou( argGengou )
                        ? ( getGannenBySeireki(argGengou) + (argYear - 1) )
                        : WAREKI_ERROR_VALUE );
    }
    /**
     *  和暦年を西暦年に変換します
     *
     *  @param  argWareki   和暦オブジェクト
     *  @return   ４桁の西暦年
     */
    public  static  int convertToSeireki( Wareki argWareki )
    {
        return( convertToSeireki( argWareki.getGengou(), argWareki.getYear() ) );
    }

    //------------- 西暦→和暦

    /**
     *  西暦年を和暦年に変換します <BR>
     *  元号が変わった年の場合、変わった後の和暦(年は常に元年) に変換します <BR><BR>
     *  convertFromSeireki( 1924 ) → Wareki( GENGOU_SHOUWA, 1 )
     *
     *  @param  argYear   ４桁の西暦年
     */
    public  static  Wareki  convertFromSeireki( int argYear )
    {
        return( convertFromSeireki( argYear, 12, 31 ) );
    }
    /**
     *  西暦年月を和暦年に変換する <BR>
     *  元号が変わった月の場合、変わった後の和暦(年は常に元年) に変換します <BR><BR>
     *  convertFromSeireki( 1989, 12 ) → Wareki( GENGOU_HEISEI, 1 )
     *
     *  @param  argYear   ４桁の西暦年
     *  @param  argMonth  月
     */
    public  static  Wareki  convertFromSeireki( int argYear, int argMonth )
    {
        return( convertFromSeireki( argYear, argMonth, 31 ) );
    }
    /**
     *  西暦年を和暦年に変換します <BR><BR>
     *  convertFromSeireki( 1989, 12, 25 ) → Wareki( GENGOU_SHOUWA, 12 ) <BR>
     *  convertFromSeireki( 1989, 12, 26 ) → Wareki( GENGOU_HEISEI,  1 )
     *
     *  @param  argYear   ４桁の西暦年
     *  @param  argMonth  月
     *  @param  argDay    日
     */
    public  static  Wareki  convertFromSeireki( int argYear, int argMonth, int argDay )
    {
        GregorianCalendar theCalendar = new GregorianCalendar( argYear, argMonth, argDay );

        // 2019/03 add by ShanYi for 年号変更 Start
        // 令和時代以降
        if ( ! theCalendar.before( getKaishibiBySeireki(GENGOU_REIWA) ) )
        	return( convertFromSeirekiInGengou( GENGOU_REIWA, argYear ) );
        // 2019/03 add by ShanYi for 年号変更 End
        
        // 平成時代
        if ( ! theCalendar.before( getKaishibiBySeireki(GENGOU_HEISEI) ) )
            return( convertFromSeirekiInGengou( GENGOU_HEISEI, argYear ) );

        // 昭和時代
        if ( ! theCalendar.before( getKaishibiBySeireki(GENGOU_SHOUWA) ) )
            return( convertFromSeirekiInGengou( GENGOU_SHOUWA, argYear ) );

        // 大正時代
        if ( ! theCalendar.before( getKaishibiBySeireki(GENGOU_TAISHOU) ) )
            return( convertFromSeirekiInGengou( GENGOU_TAISHOU, argYear ) );

        // 明治時代
        if ( ! theCalendar.before( getKaishibiBySeireki(GENGOU_MEIJI) ) )
            return( convertFromSeirekiInGengou( GENGOU_MEIJI, argYear ) );

        // 明治時代以前はエラーとなる
        return  null; 
    }

    /**
     *  西暦年を指定した元号の和暦に変換します <BR>
     *  指定の元号で強制的に年を設定するため、各元号の範囲を超えた年を
     *  設定する場合もあります。　年が負になる場合もあります <BR><BR>
     *  convertFromSeirekiInGengou( GENGOU_MEIJI, 1967 )
     *      → Wareki( GENGOU_MEIJI, 100 )      // 1967年＝明治100年
     *
     *  @param  argGengou       元号 (GENGOU_* 定数)
     *  @param  argSeirekiNen   ４桁の西暦年
     *  @return     和暦 (変換対象範囲外の年を指定した時は null)
     */
    public  static  Wareki  convertFromSeirekiInGengou( int argGengou, int argSeirekiNen )
    {
        return( new Wareki( argGengou,
                           (argSeirekiNen - getGannenBySeireki(argGengou) + 1)) );
    }

    //------------------------------
    //  正否判定のメソッド
    //------------------------------

    /**
     *  元号と和暦年の組み合わせが正しいかどうか判定します
     *
     *  @return   true : 組み合わせが正しい <BR>
     *            false: 組み合わせが不正
     */
    public  boolean enableWareki( )
    {
        return( enableWareki(this) );
    }
    /**
     *  元号と和暦年の組み合わせが正しいかどうか判定します
     *
     *  @param    argWareki   和暦オブジェクト
     *  @return   true : 組み合わせが正しい <BR>
     *            false: 組み合わせが不正
     */
    public  static  boolean enableWareki( Wareki argWareki )
    {
        return( enableWareki( argWareki.getGengou(),
                              argWareki.getYear()   ) );
    }
    /**
     *  元号と和暦年の組み合わせが正しいかどうか判定します <BR><BR>
     *  enableWareki( GENGOU_SHOUWA, 64 ) == true <BR>
     *  enableWareki( GENGOU_SHOUWA, 65 ) == false
     *
     *  @param  argGengou   元号 (GENGOU_* 定数を指定する)
     *  @param  argYear     和暦の年
     *  @return   true : 組み合わせが正しい <BR>
     *            false: 組み合わせが不正
     */
    public  static  boolean enableWareki( int argGengou, int argYear )
    {
        if ( argYear < 1 )
            return  false ;

        switch( argGengou )
        {
            case  GENGOU_MEIJI :    return( argYear <= 45 );
            case  GENGOU_TAISHOU :  return( argYear <= 15 );
            case  GENGOU_SHOUWA :   return( argYear <= 64 );
            // 2019/03 mod by ShanYi for 年号変更 start
            case  GENGOU_HEISEI :   return( argYear <= 31 );
            case  GENGOU_REIWA :    return  true ;
            // 2019/03 mod by ShanYi for 年号変更 end
            default :               return  false ;
        }
    }

    //------------------------------
    //  その他のメソッド
    //------------------------------
    
    /** unused 2019/03 del by ShanYi for 年号変更 start */
//    /**
//     *  年を元に既定となる元号を判定します <BR>
//     *  具体的には、年が WAREKI_SHIKIICHI 以下の場合は 平成、
//     *  WAREKI_SHIKIICHI より大きい年の場合は 昭和 となります
//     *
//     *  @param  argYear     和暦の年
//     *  @return   元号 (GENGOU_* 定数)
//     */
//    public  static  int   getDefaultGengou( int argYear )
//    {
//        return( (argYear <= WAREKI_SHIKIICHI) ? GENGOU_HEISEI : GENGOU_SHOUWA );
//    }
    /** unused 2019/03 del by ShanYi for 年号変更 end */

    //---------------------- private -----------------------

    private int   _Year ;       //  和暦の年
    
    /** unused 2019/03 del by ShanYi for 年号変更 start */
//    /**
//     *  元号と和暦年の組み合わせが正しいかどうか判定します <BR>
//     *  元号は、和暦年を基にした既定の元号が適用されます
//     *
//     *  @param  argYear     和暦の年
//     *  @return   true : 組み合わせが正しい <BR>
//     *            false: 組み合わせが不正
//     */
//    private boolean enableWareki( int argYear )
//    {
//        return( enableWareki( getDefaultGengou(argYear), argYear ) );
//    }
    /** unused 2019/03 del by ShanYi for 年号変更 end */
}
//----- End of  class "Wareki"
