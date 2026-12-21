package jp.co.gesc.second.api.model;

public class SendHistory {
    private String userId;   // ユーザID
    private String sendId;   // 送信ID
    private String sendTime; // 送信日時
    private String status;   // ステータス
	private String reason;   //送信内容
    private String description; // メッセージ
    
	/**
     * @return sendId
     */
    public String getSendId() {
		return sendId;
	}
    
    /**
     * @param sendId セットする sendId
     */
	public void setSendId(String sendId) {
		this.sendId = sendId;
	}
	
	/**
     * @return sendTime
     */
	public String getSendTime() {
		return sendTime;
	}
	
    /**
     * @param sendTime セットする sendTime
     */
	public void setSendTime(String sendTime) {
		this.sendTime = sendTime;
	}
	
	/**
     * @return status
     */
	public String getStatus() {
		return status;
	}
	
    /**
     * @param status セットする status
     */
	public void setStatus(String status) {
		this.status = status;
	}
	
	/**
     * @return userId
     */
    public String getUserId() {
        return userId;
    }
    
    /**
     * @param userId セットする userId
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }

	/**
     * @return reason
     */
	public String getReason() {
		return reason;
	}
	
    /**
     * @param reason セットする reason
     */
	public void setReason(String reason) {
		this.reason = reason;
	}
	
	/**
     * @return description
     */
	public String getDescription() {
		return description;
	}
	
    /**
     * @param description セットする description
     */
	public void setDescription(String description) {
		this.description = description;
	}
}
