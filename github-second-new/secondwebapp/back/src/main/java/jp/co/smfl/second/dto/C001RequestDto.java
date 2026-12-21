package jp.co.smfl.second.dto;

/**
 * 概要： C001RequestDto.java (スタッフ用ログインDTO)
 * 作成者： wd807033
 * 作成日: 2026/10/13
 * 変更履歴： 
 *   2026/10/13 wd807033 新規作成
 * 
 */
public class C001RequestDto {

	/* ユーザーＩＤ */
	private String ssoId;

	/* 処理モード名 */
	protected String mode = null;

	public String getSsoId() {
		return ssoId;
	}

	public void setSsoId(String ssoId) {
		this.ssoId = ssoId;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

}
