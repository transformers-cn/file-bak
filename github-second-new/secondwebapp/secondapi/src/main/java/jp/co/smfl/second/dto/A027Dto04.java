package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： A027Dto04.java (ＷＥＢ申込(企業情報入力)DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class A027Dto04 implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 生年月日区分 */
	private String birthKbn;
	/** 生年月日区分名称 */
	private String birthKbnNm;

	/** 続柄区分 */
	private String tudukigaraKbn;

	/** 続柄区分名称 */
	private String tudukigaraKbnNm;

	/** 法人_続柄区分 */
	private String hojinTudukiKbn;

	/** 法人_続柄区分名称 */
	private String hojinTudukiKbnNm;

	/** 保証人区分 */
	private String guarantKbn;
	/** 保証人区分名称 */
	private String guarantKbnNm;

	/** 保証人名 */
	private String guarantNm;

	/** 保証人カナ */
	private String guarantnmKana;

	/** 電話番号01 */
	private String phoneNo01;

	/** 電話番号02 */
	private String phoneNo02;

	/** 電話番号03 */
	private String phoneNo03;

	/** 生年月日（年号） */
	private String birthNengo;

	/** 生年月日 */
	private String birthdate;

	/** 性別 */
	private String sex;

	/** 性別_区分 */
	private String kojinSexKbn;

	/** 性別_区分名称 */
	private String kojinSexKbnNm;

	/** 郵便番号01 */
	private String guarantZipcd01;

	/** 郵便番号02 */
	private String guarantZipcd02;

	/** 住所 */
	private String guarantJusho;

	/** 住所_フリガナ */
	private String jushoKana;

	/** 番地以降 */
	private String addaFjusho;

	/** 番地以降_フリガナ */
	private String addaFjushoKana;

	/** 個人_続柄 */
	private String koJinRelation;

	/** 法人呼称 */
	private String corpnameKbn = "0";

	/** 法人名 */
	private String hosyoHojin;

	/** 都道府県 */
	private String knjtdList;

	/** 都道府県区分 */
	private String knjtdKbn;

	/** 都道府県区分名称 */
	private String knjtdKbnNm;

	/** 電話番号01 */
	private String hojinTelBango01;

	/** 電話番号02 */
	private String hojinTelBango02;

	/** 電話番号03 */
	private String hojinTelBango03;

	/** 契約法人名 */
	private String sechiKbn;

	/** 法人名カナ */
	private String hosyoHojinNm;

	/** 代表電話番号01 */
	private String repphoneNo01;

	/** 代表電話番号02 */
	private String repphoneNo02;

	/** 代表電話番号03 */
	private String repphoneNo03;

	/** 住所_郵便番号01 */
	private String hojinZipcd01;

	/** 住所_郵便番号02 */
	private String hojinZipcd02;

	/** 法人_住所 */
	private String hojinJusyo;

	/** 法人_フリガナ */
	private String hojinkeiJuSho;

	/** 法人_住所_表示のみ */
	private String hojinJusyoDisp;

	/** 法人_番地以降 */
	private String hojinBachiyiko;

	/** 法人_番地以降フリガナ */
	private String hojinFurigana;

	/** 続柄 */
	private String hojinRelation;

	/** 法人名（会社名）（表示用） */
	private String keiNamDisp = "";

	/** 呼称（前・後） */
	private String hoKoZgKbn = "1";

	/** 呼称（前・後）名称 */
	private String hoKoZgKbnNm;

	/** 番地以降hidden変量 */
	private String addaFjushoHidden;

	/** 番地以降_フリガナhidden変量 */
	private String addaFjushoKanaHidden;

	/** 隠.市区町村コード（保証人） */
	private String hosyo_sikuCyosnCd;
	/** 隠.都道府県コード （保証人） */
	private String hosyo_toDoFuKenCd;
	/** 隠.字通称コード（保証人） */
	private String hosyo_tuusyoCd;
	/** 隠.字丁目コード （保証人） */
	private String hosyo_cyomeCd;

	/** 隠.市区町村コード（保証人_法人） */
	private String hosyo_sikuCyosnCd_hojin;
	/** 隠.都道府県コード （保証人_法人） */
	private String hosyo_toDoFuKenCd_hojin;
	/** 隠.字通称コード（保証人_法人） */
	private String hosyo_tuusyoCd_hojin;
	/** 隠.字丁目コード （保証人_法人） */
	private String hosyo_cyomeCd_hojin;

	/** 隠.TDBコード(保証人_法人検索) */
	private String tdbcd = "";
	/** 隠.取引先コード(保証人_法人検索) */
	private String acc_cd;
	/** 隠.取引先部署コード(保証人_法人検索) */
	private String departmentCode;
	/** 隠.ITO取引先コード(保証人_法人検索) */
	private String applicantNo;
	/** 法人検索フラグ */
	private String hojinKensakuFlg;
	/** 法人検索するかどうかフラグ */
	private String hojinKensakuDataFlg;
	/** ダンズナンバー */
	private String dunsNo;

	/**
	 * ダンズナンバー を取得する
	 */
	public String getDunsNo() {
		return dunsNo;
	}

	/**
	 * ダンズナンバー をセットする
	 */
	public void setDunsNo(String dunsNo) {
		this.dunsNo = dunsNo;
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
	 * 法人_フリガナを取得する
	 */
	public String getHojinkeiJuSho() {
		return hojinkeiJuSho;
	}

	/**
	 * 法人_フリガナをセットする
	 */
	public void setHojinkeiJuSho(String hojinkeiJuSho) {
		this.hojinkeiJuSho = hojinkeiJuSho;
	}

	/**
	 * 法人_住所_表示のみを取得する
	 */
	public String getHojinJusyoDisp() {
		return hojinJusyoDisp;
	}

	/**
	 * 法人_住所_表示のみをセットする
	 */
	public void setHojinJusyoDisp(String hojinJusyoDisp) {
		this.hojinJusyoDisp = hojinJusyoDisp;
	}

	/**
	 * 法人_番地以降を取得する
	 */
	public String getHojinBachiyiko() {
		return hojinBachiyiko;
	}

	/**
	 * 法人_番地以降をセットする
	 */
	public void setHojinBachiyiko(String hojinBachiyiko) {
		this.hojinBachiyiko = hojinBachiyiko;
	}

	/**
	 * 法人_番地以降フリガナを取得する
	 */
	public String getHojinFurigana() {
		return hojinFurigana;
	}

	/**
	 * 法人_番地以降フリガナをセットする
	 */
	public void setHojinFurigana(String hojinFurigana) {
		this.hojinFurigana = hojinFurigana;
	}

	/**
	 * 隠.TDBコード(保証人_法人検索)を取得する
	 */
	public String getTdbcd() {
		return tdbcd;
	}

	/**
	 * 隠.TDBコード(保証人_法人検索)をセットする
	 */
	public void setTdbcd(String tdbcd) {
		this.tdbcd = tdbcd;
	}

	/**
	 * 隠.取引先コード(保証人_法人検索)を取得する
	 */
	public String getAcc_cd() {
		return acc_cd;
	}

	/**
	 * 隠.取引先コード(保証人_法人検索)をセットする
	 */
	public void setAcc_cd(String acc_cd) {
		this.acc_cd = acc_cd;
	}

	/**
	 * 隠.取引先部署コード(保証人_法人検索)を取得する
	 */
	public String getDepartmentCode() {
		return departmentCode;
	}

	/**
	 * 隠.取引先部署コード(保証人_法人検索)をセットする
	 */
	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	/**
	 * 隠.ITO取引先コード(保証人_法人検索)を取得する
	 */
	public String getApplicantNo() {
		return applicantNo;
	}

	/**
	 * 隠.ITO取引先コード(保証人_法人検索)をセットする
	 */
	public void setApplicantNo(String applicantNo) {
		this.applicantNo = applicantNo;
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

	/**
	 * 隠.市区町村コード（保証人_法人）を取得する
	 */
	public String getHosyo_sikuCyosnCd_hojin() {
		return hosyo_sikuCyosnCd_hojin;
	}

	/**
	 * 隠.市区町村コード（保証人_法人）をセットする
	 */
	public void setHosyo_sikuCyosnCd_hojin(String hosyo_sikuCyosnCd_hojin) {
		this.hosyo_sikuCyosnCd_hojin = hosyo_sikuCyosnCd_hojin;
	}

	/**
	 * 隠.都道府県コード （保証人_法人）を取得する
	 */
	public String getHosyo_toDoFuKenCd_hojin() {
		return hosyo_toDoFuKenCd_hojin;
	}

	/**
	 * 隠.都道府県コード （保証人_法人）をセットする
	 */
	public void setHosyo_toDoFuKenCd_hojin(String hosyo_toDoFuKenCd_hojin) {
		this.hosyo_toDoFuKenCd_hojin = hosyo_toDoFuKenCd_hojin;
	}

	/**
	 * 隠.字通称コード（保証人_法人）を取得する
	 */
	public String getHosyo_tuusyoCd_hojin() {
		return hosyo_tuusyoCd_hojin;
	}

	/**
	 * 隠.字通称コード（保証人_法人）をセットする
	 */
	public void setHosyo_tuusyoCd_hojin(String hosyo_tuusyoCd_hojin) {
		this.hosyo_tuusyoCd_hojin = hosyo_tuusyoCd_hojin;
	}

	/**
	 * 隠.字丁目コード （保証人_法人）を取得する
	 */
	public String getHosyo_cyomeCd_hojin() {
		return hosyo_cyomeCd_hojin;
	}

	/**
	 * 隠.字丁目コード （保証人_法人）をセットする
	 */
	public void setHosyo_cyomeCd_hojin(String hosyo_cyomeCd_hojin) {
		this.hosyo_cyomeCd_hojin = hosyo_cyomeCd_hojin;
	}

	/**
	 * 法人名（会社名）（表示用）を取得する
	 */
	public String getKeiNamDisp() {
		return keiNamDisp;
	}

	/**
	 * 法人名（会社名）（表示用）をセットする
	 */
	public void setKeiNamDisp(String keiNamDisp) {
		this.keiNamDisp = keiNamDisp;
	}

	/**
	 * 呼称（前・後）を取得する
	 */
	public String getHoKoZgKbn() {
		return hoKoZgKbn;
	}

	/**
	 * 呼称（前・後）をセットする
	 */
	public void setHoKoZgKbn(String hoKoZgKbn) {
		this.hoKoZgKbn = hoKoZgKbn;
	}

	/**
	 * 保証人区分 を取得する
	 */
	public String getGuarantKbn() {
		return guarantKbn;
	}

	/**
	 * 保証人区分 をセットする
	 */
	public void setGuarantKbn(String guarantKbn) {
		this.guarantKbn = guarantKbn;
	}

	/**
	 * 保証人区分名称 を取得する
	 */
	public String getGuarantKbnNm() {
		return guarantKbnNm;
	}

	/**
	 * 保証人区分名称 をセットする
	 */
	public void setGuarantKbnNm(String guarantKbnNm) {
		this.guarantKbnNm = guarantKbnNm;
	}

	/**
	 * 保証人名を取得する
	 * 
	 * @return 保証人名
	 */
	public String getGuarantNm() {
		return guarantNm;
	}

	/**
	 * 保証人名を設定する
	 */
	public void setGuarantNm(String guarantNm) {
		this.guarantNm = guarantNm;
	}

	/**
	 * 保証人カナを取得する
	 * 
	 * @return 保証人カナ
	 */
	public String getGuarantnmKana() {
		return guarantnmKana;
	}

	/**
	 * 保証人カナを設定する
	 */
	public void setGuarantnmKana(String guarantnmKana) {
		this.guarantnmKana = guarantnmKana;
	}

	/**
	 * 生年月日（年号）を取得する
	 * 
	 * @return 生年月日（年号）
	 */
	public String getBirthNengo() {
		return birthNengo;
	}

	/**
	 * 生年月日（年号）を設定する
	 */
	public void setBirthNengo(String birthNengo) {
		this.birthNengo = birthNengo;
	}

	/**
	 * 生年月日を取得する
	 * 
	 * @return 生年月日
	 */
	public String getBirthdate() {
		return birthdate;
	}

	/**
	 * 生年月日を設定する
	 */
	public void setBirthdate(String birthdate) {
		this.birthdate = birthdate;
	}

	/**
	 * 性別を取得する
	 * 
	 * @return 性別
	 */
	public String getSex() {
		return sex;
	}

	/**
	 * 性別を設定する
	 */
	public void setSex(String sex) {
		this.sex = sex;
	}

	/**
	 * 住所を取得する
	 * 
	 * @return 住所
	 */
	public String getGuarantJusho() {
		return guarantJusho;
	}

	/**
	 * 住所を設定する
	 */
	public void setGuarantJusho(String guarantJusho) {
		this.guarantJusho = guarantJusho;
	}

	/**
	 * 住所_フリガナを取得する
	 * 
	 * @return 住所_フリガナ
	 */
	public String getJushoKana() {
		return jushoKana;
	}

	/**
	 * 住所_フリガナを設定する
	 */
	public void setJushoKana(String jushoKana) {
		this.jushoKana = jushoKana;
	}

	/**
	 * 番地以降を取得する
	 * 
	 * @return 番地以降
	 */
	public String getAddaFjusho() {
		return addaFjusho;
	}

	/**
	 * 番地以降を設定する
	 */
	public void setAddaFjusho(String addaFjusho) {
		this.addaFjusho = addaFjusho;
	}

	/**
	 * 番地以降_フリガナを取得する
	 * 
	 * @return 番地以降_フリガナ
	 */
	public String getAddaFjushoKana() {
		return addaFjushoKana;
	}

	/**
	 * 番地以降_フリガナを設定する
	 */
	public void setAddaFjushoKana(String addaFjushoKana) {
		this.addaFjushoKana = addaFjushoKana;
	}

	/**
	 * 個人_続柄を取得する
	 * 
	 * @return 個人_続柄
	 */
	public String getKoJinRelation() {
		return koJinRelation;
	}

	/**
	 * 個人_続柄を設定する
	 */
	public void setKoJinRelation(String koJinRelation) {
		this.koJinRelation = koJinRelation;
	}

	/**
	 * 法人呼称を取得する
	 * 
	 * @return 法人呼称
	 */
	public String getCorpnameKbn() {
		return corpnameKbn;
	}

	/**
	 * 法人呼称を設定する
	 */
	public void setCorpnameKbn(String corpnameKbn) {
		this.corpnameKbn = corpnameKbn;
	}

	/**
	 * 契約法人名を取得する
	 * 
	 * @return 契約法人名
	 */
	public String getSechiKbn() {
		return sechiKbn;
	}

	/**
	 * 契約法人名を設定する
	 */
	public void setSechiKbn(String sechiKbn) {
		this.sechiKbn = sechiKbn;
	}

	/**
	 * 法人名カナを取得する
	 * 
	 * @return 法人名カナ
	 */
	public String getHosyoHojinNm() {
		return hosyoHojinNm;
	}

	/**
	 * 法人名カナを設定する
	 */
	public void setHosyoHojinNm(String hosyoHojinNm) {
		this.hosyoHojinNm = hosyoHojinNm;
	}

	/**
	 * 法人_住所を取得する
	 * 
	 * @return 法人_住所
	 */
	public String getHojinJusyo() {
		return hojinJusyo;
	}

	/**
	 * 法人_住所を設定する
	 */
	public void setHojinJusyo(String hojinJusyo) {
		this.hojinJusyo = hojinJusyo;
	}

	/**
	 * 続柄を取得する
	 * 
	 * @return 続柄
	 */
	public String getHojinRelation() {
		return hojinRelation;
	}

	/**
	 * 続柄を設定する
	 */
	public void setHojinRelation(String hojinRelation) {
		this.hojinRelation = hojinRelation;
	}

	/**
	 * 法人名を取得する
	 * 
	 * @return 法人名
	 */
	public String getHosyoHojin() {
		return hosyoHojin;
	}

	/**
	 * 法人名を設定する
	 */
	public void setHosyoHojin(String hosyoHojin) {
		this.hosyoHojin = hosyoHojin;
	}

	/**
	 * 都道府県を取得する
	 * 
	 * @return 都道府県
	 */
	public String getKnjtdList() {
		return knjtdList;
	}

	/**
	 * 都道府県を設定する
	 */
	public void setKnjtdList(String knjtdList) {
		this.knjtdList = knjtdList;
	}

	/**
	 * 都道府県区分を取得する
	 */
	public String getKnjtdKbn() {
		return knjtdKbn;
	}

	/**
	 * 都道府県区分をセットする
	 */
	public void setKnjtdKbn(String knjtdKbn) {
		this.knjtdKbn = knjtdKbn;
	}

	/**
	 * 都道府県区分名称を取得する
	 */
	public String getKnjtdKbnNm() {
		return knjtdKbnNm;
	}

	/**
	 * 都道府県区分名称をセットする
	 */
	public void setKnjtdKbnNm(String knjtdKbnNm) {
		this.knjtdKbnNm = knjtdKbnNm;
	}

	/**
	 * 電話番号01を取得する
	 * 
	 * @return 電話番号01
	 */
	public String getHojinTelBango01() {
		return hojinTelBango01;
	}

	/**
	 * 電話番号01を設定する
	 */
	public void setHojinTelBango01(String hojinTelBango01) {
		this.hojinTelBango01 = hojinTelBango01;
	}

	/**
	 * 電話番号02を取得する
	 * 
	 * @return 電話番号02
	 */
	public String getHojinTelBango02() {
		return hojinTelBango02;
	}

	/**
	 * 電話番号02を設定する
	 */
	public void setHojinTelBango02(String hojinTelBango02) {
		this.hojinTelBango02 = hojinTelBango02;
	}

	/**
	 * 電話番号03を取得する
	 * 
	 * @return 電話番号03
	 */
	public String getHojinTelBango03() {
		return hojinTelBango03;
	}

	/**
	 * 電話番号03を設定する
	 */
	public void setHojinTelBango03(String hojinTelBango03) {
		this.hojinTelBango03 = hojinTelBango03;
	}

	/**
	 * 個人_電話番号01を取得する
	 * 
	 * @return 個人_ 電話番号01
	 */
	public String getPhoneNo01() {
		return phoneNo01;
	}

	/**
	 * 個人_電話番号01を設定する
	 */
	public void setPhoneNo01(String phoneNo01) {
		this.phoneNo01 = phoneNo01;
	}

	/**
	 * 個人_電話番号02を取得する
	 * 
	 * @return 個人_ 電話番号02
	 */
	public String getPhoneNo02() {
		return phoneNo02;
	}

	/**
	 * 個人_電話番号02を設定する
	 */
	public void setPhoneNo02(String phoneNo02) {
		this.phoneNo02 = phoneNo02;
	}

	/**
	 * 個人_電話番号03を取得する
	 * 
	 * @return 個人_ 電話番号03
	 */
	public String getPhoneNo03() {
		return phoneNo03;
	}

	/**
	 * 個人_電話番号03を設定する
	 */
	public void setPhoneNo03(String phoneNo03) {
		this.phoneNo03 = phoneNo03;
	}

	/**
	 * 性別_区分を取得する
	 */
	public String getKojinSexKbn() {
		return kojinSexKbn;
	}

	/**
	 * 性別_区分をセットする
	 */
	public void setKojinSexKbn(String kojinSexKbn) {
		this.kojinSexKbn = kojinSexKbn;
	}

	/**
	 * 性別_区分名称を取得する
	 */
	public String getKojinSexKbnNm() {
		return kojinSexKbnNm;
	}

	/**
	 * 性別_区分名称をセットする
	 */
	public void setKojinSexKbnNm(String kojinSexKbnNm) {
		this.kojinSexKbnNm = kojinSexKbnNm;
	}

	/**
	 * 郵便番号01を取得する
	 * 
	 * @return 郵便番号01
	 */
	public String getGuarantZipcd01() {
		return guarantZipcd01;
	}

	/**
	 * 郵便番号01を設定する
	 */
	public void setGuarantZipcd01(String guarantZipcd01) {
		this.guarantZipcd01 = guarantZipcd01;
	}

	/**
	 * 郵便番号02を取得する
	 * 
	 * @return 郵便番号02
	 */
	public String getGuarantZipcd02() {
		return guarantZipcd02;
	}

	/**
	 * 郵便番号02を設定する
	 */
	public void setGuarantZipcd02(String guarantZipcd02) {
		this.guarantZipcd02 = guarantZipcd02;
	}

	/**
	 * @return the addaFjushoHidden
	 */
	public String getAddaFjushoHidden() {
		return addaFjushoHidden;
	}

	/**
	 * @param addaFjushoHidden the addaFjushoHidden to set
	 */
	public void setAddaFjushoHidden(String addaFjushoHidden) {
		this.addaFjushoHidden = addaFjushoHidden;
	}

	/**
	 * @return the addaFjushoKanaHidden
	 */
	public String getAddaFjushoKanaHidden() {
		return addaFjushoKanaHidden;
	}

	/**
	 * @param addaFjushoKanaHidden the addaFjushoKanaHidden to set
	 */
	public void setAddaFjushoKanaHidden(String addaFjushoKanaHidden) {
		this.addaFjushoKanaHidden = addaFjushoKanaHidden;
	}

	/**
	 * 代表電話番号01を取得する
	 * 
	 * @return 代表電話番号01
	 */
	public String getRepphoneNo01() {
		return repphoneNo01;
	}

	/**
	 * 代表電話番号01を設定する
	 */
	public void setRepphoneNo01(String repphoneNo01) {
		this.repphoneNo01 = repphoneNo01;
	}

	/**
	 * 代表電話番号02を取得する
	 * 
	 * @return 代表電話番号02
	 */
	public String getRepphoneNo02() {
		return repphoneNo02;
	}

	/**
	 * 代表電話番号02を設定する
	 */
	public void setRepphoneNo02(String repphoneNo02) {
		this.repphoneNo02 = repphoneNo02;
	}

	/**
	 * 代表電話番号03を取得する
	 * 
	 * @return 代表電話番号03
	 */
	public String getRepphoneNo03() {
		return repphoneNo03;
	}

	/**
	 * 代表電話番号03を設定する
	 */
	public void setRepphoneNo03(String repphoneNo03) {
		this.repphoneNo03 = repphoneNo03;
	}

	/**
	 * 住所_郵便番号01を取得する
	 * 
	 * @return 住所_郵便番号01
	 */
	public String getHojinZipcd01() {
		return hojinZipcd01;
	}

	/**
	 * 住所_郵便番号01を設定する
	 */
	public void setHojinZipcd01(String hojinZipcd01) {
		this.hojinZipcd01 = hojinZipcd01;
	}

	/**
	 * 住所_郵便番号02を取得する
	 * 
	 * @return 住所_郵便番号02
	 */
	public String getHojinZipcd02() {
		return hojinZipcd02;
	}

	/**
	 * 住所_郵便番号02を設定する
	 */
	public void setHojinZipcd02(String hojinZipcd02) {
		this.hojinZipcd02 = hojinZipcd02;
	}

	/**
	 * 生年月日区分名称を取得する
	 */
	public String getBirthKbnNm() {
		return birthKbnNm;
	}

	/**
	 * 生年月日区分名称をセットする
	 */
	public void setBirthKbnNm(String birthKbnNm) {
		this.birthKbnNm = birthKbnNm;
	}

	/**
	 * 生年月日区分を取得する
	 */
	public String getBirthKbn() {
		return birthKbn;
	}

	/**
	 * 生年月日区分をセットする
	 */
	public void setBirthKbn(String birthKbn) {
		this.birthKbn = birthKbn;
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
	 * 続柄区分名称を取得する
	 */
	public String getTudukigaraKbnNm() {
		return tudukigaraKbnNm;
	}

	/**
	 * 続柄区分名称をセットする
	 */
	public void setTudukigaraKbnNm(String tudukigaraKbnNm) {
		this.tudukigaraKbnNm = tudukigaraKbnNm;
	}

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
	 * 法人_続柄区分名称を取得する
	 */
	public String getHojinTudukiKbnNm() {
		return hojinTudukiKbnNm;
	}

	/**
	 * 法人_続柄区分名称をセットする
	 */
	public void setHojinTudukiKbnNm(String hojinTudukiKbnNm) {
		this.hojinTudukiKbnNm = hojinTudukiKbnNm;
	}

	/**
	 * 呼称（前・後）名称を取得する
	 */
	public String getHoKoZgKbnNm() {
		return hoKoZgKbnNm;
	}

	/**
	 * 呼称（前・後）名称をセットする
	 */
	public void setHoKoZgKbnNm(String hoKoZgKbnNm) {
		this.hoKoZgKbnNm = hoKoZgKbnNm;
	}

}