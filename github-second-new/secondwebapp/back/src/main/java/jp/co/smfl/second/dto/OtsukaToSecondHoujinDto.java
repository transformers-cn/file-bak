package jp.co.smfl.second.dto;

import lombok.Data;

/**
 * 法人格マスタ（UN1M016）マッピングDTOクラス
 */
@Data
public class OtsukaToSecondHoujinDto {
    private String seqno;
    private String otsukahojincd;
    private String otsukahojinknn;
    private String otsukahojinkjnm;
    private String secondankcode2;
    private String deleteflg;
}
