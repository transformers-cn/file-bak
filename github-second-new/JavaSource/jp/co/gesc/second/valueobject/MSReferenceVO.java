package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* File Name: MSReferenceVO.java (携帯照会マスタVO)
*　　　　 
* Created: 2008/07/29
* Original Author: ZhangNianwen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:
* Last Modify $Modtime:
* $Workfile: 
* $Revision: 
* $Author:
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/07/29		ZhangNianwen	新規作成
*	2.0		2010/07/15		HUDONG			携帯照会Mテーブルのｷｰ変更
*   3.0     2012/9/11       Yang  Guang     GEA_SECOND改善
**/

public class MSReferenceVO implements Serializable {
	/** 申込者名（屋号入力時、屋号） */
	private String ankMosnm;

	/** 送信日付 */
	private String ankSosinymd;

	/** 送信時刻 */
	private String ankSosinhms;

	/** 申込受付日 */
	private String ankMosymd;

	/** 申込受付日時 */
	private String ankMoshms;

	/** 営業部（Ｇ）コード */
	private String ankEi_gcd;

	/** 氏名コード */
	private String ankShimeicd;

	/** 金額 */
	private String ankKingaku;

	/** 回数（リボ、会員以外） */
	private String ankKaisu;

	/** 商品名 */
	private String knjSyouhinnm;

	/** 取引種類／制度 */
	private String knjTori_seido;

	/** 取扱店コード（ストアコード） */
	private String ankStrcd;

	/** 取扱店名（ストア名） */
	private String knjStrnm;

	/** ストア担当者 */
	private String knjStrtannm;

	/** ＦＡＸ送信済区分 */
	private String knjFaxsousinn;

	/** 与信状態 */
	private String knjYoshinjyo;

	/** 判定者名 */
	private String knjHantennm;

	/** 判定コメント */
	private String knjHancoment;

	/** 整理番号 */
	private String ankSeirino;

	/** 取扱店電話番号（ストアＴＥＬ） */
	private String ankStrtelno;

	/** 情報の種別（通知区分と同様） */
	private String knjTsuchi;

	/** 判定結果コード（本人のみ） */
	private String knjHantei;

	/** 通知内容（漢字） */
	private String knjTsuchinaiyo;

	/** 保証人数 */
	private String ankHosyoninsu;

	/** 送信区分 */
	private String ankMailtrnkbn;

	/** メール送信Flg */
	private String ankMailsosinn;

	/** 件数Count */
	private String countNum;
	
	/** 直近日数 */
	private String topNum;
	/** 申込受付日 old*/
	private String ankMosymdOld;
	
	/** 整理番号(表示用) */
	private String disAnkSeirino;
	
	/** SEMコメントID１ */
	private String ankSemCommtId1;
	
	/** SEMコメントID２ */
	private String ankSemCommtId2;
	
	/** SEMコメントID３ */
	private String ankSemCommtId3;
	
	/** SEMコメントID４ */
	private String ankSemCommtId4;

	/** SEMコメントID５ */
	private String ankSemCommtId5;
	
	/** SEMコメントID６ */
	private String ankSemCommtId6;
	
	/** SEMコメントID７ */
	private String ankSemCommtId7;
	
	/** SEMコメントID８ */
	private String ankSemCommtId8;
	
	/** SEMコメントID９ */
	private String ankSemCommtId9;
	
	/** SEMコメントID１０ */
	private String ankSemCommtId10;
	
	/** SEMコメントID１１ */
	private String ankSemCommtId11;
	
	/** SEMコメントID１２ */
	private String ankSemCommtId12;
	
	/** SEMコメントID１３ */
	private String ankSemCommtId13;
	
	/** SEMコメントID１４ */
	private String ankSemCommtId14;
	
	/** SEMコメントID１５ */
	private String ankSemCommtId15;
	
	/** SEMコメント対象区分１ */
	private String ankSemCommtObjn1;
	
	/** SEMコメント対象区分２ */
	private String ankSemCommtObjn2;
	
	/** SEMコメント対象区分３ */
	private String ankSemCommtObjn3;
	
	/** SEMコメント対象区分４ */
	private String ankSemCommtObjn4;
	
	/** SEMコメント対象区分５ */
	private String ankSemCommtObjn5;
	
	/** SEMコメント対象区分６ */
	private String ankSemCommtObjn6;
	
	/** SEMコメント対象区分７ */
	private String ankSemCommtObjn7;
	
	/** SEMコメント対象区分８ */
	private String ankSemCommtObjn8;
	
	/** SEMコメント対象区分９ */
	private String ankSemCommtObjn9;
	
	/** SEMコメント対象区分１０ */
	private String ankSemCommtObjn10;
	
	/** SEMコメント対象区分１１ */
	private String ankSemCommtObjn11;
	
	/** SEMコメント対象区分１２ */
	private String ankSemCommtObjn12;
	
	/** SEMコメント対象区分１３ */
	private String ankSemCommtObjn13;
	
	/** SEMコメント対象区分１４ */
	private String ankSemCommtObjn14;
	
	/** SEMコメント対象区分１５ */
	private String ankSemCommtObjn15;

	/** SEMコメント１ */
	private String ankSemCommt1;
	
	/** SEMコメント２ */
	private String ankSemCommt2;
	
	/** SEMコメント３ */
	private String ankSemCommt3;
	
	/** SEMコメント４ */
	private String ankSemCommt4;
	
	/** SEMコメント５ */
	private String ankSemCommt5;
	
	/** SEMコメント６ */
	private String ankSemCommt6;
	
	/** SEMコメント７ */
	private String ankSemCommt7;
	
	/** SEMコメント８ */
	private String ankSemCommt8;
	
	/** SEMコメント９ */
	private String ankSemCommt9;
	
	/** SEMコメント１０ */
	private String ankSemCommt10;
	
	/** SEMコメント１１ */
	private String ankSemCommt11;
	
	/** SEMコメント１２ */
	private String ankSemCommt12;
	
	/** SEMコメント１３ */
	private String ankSemCommt13;
	
	/** SEMコメント１４ */
	private String ankSemCommt14;
	
	/** SEMコメント１５ */
	private String ankSemCommt15;
	
	/** SEMコメントレベル区分１ */
	private String ankSemCommtLvn1;
	
	/** SEMコメントレベル区分２ */
	private String ankSemCommtLvn2;
	
	/** SEMコメントレベル区分３ */
	private String ankSemCommtLvn3;
	
	/** SEMコメントレベル区分４ */
	private String ankSemCommtLvn4;
	
	/** SEMコメントレベル区分５ */
	private String ankSemCommtLvn5;
	
