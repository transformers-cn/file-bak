//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.AutoArrayList;
import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: A027VO01.java (ＷＥＢ申込(企業情報入力)VO)
*　　　　 
* Created: 2008/7/11
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:41:22 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/11		TengXiaoJun		新規作成
*	2.0		2010/04/08		HUDONG			ITO対応（WEB申込－企業情報入力）
*	3.0		2010/04/27		HUDONG			ITO対応（WEB申込－物件情報入力）
*	4.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	5.0		2010/06/15		HUDONG			ITO対応（WEBサービス－実装UNT002）
*	6.0		2012/06/22		HUDONG			TDB引用
*	7.0		2012/08/31		LIYUN			GEA_SECOND改善
*   8.0     2013/11/18      LIQIANG         審査結果一覧（既存申込改修)
*   9.0     2014/03/14      SUNJIAYANG      GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*   10.0	2014/05/29		SunJiaYang		GEA3_SECOND No.27:申込コメント・納品予定日を追加します
*   10.1	2016/12/23		DONGZHENGANG	SECOND_法人情報検索機能追加：項目「町名」を追加します
**/
public class A027VO01 implements Serializable {
	
	//Acosのエラー flag  正常：０、異常：１
	private String acosErrFlag = "0";
	
	//エラー flag  0/1 true/エラー
	private String errFlag = "0";
	
	private String addrErrMsg = "";	
	private String addrErrChar = "";
	//-----【WEB申込 企業情報入力】--begin---------
	/**住所が探し出せません*/
	private String isAlertNoFind = "0";	
	/**ウィンドウを弾くかどうか*/
	private String isPopWIn = "0";	
	/** 顧客番号. */
	private String kokno = "";
	/** 既契約引用フラグ. */
	private String citationFlg;
	/** 既契約引用フラグ. */
	private boolean _citationFlg;
	
	/**企業情報（お客様情報）*/
	/**取引種類を選択 の名称 */
	private String typeSelectName = "";
	/**取引種類を選択  1/2 リース/ビジネスローン */
	private String typeSelect = "1";
	/**申込形態を選択  の名称 */
	private String stateSelectName = "";
	/**申込形態を選択 申込形態　未選択. */
	private String stateSelect = "0";
	
	// ADD BY Shanyi FOR AMLプロセス 20170303 START
	/** 法人引用検索の電話番号1 */
	private String denwa1Search = "";
	/** 法人引用検索の電話番号2 */
	private String denwa2Search = "";
	/** 法人引用検索の電話番号3 */
	private String denwa3Search = "";
	/** 法人引用検索の法人名 */
	private String hojinNameSearch = "";
	// ADD BY Shanyi FOR AMLプロセス 20170303 END
	
	// ADD BY HUDONG 20120622 FOR TDB引用 START
	/**入力方法を選択 入力方法　未選択. */
	private String ankwebmouniu = "0";
	/**入力方法を選択 の名称 */
	private String ankwebmouniuName = "";
	/**既契約引用の法人*/
	private String hojin = "";
	/**既契約引用の法人Hidden*/
	private String hojinHidden = "";
	/**既契約引用の電話番号1*/
	private String denwa1 = "";
	/**既契約引用の電話番号2*/
	private String denwa2 = "";
	/**既契約引用の電話番号3*/
	private String denwa3 = "";
	/**帝国の法人名*/
	private String hojinName = "";
	/**帝国の企業コード*/
	private String tdbcd = "";
	/**帝国の企業コードHidden*/
	private String tdbcdHidden = "";
	/**TDB引用_代表電話番号*/
	private String ankKeiTelNoForTDB = "";
	/**法人呼称Hidden */
	private String hiKoKbnHidden = "0";
	/**呼称（前・後）Hidden */
	private String hoKoZgKbnHidden = "";
	/**TDB引用の結果が存在フラグ */
	private boolean tdbAvailable = false;
	/**TDB引用の所在地（以下名漢字 */
	private String syoZaiTiiSitaNa = "";
	// ADD BY HUDONG 20120622 FOR TDB引用 END
	
	/**既契約を利用  (0/1  不可/可)*/
	private String canPress = "0";
	/**法人呼称 */
	private String hiKoKbn = "0";
	/**呼称（前・後）*/
	private String hoKoZgKbn = "1";
	/**法人名（会社名）（表示用）*/
	private String keiNamDisp = "";
	/**法人名（会社名）*/
	private String keiNam_N = "";
	/**法人名（フリガナ）*/
	private String keiNam = "";
	/**代表電話番号*/
	private String keiTelNo = "";
	private String keiTelNo1 = "";	 
	private String keiTelNo2 = "";	
	private String keiTelNo3 = "";	
	/**取引先電話番号*/
	private String torihikisakiTelNo = "";
	/**郵便番号 */
	private String zipNo = "";
	private String zipNo1 = "";
	private String zipNo2 = "";
	// ADD BY HUDONG 20100408 FOR ITO START
	/**市区コード*/
	private String shikucd = "";
	/**住所検索結果*/
	private List addrList = null;
	/**漢字（一段目）複数*/
	private String knjAddr1 = "";
	/**漢字（二段目）複数*/
	private String knjAddr2 = "";
	/**カナ（一段目）複数*/
	private String ankAddr1 = "";
	/**カナ（二段目）複数*/
	private String ankAddr2 = "";
	/**市区コード複数*/	
	private String ankShikucd = "";
	/**住所情報件数*/
	private String findNum = "";
	/**住所選択オプション*/	
	private String selectedaddr = "";
	// ADD BY HUDONG 20100408 FOR ITO END	
	/**住所*/
	private String keiJuSho_N = "";
	private String keiJuSho_N1 = "";
	private String keiJuSho_N2 = "";
	private String keiJuSho_N3 = "";
	/**住所(フリカナ)*/
	private String keiJuSho = "";
	private String keiJuSho1 = "";
	private String keiJuSho2 = "";
	private String keiJuSho3 = "";
	/**設立年月*/
	private String setSuDateDisp = "";
	private String setSuDate = "";
	private String setSuYmd = "";
	private String setSuYmd_Year = "";
	private String setSuYmd_Month = "";
	/**資本金（表示用）*/
	private String shiHonKinDisp = "";
	/**資本金*/
	private String shiHonKin = "";
	/**年商（表示用）*/
	private String nenShoDisp = "";
	/**年商*/
	private String nenSho = "";
	/**代表者（漢字）*/
	private String daiNam_N = "";
	private String daiNam_N1 = "";
	private String daiNam_N2 = "";
	/**代表者（フリガナ）*/
	private String daiNam = "";
	private String daiNam1 = "";
	private String daiNam2 = "";
	/**客様のご担当者情報を入力*/
	/**ご担当者部署名*/
	private String strTanCd = "";
	/**ご担当者名*/
	private String steTanNm = "";
	//-----【WEB申込 企業情報入力】--end---------	
	
	//-----ＷＥＢ申込(物件情報・条件入力)--begin-------
	/** 商品区分リスト. */
	private List hinKbn;	//FindBug 対応　chenxf 2009/09/15
	/** 商品名リスト. */
	private List hinNam;	//FindBug 対応　chenxf 2009/09/15
	/** 商品名表示切り替えScript用. 名称リスト */
	private String menuItem = "";
	/** 商品名表示切り替えScript用. 値リスト */
	private String menuValue = "";
	/** 商品名表示切り替えScript用. 数リスト */
	private String menuCount = "";
	/** 商品名入力切り替えScript用. 区分リスト */
	private String menuKbn = "";
	//商品名選択1option
	private String hinNemOption1 = "";
	//商品名選択2option
	private String hinNemOption2 = "";
	//商品名選択3option
	private String hinNemOption3 = "";
	/**品番1 */
	private String hinBan1 = "";
	/**品番1 */
	private String hinBan2 = "";
	/**品番1 */
	private String hinBan3 = "";

	/** 商品区分名1.<br>「物件情報」 */
	private String kbnNam1 = "";
	/** 商品区分名2.<br>「物件情報」 */
	private String kbnNam2 = "";
	/** 商品区分名3.<br>「物件情報」 */
	private String kbnNam3 = "";
	
