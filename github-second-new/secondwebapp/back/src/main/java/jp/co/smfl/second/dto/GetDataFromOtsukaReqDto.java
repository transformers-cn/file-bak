package jp.co.smfl.second.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

/**
 * 大塚商会与信依頼フォームリクエストDTOクラス
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetDataFromOtsukaReqDto {

    @JsonProperty("VEND_DEP_CD")
    private String vendDepCd;

    @JsonProperty("VEND_DEP_NM")
    private String vendDepNm;

    @JsonProperty("VEND_TANTO_NM")
    private String vendTantoNm;

    @JsonProperty("VEND_TANTO_NM_KN")
    private String vendTantoNmKn;

    @JsonProperty("VEND_TEL_NO")
    private String vendTelNo;

    @JsonProperty("VEND_FAX_NO")
    private String vendFaxNo;

    @JsonProperty("VEND_IRAI_NO")
    private String vendIraiNo;

    @JsonProperty("KEIYAKU_KBN")
    private String keiyakuKbn;

    @JsonProperty("VEND_AMT")
    private String vendAmt;

    @JsonProperty("MON_LAMT")
    private String monLamt;

    @JsonProperty("CALC_KBN")
    private String calcKbn;

    @JsonProperty("CONT_MONS")
    private String contMons;

    @JsonProperty("BUKKEN_TYPE")
    private String bukkenType;

    @JsonProperty("BUKKEN_NM")
    private String bukkenNm;

    @JsonProperty("CANCEL_CONT_SN")
    private String cancelContSn;

    @JsonProperty("CANCEL_CONT_KBN")
    private String cancelContKbn;

    @JsonProperty("CANCEL_CONT_DT")
    private String cancelContDt;

    @JsonProperty("CANCEL_INFO_1")
    private String cancelInfo1;

    @JsonProperty("CANCEL_INFO_2")
    private String cancelInfo2;

    @JsonProperty("CANCEL_INFO_3")
    private String cancelInfo3;

    @JsonProperty("CANCEL_INFO_4")
    private String cancelInfo4;

    @JsonProperty("CANCEL_INFO_5")
    private String cancelInfo5;

    @JsonProperty("CANCEL_INFO_6")
    private String cancelInfo6;

    @JsonProperty("CANCEL_INFO_7")
    private String cancelInfo7;

    @JsonProperty("INFO_VENDOR")
    private String infoVendor;

    @JsonProperty("HOJIN_ID")
    private String hojinId;

    @JsonProperty("MAE_ATO_KBN")
    private String maeAtoKbn;

    @JsonProperty("HOJINKAKU")
    private String hojinkaku;

    @JsonProperty("CHOSA_NM")
    private String chosaNm;

    @JsonProperty("CHOSA_NM_KN")
    private String chosaNmKn;

    @JsonProperty("KIGYO_NO")
    private String kigyoNo;

    @JsonProperty("ZIP_CD")
    private String zipCd;

    @JsonProperty("ADDR_IKA_NM")
    private String addrIkaNm;

    @JsonProperty("TEL_NO")
    private String telNo;

    @JsonProperty("GYOSHU_NM")
    private String gyoshuNm;

    @JsonProperty("GYOREKI_YEARS")
    private String gyorekiYears;

    @JsonProperty("SETSURITSU_DT")
    private String setsuritsuDt;

    @JsonProperty("EMPLOYEE")
    private String employee;

    @JsonProperty("OK_JAVA_SCRIPT")
    private String okJavaScript;

    @JsonProperty("NG_JAVA_SCRIPT")
    private String ngJavaScript;

    @JsonProperty("HENKOU_SN")
    private String henkouSn;

    @JsonProperty("LAST_IRAI_NO")
    private String lastIraiNo;
}
