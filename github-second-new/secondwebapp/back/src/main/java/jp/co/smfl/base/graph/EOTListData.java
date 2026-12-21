package jp.co.smfl.base.graph;

import java.io.Serializable;
import java.util.List;

//@formatter:off
/**
 * 概要： 満了予定契約集計情報のVOクラス
 * 作成者： wd806998
 * 作成日: 2026/10/01
 * 変更履歴： 
 *   2026/10/01 wd806998 新規作成
 * 
 */
//@formatter:on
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
