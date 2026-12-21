package jp.co.gesc.second.dao.impl;

import jp.co.gesc.second.dao.PDFDownloadDao;
import jp.co.gesc.second.valueobject.PDFDownloadVO01;
import jp.co.gesc.second.valueobject.PDFDownloadVO02;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

public class PDFDownloadDaoImpl extends SqlMapClientDaoSupport implements PDFDownloadDao {

	/**
	 * UUIDのチェック
	 */
	public Integer getUUIDCheck(String uuid){
		return (Integer)getSqlMapClientTemplate().queryForObject("getPDFDownloadUuid",uuid);
	};
	
	/**
	 * PassCodeのチェック
	 */
	public PDFDownloadVO01 getPassCodeCheck(PDFDownloadVO02 pdfDownloadVO02){
		return (PDFDownloadVO01)getSqlMapClientTemplate().queryForObject("getPDFDownloadInfo",pdfDownloadVO02);
	};
	
	/**
	 * ダウンロード回数更新
	 */
	public void updateDownloadCnt(PDFDownloadVO02 pdfDownloadVO02){
		getSqlMapClientTemplate().update("updateDownloadCnt",pdfDownloadVO02);
	};
	

}
