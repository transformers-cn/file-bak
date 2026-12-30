package jp.co.smfl.second.dto;

import lombok.Data;

/**
 * 住所マスタ（UN2M004）検索結果DTOクラス
 */
@Data
public class AddressMasterDto {
    private String ankZip;
    private String anktodofukencd;
    private String anktodofukennm;
    private String anktodofukenkn;
    private String anksikucyosncd;
    private String anksikucyosnnm;
    private String anksikucyosnkn;
    private String ankazatuusyocd;
    private String ankazatuusyonm;
    private String ankazatuusyokn;
    private String ankazacyomecd;
    private String ankazacyomenm;
    private String ankazacyomekn;
}
