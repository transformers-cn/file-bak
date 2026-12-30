package jp.co.smfl.second.dto;

import lombok.Data;

/**
 * エラーログテーブル（UN1M018）登録用DTOクラス
 */
@Data
public class ErrorLogDto {
    private String numseq;
    private String iraino;
    private String syorinm;
    private String errortitle;
    private String errormsg;
}
