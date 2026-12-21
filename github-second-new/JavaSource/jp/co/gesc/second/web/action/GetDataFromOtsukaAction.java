//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.CheckOtsukaDataSendToESBService;
import jp.co.gesc.second.service.GetDataFromOtsukaService;
import jp.co.gesc.second.thread.CheckOtsukaDataSendToESBThread;
import jp.co.gesc.second.valueobject.ErrorLogVo;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
import jp.co.gesc.second.web.form.GetDataFromOtsukaForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: GetDataFromOtsukaAction.java (与信データ取込処理)
*　　　　 
* Created: 2013/03/12
* Original Author: Pang DeYong(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:41:48 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2013/03/22		WANGSHUAI		与信依頼データＥＳＢ送信処理
**/
public class GetDataFromOtsukaAction extends BaseAction {
	/**
	 * 1.大塚側から、受信した項目の値を取得する
	 * 2.与信データ取込処理にロック
	 * 3.受信データの整合チェックを実行した後で、「大塚商会申込情報」テーブルにデータを登録します。
	 * 4.申込データ整合性チェックを実行します。
	 * 5.与信依頼データＥＳＢへ送信します。
	 */
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		// 法人個人データ区分 true:法人/false:個人
		boolean boolHoujinKoujinFlg;
		
		GetDataFromOtsukaService fromOtsukaService =  (GetDataFromOtsukaService)getService("GetDataFromOtsukaService", request);
		logger.info("大塚側から受信IP=[" + request.getRemoteAddr() + "]");
		
		if (fromOtsukaService.otsukaIPFireWall(request.getRemoteAddr())) {
			return mapping.findForward("OtsukaResponse");
		}
		
		CheckOtsukaDataSendToESBService checkOtsukaService = (CheckOtsukaDataSendToESBService) getService("CheckOtsukaDataSendToESBService", request);
		
		//1.大塚側から、受信した項目の値を取得する
		GetDataFromOtsukaVo otsukaVo = fromOtsukaService.getOtsukaVoFromDataForm((GetDataFromOtsukaForm) form);
		
		//2.与信データ取込処理にロック
		boolean lockFlg = fromOtsukaService.checkOtsukaLock();
		
		//利用不可の場合、受信失敗として、取得した「NG時実行JavaScript」を送信する。　　
		if (lockFlg) {
			logger.info("大塚与信依頼処理がロックされました。");
			request.setAttribute("responseScript", otsukaVo.getNgjavascript());
		} 
		//利用可の場合、下記取込処理を実行する。
		else {
			// 法人の場合
			if (SystemConstant.HOJIN_KOJIN_KUBUN_HOJIN.equals(otsukaVo.getHojinid())) {
				// 法人個人データ区分=法人
				boolHoujinKoujinFlg = true;
				
				//　受信データ整合チェック
				List<String> errorMessages = new ArrayList<String>();
				// 3.受信データの整合チェックを実行した後で、「大塚商会申込情報」テーブルにデータを登録します。
				if(fromOtsukaService.checkOtsukaVo(otsukaVo, errorMessages)) {
					// チェック成功
					// データベースを登録
					int result = fromOtsukaService.insertIntoUN1M013Table(otsukaVo);
					if(result <= 0) {
						// 登録失敗
						logger.error("「大塚商会申込情報」へ登録失敗");
						// 運用管理者にメールを送信する
						checkOtsukaService.sendMailToManager(otsukaVo, errorMessages, "テーブル「大塚商会申込情報」へ登録失敗。ご確認ください。", "与信データ取込処理調査依頼");
						// エラーログテーブルにエラー情報を登録前、登録内容を準備
						ErrorLogVo errorLogVo = new ErrorLogVo();
						// 調査依頼管理№
						errorLogVo.setIraino(StringUtil.nullToBlank(otsukaVo.getIraino()));
						// 処理名
						errorLogVo.setSyorinm("与信依頼データ取込処理");
						// エラー表題
				        errorLogVo.setErrortitle("「大塚商会申込情報」へ登録エラー");
				        // エラー内容
				        errorLogVo.setErrormsg("「大塚商会申込情報」へ登録失敗");
				        // エラーログテーブルにエラー情報を登録
				        checkOtsukaService.insertIntoErrorLog(errorLogVo);
						// 返信：失敗
						request.setAttribute("responseScript", otsukaVo.getNgjavascript());
					} else {
						// 登録成功
						logger.info("「大塚商会申込情報」へ登録成功");
						// 新しいスレッドを開始する
						CheckOtsukaDataSendToESBThread checkOtsukaDataSendToESBThread = new CheckOtsukaDataSendToESBThread(otsukaVo, boolHoujinKoujinFlg, checkOtsukaService);
						new Thread(checkOtsukaDataSendToESBThread).start();
						// 返信：成功
						request.setAttribute("responseScript", otsukaVo.getOkjavascript());
					}
				} else {
					ErrorLogVo errorLogVo = new ErrorLogVo();
					if (StringUtil.nullToBlank(otsukaVo.getIraino()).getBytes().length <= 8) {
						// 調査依頼管理№
						errorLogVo.setIraino(StringUtil.nullToBlank(otsukaVo.getIraino()));
					}
					// 処理名
					errorLogVo.setSyorinm("与信依頼データ取込処理");
					// エラー表題
			        errorLogVo.setErrortitle("与信依頼受信エラー");
			        for (int index = 0; index < errorMessages.size(); index ++) {
			        	// エラー内容
			        	errorLogVo.setErrormsg(errorMessages.get(index));
			        	
			        	// エラーログテーブルにエラー情報を登録
			        	checkOtsukaService.insertIntoErrorLog(errorLogVo);
			        }
					
					// チェック失敗
					logger.error("与信依頼受信エラー");
					// 運用管理者にメールを送信する
					checkOtsukaService.sendMailToManager(otsukaVo, errorMessages, "大塚商会からの与信依頼データは下記の原因で受信できません。ご確認ください。", "大塚商会の与信依頼データ取込エラー");
					// 返信：失敗
					request.setAttribute("responseScript", otsukaVo.getNgjavascript());
				}
			} 
			// 個人データの場合、OKを返信して、審査結果がNGで大塚へ送信する
			else {
				logger.error("個人データの場合、OKを返信して、審査結果がNGで大塚へ送信する");
				// 法人個人データ区分=法人
				boolHoujinKoujinFlg = false;

				// 新しいスレッドを開始する
				CheckOtsukaDataSendToESBThread checkOtsukaDataSendToESBThread = new CheckOtsukaDataSendToESBThread(otsukaVo, boolHoujinKoujinFlg, checkOtsukaService);
				new Thread(checkOtsukaDataSendToESBThread).start();
				
				// 返信：成功
				request.setAttribute("responseScript", otsukaVo.getOkjavascript());
			}
		}

		return mapping.findForward("OtsukaResponse");
	}
}