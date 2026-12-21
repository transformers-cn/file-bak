//Classification: GE Confidential
package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A029VO01;
import jp.co.gesc.second.valueobject.GupContractVO;


/**
*
* File Name: A029Service.java (ＷＥＢ申込(申込内容確認)サービスインタフェース)
*　　　　 
* Created: 2008/7/25
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:45:04 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/25		TengXiaoJun		新規作成
*	2.0		2009/9/24		WANGZHEN		電話申込（申込内容確認）
*	3.0		2010/06/18		HUDONG			ITO対応（WEBサービス－実装UNT003）
*	4.0		2013/03/11		WANGSHUAI		SECONDのQUEING化
*	5.0		2013/03/14		WANGSHUAI		SECONDのQUEING化
*	6.0		2015/06/25		Jiangmq			GUP
**/
public interface A029Service {	
	
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 init(A027VO01 a027vo01,String ukehou);
	
	//MOD BY WANGSHUAI 20130308 FOR WEB申込内容NUMSEQ START
	/**
	 * Oracle登録
	 * @param a027vo01
	 * @param a026vo01
	 * @return A029VO01
	 */
	public A029VO01 insertRegistinfoA029(A027VO01 a027vo01, A026VO01 a026vo01);	
	//MOD BY WANGSHUAI 20130308 FOR WEB申込内容NUMSEQ END
	
	/**
	 * メールを送信する。
	 * @param a027vo01
	 * @param a026vo01
	 * @return String
	 */
	public String sendMail(A026VO01 a026vo01, A027VO01 a027vo01);
	
	//	MOD BY WANGSHUAI 2013/03/14 FOR SECONDのQUEING化 START
	/**
	 * WEBService－「申込情報送信」を呼び出し、申込登録処理を行う
	 * @param a027vo01	
	 * @param a026vo01
	 * @param a029vo01
	 * @return A027VO01
	 */
	public A027VO01 getDataFromWebService(A027VO01 a027vo01, A026VO01 a026vo01, A029VO01 a029vo01);
	//	MOD BY WANGSHUAI 2013/03/14 FOR SECONDのQUEING化 END
	
	/**
	 * 法人名（法人呼称付き）を返却する.
	 * @return 法人名（法人区分付き）
	 * @param  hokoKbn   法人呼称区分
	 * @param  hokoZgKbn 法人呼称前後区分
	 * @param  keiNamN   法人名（法人呼称無し）
	 * @throws Exception 全てのエラー
	 */
	public String getHoKbnKeiNamN(String hokoKbn, String hokoZgKbn, String keiNamN);
	
	// ADD BY WANGZHEN FOR 電話申込対応 START
	/**
	 * <p>申込コメントのチェック関数</p>
	 * 
	 * @param A026VO01
	 * @return String
	 */
	public String checkInput(A026VO01 a026vo01);
	// ADD BY WANGZHEN FOR 電話申込対応 END
	// ADD 2015/06/25 Jiangmq for GUP Start
	public List<GupContractVO> getGupContratStatusList(GupContractVO gupContractVO);
	
	public void updateGupContractStatus(GupContractVO gupContractVO);
	
	public void insertGupContractStatus(GupContractVO gupContractVO);
	// ADD 2015/06/25 Jiangmq for GUP End
}