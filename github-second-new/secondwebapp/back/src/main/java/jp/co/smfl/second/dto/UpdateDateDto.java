package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： UpdateDateDto.java (ログイン)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
public class UpdateDateDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String ankTblKsnymd;

	/** 契約データ更新日付．週次データ作成日 */
	private String ankTblKsnymdWeek;

	public String getAnkTblKsnymd() {
		return ankTblKsnymd;
	}

	public void setAnkTblKsnymd(String ankTblKsnymd) {
		this.ankTblKsnymd = ankTblKsnymd;
	}

	public String getAnkTblKsnymdWeek() {
		return ankTblKsnymdWeek;
	}

	public void setAnkTblKsnymdWeek(String ankTblKsnymdWeek) {
		this.ankTblKsnymdWeek = ankTblKsnymdWeek;
	}

}