	/** 商品名1.<br>「物件情報」 */
	private String hinNam1 = "";
	/** 商品名2.<br>「物件情報」 */
	private String hinNam2 = "";
	/** 商品名3.<br>「物件情報」 */
	private String hinNam3 = "";
	/** 総額. （表示用）*/
	private String soGakDisp = "";
	/** 総額.<br>符号付、Ｂローン時999,999,999以下　「物件情報」 */
	private String soGak = "";
	
	/**/
	//物件１ 
	/**商品区分*/
	private String hinKbn1 = "";
	/**商品名1（選択）*/
	private String hinNam1Cmb = "";
	/**商品名1*/
	private String hinNam1Inp = "";
	/**型式1*/
	private String kata1 = "";
	/**数量1（表示用）*/
	private String su1Disp = "";
	/**数量1*/
	private String su1 = "";
	
	//物件2 
	/**商品区分*/
	private String hinKbn2 = "";
	/**商品名2（選択）*/
	private String hinNam2Cmb = "";
	/**商品名2*/
	private String hinNam2Inp = "";
	/**型式2*/
	private String kata2 = "";
	/**数量2（表示用）*/
	private String su2Disp = "";
	/**数量2*/
	private String su2 = "";
	
	//物件3
	/**商品区分3*/
	private String hinKbn3 = "";
	/**商品名3（選択）*/
	private String hinNam3Cmb = "";
	/**商品名3*/
	private String hinNam3Inp = "";
	/**型式3*/
	private String kata3 = "";
	/**数量3（表示用）*/
	private String su3Disp = "";
	/**数量3*/
	private String su3 = "";
	
	/**設置先区分(設置場所)（表示用）*/
	private String sechiKbnDisp = "";
	/**設置先区分 (設置場所)*/
	private String sechiKbn = SystemConstant.STRMSG_SECHIJUSHO_SAME;
	
	// ADD BY HUDONG 20100427 FOR ITO START
	/**設置先郵便番号*/
	private String sechizipNo = "";
	private String sechizipNo1 = "";
	private String sechizipNo2 = "";
	
	/**設置先市区コード*/
	private String sechishikucd = "";
	
	/**設置先住所*/
	private String sechiJuSho_N = "";
	private String sechiJuSho_N1 = "";
	private String sechiJuSho_N2 = "";
	private String sechiJuSho_N3 = "";
	
	/**設置先住所(フリカナ)*/
	private String sechiJuSho = "";
	private String sechiJuSho1 = "";
	private String sechiJuSho2 = "";
	private String sechiJuSho3 = "";

	/**住所検索の呼出元フラグ*/
	private String selJuShoFlg = "";
	
	/**(設置場所)（住所漢字表示用）*/
	private String sechiJuShoNDisp = "";
	/**(設置場所)（住所ｶﾅ表示用）*/
	private String sechiJuShoDisp = "";	
	// ADD BY HUDONG 20100427 FOR ITO END
	
	//「リース」を選択した場合
	/** ビジネスローン 支払回数（表示用）*/
	private String loanKikanDisp = "";
	/**リース期間（表示用）*/
	private String leaseKikanDisp = "";
	/**リース期間 か 支払回数*/
	private String kiKan = "";
	/**月額リース料（税抜）（表示用）*/
	private String ketTakDisp = "";
	/**月額リース料（税抜）*/
	private String ketTak = "";
	/**画面入力金額*/
	private String inputMoney = "";
	
	/**物件価格合計（税抜）か物件価格合計（税込）（表示用）*/
	private String knTakDisp = "";
	/**物件価格合計（税抜）*/
	private String knTak = "";	
	//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--START
	/**物件価格合計金額選択*/
	private String priceRadio = "";
	/**物件価格合計金額選択radio値*/
	private String priceRadioValue = "";	
	//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--END
	//-----ＷＥＢ申込(物件情報・条件入力)--end---------
	
	//--------sco begin-----------------
	/** ＷＥＢ申込番号. */
	private String webMouNo = "";
	/** ＷＥＢ申込日付.（表示用）<br>yyyymmdd */
	private String webMouYmdDisp = "";
	/** ＷＥＢ申込日付.<br>yyyymmdd */
	private String webMouYmd = "";
	/** ＷＥＢ申込時刻.（表示用）<br>hhmmssss(秒はミリ秒まで) */
	private String webMouHmsDisp = "";
	/** ＷＥＢ申込時刻.<br>hhmmssss(秒はミリ秒まで) */
	private String webMouHms = "";
	/** 会社名. */
	private String kaishaNamN = "";
	/** 営業部名（漢字）. */
	private String eigyobNamN = "";
	/** 営業部電話番号. */
	private String eigyobTel = "";
	/** 営業部ＦＡＸ番号. */
	private String eigyobFax = "";
	/** ＦＡＸ連絡区分. */
	private String faxRenKbn = "";
	/** 営業担当者名.<br>ｽﾄｱMの売担→担当者Mの氏名ｺｰﾄﾞ　→社員Mの氏名 */
	private String eigyoTanNamN = "";
	/** 営業担当者メールアドレス.<br>ｽﾄｱMの売担→担当者Mの氏名ｺｰﾄﾞ　→社員M補助Fのﾒｰﾙｱﾄﾞﾚｽ */
	private String eigyoTanMailA = "";
	/** 取引先ｺｰﾄﾞ */
	private String acc_cd = "";
	
	/** 検索結果の郵便番号1 */
	private String resultZipNo1 = "";
	
	/** 検索結果の郵便番号2 */
	private String resultZipNo2 = "";
//	商品名選択1option
	private String minkiKan = "";
	//商品名選択2option
	private String minkiKan1 = "";
	//商品名選択3option
	private String minkiKan2 = "";
//	商品名選択1option
	private String minkiKan3 = "";
	//商品名選択2option
	private String maxkiKan = "";
	//商品名選択3option
	private String maxkiKan1 = "";
//	商品名選択1option
	private String maxkiKan2 = "";
	//商品名選択2option
	private String maxkiKan3 = "";

//	商品名選択1option
	private String ankCode01 = "";
	//商品名選択2option
	private String ankCode02 = "";
	//商品名選択3option
	private String ankCode03 = "";
	
//	商品名選択1option
	private int numDurableYears1 = 0;
	//商品名選択2option
	private int numDurableYears2 = 0;
	//商品名選択3option
	private int numDurableYears3 = 0;
	//ＦＡＸ連絡区分flg
	private String ankFaxRenkbnflg = "";
	//AutoFax有無区分
	private String ankAutoFaxFlg = "";
	
	private String alertTDBmsg = "";
	
	//	ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--START
	/** 本社コード */
	private String sumCd = "";
	
	/** ITO取引先コード */
	private String applicantNo = "";
	
	/** 外部申込担当者コード */
	private String gaibutantouCd = "";
	//	ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--END
	
	/**受付方法*/
	private String ankUkehou = "";
	
	private String ssoID;
	
	// ADD BY SUNJIAYANG FOR 支払回数のpropertyを変更 2013/12/19
	private String shiwarayi;
	
	//--------sco end-------------------
	
	// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START
	/** 作成者ID */
	private String ankCreatorCd;
	// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) END
	
	//ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START
	/* (1-999)物件 */
	private List bukkenList = new AutoArrayList(A027VO03.class);
	
	private String makerNm = "";
	
	private String manufacturingNo = "";
	//ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します END
	
	//ADD BY SUNJIAYANG 2014/05/29 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
	/* 納品予定日 */
	private String nouDt = "";
	
	/* コメント */
	private String busCmt = "";
	
	/* 業種 */
	private String industry;
	
	/* customer tdb cd*/
	private String employmentTdbCd;

	/* 請求先部課名　漢字 */
	private String billingDeptName;
	
	//ADD BY DONGZHENGANG FOR AMLプロセス 20161226 START
	/*　町名　 */
	private String cyoumei;
	
	public String getCyoumei() {
		return cyoumei;
	}
	public void setCyoumei(String cyoumei) {
		this.cyoumei = cyoumei;
	}
	
	/*　法人番号　 */
	private String corporateNumber;
	
	public String getCorporateNumber() {
		return corporateNumber;
	}
	public void setCorporateNumber(String corporateNumber) {
		this.corporateNumber = corporateNumber;
	}
	
	/*　ダンズナンバー　 */
	private String dunsNo;
	
	public String getDunsNo() {
		return dunsNo;
	}
	public void setDunsNo(String dunsNo) {
		this.dunsNo = dunsNo;
	}
	
	/*　法人呼称(hidden)　 */
	private String hiKoKbnHiddenS;
	
