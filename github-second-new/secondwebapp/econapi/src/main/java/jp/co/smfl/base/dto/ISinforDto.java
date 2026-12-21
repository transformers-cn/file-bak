package jp.co.smfl.base.dto;

import java.io.Serializable;

import jp.co.smfl.base.util.StringUtil;

/**
 * 概要： ISinforDTO.java (お知らせ内容DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class ISinforDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/* お知らせ区分 */
	private String ankinforflag;

	/* お知らせ区分名称 */
	private String knjinforflagname;

	/* お知らせ内容 */
	private String knjinfor;

	/* 登録ユーザ */
	private String ankupdateuserid;

	/* 登録時間 */
	private String ankinforupdated;

	/**
	 * @return ankinforflag
	 */
	public String getAnkinforflag() {
		return ankinforflag;
	}

	/**
	 * @param ankinforflag 設定する ankinforflag
	 */
	public void setAnkinforflag(String ankinforflag) {
		this.ankinforflag = ankinforflag;
	}

	/**
	 * @return ankinforupdated
	 */
	public String getAnkinforupdated() {
		return ankinforupdated;
	}

	/**
	 * @param ankinforupdated 設定する ankinforupdated
	 */
	public void setAnkinforupdated(String ankinforupdated) {
		this.ankinforupdated = ankinforupdated;
	}

	/**
	 * @return ankupdateuserid
	 */
	public String getAnkupdateuserid() {
		return ankupdateuserid;
	}

	/**
	 * @param ankupdateuserid 設定する ankupdateuserid
	 */
	public void setAnkupdateuserid(String ankupdateuserid) {
		this.ankupdateuserid = ankupdateuserid;
	}

	/**
	 * @return knjinfor
	 */
	public String getKnjinfor() {
		if (StringUtil.isBlank(knjinfor)) {
			knjinfor = "";
		}
		return knjinfor;
	}

	/**
	 * @param knjinfor 設定する knjinfor
	 */
	public void setKnjinfor(String knjinfor) {
		this.knjinfor = knjinfor;
	}

	/**
	 * @return knjinforflagname
	 */
	public String getKnjinforflagname() {
		return knjinforflagname;
	}

	/**
	 * @param knjinforflagname 設定する knjinforflagname
	 */
	public void setKnjinforflagname(String knjinforflagname) {
		this.knjinforflagname = knjinforflagname;
	}

}
