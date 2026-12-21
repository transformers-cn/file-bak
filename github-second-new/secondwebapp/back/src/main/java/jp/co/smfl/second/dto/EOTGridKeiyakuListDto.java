package jp.co.smfl.second.dto;

import java.io.Serializable;
import java.util.List;

/**
 * 概要： EOTGridKeiyakuListDTO.java (満了予定契約)
 * 作成者： wd807033
 * 作成日: 2026/09/14
 * 変更履歴： 
 *   2026/09/14 wd807033 新規作成
 * 
 */
public class EOTGridKeiyakuListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * ステータス
	 */
	private String anksts_a;

	/**
	 * 契約番号
	 */
	private String ankkeino;

	/**
	 * 契約者名
	 */
	private String knjkeinam;

	/**
	 * 代表物件名
	 */
	private String knjhinnam;

	/**
	 * 所在地
	 */
	private String knjjusho;

	/**
	 * 月額リース料
	 */
	private String numgetgak;

	/**
	 * 契約回数
	 */
	private String numkeicnt;

	/**
	 * 想定残高
	 */
	private String numsotzango;

	/**
	 * 完了年月
	 */
	private String ankkanym;

	/**
	 * 支払日
	 */
	private String ankshihabi;

	/**
	 * 取引先CD
	 */
	private String ankkokno;

	/**
	 * 業務区分
	 */
	private String ankgkbn;

	/**
	 * 解約フラグ
	 */
	private String closeflg;

	/**
	 * 税率区分
	 */
	private String taxkbn;

	/**
	 * 満了日
	 */
	private String ankmanriobi;

	/**
	 * 満了日指定
	 */
	private String manriobishitei;

	/**
	 * 相手先契約営業部コード
	 */
	private String ankakeieigcd;

	/**
	 * 相手先契約番号
	 */
	private String ankakeino;

	/**
	 * 個人法人区分
	 */
	private String ankkohokbn;

	/**
	 * 契約者名表示区分
	 */
	private String ankkeinamkbn;

	/**
	 * 屋号
	 */
	private String knjyago;

	/**
	 * ストアコード
	 */
	private String ankstrcd;

	/**
	 * 物件情報リスト
	 */
	private List<EOTGridBukkennListDto> eotGridBukkennList;

	/**
	 * 契約日
	 */
	private String ankkeiymd;
	/**
	 * 法人名カナ
	 */
	private String anktkkana;

	/**
	 * 法人名漢字
	 */
	private String knjtkkanji;

	/**
	 * 法人電話番号
	 */
	private String anktelno;

	/**
	 * 整理番号
	 */
	private String aplNo;

	/** 再リース回数 */
	private String numLeaseCnt;

	// ITO機種コ－ド
	private String itoModelCd;

	public String getItoModelCd() {
		return itoModelCd;
	}

	public void setItoModelCd(String itoModelCd) {
		this.itoModelCd = itoModelCd;
	}

	/**
	 * ITO機種コ－ド取得契約番号
	 */
	private String itoAnkkeino;

	public String getItoAnkkeino() {
		return itoAnkkeino;
	}

	public void setItoAnkkeino(String itoAnkkeino) {
		this.itoAnkkeino = itoAnkkeino;
	}

	/** サプライヤ営業所コード */
	private String storeeigyocd;
	private String storenm;
	private String autofaxflg;
	private String partnerscd;
	private String applicantno;
	private String storehqcd;
	private String gaibutantoucd;
	private String workdeptkanjinm;
	private String repkananm;
	private String repnm;
	private String estdt;
	private String capital;
	private String annualsales;
	private String deliveryscheduledt;
	private String secondcomment;
	private String aplcomment;
	private String rcptmean;
	private String rcptdt;
	private String rcpttm;
	private String tdbcd;
	private String propertynm;
	private String propertymodel;
	private String propertynum;
	private String makernm;
	private String manufacturingno;
	private String instalationplacecls;
	private String instalationpostalcd;
	private String instalationmunicipalitycd;
	private String instalationlocaiondetailnm;
	private String prpapldt;
	private String prpapltm;
	private String keinam;
	private String keinamn;
	private String syozaitiisitana;
	private String keiJuSho;
	private String keiJuSho1 = "";
	private String KeiJuSho2 = "";
	private String KeiJuSho3 = "";
	private String keitelno1;
	private String hikokbn;
	private String hokozgkbn;
	private String zipno;
	/** 都道府県コード */
	private String toDoFuKenCd;
	/** 市区町村コード */
	private String sikuCyosnCd;
	/** 字通称コード */
	private String tuusyoCd;
	/** 字丁目コード */
	private String cyomeCd;
	private String ankhonsyacd;
	private String strTanCd;
	private String KeiJuSho_N1;

	/**
	 * ユーザＩＤ
	 */
	private String ankUserID;
	/**
	 * ユーザ名
	 */
	private String knjUserName;
	/**
	 * 送信時間
	 */
	private String sendTime;
	/**
	 * ストアコード
	 */
	private String ankStrCd;

	/**
	 * CSM error flag 9:業務異常が発生する場合/1:システムエラー発生する場合/91:data not exist
	 */
	private String csmErrFlag = "";

	public String getCsmErrFlag() {
		return csmErrFlag;
	}

	public void setCsmErrFlag(String csmErrFlag) {
		this.csmErrFlag = csmErrFlag;
	}

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public String getAnkUserID() {
		return ankUserID;
	}

	public void setAnkUserID(String ankUserID) {
		this.ankUserID = ankUserID;
	}

	public String getKnjUserName() {
		return knjUserName;
	}

	public void setKnjUserName(String knjUserName) {
		this.knjUserName = knjUserName;
	}

	public String getSendTime() {
		return sendTime;
	}

	public void setSendTime(String sendTime) {
		this.sendTime = sendTime;
	}

	public String getStrTanCd() {
		return strTanCd;
	}

	public void setStrTanCd(String strTanCd) {
		this.strTanCd = strTanCd;
	}

	public String getPrpapldt() {
		return prpapldt;
	}

	public String getAnkhonsyacd() {
		return ankhonsyacd;
	}

	public void setAnkhonsyacd(String ankhonsyacd) {
		this.ankhonsyacd = ankhonsyacd;
	}

	public String getRepkananm() {
		return repkananm;
	}

	public void setRepkananm(String repkananm) {
		this.repkananm = repkananm;
	}

	public String getRepnm() {
		return repnm;
	}

	public void setRepnm(String repnm) {
		this.repnm = repnm;
	}

	public String getPartnerscd() {
		return partnerscd;
	}

	public void setPartnerscd(String partnerscd) {
		this.partnerscd = partnerscd;
	}

	public String getApplicantno() {
		return applicantno;
	}

	public void setApplicantno(String applicantno) {
		this.applicantno = applicantno;
	}

	public String getStorehqcd() {
		return storehqcd;
	}

	public void setStorehqcd(String storehqcd) {
		this.storehqcd = storehqcd;
	}

	public String getWorkdeptkanjinm() {
		return workdeptkanjinm;
	}

	public void setWorkdeptkanjinm(String workdeptkanjinm) {
		this.workdeptkanjinm = workdeptkanjinm;
	}

	public String getEstdt() {
		return estdt;
	}

	public void setEstdt(String estdt) {
		this.estdt = estdt;
	}

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public String getAnnualsales() {
		return annualsales;
	}

	public void setAnnualsales(String annualsales) {
		this.annualsales = annualsales;
	}

	public String getDeliveryscheduledt() {
		return deliveryscheduledt;
	}

	public void setDeliveryscheduledt(String deliveryscheduledt) {
		this.deliveryscheduledt = deliveryscheduledt;
	}

	public String getAplcomment() {
		return aplcomment;
	}

	public void setAplcomment(String aplcomment) {
		this.aplcomment = aplcomment;
	}

	public String getRcptdt() {
		return rcptdt;
	}

	public void setRcptdt(String rcptdt) {
		this.rcptdt = rcptdt;
	}

	public String getRcpttm() {
		return rcpttm;
	}

	public void setRcpttm(String rcpttm) {
		this.rcpttm = rcpttm;
	}

	public String getTdbcd() {
		return tdbcd;
	}

	public void setTdbcd(String tdbcd) {
		this.tdbcd = tdbcd;
	}

	public String getHikokbn() {
		return hikokbn;
	}

	public void setHikokbn(String hikokbn) {
		this.hikokbn = hikokbn;
	}

	public String getHokozgkbn() {
		return hokozgkbn;
	}

	public void setHokozgkbn(String hokozgkbn) {
		this.hokozgkbn = hokozgkbn;
	}

	public String getZipno() {
		return zipno;
	}

	public void setZipno(String zipno) {
		this.zipno = zipno;
	}

	/**
	 * 都道府県コードを取得する
	 */
	public String getToDoFuKenCd() {
		return toDoFuKenCd;
	}

	/**
	 * 都道府県コードをセットする
	 */
	public void setToDoFuKenCd(String toDoFuKenCd) {
		this.toDoFuKenCd = toDoFuKenCd;
	}

	/**
	 * 市区町村コードを取得する
	 */
	public String getSikuCyosnCd() {
		return sikuCyosnCd;
	}

	/**
	 * 市区町村コードをセットする
	 */
	public void setSikuCyosnCd(String sikuCyosnCd) {
		this.sikuCyosnCd = sikuCyosnCd;
	}

	/**
	 * 字通称コードを取得する
	 */
	public String getTuusyoCd() {
		return tuusyoCd;
	}

	/**
	 * 字通称コードをセットする
	 */
	public void setTuusyoCd(String tuusyoCd) {
		this.tuusyoCd = tuusyoCd;
	}

	/**
	 * 字丁目コードを取得する
	 */
	public String getCyomeCd() {
		return cyomeCd;
	}

	/**
	 * 字丁目コードをセットする
	 */
	public void setCyomeCd(String cyomeCd) {
		this.cyomeCd = cyomeCd;
	}

	public String getKeinam() {
		return keinam;
	}

	public void setKeinam(String keinam) {
		this.keinam = keinam;
	}

	public String getKeinamn() {
		return keinamn;
	}

	public void setKeinamn(String keinamn) {
		this.keinamn = keinamn;
	}

	public String getSyozaitiisitana() {
		return syozaitiisitana;
	}

	public void setSyozaitiisitana(String syozaitiisitana) {
		this.syozaitiisitana = syozaitiisitana;
	}

	public String getKeiJuSho1() {
		return keiJuSho1;
	}

	public void setKeiJuSho1(String keiJuSho1) {
		this.keiJuSho1 = keiJuSho1;
	}

	public String getKeiJuSho2() {
		return KeiJuSho2;
	}

	public void setKeiJuSho2(String keiJuSho2) {
		KeiJuSho2 = keiJuSho2;
	}

	public String getKeiJuSho3() {
		return KeiJuSho3;
	}

	public void setKeiJuSho3(String keiJuSho3) {
		KeiJuSho3 = keiJuSho3;
	}

	public String getKeitelno1() {
		return keitelno1;
	}

	public void setKeitelno1(String keitelno1) {
		this.keitelno1 = keitelno1;
	}

	public void setPrpapldt(String prpapldt) {
		this.prpapldt = prpapldt;
	}

	public String getPrpapltm() {
		return prpapltm;
	}

	public void setPrpapltm(String prpapltm) {
		this.prpapltm = prpapltm;
	}

	public String getRcptmean() {
		return rcptmean;
	}

	public void setRcptmean(String rcptmean) {
		this.rcptmean = rcptmean;
	}

	/**
	 * サプライヤ営業所コードを取得する
	 */
	public String getStoreeigyocd() {
		return storeeigyocd;
	}

	/**
	 * サプライヤ営業所コードをセットする
	 */
	public void setStoreeigyocd(String storeeigyocd) {
		this.storeeigyocd = storeeigyocd;
	}

	public String getStorenm() {
		return storenm;
	}

	public void setStorenm(String storenm) {
		this.storenm = storenm;
	}

	public String getAutofaxflg() {
		return autofaxflg;
	}

	public void setAutofaxflg(String autofaxflg) {
		this.autofaxflg = autofaxflg;
	}

	public String getGaibutantoucd() {
		return gaibutantoucd;
	}

	public void setGaibutantoucd(String gaibutantoucd) {
		this.gaibutantoucd = gaibutantoucd;
	}

	public String getSecondcomment() {
		return secondcomment;
	}

	public void setSecondcomment(String secondcomment) {
		this.secondcomment = secondcomment;
	}

	public String getPropertynm() {
		return propertynm;
	}

	public void setPropertynm(String propertynm) {
		this.propertynm = propertynm;
	}

	public String getPropertymodel() {
		return propertymodel;
	}

	public void setPropertymodel(String propertymodel) {
		this.propertymodel = propertymodel;
	}

	public String getPropertynum() {
		return propertynum;
	}

	public void setPropertynum(String propertynum) {
		this.propertynum = propertynum;
	}

	public String getMakernm() {
		return makernm;
	}

	public void setMakernm(String makernm) {
		this.makernm = makernm;
	}

	public String getManufacturingno() {
		return manufacturingno;
	}

	public void setManufacturingno(String manufacturingno) {
		this.manufacturingno = manufacturingno;
	}

	public String getInstalationplacecls() {
		return instalationplacecls;
	}

	public void setInstalationplacecls(String instalationplacecls) {
		this.instalationplacecls = instalationplacecls;
	}

	public String getInstalationpostalcd() {
		return instalationpostalcd;
	}

	public void setInstalationpostalcd(String instalationpostalcd) {
		this.instalationpostalcd = instalationpostalcd;
	}

	public String getInstalationmunicipalitycd() {
		return instalationmunicipalitycd;
	}

	public void setInstalationmunicipalitycd(String instalationmunicipalitycd) {
		this.instalationmunicipalitycd = instalationmunicipalitycd;
	}

	public String getInstalationlocaiondetailnm() {
		return instalationlocaiondetailnm;
	}

	public void setInstalationlocaiondetailnm(String instalationlocaiondetailnm) {
		this.instalationlocaiondetailnm = instalationlocaiondetailnm;
	}

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getAnktkkana() {
		return anktkkana;
	}

	public void setAnktkkana(String anktkkana) {
		this.anktkkana = anktkkana;
	}

	public String getKnjtkkanji() {
		return knjtkkanji;
	}

	public void setKnjtkkanji(String knjtkkanji) {
		this.knjtkkanji = knjtkkanji;
	}

	public String getAnktelno() {
		return anktelno;
	}

	public void setAnktelno(String anktelno) {
		this.anktelno = anktelno;
	}

	public String getAnkkeiymd() {
		return ankkeiymd;
	}

	public void setAnkkeiymd(String ankkeiymd) {
		this.ankkeiymd = ankkeiymd;
	}

	// 見做し法人フラグ
	private String cropFlg;

	/**
	 * @return ankstrcd
	 */
	public String getAnkstrcd() {
		return ankstrcd;
	}

	/**
	 * @param ankstrcd 設定する ankstrcd
	 */
	public void setAnkstrcd(String ankstrcd) {
		this.ankstrcd = ankstrcd;
	}

	/**
	 * @return cropFlg
	 */
	public String getCropFlg() {
		return cropFlg;
	}

	/**
	 * @param cropFlg 設定する cropFlg
	 */
	public void setCropFlg(String cropFlg) {
		this.cropFlg = cropFlg;
	}

	/**
	 * @return ankakeieigcd
	 */
	public String getAnkakeieigcd() {
		return ankakeieigcd;
	}

	/**
	 * @param ankakeieigcd 設定する ankakeieigcd
	 */
	public void setAnkakeieigcd(String ankakeieigcd) {
		this.ankakeieigcd = ankakeieigcd;
	}

	/**
	 * @return ankakeino
	 */
	public String getAnkakeino() {
		return ankakeino;
	}

	/**
	 * @param ankakeino 設定する ankakeino
	 */
	public void setAnkakeino(String ankakeino) {
		this.ankakeino = ankakeino;
	}

	/**
	 * @return ankgkbn
	 */
	public String getAnkgkbn() {
		return ankgkbn;
	}

	/**
	 * @param ankgkbn 設定する ankgkbn
	 */
	public void setAnkgkbn(String ankgkbn) {
		this.ankgkbn = ankgkbn;
	}

	/**
	 * @return ankkanym
	 */
	public String getAnkkanym() {
		return ankkanym;
	}

	/**
	 * @param ankkanym 設定する ankkanym
	 */
	public void setAnkkanym(String ankkanym) {
		this.ankkanym = ankkanym;
	}

	/**
	 * @return ankkeinamkbn
	 */
	public String getAnkkeinamkbn() {
		return ankkeinamkbn;
	}

	/**
	 * @param ankkeinamkbn 設定する ankkeinamkbn
	 */
	public void setAnkkeinamkbn(String ankkeinamkbn) {
		this.ankkeinamkbn = ankkeinamkbn;
	}

	/**
	 * @return ankkeino
	 */
	public String getAnkkeino() {
		return ankkeino;
	}

	/**
	 * @param ankkeino 設定する ankkeino
	 */
	public void setAnkkeino(String ankkeino) {
		this.ankkeino = ankkeino;
	}

	/**
	 * @return ankkohokbn
	 */
	public String getAnkkohokbn() {
		return ankkohokbn;
	}

	/**
	 * @param ankkohokbn 設定する ankkohokbn
	 */
	public void setAnkkohokbn(String ankkohokbn) {
		this.ankkohokbn = ankkohokbn;
	}

	/**
	 * @return ankkokno
	 */
	public String getAnkkokno() {
		return ankkokno;
	}

	/**
	 * @param ankkokno 設定する ankkokno
	 */
	public void setAnkkokno(String ankkokno) {
		this.ankkokno = ankkokno;
	}

	/**
	 * @return ankmanriobi
	 */
	public String getAnkmanriobi() {
		return ankmanriobi;
	}

	/**
	 * @param ankmanriobi 設定する ankmanriobi
	 */
	public void setAnkmanriobi(String ankmanriobi) {
		this.ankmanriobi = ankmanriobi;
	}

	/**
	 * @return ankshihabi
	 */
	public String getAnkshihabi() {
		return ankshihabi;
	}

	/**
	 * @param ankshihabi 設定する ankshihabi
	 */
	public void setAnkshihabi(String ankshihabi) {
		this.ankshihabi = ankshihabi;
	}

	/**
	 * @return anksts_a
	 */
	public String getAnksts_a() {
		return anksts_a;
	}

	/**
	 * @param anksts_a 設定する anksts_a
	 */
	public void setAnksts_a(String anksts_a) {
		this.anksts_a = anksts_a;
	}

	/**
	 * @return closeflg
	 */
	public String getCloseflg() {
		return closeflg;
	}

	/**
	 * @param closeflg 設定する closeflg
	 */
	public void setCloseflg(String closeflg) {
		this.closeflg = closeflg;
	}

	/**
	 * @return eotGridBukkennList
	 */
	public List<EOTGridBukkennListDto> getEotGridBukkennList() {
		return eotGridBukkennList;
	}

	/**
	 * @param eotGridBukkennList 設定する eotGridBukkennList
	 */
	public void setEotGridBukkennList(List<EOTGridBukkennListDto> eotGridBukkennList) {
		this.eotGridBukkennList = eotGridBukkennList;
	}

	/**
	 * @return knjhinnam
	 */
	public String getKnjhinnam() {
		return knjhinnam;
	}

	/**
	 * @param knjhinnam 設定する knjhinnam
	 */
	public void setKnjhinnam(String knjhinnam) {
		this.knjhinnam = knjhinnam;
	}

	/**
	 * @return knjjusho
	 */
	public String getKnjjusho() {
		return knjjusho;
	}

	/**
	 * @param knjjusho 設定する knjjusho
	 */
	public void setKnjjusho(String knjjusho) {
		this.knjjusho = knjjusho;
	}

	/**
	 * @return knjkeinam
	 */
	public String getKnjkeinam() {
		return knjkeinam;
	}

	/**
	 * @param knjkeinam 設定する knjkeinam
	 */
	public void setKnjkeinam(String knjkeinam) {
		this.knjkeinam = knjkeinam;
	}

	/**
	 * @return knjyago
	 */
	public String getKnjyago() {
		return knjyago;
	}

	/**
	 * @param knjyago 設定する knjyago
	 */
	public void setKnjyago(String knjyago) {
		this.knjyago = knjyago;
	}

	/**
	 * @return manriobishitei
	 */
	public String getManriobishitei() {
		return manriobishitei;
	}

	/**
	 * @param manriobishitei 設定する manriobishitei
	 */
	public void setManriobishitei(String manriobishitei) {
		this.manriobishitei = manriobishitei;
	}

	/**
	 * @return numgetgak
	 */
	public String getNumgetgak() {
		return numgetgak;
	}

	/**
	 * @param numgetgak 設定する numgetgak
	 */
	public void setNumgetgak(String numgetgak) {
		this.numgetgak = numgetgak;
	}

	/**
	 * @return numkeicnt
	 */
	public String getNumkeicnt() {
		return numkeicnt;
	}

	/**
	 * @param numkeicnt 設定する numkeicnt
	 */
	public void setNumkeicnt(String numkeicnt) {
		this.numkeicnt = numkeicnt;
	}

	/**
	 * @return numsotzango
	 */
	public String getNumsotzango() {
		return numsotzango;
	}

	/**
	 * @param numsotzango 設定する numsotzango
	 */
	public void setNumsotzango(String numsotzango) {
		this.numsotzango = numsotzango;
	}

	/**
	 * @return taxkbn
	 */
	public String getTaxkbn() {
		return taxkbn;
	}

	/**
	 * @param taxkbn 設定する taxkbn
	 */
	public void setTaxkbn(String taxkbn) {
		this.taxkbn = taxkbn;
	}

	public String getKeiJuSho_N1() {
		return KeiJuSho_N1;
	}

	public void setKeiJuSho_N1(String keiJuSho_N1) {
		KeiJuSho_N1 = keiJuSho_N1;
	}

	public String getKeiJuSho() {
		return keiJuSho;
	}

	public void setKeiJuSho(String keiJuSho) {
		this.keiJuSho = keiJuSho;
	}

	/** 顧客取引先番号 */
	private String cuspayno;

	/** 顧客取引先部署番号 */
	private String cuspaydepno = "";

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
	 * 制度
	 */
	private String knjseido;

	/**
	 * 制度 を取得する
	 */
	public String getKnjseido() {
		return knjseido;
	}

	/**
	 * 制度 をセットする
	 */
	public void setKnjseido(String knjseido) {
		this.knjseido = knjseido;
	}

	/** 取引先部署コード */
	private String partnersBusyoCd = "";

	/**
	 * 取引先部署コードを取得する
	 */
	public String getPartnersBusyoCd() {
		return partnersBusyoCd;
	}

	/**
	 * 取引先部署コードをセットする
	 */
	public void setPartnersBusyoCd(String partnersBusyoCd) {
		this.partnersBusyoCd = partnersBusyoCd;
	}

	/** 取引種類区分 */
	private String torihikisyuruikbn;

	/**
	 * 取引種類区分を取得する
	 */
	public String getTorihikisyuruikbn() {
		return torihikisyuruikbn;
	}

	/**
	 * 取引種類区分をセットする
	 */
	public void setTorihikisyuruikbn(String torihikisyuruikbn) {
		this.torihikisyuruikbn = torihikisyuruikbn;
	}

	public String getNumLeaseCnt() {
		return numLeaseCnt;
	}

	public void setNumLeaseCnt(String numLeaseCnt) {
		this.numLeaseCnt = numLeaseCnt;
	}

}