	public String getHiKoKbnHiddenS() {
		return hiKoKbnHiddenS;
	}
	public void setHiKoKbnHiddenS(String hiKoKbnHiddenS) {
		this.hiKoKbnHiddenS = hiKoKbnHiddenS;
	}
	
	/** TRS検索引用時、tel手入力Flg */
	private String isInputTelFromTSRSearch;
	
	public String getIsInputTelFromTSRSearch() {
		return isInputTelFromTSRSearch;
	}
	public void setIsInputTelFromTSRSearch(String isInputTelFromTSRSearch) {
		this.isInputTelFromTSRSearch = isInputTelFromTSRSearch;
	}
	//ADD BY DONGZHENGANG FOR AMLプロセス 20161226 END
	
	public String getBillingDeptName() {
		return billingDeptName;
	}
	public void setBillingDeptName(String billingDeptName) {
		this.billingDeptName = billingDeptName;
	}
	public String getEmploymentTdbCd() {
		return employmentTdbCd;
	}
	public void setEmploymentTdbCd(String employmentTdbCd) {
		this.employmentTdbCd = employmentTdbCd;
	}
	/**
	 * @return industry
	 */
	public String getIndustry() {
		return industry;
	}
	/**
	 * @param industry 設定する industry
	 */
	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public String getTorihikisakiTelNo() {
		return torihikisakiTelNo;
	}
	public void setTorihikisakiTelNo(String torihikisakiTelNo) {
		this.torihikisakiTelNo = torihikisakiTelNo;
	}
	/**
	 * @return busCmt
	 */
	public String getBusCmt() {
		return busCmt;
	}

	/**
	 * @param busCmt 設定する busCmt
	 */
	public void setBusCmt(String busCmt) {
		this.busCmt = busCmt;
	}

	/**
	 * @return nouDt
	 */
	public String getNouDt() {
		return nouDt;
	}

	/**
	 * @param nouDt 設定する nouDt
	 */
	public void setNouDt(String nouDt) {
		this.nouDt = nouDt;
	}
	//ADD BY SUNJIAYANG 2014/05/29 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
	
	public String getKnTakDisp() {
		return knTakDisp;
	}

	public void setKnTakDisp(String knTakDisp) {
		this.knTakDisp = knTakDisp;
	}

	public String getCanPress() {
		return canPress;
	}

	public void setCanPress(String canPress) {
		this.canPress = canPress;
	}

	public String getDaiNam_N1() {
		return daiNam_N1;
	}

	public void setDaiNam_N1(String daiNam_N1) {
		this.daiNam_N1 = daiNam_N1;
	}

	public String getDaiNam_N2() {
		return daiNam_N2;
	}

	public void setDaiNam_N2(String daiNam_N2) {
		this.daiNam_N2 = daiNam_N2;
	}

	public String getDaiNam1() {
		return daiNam1;
	}

	public void setDaiNam1(String daiNam1) {
		this.daiNam1 = daiNam1;
	}

	public String getDaiNam2() {
		return daiNam2;
	}

	public void setDaiNam2(String daiNam2) {
		this.daiNam2 = daiNam2;
	}	

	public String getHiKoKbn() {
		return hiKoKbn;
	}

	public void setHiKoKbn(String hiKoKbn) {
		this.hiKoKbn = hiKoKbn;
	}

	public String getHoKoZgKbn() {
		return hoKoZgKbn;
	}

	public void setHoKoZgKbn(String hoKoZgKbn) {
		this.hoKoZgKbn = hoKoZgKbn;
	}

	public String getIsAlertNoFind() {
		return isAlertNoFind;
	}

	public void setIsAlertNoFind(String isAlertNoFind) {
		this.isAlertNoFind = isAlertNoFind;
	}

	public String getIsPopWIn() {
		return isPopWIn;
	}

	public void setIsPopWIn(String isPopWIn) {
		this.isPopWIn = isPopWIn;
	}

	public String getKeiJuSho_N1() {
		return keiJuSho_N1;
	}

	public void setKeiJuSho_N1(String keiJuSho_N1) {
		this.keiJuSho_N1 = keiJuSho_N1;
	}

	public String getKeiJuSho_N2() {
		return keiJuSho_N2;
	}

	public void setKeiJuSho_N2(String keiJuSho_N2) {
		this.keiJuSho_N2 = keiJuSho_N2;
	}

	public String getKeiJuSho_N3() {
		return keiJuSho_N3;
	}

	public void setKeiJuSho_N3(String keiJuSho_N3) {
		this.keiJuSho_N3 = keiJuSho_N3;
	}

	public String getKeiJuSho1() {
		return keiJuSho1;
	}

	public void setKeiJuSho1(String keiJuSho1) {
		this.keiJuSho1 = keiJuSho1;
	}

	public String getKeiJuSho2() {
		return keiJuSho2;
	}

	public void setKeiJuSho2(String keiJuSho2) {
		this.keiJuSho2 = keiJuSho2;
	}

	public String getKeiJuSho3() {
		return keiJuSho3;
	}

	public void setKeiJuSho3(String keiJuSho3) {
		this.keiJuSho3 = keiJuSho3;
	}

	public String getKeiNam() {
		return keiNam;
	}

	public void setKeiNam(String keiNam) {
		this.keiNam = keiNam;
	}

	public String getKeiNam_N() {
		return keiNam_N;
	}

	public void setKeiNam_N(String keiNam_N) {
		this.keiNam_N = keiNam_N;
	}

	public String getKeiTelNo1() {
		return keiTelNo1;
	}

	public void setKeiTelNo1(String keiTelNo1) {
		this.keiTelNo1 = keiTelNo1;
	}

	public String getKeiTelNo2() {
		return keiTelNo2;
	}

	public void setKeiTelNo2(String keiTelNo2) {
		this.keiTelNo2 = keiTelNo2;
	}

	public String getKeiTelNo3() {
		return keiTelNo3;
	}

	public void setKeiTelNo3(String keiTelNo3) {
		this.keiTelNo3 = keiTelNo3;
	}

	public String getNenSho() {
		return nenSho;
	}

	public void setNenSho(String nenSho) {
		this.nenSho = nenSho;				
	}

	public String getSetSuYmd() {
		return setSuYmd;
	}

	public void setSetSuYmd(String setSuYmd) {
		this.setSuYmd = setSuYmd;
	}

	public String getSetSuYmd_Month() {
		return setSuYmd_Month;
	}

	public void setSetSuYmd_Month(String setSuYmd_Month) {
		this.setSuYmd_Month = setSuYmd_Month;
	}

	public String getSetSuYmd_Year() {
		return setSuYmd_Year;
	}

	public void setSetSuYmd_Year(String setSuYmd_Year) {
		this.setSuYmd_Year = setSuYmd_Year;
	}

	public String getShiHonKin() {
		return shiHonKin;
	}

	public void setShiHonKin(String shiHonKin) {
		this.shiHonKin = shiHonKin;				
	}

	public String getStateSelect() {
		return stateSelect;
	}

	public void setStateSelect(String stateSelect) {
		this.stateSelect = stateSelect;
	}

	public String getSteTanNm() {
		return steTanNm;
	}

	public void setSteTanNm(String steTanNm) {
		this.steTanNm = steTanNm;
	}

	public String getStrTanCd() {
		return strTanCd;
	}

	public void setStrTanCd(String strTanCd) {
		this.strTanCd = strTanCd;
	}

	public String getTypeSelect() {
		return typeSelect;
	}

	public void setTypeSelect(String typeSelect) {
		this.typeSelect = typeSelect;
	}
	
	public String getTypeSelectName() {
		return this.typeSelectName;
	}

	public String getZipNo1() {
		return zipNo1;
	}

	public void setZipNo1(String zipNo1) {
		this.zipNo1 = zipNo1;
	}

	public String getZipNo2() {
		return zipNo2;
	}

	public void setZipNo2(String zipNo2) {
		this.zipNo2 = zipNo2;
	}

	public String getKeiJuSho() {
		return keiJuSho;
	}

	public void setKeiJuSho(String keiJuSho) {
		this.keiJuSho = keiJuSho;
	}

	public String getKeiJuSho_N() {
		return keiJuSho_N;
	}

	public void setKeiJuSho_N(String keiJuSho_N) {
		this.keiJuSho_N = keiJuSho_N;
	}

