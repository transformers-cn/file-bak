//Classification: GE Confidential
package jp.co.gesc.second.service;

import java.util.List;
import java.util.Map;

import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.ErrorLogVo;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;

/**
*
* File Name: CheckOtsukaDataSendToESBService.java (大塚のデータをチェックした後で、ESBへ送信する)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2313/03/21		WANGSHUAI		与信依頼データＥＳＢ送信処理
*	3.0		2013/06/06		Jiangmq			SBK:0009900023 既存申込チェック
**/
public interface CheckOtsukaDataSendToESBService {
	
	/**
	 * 申込データチェック
	 * <br>
	 * @param vo
	 * @return
	 */
	public boolean checkOtsukaRequestData(GetDataFromOtsukaVo vo, List<String> errorMessages) throws Exception;
	
	//ADD BY WANGSHUAI 20130321 FOR 与信依頼データＥＳＢ送信処理 START	
	/**
	 * 与信依頼データＥＳＢへ送信
	 * @param GetDataFromOtsukaVo
	 * @return
	 */
	public boolean sendCreditDataToESB(GetDataFromOtsukaVo GetDataFromOtsukaVo) throws Exception;
	
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public boolean updateSendEsbFLG(GetDataFromOtsukaVo vo) throws Exception;
	//ADD BY WANGSHUAI 20130321 FOR 与信依頼データＥＳＢ送信処理 END
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public boolean updateFlag(GetDataFromOtsukaVo vo) throws Exception;
		
	/**
	 * 与信依頼受信チェック失敗の時、運用管理者へこのメールを発信する
	 * <br>
	 * @param vo
	 * @param errorMessages
	 */
	public void sendMailToManager(GetDataFromOtsukaVo vo, List<String> errorMessages, String mailContentTitle, String mailSubject);
	
	/**
	 * エラーログテーブルにエラー情報を登録
	 * <br>
	 * @param vo
	 */
	public void insertIntoErrorLog(ErrorLogVo errorLogVo);
	
	/**
	 * 整合性チェック失敗に申込変更以外のチェックがある判断
	 * <br>
	 * @param errorMessages
	 * @return 
	 */
	public boolean checkFailed(List<String> errorMessages) throws Exception;
	
	/**
	 * Sales+ISR+IT運用管理者へメールを送信します
	 * <br>
	 * @param vo
	 */
	public void sendMailToSalesISRAdmin(GetDataFromOtsukaVo vo, List<String> errorMessages, String mailContentTitle) throws Exception;
	
	/**
	 * 個人の場合、審査結果がNGで大塚へ送信する
	 * <br>
	 * @param vo
	 * @return 
	 */
	public void sendNGRetInfoToOtsuka(GetDataFromOtsukaVo vo) throws Exception;
	
	//ADD 2013/06/06 Jiangmq SBK:0009900023 既存申込チェック Start
	/**
	 * 大塚から取り込んだデータは、ITOで既に登録チェック
	 * <br>
	 * @param vo
	 * @return 存在した整理No
	 */
	public String isExistInITO (GetDataFromOtsukaVo vo) throws Exception;
	//ADD 2013/06/06 Jiangmq SBK:0009900023 既存申込チェック End
}