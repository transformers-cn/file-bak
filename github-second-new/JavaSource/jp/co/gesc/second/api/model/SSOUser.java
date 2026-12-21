package jp.co.gesc.second.api.model;

public class SSOUser {

    /** 担当者コード */
    private String contactCode;

    /** SSO ID */
    private String ssO;

    /** 担当者名*/
    private String contactName;

    /** 営業所名（漢字）*/
    private String deptName;

    /**
     * @return contactCode
     */
    public String getContactCode() {
        return contactCode;
    }

    /**
     * @param contactCode セットする contactCode
     */
    public void setContactCode(String contactCode) {
        this.contactCode = contactCode;
    }

    /**
     * @return ssO
     */
    public String getSsO() {
        return ssO;
    }

    /**
     * @param ssO セットする ssO
     */
    public void setSsO(String ssO) {
        this.ssO = ssO;
    }

    /**
     * @return contactName
     */
    public String getContactName() {
        return contactName;
    }

    /**
     * @param contactName セットする contactName
     */
    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    /**
     * @return deptName
     */
    public String getDeptName() {
        return deptName;
    }

    /**
     * @param deptName セットする deptName
     */
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }



}
