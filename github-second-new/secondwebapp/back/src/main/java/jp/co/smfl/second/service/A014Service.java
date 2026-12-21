package jp.co.smfl.second.service;
import java.util.List;

import jp.co.smfl.second.dto.A014Dto;

public interface A014Service {

	//担当者情報照会 
//	public List getSerachList(A014Dto a014Dto);
	
//	/**
//	 * セットメセッジ
//	 */ 
//	public void setMessage(String err);
//	
//	/**
//	 * セットメセッジ
//	 */ 	
//	public void setMessage(String messageID, String replaceValue[]);

	public List<A014Dto> getSerachListA(A014Dto a014Dto);
	
	/**
	 * EXCEL作成
	 * @param a014Dto 担当者照会Dto
	 */
	public void createExcel(A014Dto a014Dto);
}