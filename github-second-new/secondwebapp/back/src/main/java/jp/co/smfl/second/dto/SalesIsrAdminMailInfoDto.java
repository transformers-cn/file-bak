package jp.co.smfl.second.dto;

import lombok.Data;

/**
 * 営業・ISRメールアドレス検索結果DTOクラス
 */
@Data
public class SalesIsrAdminMailInfoDto {
    private String ankSplHonhanCd;
    private String ankSplBuegyCd;
    private String salesPcMailAddr;
    private String salesPhoneMailAddr;
    private String isrPcMailAddr;
    private String isrPhoneMailAddr;
}
