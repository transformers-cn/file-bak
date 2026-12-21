package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.Date;

import jp.co.gesc.base.valueobject.BaseCTSVO;

/**
 * 
 * File Name: UWListVO.java (審査結果一覧)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/14		liq   　     新規作成
*　2.0		2014/02/14		Jiangmq   　 S0130038 取組条件、WEB受付日項目追加
**/
public class UWListVO extends BaseCTSVO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	/** 番号 */
	private String no;
	
	/** 申込者名 */
	private String knjkeinamn;
	
	/** 審査ステータス */
	private String knjhantei;
	
	/** 整理番号 */
	private String ankseirino;
	
	/** 番号区分 */
	private String  bangoukb;
	
	/** ストアID */
	private String storeId;
	
	/** 案件登録者CD */
	private String ankcreatorcd;
	
	/** 契約書出力の制御フラグ */
	private String keiyakusyutsuryokuflg;
	
	/** ＷＥＢ申込番号 */
	private String ankWebMouNo;
	
	/** ITO ＷＥＢ申込番号 */
	private String wmf_web_mouno;
	
	//ADD 2014/02/14 Jiangmq For S0130038 取組条件、WEB受付日項目追加 Start
	/** 取組条件 */
	private String torikumicondtion;

	/** WEB受付日 */
	private String rcptdt;
	
	public String getTorikumicondtion() {
		return torikumicondtion;
	}

	public void setTorikumicondtion(String torikumicondtion) {
		this.torikumicondtion = torikumicondtion;
	}

	public String getRcptdt() {
		return rcptdt;
	}

	public void setRcptdt(String rcptdt) {
		this.rcptdt = rcptdt;
	}
	//ADD 2014/02/14 Jiangmq For S0130038 取組条件、WEB受付日項目追加 End

	public String getAnkseirino() {
		return ankseirino;
	}

	public void setAnkseirino(String ankseirino) {
		this.ankseirino = ankseirino;
	}

	public String getKnjhantei() {
		return knjhantei;
	}

	public void setKnjhantei(String knjhantei) {
		this.knjhantei = knjhantei;
	}

	public String getNo() {
		return no;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public String getStoreId() {
		return storeId;
	}

	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

	public String getAnkcreatorcd() {
		return ankcreatorcd;
	}

	public void setAnkcreatorcd(String ankcreatorcd) {
		this.ankcreatorcd = ankcreatorcd;
	}

	public String getBangoukb() {
		return bangoukb;
	}

	public void setBangoukb(String bangoukb) {
		this.bangoukb = bangoukb;
	}

	public String getKeiyakusyutsuryokuflg() {
		return keiyakusyutsuryokuflg;
	}

	public void setKeiyakusyutsuryokuflg(String keiyakusyutsuryokuflg) {
		this.keiyakusyutsuryokuflg = keiyakusyutsuryokuflg;
	}

	public String getKnjkeinamn() {
		return knjkeinamn;
	}

	public void setKnjkeinamn(String knjkeinamn) {
		this.knjkeinamn = knjkeinamn;
	}

	public String getAnkWebMouNo() {
		return ankWebMouNo;
	}

	public void setAnkWebMouNo(String ankWebMouNo) {
		this.ankWebMouNo = ankWebMouNo;
	}

	public String getWmf_web_mouno() {
		return wmf_web_mouno;
	}

	public void setWmf_web_mouno(String wmf_web_mouno) {
		this.wmf_web_mouno = wmf_web_mouno;
	}
}
