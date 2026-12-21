package jp.co.gesc.second.api.model;

public class Message {
    private String msgId;
    private String title;
    private String content;
    private String createDate;
    /**
     * @return msgId お知らせID
     */
    public String getMsgId() {
        return msgId;
    }
    /**
     * @param msgId セットする お知らせID
     */
    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }
    /**
     * @return title
     */
    public String getTitle() {
        return title;
    }
    /**
     * @param title セットする title
     */
    public void setTitle(String title) {
        this.title = title;
    }
    /**
     * @return content
     */
    public String getContent() {
        return content;
    }
    /**
     * @param content セットする content
     */
    public void setContent(String content) {
        this.content = content;
    }
    /**
     * @return createDate
     */
    public String getCreateDate() {
        return createDate;
    }
    /**
     * @param createDate セットする createDate
     */
    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }


}
