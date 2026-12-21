//Classification: GE Confidential
package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;

public interface A02702Dao {
	
	/**
	 * <p>郵便番号によって住所を探します</p>
	 * @param a027_02vo03
	 * @return List
	 */
	public List getAddrList(A027VO02 a027vo02);
	
//	public List getAddrList02(A027VO01 a027vo01);
	
	
	public List getKnjSkkanjiList01();
	public List getKnjSkkanjiList02();
	
	// ADD BY ShanYi FOR AMLプロセス 20161223 start
	public List getAddressByShikucdAndZipno(A027VO02 a027vo02);
	// ADD BY ShanYi FOR AMLプロセス 20161223 end
}