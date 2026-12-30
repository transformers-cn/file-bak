package jp.co.smfl.second.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.PDFDownloadDto01;
import jp.co.smfl.second.dto.PDFDownloadDto02;

/**
 * 概要： PDFDownloadMapper.java (ファイルダウンロード画面インタフェース)
 * 作成者： wd802648
 * 作成日: 2026/12/17
 */
@Mapper
public interface PDFDownloadMapper {

	/**
	 * UUIDのチェック
	 */
	public Integer getPDFDownloadUuid(String uuid);
	
	/**
	 * PassCodeのチェック
	 */
	public PDFDownloadDto01 getPDFDownloadInfo(PDFDownloadDto02 pdfDownloadDto02);
	
	/**
	 * ダウンロード回数更新
	 */
	public void updateDownloadCnt(PDFDownloadDto02 pdfDownloadDto02);
}
