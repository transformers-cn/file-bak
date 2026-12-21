package jp.co.gesc.second.valueobject;

public class SendOtsukaVo {
	
	/** シーケンス（審査結果履歴No）*/
	private int sinsaseq;
	
	/** 調査依頼管理No.*/
	private String iraino;
	
	/** 依頼先リース会社コード*/
	private String iraisaki;
	
	/** 審査結果*/
	private String kekka;
	
	/** 審査日付*/
	private String ukdate;
	
	/** 受付No*/
	private String ukeno;
	
	/** 審査結果コメント1*/
	private String coment1;
	
	/** 審査結果コメント2*/
	private String coment2;
	
	/** 審査結果コメント3*/
	private String coment3;
	
	/** 審査結果コメント4*/
	private String coment4;
	
	/** 審査結果コメント5*/
	private String coment5;
	
	/** 購入額（物件価格）*/
	private String vendamt;
	
	/** リース料（月額）*/
	private String monlamt;
	
	/** 計算指定区分*/
	private String calckbn;
	
	/** リース期間*/
	private String contmons;
	
	/** 有効期限*/
	private String kigen;
	
	/** 備考/メモ1*/
	private String bikou1;
	
	/** 備考/メモ2*/
	private String bikou2;
	
	/** 備考/メモ3*/
	private String bikou3;
	
	/** 備考/メモ4*/
	private String bikou4;
	
	/** 備考/メモ5*/
	private String bikou5;
	
	/** 備考/メモ6*/
	private String bikou6;
	
	/** 備考/メモ7*/
	private String bikou7;
	
	/** 整理番号*/
	private String seirino;
	
	/** 変更区分(1新規2変更)*/
	private String henkousn;
	
	/** (リース会社)担当部署*/
	private String tanbusnm;
	
	/** (リース会社)担当者名*/
	private String tannm;
	
	/** (リース会社）TEL*/
	private String tantel;
	
	/** リース料率 */
	private String monlrate;
	
	/** 審査結果作成日付*/
	private String createdate;
	
	/** 審査結果作成時刻*/
	private String createtime;
	
	/** 審査結果送信ステータス（0：未送信　１：送信中　２：送信済）*/
	private String sendinfostatus;
	
	/** 審査結果送信日付*/
	private String sendinfodate;
	
	/** 審査結果送信時刻*/
	private String sendinfotime;
	
	/** 審査結果受信ステータス（0：未受信　1：受信成功　2：受信失敗　9：受信エラー）*/
	private String recinfostatus;
	
	/** 審査結果受信日付*/
	private String recinfodate;
	
	/** 審査結果受信時刻*/
	private String recinfotime;

	public String getBikou1() {
		return bikou1;
	}

	public void setBikou1(String bikou1) {
		this.bikou1 = bikou1;
	}

	public String getBikou2() {
		return bikou2;
	}

	public void setBikou2(String bikou2) {
		this.bikou2 = bikou2;
	}

	public String getBikou3() {
		return bikou3;
	}

	public void setBikou3(String bikou3) {
		this.bikou3 = bikou3;
	}

	public String getBikou4() {
		return bikou4;
	}

	public void setBikou4(String bikou4) {
		this.bikou4 = bikou4;
	}

	public String getBikou5() {
		return bikou5;
	}

	public void setBikou5(String bikou5) {
		this.bikou5 = bikou5;
	}

	public String getBikou6() {
		return bikou6;
	}

	public void setBikou6(String bikou6) {
		this.bikou6 = bikou6;
	}

	public String getBikou7() {
		return bikou7;
	}

	public void setBikou7(String bikou7) {
		this.bikou7 = bikou7;
	}

	public String getCalckbn() {
		return calckbn;
	}

	public void setCalckbn(String calckbn) {
		this.calckbn = calckbn;
	}

	public String getComent1() {
		return coment1;
	}

	public void setComent1(String coment1) {
		this.coment1 = coment1;
	}

	public String getComent2() {
		return coment2;
	}