	/** SEMコメントレベル区分６ */
	private String ankSemCommtLvn6;
	
	/** SEMコメントレベル区分７ */
	private String ankSemCommtLvn7;
	
	/** SEMコメントレベル区分８ */
	private String ankSemCommtLvn8;
	
	/** SEMコメントレベル区分９ */
	private String ankSemCommtLvn9;
	
	/** SEMコメントレベル区分１０ */
	private String ankSemCommtLvn10;
	
	/** SEMコメントレベル区分１１ */
	private String ankSemCommtLvn11;
	
	/** SEMコメントレベル区分１２ */
	private String ankSemCommtLvn12;
	
	/** SEMコメントレベル区分１３ */
	private String ankSemCommtLvn13;
	
	/** SEMコメントレベル区分１４ */
	private String ankSemCommtLvn14;
	
	/** SEMコメントレベル区分１５ */
	private String ankSemCommtLvn15;

	/** SEMコメントACD1 */
	private String ankSemCommtACD1;
	
	/** SEMコメントACD2 */
	private String ankSemCommtACD2;
	
	/** SEMコメントACD3 */
	private String ankSemCommtACD3;
	
	/** SEMコメントACD4 */
	private String ankSemCommtACD4;
	
	/** SEMコメントACD5 */
	private String ankSemCommtACD5;
	
	/** SEMコメントACD6 */
	private String ankSemCommtACD6;
	
	/** SEMコメントACD7 */
	private String ankSemCommtACD7;
	
	/** SEMコメントACD8 */
	private String ankSemCommtACD8;
	
	/** SEMコメントACD9 */
	private String ankSemCommtACD9;
	
	/** SEMコメントACD10 */
	private String ankSemCommtACD10;
	
	/** SEMコメントACD11 */
	private String ankSemCommtACD11;
	
	/** SEMコメントACD12 */
	private String ankSemCommtACD12;
	
	/** SEMコメントACD13 */
	private String ankSemCommtACD13;
	
	/** SEMコメントACD14 */
	private String ankSemCommtACD14;
	
	/** SEMコメントACD15 */
	private String ankSemCommtACD15;

	/**
	 * 整理番号(表示用)の取得
	 * @return disAnkSeirino
	 */
	public String getDisAnkSeirino() {
		disAnkSeirino =  ankSeirino;
		return disAnkSeirino;
	}

	/**
	 * 整理番号(表示用)の設定
	 * @param disAnkSeirino
	 */
	public void setDisAnkSeirino(String disAnkSeirino) {
		this.disAnkSeirino = disAnkSeirino;
	}

	/**
	 * 営業部（Ｇ）コードの取得
	 * @return ankEi_gcd
	 */
	public String getAnkEi_gcd() {
		return ankEi_gcd;
	}

	/**
	 * 営業部（Ｇ）コードの設定
	 * @param ankEi_gcd
	 */
	public void setAnkEi_gcd(String ankEi_gcd) {
		this.ankEi_gcd = ankEi_gcd;
	}

	/**
	 * 保証人数の取得
	 * @return ankHosyoninsu
	 */
	public String getAnkHosyoninsu() {
		return ankHosyoninsu;
	}

	/**
	 * 保証人数の設定
	 * @param ankHosyoninsu
	 */
	public void setAnkHosyoninsu(String ankHosyoninsu) {
		this.ankHosyoninsu = ankHosyoninsu;
	}

	/**
	 * 回数（リボ、会員以外）の取得
	 * @return ankKaisu
	 */
	public String getAnkKaisu() {
		return ankKaisu;
	}

	/**
	 * 回数（リボ、会員以外）の設定
	 * @param ankKaisu 設定する ankKaisu
	 */
	public void setAnkKaisu(String ankKaisu) {
		this.ankKaisu = ankKaisu;
	}

	/**
	 * 金額の取得
	 * @return ankKingaku
	 */
	public String getAnkKingaku() {
		return ankKingaku;
	}

	/**
	 * 金額の設定
	 * @param ankKingaku
	 */
	public void setAnkKingaku(String ankKingaku) {
		this.ankKingaku = ankKingaku;
	}

	/**
	 * メール送信Flgの取得
	 * @return ankMailsosinn
	 */
	public String getAnkMailsosinn() {
		return ankMailsosinn;
	}

	/**
	 * メール送信Flgの設定
	 * @param ankMailsosinn
	 */
	public void setAnkMailsosinn(String ankMailsosinn) {
		this.ankMailsosinn = ankMailsosinn;
	}

	/**
	 * 送信区分の取得
	 * @return ankMailtrnkbn
	 */
	public String getAnkMailtrnkbn() {
		return ankMailtrnkbn;
	}

	/**
	 * 送信区分の設定
	 * @param ankMailtrnkbn
	 */
	public void setAnkMailtrnkbn(String ankMailtrnkbn) {
		this.ankMailtrnkbn = ankMailtrnkbn;
	}

	/**
	 * 申込受付日時の取得
	 * @return ankMoshms
	 */
	public String getAnkMoshms() {
		return ankMoshms;
	}

	/**
	 * 申込受付日時の設定
	 * @param ankMoshms
	 */
	public void setAnkMoshms(String ankMoshms) {
		this.ankMoshms = ankMoshms;
	}

	/**
	 * 申込者名（屋号入力時、屋号）の取得
	 * @return ankMosnm
	 */
	public String getAnkMosnm() {
		return ankMosnm;
	}

	/**
	 * 申込者名（屋号入力時、屋号）の設定
	 * @param ankMosnm 設定する ankMosnm
	 */
	public void setAnkMosnm(String ankMosnm) {
		this.ankMosnm = ankMosnm;
	}

	/**
	 * 送信日付の取得
	 * @return ankMosymd
	 */
	public String getAnkMosymd() {
		return ankMosymd;
	}

	/**
	 * 送信日付の設定
	 * @param ankMosymd
	 */
	public void setAnkMosymd(String ankMosymd) {
		this.ankMosymd = ankMosymd;
	}

	/**
	 * 整理番号の取得
	 * @return ankSeirino
	 */
	public String getAnkSeirino() {
		return ankSeirino;
	}

	/**
	 * 整理番号の設定
	 * @param ankSeirino
	 */
	public void setAnkSeirino(String ankSeirino) {
		this.ankSeirino = ankSeirino;
	}

	/**
	 * 氏名コードの取得
	 * @return ankShimeicd
	 */
	public String getAnkShimeicd() {
		return ankShimeicd;
	}

