package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.List;

/**
*
* File Name: EOTGridListVO.java (満了予定契約)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/11		JiangHaoRan		新規作成
*	2.0		2015/06/02		Jiangmq			GUP
**/
public class EOTGridListVO implements Serializable {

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
	 * 想定残高（前）
	 */
	private String numsotzanzen;

	/**
	 * 想定残高（後）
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
	 * ストアコード
	 */
	private String ankstrcd;

	/**
	 * 取引先CD
	 */
	private String ankkokno;

	/**
	 * 制度
	 */
	private String knjseido;

	/**
	 * 更新したダミー日付
	 */
	private String anktblksnymd;

	/**
	 * 契約営業部コード
	 */
	private String ankkeieigcd;

	/**
	 * 検収番号
	 */
	private String ankkenno;

	/**
	 * 業務区分
	 */
	private String ankgkbn;

	/**
	 * 屋号
	 */
	private String knjyago;

	/**
	 * 解約フラグ
	 */
	private String closeflg;

	/**
	 * 個人法人区分
	 */
	private String ankkohokbn;

	/**
	 * 契約者名表示区分
	 */
	private String ankkeinamkbn;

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
	 * ステータス
	 */
	private String anksts_b;

	/**
	 * 物件番号
	 */
	private String ankbushucd;

	/**
	 * 物件名
	 */
	private String knjbushukjnm;

	/**
	 * メーカー名
	 */
	private String knjmekanm;

	/**
	 * 型式
	 */
	private String ankkata;

	/**
	 * 台数
	 */
	private String numtaisuu;

	/**
	 * 物件設置先住所
	 */
	private String knjsechijusho;

	/**
	 * 製造番号
	 */
	private String ankseizaonum;
	
	/**
	 * 本社CD		
	 */
	private String ankhonsyacd;
	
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
	
	//add 2015/06/02 Jiangmq for GUP Start
	private String searchFlg;
	
	private String geFlg;
	
	/**
	 * ユーザＩＤ		
	 */
	private String  ankUserID;
	/**
	 * ユーザ名		
	 */
	private String  knjUserName;
	/**
	 * 送信時間		
	 */
	private String  sendTime;
	
	/**
	 *ストアコード		
	 */
	private String  ankStrCd;
	
	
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

	public String getGeFlg() {
		return geFlg;
	}

	public void setGeFlg(String geFlg) {
		this.geFlg = geFlg;
	}

	public String getSearchFlg() {
		return searchFlg;
	}

