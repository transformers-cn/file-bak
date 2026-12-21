package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.A039Dao;
import jp.co.gesc.second.valueobject.A039VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: A039DaoImpl.java (SECOM注文書ダウンロード用Dao実装)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/07/06		  ShanYi		新規作成
*
************************************************************/

public class A039DaoImpl  extends SqlMapClientDaoSupport implements A039Dao {
	
	@Override
	public List getDownloadInfo(String downUuid) {
		return getSqlMapClientTemplate().queryForList("getDownloadInfo", downUuid);
	}
	
	@Override
	public A039VO getChumonSyoMousikomiInfo(A039VO a039vo) {
		return (A039VO) getSqlMapClientTemplate().queryForObject("getChumonSyoMousikomiInfo", a039vo);
	}

	@Override
	public List getChumonSyoBukkenList(A039VO a039vo) {
		return getSqlMapClientTemplate().queryForList("getChumonSyoBukkenList", a039vo);
	}

	@Override
	public int updateSecomOrderFileStatus(A039VO a039vo) {
		return getSqlMapClientTemplate().update("updateSecomOrderFileStatus", a039vo);
	}
	
	@Override
	public int delOrderBlob(String aplNo) {
		return getSqlMapClientTemplate().delete("delOrderBlob", aplNo);
	}

	@Override
	public void insertOrderBlob(A039VO a039vo) {
		getSqlMapClientTemplate().insert("insertOrderBlob", a039vo);
	}

	@Override
	public A039VO getPdfFile(A039VO a039vo) {
		return (A039VO) getSqlMapClientTemplate().queryForObject("getPdfFile", a039vo);
	}

	@Override
	public int updateDownloadCntForSECOM(String downloadUuid) {
		return getSqlMapClientTemplate().update("updateDownloadCntForSECOM", downloadUuid);
	}
	
}