	/**
	 * 氏名コードの設定
	 * @param ankShimeicd
	 */
	public void setAnkShimeicd(String ankShimeicd) {
		this.ankShimeicd = ankShimeicd;
	}

	/**
	 * 送信時刻の取得
	 * @return ankSosinhms
	 */
	public String getAnkSosinhms() {
		return ankSosinhms;
	}

	/**
	 * 送信時刻の設定
	 * @param ankSosinhms
	 */
	public void setAnkSosinhms(String ankSosinhms) {
		this.ankSosinhms = ankSosinhms;
	}

	/**
	 * 送信日付の取得
	 * @return ankSosinymd
	 */
	public String getAnkSosinymd() {
		return ankSosinymd;
	}

	/**
	 * 送信日付の設定
	 * @param ankSosinymd
	 */
	public void setAnkSosinymd(String ankSosinymd) {
		this.ankSosinymd = ankSosinymd;
	}

	/**
	 * 取扱店コード（ストアコード）の取得
	 * @return ankStrcd
	 */
	public String getAnkStrcd() {
		return ankStrcd;
	}

	/**
	 * 取扱店コード（ストアコード）の設定
	 * @param ankStrcd
	 */
	public void setAnkStrcd(String ankStrcd) {
		this.ankStrcd = ankStrcd;
	}

	/**
	 * 取扱店電話番号（ストアＴＥＬ）の取得
	 * @return ankStrtelno
	 */
	public String getAnkStrtelno() {
		return ankStrtelno;
	}

	/**
	 * 取扱店電話番号（ストアＴＥＬ）の設定
	 * @param ankStrtelno
	 */
	public void setAnkStrtelno(String ankStrtelno) {
		this.ankStrtelno = ankStrtelno;
	}

	/**
	 * 件数Countの取得
	 * @return countNum
	 */
	public String getCountNum() {
		return countNum;
	}

	/**
	 * 件数Countの設定
	 * @param countNum
	 */
	public void setCountNum(String countNum) {
		this.countNum = countNum;
	}

	/**
	 * ＦＡＸ送信済区分の取得
	 * @return knjFaxsousinn
	 */
	public String getKnjFaxsousinn() {
		return knjFaxsousinn;
	}

	/**
	 * ＦＡＸ送信済区分の設定
	 * @param knjFaxsousinn
	 */
	public void setKnjFaxsousinn(String knjFaxsousinn) {
		this.knjFaxsousinn = knjFaxsousinn;
	}

	/**
	 * 判定コメントの取得
	 * @return knjHancoment
	 */
	public String getKnjHancoment() {
		return knjHancoment;
	}

	/**
	 * 判定コメントの設定
	 * @param knjHancoment
	 */
	public void setKnjHancoment(String knjHancoment) {
		this.knjHancoment = knjHancoment;
	}

	/**
	 * 判定結果コード（本人のみ）の取得
	 * @return knjHantei
	 */
	public String getKnjHantei() {
		return knjHantei;
	}

	/**
	 * 判定結果コード（本人のみ）の設定
	 * @param knjHantei
	 */
	public void setKnjHantei(String knjHantei) {
		this.knjHantei = knjHantei;
	}

	/**
	 * 判定者名の取得
	 * @return knjHantennm
	 */
	public String getKnjHantennm() {
		return knjHantennm;
	}

	/**
	 * 判定者名の設定
	 * @param knjHantennm
	 */
	public void setKnjHantennm(String knjHantennm) {
		this.knjHantennm = knjHantennm;
	}

	/**
	 * 取扱店名（ストア名）の取得
	 * @return knjStrnm
	 */
	public String getKnjStrnm() {
		return knjStrnm;
	}

	/**
	 * 取扱店名（ストア名）の設定
	 * @param knjStrnm
	 */
	public void setKnjStrnm(String knjStrnm) {
		this.knjStrnm = knjStrnm;
	}

	/**
	 * ストア担当者の取得
	 * @return knjStrtannm
	 */
	public String getKnjStrtannm() {
		return knjStrtannm;
	}

	/**
	 * ストア担当者の設定
	 * @param knjStrtannm
	 */
	public void setKnjStrtannm(String knjStrtannm) {
		this.knjStrtannm = knjStrtannm;
	}

	/**
	 * 商品名の取得
	 * @return knjSyouhinnm
	 */
	public String getKnjSyouhinnm() {
		return knjSyouhinnm;
	}

	/**
	 * 商品名の設定
	 * @param knjSyouhinnm
	 */
	public void setKnjSyouhinnm(String knjSyouhinnm) {
		this.knjSyouhinnm = knjSyouhinnm;
	}

	/**
	 * 取引種類／制度の取得
	 * @return knjTori_seido
	 */
	public String getKnjTori_seido() {
		return knjTori_seido;
	}

	/**
	 * 取引種類／制度の設定
	 * @param knjTori_seido
	 */
	public void setKnjTori_seido(String knjTori_seido) {
		this.knjTori_seido = knjTori_seido;
	}

	/**
	 * 情報の種別（通知区分と同様）の取得
	 * @return knjTsuchi
	 */
	public String getKnjTsuchi() {
		return knjTsuchi;
	}

	/**
	 * 情報の種別（通知区分と同様）の設定
	 * @param knjTsuchi
	 */
	public void setKnjTsuchi(String knjTsuchi) {
		this.knjTsuchi = knjTsuchi;
	}

	/**
	 * 通知内容（漢字）の取得
	 * @return knjTsuchinaiyo
	 */
	public String getKnjTsuchinaiyo() {
		return knjTsuchinaiyo;
	}

	/**
	 * 通知内容（漢字）の設定
	 * @param knjTsuchinaiyo
	 */
	public void setKnjTsuchinaiyo(String knjTsuchinaiyo) {
		this.knjTsuchinaiyo = knjTsuchinaiyo;
	}

	/**
	 * 与信状態の取得
	 * @return knjYoshinjyo
	 */
	public String getKnjYoshinjyo() {
		return knjYoshinjyo;
	}

	/**
	 * 与信状態の設定
	 * @param knjYoshinjyo
	 */
	public void setKnjYoshinjyo(String knjYoshinjyo) {
		this.knjYoshinjyo = knjYoshinjyo;
	}

	/**
	 * 直近日数の取得
	 * @return topNum
	 */
	public String getTopNum() {
		return topNum;
	}

	/**
	 * 直近日数の設定
	 * @param topNum
	 */
	public void setTopNum(String topNum) {
		this.topNum = topNum;
	}

	public String getAnkMosymdOld() {
		return ankMosymdOld;
	}

	public void setAnkMosymdOld(String ankMosymdOld) {
		this.ankMosymdOld = ankMosymdOld;
	}
	
