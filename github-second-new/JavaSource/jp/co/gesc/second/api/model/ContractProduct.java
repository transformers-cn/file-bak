package jp.co.gesc.second.api.model;

public class ContractProduct {
    private String code;       //物件コード
    private String kanjiName;  //物件名
    private String makerType;  //メーカー名・型式
    private String num;        //台数
    private String loc;        //物件設置先住所
    /**
     * @return code
     */
    public String getCode() {
        return code;
    }
    /**
     * @param code セットする code
     */
    public void setCode(String code) {
        this.code = code;
    }
    /**
     * @return kanjiName
     */
    public String getKanjiName() {
        return kanjiName;
    }
    /**
     * @param kanjiName セットする kanjiName
     */
    public void setKanjiName(String kanjiName) {
        this.kanjiName = kanjiName;
    }
    /**
     * @return makerType
     */
    public String getMakerType() {
        return makerType;
    }
    /**
     * @param makerType セットする makerType
     */
    public void setMakerType(String makerType) {
        this.makerType = makerType;
    }
    /**
     * @return num
     */
    public String getNum() {
        return num;
    }
    /**
     * @param num セットする num
     */
    public void setNum(String num) {
        this.num = num;
    }
    /**
     * @return loc
     */
    public String getLoc() {
        return loc;
    }
    /**
     * @param loc セットする loc
     */
    public void setLoc(String loc) {
        this.loc = loc;
    }



}
