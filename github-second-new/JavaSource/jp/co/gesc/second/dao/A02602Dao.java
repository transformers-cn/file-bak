//Classification: GE Confidential
package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A026VO01;


public interface A02602Dao {
	
	/**
	 * <p>ˆÄŒ’S“–Ò–¼‚É‚æ‚Á‚Ä“o˜^Ï’S“–Òî•ñ‚ğŒŸõ‚·‚é</p>
	 * @param a026VO01(storeCode ƒXƒgƒACD userName ˆÄŒ’S“–Ò–¼)
	 * @return List
	 */
	public List getStoreUserMailsList(A026VO01 a026VO01);
	
}