	/**
	 * SEMコメント１の取得
	 * @return ankSemCommt1
	 */
	public String getAnkSemCommt1() {
		return ankSemCommt1;
	}

	/**
	 * SEMコメント１の設定
	 * @param ankSemCommt1
	 */
	public void setAnkSemCommt1(String ankSemCommt1) {
		this.ankSemCommt1 = ankSemCommt1;
	}

	/**
	 * SEMコメント２の取得
	 * @return ankSemCommt2
	 */
	public String getAnkSemCommt2() {
		return ankSemCommt2;
	}

	/**
	 * SEMコメント２の設定
	 * @param ankSemCommt2
	 */
	public void setAnkSemCommt2(String ankSemCommt2) {
		this.ankSemCommt2 = ankSemCommt2;
	}

	/**
	 * SEMコメント３の取得
	 * @return ankSemCommt3
	 */
	public String getAnkSemCommt3() {
		return ankSemCommt3;
	}

	/**
	 * SEMコメント３の設定
	 * @param ankSemCommt3
	 */
	public void setAnkSemCommt3(String ankSemCommt3) {
		this.ankSemCommt3 = ankSemCommt3;
	}

	/**
	 * SEMコメント４の取得
	 * @return ankSemCommt4
	 */
	public String getAnkSemCommt4() {
		return ankSemCommt4;
	}

	/**
	 * SEMコメント４の設定
	 * @param ankSemCommt4
	 */
	public void setAnkSemCommt4(String ankSemCommt4) {
		this.ankSemCommt4 = ankSemCommt4;
	}

	/**
	 * SEMコメント５の取得
	 * @return ankSemCommt5
	 */
	public String getAnkSemCommt5() {
		return ankSemCommt5;
	}

	/**
	 * SEMコメント５の設定
	 * @param ankSemCommt5
	 */
	public void setAnkSemCommt5(String ankSemCommt5) {
		this.ankSemCommt5 = ankSemCommt5;
	}

	/**
	 * SEMコメント６の取得
	 * @return ankSemCommt6
	 */
	public String getAnkSemCommt6() {
		return ankSemCommt6;
	}

	/**
	 * SEMコメント６の設定
	 * @param ankSemCommt6
	 */
	public void setAnkSemCommt6(String ankSemCommt6) {
		this.ankSemCommt6 = ankSemCommt6;
	}

	/**
	 * SEMコメント７の取得
	 * @return ankSemCommt7
	 */
	public String getAnkSemCommt7() {
		return ankSemCommt7;
	}

	/**
	 * SEMコメント７の設定
	 * @param ankSemCommt7
	 */
	public void setAnkSemCommt7(String ankSemCommt7) {
		this.ankSemCommt7 = ankSemCommt7;
	}

	/**
	 * SEMコメント８の取得
	 * @return ankSemCommt8
	 */
	public String getAnkSemCommt8() {
		return ankSemCommt8;
	}

	/**
	 * SEMコメント８の設定
	 * @param ankSemCommt8
	 */
	public void setAnkSemCommt8(String ankSemCommt8) {
		this.ankSemCommt8 = ankSemCommt8;
	}

	/**
	 * SEMコメント９の取得
	 * @return ankSemCommt9
	 */
	public String getAnkSemCommt9() {
		return ankSemCommt9;
	}

	/**
	 * SEMコメント９の設定
	 * @param ankSemCommt9
	 */
	public void setAnkSemCommt9(String ankSemCommt9) {
		this.ankSemCommt9 = ankSemCommt9;
	}

	/**
	 * SEMコメント１０の取得
	 * @return ankSemCommt10
	 */
	public String getAnkSemCommt10() {
		return ankSemCommt10;
	}

	/**
	 * SEMコメント１０の設定
	 * @param ankSemCommt10
	 */
	public void setAnkSemCommt10(String ankSemCommt10) {
		this.ankSemCommt10 = ankSemCommt10;
	}

	/**
	 * SEMコメント１１の取得
	 * @return ankSemCommt11
	 */
	public String getAnkSemCommt11() {
		return ankSemCommt11;
	}

	/**
	 * SEMコメント１１の設定
	 * @param ankSemCommt11
	 */
	public void setAnkSemCommt11(String ankSemCommt11) {
		this.ankSemCommt11 = ankSemCommt11;
	}

	/**
	 * SEMコメント１２の取得
	 * @return ankSemCommt12
	 */
	public String getAnkSemCommt12() {
		return ankSemCommt12;
	}

	/**
	 * SEMコメント１２の設定
	 * @param ankSemCommt12
	 */
	public void setAnkSemCommt12(String ankSemCommt12) {
		this.ankSemCommt12 = ankSemCommt12;
	}

	/**
	 * SEMコメント１３の取得
	 * @return ankSemCommt13
	 */
	public String getAnkSemCommt13() {
		return ankSemCommt13;
	}

	/**
	 * SEMコメント１３の設定
	 * @param ankSemCommt13
	 */
	public void setAnkSemCommt13(String ankSemCommt13) {
		this.ankSemCommt13 = ankSemCommt13;
	}

	/**
	 * SEMコメント１４の取得
	 * @return ankSemCommt14
	 */
	public String getAnkSemCommt14() {
		return ankSemCommt14;
	}

	/**
	 * SEMコメント１４の設定
	 * @param ankSemCommt14
	 */
	public void setAnkSemCommt14(String ankSemCommt14) {
		this.ankSemCommt14 = ankSemCommt14;
	}

	/**
	 * SEMコメント１５の取得
	 * @return ankSemCommt15
	 */
	public String getAnkSemCommt15() {
		return ankSemCommt15;
	}

	/**
	 * SEMコメント１５の設定
	 * @param ankSemCommt15
	 */
	public void setAnkSemCommt15(String ankSemCommt15) {
		this.ankSemCommt15 = ankSemCommt15;
	}

	/**
	 * SEMコメントID１の取得
	 * @return ankSemCommtId1
	 */
	public String getAnkSemCommtId1() {
		return ankSemCommtId1;
	}

	/**
	 * SEMコメントID１の設定
	 * @param ankSemCommtId1
	 */
	public void setAnkSemCommtId1(String ankSemCommtId1) {
		this.ankSemCommtId1 = ankSemCommtId1;
	}

	/**
	 * SEMコメントID２の取得
	 * @return ankSemCommtId2
	 */
	public String getAnkSemCommtId2() {
		return ankSemCommtId2;
	}

