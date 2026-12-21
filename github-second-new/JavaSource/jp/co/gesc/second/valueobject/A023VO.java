package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
* Classification: GE Confidential
* File Name: A023VO.java (パスワード変更VO)
*　　　　 
* Created: 2008/7/18
* Original Author: Sun Yao(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		Sun Yao		新規作成
*	2.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	3.0		2015/05/22		Jiangmq		Second+ ユーザーIDより、パスワード取得
*	4.0		2015/06/09		Jiangmq		Second+ 紐付けアカウントレオアウト調整
**/
public class A023VO implements Serializable {
	
	//ストアユーザマスタのユーザＩＤ
	private String ankuserId;
	
	//ストアユーザマスタのname
	private String knjuserName;
	
	public String getKnjuserName() {
		return knjuserName;
	}

	public void setKnjuserName(String knjuserName) {
		this.knjuserName = knjuserName;
	}

	// add 2015/06/09 Jiangmq for Second+ 紐付けアカウントレオアウト調整 Start
	public String knjjgyosyonamn;
	
	public String getKnjjgyosyonamn() {
		return knjjgyosyonamn;
	}

	public void setKnjjgyosyonamn(String knjjgyosyonamn) {
		this.knjjgyosyonamn = knjjgyosyonamn;
	}
	// add 2015/06/09 Jiangmq for Second+ 紐付けアカウントレオアウト調整 End
	//ストアユーザマスタのパスワード
	private String ankuserPwd;
	
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
	private String ankUserAESPwd;
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
	
	public String getAnkUserAESPwd() {
		return ankUserAESPwd;
	}

	public void setAnkUserAESPwd(String ankUserAESPwd) {
		this.ankUserAESPwd = ankUserAESPwd;
	}

	//ストアユーザマスタの更新日付
	private String ankLastUpdated;
	
	//ストアユーザマスタのパスワード設定日付
	private String ankPwdSetDate;
		
	//現在利用しているユーザＩＤ
	private String userId;
	
	//現在利用しているパスワード
	private String uiPwd;
	
	//現在利用しているパスワード
	private String oldPwd;
	
	//新パスワード
	private String newPwd;
	
	//新パスワード再入力
	private String newPwdR;

	// ADD BY HUDONG FOR SBK[0008200016] START
	// パスワード履歴1
	private String ankpwdhistory1;

	// パスワード履歴2
	private String ankpwdhistory2;
	
	// パスワード履歴3
	private String ankpwdhistory3;

	// パスワード履歴4
	private String ankpwdhistory4;
	
	// パスワード履歴5
	private String ankpwdhistory5;
	
	// パスワード履歴6
	private String ankpwdhistory6;
	
	// パスワード履歴7
	private String ankpwdhistory7;
	
	// パスワード履歴8
	private String ankpwdhistory8;
	
	// パスワード履歴9
	private String ankpwdhistory9;
	
	// パスワード履歴10
	private String ankpwdhistory10;	
	
	// パスワード履歴1設定日付
	private String ankpwdhissetdate1;
	
	// パスワード履歴2設定日付
	private String ankpwdhissetdate2;
	
	// パスワード履歴3設定日付	
	private String ankpwdhissetdate3;
	
	// パスワード履歴4設定日付
	private String ankpwdhissetdate4;
	
	// パスワード履歴5設定日付
	private String ankpwdhissetdate5;
	
	// パスワード履歴6設定日付
	private String ankpwdhissetdate6;
	
	// パスワード履歴7設定日付
	private String ankpwdhissetdate7;
	
	// パスワード履歴8設定日付
	private String ankpwdhissetdate8;
	
	// パスワード履歴9設定日付
	private String ankpwdhissetdate9;
	
	// パスワード履歴10設定日付
	private String ankpwdhissetdate10;
	
	// パスワード履歴(仮)
	private String ankpwdhis;
	
	// パスワード履歴設定日付（仮）
	private String ankpwdhissetdate;
	
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 Start
	private String ankInitPwdKey;
	
	//name
	private String knjStrNamN;
	
	//coede
	private String ankHontenCd;
	
	//store code
	private String ankStrCd;
    
	public String getKnjStrNamN() {
		return knjStrNamN;
	}

	public void setKnjStrNamN(String knjStrNamN) {
		this.knjStrNamN = knjStrNamN;
	}

	public String getAnkHontenCd() {
		return ankHontenCd;
	}

	public void setAnkHontenCd(String ankHontenCd) {
		this.ankHontenCd = ankHontenCd;
	}

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public String getAnkInitPwdKey() {
		return ankInitPwdKey;
	}

	public void setAnkInitPwdKey(String ankInitPwdKey) {
		this.ankInitPwdKey = ankInitPwdKey;
	}
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 End

	// Mod by SunJiaYang for アカウント管理の簡素化の修正 2014/12/19
	//メール
	private String ankEmail;
	
	public A023VO() {}
	
	public A023VO(A023VO obj) {
		this.ankpwdhis = obj.getAnkpwdhis();
		this.ankpwdhissetdate = obj.getAnkpwdhissetdate();
	}
	
	public A023VO(String ankpwdhis,String ankpwdhissetdate) {
		this.ankpwdhis = ankpwdhis;
		this.ankpwdhissetdate = ankpwdhissetdate;
	}
	
	// ADD BY HUDONG FOR SBK[0008200016] END
	
	public String getNewPwd() {
		return newPwd;
	}
	public void setNewPwd(String newPwd) {
		this.newPwd = newPwd;
	}
	public String getNewPwdR() {
		return newPwdR;
	}
	public void setNewPwdR(String newPwdR) {
		this.newPwdR = newPwdR;
	}
	
	public String getUiPwd() {
		return uiPwd;
	}
	public void setUiPwd(String uiPwd) {
		this.uiPwd = uiPwd;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getAnkLastUpdated() {
		return ankLastUpdated;
	}
	public void setAnkLastUpdated(String ankLastUpdated) {
		this.ankLastUpdated = ankLastUpdated;
	}
	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}
	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
	}
	public String getAnkuserId() {
		return ankuserId;
	}
	public void setAnkuserId(String ankuserId) {
		this.ankuserId = ankuserId;
	}
	public String getAnkuserPwd() {
		return ankuserPwd;
	}
	public void setAnkuserPwd(String ankuserPwd) {
		this.ankuserPwd = ankuserPwd;
	}
	public String getOldPwd() {
		return oldPwd;
	}
	public void setOldPwd(String oldPwd) {
		this.oldPwd = oldPwd;
	}
	
	
	// ADD BY HUDONG FOR SBK[0008200016] START
	/**
	 * @return ankpwdhistory1
	 */
	public String getAnkpwdhistory1() {
		return ankpwdhistory1;
	}
	/**
	 * @param ankpwdhistory1 設定する ankpwdhistory1
	 */
	public void setAnkpwdhistory1(String ankpwdhistory1) {
		this.ankpwdhistory1 = ankpwdhistory1;
	}
	/**
	 * @return ankpwdhistory10
	 */
	public String getAnkpwdhistory10() {
		return ankpwdhistory10;
	}
	/**
	 * @param ankpwdhistory10 設定する ankpwdhistory10
	 */
	public void setAnkpwdhistory10(String ankpwdhistory10) {
		this.ankpwdhistory10 = ankpwdhistory10;
	}
	/**
	 * @return ankpwdhistory2
	 */
	public String getAnkpwdhistory2() {
		return ankpwdhistory2;
	}
	/**
	 * @param ankpwdhistory2 設定する ankpwdhistory2
	 */
	public void setAnkpwdhistory2(String ankpwdhistory2) {
		this.ankpwdhistory2 = ankpwdhistory2;
	}
	/**
	 * @return ankpwdhistory3
	 */
	public String getAnkpwdhistory3() {
		return ankpwdhistory3;
	}
	/**
	 * @param ankpwdhistory3 設定する ankpwdhistory3
	 */
	public void setAnkpwdhistory3(String ankpwdhistory3) {
		this.ankpwdhistory3 = ankpwdhistory3;
	}
	/**
	 * @return ankpwdhistory4
	 */
	public String getAnkpwdhistory4() {
		return ankpwdhistory4;
	}
	/**
	 * @param ankpwdhistory4 設定する ankpwdhistory4
	 */
	public void setAnkpwdhistory4(String ankpwdhistory4) {
		this.ankpwdhistory4 = ankpwdhistory4;
	}
	/**
	 * @return ankpwdhistory5
	 */
	public String getAnkpwdhistory5() {
		return ankpwdhistory5;
	}
	/**
	 * @param ankpwdhistory5 設定する ankpwdhistory5
	 */
	public void setAnkpwdhistory5(String ankpwdhistory5) {
		this.ankpwdhistory5 = ankpwdhistory5;
	}
	/**
	 * @return ankpwdhistory6
	 */
	public String getAnkpwdhistory6() {
		return ankpwdhistory6;
	}
	/**
	 * @param ankpwdhistory6 設定する ankpwdhistory6
	 */
	public void setAnkpwdhistory6(String ankpwdhistory6) {
		this.ankpwdhistory6 = ankpwdhistory6;
	}
	/**
	 * @return ankpwdhistory7
	 */
	public String getAnkpwdhistory7() {
		return ankpwdhistory7;
	}
	/**
	 * @param ankpwdhistory7 設定する ankpwdhistory7
	 */
	public void setAnkpwdhistory7(String ankpwdhistory7) {
		this.ankpwdhistory7 = ankpwdhistory7;
	}
	/**
	 * @return ankpwdhistory8
	 */
	public String getAnkpwdhistory8() {
		return ankpwdhistory8;
	}
	/**
	 * @param ankpwdhistory8 設定する ankpwdhistory8
	 */
	public void setAnkpwdhistory8(String ankpwdhistory8) {
		this.ankpwdhistory8 = ankpwdhistory8;
	}
	/**
	 * @return ankpwdhistory9
	 */
	public String getAnkpwdhistory9() {
		return ankpwdhistory9;
	}
	/**
	 * @param ankpwdhistory9 設定する ankpwdhistory9
	 */
	public void setAnkpwdhistory9(String ankpwdhistory9) {
		this.ankpwdhistory9 = ankpwdhistory9;
	}
	/**
	 * @return ankpwdhis
	 */
	public String getAnkpwdhis() {
		return ankpwdhis;
	}
	/**
	 * @param ankpwdhis 設定する ankpwdhis
	 */
	public void setAnkpwdhis(String ankpwdhis) {
		this.ankpwdhis = ankpwdhis;
	}
	/**
	 * @return ankpwdhissetdate
	 */
	public String getAnkpwdhissetdate() {
		return ankpwdhissetdate;
	}
	/**
	 * @param ankpwdhissetdate 設定する ankpwdhissetdate
	 */
	public void setAnkpwdhissetdate(String ankpwdhissetdate) {
		this.ankpwdhissetdate = ankpwdhissetdate;
	}
	/**
	 * @return ankpwdhissetdate1
	 */
	public String getAnkpwdhissetdate1() {
		return ankpwdhissetdate1;
	}
	/**
	 * @param ankpwdhissetdate1 設定する ankpwdhissetdate1
	 */
	public void setAnkpwdhissetdate1(String ankpwdhissetdate1) {
		this.ankpwdhissetdate1 = ankpwdhissetdate1;
	}
	/**
	 * @return ankpwdhissetdate10
	 */
	public String getAnkpwdhissetdate10() {
		return ankpwdhissetdate10;
	}
	/**
	 * @param ankpwdhissetdate10 設定する ankpwdhissetdate10
	 */
	public void setAnkpwdhissetdate10(String ankpwdhissetdate10) {
		this.ankpwdhissetdate10 = ankpwdhissetdate10;
	}
	/**
	 * @return ankpwdhissetdate2
	 */
	public String getAnkpwdhissetdate2() {
		return ankpwdhissetdate2;
	}
	/**
	 * @param ankpwdhissetdate2 設定する ankpwdhissetdate2
	 */
	public void setAnkpwdhissetdate2(String ankpwdhissetdate2) {
		this.ankpwdhissetdate2 = ankpwdhissetdate2;
	}
	/**
	 * @return ankpwdhissetdate3
	 */
	public String getAnkpwdhissetdate3() {
		return ankpwdhissetdate3;
	}
	/**
	 * @param ankpwdhissetdate3 設定する ankpwdhissetdate3
	 */
	public void setAnkpwdhissetdate3(String ankpwdhissetdate3) {
		this.ankpwdhissetdate3 = ankpwdhissetdate3;
	}
	/**
	 * @return ankpwdhissetdate4
	 */
	public String getAnkpwdhissetdate4() {
		return ankpwdhissetdate4;
	}
	/**
	 * @param ankpwdhissetdate4 設定する ankpwdhissetdate4
	 */
	public void setAnkpwdhissetdate4(String ankpwdhissetdate4) {
		this.ankpwdhissetdate4 = ankpwdhissetdate4;
	}
	/**
	 * @return ankpwdhissetdate5
	 */
	public String getAnkpwdhissetdate5() {
		return ankpwdhissetdate5;
	}
	/**
	 * @param ankpwdhissetdate5 設定する ankpwdhissetdate5
	 */
	public void setAnkpwdhissetdate5(String ankpwdhissetdate5) {
		this.ankpwdhissetdate5 = ankpwdhissetdate5;
	}
	/**
	 * @return ankpwdhissetdate6
	 */
	public String getAnkpwdhissetdate6() {
		return ankpwdhissetdate6;
	}
	/**
	 * @param ankpwdhissetdate6 設定する ankpwdhissetdate6
	 */
	public void setAnkpwdhissetdate6(String ankpwdhissetdate6) {
		this.ankpwdhissetdate6 = ankpwdhissetdate6;
	}
	/**
	 * @return ankpwdhissetdate7
	 */
	public String getAnkpwdhissetdate7() {
		return ankpwdhissetdate7;
	}
	/**
	 * @param ankpwdhissetdate7 設定する ankpwdhissetdate7
	 */
	public void setAnkpwdhissetdate7(String ankpwdhissetdate7) {
		this.ankpwdhissetdate7 = ankpwdhissetdate7;
	}
	/**
	 * @return ankpwdhissetdate8
	 */
	public String getAnkpwdhissetdate8() {
		return ankpwdhissetdate8;
	}
	/**
	 * @param ankpwdhissetdate8 設定する ankpwdhissetdate8
	 */
	public void setAnkpwdhissetdate8(String ankpwdhissetdate8) {
		this.ankpwdhissetdate8 = ankpwdhissetdate8;
	}
	/**
	 * @return ankpwdhissetdate9
	 */
	public String getAnkpwdhissetdate9() {
		return ankpwdhissetdate9;
	}
	/**
	 * @param ankpwdhissetdate9 設定する ankpwdhissetdate9
	 */
	public void setAnkpwdhissetdate9(String ankpwdhissetdate9) {
		this.ankpwdhissetdate9 = ankpwdhissetdate9;
	}
	
	// ADD BY HUDONG FOR SBK[0008200016] END
	
	//  Mod by SunJiaYang for アカウント管理の簡素化の修正 2014/12/19 Start
	public String getAnkEmail() {
		return ankEmail;
	}

	public void setAnkEmail(String ankEmail) {
		this.ankEmail = ankEmail;
	}
	//  Mod by SunJiaYang for アカウント管理の簡素化の修正 2014/12/19 End
}