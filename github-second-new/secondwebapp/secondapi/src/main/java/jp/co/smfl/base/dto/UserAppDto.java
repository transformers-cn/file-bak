package jp.co.smfl.base.dto;

import java.io.Serializable;
import java.util.Map;

/**
 * 概要： UserAppDTO.java (ユーザ情報の格納するクラス)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class UserAppDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** HR社員コード */
	private String hrShainCode;
	/** 社員コード */
	private String shainCode;
	/** ATM社員コード */
	private String atmShainCode;
	/** 姓 */
	private String seikanji;
	/** 名 */
	private String meikanji;
	/** 姓（カナ） */
	private String seikana;
	/** 名（カナ） */
	private String meikana;
	/** 部店コード */
	private String butenCode;
	/** 部門コード */
	private String bumonCode;
	/** 部門名 */
	private String bumonMeiKanji;
	/** 部門名（カナ） */
	private String bumonMeiKana;
	/** 入社日 */
	private String nyuushabi;
	/** 退職日 */
	private String taishokubi;
	/**
	 * アプリケーションID （その中に、下記のことをKEYにする） appliID アプリケーションID recordVersion レコードバージョン
	 * yuukouKaishibi 有効開始日 yuukouShuuryoubi 有効終了日
	 */
	private Map<String,String> appliIDs;

	public String getAtmShainCode() {
		return atmShainCode;
	}

	public void setAtmShainCode(String atmShainCode) {
		this.atmShainCode = atmShainCode;
	}

	public String getBumonCode() {
		return bumonCode;
	}

	public void setBumonCode(String bumonCode) {
		this.bumonCode = bumonCode;
	}

	public String getBumonMeiKana() {
		return bumonMeiKana;
	}

	public void setBumonMeiKana(String bumonMeiKana) {
		this.bumonMeiKana = bumonMeiKana;
	}

	public String getBumonMeiKanji() {
		return bumonMeiKanji;
	}

	public void setBumonMeiKanji(String bumonMeiKanji) {
		this.bumonMeiKanji = bumonMeiKanji;
	}

	public String getButenCode() {
		return butenCode;
	}

	public void setButenCode(String butenCode) {
		this.butenCode = butenCode;
	}

	public String getHrShainCode() {
		return hrShainCode;
	}

	public void setHrShainCode(String hrShainCode) {
		this.hrShainCode = hrShainCode;
	}

	public String getMeikana() {
		return meikana;
	}

	public void setMeikana(String meikana) {
		this.meikana = meikana;
	}

	public String getMeikanji() {
		return meikanji;
	}

	public void setMeikanji(String meikanji) {
		this.meikanji = meikanji;
	}

	public String getSeikana() {
		return seikana;
	}

	public void setSeikana(String seikana) {
		this.seikana = seikana;
	}

	public String getSeikanji() {
		return seikanji;
	}

	public void setSeikanji(String seikanji) {
		this.seikanji = seikanji;
	}

	public String getShainCode() {
		return shainCode;
	}

	public void setShainCode(String shainCode) {
		this.shainCode = shainCode;
	}

	public String getNyuushabi() {
		return nyuushabi;
	}

	public void setNyuushabi(String nyuushabi) {
		this.nyuushabi = nyuushabi;
	}

	public String getTaishokubi() {
		return taishokubi;
	}

	public void setTaishokubi(String taishokubi) {
		this.taishokubi = taishokubi;
	}

	public Map<String,String> getAppliIDs() {
		return appliIDs;
	}

	public void setAppliIDs(Map<String,String> appliIDs) {
		this.appliIDs = appliIDs;
	}
}