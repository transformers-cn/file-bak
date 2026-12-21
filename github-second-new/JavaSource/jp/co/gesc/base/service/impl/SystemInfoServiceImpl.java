package jp.co.gesc.base.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.dao.SystemInfoDao;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.base.valueobject.UserAppVO;

/**
 * ビジネス以外のシステム共用のサービス層の具体な実現
 */
public class SystemInfoServiceImpl extends BaseBusinessServiceImpl implements SystemInfoService {

	SystemInfoDao systemInfoDao;
	SystemInfoDao systemUserInfoDao;

	/**
	 * <p>登録ユーザーのIDによって、ユーザーの情報を取る</p>
	 * 
	 * @param userid			登録ユーザーID
	 * @param userpwd			登録ユーザーパスワード
	 */
	public UserAppVO getUserInfoByID(String userid, String userpwd) {
		
		return this.systemUserInfoDao.getUserInfoByID(userid, userpwd);
	}

	/**
	 * <p>Secondシステムお知らせ内容を取る</p>
	 * 
	 */
	public List getSIInformationList() {
		return this.systemInfoDao.getSIInformationList();
	}
	
	/**
	 * <p>登録ユーザーのアクセス権限を読み取る</p>
	 * 
	 * @param userid			登録ユーザーID
	 */
	public Map getUserAccessInfoByID(String userid) {
		return this.systemUserInfoDao.getUserAccessInfoByID(userid);
	}
	/**
	 *getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *
	 *@param collectionID 共通マスタの区分ID
	 */
	private CTSVO[] getALLElements(ArrayList list, String collectionID) {
		CTSVO[] element = new CTSVO[list.size()+1];
		element[0] = new CTSVO();
		element[0].setElementID("");
		element[0].setElementName("");
		for (int i=1; i<list.size()+1; i++) {
			element[i] = (CTSVO)list.get(i-1);
		}
		return element;
	}
	/**
	 *getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *
	 *@param collectionID 共通マスタの区分ID
	 */
	public CTSVO[] getALLElements(String collectionID) {
		ArrayList list = (ArrayList)getCTSCommonTable(collectionID);
		return getALLElements(list, collectionID);
	}
	
	/**
	 *getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *与えられた配列を取り除く作用をする機能をもつ
	 *
	 *@param collectionID 共通マスタの区分ID
	 *@param filterArray フィルタしよう配列
	 */
	public CTSVO[] getALLElements(String collectionID, String[] filterArray) {
		ArrayList realList = (ArrayList)getCTSCommonTable(collectionID);
		ArrayList list = new ArrayList();
		boolean equalsFlg = false;
		for (int a=0; a<realList.size(); a++) {
			equalsFlg = false;
			for (int b=0; b<filterArray.length; b++) {
				if (filterArray[b].equals(((CTSVO)realList.get(a)).getElementID())) {
					equalsFlg = true;
					break;
				}
			}
			if (!equalsFlg) {
				list.add(realList.get(a));
			}
		}

		return getALLElements(list, collectionID);
	}

	/**
	 *getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *与えられた配列を取り除く作用をする機能をもつ
	 *
	 *@param collectionID 共通マスタの区分ID
	 *@param filterArray フィルタしよう配列
	 */
	public CTSVO[] getALLElements(String collectionID, String filterString) {
		return getALLElements(collectionID, StringUtil.split(filterString, ","));
	}
	/**
	 *指定の区分IDにより、DBまたはメモリからCTSのデータを読み出す。
	 *Ibatisが提供したキャッシュ機能を使うため、App起動の際、DBをアクセスする。
	 *上記以外の場合、メモリからデータを取得
	 *
	 *@param collectionID 共通マスタの区分ID
	 */
	private Collection getCTSCommonTable(String collectionID) {
		if ((collectionID == null)||("".equals(collectionID))) {
			if (logger.isDebugEnabled()) {
				logger.debug("指定のTableIDはNULLです。");
			}
			return null;
		}
		//String appDate = GEFSAsOfDateUtil.getInstance().getAsOfDateByString();
		long startTime = System.currentTimeMillis();
		List ret = systemInfoDao.getCTSCommonTable(collectionID);
		long endTime = System.currentTimeMillis();
		if (logger.isDebugEnabled()) {
			logger.debug(collectionID+"の取得時間は"+(endTime-startTime)+"ミリ秒です。");
		}
		return ret;
	}

