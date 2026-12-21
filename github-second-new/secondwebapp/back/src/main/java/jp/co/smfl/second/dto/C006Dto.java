package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： C006Dto.java (CSVダウンロード)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class C006Dto implements Serializable {

	private static final long serialVersionUID = 5997502572955719431L;
	/** 検索用完了予定月 */
	private String kanryoNengetsu;
	/** 参照範囲区分 */
	private String ankRange;
	/** 社内社外区分 */
	private String sanyoAgent;
	/** 画面.サプライヤ本社コード */
	private String pageSplHonhanCd;
	/** 画面.グループコード */
	private String pageGroupCd;
	/** 画面.サプライヤ営業所コード */
	private String pageSplbuegyCd;
	/** 画面.受付日From */
	private String pageMosymdFr;
	/** 画面.受付日To */
	private String pageMosymdTo;
	/** 画面.入金日Fr */
	private String pagePaymentdFr;
	/** 画面.入金日To */
	private String pagePaymentdTo;
	/** サプライヤグループコード */
	private String anksplgrpCd;
	/** サプライヤ本社コード */
	private String anksplhonhanCd;
	/** サプライヤ営業所コード */
	private String anksplbuegyCd;
	/** サプライヤグループ名 */
	private String anksplgrpNm;
	/** サプライヤ本社名 */
	private String anksplhonhanNm;
	/** サプライヤ営業所名 */
	private String anksplbuegyNm;
	/** 入金日From */
	private String paymentdFrom;
	/** 入金日To */
	private String paymentdTo;
	/** 受付日 */
	private String ankmosymd;
	/** 申\込者名 */
	private String Knjmoskana;
	/** ステータス */
	private String anksts;
	/** 取組条件 */
	private String torikumi;
	/** 承認番号 */
	private String aplno;
	/** 案件担当者名 */
	private String knjeigyouserNm;
	/** 制度 */
	private String knjseido;
	/** 商品名 */
	private String knjhinNAM;
	/** 数量 */
	private String propertyNum;
	/** 金額/支払総額 */
	private String numsogak;
	/** 期間(ヶ月)/回数 */
	private String collecttimes;
	/** 販売店名 */
	private String dealerNm;
	/** 供給先名１ */
	private String supplyNm1;
	/** 供給先名２ */
	private String supplyNm2;

	/** 契約者名 */
	private String knjkeinam;
	/** 契約番号 */
	private String ankkeino;
	/** 契約日 */
	private String ankkeiymd;
	/** 営業部 */
	private String ankkeieigCd;
	/** 物件 */
	private String knjbushukjNm;
	/** 回数 */
	private String cnt;
	/** 期間 */
	private String numkikan;
	/** 月額リース料(税抜) */
	private String nummonthamtlease;
	/** 支払総額 */
	private String anknumsogak;
	/** 入金予定額 */
	private String nyukinyoteigaku;
	/** 手数料等（税込） */
	private String amt_taxin;
	/** 他店等への支払予定額（税込） */
	private String numHShihagak;
	/** 貴社負担 */
	private String numstrfutan;
	/** 備考 */
	private String knjbikou;
	/** 残価 */
	private String balance;
	/** 保守契約区分（メンテ有無） */
	private String mfstcntckbnMntpre;
	/** 代理受領 */
	private String agencyrecv;
	/** 製造番号 */
	private String modelno;
	/** 支払方法 */
	private String ankshihoho;
	/** 個人法人区分 */
	private String ankkohokbn;
	/** 契約者名表示区分 */
	private String ankkeinamkbn;
	/** 屋号 */
	private String knjyago;
	/** サーバ更新日付 */
	private String anksvksnymd;
	/** サプライヤ名 */
	private String supplierName;
	/** 期間／回数 */
	private String numkeicnt;
	/** 月額リース料／支払総額 */
	private String getgakfst;
	/** リース */
	private String constantRisu = "リース";
	/** 延払 */
	private String constantNobebarai = "延払";
	/** '立替払 */
	private String constantTatekae = "立替";

	public String getAnksvksnymd() {
		return anksvksnymd;
	}

	public void setAnksvksnymd(String anksvksnymd) {
		this.anksvksnymd = anksvksnymd;
	}

	public String getKnjyago() {
		return knjyago;
	}

	public void setKnjyago(String knjyago) {
		this.knjyago = knjyago;
	}

	public String getAnkkohokbn() {
		return ankkohokbn;
	}

	public void setAnkkohokbn(String ankkohokbn) {
		this.ankkohokbn = ankkohokbn;
	}

	public String getAnkkeinamkbn() {
		return ankkeinamkbn;
	}

	public void setAnkkeinamkbn(String ankkeinamkbn) {
		this.ankkeinamkbn = ankkeinamkbn;
	}

	public String getAnkRange() {
		return ankRange;
	}

	public void setAnkRange(String ankRange) {
		this.ankRange = ankRange;
	}

	public String getSanyoAgent() {
		return sanyoAgent;
	}

	public void setSanyoAgent(String sanyoAgent) {
		this.sanyoAgent = sanyoAgent;
	}

	public String getPageSplHonhanCd() {
		return pageSplHonhanCd;
	}

	public void setPageSplHonhanCd(String pageSplHonhanCd) {
		this.pageSplHonhanCd = pageSplHonhanCd;
	}

	public String getPageGroupCd() {
		return pageGroupCd;
	}

	public void setPageGroupCd(String pageGroupCd) {
		this.pageGroupCd = pageGroupCd;
	}

	public String getPageSplbuegyCd() {
		return pageSplbuegyCd;
	}

	public void setPageSplbuegyCd(String pageSplbuegyCd) {
		this.pageSplbuegyCd = pageSplbuegyCd;
	}

	public String getPageMosymdFr() {
		return pageMosymdFr;
	}

	public void setPageMosymdFr(String pageMosymdFr) {
		this.pageMosymdFr = pageMosymdFr;
	}

	public String getPageMosymdTo() {
		return pageMosymdTo;
	}

	public void setPageMosymdTo(String pageMosymdTo) {
		this.pageMosymdTo = pageMosymdTo;
	}

	public String getPagePaymentdFr() {
		return pagePaymentdFr;
	}

	public void setPagePaymentdFr(String pagePaymentdFr) {
		this.pagePaymentdFr = pagePaymentdFr;
	}

	public String getPagePaymentdTo() {
		return pagePaymentdTo;
	}

	public void setPagePaymentdTo(String pagePaymentdTo) {
		this.pagePaymentdTo = pagePaymentdTo;
	}

	public String getAnkmosymd() {
		return ankmosymd;
	}

	public void setAnkmosymd(String ankmosymd) {
		this.ankmosymd = ankmosymd;
	}

	public String getKnjmoskana() {
		return Knjmoskana;
	}

	public void setKnjmoskana(String knjmoskana) {
		Knjmoskana = knjmoskana;
	}

	public String getAnksts() {
		return anksts;
	}

	public void setAnksts(String anksts) {
		this.anksts = anksts;
	}

	public String getTorikumi() {
		return torikumi;
	}

	public void setTorikumi(String torikumi) {
		this.torikumi = torikumi;
	}

	public String getAplno() {
		return aplno;
	}

	public void setAplno(String aplno) {
		this.aplno = aplno;
	}

	public String getKnjeigyouserNm() {
		return knjeigyouserNm;
	}

	public void setKnjeigyouserNm(String knjeigyouserNm) {
		this.knjeigyouserNm = knjeigyouserNm;
	}

	public String getKnjseido() {
		return knjseido;
	}

	public void setKnjseido(String knjseido) {
		this.knjseido = knjseido;
	}

	public String getKnjhinNAM() {
		return knjhinNAM;
	}

	public void setKnjhinNAM(String knjhinNAM) {
		this.knjhinNAM = knjhinNAM;
	}

	public String getPropertyNum() {
		return propertyNum;
	}

	public void setPropertyNum(String propertyNum) {
		this.propertyNum = propertyNum;
	}

	public String getNumsogak() {
		return numsogak;
	}

	public void setNumsogak(String numsogak) {
		this.numsogak = numsogak;
	}

	public String getCollecttimes() {
		return collecttimes;
	}

	public void setCollecttimes(String collecttimes) {
		this.collecttimes = collecttimes;
	}

	public String getDealerNm() {
		return dealerNm;
	}

	public void setDealerNm(String dealerNm) {
		this.dealerNm = dealerNm;
	}

	public String getSupplyNm1() {
		return supplyNm1;
	}

	public void setSupplyNm1(String supplyNm1) {
		this.supplyNm1 = supplyNm1;
	}

	public String getSupplyNm2() {
		return supplyNm2;
	}

	public void setSupplyNm2(String supplyNm2) {
		this.supplyNm2 = supplyNm2;
	}

	public String getKnjkeinam() {
		return knjkeinam;
	}

	public void setKnjkeinam(String knjkeinam) {
		this.knjkeinam = knjkeinam;
	}

	public String getAnkkeino() {
		return ankkeino;
	}

	public void setAnkkeino(String ankkeino) {
		this.ankkeino = ankkeino;
	}

	public String getAnkkeiymd() {
		return ankkeiymd;
	}

	public void setAnkkeiymd(String ankkeiymd) {
		this.ankkeiymd = ankkeiymd;
	}

	public String getAnkkeieigCd() {
		return ankkeieigCd;
	}

	public void setAnkkeieigCd(String ankkeieigCd) {
		this.ankkeieigCd = ankkeieigCd;
	}

	public String getKnjbushukjNm() {
		return knjbushukjNm;
	}

	public void setKnjbushukjNm(String knjbushukjNm) {
		this.knjbushukjNm = knjbushukjNm;
	}

	public String getCnt() {
		return cnt;
	}

	public void setCnt(String cnt) {
		this.cnt = cnt;
	}

	public String getNumkikan() {
		return numkikan;
	}

	public void setNumkikan(String numkikan) {
		this.numkikan = numkikan;
	}

	public String getNummonthamtlease() {
		return nummonthamtlease;
	}

	public void setNummonthamtlease(String nummonthamtlease) {
		this.nummonthamtlease = nummonthamtlease;
	}

	public String getAnknumsogak() {
		return anknumsogak;
	}

	public void setAnknumsogak(String anknumsogak) {
		this.anknumsogak = anknumsogak;
	}

	public String getNyukinyoteigaku() {
		return nyukinyoteigaku;
	}

	public void setNyukinyoteigaku(String nyukinyoteigaku) {
		this.nyukinyoteigaku = nyukinyoteigaku;
	}

	public String getAmt_taxin() {
		return amt_taxin;
	}

	public void setAmt_taxin(String amt_taxin) {
		this.amt_taxin = amt_taxin;
	}

	public String getNumHShihagak() {
		return numHShihagak;
	}

	public void setNumHShihagak(String numHShihagak) {
		this.numHShihagak = numHShihagak;
	}

	public String getNumstrfutan() {
		return numstrfutan;
	}

	public void setNumstrfutan(String numstrfutan) {
		this.numstrfutan = numstrfutan;
	}

	public String getKnjbikou() {
		return knjbikou;
	}

	public void setKnjbikou(String knjbikou) {
		this.knjbikou = knjbikou;
	}

	public String getBalance() {
		return balance;
	}

	public void setBalance(String balance) {
		this.balance = balance;
	}

	public String getMfstcntckbnMntpre() {
		return mfstcntckbnMntpre;
	}

	public void setMfstcntckbnMntpre(String mfstcntckbnMntpre) {
		this.mfstcntckbnMntpre = mfstcntckbnMntpre;
	}

	public String getAgencyrecv() {
		return agencyrecv;
	}

	public void setAgencyrecv(String agencyrecv) {
		this.agencyrecv = agencyrecv;
	}

	public String getModelno() {
		return modelno;
	}

	public void setModelno(String modelno) {
		this.modelno = modelno;
	}

	public String getAnkshihoho() {
		return ankshihoho;
	}

	public void setAnkshihoho(String ankshihoho) {
		this.ankshihoho = ankshihoho;
	}

	public String getAnksplgrpCd() {
		return anksplgrpCd;
	}

	public void setAnksplgrpCd(String anksplgrpCd) {
		this.anksplgrpCd = anksplgrpCd;
	}

	public String getAnksplhonhanCd() {
		return anksplhonhanCd;
	}

	public void setAnksplhonhanCd(String anksplhonhanCd) {
		this.anksplhonhanCd = anksplhonhanCd;
	}

	public String getAnksplbuegyCd() {
		return anksplbuegyCd;
	}

	public void setAnksplbuegyCd(String anksplbuegyCd) {
		this.anksplbuegyCd = anksplbuegyCd;
	}

	public String getPaymentdFrom() {
		return paymentdFrom;
	}

	public void setPaymentdFrom(String paymentdFrom) {
		this.paymentdFrom = paymentdFrom;
	}

	public String getPaymentdTo() {
		return paymentdTo;
	}

	public void setPaymentdTo(String paymentdTo) {
		this.paymentdTo = paymentdTo;
	}

	public String getAnksplgrpNm() {
		return anksplgrpNm;
	}

	public void setAnksplgrpNm(String anksplgrpNm) {
		this.anksplgrpNm = anksplgrpNm;
	}

	public String getAnksplhonhanNm() {
		return anksplhonhanNm;
	}

	public void setAnksplhonhanNm(String anksplhonhanNm) {
		this.anksplhonhanNm = anksplhonhanNm;
	}

	public String getAnksplbuegyNm() {
		return anksplbuegyNm;
	}

	public void setAnksplbuegyNm(String anksplbuegyNm) {
		this.anksplbuegyNm = anksplbuegyNm;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getNumkeicnt() {
		return numkeicnt;
	}

	public void setNumkeicnt(String numkeicnt) {
		this.numkeicnt = numkeicnt;
	}

	public String getGetgakfst() {
		return getgakfst;
	}

	public void setGetgakfst(String getgakfst) {
		this.getgakfst = getgakfst;
	}

	public String getConstantRisu() {
		return constantRisu;
	}

	public void setConstantRisu(String constantRisu) {
		this.constantRisu = constantRisu;
	}

	public String getConstantNobebarai() {
		return constantNobebarai;
	}

	public void setConstantNobebarai(String constantNobebarai) {
		this.constantNobebarai = constantNobebarai;
	}

	public String getConstantTatekae() {
		return constantTatekae;
	}

	public void setConstantTatekae(String constantTatekae) {
		this.constantTatekae = constantTatekae;
	}

	public String getKanryoNengetsu() {
		return kanryoNengetsu;
	}

	public void setKanryoNengetsu(String kanryoNengetsu) {
		this.kanryoNengetsu = kanryoNengetsu;
	}

	/* 電子注文区分 */
	private String digitalorderfileFlag;

	/**
	 * @return the digitalorderfileFlag
	 */
	public String getDigitalorderfileFlag() {
		return digitalorderfileFlag;
	}

	/**
	 * @param digitalorderfileFlag the digitalorderfileFlag to set
	 */
	public void setDigitalorderfileFlag(String digitalorderfileFlag) {
		this.digitalorderfileFlag = digitalorderfileFlag;
	}
}
