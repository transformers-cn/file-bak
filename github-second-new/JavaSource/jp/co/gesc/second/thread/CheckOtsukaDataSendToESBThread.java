package jp.co.gesc.second.thread;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.service.CheckOtsukaDataSendToESBService;
import jp.co.gesc.second.valueobject.ErrorLogVo;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
/**
*
* File Name: CheckOtsukaDataSendToESBThread.java (大塚のデータをチェックした後で、ESBへ送信するThread)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0			2013/05/27		Jiangmq			新規作成
**/
public class CheckOtsukaDataSendToESBThread implements Runnable {

	// 大塚からデータ
	private GetDataFromOtsukaVo otsukaVo;
	
	// 法人個人データ区分 true:法人/false:個人
	private boolean boolHoujinKoujinFlg;
	
	// 大塚のデータをチェックした後で、ESBへ送信する
	private CheckOtsukaDataSendToESBService checkOtsukaService;
	
	public CheckOtsukaDataSendToESBThread (GetDataFromOtsukaVo otsukaVo, boolean boolHoujinKoujinFlg, CheckOtsukaDataSendToESBService checkOtsukaService) {
		this.otsukaVo = otsukaVo;
		this.boolHoujinKoujinFlg = boolHoujinKoujinFlg;
		this.checkOtsukaService = checkOtsukaService;
	}
	
	/**
	 * 法人の場合
	 * ・申込データの整合性チェック。
	 * ・与信依頼データＥＳＢ送信処理
	 * 個人の場合
	 * ・審査結果がNGで大塚へ送信する
	 */
	public void run() {
		try {
			// 法人の場合
			if (boolHoujinKoujinFlg) {
				// 申込データチェック
				List<String> errorMessages = new ArrayList<String>();
				boolean checkOtsukaData = checkOtsukaService.checkOtsukaRequestData(this.otsukaVo, errorMessages);
				if(checkOtsukaData) {
					// チェック成功
					//ＥＳＢ呼び出す前に、　「大塚商会申込情報」の「ESB送信フラグ 」= １：送信中
					this.otsukaVo.setSendesbflg(SystemConstant.SEND_ESBFLG_1);
					checkOtsukaService.updateSendEsbFLG(otsukaVo);
					
					// 与信依頼データＥＳＢへ送信　処理
					//MOD BY WANGSHUAI 20130322	FOR 与信依頼データＥＳＢ送信処理 START
					boolean toESB = checkOtsukaService.sendCreditDataToESB(this.otsukaVo);
					//MOD BY WANGSHUAI 20130322	FOR 与信依頼データＥＳＢ送信処理 END
					if(toESB) {
						// 成功
						//「大塚商会申込情報」の「ESB送信フラグ」に２（送信済）をセットする。
						this.otsukaVo.setSendesbflg(SystemConstant.SEND_ESBFLG_2);
						checkOtsukaService.updateSendEsbFLG(otsukaVo);
					} else {
						// 失敗
						//ADD BY WANGSHUAI 20130322 FOR 与信依頼データＥＳＢ送信処理 START
						//IT運用管理者へ発信する
						checkOtsukaService.sendMailToManager(otsukaVo, errorMessages, "大塚商会様の与信調査依頼はESBへ送信する際にエラーが発生しました。ご確認ください。", "与信調査依頼データESBへ送信失敗調査依頼");
						//エラーログテーブルにエラー情報を登録
						ErrorLogVo errorLogVo = new ErrorLogVo();
						errorLogVo.setNumseq(String.valueOf(otsukaVo.getNumseq()));
				        errorLogVo.setIraino(StringUtil.nullToBlank(otsukaVo.getIraino()));
				        errorLogVo.setSyorinm("ＥＳＢへ送信処理");
				        errorLogVo.setErrortitle("ＥＳＢ送信失敗");
				        errorLogVo.setErrormsg("ＥＳＢ送信失敗。");
				        
				        checkOtsukaService.insertIntoErrorLog(errorLogVo);
						//ADD BY WANGSHUAI 20130322 FOR 与信依頼データＥＳＢ送信処理 ENDT
						// 申込データベースのレコードのエラーフラグを更新する
						this.otsukaVo.setErrorflg(SystemConstant.ERROR_OTSUKA_2);
						this.otsukaVo.setSendesbflg(SystemConstant.SEND_ESBFLG_9);
						checkOtsukaService.updateFlag(otsukaVo);
					}
				} else {
					// チェック失敗
					// 申込変更以外のチェックがある場合
					if (checkOtsukaService.checkFailed(errorMessages)) {
						//「UN1M013（大塚商会申込情報）」の「ERRORFLG（エラーフラグ）」に１　整合性チェックエラー有をセットする。
						this.otsukaVo.setErrorflg(SystemConstant.ERROR_OTSUKA_1);
						checkOtsukaService.updateFlag(this.otsukaVo);
					}
					// Sales+ISR+IT運用管理者へメールを送信します。
					checkOtsukaService.sendMailToSalesISRAdmin(this.otsukaVo, errorMessages, "大塚商会様からの与信調査依頼は下記の原因で自動処理ができなくなりました。ご確認ください。");
					//エラーログテーブルにエラー情報を登録
					ErrorLogVo errorLogVo = new ErrorLogVo();
					errorLogVo.setNumseq(String.valueOf(otsukaVo.getNumseq()));
			        errorLogVo.setIraino(StringUtil.nullToBlank(otsukaVo.getIraino()));
			        errorLogVo.setSyorinm("与信依頼データ取込処理");
			        errorLogVo.setErrortitle("受信整合性チェック");
			        for (int index = 0; index < errorMessages.size(); index ++) {
			        	errorLogVo.setErrormsg(errorMessages.get(index));
			        	
			        	checkOtsukaService.insertIntoErrorLog(errorLogVo);
			        }
				}
			}
			// 個人の場合
			else {
				// 審査結果がNGで大塚へ送信する
				checkOtsukaService.sendNGRetInfoToOtsuka(otsukaVo);
			}
		} catch (Exception e) {
			if (boolHoujinKoujinFlg) {
				// 運用管理者にメールを送信する
				checkOtsukaService.sendMailToManager(otsukaVo, new ArrayList<String>(), "整合性チェック、ＥＳＢへ送信時、エラー発生しました、ご確認ください。", "与信データ取込処理調査依頼");
			}
			
			// エラーログテーブルにエラー情報を登録前、登録内容を準備
			ErrorLogVo errorLogVo = new ErrorLogVo();
			// シーケンスNO
			errorLogVo.setNumseq(String.valueOf(otsukaVo.getNumseq()));
			// 調査依頼管理№
			errorLogVo.setIraino(StringUtil.nullToBlank(otsukaVo.getIraino()));
			// 処理名
			errorLogVo.setSyorinm("与信依頼データ取込処理");
			// エラー表題
	        errorLogVo.setErrortitle("受信データ取込エラー");
	        // エラー内容
	        errorLogVo.setErrormsg(e.toString());
	        // エラーログテーブルにエラー情報を登録
	        checkOtsukaService.insertIntoErrorLog(errorLogVo);
		}
	}

}
