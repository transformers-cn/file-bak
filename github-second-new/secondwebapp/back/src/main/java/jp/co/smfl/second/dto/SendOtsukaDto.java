package jp.co.smfl.second.dto;

import lombok.Data;

/**
 * 大塚商会審査結果テーブル（UN1M014）DTOクラス
 */
@Data
public class SendOtsukaDto {
    private Integer sinsaseq;
    private String iraino;
    private String kekka;
    private String coment1;
    private String createdate;
    private String createtime;
    private String sendinfostatus;
    private String recinfostatus;
}