	/**
	 * SEMコメントID２の設定
	 * @param ankSemCommtId2
	 */
	public void setAnkSemCommtId2(String ankSemCommtId2) {
		this.ankSemCommtId2 = ankSemCommtId2;
	}

	/**
	 * SEMコメントID３の取得
	 * @return ankSemCommtId3
	 */
	public String getAnkSemCommtId3() {
		return ankSemCommtId3;
	}

	/**
	 * SEMコメントID３の設定
	 * @param ankSemCommtId3
	 */
	public void setAnkSemCommtId3(String ankSemCommtId3) {
		this.ankSemCommtId3 = ankSemCommtId3;
	}

	/**
	 * SEMコメントID４の取得
	 * @return ankSemCommtId4
	 */
	public String getAnkSemCommtId4() {
		return ankSemCommtId4;
	}

	/**
	 * SEMコメントID４の設定
	 * @param ankSemCommtId4
	 */
	public void setAnkSemCommtId4(String ankSemCommtId4) {
		this.ankSemCommtId4 = ankSemCommtId4;
	}

	/**
	 * SEMコメントID５の取得
	 * @return ankSemCommtId5
	 */
	public String getAnkSemCommtId5() {
		return ankSemCommtId5;
	}

	/**
	 * SEMコメントID５の設定
	 * @param ankSemCommtId5
	 */
	public void setAnkSemCommtId5(String ankSemCommtId5) {
		this.ankSemCommtId5 = ankSemCommtId5;
	}

	/**
	 * SEMコメントID６の取得
	 * @return ankSemCommtId6
	 */
	public String getAnkSemCommtId6() {
		return ankSemCommtId6;
	}

	/**
	 * SEMコメントID６の設定
	 * @param ankSemCommtId6
	 */
	public void setAnkSemCommtId6(String ankSemCommtId6) {
		this.ankSemCommtId6 = ankSemCommtId6;
	}

	/**
	 * SEMコメントID７の取得
	 * @return ankSemCommtId7
	 */
	public String getAnkSemCommtId7() {
		return ankSemCommtId7;
	}

	/**
	 * SEMコメントID７の設定
	 * @param ankSemCommtId7
	 */
	public void setAnkSemCommtId7(String ankSemCommtId7) {
		this.ankSemCommtId7 = ankSemCommtId7;
	}

	/**
	 * SEMコメントID８の取得
	 * @return ankSemCommtId8
	 */
	public String getAnkSemCommtId8() {
		return ankSemCommtId8;
	}

	/**
	 * SEMコメントID８の設定
	 * @param ankSemCommtId8
	 */
	public void setAnkSemCommtId8(String ankSemCommtId8) {
		this.ankSemCommtId8 = ankSemCommtId8;
	}

	/**
	 * SEMコメントID９の取得
	 * @return ankSemCommtId9
	 */
	public String getAnkSemCommtId9() {
		return ankSemCommtId9;
	}

	/**
	 * SEMコメントID９の設定
	 * @param ankSemCommtId9
	 */
	public void setAnkSemCommtId9(String ankSemCommtId9) {
		this.ankSemCommtId9 = ankSemCommtId9;
	}

	/**
	 * SEMコメントID１０の取得
	 * @return ankSemCommtId10
	 */
	public String getAnkSemCommtId10() {
		return ankSemCommtId10;
	}

	/**
	 * SEMコメントID１０の設定
	 * @param ankSemCommtId10
	 */
	public void setAnkSemCommtId10(String ankSemCommtId10) {
		this.ankSemCommtId10 = ankSemCommtId10;
	}

	/**
	 * SEMコメントID１１の取得
	 * @return ankSemCommtId11
	 */
	public String getAnkSemCommtId11() {
		return ankSemCommtId11;
	}

	/**
	 * SEMコメントID１１の設定
	 * @param ankSemCommtId11
	 */
	public void setAnkSemCommtId11(String ankSemCommtId11) {
		this.ankSemCommtId11 = ankSemCommtId11;
	}

	/**
	 * SEMコメントID１２の取得
	 * @return ankSemCommtId12
	 */
	public String getAnkSemCommtId12() {
		return ankSemCommtId12;
	}

	/**
	 * SEMコメントID１２の設定
	 * @param ankSemCommtId12
	 */
	public void setAnkSemCommtId12(String ankSemCommtId12) {
		this.ankSemCommtId12 = ankSemCommtId12;
	}

	/**
	 * SEMコメントID１３の取得
	 * @return ankSemCommtId13
	 */
	public String getAnkSemCommtId13() {
		return ankSemCommtId13;
	}

	/**
	 * SEMコメントID１３の設定
	 * @param ankSemCommtId13
	 */
	public void setAnkSemCommtId13(String ankSemCommtId13) {
		this.ankSemCommtId13 = ankSemCommtId13;
	}

	/**
	 * SEMコメントID１４の取得
	 * @return ankSemCommtId14
	 */
	public String getAnkSemCommtId14() {
		return ankSemCommtId14;
	}

	/**
	 * SEMコメントID１４の設定
	 * @param ankSemCommtId14
	 */
	public void setAnkSemCommtId14(String ankSemCommtId14) {
		this.ankSemCommtId14 = ankSemCommtId14;
	}

	/**
	 * SEMコメントID１５の取得
	 * @return ankSemCommtId15
	 */
	public String getAnkSemCommtId15() {
		return ankSemCommtId15;
	}

	/**
	 * SEMコメントID１５の設定
	 * @param ankSemCommtId15
	 */
	public void setAnkSemCommtId15(String ankSemCommtId15) {
		this.ankSemCommtId15 = ankSemCommtId15;
	}


	/**
	 * SEMコメントレベル区分１の取得
	 * @return ankSemCommtLvn1
	 */
	public String getAnkSemCommtLvn1() {
		return ankSemCommtLvn1;
	}

	/**
	 * SEMコメントレベル区分１の設定
	 * @param ankSemCommtLvn1
	 */
	public void setAnkSemCommtLvn1(String ankSemCommtLvn1) {
		this.ankSemCommtLvn1 = ankSemCommtLvn1;
	}

	/**
	 * SEMコメントレベル区分２の取得
	 * @return ankSemCommtLvn2
	 */
	public String getAnkSemCommtLvn2() {
		return ankSemCommtLvn2;
	}

	/**
	 * SEMコメントレベル区分２の設定
	 * @param ankSemCommtLvn2
	 */
	public void setAnkSemCommtLvn2(String ankSemCommtLvn2) {
		this.ankSemCommtLvn2 = ankSemCommtLvn2;
	}