	public void setComent2(String coment2) {
		this.coment2 = coment2;
	}

	public String getComent3() {
		return coment3;
	}

	public void setComent3(String coment3) {
		this.coment3 = coment3;
	}

	public String getComent4() {
		return coment4;
	}

	public void setComent4(String coment4) {
		this.coment4 = coment4;
	}

	public String getComent5() {
		return coment5;
	}

	public void setComent5(String coment5) {
		this.coment5 = coment5;
	}

	public String getContmons() {
		return contmons;
	}

	public void setContmons(String contmons) {
		this.contmons = contmons;
	}

	public String getCreatedate() {
		return createdate;
	}

	public void setCreatedate(String createdate) {
		this.createdate = createdate;
	}

	public String getCreatetime() {
		return createtime;
	}

	public void setCreatetime(String createtime) {
		this.createtime = createtime;
	}

	public String getHenkousn() {
		return henkousn;
	}

	public void setHenkousn(String henkousn) {
		this.henkousn = henkousn;
	}

	public String getIraino() {
		return iraino;
	}

	public void setIraino(String iraino) {
		this.iraino = iraino;
	}

	public String getIraisaki() {
		return iraisaki;
	}

	public void setIraisaki(String iraisaki) {
		this.iraisaki = iraisaki;
	}

	public String getKekka() {
		return kekka;
	}

	public void setKekka(String kekka) {
		this.kekka = kekka;
	}

	public String getKigen() {
		return kigen;
	}

	public void setKigen(String kigen) {
		this.kigen = kigen;
	}

	public String getMonlamt() {
		return monlamt;
	}

	public void setMonlamt(String monlamt) {
		this.monlamt = monlamt;
	}

	public String getMonlrate() {
		return monlrate;
	}

	public void setMonlrate(String monlrate) {
		this.monlrate = monlrate;
	}

	public String getRecinfodate() {
		return recinfodate;
	}

	public void setRecinfodate(String recinfodate) {
		this.recinfodate = recinfodate;
	}

	public String getRecinfostatus() {
		return recinfostatus;
	}

	public void setRecinfostatus(String recinfostatus) {
		this.recinfostatus = recinfostatus;
	}

	public String getRecinfotime() {
		return recinfotime;
	}

	public void setRecinfotime(String recinfotime) {
		this.recinfotime = recinfotime;
	}

	public String getSeirino() {
		return seirino;
	}

	public void setSeirino(String seirino) {
		this.seirino = seirino;
	}

	public String getSendinfodate() {
		return sendinfodate;
	}

	public void setSendinfodate(String sendinfodate) {
		this.sendinfodate = sendinfodate;
	}

	public String getSendinfostatus() {
		return sendinfostatus;
	}

	public void setSendinfostatus(String sendinfostatus) {
		this.sendinfostatus = sendinfostatus;
	}

	public String getSendinfotime() {
		return sendinfotime;
	}

	public void setSendinfotime(String sendinfotime) {
		this.sendinfotime = sendinfotime;
	}

	public int getSinsaseq() {
		return sinsaseq;
	}

	public void setSinsaseq(int sinsaseq) {
		this.sinsaseq = sinsaseq;
	}

	public String getTanbusnm() {
		return tanbusnm;
	}

	public void setTanbusnm(String tanbusnm) {
		this.tanbusnm = tanbusnm;
	}

	public String getTannm() {
		return tannm;
	}

	public void setTannm(String tannm) {
		this.tannm = tannm;
	}

	public String getTantel() {
		return tantel;
	}

	public void setTantel(String tantel) {
		this.tantel = tantel;
	}

	public String getUkdate() {
		return ukdate;
	}

	public void setUkdate(String ukdate) {
		this.ukdate = ukdate;
	}

	public String getUkeno() {
		return ukeno;
	}

	public void setUkeno(String ukeno) {
		this.ukeno = ukeno;
	}

	public String getVendamt() {
		return vendamt;
	}

	public void setVendamt(String vendamt) {
		this.vendamt = vendamt;
	}
}
