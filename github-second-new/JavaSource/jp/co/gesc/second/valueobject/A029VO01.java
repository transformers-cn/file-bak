//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.List;

import jp.co.gesc.base.util.AutoArrayList;

/**
*
* File Name: A029VO01.java (ＷＥＢ申込(申込内容確認)VO)
*　　　　 
* Created: 2008/7/25
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:46:38 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/25		TengXiaoJun		新規作成
*	2.0		2010/04/08		HUDONG			ITO対応（WEB申込－内容確認）
*	3.0		2010/04/27		HUDONG			ITO対応（WEB申込－内容確認）
*	4.0		2010/4/19		JiangYun		電話申込（受付日時項目追加対応）
*	5.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	6.0		2012/04/11		HUDONG			S0120006（WEB申込－取扱店担当者の追加）
*	7.0		2012/06/22		HUDONG			TDB引用
*	8.0		2012/09/11		DHC				GEA_SECOND改善
*   9.0     2013/11/16      LIQIANG         審査結果一覧（既存申込改修)
*   10.0	2014/06/04		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*   10.1	2017/01/05		DongZhengang	項目「法人番号」と項目「ダンズナンバー」を追加します
**/
public class A029VO01 implements Serializable {
	
	/** 受付方法. */
	private String  ankUkehou         = "";

	/** 申込みコメント. */
	private String  knjMoucmt         = "";
	/** ユニークコード.<br>SEQ番号 */
	private int    numSeq           = 0;
	/** ストアコード. */
	private String ankStrCd         = "";	
	/** ストア名称. */
	private String knjStrNamN = "";	
	/** 法人呼称区分. */
	private String ankHokoKbn       = "";
	/** 法人呼称前後区分. */
	private String ankHokoZgKbn     = "";
	/** 契約者名（カナ）. */
	private String ankKeiNam        = "";
	/** 契約者名（漢字）. */
	private String knjKeiNamN       = "";
	/** 部署名. */
	private String knjTabuNamN      = "";
	/** 担当者名. */
	private String knjTanNamN       = "";
	/** 郵便番号. */
	private String ankZipNo         = "";
	// ADD BY HUDONG 20100408 FOR ITO START
	/**市区コード*/
	private String ankShikucd = "";
	// ADD BY HUDONG 20100408 FOR ITO END	
	/** 契約者住所. */
	private String knjKeiJushoN     = "";
	/** 契約者住所（カナ）. */
	private String knjKeiJushoNKaNa     = "";
	/** 代表者名（カナ）. */
	private String ankDaiNam        = "";
	/** 代表者名（漢字）. */
	private String knjDaiNamN       = "";
	/** 契約者電話番号. */
	private String ankKeiTelNo      = "";
	/** 本社代表ＴＥＬ. */
	private String ankHonTelNo      = "";
	/** 設立年月.<br>上１桁：元号 M:明治,T:大正, S:昭和,H:平成 */
	private String ankSetsuYmd      = "";
	/** 資本金.<br>符号付、単位：万円 */
	private int    numShihonKin     = 0;
	/** 年商.<br>符号付、単位：万円 */
	private int    numNensho        = 0;
	/** ＷＥＢ取引種類.<br>1:リース,2:ビジネスローン */
	private String ankWebTorSyu     = "";
	/** ＷＥＢ申込形態.<br>1:新規,2:増設,3:グレードアップ */
	private String ankWebMouKei     = "";
	/** 品番1. */
	private String ankHinban1       = "";
	/** 商品名1. */
	private String knjHinNam1       = "";
	/** 型式1. */
	private String ankKata1         = "";
	/** 数量1. */
	private int    numSu1           = 0;
	/** 品番2. */
	private String ankHinban2       = "";
	/** 商品名2. */
	private String knjHinNam2       = "";
	/** 型式2. */
	private String ankKata2         = "";
	/** 数量2. */
	private int    numSu2           = 0;
	/** 品番3. */
	private String ankHinban3       = "";
	/** 商品名3. */
	private String knjHinNam3       = "";
	/** 型式3. */
	private String ankKata3         = "";
	/** 数量3. */
	private int    numSu3           = 0;
	/** 期間.<br>240以下 */
	private int    numKikan         = 0;
	/** 月額.<br>符号付、Ｂローン時999,999,999以下 */
	private long   numGetGak        = 0;
	/** 物件価額.<br>符号付、Ｂローン時999,999,999以下 */
	private long   numBknGak        = 0;
	/** 総額.<br>符号付、Ｂローン時999,999,999以下 */
	private long   numSoGak         = 0;
	/** 設置先区分.<br>1:契約者住所,2:その他 */
	private String ankSechiKbn      = "";
	// ADD BY HUDONG 20100408 FOR ITO START		
	/** 設置先郵便番号 */
	private String ankSechiZipno    = "";
	/** 設置先市区コード */
	private String ankSechiShikucd    = "";
	/** 設置先住所ｶﾅ */
	private String knjSechiJushoKana    = "";
	// ADD BY HUDONG 20100408 FOR ITO END	
	/** 設置先住所. */
	private String knjSechiJusho    = "";
	/** ＷＥＢ申込番号. */
	private String ankWebMouNo      = "";
	/** ＷＥＢ申込日付.<br>yyyymmdd */
	private String ankWebMouYmd     = "";
	/** ＷＥＢ申込時刻.<br>hhmmssss(秒はミリ秒まで) */
	private String ankWebMouHms     = "";
	/** 会社名. */
	private String knjKaishaNamN    = "";
	/** 営業部名（漢字）. */
	private String knjEigyobNamN    = "";
	/** 営業部電話番号. */
	private String ankEigyobTel     = "";
	/** 営業部ＦＡＸ番号. */
	private String ankEigyobFax     = "";
	/** ＦＡＸ連絡区分. */
	private String ankFaxRenKbn     = "";
	/** 営業担当者名.<br>ｽﾄｱMの売担→担当者Mの氏名ｺｰﾄﾞ→社員Mの氏名 */
	private String knjEigyoTanNamN  = "";
	/** 営業担当者メールアドレス.<br>ｽﾄｱMの売担→担当者Mの氏名ｺｰﾄﾞ→社員M補助Fのﾒｰﾙｱﾄﾞﾚｽ */
	private String ankEigyoTanMailA = "";
	/** ステータス.<br>0:正常,1:I/Oエラー */
	private String ankSts           = "";
	/** ユーザーID */
	private String ankUserId        = "";
	/** ユーザー名 */
	private String ankUserName      = "";
	/** 整理番号 */
	private String ankSerino        = "";
	/**入力支店営業所ｺｰﾄﾞ*/
	private String ankNyuSieiCd        = "";
	
