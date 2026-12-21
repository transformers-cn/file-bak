package jp.co.smfl.second.dto;

public class StoreDto {
    private String storeCode;
    private String storeName;
    private String branchName;

    private String styleNo01;
    private String styleNo02;
    private String styleNo03;
    private String styleNo04;
    private String styleNo05;
    private String styleNo06;
    private String styleNo07;
    private String styleNo08;
    private String styleNo09;
    private String styleNo10;

    private String leaseFlag;//1:利用できる、以外利用できない
    private String loanFlag; //1:利用できる、以外利用できない
    // add 20190129 by wangwm 統合対応 Start
    private String nobeFlag; //1:利用できる、以外利用できない 延払
    private String tateFlag; //1:利用できる、以外利用できない 立替払
    // add 20190129 by wangwm 統合対応 End

    private String hikiuke; //取引区分
    
    private String ankFaxRenKbn; //ＦＡＸ連絡区分
    private String ankFaxRenKbnName; //ＦＡＸ連絡区分名称
    
    //add 20190321 by liu ali 統合対応 Start
    private String groupCode;     
    //add 20200623 by DaliRen 申込情報入力デフォルトコメント文言追加 Start
    private String defCmt;     
    public String getDefCmt() {
        return defCmt;
    }
    public void setDefCmt(String defCmt) {
        this.defCmt = defCmt;
    }
    //add 20200623 by DaliRen 申込情報入力デフォルトコメント文言追加 End
    /**
     * @return ankGroupCode
     */
    public String getGroupCode() {
        return groupCode;
    }
    /**
     * @param ankGroupCode セットする ankGroupCode
     */
    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }
    //add 20190321 by liu ali 統合対応 End
    // add 20190129 by wangwm 統合対応 Start
    public String getNobeFlag() {
		return nobeFlag;
	}
	public void setNobeFlag(String nobeFlag) {
		this.nobeFlag = nobeFlag;
	}
	public String getTateFlag() {
		return tateFlag;
	}
	public void setTateFlag(String tateFlag) {
		this.tateFlag = tateFlag;
	}
	// add 20190129 by wangwm 統合対応 End
	public String getStoreCode() {
        return storeCode;
    }
    public void setStoreCode(String storeCode) {
        this.storeCode = storeCode;
    }
    public String getStoreName() {
        return storeName;
    }
    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }
    public String getBranchName() {
        return branchName;
    }
    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
    /**
     * @return styleNo01
     */
    public String getStyleNo01() {
        return styleNo01;
    }
    /**
     * @param styleNo01 セットする styleNo01
     */
    public void setStyleNo01(String styleNo01) {
        this.styleNo01 = styleNo01;
    }
    /**
     * @return styleNo02
     */
    public String getStyleNo02() {
        return styleNo02;
    }
    /**
     * @param styleNo02 セットする styleNo02
     */
    public void setStyleNo02(String styleNo02) {
        this.styleNo02 = styleNo02;
    }
    /**
     * @return styleNo03
     */
    public String getStyleNo03() {
        return styleNo03;
    }
    /**
     * @param styleNo03 セットする styleNo03
     */
    public void setStyleNo03(String styleNo03) {
        this.styleNo03 = styleNo03;
    }
    /**
     * @return styleNo04
     */
    public String getStyleNo04() {
        return styleNo04;
    }
    /**
     * @param styleNo04 セットする styleNo04
     */
    public void setStyleNo04(String styleNo04) {
        this.styleNo04 = styleNo04;
    }
    /**
     * @return styleNo05
     */
    public String getStyleNo05() {
        return styleNo05;
    }
    /**
     * @param styleNo05 セットする styleNo05
     */
    public void setStyleNo05(String styleNo05) {
        this.styleNo05 = styleNo05;
    }
    /**
     * @return styleNo06
     */
    public String getStyleNo06() {
        return styleNo06;
    }
    /**
     * @param styleNo06 セットする styleNo06
     */
    public void setStyleNo06(String styleNo06) {
        this.styleNo06 = styleNo06;
    }
    /**
     * @return styleNo07
     */
    public String getStyleNo07() {
        return styleNo07;
    }
    /**
     * @param styleNo07 セットする styleNo07
     */
    public void setStyleNo07(String styleNo07) {
        this.styleNo07 = styleNo07;
    }
    /**
     * @return styleNo08
     */
    public String getStyleNo08() {
        return styleNo08;
    }
    /**
     * @param styleNo08 セットする styleNo08
     */
    public void setStyleNo08(String styleNo08) {
        this.styleNo08 = styleNo08;
    }
    /**
     * @return styleNo09
     */
    public String getStyleNo09() {
        return styleNo09;
    }
    /**
     * @param styleNo09 セットする styleNo09
     */
    public void setStyleNo09(String styleNo09) {
        this.styleNo09 = styleNo09;
    }
    /**
     * @return styleNo10
     */
    public String getStyleNo10() {
        return styleNo10;
    }
    /**
     * @param styleNo10 セットする styleNo10
     */
    public void setStyleNo10(String styleNo10) {
        this.styleNo10 = styleNo10;
    }
    /**
     * @return leaseFlag
     */
    public String getLeaseFlag() {
        return leaseFlag;
    }
    /**
     * @param leaseFlag セットする leaseFlag
     */
    public void setLeaseFlag(String leaseFlag) {
        this.leaseFlag = leaseFlag;
    }
    /**
     * @return loanFlag
     */
    public String getLoanFlag() {
        return loanFlag;
    }
    /**
     * @param loanFlag セットする loanFlag
     */
    public void setLoanFlag(String loanFlag) {
        this.loanFlag = loanFlag;
    }
	/**
	 * @return the hikiuke
	 */
	public String getHikiuke() {
		return hikiuke;
	}
	/**
	 * @param hikiuke the hikiuke to set
	 */
	public void setHikiuke(String hikiuke) {
		this.hikiuke = hikiuke;
	}
	/**
	 * @return the ankFaxRenKbn
	 */
	public String getAnkFaxRenKbn() {
		return ankFaxRenKbn;
	}
	/**
	 * @param ankFaxRenKbn the ankFaxRenKbn to set
	 */
	public void setAnkFaxRenKbn(String ankFaxRenKbn) {
		this.ankFaxRenKbn = ankFaxRenKbn;
	}
	/**
	 * @return the ankFaxRenKbnName
	 */
	public String getAnkFaxRenKbnName() {
		return ankFaxRenKbnName;
	}
	/**
	 * @param ankFaxRenKbnName the ankFaxRenKbnName to set
	 */
	public void setAnkFaxRenKbnName(String ankFaxRenKbnName) {
		this.ankFaxRenKbnName = ankFaxRenKbnName;
	}
}