	public String getDaiNam_N() {
		return daiNam_N;
	}

	public void setDaiNam_N(String daiNam_N) {
		this.daiNam_N = daiNam_N;
	}

	public String getHinKbn1() {
		return hinKbn1;
	}

	public void setHinKbn1(String hinKbn1) {
		this.hinKbn1 = hinKbn1;
	}

	public String getHinKbn2() {
		return hinKbn2;
	}

	public void setHinKbn2(String hinKbn2) {
		this.hinKbn2 = hinKbn2;
	}

	public String getHinKbn3() {
		return hinKbn3;
	}

	public void setHinKbn3(String hinKbn3) {
		this.hinKbn3 = hinKbn3;
	}

	public String getHinNam1Cmb() {
		return hinNam1Cmb;
	}

	public void setHinNam1Cmb(String hinNam1Cmb) {
		this.hinNam1Cmb = hinNam1Cmb;
	}

	public String getHinNam1Inp() {
		return hinNam1Inp;
	}

	public void setHinNam1Inp(String hinNam1Inp) {
		this.hinNam1Inp = hinNam1Inp;
	}

	public String getHinNam2Cmb() {
		return hinNam2Cmb;
	}

	public void setHinNam2Cmb(String hinNam2Cmb) {
		this.hinNam2Cmb = hinNam2Cmb;
	}

	public String getHinNam2Inp() {
		return hinNam2Inp;
	}

	public void setHinNam2Inp(String hinNam2Inp) {
		this.hinNam2Inp = hinNam2Inp;
	}

	public String getHinNam3Cmb() {
		return hinNam3Cmb;
	}

	public void setHinNam3Cmb(String hinNam3Cmb) {
		this.hinNam3Cmb = hinNam3Cmb;
	}

	public String getHinNam3Inp() {
		return hinNam3Inp;
	}

	public void setHinNam3Inp(String hinNam3Inp) {
		this.hinNam3Inp = hinNam3Inp;
	}

	public String getKata1() {
		return kata1;
	}

	public void setKata1(String kata1) {
		this.kata1 = kata1;
	}

	public String getKata2() {
		return kata2;
	}

	public void setKata2(String kata2) {
		this.kata2 = kata2;
	}

	public String getKata3() {
		return kata3;
	}

	public void setKata3(String kata3) {
		this.kata3 = kata3;
	}

	public String getKiKan() {
		return kiKan;
	}

	public void setKiKan(String kiKan) {
		this.kiKan = kiKan;
	}


	public String getSechiKbn() {
		return sechiKbn;
	}

	public void setSechiKbn(String sechiKbn) {
		this.sechiKbn = sechiKbn;
	}

	public String getSoGak() {
		return soGak;
	}

	public void setSoGak(long soGak) {		
		this.soGak = String.valueOf(soGak);
	}

	public String getSu1() {
		return su1;
	}

	public void setSu1(String su1) {
		this.su1 = su1;		
	}

	public String getSu2() {
		return su2;
	}

	public void setSu2(String su2) {
		this.su2 = su2;
	}

	public String getSu3() {
		return su3;
	}

	public void setSu3(String su3) {
		this.su3 = su3;
	}

	public String getKetTak() {
		return ketTak;
	}

	public void setKetTak(String ketTak) {
		this.ketTak = ketTak;
	}

	public String getKnTak() {
		return knTak;
	}

	public void setKnTak(String knTak) {
		this.knTak = knTak;
	}
	
	//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--START
	public String getPriceRadio() {
		return priceRadio;
	}

	public void setPriceRadio(String priceRadio) {
		this.priceRadio = priceRadio;
	}
	
	public String getPriceRadioValue() {
		return priceRadioValue;
	}

	public void setPriceRadioValue(String priceRadioValue) {
		this.priceRadioValue = priceRadioValue;
	}
	//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--END
	
	public String getMenuCount() {
		return menuCount;
	}

	public void setMenuCount(String menuCount) {
		this.menuCount = menuCount;
	}		

	public List getHinKbn() {
		return hinKbn;
	}

	public void setHinKbn(List hinKbn) {
		this.hinKbn = hinKbn;
	}

	public List getHinNam() {
		return hinNam;
	}

	public void setHinNam(List hinNam) {
		this.hinNam = hinNam;
	}

	public String getMenuItem() {
		return menuItem;
	}

	public void setMenuItem(String menuItem) {
		this.menuItem = menuItem;
	}

	public String getMenuKbn() {
		return menuKbn;
	}

	public void setMenuKbn(String menuKbn) {
		this.menuKbn = menuKbn;
	}

	public String getMenuValue() {
		return menuValue;
	}

	public void setMenuValue(String menuValue) {
		this.menuValue = menuValue;
	}		

	public String getHinNemOption1() {
		return hinNemOption1;
	}

	public void setHinNemOption1(String hinNemOption1) {
		this.hinNemOption1 = hinNemOption1;
	}

	public String getHinNemOption2() {
		return hinNemOption2;
	}

	public void setHinNemOption2(String hinNemOption2) {
		this.hinNemOption2 = hinNemOption2;
	}

	public String getHinNemOption3() {
		return hinNemOption3;
	}

	public void setHinNemOption3(String hinNemOption3) {
		this.hinNemOption3 = hinNemOption3;
	}

	public String getStateSelectName() {
		return stateSelectName;
	}

	public void setStateSelectName(String stateSelectName) {
		this.stateSelectName = stateSelectName;
	}

	public String getKeiTelNo() {
		return keiTelNo;
	}

	public void setKeiTelNo(String keiTelNo) {
		this.keiTelNo = keiTelNo;
	}
	
	// MOD BY HUDONG 20100408 FOR ITO START	
	/**
	 * 住所を変えます
	 * @param addr
	 */
	public void convertAddr(A027VO02 addrBean) {
		if (addrBean != null) {
			// 物件情報登録画面で住所検索を呼び出す
			if ("A028".equals(this.getSelJuShoFlg())) {
				
				// 都道府県漢字地名 + 市区郡町村漢字地名を漢字一段目にセット
				this.sechiJuSho_N1 = StringUtil.trimAll(addrBean.getKnjTdkanji())
						+ StringUtil.trimAll(addrBean.getKnjSkkanji());
				// 町域漢字地名を漢字二段目にセット
				this.sechiJuSho_N2 = StringUtil.trimAll(addrBean.getKnjMckanji());
				// 漢字三段目をｸﾘｱ
				this.sechiJuSho_N3 = "";

				// 都道府県カナ地名 + 市区郡町村カナ地名をカナ一段目にセット
				this.sechiJuSho1 = StringUtil.trimAll(addrBean.getAnkTdkana()) + " "
						+ StringUtil.trimAll(addrBean.getAnkSkkana());
				// 町域カナ地名をカナ二段目にセット
				this.sechiJuSho2 = StringUtil.trimAll(addrBean.getAnkMckana());
				// ｶﾅ三段目をｸﾘｱ
				this.sechiJuSho3 = "";
				
				// 市区ｺｰﾄﾞ
				this.sechishikucd = StringUtil.trimAll(addrBean.getAnkShikucd());				
				
				
			// 企業情報登録画面で住所検索を呼び出す
			} else {
				// 都道府県漢字地名 + 市区郡町村漢字地名を漢字一段目にセット
				this.keiJuSho_N1 = StringUtil.trimAll(addrBean.getKnjTdkanji())
						+ StringUtil.trimAll(addrBean.getKnjSkkanji());
				// 町域漢字地名を漢字二段目にセット
				this.keiJuSho_N2 = StringUtil.trimAll(addrBean.getKnjMckanji());
				// 漢字三段目をｸﾘｱ
				this.keiJuSho_N3 = "";

				// 都道府県カナ地名 + 市区郡町村カナ地名をカナ一段目にセット
				this.keiJuSho1 = StringUtil.trimAll(addrBean.getAnkTdkana()) + " "
						+ StringUtil.trimAll(addrBean.getAnkSkkana());
				// 町域カナ地名をカナ二段目にセット
				this.keiJuSho2 = StringUtil.trimAll(addrBean.getAnkMckana());
				// ｶﾅ三段目をｸﾘｱ
				this.keiJuSho3 = "";
				
				// 市区ｺｰﾄﾞ
				this.shikucd = StringUtil.trimAll(addrBean.getAnkShikucd());				
			}
		}
	}
	// MOD BY HUDONG 20100408 FOR ITO END	