	/**入力営業所名*/
	private String knjNyuSieiName        = "";
	
	/**社員ｺｰﾄﾞ*/
	private String ankNyuSiMeiCd        = "";

	/**社員氏名（漢字）*/
	private String knjNyuSiMeiName        = "";
	// ADD BY JiangYun FOR WEB申込　申込内容確認 2010/04/16 START
	/**申込受付時間 */
	private String ankUkeymdhm;
	
	/** 営業担当者 */
	private String knjEigyoUserName = "";
	//ADD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 START
	/** 案件担当者CD */
	private String knjeigyouserCd = "";
	//ADD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 END
	//ADD BY HUDONG 20120704 FOR TDB引用 START
	/** ＷＥＢ入力方法 */
	private String ankwebmouniu = "";
	
	/** TDB引用_代表電話番号 */
	private String ankKeiTelNoForTDB = "";
	
	/** 帝国企業コード */
	private String tdbcd = "";
	
	/** ログイン者のSSOID */
	private String ssoId = "";	
	
	//ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) START
	/** 番号 */
	private int ankNum = 0;
	
	/** メ－カ－名 */
	private String knjMekaNm;

	/** 製造番号 */
	private String ankSeiZaoNum;
	
	/** 品番 */
	private String ankHinban;
	
	/** 商品名 */
	private String knjHinNam;
	
	/** 型式 */
	private String ankKata;
	
	/** 数量 */
	private int numSu = 0;
	
	/** 作成者ID */
	private String ankCreatorCd;
	//ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) END
	
	//ADD BY HUDONG 20120704 FOR TDB引用 END
	//AutoFax有無区分
	private String ankAutoFaxFlg = "";
	
	//ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START
	/* (1-999)物件 */
	private List bukkenList = new AutoArrayList(A027VO03.class);
	
