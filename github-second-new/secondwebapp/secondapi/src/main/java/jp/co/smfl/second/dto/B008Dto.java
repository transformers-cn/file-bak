package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： B008Dto.java (支払予定実績照会(支払日別)DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class B008Dto implements Serializable {
	
	private static final long serialVersionUID = -4055350931352862232L;
	
	/** 物件番号 */
	private String ankBushucd;
	/** 再リース回数 */
	private String numLeaseCnt;
	/** 大塚商会flag */
	private boolean otsukaFlag;
	/** 振込 */
	private String constantFurikomi = "振込";
	/** 支払手形 */
	private String constantTegata = "支払手形";
	/** リース */
	private String constantRisu = "リース";
	/** 延払 */
	private String constantNobebarai = "延払";
	/** '立替払 */
	private String constantTatekae = "立替";
	/** メンテ料他 */
	private String constantMenteryota = "メンテ料他";
	/** '相殺 */
	private String sosai = "相殺";
	/** 支払総額も他店等への支払予定額総額もゼロの場合判断 */
	private String shihagaksum_hshihagaksum;
	/** Download Flag */
	private String downloadFlag;
	/** index **/
	private Integer index;
	/** ステータス */
	private String status;
	/** 和暦支払日 */
	private String warekiShihaymd;
	/** 西暦支払日 */
	private String seyirekikshihaymd;
	/** 支払総額 */
	private String shihagaksum;
	/** 他店等への支払総額 */
	private String hshihagaksum;
	/** 支払連番号 */
	private String paykeyno;

	/** 連携データ明細一連番号 */
	private String copdtlstseriesno;

	/** 選択支払日 */
	private String selectAnkShihaymd;
	/** 選択支払日2 */
	private String selectAnkShihaymd2;
	/** 支払通知書送付情報フラグ */
	private String paymentInformFlag;
	/** CSVダウンロードモバイル利用区分 */
	private String ankMobileCsvDl;
	/** 支払情報CSVダウンロード */
	private String ankCanDLCsvPaymentplan;
	/** 種目ﾞ */
	private String yoshu;
	/** 入金先名 */
	private String paymentName;
	/** 入金先コードのストアコード */
	private String paymentCode;
	/** 支払取引先に対する入金先名 */
	private String paymentDelaName;
	/** 支払取引先に対する入金先コードのストアコード */
	private String paymentDelaCode;
	/** 支払先郵便番号 */
	private String ankzipno;
	/** 支払先名 */
	private String shihayName;
	/** サーバ更新日付 */
	private String ankSvKsnymd;
	/** 入金日 */
	private String paymentd;
	/** 手形お支払い期日:手形お支払い期日 */
	private String draftfixeddateymd;
	/** 当社住所 */
	private String ankcomjoshonm;
	/** 当社郵便番号 */
	private String ankcomzipno;
	/** お支払明細:支払取引先番号 */
	private String ankDelaHonhanCD;
	/** :支払取引先部署番号 */
	private String ankDelaBuegyCD;
	/** 支払先住所:都道府県名 */
	private String anktodofukennm;
	/** :市区町村名 */
	private String anksikucyosnnm;
	/** :大字通称名 */
	private String ankazatuusyonm;
	/** :字丁目名 */
	private String ankazacyomenm;
	/** 支払先住所番地以降漢字 */
	private String ankshihaknjjushon;
	/** お取扱店名:サプライヤ漢字名 */
	private String knjStrNamn;
	/** 契約件数 */
	private String keiyakukensu;
	/** 本店フラグ */
	private String ankMstrFlg;
	/** 検索サプライヤ本社コード */
	private String kenSplHonhanCd;
	/** 検索サプライヤ営業所コード */
	private String kenSplBuegyCd;
	/** サプライヤ営業所コード */
	private String splBuegyCd;
	/** 取扱店コード */
	private String ankStrCd;
	private String ankstrcdSpl;
	/** 個人法人区分 */
	private String ankKohokbn;
	/** 契約者名表示区分 */
	private String ankKeinamkbn;
	/** 屋号 */
	private String knjYago;
	/** お取扱店コード */
	private String toriatsukaitenCode;
	/** お取扱店名 */
	private String toriatsukaitenName;
	/** 契約者名 */
	private String knjKeinam;
	/** 契約番号 */
	private String ankKeino;
	/** 契約日 */
	private String ankKEIYAKYMD;
	/** 営業部 */
	private String ankurieigyocd;
	/** 物件 */
	private String knjsainm;
	/** 制度 */
	private String knjseido;
	/** 回数 */
	private String kaisu;
	/** 期間 */
	private String Keicnt;
	/** 期間/回数 */
	private String numKeicnt;
	/** 月額リース料 */
	private String getsugakurisuryo;
	/** 月額リース料／支払総額 */
	private String getgakfst;
	/** 入金予定額 */
	private String nyukinyoteigaku;
	/** 貴社負担 */
	private String numstrfutan;
	/** 備考 */
	private String knjBikou;
	/** 残価 */
	private String ankzanka;
	/** 保守契約区分（メンテ有無） */
	private String mfstcntckbn;
	/** 代理受領 */
	private String agencyrecV;
	/** 製造番号 */
	private String modelno;
	/** 支払先名 */
	private String paystrnamn;
	/** ユーザー名 */
	private String username;
	/** ＲＨ会社契約番号内容 */
	private String rhcompcntcnocont;
	/** 先方請求書番号 */
	private String destinvoiceno;
	/** お支払金額（税込） */
	private String shiharaikinggaku;
	/** 担当者名 */
	private String contact;
	/** 担当部店名 */
	private String knjeignamn;
	/** 連絡先電話番号 */
	private String anktelno;
	/** 振込手数料 */
	private String numFuteryo;
	/** 金融機関名 */
	private String knjGinnamN;
	/** 銀行支店名（漢字） */
	private String knjGinshinamN;
	/** 種目 */
	private String ankYoshu;
	/** 口座番号 */
	private String ankKozano;
	/** 口座名義人 */
	private String knjKozamnam;
	/** 支払方法 */
	private String ankShiHoho;
	/** 合計金額 */
	private String numTtlkin;
	/** 売上サプライヤ本社コード */
	private String ankSplHonhanCD;
	/** 売上サプライヤ営業所コード */
	private String ankSplBuegyCD;
	/** 売上サプライヤ名 */
	private String uriageSplBuegyNam;
	/** 取引種類区分 */
	private String torihikisyuruikbn;
	/** 様式番号 */
	private String yoshikino;
	/** 提携マス番号 */
	private String teikeimasubangou;
	/** SECOND取引種類区分 */
	private String sec_torihikisyuruikbn;
	/** SECOND表示様式名称 */
	private String indyoshikiname;

	public String getIndyoshikiname() {
		return indyoshikiname;
	}

	public void setIndyoshikiname(String indyoshikiname) {
		this.indyoshikiname = indyoshikiname;
	}

	public String getSec_torihikisyuruikbn() {
		return sec_torihikisyuruikbn;
	}

	public void setSec_torihikisyuruikbn(String sec_torihikisyuruikbn) {
		this.sec_torihikisyuruikbn = sec_torihikisyuruikbn;
	}

	public String getTorihikisyuruikbn() {
		return torihikisyuruikbn;
	}

	public void setTorihikisyuruikbn(String torihikisyuruikbn) {
		this.torihikisyuruikbn = torihikisyuruikbn;
	}

	public String getYoshikino() {
		return yoshikino;
	}

	public void setYoshikino(String yoshikino) {
		this.yoshikino = yoshikino;
	}

	public String getTeikeimasubangou() {
		return teikeimasubangou;
	}

	public void setTeikeimasubangou(String teikeimasubangou) {
		this.teikeimasubangou = teikeimasubangou;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getWarekiShihaymd() {
		return warekiShihaymd;
	}

	public void setWarekiShihaymd(String warekiShihaymd) {
		this.warekiShihaymd = warekiShihaymd;
	}

	public String getSeyirekikshihaymd() {
		return seyirekikshihaymd;
	}

	public void setSeyirekikshihaymd(String seyirekikshihaymd) {
		this.seyirekikshihaymd = seyirekikshihaymd;
	}

	public String getShihagaksum() {
		return shihagaksum;
	}

	public void setShihagaksum(String shihagaksum) {
		this.shihagaksum = shihagaksum;
	}

	public String getHshihagaksum() {
		return hshihagaksum;
	}

	public void setHshihagaksum(String hshihagaksum) {
		this.hshihagaksum = hshihagaksum;
	}

	public String getPaykeyno() {
		return paykeyno;
	}

	public void setPaykeyno(String paykeyno) {
		this.paykeyno = paykeyno;
	}

	public String getCopdtlstseriesno() {
		return copdtlstseriesno;
	}

	public void setCopdtlstseriesno(String copdtlstseriesno) {
		this.copdtlstseriesno = copdtlstseriesno;
	}

	public String getSelectAnkShihaymd() {
		return selectAnkShihaymd;
	}

	public void setSelectAnkShihaymd(String selectAnkShihaymd) {
		this.selectAnkShihaymd = selectAnkShihaymd;
	}

	public String getPaymentInformFlag() {
		return paymentInformFlag;
	}

	public void setPaymentInformFlag(String paymentInformFlag) {
		this.paymentInformFlag = paymentInformFlag;
	}

	public String getAnkMobileCsvDl() {
		return ankMobileCsvDl;
	}

	public void setAnkMobileCsvDl(String ankMobileCsvDl) {
		this.ankMobileCsvDl = ankMobileCsvDl;
	}

	public String getAnkCanDLCsvPaymentplan() {
		return ankCanDLCsvPaymentplan;
	}

	public void setAnkCanDLCsvPaymentplan(String ankCanDLCsvPaymentplan) {
		this.ankCanDLCsvPaymentplan = ankCanDLCsvPaymentplan;
	}

	public String getYoshu() {
		return yoshu;
	}

	public void setYoshu(String yoshu) {
		this.yoshu = yoshu;
	}

	public String getPaymentName() {
		return paymentName;
	}

	public void setPaymentName(String paymentName) {
		this.paymentName = paymentName;
	}

	public String getPaymentCode() {
		return paymentCode;
	}

	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
	}

	public String getAnkzipno() {
		return ankzipno;
	}

	public void setAnkzipno(String ankzipno) {
		this.ankzipno = ankzipno;
	}

	public String getShihayName() {
		return shihayName;
	}

	public void setShihayName(String shihayName) {
		this.shihayName = shihayName;
	}

	public String getAnkSvKsnymd() {
		return ankSvKsnymd;
	}

	public void setAnkSvKsnymd(String ankSvKsnymd) {
		this.ankSvKsnymd = ankSvKsnymd;
	}

	public String getPaymentd() {
		return paymentd;
	}

	public void setPaymentd(String paymentd) {
		this.paymentd = paymentd;
	}

	public String getDraftfixeddateymd() {
		return draftfixeddateymd;
	}

	public void setDraftfixeddateymd(String draftfixeddateymd) {
		this.draftfixeddateymd = draftfixeddateymd;
	}

	public String getAnkcomjoshonm() {
		return ankcomjoshonm;
	}

	public void setAnkcomjoshonm(String ankcomjoshonm) {
		this.ankcomjoshonm = ankcomjoshonm;
	}

	public String getAnkcomzipno() {
		return ankcomzipno;
	}

	public void setAnkcomzipno(String ankcomzipno) {
		this.ankcomzipno = ankcomzipno;
	}

	public String getAnkDelaHonhanCD() {
		return ankDelaHonhanCD;
	}

	public void setAnkDelaHonhanCD(String ankDelaHonhanCD) {
		this.ankDelaHonhanCD = ankDelaHonhanCD;
	}

	public String getAnkDelaBuegyCD() {
		return ankDelaBuegyCD;
	}

	public void setAnkDelaBuegyCD(String ankDelaBuegyCD) {
		this.ankDelaBuegyCD = ankDelaBuegyCD;
	}

	public String getAnktodofukennm() {
		return anktodofukennm;
	}

	public void setAnktodofukennm(String anktodofukennm) {
		this.anktodofukennm = anktodofukennm;
	}

	public String getAnksikucyosnnm() {
		return anksikucyosnnm;
	}

	public void setAnksikucyosnnm(String anksikucyosnnm) {
		this.anksikucyosnnm = anksikucyosnnm;
	}

	public String getAnkazatuusyonm() {
		return ankazatuusyonm;
	}

	public void setAnkazatuusyonm(String ankazatuusyonm) {
		this.ankazatuusyonm = ankazatuusyonm;
	}

	public String getAnkazacyomenm() {
		return ankazacyomenm;
	}

	public void setAnkazacyomenm(String ankazacyomenm) {
		this.ankazacyomenm = ankazacyomenm;
	}

	public String getAnkshihaknjjushon() {
		return ankshihaknjjushon;
	}

	public void setAnkshihaknjjushon(String ankshihaknjjushon) {
		this.ankshihaknjjushon = ankshihaknjjushon;
	}

	public String getKnjStrNamn() {
		return knjStrNamn;
	}

	public void setKnjStrNamn(String knjStrNamn) {
		this.knjStrNamn = knjStrNamn;
	}

	public String getKeiyakukensu() {
		return keiyakukensu;
	}

	public void setKeiyakukensu(String keiyakukensu) {
		this.keiyakukensu = keiyakukensu;
	}

	public String getAnkMstrFlg() {
		return ankMstrFlg;
	}

	public void setAnkMstrFlg(String ankMstrFlg) {
		this.ankMstrFlg = ankMstrFlg;
	}

	public String getKenSplHonhanCd() {
		return kenSplHonhanCd;
	}

	public void setKenSplHonhanCd(String kenSplHonhanCd) {
		this.kenSplHonhanCd = kenSplHonhanCd;
	}

	public String getKenSplBuegyCd() {
		return kenSplBuegyCd;
	}

	public void setKenSplBuegyCd(String kenSplBuegyCd) {
		this.kenSplBuegyCd = kenSplBuegyCd;
	}

	public String getSplBuegyCd() {
		return splBuegyCd;
	}

	public void setSplBuegyCd(String splBuegyCd) {
		this.splBuegyCd = splBuegyCd;
	}

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public String getSosai() {
		return sosai;
	}

	public void setSosai(String sosai) {
		this.sosai = sosai;
	}

	public String getAnkKohokbn() {
		return ankKohokbn;
	}

	public void setAnkKohokbn(String ankKohokbn) {
		this.ankKohokbn = ankKohokbn;
	}

	public String getAnkKeinamkbn() {
		return ankKeinamkbn;
	}

	public void setAnkKeinamkbn(String ankKeinamkbn) {
		this.ankKeinamkbn = ankKeinamkbn;
	}

	public String getKnjYago() {
		return knjYago;
	}

	public void setKnjYago(String knjYago) {
		this.knjYago = knjYago;
	}

	public String getToriatsukaitenCode() {
		return toriatsukaitenCode;
	}

	public void setToriatsukaitenCode(String toriatsukaitenCode) {
		this.toriatsukaitenCode = toriatsukaitenCode;
	}

	public String getToriatsukaitenName() {
		return toriatsukaitenName;
	}

	public void setToriatsukaitenName(String toriatsukaitenName) {
		this.toriatsukaitenName = toriatsukaitenName;
	}

	public String getKnjKeinam() {
		return knjKeinam;
	}

	public void setKnjKeinam(String knjKeinam) {
		this.knjKeinam = knjKeinam;
	}

	public String getAnkKeino() {
		return ankKeino;
	}

	public void setAnkKeino(String ankKeino) {
		this.ankKeino = ankKeino;
	}

	public String getAnkKEIYAKYMD() {
		return ankKEIYAKYMD;
	}

	public void setAnkKEIYAKYMD(String ankKEIYAKYMD) {
		this.ankKEIYAKYMD = ankKEIYAKYMD;
	}

	public String getAnkurieigyocd() {
		return ankurieigyocd;
	}

	public void setAnkurieigyocd(String ankurieigyocd) {
		this.ankurieigyocd = ankurieigyocd;
	}

	public String getKnjsainm() {
		return knjsainm;
	}

	public void setKnjsainm(String knjsainm) {
		this.knjsainm = knjsainm;
	}

	public String getKnjseido() {
		return knjseido;
	}

	public void setKnjseido(String knjseido) {
		this.knjseido = knjseido;
	}

	public String getKaisu() {
		return kaisu;
	}

	public void setKaisu(String kaisu) {
		this.kaisu = kaisu;
	}

	public String getKeicnt() {
		return Keicnt;
	}

	public void setKeicnt(String keicnt) {
		Keicnt = keicnt;
	}

	public String getNumKeicnt() {
		return numKeicnt;
	}

	public void setNumKeicnt(String numKeicnt) {
		this.numKeicnt = numKeicnt;
	}

	public String getGetsugakurisuryo() {
		return getsugakurisuryo;
	}

	public void setGetsugakurisuryo(String getsugakurisuryo) {
		this.getsugakurisuryo = getsugakurisuryo;
	}

	public String getGetgakfst() {
		return getgakfst;
	}

	public void setGetgakfst(String getgakfst) {
		this.getgakfst = getgakfst;
	}

	public String getNyukinyoteigaku() {
		return nyukinyoteigaku;
	}

	public void setNyukinyoteigaku(String nyukinyoteigaku) {
		this.nyukinyoteigaku = nyukinyoteigaku;
	}

	public String getNumstrfutan() {
		return numstrfutan;
	}

	public void setNumstrfutan(String numstrfutan) {
		this.numstrfutan = numstrfutan;
	}

	public String getKnjBikou() {
		return knjBikou;
	}

	public void setKnjBikou(String knjBikou) {
		this.knjBikou = knjBikou;
	}

	public String getAnkzanka() {
		return ankzanka;
	}

	public void setAnkzanka(String ankzanka) {
		this.ankzanka = ankzanka;
	}

	public String getMfstcntckbn() {
		return mfstcntckbn;
	}

	public void setMfstcntckbn(String mfstcntckbn) {
		this.mfstcntckbn = mfstcntckbn;
	}

	public String getAgencyrecV() {
		return agencyrecV;
	}

	public void setAgencyrecV(String agencyrecV) {
		this.agencyrecV = agencyrecV;
	}

	public String getModelno() {
		return modelno;
	}

	public void setModelno(String modelno) {
		this.modelno = modelno;
	}

	public String getPaystrnamn() {
		return paystrnamn;
	}

	public void setPaystrnamn(String paystrnamn) {
		this.paystrnamn = paystrnamn;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getRhcompcntcnocont() {
		return rhcompcntcnocont;
	}

	public void setRhcompcntcnocont(String rhcompcntcnocont) {
		this.rhcompcntcnocont = rhcompcntcnocont;
	}

	public String getDestinvoiceno() {
		return destinvoiceno;
	}

	public void setDestinvoiceno(String destinvoiceno) {
		this.destinvoiceno = destinvoiceno;
	}

	public String getShiharaikinggaku() {
		return shiharaikinggaku;
	}

	public void setShiharaikinggaku(String shiharaikinggaku) {
		this.shiharaikinggaku = shiharaikinggaku;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getKnjeignamn() {
		return knjeignamn;
	}

	public void setKnjeignamn(String knjeignamn) {
		this.knjeignamn = knjeignamn;
	}

	public String getAnktelno() {
		return anktelno;
	}

	public void setAnktelno(String anktelno) {
		this.anktelno = anktelno;
	}

	public String getNumFuteryo() {
		return numFuteryo;
	}

	public void setNumFuteryo(String numFuteryo) {
		this.numFuteryo = numFuteryo;
	}

	public String getKnjGinnamN() {
		return knjGinnamN;
	}

	public void setKnjGinnamN(String knjGinnamN) {
		this.knjGinnamN = knjGinnamN;
	}

	public String getKnjGinshinamN() {
		return knjGinshinamN;
	}

	public void setKnjGinshinamN(String knjGinshinamN) {
		this.knjGinshinamN = knjGinshinamN;
	}

	public String getAnkYoshu() {
		return ankYoshu;
	}

	public void setAnkYoshu(String ankYoshu) {
		this.ankYoshu = ankYoshu;
	}

	public String getAnkKozano() {
		return ankKozano;
	}

	public void setAnkKozano(String ankKozano) {
		this.ankKozano = ankKozano;
	}

	public String getKnjKozamnam() {
		return knjKozamnam;
	}

	public void setKnjKozamnam(String knjKozamnam) {
		this.knjKozamnam = knjKozamnam;
	}

	public String getAnkShiHoho() {
		return ankShiHoho;
	}

	public void setAnkShiHoho(String ankShiHoho) {
		this.ankShiHoho = ankShiHoho;
	}

	public String getNumTtlkin() {
		return numTtlkin;
	}

	public void setNumTtlkin(String numTtlkin) {
		this.numTtlkin = numTtlkin;
	}

	public String getAnkSplHonhanCD() {
		return ankSplHonhanCD;
	}

	public void setAnkSplHonhanCD(String ankSplHonhanCD) {
		this.ankSplHonhanCD = ankSplHonhanCD;
	}

	public String getAnkSplBuegyCD() {
		return ankSplBuegyCD;
	}

	public void setAnkSplBuegyCD(String ankSplBuegyCD) {
		this.ankSplBuegyCD = ankSplBuegyCD;
	}

	public String getDownloadFlag() {
		return downloadFlag;
	}

	public void setDownloadFlag(String downloadFlag) {
		this.downloadFlag = downloadFlag;
	}

	public String getShihagaksum_hshihagaksum() {
		return shihagaksum_hshihagaksum;
	}

	public void setShihagaksum_hshihagaksum(String shihagaksum_hshihagaksum) {
		this.shihagaksum_hshihagaksum = shihagaksum_hshihagaksum;
	}

	public String getSelectAnkShihaymd2() {
		return selectAnkShihaymd2;
	}

	public void setSelectAnkShihaymd2(String selectAnkShihaymd2) {
		this.selectAnkShihaymd2 = selectAnkShihaymd2;
	}

	public String getConstantMenteryota() {
		return constantMenteryota;
	}

	public void setConstantMenteryota(String constantMenteryota) {
		this.constantMenteryota = constantMenteryota;
	}

	public String getUriageSplBuegyNam() {
		return uriageSplBuegyNam;
	}

	public void setUriageSplBuegyNam(String uriageSplBuegyNam) {
		this.uriageSplBuegyNam = uriageSplBuegyNam;
	}

	public boolean getOtsukaFlag() {
		return otsukaFlag;
	}

	public void setOtsukaFlag(boolean otsukaFlag) {
		this.otsukaFlag = otsukaFlag;
	}

	public String getConstantFurikomi() {
		return constantFurikomi;
	}

	public void setConstantFurikomi(String constantFurikomi) {
		this.constantFurikomi = constantFurikomi;
	}

	public String getConstantTegata() {
		return constantTegata;
	}

	public void setConstantTegata(String constantTegata) {
		this.constantTegata = constantTegata;
	}

	public String getAnkBushucd() {
		return ankBushucd;
	}

	public void setAnkBushucd(String ankBushucd) {
		this.ankBushucd = ankBushucd;
	}

	public String getNumLeaseCnt() {
		return numLeaseCnt;
	}

	public void setNumLeaseCnt(String numLeaseCnt) {
		this.numLeaseCnt = numLeaseCnt;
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

	public String getPaymentDelaName() {
		return paymentDelaName;
	}

	public void setPaymentDelaName(String paymentDelaName) {
		this.paymentDelaName = paymentDelaName;
	}

	public String getPaymentDelaCode() {
		return paymentDelaCode;
	}

	public void setPaymentDelaCode(String paymentDelaCode) {
		this.paymentDelaCode = paymentDelaCode;
	}

	public String getAnkstrcdSpl() {
		return ankstrcdSpl;
	}

	public void setAnkstrcdSpl(String ankstrcdSpl) {
		this.ankstrcdSpl = ankstrcdSpl;
	}

}