	public void setTypeSelectName(String typeSelectName) {
		this.typeSelectName = typeSelectName;
	}

	public String getZipNo() {
		return zipNo;
	}

	public void setZipNo(String zipNo) {
		this.zipNo = zipNo;
	}

	public String getDaiNam() {
		return daiNam;
	}

	public void setDaiNam(String daiNam) {
		this.daiNam = daiNam;
	}

	public String getSetSuDate() {
		return setSuDate;
	}

	public void setSetSuDate(String setSuDate) {
		this.setSuDate = setSuDate;
	}
	
	public String getShiHonKinDisp() {
		if (StringUtil.isNotBlank(this.shiHonKin)) {
			shiHonKinDisp = StringUtil.trimAll(this.shiHonKin) + SystemConstant.STRTANYI_MANEN;
		} else {
			shiHonKinDisp = "";
		}
		return shiHonKinDisp;
	}

	public void setShiHonKinDisp(String shiHonKinDisp) {
		this.shiHonKinDisp = shiHonKinDisp;
	}

	public String getNenShoDisp() {
		return nenShoDisp;
	}

	public void setNenShoDisp(String nenShoDisp) {
		this.nenShoDisp = nenShoDisp;
	}

	public String getHinBan1() {
		return hinBan1;
	}

	public void setHinBan1(String hinBan1) {
		this.hinBan1 = hinBan1;
	}

	public String getHinBan3() {
		return hinBan3;
	}

	public void setHinBan3(String hinBan3) {
		this.hinBan3 = hinBan3;
	}

	public String getHinBan2() {
		return hinBan2;
	}

	public void setHinBan2(String hinBan2) {
		this.hinBan2 = hinBan2;
	}

	public String getKbnNam1() {
		return kbnNam1;
	}

	public void setKbnNam1(String kbnNam1) {
		this.kbnNam1 = kbnNam1;
	}
	
	public String getKbnNam2() {
		return kbnNam2;
	}

	public void setKbnNam2(String kbnNam2) {
		this.kbnNam2 = kbnNam2;
	}
	
	public String getKbnNam3() {
		return kbnNam3;
	}

	public void setKbnNam3(String kbnNam3) {
		this.kbnNam3 = kbnNam3;
	}
	
	public String getHinNam1() {
		return hinNam1;
	}

	public void setHinNam1(String hinNam1) {
		this.hinNam1 = hinNam1;
	}

	public String getHinNam2() {
		return hinNam2;
	}

	public void setHinNam2(String hinNam2) {
		this.hinNam2 = hinNam2;
	}

	public String getHinNam3() {
		return hinNam3;
	}

	public void setHinNam3(String hinNam3) {
		this.hinNam3 = hinNam3;
	}

	public String getSu1Disp() {
		return su1Disp;
	}

	public void setSu1Disp(String su1Disp) {
		this.su1Disp = su1Disp;
	}

	public String getSu2Disp() {
		return su2Disp;
	}

	public void setSu2Disp(String su2Disp) {
		this.su2Disp = su2Disp;
	}

	public String getSu3Disp() {
		return su3Disp;
	}

	public void setSu3Disp(String su3Disp) {
		this.su3Disp = su3Disp;
	}

	public String getSechiKbnDisp() {
		return sechiKbnDisp;
	}

	public void setSechiKbnDisp(String sechiKbnDisp) {
		this.sechiKbnDisp = sechiKbnDisp;
	}

	public String getLeaseKikanDisp() {
		return leaseKikanDisp;
	}

	public void setLeaseKikanDisp(String leaseKikanDisp) {
		this.leaseKikanDisp = leaseKikanDisp;
	}

	public String getKetTakDisp() {
		return ketTakDisp;
	}

	public void setKetTakDisp(String ketTakDisp) {
		this.ketTakDisp = ketTakDisp;
	}

	public String getSoGakDisp() {
		return soGakDisp;
	}

	public void setSoGakDisp(String soGakDisp) {
		this.soGakDisp = soGakDisp;
	}

	public String getLoanKikanDisp() {
		return loanKikanDisp;
	}

	public void setLoanKikanDisp(String loanKikanDisp) {
		this.loanKikanDisp = loanKikanDisp;
	}

	public String getEigyobFax() {
		return eigyobFax;
	}

	public void setEigyobFax(String eigyobFax) {
		this.eigyobFax = eigyobFax;
	}

	public String getEigyobNamN() {
		return eigyobNamN;
	}

	public void setEigyobNamN(String eigyobNamN) {
		this.eigyobNamN = eigyobNamN;
	}

	public String getEigyobTel() {
		return eigyobTel;
	}

	public void setEigyobTel(String eigyobTel) {
		this.eigyobTel = eigyobTel;
	}

	public String getEigyoTanMailA() {
		return eigyoTanMailA;
	}

	public void setEigyoTanMailA(String eigyoTanMailA) {
		this.eigyoTanMailA = eigyoTanMailA;
	}

	public String getEigyoTanNamN() {
		return eigyoTanNamN;
	}

	public void setEigyoTanNamN(String eigyoTanNamN) {
		this.eigyoTanNamN = eigyoTanNamN;
	}

	public String getFaxRenKbn() {
		return faxRenKbn;
	}

	public void setFaxRenKbn(String faxRenKbn) {
		this.faxRenKbn = faxRenKbn;
	}

	public String getKaishaNamN() {
		return kaishaNamN;
	}

	public void setKaishaNamN(String kaishaNamN) {
		this.kaishaNamN = kaishaNamN;
	}

	public String getWebMouHms() {
		return webMouHms;
	}

	public void setWebMouHms(String webMouHms) {
		this.webMouHms = webMouHms;
	}

	public String getWebMouNo() {
		return webMouNo;
	}

	public void setWebMouNo(String webMouNo) {
		this.webMouNo = webMouNo;
	}

	public String getWebMouYmd() {
		return webMouYmd;
	}

	public void setWebMouYmd(String webMouYmd) {
		this.webMouYmd = webMouYmd;
	}

	public String getWebMouYmdDisp() {
		return webMouYmdDisp;
	}

	public void setWebMouYmdDisp(String webMouYmdDisp) {
		this.webMouYmdDisp = webMouYmdDisp;
	}

	public void setSoGak(String soGak) {
		this.soGak = soGak;
	}

	public String getWebMouHmsDisp() {
		return webMouHmsDisp;
	}

	public void setWebMouHmsDisp(String webMouHmsDisp) {
		this.webMouHmsDisp = webMouHmsDisp;
	}

	public String getKokno() {
		return kokno;
	}

	public void setKokno(String kokno) {
		this.kokno = kokno;
	}
	
	/**
	 * 既契約引用フラグを返却する.
	 * @return _citationFlg
	 */
	public String getCitationFlg() {
		if (_citationFlg) {
			return "0";
		} else {
			return "-1";
		}
	}

	/**
	 * 既契約引用フラグを設定する.
	 * @param citationFlg <code>String</code>
	 */
	public void setCitationFlg(String strCitationFlg) {
		if (strCitationFlg != null && strCitationFlg.length() > 0) {
			if ("0".equals(strCitationFlg)) {
				_citationFlg = true;
			} else {
				_citationFlg = false;
			}
		}
	}

	public String getAddrErrMsg() {
		return addrErrMsg;
	}

	public void setAddrErrMsg(String addrErrMsg) {
		this.addrErrMsg = addrErrMsg;
	}

	public String getErrFlag() {
		return errFlag;
	}

	public void setErrFlag(String errFlag) {
		this.errFlag = errFlag;
	}

	public String getSetSuDateDisp() {
		return setSuDateDisp;
	}

	public void setSetSuDateDisp(String setSuDateDisp) {
		this.setSuDateDisp = setSuDateDisp;
	}

	public String getKeiNamDisp() {
		return keiNamDisp;
	}

	public void setKeiNamDisp(String keiNamDisp) {
		this.keiNamDisp = keiNamDisp;
	}

	public String getAcosErrFlag() {
		return acosErrFlag;
	}

	public void setAcosErrFlag(String acosErrFlag) {
		this.acosErrFlag = acosErrFlag;
	}

	public String getAddrErrChar() {
		return addrErrChar;
	}

	public void setAddrErrChar(String addrErrChar) {
		this.addrErrChar = addrErrChar;
	}

