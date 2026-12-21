package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A039Dao;
import jp.co.gesc.second.service.A039Service;
import jp.co.gesc.second.valueobject.A039VO;

/**
*
* File Name: A039ServiceImpl.java (SECOM注文書ダウンロード用サービス実装)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/07/06		  ShanYi		新規作成
*
************************************************************/

public class A039ServiceImpl extends BaseBusinessServiceImpl implements A039Service {

	private A039Dao a039dao;
	
	public A039Dao getA039dao() {
		return a039dao;
	}

	public void setA039dao(A039Dao a039dao) {
		this.a039dao = a039dao;
	}

	@Override
	public List getDownloadInfo(String downUuid) {
		return a039dao.getDownloadInfo(downUuid);
	}
	
	@Override
	public A039VO getChumonSyoMousikomiInfo(A039VO a039vo) {
		return a039dao.getChumonSyoMousikomiInfo(a039vo);
	}

	@Override
	public List getChumonSyoBukkenList(A039VO a039vo) {
		return a039dao.getChumonSyoBukkenList(a039vo);
	}

	@Override
	public int updateSecomOrderFileStatus(A039VO a039vo) {
		return a039dao.updateSecomOrderFileStatus(a039vo);
	}

	@Override
	public int delOrderBlob(String aplNo) {
		return a039dao.delOrderBlob(aplNo);
	}
	
	@Override
	public void insertOrderBlob(A039VO a039vo) {
		a039dao.insertOrderBlob(a039vo);
	}
	
	@Override
	public A039VO getPdfFile(A039VO a039vo) {
		return a039dao.getPdfFile(a039vo);
	}

	@Override
	public int updateDownloadCntForSECOM(String downloadUuid) {
		return a039dao.updateDownloadCntForSECOM(downloadUuid);
	}
	
}