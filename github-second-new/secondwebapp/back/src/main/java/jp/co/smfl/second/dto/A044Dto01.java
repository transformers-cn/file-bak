package jp.co.smfl.second.dto;

import java.io.Serializable;

public class A044Dto01 implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 整理番号 */
	private String aplNo;

	/** 登録日時(画面hidden項目、キーを保存) */
	private String createdTimeStamp;

	/** 登録者 */
	private String createdUserId;

	/** 書類名 */
	private String docNm;

	/** ファイル名 */
	private String fileNm;

	/** 添付コメント */
	private String attachComment;

	/** バイナリのファイル */
	private byte[] fileData;

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getCreatedTimeStamp() {
		return createdTimeStamp;
	}

	public void setCreatedTimeStamp(String createdTimeStamp) {
		this.createdTimeStamp = createdTimeStamp;
	}

	public String getCreatedUserId() {
		return createdUserId;
	}

	public void setCreatedUserId(String createdUserId) {
		this.createdUserId = createdUserId;
	}

	public String getDocNm() {
		return docNm;
	}

	public void setDocNm(String docNm) {
		this.docNm = docNm;
	}

	public String getFileNm() {
		return fileNm;
	}

	public void setFileNm(String fileNm) {
		this.fileNm = fileNm;
	}

	public String getAttachComment() {
		return attachComment;
	}

	public void setAttachComment(String attachComment) {
		this.attachComment = attachComment;
	}

	public byte[] getFileData() {
		return fileData;
	}

	public void setFileData(byte[] fileData) {
		this.fileData = fileData;
	}

}