	// ADD BY HUDONG 20100408 FOR ITO START
	/**
	 * @return shikucd
	 */
	public String getShikucd() {
		return shikucd;
	}

	/**
	 * @param shikucd 設定する shikucd
	 */
	public void setShikucd(String shikucd) {
		this.shikucd = shikucd;
	}

	/**
	 * @return addrList
	 */
	public List getAddrList() {
		return addrList;
	}

	/**
	 * @param addrList 設定する addrList
	 */
	public void setAddrList(List addrList) {
		this.addrList = addrList;
	}
		
	/**
	 * @return ankAddr1
	 */
	public String getAnkAddr1() {
		return ankAddr1;
	}

	/**
	 * @param ankAddr1 設定する ankAddr1
	 */
	public void setAnkAddr1(String ankAddr1) {
		this.ankAddr1 = ankAddr1;
	}

	/**
	 * @return ankAddr2
	 */
	public String getAnkAddr2() {
		return ankAddr2;
	}

	/**
	 * @param ankAddr2 設定する ankAddr2
	 */
	public void setAnkAddr2(String ankAddr2) {
		this.ankAddr2 = ankAddr2;
	}

	/**
	 * @return knjAddr1
	 */
	public String getKnjAddr1() {
		return knjAddr1;
	}

	/**
	 * @param knjAddr1 設定する knjAddr1
	 */
	public void setKnjAddr1(String knjAddr1) {
		this.knjAddr1 = knjAddr1;
	}

	/**
	 * @return knjAddr2
	 */
	public String getKnjAddr2() {
		return knjAddr2;
	}

	/**
	 * @param knjAddr2 設定する knjAddr2
	 */
	public void setKnjAddr2(String knjAddr2) {
		this.knjAddr2 = knjAddr2;
	}

	
	
	/**
	 * @return findNum
	 */
	public String getFindNum() {
		return findNum;
	}

	/**
	 * @param findNum 設定する findNum
	 */
	public void setFindNum(String findNum) {
		this.findNum = findNum;
	}

	/**
	 * @return selectedaddr
	 */
	public String getSelectedaddr() {
		return selectedaddr;
	}

	/**
	 * @param selectedaddr 設定する selectedaddr
	 */
	public void setSelectedaddr(String selectedaddr) {
		this.selectedaddr = selectedaddr;
	}

	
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

	/**
	 * 複数の住所の場合、結果リストで配列を作成する。
	 */	
	public void operateAddr() {
		String strKnjAdd1 = "";
		String strKnjAdd2 = "";
		String strAnkAdd1 = "";
		String strAnkAdd2 = "";
		String strShiKucd = "";
		String zipNo1 = "";
		String zipNo2 = "";
		int i = 0;
		
		List addrList = this.getAddrList();
		if (addrList != null) {
			Iterator ite = addrList.iterator();
			while (ite.hasNext()) {
				A027VO02 objAddr = (A027VO02)ite.next();
				if(objAddr == null){
					break;
				}
				
				// 漢字一段目配列作成
				// 都道府県漢字地名 + 市区郡町村漢字地名を漢字一段目にセット				
				if ("".equals(strKnjAdd1)) {
					strKnjAdd1 += "\""
							+ StringUtil.trimAll(objAddr.getKnjTdkanji()) //+ "　"
							+ StringUtil.trimAll(objAddr.getKnjSkkanji())
							+ "\"";
				} else {
					strKnjAdd1 += ",\""
							+ StringUtil.trimAll(objAddr.getKnjTdkanji()) //+ "　"
							+ StringUtil.trimAll(objAddr.getKnjSkkanji())
							+ "\"";
				}
				
				// 漢字二段目配列作成
				// 町域漢字地名を漢字二段目にセット
				if ("".equals(strKnjAdd2)) {
					strKnjAdd2 += "\""
							+ StringUtil.trimAll(objAddr.getKnjMckanji())
							+ "\"";
				} else {
					strKnjAdd2 += ",\""
							+ StringUtil.trimAll(objAddr.getKnjMckanji())
							+ "\"";
				}
				
				// カナ一段目配列作成
				// 都道府県カナ地名 + 市区郡町村カナ地名をカナ一段目にセット
				if ("".equals(strAnkAdd1)) {
					strAnkAdd1 += "\""
						+ StringUtil.trimAll(objAddr.getAnkTdkana()) + " "
						+ StringUtil.trimAll(objAddr.getAnkSkkana())
						+ "\"";					
				} else {
					strAnkAdd1 += ",\""
						+ StringUtil.trimAll(objAddr.getAnkTdkana()) + " "
						+ StringUtil.trimAll(objAddr.getAnkSkkana())
						+ "\"";					
				}
				
				// カナ二段目配列作成
				// 町域カナ地名をカナ二段目にセット				
				if ("".equals(strAnkAdd2)) {
					strAnkAdd2 += "\""
						+ StringUtil.trimAll(objAddr.getAnkMckana())
						+ "\"";					
				} else {
					strAnkAdd2 += ",\""
						+ StringUtil.trimAll(objAddr.getAnkMckana())
						+ "\"";					
				}
				
				// 市区コード
				if ("".equals(strShiKucd)) {
					strShiKucd += "\""
						+ StringUtil.trimAll(objAddr.getAnkShikucd())
						+ "\"";					
				} else {
					strShiKucd += ",\""
						+ StringUtil.trimAll(objAddr.getAnkShikucd())
						+ "\"";						
				}
				
				//郵便番号前3位コード
				if ("".equals(zipNo1)) {
					zipNo1 += "\""
						+ StringUtil.trimAll(objAddr.getZipNo1())
						+ "\"";					
				} else {
					zipNo1 += ",\""
						+ StringUtil.trimAll(objAddr.getZipNo1())
						+ "\"";						
				}
				
				//郵便番号后4位コード
				if ("".equals(zipNo2)) {
					zipNo2 += "\""
						+ StringUtil.trimAll(objAddr.getZipNo2())
						+ "\"";					
				} else {
					zipNo2 += ",\""
						+ StringUtil.trimAll(objAddr.getZipNo2())
						+ "\"";						
				}
				
				this.setResultZipNo1(zipNo1);
				this.setResultZipNo2(zipNo2);
				this.setKnjAddr1(strKnjAdd1);
				this.setKnjAddr2(strKnjAdd2);
				this.setAnkAddr1(strAnkAdd1);
				this.setAnkAddr2(strAnkAdd2);
				this.setAnkShikucd(strShiKucd);
				
				objAddr.setSelectId(String.valueOf(i));
				objAddr.setDispName(StringUtil.trimAll(objAddr.getKnjTdkanji())
						+ "　　" + StringUtil.trimAll(objAddr.getKnjSkkanji())
						+ "　　" + objAddr.getKnjMckanji());
				i++;
				this.setFindNum(String.valueOf(i));
			}
		}
	}
	// ADD BY HUDONG 20100408 FOR ITO END	
	
	// ADD BY HUDONG 20100427 FOR ITO START	
	/**
	 * @return sechiJuSho
	 */
	public String getSechiJuSho() {
		return sechiJuSho;
	}

	/**
	 * @param sechiJuSho 設定する sechiJuSho
	 */
	public void setSechiJuSho(String sechiJuSho) {
		this.sechiJuSho = sechiJuSho;
	}

	/**
	 * @return sechiJuSho_N
	 */
	public String getSechiJuSho_N() {
		return sechiJuSho_N;
	}

	/**
	 * @param sechiJuSho_N 設定する sechiJuSho_N
	 */
	public void setSechiJuSho_N(String sechiJuSho_N) {
		this.sechiJuSho_N = sechiJuSho_N;
	}

	/**
	 * @return sechiJuSho_N1
	 */
	public String getSechiJuSho_N1() {
		return sechiJuSho_N1;
	}

	/**
	 * @param sechiJuSho_N1 設定する sechiJuSho_N1
	 */
	public void setSechiJuSho_N1(String sechiJuSho_N1) {
		this.sechiJuSho_N1 = sechiJuSho_N1;
	}

	/**
	 * @return sechiJuSho_N2
	 */
	public String getSechiJuSho_N2() {
		return sechiJuSho_N2;
	}

	/**
	 * @param sechiJuSho_N2 設定する sechiJuSho_N2
	 */
	public void setSechiJuSho_N2(String sechiJuSho_N2) {
		this.sechiJuSho_N2 = sechiJuSho_N2;
	}

