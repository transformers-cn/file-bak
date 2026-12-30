package jp.co.smfl.second.dto;

import lombok.Data;

/**
 * 店課マスタ（UN1M017・UN2M003）マッピングDTOクラス
 */
@Data
public class OtsukaToSecondMisekaDto {
    private String seqno;
    private String otsukamisekacd;
    private String otsukamisekanm;
    private String secondankstrcd;
    private String anksplhonhancd;
    private String anksplbuegycd;
    private String secondknjstrnamn;
    private String deleteflg;
    private String anksplgrpcd;
}