	public void setSearchFlg(String searchFlg) {
		this.searchFlg = searchFlg;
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
	
	private String storecd;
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

	public String getStorecd() {
		return storecd;
	}

	public void setStorecd(String storecd) {
		this.storecd = storecd;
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

	public String getGaibutantoucd() {
		return gaibutantoucd;
	}

	public void setGaibutantoucd(String gaibutantoucd) {
		this.gaibutantoucd = gaibutantoucd;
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

	public String getSecondcomment() {
		return secondcomment;
	}

	public void setSecondcomment(String secondcomment) {
		this.secondcomment = secondcomment;
	}

	public String getAplcomment() {
		return aplcomment;
	}

	public void setAplcomment(String aplcomment) {
		this.aplcomment = aplcomment;
	}

	public String getRcptmean() {
		return rcptmean;
	}

	public void setRcptmean(String rcptmean) {
		this.rcptmean = rcptmean;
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
	private String itomodelcd;
	private String propertynm;
	private String propertymodel;
	private String propertynum;
	private String makernm;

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
	private String manufacturingno;
	private String instalationplacecls;
	private String instalationpostalcd;
	private String instalationmunicipalitycd;
	private String instalationlocaiondetailnm;
	//add 2015/06/02 Jiangmq for GUP End

	public String getItomodelcd() {
		return itomodelcd;
	}

	public void setItomodelcd(String itomodelcd) {
		this.itomodelcd = itomodelcd;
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

	/**
	 * @return ankhonsyacd
	 */
	public String getAnkhonsyacd() {
		return ankhonsyacd;
	}
	
	/**
	 * @param ankhonsyacd
	 *            設定する ankhonsyacd
	 */
	public void setAnkhonsyacd(String ankhonsyacd) {
		this.ankhonsyacd = ankhonsyacd;
	}

	/**
	 * @return ankakeieigcd
	 */
	public String getAnkakeieigcd() {
		return ankakeieigcd;
	}

	/**
	 * @param ankakeieigcd
	 *            設定する ankakeieigcd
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
	 * @param ankakeino
	 *            設定する ankakeino
	 */
	public void setAnkakeino(String ankakeino) {
		this.ankakeino = ankakeino;
	}

	/**
	 * @return ankbushucd
	 */
	public String getAnkbushucd() {
		return ankbushucd;
	}

	/**
	 * @param ankbushucd
	 *            設定する ankbushucd
	 */
	public void setAnkbushucd(String ankbushucd) {
		this.ankbushucd = ankbushucd;
	}

	/**
	 * @return ankgkbn
	 */
	public String getAnkgkbn() {
		return ankgkbn;
	}

	/**
	 * @param ankgkbn
	 *            設定する ankgkbn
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
	 * @param ankkanym
	 *            設定する ankkanym
	 */
	public void setAnkkanym(String ankkanym) {
		this.ankkanym = ankkanym;
	}

	/**
	 * @return ankkata
	 */
	public String getAnkkata() {
		return ankkata;
	}

	/**
	 * @param ankkata
	 *            設定する ankkata
	 */
	public void setAnkkata(String ankkata) {
		this.ankkata = ankkata;
	}

	/**
	 * @return ankkeieigcd
	 */
	public String getAnkkeieigcd() {
		return ankkeieigcd;
	}

	/**
	 * @param ankkeieigcd
	 *            設定する ankkeieigcd
	 */
	public void setAnkkeieigcd(String ankkeieigcd) {
		this.ankkeieigcd = ankkeieigcd;
	}

	/**
	 * @return ankkeinamkbn
	 */
	public String getAnkkeinamkbn() {
		return ankkeinamkbn;
	}

	/**
	 * @param ankkeinamkbn
	 *            設定する ankkeinamkbn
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
	 * @param ankkeino
	 *            設定する ankkeino
	 */
	public void setAnkkeino(String ankkeino) {
		this.ankkeino = ankkeino;
	}

	/**
	 * @return ankkenno
	 */
	public String getAnkkenno() {
		return ankkenno;
	}

	/**
	 * @param ankkenno
	 *            設定する ankkenno
	 */
	public void setAnkkenno(String ankkenno) {
		this.ankkenno = ankkenno;
	}

	/**
	 * @return ankkohokbn
	 */
	public String getAnkkohokbn() {
		return ankkohokbn;
	}

	/**
	 * @param ankkohokbn
	 *            設定する ankkohokbn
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
	 * @param ankkokno
	 *            設定する ankkokno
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
	 * @param ankmanriobi
	 *            設定する ankmanriobi
	 */
	public void setAnkmanriobi(String ankmanriobi) {
		this.ankmanriobi = ankmanriobi;
	}

	/**
	 * @return ankseizaonum
	 */
	public String getAnkseizaonum() {
		return ankseizaonum;
	}

	/**
	 * @param ankseizaonum
	 *            設定する ankseizaonum
	 */
	public void setAnkseizaonum(String ankseizaonum) {
		this.ankseizaonum = ankseizaonum;
	}

	/**
	 * @return ankshihabi
	 */
	public String getAnkshihabi() {
		return ankshihabi;
	}

	/**
	 * @param ankshihabi
	 *            設定する ankshihabi
	 */
	public void setAnkshihabi(String ankshihabi) {
		this.ankshihabi = ankshihabi;
	}

	/**
	 * @return ankstrcd
	 */
	public String getAnkstrcd() {
		return ankstrcd;
	}

	/**
	 * @param ankstrcd
	 *            設定する ankstrcd
	 */
	public void setAnkstrcd(String ankstrcd) {
		this.ankstrcd = ankstrcd;
	}

	/**
	 * @return anksts_a
	 */
	public String getAnksts_a() {
		return anksts_a;
	}

	/**
	 * @param anksts_a
	 *            設定する anksts_a
	 */
	public void setAnksts_a(String anksts_a) {
		this.anksts_a = anksts_a;
	}

	/**
	 * @return anksts_b
	 */
	public String getAnksts_b() {
		return anksts_b;
	}

	/**
	 * @param anksts_b
	 *            設定する anksts_b
	 */
	public void setAnksts_b(String anksts_b) {
		this.anksts_b = anksts_b;
	}

	/**
	 * @return anktblksnymd
	 */
	public String getAnktblksnymd() {
		return anktblksnymd;
	}

	/**
	 * @param anktblksnymd
	 *            設定する anktblksnymd
	 */
	public void setAnktblksnymd(String anktblksnymd) {
		this.anktblksnymd = anktblksnymd;
	}

	/**
	 * @return closeflg
	 */
	public String getCloseflg() {
		return closeflg;
	}

	/**
	 * @param closeflg
	 *            設定する closeflg
	 */
	public void setCloseflg(String closeflg) {
		this.closeflg = closeflg;
	}

	/**
	 * @return knjbushukjnm
	 */
	public String getKnjbushukjnm() {
		return knjbushukjnm;
	}

	/**
	 * @param knjbushukjnm
	 *            設定する knjbushukjnm
	 */
	public void setKnjbushukjnm(String knjbushukjnm) {
		this.knjbushukjnm = knjbushukjnm;
	}

	/**
	 * @return knjhinnam
	 */
	public String getKnjhinnam() {
		return knjhinnam;
	}

	/**
	 * @param knjhinnam
	 *            設定する knjhinnam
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
	 * @param knjjusho
	 *            設定する knjjusho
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
	 * @param knjkeinam
	 *            設定する knjkeinam
	 */
	public void setKnjkeinam(String knjkeinam) {
		this.knjkeinam = knjkeinam;
	}

	/**
	 * @return knjmekanm
	 */
	public String getKnjmekanm() {
		return knjmekanm;
	}

	/**
	 * @param knjmekanm
	 *            設定する knjmekanm
	 */
	public void setKnjmekanm(String knjmekanm) {
		this.knjmekanm = knjmekanm;
	}

	/**
	 * @return knjsechijusho
	 */
	public String getKnjsechijusho() {
		return knjsechijusho;
	}

	/**
	 * @param knjsechijusho
	 *            設定する knjsechijusho
	 */
	public void setKnjsechijusho(String knjsechijusho) {
		this.knjsechijusho = knjsechijusho;
	}

	/**
	 * @return knjseido
	 */
	public String getKnjseido() {
		return knjseido;
	}

	/**
	 * @param knjseido
	 *            設定する knjseido
	 */
	public void setKnjseido(String knjseido) {
		this.knjseido = knjseido;
	}

	/**
	 * @return knjyago
	 */
	public String getKnjyago() {
		return knjyago;
	}

	/**
	 * @param knjyago
	 *            設定する knjyago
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
	 * @param manriobishitei
	 *            設定する manriobishitei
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
	 * @param numgetgak
	 *            設定する numgetgak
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
	 * @param numkeicnt
	 *            設定する numkeicnt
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
	 * @param numsotzango
	 *            設定する numsotzango
	 */
	public void setNumsotzango(String numsotzango) {
		this.numsotzango = numsotzango;
	}

	/**
	 * @return numsotzanzen
	 */
	public String getNumsotzanzen() {
		return numsotzanzen;
	}

	/**
	 * @param numsotzanzen
	 *            設定する numsotzanzen
	 */
	public void setNumsotzanzen(String numsotzanzen) {
		this.numsotzanzen = numsotzanzen;
	}

	/**
	 * @return numtaisuu
	 */
	public String getNumtaisuu() {
		return numtaisuu;
	}

	/**
	 * @param numtaisuu
	 *            設定する numtaisuu
	 */
	public void setNumtaisuu(String numtaisuu) {
		this.numtaisuu = numtaisuu;
	}

	/**
	 * @return taxkbn
	 */
	public String getTaxkbn() {
		return taxkbn;
	}

	/**
	 * @param taxkbn
	 *            設定する taxkbn
	 */
	public void setTaxkbn(String taxkbn) {
		this.taxkbn = taxkbn;
	}

}