	//ADD BY SUNJIAYANG 2014/05/29 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
	/** 納品予定日 */
	private String numNouDt = "";
	
	/** コメント */
	private String numBusCmt = "";
	
	//ADD BY DongZhengang FOR AMLプロセス 20170105 START
	/*　法人番号　 */
	private String corporateNumber;
	
	public String getCorporateNumber() {
		return corporateNumber;
	}
	public void setCorporateNumber(String corporateNumber) {
		this.corporateNumber = corporateNumber;
	}
	
	/*　ダンズナンバー　 */
	private String dunsNumber;
	
	public String getDunsNumber() {
		return dunsNumber;
	}
	public void setDunsNumber(String dunsNumber) {
		this.dunsNumber = dunsNumber;
	}
	//ADD BY DongZhengang FOR AMLプロセス 20170105 END
	/**
	 * @return numBusCmt
	 */
	public String getNumBusCmt() {
		return numBusCmt;
	}

	/**
	 * @param numBusCmt 設定する numBusCmt
	 */
	public void setNumBusCmt(String numBusCmt) {
		this.numBusCmt = numBusCmt;
	}

	/**
	 * @return numNouDt
	 */
	public String getNumNouDt() {
		return numNouDt;
	}

	/**
	 * @param numNouDt 設定する numNouDt
	 */
	public void setNumNouDt(String numNouDt) {
		this.numNouDt = numNouDt;
	}
	//ADD BY SUNJIAYANG 2014/05/29 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
	