	/**
	 * SEMコメントレベル区分３の取得
	 * @return ankSemCommtLvn3
	 */
	public String getAnkSemCommtLvn3() {
		return ankSemCommtLvn3;
	}

	/**
	 * SEMコメントレベル区分３の設定
	 * @param ankSemCommtLvn3
	 */
	public void setAnkSemCommtLvn3(String ankSemCommtLvn3) {
		this.ankSemCommtLvn3 = ankSemCommtLvn3;
	}

	/**
	 * SEMコメントレベル区分４の取得
	 * @return ankSemCommtLvn4
	 */
	public String getAnkSemCommtLvn4() {
		return ankSemCommtLvn4;
	}

	/**
	 * SEMコメントレベル区分４の設定
	 * @param ankSemCommtLvn4
	 */
	public void setAnkSemCommtLvn4(String ankSemCommtLvn4) {
		this.ankSemCommtLvn4 = ankSemCommtLvn4;
	}

	/**
	 * SEMコメントレベル区分５の取得
	 * @return ankSemCommtLvn5
	 */
	public String getAnkSemCommtLvn5() {
		return ankSemCommtLvn5;
	}

	/**
	 * SEMコメントレベル区分５の設定
	 * @param ankSemCommtLvn5
	 */
	public void setAnkSemCommtLvn5(String ankSemCommtLvn5) {
		this.ankSemCommtLvn5 = ankSemCommtLvn5;
	}

	/**
	 * SEMコメントレベル区分６の取得
	 * @return ankSemCommtLvn6
	 */
	public String getAnkSemCommtLvn6() {
		return ankSemCommtLvn6;
	}

	/**
	 * SEMコメントレベル区分６の設定
	 * @param ankSemCommtLvn6
	 */
	public void setAnkSemCommtLvn6(String ankSemCommtLvn6) {
		this.ankSemCommtLvn6 = ankSemCommtLvn6;
	}

	/**
	 * SEMコメントレベル区分７の取得
	 * @return ankSemCommtLvn7
	 */
	public String getAnkSemCommtLvn7() {
		return ankSemCommtLvn7;
	}

	/**
	 * SEMコメントレベル区分７の設定
	 * @param ankSemCommtLvn7
	 */
	public void setAnkSemCommtLvn7(String ankSemCommtLvn7) {
		this.ankSemCommtLvn7 = ankSemCommtLvn7;
	}

	/**
	 * SEMコメントレベル区分８の取得
	 * @return ankSemCommtLvn8
	 */
	public String getAnkSemCommtLvn8() {
		return ankSemCommtLvn8;
	}

	/**
	 * SEMコメントレベル区分８の設定
	 * @param ankSemCommtLvn8
	 */
	public void setAnkSemCommtLvn8(String ankSemCommtLvn8) {
		this.ankSemCommtLvn8 = ankSemCommtLvn8;
	}

	/**
	 * SEMコメントレベル区分９の取得
	 * @return ankSemCommtLvn9
	 */
	public String getAnkSemCommtLvn9() {
		return ankSemCommtLvn9;
	}

	/**
	 * SEMコメントレベル区分９の設定
	 * @param ankSemCommtLvn9
	 */
	public void setAnkSemCommtLvn9(String ankSemCommtLvn9) {
		this.ankSemCommtLvn9 = ankSemCommtLvn9;
	}

	/**
	 * SEMコメントレベル区分１０の取得
	 * @return ankSemCommtLvn10
	 */
	public String getAnkSemCommtLvn10() {
		return ankSemCommtLvn10;
	}

	/**
	 * SEMコメントレベル区分１０の設定
	 * @param ankSemCommtLvn10
	 */
	public void setAnkSemCommtLvn10(String ankSemCommtLvn10) {
		this.ankSemCommtLvn10 = ankSemCommtLvn10;
	}

	/**
	 * SEMコメントレベル区分１１の取得
	 * @return ankSemCommtLvn11
	 */
	public String getAnkSemCommtLvn11() {
		return ankSemCommtLvn11;
	}

	/**
	 * SEMコメントレベル区分１１の設定
	 * @param ankSemCommtLvn11
	 */
	public void setAnkSemCommtLvn11(String ankSemCommtLvn11) {
		this.ankSemCommtLvn11 = ankSemCommtLvn11;
	}

	/**
	 * SEMコメントレベル区分１２の取得
	 * @return ankSemCommtLvn12
	 */
	public String getAnkSemCommtLvn12() {
		return ankSemCommtLvn12;
	}

	/**
	 * SEMコメントレベル区分１２の設定
	 * @param ankSemCommtLvn12
	 */
	public void setAnkSemCommtLvn12(String ankSemCommtLvn12) {
		this.ankSemCommtLvn12 = ankSemCommtLvn12;
	}

	/**
	 * SEMコメントレベル区分１３の取得
	 * @return ankSemCommtLvn13
	 */
	public String getAnkSemCommtLvn13() {
		return ankSemCommtLvn13;
	}

	/**
	 * SEMコメントレベル区分１３の設定
	 * @param ankSemCommtLvn13
	 */
	public void setAnkSemCommtLvn13(String ankSemCommtLvn13) {
		this.ankSemCommtLvn13 = ankSemCommtLvn13;
	}

	/**
	 * SEMコメントレベル区分１４の取得
	 * @return ankSemCommtLvn14
	 */
	public String getAnkSemCommtLvn14() {
		return ankSemCommtLvn14;
	}

	/**
	 * SEMコメントレベル区分１４の設定
	 * @param ankSemCommtLvn14
	 */
	public void setAnkSemCommtLvn14(String ankSemCommtLvn14) {
		this.ankSemCommtLvn14 = ankSemCommtLvn14;
	}

	/**
	 * SEMコメントレベル区分１５の取得
	 * @return ankSemCommtLvn15
	 */
	public String getAnkSemCommtLvn15() {
		return ankSemCommtLvn15;
	}

	/**
	 * SEMコメントレベル区分１５の設定
	 * @param ankSemCommtLvn15
	 */
	public void setAnkSemCommtLvn15(String ankSemCommtLvn15) {
		this.ankSemCommtLvn15 = ankSemCommtLvn15;
	}

	/**
	 * SEMコメント対象区分１の取得
	 * @return ankSemCommtObjn1
	 */
	public String getAnkSemCommtObjn1() {
		return ankSemCommtObjn1;
	}

	/**
	 * SEMコメント対象区分１の設定
	 * @param ankSemCommtObjn1
	 */
	public void setAnkSemCommtObjn1(String ankSemCommtObjn1) {
		this.ankSemCommtObjn1 = ankSemCommtObjn1;
	}

