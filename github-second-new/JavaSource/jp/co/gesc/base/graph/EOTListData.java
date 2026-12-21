package jp.co.gesc.base.graph;

import java.io.Serializable;
import java.util.List;

/**
 * 
 * File Name: EOTListData.java (満了予定契約件数)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
**/
public class EOTListData implements Serializable {

	private static final long serialVersionUID = -8563586104391944280L;
	
	/** 年(X軸のデータ) */
	private List<String> xData;
	
	/** 一次リース件数(Y1軸のデータ) */
	private List<Double> yData1;
	
	/** 再リース件数(Y2軸のデータ) */
	private List<Double> yData2;
	public List<String> getXData() {
		return xData;
	}
	public void setXData(List<String> data) {
		xData = data;
	}
	public List<Double> getYData1() {
		return yData1;
	}
	public void setYData1(List<Double> data1) {
		yData1 = data1;
	}
	public List<Double> getYData2() {
		return yData2;
	}
	public void setYData2(List<Double> data2) {
		yData2 = data2;
	}
}
