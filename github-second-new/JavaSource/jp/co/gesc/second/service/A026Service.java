//Classification: GE Confidential
package jp.co.gesc.second.service;

//2016/08/05 add by LiuChong for AutoComplete Start
import java.util.List;

//2016/08/05 add by LiuChong for AutoComplete End
import jp.co.gesc.second.valueobject.A026VO01;

/**
*
* File Name: A026Service.java (ＷＥＢ申込(ご担当者情報確認)サービスインタフェース)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:36:44 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/9		TengXiaoJun		新規作成
*	2.0		2009/9/18		WANGZHEN		電話申込（担当者情報確認）
*   3.0     2016/08/05      LiuChong        AutoComplete
**/
public interface A026Service {

	/**
	 * <p>「ユーザーID」によって「ユーザーの情報」を得ます</p>
	 * 
	 * @param USER_ID
	 * @return A026VO01
	 */
	public A026VO01 getUserInfo(A026VO01 a026vo01);
	
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） START
	/**
	 * <p>担当者入力情報のチェック関数</p>
	 * 
	 * @param A026VO01
	 * @return A026VO01
	 */
	public A026VO01 checkInput(A026VO01 a026vo01);	
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） END

	//　2016/08/05 add by LiuChong for AutoComplete Start
	public List getAutoComList(String storeCode);

	public List getAutoComListSales(String storeCode,String hontenCode);
	//　2016/08/05 add by LiuChong for AutoComplete End
}