	/**
	 * SEMコメント対象区分２の取得
	 * @return ankSemCommtObjn2
	 */
	public String getAnkSemCommtObjn2() {
		return ankSemCommtObjn2;
	}

	/**
	 * SEMコメント対象区分２の設定
	 * @param ankSemCommtObjn2
	 */
	public void setAnkSemCommtObjn2(String ankSemCommtObjn2) {
		this.ankSemCommtObjn2 = ankSemCommtObjn2;
	}

	/**
	 * SEMコメント対象区分３の取得
	 * @return ankSemCommtObjn3
	 */
	public String getAnkSemCommtObjn3() {
		return ankSemCommtObjn3;
	}

	/**
	 * SEMコメント対象区分３の設定
	 * @param ankSemCommtObjn3
	 */
	public void setAnkSemCommtObjn3(String ankSemCommtObjn3) {
		this.ankSemCommtObjn3 = ankSemCommtObjn3;
	}

	/**
	 * SEMコメント対象区分４の取得
	 * @return ankSemCommtObjn4
	 */
	public String getAnkSemCommtObjn4() {
		return ankSemCommtObjn4;
	}

	/**
	 * SEMコメント対象区分４の設定
	 * @param ankSemCommtObjn4
	 */
	public void setAnkSemCommtObjn4(String ankSemCommtObjn4) {
		this.ankSemCommtObjn4 = ankSemCommtObjn4;
	}

	/**
	 * SEMコメント対象区分５の取得
	 * @return ankSemCommtObjn5
	 */
	public String getAnkSemCommtObjn5() {
		return ankSemCommtObjn5;
	}

	/**
	 * SEMコメント対象区分５の設定
	 * @param ankSemCommtObjn5
	 */
	public void setAnkSemCommtObjn5(String ankSemCommtObjn5) {
		this.ankSemCommtObjn5 = ankSemCommtObjn5;
	}

	/**
	 * SEMコメント対象区分６の取得
	 * @return ankSemCommtObjn6
	 */
	public String getAnkSemCommtObjn6() {
		return ankSemCommtObjn6;
	}

	/**
	 * SEMコメント対象区分６の設定
	 * @param ankSemCommtObjn6
	 */
	public void setAnkSemCommtObjn6(String ankSemCommtObjn6) {
		this.ankSemCommtObjn6 = ankSemCommtObjn6;
	}

	/**
	 * SEMコメント対象区分７の取得
	 * @return ankSemCommtObjn7
	 */
	public String getAnkSemCommtObjn7() {
		return ankSemCommtObjn7;
	}

	/**
	 * SEMコメント対象区分７の設定
	 * @param ankSemCommtObjn7
	 */
	public void setAnkSemCommtObjn7(String ankSemCommtObjn7) {
		this.ankSemCommtObjn7 = ankSemCommtObjn7;
	}

	/**
	 * SEMコメント対象区分８の取得
	 * @return ankSemCommtObjn8
	 */
	public String getAnkSemCommtObjn8() {
		return ankSemCommtObjn8;
	}

	/**
	 * SEMコメント対象区分８の設定
	 * @param ankSemCommtObjn8
	 */
	public void setAnkSemCommtObjn8(String ankSemCommtObjn8) {
		this.ankSemCommtObjn8 = ankSemCommtObjn8;
	}

	/**
	 * SEMコメント対象区分９の取得
	 * @return ankSemCommtObjn9
	 */
	public String getAnkSemCommtObjn9() {
		return ankSemCommtObjn9;
	}

	/**
	 * SEMコメント対象区分９の設定
	 * @param ankSemCommtObjn9
	 */
	public void setAnkSemCommtObjn9(String ankSemCommtObjn9) {
		this.ankSemCommtObjn9 = ankSemCommtObjn9;
	}

	/**
	 * SEMコメント対象区分１０の取得
	 * @return ankSemCommtObjn10
	 */
	public String getAnkSemCommtObjn10() {
		return ankSemCommtObjn10;
	}

	/**
	 * SEMコメント対象区分１０の設定
	 * @param ankSemCommtObjn10
	 */
	public void setAnkSemCommtObjn10(String ankSemCommtObjn10) {
		this.ankSemCommtObjn10 = ankSemCommtObjn10;
	}

	/**
	 * SEMコメント対象区分１１の取得
	 * @return ankSemCommtObjn11
	 */
	public String getAnkSemCommtObjn11() {
		return ankSemCommtObjn11;
	}

	/**
	 * SEMコメント対象区分１１の設定
	 * @param ankSemCommtObjn11
	 */
	public void setAnkSemCommtObjn11(String ankSemCommtObjn11) {
		this.ankSemCommtObjn11 = ankSemCommtObjn11;
	}

	/**
	 * SEMコメント対象区分１２の取得
	 * @return ankSemCommtObjn12
	 */
	public String getAnkSemCommtObjn12() {
		return ankSemCommtObjn12;
	}

	/**
	 * SEMコメント対象区分１２の設定
	 * @param ankSemCommtObjn12
	 */
	public void setAnkSemCommtObjn12(String ankSemCommtObjn12) {
		this.ankSemCommtObjn12 = ankSemCommtObjn12;
	}

	/**
	 * SEMコメント対象区分１３の取得
	 * @return ankSemCommtObjn13
	 */
	public String getAnkSemCommtObjn13() {
		return ankSemCommtObjn13;
	}

	/**
	 * SEMコメント対象区分１３の設定
	 * @param ankSemCommtObjn13
	 */
	public void setAnkSemCommtObjn13(String ankSemCommtObjn13) {
		this.ankSemCommtObjn13 = ankSemCommtObjn13;
	}

	/**
	 * SEMコメント対象区分１４の取得
	 * @return ankSemCommtObjn14
	 */
	public String getAnkSemCommtObjn14() {
		return ankSemCommtObjn14;
	}

	/**
	 * SEMコメント対象区分１４の設定
	 * @param ankSemCommtObjn14
	 */
	public void setAnkSemCommtObjn14(String ankSemCommtObjn14) {
		this.ankSemCommtObjn14 = ankSemCommtObjn14;
	}

	/**
	 * SEMコメント対象区分１５の取得
	 * @return ankSemCommtObjn15
	 */
	public String getAnkSemCommtObjn15() {
		return ankSemCommtObjn15;
	}

	/**
	 * SEMコメント対象区分１５の設定
	 * @param ankSemCommtObjn15
	 */
	public void setAnkSemCommtObjn15(String ankSemCommtObjn15) {
		this.ankSemCommtObjn15 = ankSemCommtObjn15;
	}
	
