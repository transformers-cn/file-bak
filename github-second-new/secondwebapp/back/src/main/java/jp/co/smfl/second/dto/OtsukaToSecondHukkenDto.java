package jp.co.smfl.second.dto;

import lombok.Data;

/**
 * 物件マスタ（UN1M015・UN1M010）マッピングDTOクラス
 */
@Data
public class OtsukaToSecondHukkenDto {
    private String seqno;
    private String otsukabushucd;
    private String otsukabushuknnm;
    private String otsukabushukjnm;
    private String secondankcode2;
    private String secondknjcodename;
    private String deleteflg;
}
