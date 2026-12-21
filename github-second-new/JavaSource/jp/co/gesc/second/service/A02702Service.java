//Classification: GE Confidential
package jp.co.gesc.second.service;

import java.util.List;


import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;

public interface A02702Service {

	/**
	 * <p>
	 * 郵便番号によって住所を探します
	 * </p>
	 * 
	 * @param a027vo01
	 * @return A027VO01
	 */
	public List getAddrList(A027VO01 a027vo01);

	public A027VO01 init(A027VO01 a027vo01);

	public void setMessage(String err);
	
	// ADD BY ShanYi FOR AMLプロセス 20161223 start
	public List getAddressByShikucdAndZipno(A027VO02 a027vo02);
	// ADD BY ShanYi FOR AMLプロセス 20161223 end
}