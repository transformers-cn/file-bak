package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A031VO;

/**
 * File Name: MoshikomiForm.java (ê\çûAPI)
 */
public class MoshikomiForm extends BaseSearchActionForm {

	private String storeCode;
	
	private String storeName;

	private String ankAutoFaxFlg;

	private String acc_cd;

	private String applicantNo;

	private String sumCd;

	private String hiKoKbn;

	private String hoKoZgKbn;

	private String keiNam;

	private String keiNam_N;

	private String zipNo;

	private String shikucd;

	private String keiJuSho2;

	private String keiJuSho3;

	private String ankKeiTelNoForTDB;

	private String keiTelNo1;

	private String keiTelNo2;

	private String keiTelNo3;

	private String typeSelect;

	private String stateSelect;

	private String hinCd;

	private String hinNm;

	private String kata;

	private String hinNum;

	private String makerNm;

	private String manufacturingNo;

	private String sechiKbn;

	private String sechizipNo1;

	private String sechizipNo2;

	private String sechishikucd;

	private String sechiJuShoDetail;

	private String kiKan;

	private String ketTak;

	private String knTak;

	private String soGak;

	private String nouDt;

	private String busCmt;

	private String uerId;

	private String storeUserName;

	private String ankUkehou;

	private String tdbcd;

	public String getStoreCode() {
		return storeCode;
	}

	public void setStoreCode(String storeCode) {
		this.storeCode = storeCode;
	}

	public String getAcc_cd() {
		return acc_cd;
	}

	public void setAcc_cd(String acc_cd) {
		this.acc_cd = acc_cd;
	}

	public String getAnkAutoFaxFlg() {
		return ankAutoFaxFlg;
	}

	public void setAnkAutoFaxFlg(String ankAutoFaxFlg) {
		this.ankAutoFaxFlg = ankAutoFaxFlg;
	}

	public String getAnkKeiTelNoForTDB() {
		return ankKeiTelNoForTDB;
	}

	public void setAnkKeiTelNoForTDB(String ankKeiTelNoForTDB) {
		this.ankKeiTelNoForTDB = ankKeiTelNoForTDB;
	}

	public String getAnkUkehou() {
		return ankUkehou;
	}

	public void setAnkUkehou(String ankUkehou) {
		this.ankUkehou = ankUkehou;
	}

	public String getApplicantNo() {
		return applicantNo;
	}

	public void setApplicantNo(String applicantNo) {
		this.applicantNo = applicantNo;
	}

	public String getBusCmt() {
		return busCmt;
	}

	public void setBusCmt(String busCmt) {
		this.busCmt = busCmt;
	}

	public String getHiKoKbn() {
		return hiKoKbn;
	}

	public void setHiKoKbn(String hiKoKbn) {
		this.hiKoKbn = hiKoKbn;
	}

	public String getHinCd() {
		return hinCd;
	}

	public void setHinCd(String hinCd) {
		this.hinCd = hinCd;
	}

	public String getHinNm() {
		return hinNm;
	}

	public void setHinNm(String hinNm) {
		this.hinNm = hinNm;
	}

	public String getHinNum() {
		return hinNum;
	}

	public void setHinNum(String hinNum) {
		this.hinNum = hinNum;
	}

	public String getHoKoZgKbn() {
		return hoKoZgKbn;
	}

	public void setHoKoZgKbn(String hoKoZgKbn) {
		this.hoKoZgKbn = hoKoZgKbn;
	}

	public String getKata() {
		return kata;
	}

	public void setKata(String kata) {
		this.kata = kata;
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

	public String getKetTak() {
		return ketTak;
	}

	public void setKetTak(String ketTak) {
		this.ketTak = ketTak;
	}

	public String getKiKan() {
		return kiKan;
	}

	public void setKiKan(String kiKan) {
		this.kiKan = kiKan;
	}

	public String getKnTak() {
		return knTak;
	}

	public void setKnTak(String knTak) {
		this.knTak = knTak;
	}

	public String getMakerNm() {
		return makerNm;
	}

	public void setMakerNm(String makerNm) {
		this.makerNm = makerNm;
	}

	public String getManufacturingNo() {
		return manufacturingNo;
	}

	public void setManufacturingNo(String manufacturingNo) {
		this.manufacturingNo = manufacturingNo;
	}

	public String getNouDt() {
		return nouDt;
	}

	public void setNouDt(String nouDt) {
		this.nouDt = nouDt;
	}

	public String getSechiJuShoDetail() {
		return sechiJuShoDetail;
	}

	public void setSechiJuShoDetail(String sechiJuShoDetail) {
		this.sechiJuShoDetail = sechiJuShoDetail;
	}

	public String getSechiKbn() {
		return sechiKbn;
	}

	public void setSechiKbn(String sechiKbn) {
		this.sechiKbn = sechiKbn;
	}

	public String getSechishikucd() {
		return sechishikucd;
	}

	public void setSechishikucd(String sechishikucd) {
		this.sechishikucd = sechishikucd;
	}

	public String getSechizipNo1() {
		return sechizipNo1;
	}

	public void setSechizipNo1(String sechizipNo1) {
		this.sechizipNo1 = sechizipNo1;
	}

	public String getSechizipNo2() {
		return sechizipNo2;
	}

	public void setSechizipNo2(String sechizipNo2) {
		this.sechizipNo2 = sechizipNo2;
	}

	public String getShikucd() {
		return shikucd;
	}

	public void setShikucd(String shikucd) {
		this.shikucd = shikucd;
	}

	public String getSoGak() {
		return soGak;
	}

	public void setSoGak(String soGak) {
		this.soGak = soGak;
	}

	public String getStateSelect() {
		return stateSelect;
	}

	public void setStateSelect(String stateSelect) {
		this.stateSelect = stateSelect;
	}

	public String getStoreName() {
		return storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public String getStoreUserName() {
		return storeUserName;
	}

	public void setStoreUserName(String storeUserName) {
		this.storeUserName = storeUserName;
	}

	public String getSumCd() {
		return sumCd;
	}

	public void setSumCd(String sumCd) {
		this.sumCd = sumCd;
	}

	public String getTdbcd() {
		return tdbcd;
	}

	public void setTdbcd(String tdbcd) {
		this.tdbcd = tdbcd;
	}

	public String getTypeSelect() {
		return typeSelect;
	}

	public void setTypeSelect(String typeSelect) {
		this.typeSelect = typeSelect;
	}

	public String getUerId() {
		return uerId;
	}

	public void setUerId(String uerId) {
		this.uerId = uerId;
	}

	public String getZipNo() {
		return zipNo;
	}

	public void setZipNo(String zipNo) {
		this.zipNo = zipNo;
	}

}
