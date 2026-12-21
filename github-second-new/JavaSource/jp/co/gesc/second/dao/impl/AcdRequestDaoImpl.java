//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.second.dao.AcdRequestDao;
import jp.co.gesc.second.valueobject.AcdRequestVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

public class AcdRequestDaoImpl  extends SqlMapClientDaoSupport implements AcdRequestDao {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());	

	@Override
	public List<AcdRequestVO> getTargetDataFromSecondRequestTable(AcdRequestVO acdRequestVO) {
		return getSqlMapClientTemplate().queryForList("getTargetDataFromSecondRequestTable", acdRequestVO);
	}

	@Override
	public void insertIntoSecondRequestTable(AcdRequestVO acdRequestVO) {
		initAcdRequestVO(acdRequestVO);
		getSqlMapClientTemplate().insert("insertIntoSecondRequestTable", acdRequestVO);
	}

	@Override
	public void setRequestStatus(AcdRequestVO acdRequestVO) {
		getSqlMapClientTemplate().update("setRequestStatus", acdRequestVO);
	}
	
	@Override
	public void insertIntoAcdRequestTable(AcdRequestVO acdRequestVO) {
		initAcdRequestVO(acdRequestVO);
		getSqlMapClientTemplate().insert("insertIntoAcdRequestTable", acdRequestVO);
	}
	
	private void initAcdRequestVO(AcdRequestVO acdRequestVO) {
		acdRequestVO.setStyleno("701");
		acdRequestVO.setCollecttimes("60");
		acdRequestVO.setCollectmethodCls("9");
		acdRequestVO.setSumPropertyprice("5000000");
		// 法人個人区分
		acdRequestVO.setApplicantCls("3");		
		acdRequestVO.setPropertyNm1("複合機");
		acdRequestVO.setPropertyNum1("1");
		acdRequestVO.setPropertyprice1("5000000");
		acdRequestVO.setItomodelCd1("SFT001");
		acdRequestVO.setItomodelDurableyears1("5");
		acdRequestVO.setItomodelLongestyears("7");

		acdRequestVO.setBlngDeptCd("FS0");
		acdRequestVO.setCapital("4000");
		acdRequestVO.setChannelCode("3");
		acdRequestVO.setCntAmt("600000");
		acdRequestVO.setCorpAddressPrefecture("");
		acdRequestVO.setCreateUserId("69380");
		acdRequestVO.setEstDt("198002");
		acdRequestVO.setFirstStcollectAmt("10000"); 
		acdRequestVO.setMonthlyPayAmt("10000");
		acdRequestVO.setNameNayoType("1");
		acdRequestVO.setPrpState("0");
		acdRequestVO.setRcptDt("20140709");
		acdRequestVO.setRefExtFlg("0"); 
		acdRequestVO.setTranscriptIndustry("169");
		acdRequestVO.setsNo("1");
		acdRequestVO.setSelfprocCls("1");

		acdRequestVO.setChannel("ITO");
		acdRequestVO.setGuarantorCls("0");
		acdRequestVO.setAnnualSale("0");
		acdRequestVO.setSaledeptCd("Z60");
		acdRequestVO.setSecondcollectAmt("10000");
		acdRequestVO.setWindowCd("779");
	}

}