	/**
	 *アプリケーション起動の初期、DBに存在しているテーブルIDをすべて読み出す。
	 *そうすると、Ibatisが提供したキャッシュ機能を利用して、
	 *その後の処理では、メモリから直接的にデータを取得することが出来る
	 */
	public void loadAllData() {
		ArrayList allCtsTable = (ArrayList)systemInfoDao.getAllCTSCommonTable();
		Iterator ite = allCtsTable.iterator();
		while (ite.hasNext()){
			getCTSCommonTable((String)ite.next());
		}
	}

	/**
	 *アプリケーション起動の初期、都道府県DBに存在しているデータをすべて読み出す。
	 *そうすると、Ibatisが提供したキャッシュ機能を利用して、
	 *その後の処理では、メモリから直接的にデータを取得することが出来る
	 */
	public void loadKnjtdkanjiList() {

		systemInfoDao.getKnjtdkanjiList();				
	}
	/**
	 *Ibatisが提供したキャッシュ機能を利用して、都道府県データを検索する
	 *
	 */
	public CTSVO[] getKnjtdkanjiList() {
		ArrayList ret = (ArrayList)systemInfoDao.getKnjtdkanjiList();
		return getALLElements(ret,"UN2M033");
	}

	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
	/**
	 *契約照会画面で、検索条件「ステータス」を取得します
	 *
	 */
	public CTSVO[] getStateListForContractSearch() {
		ArrayList ret = (ArrayList)systemInfoDao.getStateListForContractSearch();
		CTSVO[] arryContractState = getALLElements(ret,"");
		if (arryContractState != null && arryContractState.length > 0) {
			if (StringUtil.isEmpty(arryContractState[0].getElementID())) {
				arryContractState[0].setElementName(SystemConstant.CONTRACT_STATE_ALL);
			}
		}
		return arryContractState;
	}
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End
	
	/**
	 * DAO対象のゲットメソッド
	 */
	public SystemInfoDao getSystemInfoDao() {
		return systemInfoDao;
	}
	/**
	 * DAO対象のセットメソッド
	 */
	public void setSystemInfoDao(SystemInfoDao systemInfoDao) {
		this.systemInfoDao = systemInfoDao;
	}
	
	/**
	 * ログインユーザー情報取得用
	 */
	public SystemInfoDao getSystemUserInfoDao() {
		return systemUserInfoDao;
	}

	public void setSystemUserInfoDao(SystemInfoDao systemUserInfoDao) {
		this.systemUserInfoDao = systemUserInfoDao;
	}

	/**
	 * <p>指定フィールドとCTSコードでCTS名称を取得</p>
	 * 
	 */	
	public String getCodeName(String field,String code) {
		// 指定フィールドのCTSオブジェックト集合を取得
		CTSVO[] baseCTSVO = this.getALLElements(field);
		
		// CTS集合をループして（コード="",名称="-"というオブジェックトをフィルタする）、
		// 指定区分コードで対応の区分名称を取得
		for (int i=1;i<baseCTSVO.length;i++) {
			CTSVO objCTSVO = (CTSVO)baseCTSVO[i];
			if (code!=null && code.equals(objCTSVO.getElementID())) {
				return objCTSVO.getElementName();
			}
		}
		return "";		
	}

	@Override
	public CTSVO[] getAllCompanyStoresByStoreCode(String storeCode) {
		ArrayList ret = (ArrayList)systemInfoDao.getAllCompanyStoresByStoreCode(storeCode);
		CTSVO[] arryStoreInfo = getALLElements(ret,"");
		if (arryStoreInfo != null && arryStoreInfo.length > 0) {
			if (StringUtil.isEmpty(arryStoreInfo[0].getElementID())) {
				arryStoreInfo[0].setElementName(SystemConstant.STORE_CODE_SEARCH_ALL);
			}
		}
		return arryStoreInfo;
	}

	// add 2015/06/01 Jiangmq for second+ Start
	@Override
	public List getCommonInfoFromCommonMaster(String infoType) {
		return systemInfoDao.getCommonInfoFromCommonMaster(infoType);
	}
	// add 2015/06/01 Jiangmq for second+ End

	// 20160118 add by shanyi for Digital Marting start
	@Override
	public CTSVO[] getTalkStateListForCampaign(String stateCd) {
		ArrayList ret = (ArrayList)systemInfoDao.getTalkStateListForCampaign(stateCd);
		CTSVO[] arryTalkState = getALLElements(ret,"");
		return arryTalkState;
	}
	// 20160118 add by shanyi for Digital Marting end
}
