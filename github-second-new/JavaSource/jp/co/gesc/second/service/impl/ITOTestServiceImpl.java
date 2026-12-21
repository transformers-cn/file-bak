package jp.co.gesc.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.ITOTestDao;
import jp.co.gesc.second.service.ITOTestService;
import jp.co.gesc.second.valueobject.ITOTestVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: ITOTestServiceImpl.java
*　　　　 
* Created: 2013/4/12
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/4/12 07:46:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/11		SunJiaYang		新規作成
**/

public class ITOTestServiceImpl extends BaseBusinessServiceImpl implements ITOTestService {
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private ITOTestDao itotestdao;


	public ITOTestDao getItotestdao() {
		return itotestdao;
	}


	public void setItotestdao(ITOTestDao itotestdao) {
		this.itotestdao = itotestdao;
	}

	
	/**
	 * ユーザ情報
	 */ 
	public List getIRAINO(ITOTestVO itotestvo) {
		
		List itotestvoList = itotestdao.getIRAINO(itotestvo);
		
		List retitotestvoList = new ArrayList();
		if (itotestvoList != null && itotestvoList.size() > 0) {
			for (int index = 0; index < itotestvoList.size(); index ++) {
				ITOTestVO itotestvoTemp = (ITOTestVO) itotestvoList.get(index);
				if (itotestvoTemp != null) {
					if (itotestvoTemp.getKekka() != null && !"".equals(itotestvoTemp.getKekka())) {
						if ("1".equals(itotestvoTemp.getKekka())) {
							itotestvoTemp.setKekka("ＯＫ");
						} else if ("2".equals(itotestvoTemp.getKekka())) {
							itotestvoTemp.setKekka("ＮＧ");
						} else if ("3".equals(itotestvoTemp.getKekka())) {
							itotestvoTemp.setKekka("保留");
						} else {
							itotestvoTemp.setKekka("その他：" + itotestvoTemp.getKekka());
						}
					}
					
					if (itotestvoTemp.getSendinfostatus() != null && !"".equals(itotestvoTemp.getSendinfostatus())) {
						if ("0".equals(itotestvoTemp.getSendinfostatus())) {
							itotestvoTemp.setSendinfostatus("未送信");
						} else if ("1".equals(itotestvoTemp.getSendinfostatus())) {
							itotestvoTemp.setSendinfostatus("送信中");
						} else if ("2".equals(itotestvoTemp.getSendinfostatus())) {
							itotestvoTemp.setSendinfostatus("送信済");
						} else {
							itotestvoTemp.setSendinfostatus("その他：" + itotestvoTemp.getSendinfostatus());
						}
					}
					
					if (itotestvoTemp.getRecinfostatus() != null && !"".equals(itotestvoTemp.getRecinfostatus())) {
						if ("0".equals(itotestvoTemp.getRecinfostatus())) {
							itotestvoTemp.setRecinfostatus("未受信");
						} else if ("1".equals(itotestvoTemp.getRecinfostatus())) {
							itotestvoTemp.setRecinfostatus("受信成功");
						} else if ("2".equals(itotestvoTemp.getRecinfostatus())) {
							itotestvoTemp.setRecinfostatus("受信失敗");
						} else if ("9".equals(itotestvoTemp.getRecinfostatus())) {
							itotestvoTemp.setRecinfostatus("受信エラー");
						} else {
							itotestvoTemp.setRecinfostatus("その他：" + itotestvoTemp.getRecinfostatus());
						}
					}
				}
				retitotestvoList.add(itotestvoTemp);
			}
		}

		return retitotestvoList;
		
	}
}