	/**
	 * @return sechiJuSho_N3
	 */
	public String getSechiJuSho_N3() {
		return sechiJuSho_N3;
	}

	/**
	 * @param sechiJuSho_N3 設定する sechiJuSho_N3
	 */
	public void setSechiJuSho_N3(String sechiJuSho_N3) {
		this.sechiJuSho_N3 = sechiJuSho_N3;
	}

	/**
	 * @return sechiJuSho1
	 */
	public String getSechiJuSho1() {
		return sechiJuSho1;
	}

	/**
	 * @param sechiJuSho1 設定する sechiJuSho1
	 */
	public void setSechiJuSho1(String sechiJuSho1) {
		this.sechiJuSho1 = sechiJuSho1;
	}

	/**
	 * @return sechiJuSho2
	 */
	public String getSechiJuSho2() {
		return sechiJuSho2;
	}

	/**
	 * @param sechiJuSho2 設定する sechiJuSho2
	 */
	public void setSechiJuSho2(String sechiJuSho2) {
		this.sechiJuSho2 = sechiJuSho2;
	}

	/**
	 * @return sechiJuSho3
	 */
	public String getSechiJuSho3() {
		return sechiJuSho3;
	}

	/**
	 * @param sechiJuSho3 設定する sechiJuSho3
	 */
	public void setSechiJuSho3(String sechiJuSho3) {
		this.sechiJuSho3 = sechiJuSho3;
	}

	/**
	 * @return sechishikucd
	 */
	public String getSechishikucd() {
		return sechishikucd;
	}

	/**
	 * @param sechishikucd 設定する sechishikucd
	 */
	public void setSechishikucd(String sechishikucd) {
		this.sechishikucd = sechishikucd;
	}

	/**
	 * @return sechizipNo
	 */
	public String getSechizipNo() {
		return this.sechizipNo1 + this.sechizipNo2;
	}

	/**
	 * @param sechizipNo 設定する sechizipNo
	 */
	public void setSechizipNo(String sechizipNo) {
		this.sechizipNo = sechizipNo;
	}

	/**
	 * @return sechizipNo1
	 */
	public String getSechizipNo1() {
		return sechizipNo1;
	}

	/**
	 * @param sechizipNo1 設定する sechizipNo1
	 */
	public void setSechizipNo1(String sechizipNo1) {
		this.sechizipNo1 = sechizipNo1;
	}

	/**
	 * @return sechizipNo2
	 */
	public String getSechizipNo2() {
		return sechizipNo2;
	}

	/**
	 * @param sechizipNo2 設定する sechizipNo2
	 */
	public void setSechizipNo2(String sechizipNo2) {
		this.sechizipNo2 = sechizipNo2;
	}
	
	/**
	 * @return selJuShoFlg
	 */
	public String getSelJuShoFlg() {
		return selJuShoFlg;
	}

	/**
	 * @param selJuShoFlg 設定する selJuShoFlg
	 */
	public void setSelJuShoFlg(String selJuShoFlg) {
		this.selJuShoFlg = selJuShoFlg;
	}

	/**
	 * @return sechiJuShoDisp
	 */
	public String getSechiJuShoDisp() {
		return sechiJuShoDisp;
	}

	/**
	 * @param sechiJuShoDisp 設定する sechiJuShoDisp
	 */
	public void setSechiJuShoDisp(String sechiJuShoDisp) {
		this.sechiJuShoDisp = sechiJuShoDisp;
	}

	/**
	 * @return sechiJuShoNDisp
	 */
	public String getSechiJuShoNDisp() {
		return sechiJuShoNDisp;
	}

	/**
	 * @param sechiJuShoNDisp 設定する sechiJuShoNDisp
	 */
	public void setSechiJuShoNDisp(String sechiJuShoNDisp) {
		this.sechiJuShoNDisp = sechiJuShoNDisp;
	}
	// ADD BY HUDONG 20100427 FOR ITO END

	/**
	 * @return acc_cd
	 */
	public String getAcc_cd() {
		return acc_cd;
	}

	/**
	 * @param acc_cd 設定する acc_cd
	 */
	public void setAcc_cd(String acc_cd) {
		this.acc_cd = acc_cd;
	}

	//ADD BY HUDONG 20120622 FOR TDB引用 START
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
	 * @return denwa1
	 */
	public String getDenwa1() {
		return denwa1;
	}

	/**
	 * @param denwa1 設定する denwa1
	 */
	public void setDenwa1(String denwa1) {
		this.denwa1 = denwa1;
	}
	
	/**
	 * @return denwa2
	 */
	public String getDenwa2() {
		return denwa2;
	}

	/**
	 * @param denwa2 設定する denwa2
	 */
	public void setDenwa2(String denwa2) {
		this.denwa2 = denwa2;
	}
	
	/**
	 * @return denwa3
	 */
	public String getDenwa3() {
		return denwa3;
	}

	/**
	 * @param denwa3 設定する denwa3
	 */
	public void setDenwa3(String denwa3) {
		this.denwa3 = denwa3;
	}

	/**
	 * @return hojinName
	 */
	public String getHojinName() {
		return hojinName;
	}

	/**
	 * @param hojinName 設定する hojinName
	 */
	public void setHojinName(String hojinName) {
		this.hojinName = hojinName;
	}

	/**
	 * @return hojin
	 */
	public String getHojin() {
		return hojin;
	}

