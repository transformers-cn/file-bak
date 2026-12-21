package jp.co.gesc.base.util ;

import  java.util.* ;
import  java.io.Serializable ;

/**
 *  元号を扱うクラス
 */
public  class Gengou    implements  Serializable
{
    //--------------------- Constant -----------------------

    /**
     *  明治を示す値です
     */
    public  static  final   int GENGOU_MEIJI   = 101 ;
    /**
     *  大正を示す値です
     */
    public  static  final   int GENGOU_TAISHOU = 102 ;
    /**
     *  昭和を示す値です
     */
    public  static  final   int GENGOU_SHOUWA  = 103 ;
    /**
     *  平成を示す値です
     */
    public  static  final   int GENGOU_HEISEI  = 104 ;
    
    /**
     *  令和を示す値です
     */
    public  static  final   int GENGOU_REIWA  = 105 ; //2019/03 add by ShanYi for 年号変更

    // 未定義、または不正を示す値です (負の値)
    private static  final   int GENGOU_ILLEGAL_VALUE = -1 ;

    //------------------- Contsructors ---------------------

    /**
     *  元号を設定していない状態の Gengou を構築します
     */
    public  Gengou( )
    {
        setGengouForce( GENGOU_ILLEGAL_VALUE );
    }
    /**
     *  指定された元号が設定された Gengou を構築します
     *
     *  @param  argGengou   元号 (GENGOU_* 定数)
     */
    public  Gengou( int argGengou )
    {
        setGengou( argGengou );
    }

    //---------------------- public ------------------------

    /**
     *  元号を設定します <BR>
     *  不正な値を指定した時は元号は変更されません
     *
     *  @param  argGengou   元号 (GENGOU_* 定数)
     */
    public  void  setGengou( int argGengou )
    {
        if ( enableGengou( argGengou ) )
        {
            setGengouForce( argGengou );
        }
    }
    /**
     *  元号を取得します
     *
     *  @return   元号 (GENGOU_* 定数) <BR>
     *            元号が設定されていない場合、負の値が返されます
     */
    public  int getGengou( )
    {
        return( _Gengou );
    }

    /**
     *  元号を日本語文字列で取得します
     *
     *  @return   元号の名称 ("昭和" 等) <BR>
     *            元号が設定されていない場合、"" が返されます
     *            (null が返されることはありません)
     */
    public  String  getGengouName( )
    {
        return( getGengouName(getGengou()) );
    }
    /**
     *  元号の日本語名称を取得します (static)
     *
     *  @param    元号 (GENGOU_* 定数)
     *  @return   元号の名称 ("昭和" 等) <BR>
     *            不正な元号を指定した場合、"" が返されます
     *            (null が返されることはありません)
     */
    public  static  String  getGengouName( int argGengou )
    {
        switch( argGengou )
        {
            case  GENGOU_MEIJI :    return( "明治" );
            case  GENGOU_TAISHOU :  return( "大正" );
            case  GENGOU_SHOUWA :   return( "昭和" );
            case  GENGOU_HEISEI :   return( "平成" );
            case  GENGOU_REIWA :    return( "令和" ); //2019/03 add by ShanYi for 年号変更
            default :               return( "" );
        }
    }

    /**
     *  元号を省略記号で取得します
     *
     *  @return   元号の省略記号 ("S" 等)
     *            元号が設定されていない場合、"" が返されます
     *            (null が返されることはありません)
     */
    public  String  getGengouKigou( )
    {
        return( getGengouKigou(getGengou()) );
    }
    /**
     *  元号の省略記号を取得します (static)
     *
     *  @param    元号 (GENGOU_* 定数)
     *  @return   元号の省略記号 ("S" 等) <BR>
     *            不正な元号を指定した場合、"" が返されます
     *            (null が返されることはありません)
     */
    public  static  String  getGengouKigou( int argGengou )
    {
        switch( argGengou )
        {
            case  GENGOU_MEIJI :    return( "M" );
            case  GENGOU_TAISHOU :  return( "T" );
            case  GENGOU_SHOUWA :   return( "S" );
            case  GENGOU_HEISEI :   return( "H" );
            case  GENGOU_REIWA :    return( "R" ); //2019/03 add by ShanYi for 年号変更
            default :               return( "" );
        }
    }

