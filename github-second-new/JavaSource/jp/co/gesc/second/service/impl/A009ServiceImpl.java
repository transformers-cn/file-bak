package jp.co.gesc.second.service.impl;

import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A009Dao;
import jp.co.gesc.second.service.A009Service;
import jp.co.gesc.second.valueobject.A009VO;

/**
*
* File Name: A008ServiceImpl.java (支払予定実績照会(支払日別)サービス実装)
*　　　　 
* Created: 2008/7/22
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
*	1.0		2008/7/22		HeHaiQuan		新規作成
*	2.0		2013/6/27		SunJiaYang		S0130002 本店集計		
**/
public class A009ServiceImpl extends BaseBusinessServiceImpl implements
		A009Service {
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	/** 支払予定実績照会(取扱店別)Dao */
	private A009Dao a009dao;

	/**
	 * <p>
	 * 検索条件により、一覧検索
	 * </p>
	 * 
	 * @param a009vo
	 * @return List
	 */
	public List getShiharaiSakibetsuList(A009VO a009vo) {
		
		return a009dao.getShiharaiSakibetsuList(a009vo);
	}

	public A009Dao getA009dao() {
		return a009dao;
	}

	public void setA009dao(A009Dao a009dao) {
		this.a009dao = a009dao;
	}
	/**
	 * <p>
	 * 検索条件により、一覧検索
	 * </p>
	 * 
	 * @param a009vo
	 * @return List
	 */
	public List getShiharaiSakibetsuList2(A009VO a009vo) {
		// add by sunjiayang for S0130002 本店集計 start
		if("1".equals(a009vo.getHotenFlag())){
			a009vo.setAnkShihaymd("");
		}
		// add by sunjiayang for S0130002 本店集計 end
		return a009dao.getShiharaiSakibetsuList2(a009vo);
	}
// ADD BY SUNJIAYANG FOR S0130002 本店集計　2013/06/27	START
	/**
	 * <p>
	 * CSV検索条件により、一覧検索
	 * </p>
	 * 
	 * @param a009vo
	 * @return List
	 */
	public List getCSVListA009(A009VO a009vo) {
		return a009dao.getCSVListA009(a009vo);
	}
// ADD BY SUNJIAYANG FOR S0130002 本店集計　2013/06/27	END
}
