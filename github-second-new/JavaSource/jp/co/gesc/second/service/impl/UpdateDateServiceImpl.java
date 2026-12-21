package jp.co.gesc.second.service.impl;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.UpdateDateDao;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.UpdateDateVO;
/**
*
* File Name: UpdateDateServiceImpl.java (更新日付)サービス実装)
*　　　　 
* Created: 2008/7/15
* Original Author: HeHaiQuan(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		HeHaiQuan		新規作成
**/
public class UpdateDateServiceImpl extends BaseBusinessServiceImpl implements UpdateDateService{
	private UpdateDateDao updateDatedao;
	public UpdateDateDao getUpdateDatedao() {
		return updateDatedao;
	}
	public void setUpdateDatedao(UpdateDateDao updateDatedao) {
		this.updateDatedao = updateDatedao;
	}
	public UpdateDateVO getAnkTblKsnymdList(String ankTblKsnymd) {
		
		return updateDatedao.getAnkTblKsnymdList(ankTblKsnymd);
	}

}
