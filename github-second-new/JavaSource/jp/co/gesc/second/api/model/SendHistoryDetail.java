package jp.co.gesc.second.api.model;

public class SendHistoryDetail {
    private String id;           // ID
    private String sendId;       // 送信ID
    private String imageNo;      // 画像番号
    private String imageFilePathName; // 画像パス
    private String checkFlg;     // チェックフラグ
    
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getSendId() {
		return sendId;
	}
	public void setSendId(String sendId) {
		this.sendId = sendId;
	}
	public String getImageNo() {
		return imageNo;
	}
	public void setImageNo(String imageNo) {
		this.imageNo = imageNo;
	}
    public String getImageFilePathName() {
		return imageFilePathName;
	}
	public void setImageFilePathName(String imageFilePathName) {
		this.imageFilePathName = imageFilePathName;
	}
	public String getCheckFlg() {
		return checkFlg;
	}
	public void setCheckFlg(String checkFlg) {
		this.checkFlg = checkFlg;
	}
}
