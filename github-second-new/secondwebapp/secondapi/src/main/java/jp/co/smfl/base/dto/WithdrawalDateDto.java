package jp.co.smfl.base.dto;

import java.io.Serializable;

/**
 * 概要： WithdrawalDateDTO.java (引き落と年月のVOクラス)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class WithdrawalDateDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 引き落と年月1(画面表示用) */
	private String hikiOtoshimonth01;

	/** 引き落と年月2(画面表示用) */
	private String hikiOtoshimonth02;

	/** 引き落と年月1 */
	private String hikiOtoshimonth01YYYYMM;

	/** 引き落と年月2 */
	private String hikiOtoshimonth02YYYYMM;

	/** 支払回数1 */
	private String month1;

	/** 支払回数2 */
	private String month2;

	public String getHikiOtoshimonth01() {
		return hikiOtoshimonth01;
	}

	public void setHikiOtoshimonth01(String hikiOtoshimonth01) {
		this.hikiOtoshimonth01 = hikiOtoshimonth01;
	}

	public String getHikiOtoshimonth01YYYYMM() {
		return hikiOtoshimonth01YYYYMM;
	}

	public void setHikiOtoshimonth01YYYYMM(String hikiOtoshimonth01YYYYMM) {
		this.hikiOtoshimonth01YYYYMM = hikiOtoshimonth01YYYYMM;
	}

	public String getHikiOtoshimonth02() {
		return hikiOtoshimonth02;
	}

	public void setHikiOtoshimonth02(String hikiOtoshimonth02) {
		this.hikiOtoshimonth02 = hikiOtoshimonth02;
	}

	public String getHikiOtoshimonth02YYYYMM() {
		return hikiOtoshimonth02YYYYMM;
	}

	public void setHikiOtoshimonth02YYYYMM(String hikiOtoshimonth02YYYYMM) {
		this.hikiOtoshimonth02YYYYMM = hikiOtoshimonth02YYYYMM;
	}

	public String getMonth1() {
		return month1;
	}

	public void setMonth1(String month1) {
		this.month1 = month1;
	}

	public String getMonth2() {
		return month2;
	}

	public void setMonth2(String month2) {
		this.month2 = month2;
	}

}