	public String getAnkUkeymdhm() {
		return ankUkeymdhm;
	}
	public void setAnkUkeymdhm(String ankUkeymdhm) {
		this.ankUkeymdhm = ankUkeymdhm;
	}
	// ADD BY JiangYun FOR WEB申込　申込内容確認 2010/04/16 END	
	public String getAnkDaiNam() {
		return ankDaiNam;
	}
	public void setAnkDaiNam(String ankDaiNam) {
		this.ankDaiNam = ankDaiNam;
	}
	public String getAnkEigyobFax() {
		return ankEigyobFax;
	}
	public void setAnkEigyobFax(String ankEigyobFax) {
		this.ankEigyobFax = ankEigyobFax;
	}
	public String getAnkEigyobTel() {
		return ankEigyobTel;
	}
	public void setAnkEigyobTel(String ankEigyobTel) {
		this.ankEigyobTel = ankEigyobTel;
	}
	public String getAnkEigyoTanMailA() {
		return ankEigyoTanMailA;
	}
	public void setAnkEigyoTanMailA(String ankEigyoTanMailA) {
		this.ankEigyoTanMailA = ankEigyoTanMailA;
	}
	public String getAnkFaxRenKbn() {
		return ankFaxRenKbn;
	}
	public void setAnkFaxRenKbn(String ankFaxRenKbn) {
		this.ankFaxRenKbn = ankFaxRenKbn;
	}
	public String getAnkHinban1() {
		return ankHinban1;
	}
	public void setAnkHinban1(String ankHinban1) {
		this.ankHinban1 = ankHinban1;
	}
	public String getAnkHinban2() {
		return ankHinban2;
	}
	public void setAnkHinban2(String ankHinban2) {
		this.ankHinban2 = ankHinban2;
	}
	public String getAnkHinban3() {
		return ankHinban3;
	}
	public void setAnkHinban3(String ankHinban3) {
		this.ankHinban3 = ankHinban3;
	}
	public String getAnkHokoKbn() {
		return ankHokoKbn;
	}
	public void setAnkHokoKbn(String ankHokoKbn) {
		this.ankHokoKbn = ankHokoKbn;
	}
	public String getAnkHokoZgKbn() {
		return ankHokoZgKbn;
	}
	public void setAnkHokoZgKbn(String ankHokoZgKbn) {
		this.ankHokoZgKbn = ankHokoZgKbn;
	}
	public String getAnkHonTelNo() {
		return ankHonTelNo;
	}
	public void setAnkHonTelNo(String ankHonTelNo) {
		this.ankHonTelNo = ankHonTelNo;
	}
	public String getAnkKata1() {
		return ankKata1;
	}
	public void setAnkKata1(String ankKata1) {
		this.ankKata1 = ankKata1;
	}
	public String getAnkKata2() {
		return ankKata2;
	}
	public void setAnkKata2(String ankKata2) {
		this.ankKata2 = ankKata2;
	}
	public String getAnkKata3() {
		return ankKata3;
	}
	public void setAnkKata3(String ankKata3) {
		this.ankKata3 = ankKata3;
	}
	public String getAnkKeiNam() {
		return ankKeiNam;
	}
	public void setAnkKeiNam(String ankKeiNam) {
		this.ankKeiNam = ankKeiNam;
	}
	public String getAnkKeiTelNo() {
		return ankKeiTelNo;
	}
	public void setAnkKeiTelNo(String ankKeiTelNo) {
		this.ankKeiTelNo = ankKeiTelNo;
	}
	public String getAnkSechiKbn() {
		return ankSechiKbn;
	}
	public void setAnkSechiKbn(String ankSechiKbn) {
		this.ankSechiKbn = ankSechiKbn;
	}
	public String getAnkSetsuYmd() {
		return ankSetsuYmd;
	}
	public void setAnkSetsuYmd(String ankSetsuYmd) {
		this.ankSetsuYmd = ankSetsuYmd;
	}
	public String getAnkStrCd() {
		return ankStrCd;
	}
	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}
	public String getAnkSts() {
		return ankSts;
	}
	public void setAnkSts(String ankSts) {
		this.ankSts = ankSts;
	}
	public String getAnkUserId() {
		return ankUserId;
	}
	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}
	public String getAnkUserName() {
		return ankUserName;
	}
	public void setAnkUserName(String ankUserName) {
		this.ankUserName = ankUserName;
	}
	public String getAnkWebMouHms() {
		return ankWebMouHms;
	}
	public void setAnkWebMouHms(String ankWebMouHms) {
		this.ankWebMouHms = ankWebMouHms;
	}
	public String getAnkWebMouKei() {
		return ankWebMouKei;
	}
	public void setAnkWebMouKei(String ankWebMouKei) {
		this.ankWebMouKei = ankWebMouKei;
	}
	public String getAnkWebMouNo() {
		return ankWebMouNo;
	}
	public void setAnkWebMouNo(String ankWebMouNo) {
		this.ankWebMouNo = ankWebMouNo;
	}
	public String getAnkWebMouYmd() {
		return ankWebMouYmd;
	}
	public void setAnkWebMouYmd(String ankWebMouYmd) {
		this.ankWebMouYmd = ankWebMouYmd;
	}
	public String getAnkWebTorSyu() {
		return ankWebTorSyu;
	}
	public void setAnkWebTorSyu(String ankWebTorSyu) {
		this.ankWebTorSyu = ankWebTorSyu;
	}
	public String getAnkZipNo() {
		return ankZipNo;
	}
	public void setAnkZipNo(String ankZipNo) {
		this.ankZipNo = ankZipNo;
	}
	public String getKnjDaiNamN() {
		return knjDaiNamN;
	}
	public void setKnjDaiNamN(String knjDaiNamN) {
		this.knjDaiNamN = knjDaiNamN;
	}
	public String getKnjEigyobNamN() {
		return knjEigyobNamN;
	}
	public void setKnjEigyobNamN(String knjEigyobNamN) {
		this.knjEigyobNamN = knjEigyobNamN;
	}
	public String getKnjEigyoTanNamN() {
		return knjEigyoTanNamN;
	}
	public void setKnjEigyoTanNamN(String knjEigyoTanNamN) {
		this.knjEigyoTanNamN = knjEigyoTanNamN;
	}
	public String getKnjHinNam1() {
		return knjHinNam1;
	}
	public void setKnjHinNam1(String knjHinNam1) {
		this.knjHinNam1 = knjHinNam1;
	}
	public String getKnjHinNam2() {
		return knjHinNam2;
	}
	public void setKnjHinNam2(String knjHinNam2) {
		this.knjHinNam2 = knjHinNam2;
	}
	public String getKnjHinNam3() {
		return knjHinNam3;
	}
	public void setKnjHinNam3(String knjHinNam3) {
		this.knjHinNam3 = knjHinNam3;
	}
	public String getKnjKaishaNamN() {
		return knjKaishaNamN;
	}
	public void setKnjKaishaNamN(String knjKaishaNamN) {
		this.knjKaishaNamN = knjKaishaNamN;
	}
	public String getKnjKeiJushoN() {
		return knjKeiJushoN;
	}
	public void setKnjKeiJushoN(String knjKeiJushoN) {
		this.knjKeiJushoN = knjKeiJushoN;
	}
	public String getKnjKeiNamN() {
		return knjKeiNamN;
	}
	public void setKnjKeiNamN(String knjKeiNamN) {
		this.knjKeiNamN = knjKeiNamN;
	}
	public String getKnjSechiJusho() {
		return knjSechiJusho;
	}
	// ADD BY HUDONG 20100408 FOR ITO START
	/**
	 * @return ankSechiShikucd
	 */
	public String getAnkSechiShikucd() {
		return ankSechiShikucd;
	}
	/**
	 * @param ankSechiShikucd 設定する ankSechiShikucd
	 */
	public void setAnkSechiShikucd(String ankSechiShikucd) {
		this.ankSechiShikucd = ankSechiShikucd;
	}
	/**
	 * @return ankSechiZipno
	 */
	public String getAnkSechiZipno() {
		return ankSechiZipno;
	}
	/**
	 * @param ankSechiZipno 設定する ankSechiZipno
	 */
	public void setAnkSechiZipno(String ankSechiZipno) {
		this.ankSechiZipno = ankSechiZipno;
	}
	/**
	 * @return knjSechiJushoKana
	 */
	public String getKnjSechiJushoKana() {
		return knjSechiJushoKana;
	}
	/**
	 * @param knjSechiJushoKana 設定する knjSechiJushoKana
	 */
	public void setKnjSechiJushoKana(String knjSechiJushoKana) {
		this.knjSechiJushoKana = knjSechiJushoKana;
	}
	// ADD BY HUDONG 20100408 FOR ITO END	
	public void setKnjSechiJusho(String knjSechiJusho) {
		this.knjSechiJusho = knjSechiJusho;
	}
	public String getKnjTabuNamN() {
		return knjTabuNamN;
	}
	public void setKnjTabuNamN(String knjTabuNamN) {
		this.knjTabuNamN = knjTabuNamN;
	}
	public String getKnjTanNamN() {
		return knjTanNamN;
	}
	public void setKnjTanNamN(String knjTanNamN) {
		this.knjTanNamN = knjTanNamN;
	}
	public long getNumBknGak() {
		return numBknGak;
	}
	public void setNumBknGak(long numBknGak) {
		this.numBknGak = numBknGak;
	}
	public void setNumBknGak(String numBknGak) {
		this.numBknGak = Long.parseLong(numBknGak);
	}
	public long getNumGetGak() {
		return numGetGak;
	}
	public void setNumGetGak(long numGetGak) {
		this.numGetGak = numGetGak;
	}
	public void setNumGetGak(String numGetGak) {
		this.numGetGak = Long.parseLong(numGetGak);
	}
	public int getNumKikan() {
		return numKikan;
	}
	public void setNumKikan(int numKikan) {
		this.numKikan = numKikan;
	}
	public void setNumKikan(String numKikan) {
		this.numKikan = Integer.parseInt(numKikan);
	}
	public int getNumNensho() {
		return numNensho;
	}
	public void setNumNensho(int numNensho) {
		this.numNensho = numNensho;
	}
	public void setNumNensho(String numNensho) {
		this.numNensho = Integer.parseInt(numNensho);
	}
	public int getNumSeq() {
		return numSeq;
	}
	public void setNumSeq(int numSeq) {
		this.numSeq = numSeq;
	}
	public int getNumShihonKin() {
		return numShihonKin;
	}
	public void setNumShihonKin(int numShihonKin) {
		this.numShihonKin = numShihonKin;
	}
	public void setNumShihonKin(String numShihonKin) {
		this.numShihonKin = Integer.parseInt(numShihonKin);
	}
	public long getNumSoGak() {
		return numSoGak;
	}
	public void setNumSoGak(long numSoGak) {
		this.numSoGak = numSoGak;
	}
	public void setNumSoGak(String numSoGak) {
		this.numSoGak = Long.parseLong(numSoGak);
	}
	public int getNumSu1() {
		return numSu1;
	}
	public void setNumSu1(int numSu1) {
		this.numSu1 = numSu1;
	}
	public void setNumSu1(String numSu1) {
		this.numSu1 = Integer.parseInt(numSu1);
	}
	public int getNumSu2() {
		return numSu2;
	}
	public void setNumSu2(int numSu2) {
		this.numSu2 = numSu2;
	}
	public void setNumSu2(String numSu2) {
		this.numSu2 = Integer.parseInt(numSu2);
	}
	public int getNumSu3() {
		return numSu3;
	}
	public void setNumSu3(int numSu3) {
		this.numSu3 = numSu3;
	}
	public void setNumSu3(String numSu3) {
		this.numSu3 = Integer.parseInt(numSu3);
	}
	public String getKnjKeiJushoNKaNa() {
		return knjKeiJushoNKaNa;
	}
	public void setKnjKeiJushoNKaNa(String knjKeiJushoNKaNa) {
		this.knjKeiJushoNKaNa = knjKeiJushoNKaNa;
	}
	public String getAnkSerino() {
		return ankSerino;
	}
	public void setAnkSerino(String ankSerino) {
		this.ankSerino = ankSerino;
	}
	/**
	 * @return the ankUkehou
	 */
	public String getAnkUkehou() {
		return ankUkehou;
	}
	/**
	 * @param ankUkehou the ankUkehou to set
	 */
	public void setAnkUkehou(String ankUkehou) {
		this.ankUkehou = ankUkehou;
	}
	/**
	 * @return the knjMoucmt
	 */
	public String getKnjMoucmt() {
		return knjMoucmt;
	}
	/**
	 * @param knjMoucmt the knjMoucmt to set
	 */
	public void setKnjMoucmt(String knjMoucmt) {
		this.knjMoucmt = knjMoucmt;
	}
	/**
	 * @return the knjNyuSiMeiName
	 */
	public String getKnjNyuSiMeiName() {
		return knjNyuSiMeiName;
	}
	/**
	 * @return the ankNyuSiMeiCd
	 */
	public String getAnkNyuSiMeiCd() {
		return ankNyuSiMeiCd;
	}
	/**
	 * @param ankNyuSiMeiCd the ankNyuSiMeiCd to set
	 */
	public void setAnkNyuSiMeiCd(String ankNyuSiMeiCd) {
		this.ankNyuSiMeiCd = ankNyuSiMeiCd;
	}
	/**
	 * @return the knjNyuSiMeiName
	 */
	public String getNyuSiMeiName() {
		return knjNyuSiMeiName;
	}

	/**
	 * @param knjNyuSiMeiName the knjNyuSiMeiName to set
	 */
	public void setKnjNyuSiMeiName(String knjNyuSiMeiName) {
		this.knjNyuSiMeiName = knjNyuSiMeiName;
	}

	/**
	 * @return the ankNyuSieiCd
	 */
	public String getAnkNyuSieiCd() {
		return ankNyuSieiCd;
	}

	/**
	 * @param ankNyuSieiCd the ankNyuSieiCd to set
	 */
	public void setAnkNyuSieiCd(String ankNyuSieiCd) {
		this.ankNyuSieiCd = ankNyuSieiCd;
	}

	/**
	 * @return the knjNyuSieiName
	 */
	public String getKnjNyuSieiName() {
		return knjNyuSieiName;
	}

	/**
	 * @param knjNyuSieiName the knjNyuSieiName to set
	 */
	public void setKnjNyuSieiName(String knjNyuSieiName) {
		this.knjNyuSieiName = knjNyuSieiName;
	}
	
	// ADD BY HUDONG 20100408 FOR ITO START
	/**
	 * @return ankShikucd
	 */
	public String getAnkShikucd() {
		return ankShikucd;
	}
	/**
	 * @param ankShikucd 設定する ankShikucd
	 */
	public void setAnkShikucd(String ankShikucd) {
		this.ankShikucd = ankShikucd;
	}
	// ADD BY HUDONG 20100408 FOR ITO END	
	/**
	 * @return knjStrNamN
	 */
	public String getKnjStrNamN() {
		return knjStrNamN;
	}
	/**
	 * @param knjStrNamN 設定する knjStrNamN
	 */
	public void setKnjStrNamN(String knjStrNamN) {
		this.knjStrNamN = knjStrNamN;
	}
	
	/**
	 * @return knjEigyoUserName
	 */
	public String getKnjEigyoUserName() {
		return knjEigyoUserName;
	}
	
	/**
	 * @param knjEigyoUserName 設定する knjEigyoUserName
	 */
	public void setKnjEigyoUserName(String knjEigyoUserName) {
		this.knjEigyoUserName = knjEigyoUserName;
	}
	
	//ADD BY HUDONG 20120704 FOR TDB引用 START
	/**
	 * @return ankKeiTelNoForTDB
	 */
	public String getAnkKeiTelNoForTDB() {
		return ankKeiTelNoForTDB;
	}
	
	/**
	 * @param ankKeiTelNoForTDB 設定する ankKeiTelNoForTDB
	 */
	public void setAnkKeiTelNoForTDB(String ankKeiTelNoForTDB) {
		this.ankKeiTelNoForTDB = ankKeiTelNoForTDB;
	}
	
	/**
	 * @return ankwebmouniu
	 */
	public String getAnkwebmouniu() {
		return ankwebmouniu;
	}
	
	/**
	 * @param ankwebmouniu 設定する ankwebmouniu
	 */
	public void setAnkwebmouniu(String ankwebmouniu) {
		this.ankwebmouniu = ankwebmouniu;
	}
	
	/**
	 * @return tdbcd
	 */
	public String getTdbcd() {
		return tdbcd;
	}
	
	/**
	 * @param tdbcd 設定する tdbcd
	 */
	public void setTdbcd(String tdbcd) {
		this.tdbcd = tdbcd;
	}
	//ADD BY HUDONG 20120704 FOR TDB引用 END
	//ADD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 START
	public String getKnjeigyouserCd() {
		return knjeigyouserCd;
	}
	public void setKnjeigyouserCd(String knjeigyouserCd) {
		this.knjeigyouserCd = knjeigyouserCd;
	}
	//ADD BY CuiShunlin 20120911 FOR WEB申込＋メール送信 END
	public String getSsoId() {
		return ssoId;
	}
	public void setSsoId(String ssoId) {
		this.ssoId = ssoId;
	}
	public String getAnkAutoFaxFlg() {
		return ankAutoFaxFlg;
	}
	public void setAnkAutoFaxFlg(String ankAutoFaxFlg) {
		this.ankAutoFaxFlg = ankAutoFaxFlg;
	}
	
	//ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) START
	public String getAnkHinban() {
		return ankHinban;
	}
	public void setAnkHinban(String ankHinban) {
		this.ankHinban = ankHinban;
	}
	public String getAnkKata() {
		return ankKata;
	}
	public void setAnkKata(String ankKata) {
		this.ankKata = ankKata;
	}
	public int getAnkNum() {
		return ankNum;
	}
	public void setAnkNum(int ankNum) {
		this.ankNum = ankNum;
	}
	public String getAnkSeiZaoNum() {
		return ankSeiZaoNum;
	}
	public void setAnkSeiZaoNum(String ankSeiZaoNum) {
		this.ankSeiZaoNum = ankSeiZaoNum;
	}
	public String getKnjHinNam() {
		return knjHinNam;
	}
	public void setKnjHinNam(String knjHinNam) {
		this.knjHinNam = knjHinNam;
	}
	public String getKnjMekaNm() {
		return knjMekaNm;
	}
	public void setKnjMekaNm(String knjMekaNm) {
		this.knjMekaNm = knjMekaNm;
	}
	public int getNumSu() {
		return numSu;
	}
	public void setNumSu(int numSu) {
		this.numSu = numSu;
	}
	public String getAnkCreatorCd() {
		return ankCreatorCd;
	}
	public void setAnkCreatorCd(String ankCreatorCd) {
		this.ankCreatorCd = ankCreatorCd;
	}
	//ADD BY LIQIANG 20131116 FOR 審査結果一覧（既存申込改修) END
	
	//ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START
	/**
	 * @return bukkenList
	 */
	public List getBukkenList() {
		return bukkenList;
	}
	/**
	 * @param bukkenList 設定する bukkenList
	 */
	public void setBukkenList(List bukkenList) {
		this.bukkenList = bukkenList;
	}
	//ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します END
}