	/**
	 * SEMコメントACD1の取得
	 * @return ankSemCommtACD1
	 */
	public String getAnkSemCommtACD1() {
		return ankSemCommtACD1;
	}

	/**
	 * SEMコメントACD1の設定
	 * @param ankSemCommtACD1
	 */
	public void setAnkSemCommtACD1(String ankSemCommtACD1) {
		this.ankSemCommtACD1 = ankSemCommtACD1;
	}
	
	/**
	 * SEMコメントACD2の取得
	 * @return ankSemCommtACD2
	 */
	public String getAnkSemCommtACD2() {
		return ankSemCommtACD2;
	}

	/**
	 * SEMコメントACD2の設定
	 * @param ankSemCommtACD2
	 */
	public void setAnkSemCommtACD2(String ankSemCommtACD2) {
		this.ankSemCommtACD2 = ankSemCommtACD2;
	}

	/**
	 * SEMコメントACD3の取得
	 * @return ankSemCommtACD3
	 */
	public String getAnkSemCommtACD3() {
		return ankSemCommtACD3;
	}

	/**
	 * SEMコメントACD3の設定
	 * @param ankSemCommtACD3
	 */
	public void setAnkSemCommtACD3(String ankSemCommtACD3) {
		this.ankSemCommtACD3 = ankSemCommtACD3;
	}
	
	/**
	 * SEMコメントACD4の取得
	 * @return ankSemCommtACD4
	 */
	public String getAnkSemCommtACD4() {
		return ankSemCommtACD4;
	}

	/**
	 * SEMコメントACD4の設定
	 * @param ankSemCommtACD4
	 */
	public void setAnkSemCommtACD4(String ankSemCommtACD4) {
		this.ankSemCommtACD4 = ankSemCommtACD4;
	}
	
	/**
	 * SEMコメントACD5の取得
	 * @return ankSemCommtACD5
	 */
	public String getAnkSemCommtACD5() {
		return ankSemCommtACD5;
	}

	/**
	 * SEMコメントACD5の設定
	 * @param ankSemCommtACD5
	 */
	public void setAnkSemCommtACD5(String ankSemCommtACD5) {
		this.ankSemCommtACD5 = ankSemCommtACD5;
	}
	
	/**
	 * SEMコメントACD6の取得
	 * @return ankSemCommtACD6
	 */
	public String getAnkSemCommtACD6() {
		return ankSemCommtACD6;
	}

	/**
	 * SEMコメントACD6の設定
	 * @param ankSemCommtACD6
	 */
	public void setAnkSemCommtACD6(String ankSemCommtACD6) {
		this.ankSemCommtACD6 = ankSemCommtACD6;
	}
	
	/**
	 * SEMコメントACD7の取得
	 * @return ankSemCommtACD7
	 */
	public String getAnkSemCommtACD7() {
		return ankSemCommtACD7;
	}

	/**
	 * SEMコメントACD7の設定
	 * @param ankSemCommtACD7
	 */
	public void setAnkSemCommtACD7(String ankSemCommtACD7) {
		this.ankSemCommtACD7 = ankSemCommtACD7;
	}
	
	/**
	 * SEMコメントACD8の取得
	 * @return ankSemCommtACD8
	 */
	public String getAnkSemCommtACD8() {
		return ankSemCommtACD8;
	}

	/**
	 * SEMコメントACD8の設定
	 * @param ankSemCommtACD8
	 */
	public void setAnkSemCommtACD8(String ankSemCommtACD8) {
		this.ankSemCommtACD8 = ankSemCommtACD8;
	}
	
	/**
	 * SEMコメントACD9の取得
	 * @return ankSemCommtACD9
	 */
	public String getAnkSemCommtACD9() {
		return ankSemCommtACD9;
	}

	/**
	 * SEMコメントACD9の設定
	 * @param ankSemCommtACD9
	 */
	public void setAnkSemCommtACD9(String ankSemCommtACD9) {
		this.ankSemCommtACD9 = ankSemCommtACD9;
	}
	
	/**
	 * SEMコメントACD10の取得
	 * @return ankSemCommtACD10
	 */
	public String getAnkSemCommtACD10() {
		return ankSemCommtACD10;
	}

	/**
	 * SEMコメントACD10の設定
	 * @param ankSemCommtACD10
	 */
	public void setAnkSemCommtACD10(String ankSemCommtACD10) {
		this.ankSemCommtACD10 = ankSemCommtACD10;
	}
	
	/**
	 * SEMコメントACD11の取得
	 * @return ankSemCommtACD11
	 */
	public String getAnkSemCommtACD11() {
		return ankSemCommtACD11;
	}

	/**
	 * SEMコメントACD11の設定
	 * @param ankSemCommtACD11
	 */
	public void setAnkSemCommtACD11(String ankSemCommtACD11) {
		this.ankSemCommtACD11 = ankSemCommtACD11;
	}
	
	/**
	 * SEMコメントACD12の取得
	 * @return ankSemCommtACD12
	 */
	public String getAnkSemCommtACD12() {
		return ankSemCommtACD12;
	}

	/**
	 * SEMコメントACD12の設定
	 * @param ankSemCommtACD12
	 */
	public void setAnkSemCommtACD12(String ankSemCommtACD12) {
		this.ankSemCommtACD12 = ankSemCommtACD12;
	}
	
	/**
	 * SEMコメントACD13の取得
	 * @return ankSemCommtACD13
	 */
	public String getAnkSemCommtACD13() {
		return ankSemCommtACD13;
	}

	/**
	 * SEMコメントACD13の設定
	 * @param ankSemCommtACD13
	 */
	public void setAnkSemCommtACD13(String ankSemCommtACD13) {
		this.ankSemCommtACD13 = ankSemCommtACD13;
	}
	
	/**
	 * SEMコメントACD14の取得
	 * @return ankSemCommtACD14
	 */
	public String getAnkSemCommtACD14() {
		return ankSemCommtACD14;
	}

	/**
	 * SEMコメントACD14の設定
	 * @param ankSemCommtACD14
	 */
	public void setAnkSemCommtACD14(String ankSemCommtACD14) {
		this.ankSemCommtACD14 = ankSemCommtACD14;
	}
	
	/**
	 * SEMコメントACD15の取得
	 * @return ankSemCommtACD15
	 */
	public String getAnkSemCommtACD15() {
		return ankSemCommtACD15;
	}

	/**
	 * SEMコメントACD15の設定
	 * @param ankSemCommtACD15
	 */
	public void setAnkSemCommtACD15(String ankSemCommtACD15) {
		this.ankSemCommtACD15 = ankSemCommtACD15;
	}
}
