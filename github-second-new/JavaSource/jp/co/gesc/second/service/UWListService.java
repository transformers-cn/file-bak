package jp.co.gesc.second.service;

import java.util.List;
import jp.co.gesc.second.valueobject.UWListVO;

/**
 * 
 * File Name: UWListService.java (R¸Œ‹‰Êˆê——)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*@1.0		2013/11/14		liq   @     V‹Kì¬
**/
public interface UWListService {

	/**
	 * R¸Œ‹‰Êˆê——‚ğæ“¾‚·‚é
	 *
	 * @param uwListVO R¸Œ‹‰ÊVO
	 * @return List R¸Œ‹‰Ê
	 */
	public List getUWList(UWListVO uwListVO);
	
	/**
	 * ®—”Ô†‚ğæ“¾‚·‚é
	 *
	 * @param uwListVO R¸Œ‹‰ÊVO
	 * @return List ®—”Ô†
	 */
	public List getSeinoList(UWListVO uwListVO);
	
	/**
	 * ITOR¸Œ‹‰Êˆê——‚ğæ“¾‚·‚é
	 *
	 * @param uwListVO R¸Œ‹‰ÊVO
	 * @return List ITOR¸Œ‹‰Ê
	 */
	public List getAllDataList(UWListVO uwListVO);
}
