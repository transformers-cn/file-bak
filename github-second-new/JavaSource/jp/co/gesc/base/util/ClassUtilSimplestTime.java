package jp.co.gesc.base.util ;
   import java.rmi.* ;
   import java.io.* ;
   import java.util.* ;
   import java.text.* ;
/**
*      システム時刻を取り出すワーククラス。
*      @author hi.Nose 2001.08.03
*/
public class ClassUtilSimplestTime
implements Serializable
       {
       static private boolean DBG = false ;
       public ClassUtilSimplestTime  (
              )      { }
       /** 時刻を6桁（時分秒）文字列で返す */
       static public String StampNow6 (
              )      {
              SimpleDateFormat formatter =
                     new SimpleDateFormat (
                            "HHmmss"
                            ) ;
              Date currentTime = new Date (
                     ) ;
              String timeString
                     = formatter.format (
                            currentTime
                            ) ;

              return ( timeString ) ;
              }
       /** 現在時刻を指定分アップして6桁（時分秒）文字列で返す */
       static public String UpMinuteNow6 (
              int  minute
              )      {
              SimpleDateFormat formatter =
                     new SimpleDateFormat (
                            "HHmmss"
                            ) ;
              Calendar calendar = Calendar.getInstance ( ) ;
              calendar.add ( Calendar.MINUTE, minute );
              Date currentTime =  calendar.getTime ( ) ;
              String timeString
                     = formatter.format (
                            currentTime
                            ) ;

              return ( timeString ) ;
              }
       /** 指定時刻から只今まで何分経過したかを返す */
       static public String PassedMinutes
              (  String  StartDate
              ,  String  StartTime
              )      {
              Calendar  calendar = Calendar.getInstance ( ) ;
              long  millisNow = calendar.getTime ( ).getTime ( ) ;

              int year = Integer.parseInt ( StartDate.substring ( 0 , 4 ) ) ;
              int month = Integer.parseInt ( StartDate.substring ( 4 , 6 ) ) ;
              int date = Integer.parseInt ( StartDate.substring ( 6 , 8 ) ) ;
              int hour = Integer.parseInt ( StartTime.substring ( 0 , 2 ) ) ;
              int minute = Integer.parseInt ( StartTime.substring ( 2 , 4 ) ) ;
              int second = Integer.parseInt ( StartTime.substring ( 4 , 6 ) ) ;

              month-- ;
              calendar.set( year,  month,  date,  hour,  minute,  second ) ;
              long  millisStart = calendar.getTime ( ).getTime ( ) ;

              long  millisPassed = millisNow - millisStart ;
              if ( millisPassed < 0 ) millisPassed = 0 ;
              long  minutes = millisPassed / 1000 / 60 ;
              if ( minutes < 1 ) minutes = 1 ;
              return ( String.valueOf ( minutes ) ) ;
              }

}