	/**
	 * @param hojin 設定する hojin
	 */
	public void setHojin(String hojin) {
		this.hojin = hojin;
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
	 * @return hiKoKbnHidden
	 */
	public String getHiKoKbnHidden() {
		return hiKoKbnHidden;
	}

	/**
	 * @param hiKoKbnHidden 設定する hiKoKbnHidden
	 */
	public void setHiKoKbnHidden(String hiKoKbnHidden) {
		this.hiKoKbnHidden = hiKoKbnHidden;
	}
	
	/**
	 * @return ankwebmouniuName
	 */
	public String getAnkwebmouniuName() {
		return ankwebmouniuName;
	}

	/**
	 * @param ankwebmouniuName 設定する ankwebmouniuName
	 */
	public void setAnkwebmouniuName(String ankwebmouniuName) {
		this.ankwebmouniuName = ankwebmouniuName;
	}

	/**
	 * @return hojinHidden
	 */
	public String getHojinHidden() {
		return hojinHidden;
	}

	/**
	 * @param hojinHidden 設定する hojinHidden
	 */
	public void setHojinHidden(String hojinHidden) {
		this.hojinHidden = hojinHidden;
	}
	
	/**
	 * @return tdbAvailable
	 */
	public boolean isTdbAvailable() {
		return tdbAvailable;
	}

	/**
	 * @param tdbAvailable 設定する tdbAvailable
	 */
	public void setTdbAvailable(boolean tdbAvailable) {
		this.tdbAvailable = tdbAvailable;
	}
	
	/**
	 * @return hoKoZgKbnHidden
	 */
	public String getHoKoZgKbnHidden() {
		return hoKoZgKbnHidden;
	}

	/**
	 * @param hoKoZgKbnHidden 設定する hoKoZgKbnHidden
	 */
	public void setHoKoZgKbnHidden(String hoKoZgKbnHidden) {
		this.hoKoZgKbnHidden = hoKoZgKbnHidden;
	}
	
	/**
	 * @return syoZaiTiiSitaNa
	 */
	public String getSyoZaiTiiSitaNa() {
		return syoZaiTiiSitaNa;
	}

	/**
	 * @param syoZaiTiiSitaNa 設定する SyoZaiTiiSitaNa
	 */
	public void setSyoZaiTiiSitaNa(String syoZaiTiiSitaNa) {
		this.syoZaiTiiSitaNa = syoZaiTiiSitaNa;
	}
	
	/**
	 * @return tdbcdHidden
	 */
	public String getTdbcdHidden() {
		return tdbcdHidden;
	}

	/**
	 * @param tdbcdHidden 設定する tdbcdHidden
	 */
	public void setTdbcdHidden(String tdbcdHidden) {
		this.tdbcdHidden = tdbcdHidden;
	}
	//ADD BY HUDONG 20120622 FOR TDB引用 END
	
	
	
	
	
	
	
	/** 都道府県区分リスト. */
	private List knjtkk;	
	/** 市区町村リスト. */
	private List knjskk;

	public List getKnjskk() {
		return knjskk;
	}

	public void setKnjskk(List knjskk) {
		this.knjskk = knjskk;
	}

	public List getKnjtkk() {
		return knjtkk;
	}

	public void setKnjtkk(List knjtkk) {
		this.knjtkk = knjtkk;
	}

	
	/**都道府県区分*/
	private String knjtkk1 = "";
	/**市区町村（選択）*/
	private String knjskk1 = "";

	public String getKnjskk1() {
		return knjskk1;
	}

	public void setKnjskk1(String knjskk1) {
		this.knjskk1 = knjskk1;
	}

	public String getKnjtkk1() {
		return knjtkk1;
	}

	public void setKnjtkk1(String knjtkk1) {
		this.knjtkk1 = knjtkk1;
	}	
	
	//市区町村選択option
	private String knjskkOption = "";

	public String getKnjskkOption() {
		return knjskkOption;
	}

	public void setKnjskkOption(String knjskkOption) {
		this.knjskkOption = knjskkOption;
	}

	public String getResultZipNo1() {
		return resultZipNo1;
	}

	public void setResultZipNo1(String resultZipNo1) {
		this.resultZipNo1 = resultZipNo1;
	}

	public String getResultZipNo2() {
		return resultZipNo2;
	}

	public void setResultZipNo2(String resultZipNo2) {
		this.resultZipNo2 = resultZipNo2;
	}

	public String getAnkCode01() {
		return ankCode01;
	}

	public void setAnkCode01(String ankCode01) {
		this.ankCode01 = ankCode01;
	}

	public String getAnkCode02() {
		return ankCode02;
	}

	public void setAnkCode02(String ankCode02) {
		this.ankCode02 = ankCode02;
	}

	public String getAnkCode03() {
		return ankCode03;
	}

	public void setAnkCode03(String ankCode03) {
		this.ankCode03 = ankCode03;
	}
	public String getMaxkiKan() {
		return maxkiKan;
	}

	public void setMaxkiKan(String maxkiKan) {
		this.maxkiKan = maxkiKan;
	}

	public String getMaxkiKan1() {
		return maxkiKan1;
	}

	public void setMaxkiKan1(String maxkiKan1) {
		this.maxkiKan1 = maxkiKan1;
	}

	public String getMaxkiKan2() {
		return maxkiKan2;
	}

	public void setMaxkiKan2(String maxkiKan2) {
		this.maxkiKan2 = maxkiKan2;
	}

	public String getMaxkiKan3() {
		return maxkiKan3;
	}

	public void setMaxkiKan3(String maxkiKan3) {
		this.maxkiKan3 = maxkiKan3;
	}

	public String getMinkiKan() {
		return minkiKan;
	}

	public void setMinkiKan(String minkiKan) {
		this.minkiKan = minkiKan;
	}

	public String getMinkiKan1() {
		return minkiKan1;
	}

	public void setMinkiKan1(String minkiKan1) {
		this.minkiKan1 = minkiKan1;
	}

	public String getMinkiKan2() {
		return minkiKan2;
	}

	public void setMinkiKan2(String minkiKan2) {
		this.minkiKan2 = minkiKan2;
	}

	public String getMinkiKan3() {
		return minkiKan3;
	}

	public void setMinkiKan3(String minkiKan3) {
		this.minkiKan3 = minkiKan3;
	}

	public int getNumDurableYears1() {
		return numDurableYears1;
	}

	public void setNumDurableYears1(int numDurableYears1) {
		this.numDurableYears1 = numDurableYears1;
	}

	public int getNumDurableYears2() {
		return numDurableYears2;
	}

	public void setNumDurableYears2(int numDurableYears2) {
		this.numDurableYears2 = numDurableYears2;
	}

	public int getNumDurableYears3() {
		return numDurableYears3;
	}

	public void setNumDurableYears3(int numDurableYears3) {
		this.numDurableYears3 = numDurableYears3;
	}

	//	ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--START
	public String getApplicantNo() {
		return applicantNo;
	}

	public void setApplicantNo(String applicantNo) {
		this.applicantNo = applicantNo;
	}

	public String getGaibutantouCd() {
		return gaibutantouCd;
	}

	public void setGaibutantouCd(String gaibutantouCd) {
		this.gaibutantouCd = gaibutantouCd;
	}

	public String getSumCd() {
		return sumCd;
	}

	public void setSumCd(String sumCd) {
		this.sumCd = sumCd;
	}
	//	ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--END

	public String getSsoID() {
		return ssoID;
	}

	public void setSsoID(String ssoID) {
		this.ssoID = ssoID;
	}

	public String getAnkUkehou() {
		return ankUkehou;
	}

	public void setAnkUkehou(String ankUkehou) {
		this.ankUkehou = ankUkehou;
	}

	public String getAnkFaxRenkbnflg() {
		return ankFaxRenkbnflg;
	}

	public void setAnkFaxRenkbnflg(String ankFaxRenkbnflg) {
		this.ankFaxRenkbnflg = ankFaxRenkbnflg;
	}

	public String getAnkAutoFaxFlg() {
		return ankAutoFaxFlg;
	}

	public void setAnkAutoFaxFlg(String ankAutoFaxFlg) {
		this.ankAutoFaxFlg = ankAutoFaxFlg;
	}

	public String getInputMoney() {
		return inputMoney;
	}

	public void setInputMoney(String inputMoney) {
		this.inputMoney = inputMoney;
	}

	public String getAlertTDBmsg() {
		return alertTDBmsg;
	}

	public void setAlertTDBmsg(String alertTDBmsg) {
		this.alertTDBmsg = alertTDBmsg;
	}

	// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START
	public String getAnkCreatorCd() {
		return ankCreatorCd;
	}

	public void setAnkCreatorCd(String ankCreatorCd) {
		this.ankCreatorCd = ankCreatorCd;
	}
    // ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) END
	
	// ADD BY SUNJIAYANG FOR 支払回数のpropertyを変更 2013/12/19 start
	/**
	 * @return shiwarayi
	 */
	public String getShiwarayi() {
		return shiwarayi;
	}

	/**
	 * @param shiwarayi 設定する shiwarayi
	 */
	public void setShiwarayi(String shiwarayi) {
		this.shiwarayi = shiwarayi;
	}
	// ADD BY SUNJIAYANG FOR 支払回数のpropertyを変更 2013/12/19 end
	
	// ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START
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
	
	/**
	 * @return makerNm
	 */
	public String getMakerNm() {
		return makerNm;
	}

	/**
	 * @param makerNm 設定する makerNm
	 */
	public void setMakerNm(String makerNm) {
		this.makerNm = makerNm;
	}

	/**
	 * @return manufacturingNo
	 */
	public String getManufacturingNo() {
		return manufacturingNo;
	}

	/**
	 * @param manufacturingNo 設定する manufacturingNo
	 */
	public void setManufacturingNo(String manufacturingNo) {
		this.manufacturingNo = manufacturingNo;
	}
	//ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します END
	
	// ADD BY Shanyi FOR AMLプロセス 20170303 START
	public String getDenwa1Search() {
		return denwa1Search;
	}
	public void setDenwa1Search(String denwa1Search) {
		this.denwa1Search = denwa1Search;
	}
	public String getDenwa2Search() {
		return denwa2Search;
	}
	public void setDenwa2Search(String denwa2Search) {
		this.denwa2Search = denwa2Search;
	}
	public String getDenwa3Search() {
		return denwa3Search;
	}
	public void setDenwa3Search(String denwa3Search) {
		this.denwa3Search = denwa3Search;
	}
	public String getHojinNameSearch() {
		return hojinNameSearch;
	}
	public void setHojinNameSearch(String hojinNameSearch) {
		this.hojinNameSearch = hojinNameSearch;
	}
	// ADD BY Shanyi FOR AMLプロセス 20170303 END
	
    // 2017/08/31 add by pactera for smart Second Api start
    //商談状態を追加する	
	private String negoState;
	private String secondNegoState;

	public String getNegoState() {
		return negoState;
	}
	public void setNegoState(String negoState) {
		this.negoState = negoState;
	}
	public String getSecondNegoState() {
		return secondNegoState;
	}
	public void setSecondNegoState(String secondNegoState) {
		this.secondNegoState = secondNegoState;
	}
	// 2017/08/31 add by pactera for smart Second Api end
}