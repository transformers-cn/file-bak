//Classification: GE Confidential
package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
import jp.co.gesc.second.web.form.GetDataFromOtsukaForm;

/**
*
* File Name: GetDataFromOtsukaService.java (大塚側からデータを取得)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
**/
public interface GetDataFromOtsukaService {
	
	/**
	 * 大塚側からデータをVOにセットする
	 * @param form
	 * @return getDataFromOtsukaVo
	 */
	public GetDataFromOtsukaVo getOtsukaVoFromDataForm(GetDataFromOtsukaForm form)  throws Exception;
	
	/**
	 * 受信データの整合チェック
	 * @param otsukaVo
	 * @param errorMessages
	 * @return checkFlg
	 */
	public boolean checkOtsukaVo(GetDataFromOtsukaVo otsukaVo, List<String> errorMessages)  throws Exception;
	
	/**
	 * 「大塚商会申込情報」テーブルへインサート（登録）する
	 * @param vo
	 * @return insertCount
	 */
	public int insertIntoUN1M013Table(GetDataFromOtsukaVo vo)  throws Exception;
	
	/**
	 * 与信データ取込処理にロック
	 * @param tableNameList
	 * @return lockFlg true:lock/false:unlock
	 */
	public boolean checkOtsukaLock()  throws Exception;
	
	/**
	 * 大塚受信IP FIREWALL
	 * @param ip
	 * @return true:IPが合わない/false:IPが合わる
	 */
	public boolean otsukaIPFireWall(String ip)  throws Exception;
}