    /**
     *  有効な元号(GENGOU_* 定数) が設定されているかどうかを判定します
     *
     *  @return   true : 有効な元号が設定されている <BR>
     *            false: 元号が設定されていないか、または無効な元号
     */
    public  boolean enableGengou( )
    {
        return( enableGengou(getGengou()) );
    }
    /**
     *  元号が有効(GENGOU_* 定数) かどうかを判定します
     *
     *  @param  argGengou   元号
     *  @return   true : 有効 (GENGOU_* 定数の値) <BR>
     *            false: 不正 (GENGOU_* で定義されていない値)
     */
    public  static  boolean enableGengou( int argGengou )
    {
        switch( argGengou )
        {
            case  GENGOU_MEIJI :    return  true ;
            case  GENGOU_TAISHOU :  return  true ;
            case  GENGOU_SHOUWA :   return  true ;
            case  GENGOU_HEISEI :   return  true ;
            case  GENGOU_REIWA :    return  true ; //2019/03 add by ShanYi for 年号変更
            default :               return  false ;
        }
    }

    /**
     *  元年の西暦年を取得します
     *
     *  @return ４桁の西暦年 (元号が未設定の場合は負の値)
     */
    public  int getGannenBySeireki( )
    {
        return( getGannenBySeireki( getGengou() ) );
    }
    /**
     *  各元号における元年の西暦年を取得します (static) <BR><BR>
     *  getGannenBySeireki( GENGOU_HEISEI ) == 1989
     *
     *  @param  argGengou   元号 (GENGOU_* 定数)
     *  @return ４桁の西暦年 (元号が不正な場合は負の値)
     */
    public  static  int getGannenBySeireki( int argGengou )
    {
        switch( argGengou )
        {
            case  GENGOU_MEIJI :    return( 1868 );
            case  GENGOU_TAISHOU :  return( 1912 );
            case  GENGOU_SHOUWA :   return( 1926 );
            case  GENGOU_HEISEI :   return( 1989 );
            case  GENGOU_REIWA :    return( 2019 ); //2019/03 add by ShanYi for 年号変更
            default :               return( GENGOU_ILLEGAL_VALUE );
        }
    }

    /**
     *  元年の開始年月日を取得します <BR><BR>
     *  Gengou(GENGOU_HEISEI).getKaishibiBySeireki()
     *      → new GregorianCalendar( 1989, 1, 8 )
     *
     *  @return ４桁の西暦年 (元号が未設定の場合は null)
     */
    public  GregorianCalendar getKaishibiBySeireki( )
    {
        return( getKaishibiBySeireki( getGengou() ) );
    }
    /**
     *  各元号に変わった年月日を取得する (static) <BR><BR>
     *  getKaishibiBySeireki( GENGOU_HEISEI )
     *      → new GregorianCalendar( 1989, 1, 8 )
     *
     *  @param  argGengou   元号コード (GENGOU_* 定数を指定する)
     *  @return   年月日 (元号が不正な場合は null)
     */
    public  static  GregorianCalendar getKaishibiBySeireki( int argGengou )
    {
        switch( argGengou )
        {
        case  GENGOU_MEIJI :
            return( new GregorianCalendar( getGannenBySeireki(argGengou), 9, 8 ) );
        case  GENGOU_TAISHOU :
            return( new GregorianCalendar( getGannenBySeireki(argGengou), 7,30 ) );
        case  GENGOU_SHOUWA :
            return( new GregorianCalendar( getGannenBySeireki(argGengou),12,26 ) );
        case  GENGOU_HEISEI :
            return( new GregorianCalendar( getGannenBySeireki(argGengou), 1, 8 ) );
        // 2019/03 add by ShanYi for 年号変更 Start
        case  GENGOU_REIWA :
        	return( new GregorianCalendar( getGannenBySeireki(argGengou), 5, 1 ) );
    	// 2019/03 add by ShanYi for 年号変更 End
        default :
            return( null );
        }
    }

    //---------------------- private -----------------------

    private int _Gengou = GENGOU_ILLEGAL_VALUE ;

    /**
     *  元号を設定します <BR>
     *  不正な値が指定されていても、指定された値をそのまま設定します
     *
     *  @param  argGengou   元号 (GENGOU_* 定数)
     */
    private void  setGengouForce( int argGengou )
    {
        _Gengou = argGengou ;
    }
}
//----- End of  class Gengou
