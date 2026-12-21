//Classification: GE Confidential
package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.AcdRequestVO;

public interface AcdRequestDao {
	
	public List<AcdRequestVO> getTargetDataFromSecondRequestTable(AcdRequestVO acdRequestVO);
	
	public void insertIntoSecondRequestTable(AcdRequestVO acdRequestVO);

	public void setRequestStatus(AcdRequestVO acdRequestVO);

	public void insertIntoAcdRequestTable(AcdRequestVO acdRequestVO);
	
}