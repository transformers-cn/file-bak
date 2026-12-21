package jp.co.gesc.second.api.model;

import java.util.Date;

public class ContractPaperLink {

    private String pdfFileNm;         //PDFファイル名
    private String pdfFilePath;       //PDFファイルパス
    private String passCode;          //パスコード
    private String downUuid;          //ダウンロード用UUID
    private Date validityDate;      //有効期間
    private Long downCnt;           //ダウンロード回数
    private String createUserId;      //登録ユーザ
    private String cteateDate;        //登録日

    /**
     * @return pdfFileNm
     */
    public String getPdfFileNm() {
        return pdfFileNm;
    }
    /**
     * @param pdfFileNm セットする pdfFileNm
     */
    public void setPdfFileNm(String pdfFileNm) {
        this.pdfFileNm = pdfFileNm;
    }
    /**
     * @return pdfFilePath
     */
    public String getPdfFilePath() {
        return pdfFilePath;
    }
    /**
     * @param pdfFilePath セットする pdfFilePath
     */
    public void setPdfFilePath(String pdfFilePath) {
        this.pdfFilePath = pdfFilePath;
    }
    /**
     * @return passCode
     */
    public String getPassCode() {
        return passCode;
    }
    /**
     * @param passCode セットする passCode
     */
    public void setPassCode(String passCode) {
        this.passCode = passCode;
    }
    /**
     * @return downUuid
     */
    public String getDownUuid() {
        return downUuid;
    }
    /**
     * @param downUuid セットする downUuid
     */
    public void setDownUuid(String downUuid) {
        this.downUuid = downUuid;
    }
    /**
     * @return validityDate
     */
    public Date getValidityDate() {
        return validityDate;
    }
    /**
     * @param validityDate セットする validityDate
     */
    public void setValidityDate(Date validityDate) {
        this.validityDate = validityDate;
    }
    /**
     * @return downCnt
     */
    public Long getDownCnt() {
        return downCnt;
    }
    /**
     * @param downCnt セットする downCnt
     */
    public void setDownCnt(Long downCnt) {
        this.downCnt = downCnt;
    }
    /**
     * @return createUserId
     */
    public String getCreateUserId() {
        return createUserId;
    }
    /**
     * @param createUserId セットする createUserId
     */
    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }
    /**
     * @return cteateDate
     */
    public String getCteateDate() {
        return cteateDate;
    }
    /**
     * @param cteateDate セットする cteateDate
     */
    public void setCteateDate(String cteateDate) {
        this.cteateDate = cteateDate;
    }


}
