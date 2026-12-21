package jp.co.gesc.base.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: CommonMasterVO.java (SECOND通用マスタVO)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*　    1.0       2013/04/26   Jiangmq(DHC)    　新規作成
*-----------------------------------------------------------
**/
public class CommonMasterVO implements Serializable {

	
	/*SEQ番号*/
	private String seq;
	
	/*情報区分*/
	private String infoType;
	
	/*パラメーター1*/
	private String paramenter1;
	
	/*パラメーター2*/
	private String paramenter2;
	
	/*パラメーター3*/
	private String paramenter3;
	
	/*パラメーター4*/
	private String paramenter4;
	
	/*パラメーター5*/
	private String paramenter5;
	
	/*パラメーター6*/
	private String paramenter6;
	
	/*パラメーター7*/
	private String paramenter7;
	
	/*パラメーター8*/
	private String paramenter8;
	
	/*パラメーター9*/
	private String paramenter9;
	
	/*パラメーター10*/
	private String paramenter10;
	
	/*注釈*/
	private String mastercomment;
	
	/*有効フラグ(0:有効/1:無効)*/
	private String deleteFlg;
	
	/*新規日付*/
	private String createDate;
	
	/*更新日付*/
	private String updateDate;

	public String getMastercomment() {
		return mastercomment;
	}

	public void setMastercomment(String mastercomment) {
		this.mastercomment = mastercomment;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

	public String getDeleteFlg() {
		return deleteFlg;
	}

	public void setDeleteFlg(String deleteFlg) {
		this.deleteFlg = deleteFlg;
	}

	public String getInfoType() {
		return infoType;
	}

	public void setInfoType(String infoType) {
		this.infoType = infoType;
	}

	public String getParamenter1() {
		return paramenter1;
	}

	public void setParamenter1(String paramenter1) {
		this.paramenter1 = paramenter1;
	}

	public String getParamenter10() {
		return paramenter10;
	}

	public void setParamenter10(String paramenter10) {
		this.paramenter10 = paramenter10;
	}

	public String getParamenter2() {
		return paramenter2;
	}

	public void setParamenter2(String paramenter2) {
		this.paramenter2 = paramenter2;
	}

	public String getParamenter3() {
		return paramenter3;
	}

	public void setParamenter3(String paramenter3) {
		this.paramenter3 = paramenter3;
	}

	public String getParamenter4() {
		return paramenter4;
	}

	public void setParamenter4(String paramenter4) {
		this.paramenter4 = paramenter4;
	}

	public String getParamenter5() {
		return paramenter5;
	}

	public void setParamenter5(String paramenter5) {
		this.paramenter5 = paramenter5;
	}

	public String getParamenter6() {
		return paramenter6;
	}

	public void setParamenter6(String paramenter6) {
		this.paramenter6 = paramenter6;
	}

	public String getParamenter7() {
		return paramenter7;
	}

	public void setParamenter7(String paramenter7) {
		this.paramenter7 = paramenter7;
	}

	public String getParamenter8() {
		return paramenter8;
	}

	public void setParamenter8(String paramenter8) {
		this.paramenter8 = paramenter8;
	}

	public String getParamenter9() {
		return paramenter9;
	}

	public void setParamenter9(String paramenter9) {
		this.paramenter9 = paramenter9;
	}

	public String getSeq() {
		return seq;
	}

	public void setSeq(String seq) {
		this.seq = seq;
	}

	public String getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(String updateDate) {
		this.updateDate = updateDate;
	}
}