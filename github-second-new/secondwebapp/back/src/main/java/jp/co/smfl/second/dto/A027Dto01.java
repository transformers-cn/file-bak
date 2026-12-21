package jp.co.smfl.second.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.AutoArrayList;
import jp.co.smfl.base.util.StringUtil;
import jp.gecapital.schema.ei.ito.apl.AppendedfileInfoType;

/**
 * 概要： A027Dto01.java (ＷＥＢ申込(企業情報入力)DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class A027Dto01 implements Serializable {

	private static final long serialVersionUID = 1L;

	// Acosのエラー flag 正常：０、異常：１
	private String acosErrFlag = "0";

	// エラー flag 0/1 true/エラー
	private String errFlag = "0";
	/** エラー flag 0/1 true/エラー */
	private String hosyoErrFlag = "0";
	/** 保証人表示フラグ */
	private String hosyoShowFlg = "0";
	/** サービス時間判断 */
	private String timeFlg = "";

	private String addrErrMsg = "";
	private String addrErrChar = "";
	// -----【WEB申込 企業情報入力】--begin---------
	/** 住所が探し出せません */
	private String isAlertNoFind = "0";
	/** ウィンドウを弾くかどうか */
	private String isPopWIn = "0";
	/** 顧客番号. */
	private String kokno = "";
	/** 既契約引用フラグ. */
	private String citationFlg;
	/** 既契約引用フラグ. */
	private boolean _citationFlg;

	/** 企業情報（お客様情報） */
	/** 取引種類を選択 1/2 リース/ビジネスローン */
	// private String typeSelect = "1";
	/** 申込者区分を選択 「1：法人」、「2：個人」 */
	private String mowuSikomiKbSelect = "1";
	/** 取引種類を選択 の名称 */
	private String typeSelectName = "";
	/** 取引種類を選択 701/503/507 リース/立替払/延払 */
	private String typeSelect = "0";
	/** 保証人用性別区分 */
	private String kojinSexKbn = "";
	/** 申込形態を選択 の名称 */
	private String stateSelectName = "";
	/** 申込形態を選択 申込形態 未選択. */
	private String stateSelect = "0";

	/** 法人引用検索の電話番号1 */
	private String denwa1Search = "";
	/** 法人引用検索の電話番号2 */
	private String denwa2Search = "";
	/** 法人引用検索の電話番号3 */
	private String denwa3Search = "";
	/** 法人引用検索の法人名 */
	private String hojinNameSearch = "";

	/** 入力方法を選択 入力方法 未選択. */
	private String ankwebmouniu = "0";
	/** 入力方法を選択 の名称 */
	private String ankwebmouniuName = "";
	/** 既契約引用の法人 */
	private String hojin = "";
	/** 既契約引用の法人Hidden */
	private String hojinHidden = "";
	/** 既契約引用の電話番号1 */
	private String denwa1 = "";
	/** 既契約引用の電話番号2 */
	private String denwa2 = "";
	/** 既契約引用の電話番号3 */
	private String denwa3 = "";
	/** 帝国の法人名 */
	private String hojinName = "";
	/** 帝国の企業コード */
	private String tdbcd = "";
	/** 帝国の企業コードHidden */
	private String tdbcdHidden = "";
	/** TDB引用_代表電話番号 */
	private String ankKeiTelNoForTDB = "";
	/** 法人呼称Hidden */
	private String hiKoKbnHidden = "0";
	/** 呼称（前・後）Hidden */
	private String hoKoZgKbnHidden = "";
	/** TDB引用の結果が存在フラグ */
	private boolean tdbAvailable = false;
	/** TDB引用の所在地（以下名漢字 */
	private String syoZaiTiiSitaNa = "";

	/** 既契約を利用 (0/1 不可/可) */
	private String canPress = "0";
	/** 法人呼称 */
	private String hiKoKbn = "0";
	/** 呼称（前・後） */
	private String hoKoZgKbn = "1";
	/** 法人名（会社名）（表示用） */
	private String keiNamDisp = "";
	/** 法人名（会社名） */
	private String keiNam_N = "";
	/** 法人名（フリガナ） */
	private String keiNam = "";
	/** 代表電話番号 */
	private String keiTelNo = "";
	private String keiTelNo1 = "";
	private String keiTelNo2 = "";
	private String keiTelNo3 = "";
	/** 取引先電話番号 */
	private String torihikisakiTelNo = "";
	/** 郵便番号 */
	private String zipNo = "";
	private String zipNo1 = "";
	private String zipNo2 = "";
	/** 市区コード */
	private String shikucd = "";
	/** 住所検索結果 */
	private List addrList = null;
	/** 漢字（一段目）複数 */
	private String knjAddr1 = "";
	/** 漢字（二段目）複数 */
	private String knjAddr2 = "";
	/** カナ（一段目）複数 */
	private String ankAddr1 = "";
	/** カナ（二段目）複数 */
	private String ankAddr2 = "";
	/** 市区コード複数 */
	private String ankShikucd = "";
	/** 住所情報件数 */
	private String findNum = "";
	/** 住所選択オプション */
	private String selectedaddr = "";
	/** 市区コード複数 */
	private String ankjyusyocd = "";

	/**
	 * @return the ankjyusyocd
	 */
	public String getAnkjyusyocd() {
		return ankjyusyocd;
	}

	/**
	 * @param ankjyusyocd the ankjyusyocd to set
	 */
	public void setAnkjyusyocd(String ankjyusyocd) {
		this.ankjyusyocd = ankjyusyocd;
	}

	/** 住所 */
	private String guarantJusho = "";

	/** 住所_フリガナ */
	private String jushoKana = "";

	/**
	 * 住所 を取得する
	 */
	public String getGuarantJusho() {
		return guarantJusho;
	}

	/**
	 * 住所 をセットする
	 */
	public void setGuarantJusho(String guarantJusho) {
		this.guarantJusho = guarantJusho;
	}

	/**
	 * 住所_フリガナ を取得する
	 */
	public String getJushoKana() {
		return jushoKana;
	}

	/**
	 * 住所_フリガナ をセットする
	 */
	public void setJushoKana(String jushoKana) {
		this.jushoKana = jushoKana;
	}

	/** 住所 */
	private String keiJuSho_N = "";
	private String keiJuSho_N1 = "";
	private String keiJuSho_N2 = "";
	private String keiJuSho_N3 = "";
	/** 住所は企業画面に表示のみ */
	private String keiJuShoDsip = "";
	/** 住所(フリカナ) */
	private String keiJuSho = "";
	private String keiJuSho1 = "";
	private String keiJuSho2 = "";
	private String keiJuSho3 = "";
	/** 設立年月 */
	private String setSuDateDisp = "";
	private String setSuDate = "";
	private String setSuYmd = "";
	private String setSuYmd_Year = "";
	private String setSuYmd_Month = "";
	/** 資本金（表示用） */
	private String shiHonKinDisp = "";
	/** 資本金 */
	private String shiHonKin = "";
	/** 年商（表示用） */
	private String nenShoDisp = "";
	/** 年商 */
	private String nenSho = "";
	/** 代表者（漢字） */
	private String daiNam_N = "";
	private String daiNam_N1 = "";
	private String daiNam_N2 = "";
	/** 代表者（フリガナ） */
	private String daiNam = "";
	private String daiNam1 = "";
	private String daiNam2 = "";
	/** 客様のご担当者情報を入力 */
	/** ご担当者部署名 */
	private String strTanCd = "";
	/** ご担当者名 */
	private String steTanNm = "";
	// -----【WEB申込 企業情報入力】--end---------

	// -----ＷＥＢ申込(物件情報・条件入力)--begin-------
	/** 商品区分リスト. */
	private List hinKbn;
	/** 商品名リスト. */
	private List hinNam;
	/** 商品名表示切り替えScript用. 名称リスト */
	private String menuItem = "";
	/** 商品名表示切り替えScript用. 値リスト */
	private String menuValue = "";
	/** 商品名表示切り替えScript用. 数リスト */
	private String menuCount = "";
	/** 商品名入力切り替えScript用. 区分リスト */
	private String menuKbn = "";
	// 商品名選択1option
	private String hinNemOption1 = "";
	// 商品名選択2option
	private String hinNemOption2 = "";
	// 商品名選択3option
	private String hinNemOption3 = "";
	/** 品番1 */
	private String hinBan1 = "";
	/** 品番1 */
	private String hinBan2 = "";
	/** 品番1 */
	private String hinBan3 = "";

	/**
	 * 商品区分名1.<br>
	 * 「物件情報」
	 */
	private String kbnNam1 = "";
	/**
	 * 商品区分名2.<br>
	 * 「物件情報」
	 */
	private String kbnNam2 = "";
	/**
	 * 商品区分名3.<br>
	 * 「物件情報」
	 */
	private String kbnNam3 = "";

	/**
	 * 商品名1.<br>
	 * 「物件情報」
	 */
	private String hinNam1 = "";
	/**
	 * 商品名2.<br>
	 * 「物件情報」
	 */
	private String hinNam2 = "";
	/**
	 * 商品名3.<br>
	 * 「物件情報」
	 */
	private String hinNam3 = "";
	/** 総額. （表示用） */
	private String soGakDisp = "";
	/**
	 * 総額.<br>
	 * 符号付、Ｂローン時999,999,999以下 「物件情報」
	 */
	private String soGak = "";

	/**/
	// 物件１
	/** 商品区分 */
	private String hinKbn1 = "";
	/** 商品名1（選択） */
	private String hinNam1Cmb = "";
	/** 商品名1 */
	private String hinNam1Inp = "";
	/** 型式1 */
	private String kata1 = "";
	/** 数量1（表示用） */
	private String su1Disp = "";
	/** 数量1 */
	private String su1 = "";

	// 物件2
	/** 商品区分 */
	private String hinKbn2 = "";
	/** 商品名2（選択） */
	private String hinNam2Cmb = "";
	/** 商品名2 */
	private String hinNam2Inp = "";
	/** 型式2 */
	private String kata2 = "";
	/** 数量2（表示用） */
	private String su2Disp = "";
	/** 数量2 */
	private String su2 = "";

	// 物件3
	/** 商品区分3 */
	private String hinKbn3 = "";
	/** 商品名3（選択） */
	private String hinNam3Cmb = "";
	/** 商品名3 */
	private String hinNam3Inp = "";
	/** 型式3 */
	private String kata3 = "";
	/** 数量3（表示用） */
	private String su3Disp = "";
	/** 数量3 */
	private String su3 = "";

	/** 設置先区分(設置場所)（表示用） */
	private String sechiKbnDisp = "";
	/** 設置先区分 (設置場所) */
	private String sechiKbn = SystemConstant.STRMSG_SECHIJUSHO_SAME;

	/** 設置先郵便番号 */
	private String sechizipNo = "";
	private String sechizipNo1 = "";
	private String sechizipNo2 = "";

	/** 設置先市区コード */
	private String sechishikucd = "";

	/** 設置先住所 */
	private String sechiJuSho_N = "";
	private String sechiJuSho_N1 = "";
	private String sechiJuSho_N2 = "";
	private String sechiJuSho_N3 = "";

	/** 設置先住所(フリカナ) */
	private String sechiJuSho = "";
	private String sechiJuSho1 = "";
	private String sechiJuSho2 = "";
	private String sechiJuSho3 = "";

	/** 住所検索の呼出元フラグ */
	private String selJuShoFlg = "";

	/** (設置場所)（住所漢字表示用） */
	private String sechiJuShoNDisp = "";
	/** (設置場所)（住所ｶﾅ表示用） */
	private String sechiJuShoDisp = "";
	/** 郵便番号01 */
	private String guarantZipcd01;

	/** 郵便番号02 */
	private String guarantZipcd02;

	/** 添付ファイル有無フラグ_入力内容画面用 */
	private String attFilePreFlg;

	/** 添付ファイル有無フラグ_入力内容画面_添付ファイルSQL用 */
	private String seqNoFormat;

	/**
	 * 添付ファイル有無フラグ_入力内容画面_添付ファイルSQL用 を取得する
	 */
	public String getSeqNoFormat() {
		return seqNoFormat;
	}

	/**
	 * 添付ファイル有無フラグ_入力内容画面_添付ファイルSQL用 をセットする
	 */
	public void setSeqNoFormat(String seqNoFormat) {
		this.seqNoFormat = seqNoFormat;
	}

	/**
	 * 添付ファイル有無フラグ_入力内容画面用 を取得する
	 */
	public String getAttFilePreFlg() {
		return attFilePreFlg;
	}

	/**
	 * 添付ファイル有無フラグ_入力内容画面用 をセットする
	 */
	public void setAttFilePreFlg(String attFilePreFlg) {
		this.attFilePreFlg = attFilePreFlg;
	}

	/**
	 * 郵便番号01 を取得する
	 */
	public String getGuarantZipcd01() {
		return guarantZipcd01;
	}

	/**
	 * 郵便番号01 をセットする
	 */
	public void setGuarantZipcd01(String guarantZipcd01) {
		this.guarantZipcd01 = guarantZipcd01;
	}

	/**
	 * 郵便番号02 を取得する
	 */
	public String getGuarantZipcd02() {
		return guarantZipcd02;
	}

	/**
	 * 郵便番号02 をセットする
	 */
	public void setGuarantZipcd02(String guarantZipcd02) {
		this.guarantZipcd02 = guarantZipcd02;
	}

	// 「リース」を選択した場合
	/** ビジネスローン 支払回数（表示用） */
	private String loanKikanDisp = "";
	/** リース期間（表示用） */
	private String leaseKikanDisp = "";
	/** リース期間 か 支払回数 */
	private String kiKan = "";
	/** 月額リース料（税抜）（表示用） */
	private String ketTakDisp = "";
	/** 月額リース料（税抜） */
	private String ketTak = "";
	/** 画面入力金額 */
	private String inputMoney = "";

	/** 物件価格合計（税抜）か物件価格合計（税込）（表示用） */
	private String knTakDisp = "";
	/** 物件価格合計（税抜） */
	private String knTak = "";
	/** 物件価格合計金額選択 */
	private String priceRadio = "";
	/** 物件価格合計金額選択radio値 */
	private String priceRadioValue = "";

	/** ダイキンフラグ */
	private String dayikinnFlg;

	/** 販売店名 */
	private String associatedsalestoreNm = "";
	/** 供給先名１ */
	private String associatedsupplierNm1 = "";
	/** 供給先名２ */
	private String associatedsupplierNm2 = "";
	// -----【入力内容確認画面】--start---------
	/** サプライヤグループコード */
	private String anksplgrpcd;
	/** サプライヤ本社コード */
	private String anksplhonhancd;
	/** サプライヤ営業所コード */
	private String anksplbuegycd;
	/** 保証人_個人事業者_添付ファイル判断用 */
	private String hosyowuKojinFlg;

	/**
	 * サプライヤグループコードを取得する
	 */
	public String getAnksplgrpcd() {
		return anksplgrpcd;
	}

	/**
	 * サプライヤグループコードをセットする
	 */
	public void setAnksplgrpcd(String anksplgrpcd) {
		this.anksplgrpcd = anksplgrpcd;
	}

	/**
	 * サプライヤ本社コードを取得する
	 */
	public String getAnksplhonhancd() {
		return anksplhonhancd;
	}

	/**
	 * サプライヤ本社コードをセットする
	 */
	public void setAnksplhonhancd(String anksplhonhancd) {
		this.anksplhonhancd = anksplhonhancd;
	}

	/**
	 * サプライヤ営業所コードを取得する
	 */
	public String getAnksplbuegycd() {
		return anksplbuegycd;
	}

	/**
	 * サプライヤ営業所コードをセットする
	 */
	public void setAnksplbuegycd(String anksplbuegycd) {
		this.anksplbuegycd = anksplbuegycd;
	}

	/**
	 * 保証人_個人事業者_添付ファイル判断用を取得する
	 */
	public String getHosyowuKojinFlg() {
		return hosyowuKojinFlg;
	}

	/**
	 * 保証人_個人事業者_添付ファイル判断用をセットする
	 */
	public void setHosyowuKojinFlg(String hosyowuKojinFlg) {
		this.hosyowuKojinFlg = hosyowuKojinFlg;
	}

	// -----【入力内容確認画面】--end---------

	/**
	 * 販売店名 を取得する
	 */
	public String getAssociatedsalestoreNm() {
		return associatedsalestoreNm;
	}

	/**
	 * 販売店名 をセットする
	 */
	public void setAssociatedsalestoreNm(String associatedsalestoreNm) {
		this.associatedsalestoreNm = associatedsalestoreNm;
	}

	/**
	 * 供給先名１を取得する
	 */
	public String getAssociatedsupplierNm1() {
		return associatedsupplierNm1;
	}

	/**
	 * 供給先名１をセットする
	 */
	public void setAssociatedsupplierNm1(String associatedsupplierNm1) {
		this.associatedsupplierNm1 = associatedsupplierNm1;
	}

	/**
	 * 供給先名２を取得する
	 */
	public String getAssociatedsupplierNm2() {
		return associatedsupplierNm2;
	}

	/**
	 * 供給先名２をセットする
	 */
	public void setAssociatedsupplierNm2(String associatedsupplierNm2) {
		this.associatedsupplierNm2 = associatedsupplierNm2;
	}

	/**
	 * ダイキンフラグを取得する
	 */
	public String getDayikinnFlg() {
		return dayikinnFlg;
	}

	/**
	 * ダイキンフラグをセットする
	 */
	public void setDayikinnFlg(String dayikinnFlg) {
		this.dayikinnFlg = dayikinnFlg;
	}

	// -----ＷＥＢ申込(物件情報・条件入力)--end---------

	// --------sco begin-----------------
	/** ＷＥＢ申込番号. */
	private String webMouNo = "";
	/**
	 * ＷＥＢ申込日付.（表示用）<br>
	 * yyyymmdd
	 */
	private String webMouYmdDisp = "";
	/**
	 * ＷＥＢ申込日付.<br>
	 * yyyymmdd
	 */
	private String webMouYmd = "";
	/**
	 * ＷＥＢ申込時刻.（表示用）<br>
	 * hhmmssss(秒はミリ秒まで)
	 */
	private String webMouHmsDisp = "";
	/**
	 * ＷＥＢ申込時刻.<br>
	 * hhmmssss(秒はミリ秒まで)
	 */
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
	/**
	 * 営業担当者名.<br>
	 * ｽﾄｱMの売担→担当者Mの氏名ｺｰﾄﾞ →社員Mの氏名
	 */
	private String eigyoTanNamN = "";
	/**
	 * 営業担当者メールアドレス.<br>
	 * ｽﾄｱMの売担→担当者Mの氏名ｺｰﾄﾞ →社員M補助Fのﾒｰﾙｱﾄﾞﾚｽ
	 */
	private String eigyoTanMailA = "";
	/** 取引先コード */
	private String acc_cd = "";
	/** 取引先部署コード */
	private String department_code;
	/** 検索結果の郵便番号1 */
	private String resultZipNo1 = "";

	/** 検索結果の郵便番号2 */
	private String resultZipNo2 = "";
	//	商品名選択1option
	private String minkiKan = "";
	// 商品名選択2option
	private String minkiKan1 = "";
	// 商品名選択3option
	private String minkiKan2 = "";
	//	商品名選択1option
	private String minkiKan3 = "";
	// 商品名選択2option
	private String maxkiKan = "";
	// 商品名選択3option
	private String maxkiKan1 = "";
	//	商品名選択1option
	private String maxkiKan2 = "";
	// 商品名選択2option
	private String maxkiKan3 = "";

	//	商品名選択1option
	private String ankCode01 = "";
	// 商品名選択2option
	private String ankCode02 = "";
	// 商品名選択3option
	private String ankCode03 = "";

	//	商品名選択1option
	private int numDurableYears1 = 0;
	// 商品名選択2option
	private int numDurableYears2 = 0;
	// 商品名選択3option
	private int numDurableYears3 = 0;
	// ＦＡＸ連絡区分flg
	private String ankFaxRenkbnflg = "";
	// AutoFax有無区分
	private String ankAutoFaxFlg = "";

	private String alertTDBmsg = "";

	/** 本社コード */
	private String sumCd = "";

	/** ITO取引先コード */
	private String applicantNo = "";

	/** 外部申込担当者コード */
	private String gaibutantouCd = "";

	/** 受付方法 */
	private String ankUkehou = "";

	private String ssoID;

	private String shiwarayi;

	// --------sco end-------------------

	/** 作成者ID */
	private String ankCreatorCd;

	/* (1-999)物件 */
	private List<A027Dto03> bukkenList = new AutoArrayList<>(A027Dto03.class);

	private String makerNm = "";

	private String manufacturingNo = "";

	/** 保証人区分選択 */
	private String birthKbnSentaku;
	/** 続柄区分 */
	private String tudukigaraKbn;
	/** 法人呼称 */
	private String hohyohiKoKbn = "0";
	/** 法人_続柄区分 */
	private String hojinTudukiKbn;
	/** 生年月日 */
	private String dateSelect;
	/** 隠.都道府県コード （a028） */
	private String hiddentoDoFuKenCd;
	/** 隠.市区町村コード（a028） */
	private String hiddensikuCyosnCd;
	/** 隠.字通称コード（a028） */
	private String hiddenTuusyoCd;
	/** 隠.字丁目コード （a028） */
	private String hiddenCyomeCd;

	/**
	 * @return the hiddentoDoFuKenCd
	 */
	public String getHiddentoDoFuKenCd() {
		return hiddentoDoFuKenCd;
	}

	/**
	 * @param hiddentoDoFuKenCd the hiddentoDoFuKenCd to set
	 */
	public void setHiddentoDoFuKenCd(String hiddentoDoFuKenCd) {
		this.hiddentoDoFuKenCd = hiddentoDoFuKenCd;
	}

	/**
	 * @return the hiddensikuCyosnCd
	 */
	public String getHiddensikuCyosnCd() {
		return hiddensikuCyosnCd;
	}

	/**
	 * @param hiddensikuCyosnCd the hiddensikuCyosnCd to set
	 */
	public void setHiddensikuCyosnCd(String hiddensikuCyosnCd) {
		this.hiddensikuCyosnCd = hiddensikuCyosnCd;
	}

	/**
	 * @return the hiddenTuusyoCd
	 */
	public String getHiddenTuusyoCd() {
		return hiddenTuusyoCd;
	}

	/**
	 * @param hiddenTuusyoCd the hiddenTuusyoCd to set
	 */
	public void setHiddenTuusyoCd(String hiddenTuusyoCd) {
		this.hiddenTuusyoCd = hiddenTuusyoCd;
	}

	/**
	 * @return the hiddenCyomeCd
	 */
	public String getHiddenCyomeCd() {
		return hiddenCyomeCd;
	}

	/**
	 * @param hiddenCyomeCd the hiddenCyomeCd to set
	 */
	public void setHiddenCyomeCd(String hiddenCyomeCd) {
		this.hiddenCyomeCd = hiddenCyomeCd;
	}

	/** 隠.市区町村コード（保証人） */
	private String hosyo_sikuCyosnCd;
	/** 隠.都道府県コード （保証人） */
	private String hosyo_toDoFuKenCd;
	/** 隠.字通称コード（保証人） */
	private String hosyo_tuusyoCd;
	/** 隠.字丁目コード （保証人） */
	private String hosyo_cyomeCd;

	/**
	 * 法人呼称 を取得する
	 */
	public String getHohyohiKoKbn() {
		return hohyohiKoKbn;
	}

	/**
	 * 法人呼称 をセットする
	 */
	public void setHohyohiKoKbn(String hohyohiKoKbn) {
		this.hohyohiKoKbn = hohyohiKoKbn;
	}

	/**
	 * 生年月日を取得する
	 */
	public String getDateSelect() {
		return dateSelect;
	}

	/**
	 * 生年月日をセットする
	 */
	public void setDateSelect(String dateSelect) {
		this.dateSelect = dateSelect;
	}

	/**
	 * 取引先部署コード を取得する
	 */
	public String getDepartment_code() {
		return department_code;
	}

	/**
	 * 取引先部署コード をセットする
	 */
	public void setDepartment_code(String department_code) {
		this.department_code = department_code;
	}

	/**
	 * 隠.市区町村コード（保証人）を取得する
	 */
	public String getHosyo_sikuCyosnCd() {
		return hosyo_sikuCyosnCd;
	}

	/**
	 * 隠.市区町村コード（保証人）をセットする
	 */
	public void setHosyo_sikuCyosnCd(String hosyo_sikuCyosnCd) {
		this.hosyo_sikuCyosnCd = hosyo_sikuCyosnCd;
	}

	/**
	 * 隠.都道府県コード （保証人）を取得する
	 */
	public String getHosyo_toDoFuKenCd() {
		return hosyo_toDoFuKenCd;
	}

	/**
	 * 隠.都道府県コード （保証人）をセットする
	 */
	public void setHosyo_toDoFuKenCd(String hosyo_toDoFuKenCd) {
		this.hosyo_toDoFuKenCd = hosyo_toDoFuKenCd;
	}

	/**
	 * 隠.字通称コード（保証人）を取得する
	 */
	public String getHosyo_tuusyoCd() {
		return hosyo_tuusyoCd;
	}

	/**
	 * 隠.字通称コード（保証人）をセットする
	 */
	public void setHosyo_tuusyoCd(String hosyo_tuusyoCd) {
		this.hosyo_tuusyoCd = hosyo_tuusyoCd;
	}

	/**
	 * 隠.字丁目コード （保証人）を取得する
	 */
	public String getHosyo_cyomeCd() {
		return hosyo_cyomeCd;
	}

	/**
	 * 隠.字丁目コード （保証人）をセットする
	 */
	public void setHosyo_cyomeCd(String hosyo_cyomeCd) {
		this.hosyo_cyomeCd = hosyo_cyomeCd;
	}

	/* 保証人List */
	private List<A027Dto04> hosyowuList = new AutoArrayList<>(A027Dto04.class);

	/**
	 * 法人_続柄区分を取得する
	 */
	public String getHojinTudukiKbn() {
		return hojinTudukiKbn;
	}

	/**
	 * 法人_続柄区分をセットする
	 */
	public void setHojinTudukiKbn(String hojinTudukiKbn) {
		this.hojinTudukiKbn = hojinTudukiKbn;
	}

	/**
	 * 続柄区分を取得する
	 */
	public String getTudukigaraKbn() {
		return tudukigaraKbn;
	}

	/**
	 * 続柄区分をセットする
	 */
	public void setTudukigaraKbn(String tudukigaraKbn) {
		this.tudukigaraKbn = tudukigaraKbn;
	}

	/**
	 * 保証人区分選択を取得する
	 */
	public String getBirthKbnSentaku() {
		return birthKbnSentaku;
	}

	/**
	 * 保証人区分選択をセットする
	 */
	public void setBirthKbnSentaku(String birthKbnSentaku) {
		this.birthKbnSentaku = birthKbnSentaku;
	}

	/**
	 * 保証人Listを取得する
	 * 
	 * @return 保証人
	 */
	public List<A027Dto04> getHosyowuList() {
		return hosyowuList;
	}

	/**
	 * 保証人Listを設定する
	 */
	public void setHosyowuList(List<A027Dto04> hosyowuList) {
		this.hosyowuList = hosyowuList;
	}

	/* 納品予定日 */
	private String nouDt = "";

	/* コメント */
	private String busCmt = "";

	/* 業種 */
	private String industry;

	/* customer tdb cd */
	private String employmentTdbCd;

	/* 請求先部課名 漢字 */
	private String billingDeptName;

	/* 町名 */
	private String cyoumei;

	public String getCyoumei() {
		return cyoumei;
	}

	public void setCyoumei(String cyoumei) {
		this.cyoumei = cyoumei;
	}

	/* 法人番号 */
	private String corporateNumber;

	public String getCorporateNumber() {
		return corporateNumber;
	}

	public void setCorporateNumber(String corporateNumber) {
		this.corporateNumber = corporateNumber;
	}

	/* ダンズナンバー */
	private String dunsNo;

	public String getDunsNo() {
		return dunsNo;
	}

	public void setDunsNo(String dunsNo) {
		this.dunsNo = dunsNo;
	}

	/* 法人呼称(hidden) */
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

	/** ============START お客様情報 START============ */
	/** 勤務先名称漢字 */
	private String employment_name;
	/** 勤務先名称カナ */
	private String employment_name_kana;
	/** 勤務先電話番号 */
	private String employment_tel;
	/** 勤務先電話番号1 */
	private String employment_tel01;
	/** 勤務先電話番号2 */
	private String employment_tel02;
	/** 勤務先電話番号3 */
	private String employment_tel03;
	/** 設立年月 */
	private String founded_ym;
	/** 創業年月（和暦・年号名） */
	private String nenngowu;
	/** 入力内容確認画面に項目「創業年月」の年号を表示するため */
	private String nenngowuNm;
	/** 創業年月（年） */
	private String founded_yyyy;
	/** 創業年月（月） */
	private String founded_mm;
	/** 郵便番号 */
	private String employment_zip;
	/** 郵便番号01 */
	private String employment_zip01;
	/** 郵便番号02 */
	private String employment_zip02;
	/** 住所 */
	private String employment_address_name;
	/** フリガナ */
	private String employment_address_name_kana;
	/** 番地以降 */
	private String employment_street_address_name;
	/** 番地以降_フリガナ */
	private String employment_street_address_name_kana;
	/** 申込者名（漢字） */
	private String acc_name;
	/** 申込者名（カナ） */
	private String acc_name_kana;
	/** 隠.取引先_部署コード */
	private String departmentCode;
	/** 隠.都道府県コード */
	private String toDoFuKenCd;
	/** 隠.字通称コード */
	private String tuusyoCd;
	/** 隠.字丁目コード */
	private String cyomeCd;
	/** 自営店存在フラグ */
	private String jieyiExsitsFlg;
	/** 法人検索フラグ */
	private String hojinKensakuFlg;
	/** 法人検索するかどうかフラグ */
	private String hojinKensakuDataFlg;

	/** ============END お客様情報 END============ */
	/** ============START 個人情報 START============ */
	/** 取引先電話番号 */
	private String acc_tel;
	/** 入力内容確認画面表示用 */
	private String individualPhone;
	/** 自宅電話01 */
	private String individual_phone01;
	/** 自宅電話02 */
	private String individual_phone02;
	/** 自宅電話03 */
	private String individual_phone03;
	/** 生年月日_年号 */
	private String birth_date_nengou;
	/** 入力内容確認画面に項目「生年月日」の年号を表示するため */
	private String birthDateNengouNm;
	/** 生年月日 */
	private String birth_date;
	/** 性別区分 */
	private String sexKbn;
	/** 性別漢字 */
	private String sex_name;
	/** 郵便番号 */
	private String zip;
	/** 自宅住所_郵便番号01 */
	private String individual_zip01;
	/** 自宅住所_郵便番号02 */
	private String individual_zip02;
	/** 自宅_住所漢字 */
	private String address_name;
	/** 自宅_個人情報・住所（フリガナ） */
	private String address_name_kana;
	/** 自宅_住所番地以降漢字 */
	private String street_address_name;
	/** 自宅_住所番地以降カナ */
	private String street_address_name_kana;

	/** ============END 個人情報 END============ */

	/** ============START 自営店情報 START============ */
	/** 勤務先住所都道府県コード */
	private String employmentPrefectureCd;
	/** 勤務先住所市区町村コード */
	private String employmentMunicipalityCd;
	/** 勤務先住所字通称コード */
	private String employmentPopularNameCd;
	/** 勤務先住所字丁目コード */
	private String employmentChomeCd;
	/** 個人情報・都道府県コード */
	private String individualAddressPrefectureCd;
	/** 個人情報・市区町村コード */
	private String individualAddressMunicipalityCd;
	/** 個人情報・字通称コード */
	private String individualAddressPopularNameCd;
	/** 個人情報・字丁目コード */
	private String individualAddressChomeCd;
	/** 個人情報・取引先コード */
	private String individualPartnersCd;
	/** 個人情報・取引先_部署コード */
	private String individualDepartmentCode;
	/** 個自営店コード */
	private String employmentPartnersCd;
	/** 自営店_部署コード */
	private String employmentDepartmentCode;
	/** ============END 自営店情報 END============ */

	/** 住所検索フラグ */
	private String homeSearchFlg;

	/** 企業(お客様情報）表示するかどうかフラグ */
	private String comanyDisplayFlg;

	/** 保証人企業(お客様情報）表示するかどうかフラグ */
	private String hosyowuDisplayFlg;

	/** 申込書（兼同意書） */
	private String fileisNotExsitsFlg;

	/** 既契約引用表示するかどうかフラグ */
	private String kikeyiyakuDisplayFlg;

	/** 申込履歴表示するかどうかフラグ */
	private String mowusikomiDisplayFlg;

	/**
	 * 企業(お客様情報）表示するかどうかフラグを取得する
	 */
	public String getComanyDisplayFlg() {
		return comanyDisplayFlg;
	}

	/**
	 * 企業(お客様情報）表示するかどうかフラグをセットする
	 */
	public void setComanyDisplayFlg(String comanyDisplayFlg) {
		this.comanyDisplayFlg = comanyDisplayFlg;
	}

	/**
	 * 保証人企業(お客様情報）表示するかどうかフラグを取得する
	 */
	public String getHosyowuDisplayFlg() {
		return hosyowuDisplayFlg;
	}

	/**
	 * 保証人企業(お客様情報）表示するかどうかフラグをセットする
	 */
	public void setHosyowuDisplayFlg(String hosyowuDisplayFlg) {
		this.hosyowuDisplayFlg = hosyowuDisplayFlg;
	}

	/**
	 * 申込書（兼同意書）を取得する
	 */
	public String getFileisNotExsitsFlg() {
		return fileisNotExsitsFlg;
	}

	/**
	 * 申込書（兼同意書）をセットする
	 */
	public void setFileisNotExsitsFlg(String fileisNotExsitsFlg) {
		this.fileisNotExsitsFlg = fileisNotExsitsFlg;
	}

	/**
	 * 既契約引用表示するかどうかフラグを取得する
	 */
	public String getKikeyiyakuDisplayFlg() {
		return kikeyiyakuDisplayFlg;
	}

	/**
	 * 既契約引用表示するかどうかフラグをセットする
	 */
	public void setKikeyiyakuDisplayFlg(String kikeyiyakuDisplayFlg) {
		this.kikeyiyakuDisplayFlg = kikeyiyakuDisplayFlg;
	}

	/**
	 * 申込履歴表示するかどうかフラグを取得する
	 */
	public String getMowusikomiDisplayFlg() {
		return mowusikomiDisplayFlg;
	}

	/**
	 * 申込履歴表示するかどうかフラグをセットする
	 */
	public void setMowusikomiDisplayFlg(String mowusikomiDisplayFlg) {
		this.mowusikomiDisplayFlg = mowusikomiDisplayFlg;
	}

	/**
	 * 住所検索フラグを取得する
	 */
	public String getHomeSearchFlg() {
		return homeSearchFlg;
	}

	/**
	 * 住所検索フラグをセットする
	 */
	public void setHomeSearchFlg(String homeSearchFlg) {
		this.homeSearchFlg = homeSearchFlg;
	}

	/** 都道府県コード */
	private String anktodofukencd = "";

	/** 市区町村コード */
	private String anksikucyosncd = "";

	/** 大字通称コード */
	private String ankazatuusyocd = "";

	/** 字丁目コード */
	private String ankazacyomecd = "";

	/** 都道府県名 */
	private String anktodofukennm = "";

	/** 市区町村名 */
	private String anksikucyosnnm = "";

	/** 大字通称名 */
	private String ankazatuusyonm = "";

	/** 字丁目名 */
	private String ankazacyomenm = "";

	/** 都道府県カナ */
	private String anktodofukenkn = "";

	/** 市区町村カナ */
	private String anksikucyosnkn = "";

	/** 大字通称カナ */
	private String ankazatuusyokn = "";

	/** 字丁目カナ */
	private String ankazacyomekn = "";

	// 満了予定契約画面でウェブサービス（getDataFromWebService）を呼出し、
	// 顧客取引先番号及び顧客取引先部署番号でパラメータとして
	/** 顧客取引先番号 */
	private String cuspayno;

	/** 顧客取引先部署番号 */
	private String cuspaydepno = "";

	/** 顧客フラグ */
	private String cusFlg = "";

	/**
	 * 顧客取引先番号を取得する
	 */
	public String getCuspayno() {
		return cuspayno;
	}

	/**
	 * 顧客取引先番号をセットする
	 */
	public void setCuspayno(String cuspayno) {
		this.cuspayno = cuspayno;
	}

	/**
	 * 顧客取引先部署番号を取得する
	 */
	public String getCuspaydepno() {
		return cuspaydepno;
	}

	/**
	 * 顧客取引先部署番号をセットする
	 */
	public void setCuspaydepno(String cuspaydepno) {
		this.cuspaydepno = cuspaydepno;
	}

	/**
	 * 顧客フラグを取得する
	 */
	public String getCusFlg() {
		return cusFlg;
	}

	/**
	 * 顧客フラグをセットする
	 */
	public void setCusFlg(String cusFlg) {
		this.cusFlg = cusFlg;
	}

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

	/**
	 * 住所は入力内容確認画面に表示用を取得する
	 */
	public String getKeiJuShoDsip() {
		return keiJuShoDsip;
	}

	/**
	 * 住所は入力内容確認画面に表示用をセットする
	 */
	public void setKeiJuShoDsip(String keiJuShoDsip) {
		this.keiJuShoDsip = keiJuShoDsip;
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

	/**
	 * @return 申込区分
	 */
	public String getMowuSikomiKbSelect() {
		return mowuSikomiKbSelect;
	}

	/**
	 * @param mowuSikomiKbSelect the 申込区分をセットする
	 */
	public void setMowuSikomiKbSelect(String mowuSikomiKbSelect) {
		this.mowuSikomiKbSelect = mowuSikomiKbSelect;
	}

	/**
	 * 保証人用性別区分を取得する
	 */
	public String getKojinSexKbn() {
		return kojinSexKbn;
	}

	/**
	 * 保証人用性別区分をセットする
	 */
	public void setKojinSexKbn(String kojinSexKbn) {
		this.kojinSexKbn = kojinSexKbn;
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

	/**
	 * 住所を変えます
	 * 
	 * @param addr
	 */
	public void convertAddr(A027ResponseDto02 addrBean) {
		if (addrBean != null) {
			// 物件情報登録画面で住所検索を呼び出す
			if ("A028".equals(this.getSelJuShoFlg())) {
				// 都道府県漢字地名 + 市区郡町村漢字地名 + 大字通称 + 字丁目を漢字一段目にセット
				this.sechiJuSho_N1 = StringUtil.trimAll(addrBean.getAddressNm());
				// 漢字三段目をｸﾘｱ
				this.sechiJuSho_N3 = "";
				// 勤務先住所都道府県コード
				this.hiddentoDoFuKenCd = StringUtil.trimAll(addrBean.getAnktodofukencd());

				// 勤務先住所市区町村コード
				this.hiddensikuCyosnCd = StringUtil.trimAll(addrBean.getAnksikucyosncd());

				// 勤務先住所字通称コード
				this.hiddenTuusyoCd = StringUtil.trimAll(addrBean.getAnkazatuusyocd());

				// 勤務先住所字丁目コード
				this.hiddenCyomeCd = StringUtil.trimAll(addrBean.getAnkazacyomecd());

				// お客様情報で住所検索_自営情報を呼び出す
			} else if ("1".equals(this.homeSearchFlg)) {
				// 都道府県漢字地名 + 市区郡町村漢字地名 + 大字通称 + 字丁目を漢字一段目にセット
				this.employment_address_name = StringUtil.trimAll(addrBean.getAddressNm());

				// 住所フリガナ
				this.employment_address_name_kana = StringUtil.trimAll(addrBean.getAnkTdkana());

				// 勤務先住所都道府県コード
				this.employmentPrefectureCd = StringUtil.trimAll(addrBean.getAnktodofukencd());

				// 勤務先住所市区町村コード
				this.employmentMunicipalityCd = StringUtil.trimAll(addrBean.getAnksikucyosncd());

				// 勤務先住所字通称コード
				this.employmentPopularNameCd = StringUtil.trimAll(addrBean.getAnkazatuusyocd());

				// 勤務先住所字丁目コード
				this.employmentChomeCd = StringUtil.trimAll(addrBean.getAnkazacyomecd());

				// お客様情報で住所検索_個人情報を呼び出す
			} else if ("2".equals(this.homeSearchFlg)) {
				// 都道府県漢字地名 + 市区郡町村漢字地名 + 大字通称 + 字丁目を漢字一段目にセット
				this.address_name = StringUtil.trimAll(addrBean.getAddressNm());

				// 住所フリガナ
				this.address_name_kana = StringUtil.trimAll(addrBean.getAnkTdkana());

				// 個人情報・都道府県コード
				this.individualAddressPrefectureCd = StringUtil.trimAll(addrBean.getAnktodofukencd());

				// 個人情報・市区町村コード
				this.individualAddressMunicipalityCd = StringUtil.trimAll(addrBean.getAnksikucyosncd());

				// 個人情報・字通称コード
				this.individualAddressPopularNameCd = StringUtil.trimAll(addrBean.getAnkazatuusyocd());

				// 個人情報・字丁目コード
				this.individualAddressChomeCd = StringUtil.trimAll(addrBean.getAnkazacyomecd());
				// 企業情報登録画面で住所検索を呼び出す
			} else if ("3".equals(this.homeSearchFlg)) {
				// 都道府県漢字地名 + 市区郡町村漢字地名 + 大字通称 + 字丁目を漢字一段目にセット
				this.keiJuSho_N1 = StringUtil.trimAll(addrBean.getAddressNm());
				// 住所フリガナ
				this.keiJuSho1 = StringUtil.trimAll(addrBean.getAnkTdkana());

				// 隠.都道府県コード
				this.toDoFuKenCd = StringUtil.trimAll(addrBean.getAnktodofukencd());

				// 隠.市区町村コード
				this.shikucd = StringUtil.trimAll(addrBean.getAnksikucyosncd());

				// 隠.字通称コード
				this.tuusyoCd = StringUtil.trimAll(addrBean.getAnkazatuusyocd());

				// 隠.字丁目コード
				this.cyomeCd = StringUtil.trimAll(addrBean.getAnkazacyomecd());
			} else if ("4".equals(this.homeSearchFlg)) {
				// 都道府県漢字地名 + 市区郡町村漢字地名 + 大字通称 + 字丁目を漢字一段目にセット
				this.guarantJusho = StringUtil.trimAll(addrBean.getAddressNm());
				// 住所フリガナ
				this.jushoKana = StringUtil.trimAll(addrBean.getAnkTdkana());

				// 隠.都道府県コード
				this.anktodofukencd = StringUtil.trimAll(addrBean.getAnktodofukencd());

				// 隠.市区町村コード
				this.anksikucyosncd = StringUtil.trimAll(addrBean.getAnksikucyosncd());

				// 隠.字通称コード
				this.ankazatuusyocd = StringUtil.trimAll(addrBean.getAnkazatuusyocd());

				// 隠.字丁目コード
				this.ankazacyomecd = StringUtil.trimAll(addrBean.getAnkazacyomecd());
			}
		}
	}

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
	 * 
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
	 * 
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

	/**
	 * エラー flag 0/1 true/エラーを取得する
	 */
	public String getHosyoErrFlag() {
		return hosyoErrFlag;
	}

	/**
	 * エラー flag 0/1 true/エラーをセットする
	 */
	public void setHosyoErrFlag(String hosyoErrFlag) {
		this.hosyoErrFlag = hosyoErrFlag;
	}

	/**
	 * 保証人表示フラグを取得する
	 */
	public String getHosyoShowFlg() {
		return hosyoShowFlg;
	}

	/**
	 * 保証人表示フラグをセットする
	 */
	public void setHosyoShowFlg(String hosyoShowFlg) {
		this.hosyoShowFlg = hosyoShowFlg;
	}

	/**
	 * サービス時間判断を取得する
	 */
	public String getTimeFlg() {
		return timeFlg;
	}

	/**
	 * サービス時間判断をセットする
	 */
	public void setTimeFlg(String timeFlg) {
		this.timeFlg = timeFlg;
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
		String zipNo1 = "";
		String zipNo2 = "";
		String strAnkjyusyocd = "";
		int i = 0;

		List addrList = this.getAddrList();
		if (addrList != null) {
			Iterator ite = addrList.iterator();
			while (ite.hasNext()) {
				A027ResponseDto02 objAddr = (A027ResponseDto02) ite.next();
				if (objAddr == null) {
					break;
				}
				// 住所
				if ("".equals(strKnjAdd1)) {
					strKnjAdd1 += "\"" + StringUtil.trimAll(objAddr.getAnktodofukennm()) // + " "
							+ StringUtil.trimAll(objAddr.getAnksikucyosnnm())
							+ StringUtil.trimAll(objAddr.getAnkazatuusyonm()) // + " "
							+ StringUtil.trimAll(objAddr.getAnkazacyomenm()) + "\"";
				} else {
					strKnjAdd1 += ",\"" + StringUtil.trimAll(objAddr.getAnktodofukennm()) // + " "
							+ StringUtil.trimAll(objAddr.getAnksikucyosnnm())
							+ StringUtil.trimAll(objAddr.getAnkazatuusyonm())
							+ StringUtil.trimAll(objAddr.getAnkazacyomenm()) + "\"";
				}
				// 番地以降地名
				if ("".equals(strKnjAdd2)) {
					strKnjAdd2 += "\"" + StringUtil.trimAll("") + "\"";
				} else {
					strKnjAdd2 += ",\"" + StringUtil.trimAll("") + "\"";
				}
				// 住所カナ
				if ("".equals(strAnkAdd1)) {
					strAnkAdd1 += "\"" + StringUtil.trimAll(objAddr.getAnktodofukenkn())
							+ StringUtil.trimAll(objAddr.getAnksikucyosnkn())
							+ StringUtil.trimAll(objAddr.getAnkazatuusyokn())
							+ StringUtil.trimAll(objAddr.getAnkazacyomekn()) + "\"";
				} else {
					strAnkAdd1 += ",\"" + StringUtil.trimAll(objAddr.getAnktodofukenkn())
							+ StringUtil.trimAll(objAddr.getAnksikucyosnkn())
							+ StringUtil.trimAll(objAddr.getAnkazatuusyokn())
							+ StringUtil.trimAll(objAddr.getAnkazacyomekn()) + "\"";
				}
				// 番地以降地名カナ
				if ("".equals(strAnkAdd2)) {
					strAnkAdd2 += "\"" + StringUtil.trimAll("") + "\"";
				} else {
					strAnkAdd2 += ",\"" + StringUtil.trimAll("") + "\"";
				}
				// 住所コード
				if ("".equals(strAnkjyusyocd)) {
					strAnkjyusyocd += "\"" + StringUtil.trimAll(objAddr.getAnktodofukencd())
							+ StringUtil.trimAll(objAddr.getAnksikucyosncd())
							+ StringUtil.trimAll(objAddr.getAnkazatuusyocd())
							+ StringUtil.trimAll(objAddr.getAnkazacyomecd()) + "\"";
				} else {
					strAnkjyusyocd += ",\"" + StringUtil.trimAll(objAddr.getAnktodofukencd())
							+ StringUtil.trimAll(objAddr.getAnksikucyosncd())
							+ StringUtil.trimAll(objAddr.getAnkazatuusyocd())
							+ StringUtil.trimAll(objAddr.getAnkazacyomecd()) + "\"";
				}

				// 郵便番号前3位コード
				if ("".equals(zipNo1)) {
					zipNo1 += "\"" + StringUtil.trimAll(objAddr.getZipNo1()) + "\"";
				} else {
					zipNo1 += ",\"" + StringUtil.trimAll(objAddr.getZipNo1()) + "\"";
				}
				// 郵便番号后4位コード
				if ("".equals(zipNo2)) {
					zipNo2 += "\"" + StringUtil.trimAll(objAddr.getZipNo2()) + "\"";
				} else {
					zipNo2 += ",\"" + StringUtil.trimAll(objAddr.getZipNo2()) + "\"";
				}
				this.setResultZipNo1(zipNo1);
				this.setResultZipNo2(zipNo2);
				this.setKnjAddr1(strKnjAdd1);
				this.setKnjAddr2(strKnjAdd2);
				this.setAnkAddr1(strAnkAdd1);
				this.setAnkAddr2(strAnkAdd2);
				this.setAnkjyusyocd(strAnkjyusyocd);
				objAddr.setSelectId(String.valueOf(i));
				objAddr.setDispName(StringUtil.trimAll(objAddr.getKnjTdkanji()) + "　　"
						+ StringUtil.trimAll(objAddr.getKnjSkkanji()) + "　　" + objAddr.getKnjMckanji());
				i++;
				this.setFindNum(String.valueOf(i));
			}
		}
	}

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

	/** 都道府県区分 */
	private String knjtkk1 = "";
	/** 市区町村（選択） */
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

	// 市区町村選択option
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

	public String getAnkCreatorCd() {
		return ankCreatorCd;
	}

	public void setAnkCreatorCd(String ankCreatorCd) {
		this.ankCreatorCd = ankCreatorCd;
	}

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

	// 商談状態を追加する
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

	/** 大字通称リスト. */
	private List kazatuusyo;
	/** 字丁目リスト. */
	private List kazacyome;
	/** 大字通称（選択） */
	private String kazatuusyo1 = "";
	/** 字丁目（選択） */
	private String kazacyome1 = "";

	/** 市区町村コード */
	private String sikuCyosnCd;

	/** 市区町村名 */
	private String sikuCyosnNm;

	/** 字通称名 */
	private String tuusyoNm;

	/** 字丁目名 */
	private String cyomeNm;

	private String tuusyoOption;

	private String cyomeOption;

	private String tuusyo1;

	private String cyome1;

	private List tuusyoList = new ArrayList();

	private List cyomeList = new ArrayList();

	/**
	 * @return the tuusyoNm
	 */
	public String getTuusyoNm() {
		return tuusyoNm;
	}

	/**
	 * @param tuusyoNm the tuusyoNm to set
	 */
	public void setTuusyoNm(String tuusyoNm) {
		this.tuusyoNm = tuusyoNm;
	}

	/**
	 * @return the sikuCyosnCd
	 */
	public String getSikuCyosnCd() {
		return sikuCyosnCd;
	}

	/**
	 * @param sikuCyosnCd the sikuCyosnCd to set
	 */
	public void setSikuCyosnCd(String sikuCyosnCd) {
		this.sikuCyosnCd = sikuCyosnCd;
	}

	/**
	 * @return the sikuCyosnNm
	 */
	public String getSikuCyosnNm() {
		return sikuCyosnNm;
	}

	/**
	 * @param sikuCyosnNm the sikuCyosnNm to set
	 */
	public void setSikuCyosnNm(String sikuCyosnNm) {
		this.sikuCyosnNm = sikuCyosnNm;
	}

	/**
	 * @return the tuusyoOption
	 */
	public String getTuusyoOption() {
		return tuusyoOption;
	}

	/**
	 * @param tuusyoOption the tuusyoOption to set
	 */
	public void setTuusyoOption(String tuusyoOption) {
		this.tuusyoOption = tuusyoOption;
	}

	/**
	 * @return the cyomeOption
	 */
	public String getCyomeOption() {
		return cyomeOption;
	}

	/**
	 * @param cyomeOption the cyomeOption to set
	 */
	public void setCyomeOption(String cyomeOption) {
		this.cyomeOption = cyomeOption;
	}

	/**
	 * @return the tuusyo1
	 */
	public String getTuusyo1() {
		return tuusyo1;
	}

	/**
	 * @param tuusyo1 the tuusyo1 to set
	 */
	public void setTuusyo1(String tuusyo1) {
		this.tuusyo1 = tuusyo1;
	}

	/**
	 * @return the cyome1
	 */
	public String getCyome1() {
		return cyome1;
	}

	/**
	 * @param cyome1 the cyome1 to set
	 */
	public void setCyome1(String cyome1) {
		this.cyome1 = cyome1;
	}

	/**
	 * @return the tuusyoList
	 */
	public List getTuusyoList() {
		return tuusyoList;
	}

	/**
	 * @param tuusyoList the tuusyoList to set
	 */
	public void setTuusyoList(List tuusyoList) {
		this.tuusyoList = tuusyoList;
	}

	/**
	 * @return the cyomeList
	 */
	public List getCyomeList() {
		return cyomeList;
	}

	/**
	 * @param cyomeList the cyomeList to set
	 */
	public void setCyomeList(List cyomeList) {
		this.cyomeList = cyomeList;
	}

	/**
	 * 大字通称を取得する
	 * 
	 * @return 大字通称
	 */
	public String getKazatuusyo1() {
		return kazatuusyo1;
	}

	/**
	 * 大字通称を設定する
	 */
	public void setKazatuusyo1(String kazatuusyo1) {
		this.kazatuusyo1 = kazatuusyo1;
	}

	/**
	 * 字丁目を取得する
	 * 
	 * @return 字丁目
	 */
	public String getKazacyome1() {
		return kazacyome1;
	}

	/**
	 * 字丁目を設定する
	 */
	public void setKazacyome1(String kazacyome1) {
		this.kazacyome1 = kazacyome1;
	}

	/**
	 * 大字通称を取得する
	 * 
	 * @return 大字通称
	 */
	public List getKazatuusyo() {
		return kazatuusyo;
	}

	/**
	 * 大字通称を設定する
	 */
	public void setKazatuusyo(List kazatuusyo) {
		this.kazatuusyo = kazatuusyo;
	}

	/**
	 * 字丁目を取得する
	 * 
	 * @return 字丁目
	 */
	public List getKazacyome() {
		return kazacyome;
	}

	/**
	 * 字丁目を設定する
	 */
	public void setKazacyome(List kazacyome) {
		this.kazacyome = kazacyome;
	}

	// 都道府県
	private String Prefectural = "";
	// 市区町村
	private String Municipality = "";
	// 大字通称
	private String tuusyo = "";
	// 字丁目
	private String cyome = "";

	/**
	 * @return the prefectural
	 */
	public String getPrefectural() {
		return Prefectural;
	}

	/**
	 * @param prefectural the prefectural to set
	 */
	public void setPrefectural(String prefectural) {
		Prefectural = prefectural;
	}

	/**
	 * @return the municipality
	 */
	public String getMunicipality() {
		return Municipality;
	}

	/**
	 * @param municipality the municipality to set
	 */
	public void setMunicipality(String municipality) {
		Municipality = municipality;
	}

	/**
	 * @return the tuusyo
	 */
	public String getTuusyo() {
		return tuusyo;
	}

	/**
	 * @param tuusyo the tuusyo to set
	 */
	public void setTuusyo(String tuusyo) {
		this.tuusyo = tuusyo;
	}

	/**
	 * @return the cyome
	 */
	public String getCyome() {
		return cyome;
	}

	/**
	 * @param cyome the cyome to set
	 */
	public void setCyome(String cyome) {
		this.cyome = cyome;
	}

	/**
	 * 勤務先名称漢字を取得する
	 * 
	 * @return 勤務先名称漢字
	 */
	public String getEmployment_name() {
		return employment_name;
	}

	/**
	 * 勤務先名称漢字を設定する
	 */
	public void setEmployment_name(String employment_name) {
		this.employment_name = employment_name;
	}

	/**
	 * 勤務先名称カナを取得する
	 * 
	 * @return 勤務先名称カナ
	 */
	public String getEmployment_name_kana() {
		return employment_name_kana;
	}

	/**
	 * 勤務先名称カナを設定する
	 */
	public void setEmployment_name_kana(String employment_name_kana) {
		this.employment_name_kana = employment_name_kana;
	}

	/**
	 * 勤務先電話番号01を取得する
	 * 
	 * @return 勤務先電話番号01
	 */
	public String getEmployment_tel01() {
		return employment_tel01;
	}

	/**
	 * 勤務先電話番号01を設定する
	 */
	public void setEmployment_tel01(String employment_tel01) {
		this.employment_tel01 = employment_tel01;
	}

	/**
	 * 勤務先電話番号02を取得する
	 * 
	 * @return 勤務先電話番号02
	 */
	public String getEmployment_tel02() {
		return employment_tel02;
	}

	/**
	 * 勤務先電話番号02を設定する
	 */
	public void setEmployment_tel02(String employment_tel02) {
		this.employment_tel02 = employment_tel02;
	}

	/**
	 * 勤務先電話番号03を取得する
	 * 
	 * @return 勤務先電話番号03
	 */
	public String getEmployment_tel03() {
		return employment_tel03;
	}

	/**
	 * 勤務先電話番号03を設定する
	 */
	public void setEmployment_tel03(String employment_tel03) {
		this.employment_tel03 = employment_tel03;
	}

	/**
	 * 創業年月（和暦・年号名）を取得する
	 * 
	 * @return 創業年月（和暦・年号名）
	 */
	public String getNenngowu() {
		return nenngowu;
	}

	/**
	 * 創業年月（和暦・年号名）を設定する
	 */
	public void setNenngowu(String nenngowu) {
		this.nenngowu = nenngowu;
	}

	/**
	 * 入力内容確認画面に項目「創業年月」の年号を表示するためを取得する
	 */
	public String getNenngowuNm() {
		return nenngowuNm;
	}

	/**
	 * 入力内容確認画面に項目「創業年月」の年号を表示するためをセットする
	 */
	public void setNenngowuNm(String nenngowuNm) {
		this.nenngowuNm = nenngowuNm;
	}

	/**
	 * 創業年月（年）を取得する
	 * 
	 * @return 創業年月（年）
	 */
	public String getFounded_yyyy() {
		return founded_yyyy;
	}

	/**
	 * 創業年月（年）を設定する
	 */
	public void setFounded_yyyy(String founded_yyyy) {
		this.founded_yyyy = founded_yyyy;
	}

	/**
	 * 創業年月（月）を取得する
	 * 
	 * @return 創業年月（月）
	 */
	public String getFounded_mm() {
		return founded_mm;
	}

	/**
	 * 創業年月（月）を設定する
	 */
	public void setFounded_mm(String founded_mm) {
		this.founded_mm = founded_mm;
	}

	/**
	 * 郵便番号を取得する
	 * 
	 * @return 郵便番号
	 */
	public String getEmployment_zip() {
		return employment_zip;
	}

	/**
	 * 郵便番号を設定する
	 */
	public void setEmployment_zip(String employment_zip) {
		this.employment_zip = employment_zip;
	}

	/**
	 * 郵便番号を取得する
	 * 
	 * @return 郵便番号
	 */
	public String getEmployment_zip01() {
		return employment_zip01;
	}

	/**
	 * 郵便番号を設定する
	 */
	public void setEmployment_zip01(String employment_zip01) {
		this.employment_zip01 = employment_zip01;
	}

	/**
	 * 郵便番号を取得する
	 * 
	 * @return 郵便番号
	 */
	public String getEmployment_zip02() {
		return employment_zip02;
	}

	/**
	 * 郵便番号を設定する
	 */
	public void setEmployment_zip02(String employment_zip02) {
		this.employment_zip02 = employment_zip02;
	}

	/**
	 * 住所を取得する
	 * 
	 * @return 住所
	 */
	public String getEmployment_address_name() {
		return employment_address_name;
	}

	/**
	 * 住所を設定する
	 */
	public void setEmployment_address_name(String employment_address_name) {
		this.employment_address_name = employment_address_name;
	}

	/**
	 * 番地以降を取得する
	 * 
	 * @return 番地以降
	 */
	public String getEmployment_street_address_name() {
		return employment_street_address_name;
	}

	/**
	 * 番地以降を設定する
	 */
	public void setEmployment_street_address_name(String employment_street_address_name) {
		this.employment_street_address_name = employment_street_address_name;
	}

	/**
	 * 住所_フリガナを取得する
	 * 
	 * @return 住所_フリガナ
	 */
	public String getEmployment_address_name_kana() {
		return employment_address_name_kana;
	}

	/**
	 * 住所_フリガナを設定する
	 */
	public void setEmployment_address_name_kana(String employment_address_name_kana) {
		this.employment_address_name_kana = employment_address_name_kana;
	}

	/**
	 * 番地以降_フリガナを取得する
	 * 
	 * @return 番地以降_フリガナ
	 */
	public String getEmployment_street_address_name_kana() {
		return employment_street_address_name_kana;
	}

	/**
	 * 番地以降_フリガナを設定する
	 */
	public void setEmployment_street_address_name_kana(String employment_street_address_name_kana) {
		this.employment_street_address_name_kana = employment_street_address_name_kana;
	}

	/**
	 * 申込者名（漢字）を取得する
	 * 
	 * @return 申込者名（漢字）
	 */
	public String getAcc_name() {
		return acc_name;
	}

	/**
	 * 申込者名（漢字）を設定する
	 */
	public void setAcc_name(String acc_name) {
		this.acc_name = acc_name;
	}

	/**
	 * 申込者名（カナ）を取得する
	 * 
	 * @return 申込者名（カナ）
	 */
	public String getAcc_name_kana() {
		return acc_name_kana;
	}

	/**
	 * 申込者名（カナ）を設定する
	 */
	public void setAcc_name_kana(String acc_name_kana) {
		this.acc_name_kana = acc_name_kana;
	}

	/**
	 * 設立年月を取得する
	 * 
	 * @return 設立年月
	 */
	public String getFounded_ym() {
		return founded_ym;
	}

	/**
	 * 設立年月を設定する
	 */
	public void setFounded_ym(String founded_ym) {
		this.founded_ym = founded_ym;
	}

	/**
	 * 勤務先電話番号を取得する
	 * 
	 * @return 勤務先電話番号
	 */
	public String getEmployment_tel() {
		return employment_tel;
	}

	/**
	 * 勤務先電話番号を設定する
	 */
	public void setEmployment_tel(String employment_tel) {
		this.employment_tel = employment_tel;
	}

	/**
	 * 取引先電話番号を取得する
	 * 
	 * @return 取引先電話番号
	 */
	public String getAcc_tel() {
		return acc_tel;
	}

	/**
	 * 取引先電話番号を設定する
	 */
	public void setAcc_tel(String acc_tel) {
		this.acc_tel = acc_tel;
	}

	/**
	 * 入力内容確認画面表示用を取得する
	 */
	public String getIndividualPhone() {
		return individualPhone;
	}

	/**
	 * 入力内容確認画面表示用をセットする
	 */
	public void setIndividualPhone(String individualPhone) {
		this.individualPhone = individualPhone;
	}

	/**
	 * 自宅電話01を取得する
	 * 
	 * @return 自宅電話01
	 */
	public String getIndividual_phone01() {
		return individual_phone01;
	}

	/**
	 * 自宅電話01を設定する
	 */
	public void setIndividual_phone01(String individual_phone01) {
		this.individual_phone01 = individual_phone01;
	}

	/**
	 * 自宅電話02を取得する
	 * 
	 * @return 自宅電話02
	 */
	public String getIndividual_phone02() {
		return individual_phone02;
	}

	/**
	 * 自宅電話02を設定する
	 */
	public void setIndividual_phone02(String individual_phone02) {
		this.individual_phone02 = individual_phone02;
	}

	/**
	 * 自宅電話03を取得する
	 * 
	 * @return 自宅電話03
	 */
	public String getIndividual_phone03() {
		return individual_phone03;
	}

	/**
	 * 自宅電話03を設定する
	 */
	public void setIndividual_phone03(String individual_phone03) {
		this.individual_phone03 = individual_phone03;
	}

	/**
	 * 生年月日を取得する
	 * 
	 * @return 生年月日
	 */
	public String getBirth_date() {
		return birth_date;
	}

	/**
	 * 生年月日を設定する
	 */
	public void setBirth_date(String birth_date) {
		this.birth_date = birth_date;
	}

	/**
	 * 性別漢字を取得する
	 * 
	 * @return 性別漢字
	 */
	public String getSex_name() {
		return sex_name;
	}

	/**
	 * 性別漢字を設定する
	 */
	public void setSex_name(String sex_name) {
		this.sex_name = sex_name;
	}

	/**
	 * 性別区分を取得する
	 */
	public String getSexKbn() {
		return sexKbn;
	}

	/**
	 * 性別区分をセットする
	 */
	public void setSexKbn(String sexKbn) {
		this.sexKbn = sexKbn;
	}

	/**
	 * 郵便番号を取得する
	 * 
	 * @return 郵便番号
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * 郵便番号を設定する
	 */
	public void setZip(String zip) {
		this.zip = zip;
	}

	/**
	 * 自宅住所_郵便番号01を取得する
	 * 
	 * @return 自宅住所_郵便番号01
	 */
	public String getIndividual_zip01() {
		return individual_zip01;
	}

	/**
	 * 自宅住所_郵便番号01を設定する
	 */
	public void setIndividual_zip01(String individual_zip01) {
		this.individual_zip01 = individual_zip01;
	}

	/**
	 * 自宅住所_郵便番号02を取得する
	 * 
	 * @return 自宅住所_郵便番号02
	 */
	public String getIndividual_zip02() {
		return individual_zip02;
	}

	/**
	 * 自宅住所_郵便番号02を設定する
	 */
	public void setIndividual_zip02(String individual_zip02) {
		this.individual_zip02 = individual_zip02;
	}

	/**
	 * 自宅_住所番地漢字を取得する
	 * 
	 * @return 自宅_住所番地漢字
	 */
	public String getAddress_name() {
		return address_name;
	}

	/**
	 * 自宅_住所番地漢字を設定する
	 */
	public void setAddress_name(String address_name) {
		this.address_name = address_name;
	}

	/**
	 * 自宅_住所番地カナを取得する
	 * 
	 * @return 自宅_住所番地カナ
	 */
	public String getAddress_name_kana() {
		return address_name_kana;
	}

	/**
	 * 自宅_住所番地カナを設定する
	 */
	public void setAddress_name_kana(String address_name_kana) {
		this.address_name_kana = address_name_kana;
	}

	/**
	 * 自宅_住所番地以降漢字を取得する
	 * 
	 * @return 自宅_住所番地以降漢字
	 */
	public String getStreet_address_name() {
		return street_address_name;
	}

	/**
	 * 自宅_住所番地以降漢字を設定する
	 */
	public void setStreet_address_name(String street_address_name) {
		this.street_address_name = street_address_name;
	}

	/**
	 * 自宅_住所番地以降カナを取得する
	 * 
	 * @return 自宅_住所番地以降カナ
	 */
	public String getStreet_address_name_kana() {
		return street_address_name_kana;
	}

	/**
	 * 自宅_住所番地以降カナを設定する
	 */
	public void setStreet_address_name_kana(String street_address_name_kana) {
		this.street_address_name_kana = street_address_name_kana;
	}

	/**
	 * 生年月日_年号を取得する
	 * 
	 * @return 生年月日_年号
	 */
	public String getBirth_date_nengou() {
		return birth_date_nengou;
	}

	/**
	 * 生年月日_年号を設定する
	 */
	public void setBirth_date_nengou(String birth_date_nengou) {
		this.birth_date_nengou = birth_date_nengou;
	}

	/**
	 * 入力内容確認画面に項目「生年月日」の年号を表示するためを取得する
	 */
	public String getBirthDateNengouNm() {
		return birthDateNengouNm;
	}

	/**
	 * 入力内容確認画面に項目「生年月日」の年号を表示するためをセットする
	 */
	public void setBirthDateNengouNm(String birthDateNengouNm) {
		this.birthDateNengouNm = birthDateNengouNm;
	}

	/**
	 * 隠.取引先_部署コード を取得する
	 */
	public String getDepartmentCode() {
		return departmentCode;
	}

	/**
	 * 隠.取引先_部署コード をセットする
	 */
	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	/**
	 * 隠.都道府県コード を取得する
	 */
	public String getToDoFuKenCd() {
		return toDoFuKenCd;
	}

	/**
	 * 隠.都道府県コード をセットする
	 */
	public void setToDoFuKenCd(String toDoFuKenCd) {
		this.toDoFuKenCd = toDoFuKenCd;
	}

	/**
	 * 隠.字通称コード を取得する
	 */
	public String getTuusyoCd() {
		return tuusyoCd;
	}

	/**
	 * 隠.字通称コード をセットする
	 */
	public void setTuusyoCd(String tuusyoCd) {
		this.tuusyoCd = tuusyoCd;
	}

	/**
	 * 隠.字丁目コード を取得する
	 */
	public String getCyomeCd() {
		return cyomeCd;
	}

	/**
	 * 隠.字丁目コード をセットする
	 */
	public void setCyomeCd(String cyomeCd) {
		this.cyomeCd = cyomeCd;
	}

	/**
	 * 自営店存在フラグ を取得する
	 */
	public String getJieyiExsitsFlg() {
		return jieyiExsitsFlg;
	}

	/**
	 * 自営店存在フラグ をセットする
	 */
	public void setJieyiExsitsFlg(String jieyiExsitsFlg) {
		this.jieyiExsitsFlg = jieyiExsitsFlg;
	}

	/**
	 * 法人検索フラグを取得する
	 */
	public String getHojinKensakuFlg() {
		return hojinKensakuFlg;
	}

	/**
	 * 法人検索フラグをセットする
	 */
	public void setHojinKensakuFlg(String hojinKensakuFlg) {
		this.hojinKensakuFlg = hojinKensakuFlg;
	}

	/**
	 * 法人検索するかどうかフラグを取得する
	 */
	public String getHojinKensakuDataFlg() {
		return hojinKensakuDataFlg;
	}

	/**
	 * 法人検索するかどうかフラグをセットする
	 */
	public void setHojinKensakuDataFlg(String hojinKensakuDataFlg) {
		this.hojinKensakuDataFlg = hojinKensakuDataFlg;
	}

	/**
	 * 勤務先住所都道府県コードを取得する
	 */
	public String getEmploymentPrefectureCd() {
		return employmentPrefectureCd;
	}

	/**
	 * 勤務先住所都道府県コードをセットする
	 */
	public void setEmploymentPrefectureCd(String employmentPrefectureCd) {
		this.employmentPrefectureCd = employmentPrefectureCd;
	}

	/**
	 * 勤務先住所市区町村コードを取得する
	 */
	public String getEmploymentMunicipalityCd() {
		return employmentMunicipalityCd;
	}

	/**
	 * 勤務先住所市区町村コードをセットする
	 */
	public void setEmploymentMunicipalityCd(String employmentMunicipalityCd) {
		this.employmentMunicipalityCd = employmentMunicipalityCd;
	}

	/**
	 * 勤務先住所字通称コードを取得する
	 */
	public String getEmploymentPopularNameCd() {
		return employmentPopularNameCd;
	}

	/**
	 * 勤務先住所字通称コードをセットする
	 */
	public void setEmploymentPopularNameCd(String employmentPopularNameCd) {
		this.employmentPopularNameCd = employmentPopularNameCd;
	}

	/**
	 * 勤務先住所字丁目コードを取得する
	 */
	public String getEmploymentChomeCd() {
		return employmentChomeCd;
	}

	/**
	 * 勤務先住所字丁目コードをセットする
	 */
	public void setEmploymentChomeCd(String employmentChomeCd) {
		this.employmentChomeCd = employmentChomeCd;
	}

	/**
	 * 個人情報・都道府県コードを取得する
	 */
	public String getIndividualAddressPrefectureCd() {
		return individualAddressPrefectureCd;
	}

	/**
	 * 個人情報・都道府県コードをセットする
	 */
	public void setIndividualAddressPrefectureCd(String individualAddressPrefectureCd) {
		this.individualAddressPrefectureCd = individualAddressPrefectureCd;
	}

	/**
	 * 個人情報・市区町村コード を取得する
	 */
	public String getIndividualAddressMunicipalityCd() {
		return individualAddressMunicipalityCd;
	}

	/**
	 * 個人情報・市区町村コード をセットする
	 */
	public void setIndividualAddressMunicipalityCd(String individualAddressMunicipalityCd) {
		this.individualAddressMunicipalityCd = individualAddressMunicipalityCd;
	}

	/**
	 * 個人情報・字通称コードを取得する
	 */
	public String getIndividualAddressPopularNameCd() {
		return individualAddressPopularNameCd;
	}

	/**
	 * 個人情報・字通称コードをセットする
	 */
	public void setIndividualAddressPopularNameCd(String individualAddressPopularNameCd) {
		this.individualAddressPopularNameCd = individualAddressPopularNameCd;
	}

	/**
	 * 個人情報・字丁目コードを取得する
	 */
	public String getIndividualAddressChomeCd() {
		return individualAddressChomeCd;
	}

	/**
	 * 個人情報・字丁目コードをセットする
	 */
	public void setIndividualAddressChomeCd(String individualAddressChomeCd) {
		this.individualAddressChomeCd = individualAddressChomeCd;
	}

	/**
	 * 個人情報・取引先コードを取得する
	 */
	public String getIndividualPartnersCd() {
		return individualPartnersCd;
	}

	/**
	 * 個人情報・取引先コードをセットする
	 */
	public void setIndividualPartnersCd(String individualPartnersCd) {
		this.individualPartnersCd = individualPartnersCd;
	}

	/**
	 * 個人情報・取引先_部署コードを取得する
	 */
	public String getIndividualDepartmentCode() {
		return individualDepartmentCode;
	}

	/**
	 * 個人情報・取引先_部署コードをセットする
	 */
	public void setIndividualDepartmentCode(String individualDepartmentCode) {
		this.individualDepartmentCode = individualDepartmentCode;
	}

	/**
	 * 個自営店コードを取得する
	 */
	public String getEmploymentPartnersCd() {
		return employmentPartnersCd;
	}

	/**
	 * 個自営店コードをセットする
	 */
	public void setEmploymentPartnersCd(String employmentPartnersCd) {
		this.employmentPartnersCd = employmentPartnersCd;
	}

	/**
	 * 自営店_部署コードを取得する
	 */
	public String getEmploymentDepartmentCode() {
		return employmentDepartmentCode;
	}

	/**
	 * 自営店_部署コードをセットする
	 */
	public void setEmploymentDepartmentCode(String employmentDepartmentCode) {
		this.employmentDepartmentCode = employmentDepartmentCode;
	}

	/**
	 * @return the cyomeNm
	 */
	public String getCyomeNm() {
		return cyomeNm;
	}

	/**
	 * @param cyomeNm the cyomeNm to set
	 */
	public void setCyomeNm(String cyomeNm) {
		this.cyomeNm = cyomeNm;
	}

	/**
	 * 都道府県コード を取得する
	 */
	public String getAnktodofukencd() {
		return anktodofukencd;
	}

	/**
	 * 都道府県コード をセットする
	 */
	public void setAnktodofukencd(String anktodofukencd) {
		this.anktodofukencd = anktodofukencd;
	}

	/**
	 * 市区町村コード を取得する
	 */
	public String getAnksikucyosncd() {
		return anksikucyosncd;
	}

	/**
	 * 市区町村コード をセットする
	 */
	public void setAnksikucyosncd(String anksikucyosncd) {
		this.anksikucyosncd = anksikucyosncd;
	}

	/**
	 * 大字通称コード を取得する
	 */
	public String getAnkazatuusyocd() {
		return ankazatuusyocd;
	}

	/**
	 * 大字通称コード をセットする
	 */
	public void setAnkazatuusyocd(String ankazatuusyocd) {
		this.ankazatuusyocd = ankazatuusyocd;
	}

	/**
	 * 字丁目コード を取得する
	 */
	public String getAnkazacyomecd() {
		return ankazacyomecd;
	}

	/**
	 * 字丁目コード をセットする
	 */
	public void setAnkazacyomecd(String ankazacyomecd) {
		this.ankazacyomecd = ankazacyomecd;
	}

	/**
	 * 都道府県名 を取得する
	 */
	public String getAnktodofukennm() {
		return anktodofukennm;
	}

	/**
	 * 都道府県名 をセットする
	 */
	public void setAnktodofukennm(String anktodofukennm) {
		this.anktodofukennm = anktodofukennm;
	}

	/**
	 * 市区町村名 を取得する
	 */
	public String getAnksikucyosnnm() {
		return anksikucyosnnm;
	}

	/**
	 * 市区町村名 をセットする
	 */
	public void setAnksikucyosnnm(String anksikucyosnnm) {
		this.anksikucyosnnm = anksikucyosnnm;
	}

	/**
	 * 大字通称名 を取得する
	 */
	public String getAnkazatuusyonm() {
		return ankazatuusyonm;
	}

	/**
	 * 大字通称名 をセットする
	 */
	public void setAnkazatuusyonm(String ankazatuusyonm) {
		this.ankazatuusyonm = ankazatuusyonm;
	}

	/**
	 * 字丁目名 を取得する
	 */
	public String getAnkazacyomenm() {
		return ankazacyomenm;
	}

	/**
	 * 字丁目名 をセットする
	 */
	public void setAnkazacyomenm(String ankazacyomenm) {
		this.ankazacyomenm = ankazacyomenm;
	}

	/**
	 * 都道府県カナ を取得する
	 */
	public String getAnktodofukenkn() {
		return anktodofukenkn;
	}

	/**
	 * 都道府県カナ をセットする
	 */
	public void setAnktodofukenkn(String anktodofukenkn) {
		this.anktodofukenkn = anktodofukenkn;
	}

	/**
	 * 市区町村カナ を取得する
	 */
	public String getAnksikucyosnkn() {
		return anksikucyosnkn;
	}

	/**
	 * 市区町村カナ をセットする
	 */
	public void setAnksikucyosnkn(String anksikucyosnkn) {
		this.anksikucyosnkn = anksikucyosnkn;
	}

	/**
	 * 大字通称カナ を取得する
	 */
	public String getAnkazatuusyokn() {
		return ankazatuusyokn;
	}

	/**
	 * 大字通称カナ をセットする
	 */
	public void setAnkazatuusyokn(String ankazatuusyokn) {
		this.ankazatuusyokn = ankazatuusyokn;
	}

	/**
	 * 字丁目カナ を取得する
	 */
	public String getAnkazacyomekn() {
		return ankazacyomekn;
	}

	/**
	 * 字丁目カナ をセットする
	 */
	public void setAnkazacyomekn(String ankazacyomekn) {
		this.ankazacyomekn = ankazacyomekn;
	}

	List<AppendedfileInfoType> appendList = new ArrayList<AppendedfileInfoType>();

	/**
	 * @return the appendList
	 */
	public List<AppendedfileInfoType> getAppendList() {
		return appendList;
	}

	/**
	 * @param appendList the appendList to set
	 */
	public void setAppendList(List<AppendedfileInfoType> appendList) {
		this.appendList = appendList;
	}

	List<HosyowuErrorDto> dblist_re = new ArrayList<HosyowuErrorDto>();

	/**
	 * @return the dblist_re
	 */
	public List<HosyowuErrorDto> getDblist_re() {
		return dblist_re;
	}

	/**
	 * @param dblist_re the dblist_re to set
	 */
	public void setDblist_re(List<HosyowuErrorDto> dblist_re) {
		this.dblist_re = dblist_re;
	}

	/** レベルアップ */
	private String levelupRadio;
	/** 旧契約番号 */
	private String gukeiyakuNo;
	/** 旧契約会社 */
	private String gukeiyakuKaisya;
	/** 物件金額 */
	private String bknkingaku;
	/** 料率 */
	private String leaseRate;
	/** 旧契約残高 */
	private String gukeiyakuzan;

	public String getLevelupRadio() {
		return levelupRadio;
	}

	public void setLevelupRadio(String levelupRadio) {
		this.levelupRadio = levelupRadio;
	}

	public String getGukeiyakuNo() {
		return gukeiyakuNo;
	}

	public void setGukeiyakuNo(String gukeiyakuNo) {
		this.gukeiyakuNo = gukeiyakuNo;
	}

	public String getGukeiyakuKaisya() {
		return gukeiyakuKaisya;
	}

	public void setGukeiyakuKaisya(String gukeiyakuKaisya) {
		this.gukeiyakuKaisya = gukeiyakuKaisya;
	}

	public String getBknkingaku() {
		return bknkingaku;
	}

	public void setBknkingaku(String bknkingaku) {
		this.bknkingaku = bknkingaku;
	}

	public String getLeaseRate() {
		return leaseRate;
	}

	public void setLeaseRate(String leaseRate) {
		this.leaseRate = leaseRate;
	}

	public String getGukeiyakuzan() {
		return gukeiyakuzan;
	}

	public void setGukeiyakuzan(String gukeiyakuzan) {
		this.gukeiyakuzan = gukeiyakuzan;
	}

	/** 画面旧契約会社情報欄表示フラグ */
	private String areadispFlag;
	/** 解約書PDF表示フラグ */
	private String canceldispFlag;
	/** 解約契約番号の上9桁 */
	private String cancelAnkkeino1;
	/** 解約契約番号の下2桁 */
	private String cancelAnkkeino2;
	/** 解約対象物件名 */
	private String cancelPropertyNm;
	/** 解約月額（税別） */
	private String cancelMonthAmt;
	/** 解約最終請求年月日 */
	private String cancelLastCollectYmd;
	/** 解約区分 */
	private String cancelCls;
	/** 解約備考 */
	private String cancelComment;
	/** 解約月額（税別） （表示用） */
	private String cancelMonthAmtDisp;

	/**
	 * @return the areadispFlag
	 */
	public String getAreadispFlag() {
		return areadispFlag;
	}

	/**
	 * @param areadispFlag the areadispFlag to set
	 */
	public void setAreadispFlag(String areadispFlag) {
		this.areadispFlag = areadispFlag;
	}

	/**
	 * @return the canceldispFlag
	 */
	public String getCanceldispFlag() {
		return canceldispFlag;
	}

	/**
	 * @param canceldispFlag the canceldispFlag to set
	 */
	public void setCanceldispFlag(String canceldispFlag) {
		this.canceldispFlag = canceldispFlag;
	}

	/**
	 * @return the cancelAnkkeino1
	 */
	public String getCancelAnkkeino1() {
		return cancelAnkkeino1;
	}

	/**
	 * @param cancelAnkkeino1 the cancelAnkkeino1 to set
	 */
	public void setCancelAnkkeino1(String cancelAnkkeino1) {
		this.cancelAnkkeino1 = cancelAnkkeino1;
	}

	/**
	 * @return the cancelAnkkeino2
	 */
	public String getCancelAnkkeino2() {
		return cancelAnkkeino2;
	}

	/**
	 * @param cancelAnkkeino2 the cancelAnkkeino2 to set
	 */
	public void setCancelAnkkeino2(String cancelAnkkeino2) {
		this.cancelAnkkeino2 = cancelAnkkeino2;
	}

	/**
	 * @return the cancelPropertyNm
	 */
	public String getCancelPropertyNm() {
		return cancelPropertyNm;
	}

	/**
	 * @param cancelPropertyNm the cancelPropertyNm to set
	 */
	public void setCancelPropertyNm(String cancelPropertyNm) {
		this.cancelPropertyNm = cancelPropertyNm;
	}

	/**
	 * @return the cancelMonthAmt
	 */
	public String getCancelMonthAmt() {
		return cancelMonthAmt;
	}

	/**
	 * @param cancelMonthAmt the cancelMonthAmt to set
	 */
	public void setCancelMonthAmt(String cancelMonthAmt) {
		this.cancelMonthAmt = cancelMonthAmt;
	}

	/**
	 * @return the cancelLastCollectYmd
	 */
	public String getCancelLastCollectYmd() {
		return cancelLastCollectYmd;
	}

	/**
	 * @param cancelLastCollectYmd the cancelLastCollectYmd to set
	 */
	public void setCancelLastCollectYmd(String cancelLastCollectYmd) {
		this.cancelLastCollectYmd = cancelLastCollectYmd;
	}

	/**
	 * @return the cancelCls
	 */
	public String getCancelCls() {
		return cancelCls;
	}

	/**
	 * @param cancelCls the cancelCls to set
	 */
	public void setCancelCls(String cancelCls) {
		this.cancelCls = cancelCls;
	}

	/**
	 * @return the cancelComment
	 */
	public String getCancelComment() {
		return cancelComment;
	}

	/**
	 * @param cancelComment the cancelComment to set
	 */
	public void setCancelComment(String cancelComment) {
		this.cancelComment = cancelComment;
	}

	/**
	 * @return the cancelMonthAmtDisp
	 */
	public String getCancelMonthAmtDisp() {
		return cancelMonthAmtDisp;
	}

	/**
	 * @param cancelMonthAmtDisp the cancelMonthAmtDisp to set
	 */
	public void setCancelMonthAmtDisp(String cancelMonthAmtDisp) {
		this.cancelMonthAmtDisp = cancelMonthAmtDisp;
	}

	/** 他社LU利用区分 */
	private String luotherFlg;

	/**
	 * @return the luotherFlg
	 */
	public String getLuotherFlg() {
		return luotherFlg;
	}

	/**
	 * @param luotherFlg the luotherFlg to set
	 */
	public void setLuotherFlg(String luotherFlg) {
		this.luotherFlg = luotherFlg;
	}

	/* 画面遷移フラグ（1：入力内容確認画面 ""：企業情報入力画面） */
	private String imageMark;

	/**
	 * @return the imageMark
	 */
	public String getImageMark() {
		return imageMark;
	}

	/**
	 * @param imageMark the imageMark to set
	 */
	public void setImageMark(String imageMark) {
		this.imageMark = imageMark;
	}

	/* 商品区分 (立替) */
	private String hinKbnRadio;
	/* 車両種類 (立替) */
	private String carType;

	/**
	 * @return the hinKbnRadio
	 */
	public String getHinKbnRadio() {
		return hinKbnRadio;
	}

	/**
	 * @param hinKbnRadio the hinKbnRadio to set
	 */
	public void setHinKbnRadio(String hinKbnRadio) {
		this.hinKbnRadio = hinKbnRadio;
	}

	/**
	 * @return the carType
	 */
	public String getCarType() {
		return carType;
	}

	/**
	 * @param carType the carType to set
	 */
	public void setCarType(String carType) {
		this.carType = carType;
	}

	// smartSecond/second区分
	private String smartSecondKbn;

	public String getSmartSecondKbn() {
		return smartSecondKbn;
	}

	public void setSmartSecondKbn(String smartSecondKbn) {
		this.smartSecondKbn = smartSecondKbn;
	}

}
