package jp.co.gesc.second.service.impl;
import java.util.List;

import jp.co.gesc.base.cache.CacheBase;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.cache.CropListCache;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.dao.SecondDao;
import jp.co.gesc.second.service.ApproveDataService;
import jp.co.gesc.second.service.EOTGridListService;
import jp.co.gesc.second.service.EOTListService;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.WinDataService;
import jp.co.gesc.second.valueobject.GuideInfoVO;
import jp.co.gesc.second.valueobject.SecondVO;
import net.sf.ehcache.CacheManager;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


/**
* Classification: GE Confidential
* File Name: SecondServiceImpl.java (閉塞処理サービス実装)
*　　　　 
* Created: 2008/7/30
* Original Author: Sun Yao(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/30		Sun Yao		新規作成
*	2.0		2013/11/14		Jiangmq		GEA2_SECOND-ログイン制御
*	3.0		2014/04/22		Sunjiayang	GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*	4.0		2015/06/02		Jiangmq		GUP
**/
public class SecondServiceImpl extends BaseBusinessServiceImpl implements SecondService {
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private SecondDao seconddao;
	
	SecondVO secondvo = new SecondVO();

	public int IsDBEnale(List tableNameList){
		
		//処理フラグ変数
		int numFlagSum = 0;
		
		//テーブルの名前変数
		String tableList = "('";
		
		//テーブル名前を取得
		if (tableNameList == null || tableNameList.size() == 0) {
			
			//テーブル利用不可能
			return 0;
		}else{
			//get list value,then create the string 
			for (int i = 0; i < tableNameList.size(); i++) {
				tableList = tableList +(String) tableNameList.get(i) + "','";			
			}
		}
		tableList = tableList.substring(0, tableList.length() -2) + ")";
		
		//DBからテーブルの名前を取得
		secondvo.setAnktblname(tableList);
		List dbList = getSerachList(secondvo);
		
		//フラグを取得
		if ((dbList != null) && (dbList.size() > 0)){
			
			//フラグ変数
			int dbNumFlagLong = ((SecondVO)dbList.get(0)).getNumFlag();
			
			//テーブル利用可能
			if (dbNumFlagLong == 0) {
				numFlagSum = 1;
			}
		} 
		return numFlagSum;
	}
	
	//テーブル情報照会 
	public List getSerachList(SecondVO secondvo) {
		
		
		return seconddao.getSerachList(secondvo);
	}
	
	//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御 Start
	// 満了予定契約件数グラフデータ初期化サービス
	private EOTListService eotListService;
	
	// 申込件数・承認率グラフデータ初期化サービス
	private ApproveDataService approveDataService;
	
	// 成約件数・金額グラフデータ初期化サービス
	private WinDataService winDataService;
	
	// 満了予定契約サービス
	private EOTGridListService eotGridListService;
	
	public ApproveDataService getApproveDataService() {
		return approveDataService;
	}

	public void setApproveDataService(ApproveDataService approveDataService) {
		this.approveDataService = approveDataService;
	}

	public EOTListService getEotListService() {
		return eotListService;
	}

	public void setEotListService(EOTListService eotListService) {
		this.eotListService = eotListService;
	}

	public WinDataService getWinDataService() {
		return winDataService;
	}

	public void setWinDataService(WinDataService winDataService) {
		this.winDataService = winDataService;
	}

	public EOTGridListService getEotGridListService() {
		return eotGridListService;
	}

	public void setEotGridListService(EOTGridListService eotGridListService) {
		this.eotGridListService = eotGridListService;
	}

	/**
	 * ログインの場合、データを取得した、CACHEへ保存する
	 * 
	 * @param storeCd ストアコード
	 * @param userId ユーザーID
	 */
	public void getCacheDataFromDB(String storeCd, String userId) {
		
		//userIdが存在する場合、ユーザーがログインしています、CACHEをクリアします
		if (!StringUtil.isBlank(userId)) {
			logger.debug("userIdが存在、CACHEをクリア！");
			CacheManager.getInstance().clearAll();
		}
		//満了予定契約集計情報
		eotListService.getEOTList(storeCd);
		//申込件数・承認件数
		approveDataService.getApproveData(storeCd);
		//成約件数、金額
		winDataService.getWinData(storeCd);
		//満了予定契約
		//mod 2015/06/02 Jiangmq for GUP
		eotGridListService.getEotGridList(storeCd, "");
	}
	
	/**
	 * 日本GEからの案内情報を取得する
	 * 
	 * @param storeCd ストアコード
	 * @return guideInfoVO 案内情報
	 */
	public GuideInfoVO getGuideInfo(String storeCd) {

		// ストアコードより、日本GEからの案内情報を取得する
		GuideInfoVO guideInfoVO = seconddao.getGuideInfo(storeCd);

		if (guideInfoVO != null) {

			// 写真のパスを再編集する(写真無の場合、デフォルト写真を表示する)
			if (StringUtil.isBlank(guideInfoVO.getPhotoFilePath())) {
				guideInfoVO.setPhotoFilePath(SystemConstant.DEFAULT_PHOTO_SESSION_VALUE);
			} else {
				guideInfoVO.setPhotoFilePath(StringUtil.nullToBlank(guideInfoVO.getPhotoFilePath()));
			}

			// フォマットメッセージの編集
			String formatMessage = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.MSG021);
			formatMessage = formatMessage.replaceAll("\\{0\\}", guideInfoVO.getContactName());
			formatMessage = formatMessage.replaceAll("\\{1\\}", StringUtil.nullToBlank(guideInfoVO.getMailAddr()));
			guideInfoVO.setFormatMessage(formatMessage);
		} else {
			guideInfoVO = new GuideInfoVO();
		}

		return guideInfoVO;
	}
	// ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御 End
	
	// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
	
	/** GetCacheDataFromDBDao */
	private GetCacheDataFromDBDao getCacheDataFromDB;


	public GetCacheDataFromDBDao getGetCacheDataFromDB() {
		return getCacheDataFromDB;
	}

	public void setGetCacheDataFromDB(GetCacheDataFromDBDao getCacheDataFromDB) {
		this.getCacheDataFromDB = getCacheDataFromDB;
	}
	
	/**
	 * ログインの場合、法人格情報を取得した、CACHEへ保存する
	 * 
	 * @param storeCd ストアコード
	 * @param userId ユーザーID
	 */
	public void getCropCacheDataFromDB(String storeCd, String userId) {
		
		//userIdが存在する場合、ユーザーがログインしています、CACHEをクリアします
		if (!StringUtil.isBlank(userId)) {
			logger.debug("userIdが存在、CACHEをクリア！");
			CacheManager.getInstance().clearAll();
		}
		//法人格情報
		this.getCropList(storeCd);

	}
	
	/**
	 * 法人格を取得する
	 *
	 * @param storeId　ストアコード
	 * @return List 法人格
	 */
	@SuppressWarnings("unchecked")
	public List getCropList(String storeId) {
		// 法人格情報のCacheを作成する
		CropListCache croplistCache = new CropListCache();

		// 検索条件の設定
		croplistCache.setStoreId(storeId);

		// CacheのKey値を設定
		String CropCacheKey = storeId + SystemConstant.HYOUJI_CACHE_CROPLIST;

		// Cacheから成約件数、金額データを抽出する
		return CacheBase.getListFromCache(SystemConstant.GRAPH_CACHE, CropCacheKey, croplistCache,
				getCacheDataFromDB);
	}
	// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
	public SecondDao getSeconddao() {
		return seconddao;
	}

	public void setSeconddao(SecondDao seconddao) {
		this.seconddao = seconddao;
	}
}