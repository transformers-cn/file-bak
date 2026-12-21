package jp.co.gesc.base.util ;

import  java.io.Serializable ;

/**
 *  Œ³†‚ğˆµ‚¤ƒNƒ‰ƒX
 */
public  class KeiyakuNo   implements  Serializable
{
/** ********************* unused 2019/03 del by ShanYi for ”N†•ÏX start ********************* */
//    //--------------------- Constant -----------------------
//
//    //------------------- Contsructors ---------------------
//
//    /**
//     *  ƒfƒtƒHƒ‹ƒgƒRƒ“ƒXƒgƒ‰ƒNƒ^ <BR>
//     *  ‹ó‚Ì KeiyakuNo ‚ğ\’z‚µ‚Ü‚·
//     */
//    public  KeiyakuNo()
//    {
//        clear( );
//    }
//    /**
//     *  w’è‚ÌŒ_–ñ”Ô†‚Å KeiyakuNo ‚ğ\’z‚µ‚Ü‚·
//     */
//    public  KeiyakuNo( String argKeiyakuNo )
//    {
//        setKeiyakuNo( argKeiyakuNo );
//    }
//
//    //---------------------- public ------------------------
//
//    /**
//     *  Œ_–ñ”Ô†‚ğİ’è‚µ‚Ü‚·
//     *
//     *  @param  argKeiyakuNo    Œ_–ñ”Ô† (æ“ª‚ª¼—ï”N‚Ì‚à‚Ì)
//     */
//    public  void  setKeiyakuNo( String argKeiyakuNo )
//    {
//        try
//        {
//            setYear(   argKeiyakuNo );
//            setNoPart( argKeiyakuNo );
//        }
//        catch ( Exception exep )
//        {
//            clear( );
//        }
//    }
//    /**
//     *  Œ_–ñ”Ô†‚ğæ“¾‚µ‚Ü‚·
//     *
//     *  @return   Œ_–ñ”Ô† (æ“ª‚ª¼—ï”N‚Ì‚à‚Ì)
//     */
//    public  String  getKeiyakuNo( )
//    {
//        return( (getNoPart() != null) ? (getYear() + getNoPart()) : "" );
//    }
//
//    /**
//     *  ”N•”•ª‚ğ˜a—ï”N‚É•ÏŠ·‚µ‚½Œ_–ñ”Ô†‚ğæ“¾‚µ‚Ü‚·
//     *
//     *  @return   Œ_–ñ”Ô† (æ“ª‚ª˜a—ï”N‚Ì‚à‚Ì)
//     */
//    public  String  getKeiyakuNoByWareki( )
//    {
//        return( (getNoPart() != null) ? (getYearByWareki() + getNoPart()) : "" );
//    }
//
//    //---------------------- private -----------------------
//
//    // ˜a—ï¨¼—ï¨˜a—ï‚Æ•ÏŠ·‚µ‚½AŒ³‚Ì˜a—ï‚É–ß‚ç‚È‚¢‚±‚Æ‚ª‚ ‚é‚Ì‚Å
//    // ”N‚Ì•”•ª‚ğ•ª‚¯‚Äˆµ‚¤
//    //   ... ¼—ï‚Í‚QŒ…‚ÅA˜a—ï‚ÉŒ³†‚ğ‚½‚È‚¢‚½‚ßA‚±‚ÌŒ»Û‚ª”­¶‚·‚é
//    private int     _Year   = -1 ;      // ”N (¼—ï‚SŒ…)
//    private String  _NoPart = null ;    // Œ_–ñ”Ô†‚Ì”N•”•ª‚ğœ‚­‚WŒ…
//
//    private void  clear( )
//    {
//        _Year   = -1   ;
//        _NoPart = null ;
//    }
//
//    /**
//     *  Œ_–ñ”Ô†‚Ì”N‚ğİ’è‚µ‚Ü‚·
//     *
//	 *  @param  argKeiyakuNo    Œ_–ñ”Ô†
//     */
//    private void  setYear( String argKeiyakuNo )
//    {
//        _Year = Hiduke.convertYear2to4(
//                            ConvertUtility.toIntValue(
//                                    argKeiyakuNo.substring(0,2)
//                            )
//                ) ;
//    }
//    /**
//     *  Œ_–ñ”Ô†‚ÉŠÜ‚Ü‚ê‚é”N‚ğæ“¾‚µ‚Ü‚·
//     *
//     *  @return   ‚SŒ…‚Ì¼—ï”N
//     */
//    private String  getYear( )
//    {
//        String  wrkYear = ConvertUtility.to0PadString( _Year, 2 );
//        return( wrkYear.substring( wrkYear.length()-2 ) );      // ‰º‚QŒ…
//    }
//    /**
//     *  Œ_–ñ”Ô†‚Ì”N‚ğİ’è‚µ‚Ü‚·
//     *
//     *  @param  argKeiyakuNo    Œ_–ñ”Ô† (”N”Ô†‚ª˜a—ï‚Ì‚à‚Ì)
//     */
//    private void  setYearByWarekiNo( String argKeiyakuNo )
//    {
//        Wareki  wrkWareki = new Wareki( );
//        wrkWareki.setWareki( ConvertUtility.toIntValue(argKeiyakuNo.substring(0,2)) );
//        _Year = wrkWareki.getYearBySeireki() ;
//    }
//    /**
//     *  Œ_–ñ”Ô†‚ÉŠÜ‚Ü‚ê‚é”N‚ğæ“¾‚µ‚Ü‚·
//     *
//     *  @return   ˜a—ï‚Ì”N
//     */
//    private String getYearByWareki( )
//    {
//        try
//        {
//            Wareki  wrkWareki = Wareki.convertFromSeireki( _Year, getMonth(), 99 );
//            return( ConvertUtility.to0PadString( wrkWareki.getYear(), 2 ) );
//        }
//        catch( NullPointerException excep )
//        {   // _NoPart ‚ª null ‚Ìê‡AgetMonth() ‚Å‚±‚Ì—áŠO‚ª”­¶‚·‚é
//            return( null );
//        }
//    }
//    /**
//     *  Œ_–ñ”Ô†‚ÉŠÜ‚Ü‚ê‚éŒ‚ğæ“¾‚µ‚Ü‚·
//     *
//     *  @return   Œ (‚P`‚P‚Q)
//     */
//    private int getMonth( )
//    {
//        return( ConvertUtility.toIntValue(_NoPart.substring(0,2)) );
//    }
//
//    /**
//     *  Œ_–ñ”Ô†‚Ì”NˆÈŠO‚Ì•”•ª‚ğİ’è‚µ‚Ü‚·
//     *
//     *  @param  argNoPart   Œ_–ñ”Ô† (”N‚ğœ‚­•”•ª)
//     */
//    private void  setNoPart( String argKeiyakuNo )
//    {
//        _NoPart = argKeiyakuNo.substring(2) ;
//    }
//    /**
//     *  Œ_–ñ”Ô†‚Ì”NˆÈŠO‚Ì•”•ª‚ğæ“¾‚µ‚Ü‚·
//     *
//     *  @return   Œ_–ñ”Ô† (”N‚ğœ‚­•”•ª)
//     */
//    private String  getNoPart( )
//    {
//        return  _NoPart ;
//    }
/** ********************* unused 2019/03 del by ShanYi for ”N†•ÏX end ********************* */
}
//----- End of  class Gengou
