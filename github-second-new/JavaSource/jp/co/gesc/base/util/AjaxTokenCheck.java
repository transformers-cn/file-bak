package jp.co.gesc.base.util;

/**
* File Name: AjaxTokenCheck.java (AJAX用TOKENチェック用)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/15			Jiangmq		新規作成
**/
public class AjaxTokenCheck {
	
	//tokenId取得
	public static String getTokenId(String userId) {
		String tokenId = "";
		
		//システムミリ秒数
		tokenId = userId + System.currentTimeMillis();
		
		return tokenId;
	}
	
	/**
	 * tokenIdチェック<br>
	 * <br>
	 * 画面取得したtokenIdで、SESSIONにtokenIdと比較する<br>
	 * 同じ:false<br>
	 * 異なった:true<br>
	 * 
	 * @param tokenIdFromPage 画面のTokenId
	 * @param tokenIdFromSession セッションのTokenId
	 * @return 比較結果
	 */
	public static boolean checkTokenId (String tokenIdFromPage, String tokenIdFromSession) {
		//画面からtokenIdを取得できない場合
		if (StringUtil.isEmpty(tokenIdFromPage)) {
			//tokenIdチェック：失敗
			return true;
		}
		
		//sessionからtokenIdを取得できない場合
		if (StringUtil.isEmpty(tokenIdFromSession)) {
			//tokenIdチェック：失敗
			return true;
		}
		
		return !tokenIdFromPage.equals(tokenIdFromSession);
	}
	
}