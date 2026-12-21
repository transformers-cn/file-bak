package jp.co.smfl.second.service.impl;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.cache.CacheBase;
import jp.co.smfl.base.cache.GraphCacheFactory;
import jp.co.smfl.base.cache.LfuCache;
import jp.co.smfl.base.cache.GraphCacheFactory.GraphCacheHolder;
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.CommonMasterDto;
import jp.co.smfl.base.mapper.SystemInfoMapper;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.cache.CropListCache;
import jp.co.smfl.second.dto.CropListDto;
import jp.co.smfl.second.dto.GuideInfoDto;
import jp.co.smfl.second.dto.SecondDto;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;
import jp.co.smfl.second.mapper.SecondMapper;
import jp.co.smfl.second.service.ApproveDataService;
import jp.co.smfl.second.service.EOTGridListService;
import jp.co.smfl.second.service.EOTListService;
import jp.co.smfl.second.service.SecondService;
import jp.co.smfl.second.service.WinDataService;

/**
 * 概要： SecondServiceImpl.java (閉塞処理サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
@Service
public class SecondServiceImpl extends BaseBusinessServiceImpl implements SecondService {

	// cacheを取得
	private final LfuCache<String, Object> cache;

	public SecondServiceImpl() {
		GraphCacheHolder graphCacheHolder = GraphCacheFactory.create();
		cache = graphCacheHolder.getCache();
	}

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	@Autowired
	GetCacheDataFromDBMapper getCacheDataFromDBMapper;

	@Autowired
	private SecondMapper secondMapper;

	SecondDto secondDto = new SecondDto();

	@Autowired
	SystemInfoMapper systemInfoMapper;

	// 満了予定契約件数グラフデータ初期化サービス
	@Autowired
	EOTListService eotListService;

	// 申込件数・承認率グラフデータ初期化サービス
	@Autowired
	ApproveDataService approveDataService;

	// 成約件数・金額グラフデータ初期化サービス
	@Autowired
	WinDataService winDataService;

	// 満了予定契約サービス
	@Autowired
	EOTGridListService eotGridListService;

	public int IsDBEnale(List<String> tableNameList) {

		// 処理フラグ変数
		int numFlagSum = 0;

		// テーブルの名前変数
		String tableList = "('";

		// テーブル名前を取得
		if (tableNameList == null || tableNameList.size() == 0) {

			// テーブル利用不可能
			return 0;
		} else {
			// get list value,then create the string
			for (int i = 0; i < tableNameList.size(); i++) {
				tableList = tableList + (String) tableNameList.get(i) + "','";
			}
		}
		tableList = tableList.substring(0, tableList.length() - 2) + ")";

		// DBからテーブルの名前を取得
		secondDto.setAnktblname(tableList);
		//List<SecondDto> dbList = getSerachList(secondDto);
		List<SecondDto> dbList = getSerachList(tableNameList);

		// フラグを取得
		if ((dbList != null) && (dbList.size() > 0)) {

			// フラグ変数
			int dbNumFlagLong = ((SecondDto) dbList.get(0)).getNumFlag();

			// テーブル利用可能
			if (dbNumFlagLong == 0) {
				numFlagSum = 1;
			}
		}
		return numFlagSum;
	}

	// テーブル情報照会
	public List<SecondDto> getSerachList(List<String> tableNameList) {
		return secondMapper.getSerachListIsDBEnable(tableNameList);
	}

	/**
	 * ログインの場合、データを取得した、CACHEへ保存する
	 * 
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @param userId         ユーザーID
	 */
	public void getCacheDataFromDB(String anksplhonhancd, String anksplbuegycd, String userId) {

		// userIdが存在する場合、ユーザーがログインしています、CACHEをクリアします
		if (!StringUtil.isBlank(userId)) {
			logger.debug("userIdが存在、CACHEをクリア！");
			cache.clear();
			;
		}
		// 満了予定契約集計情報
		eotListService.getEOTList(anksplhonhancd, anksplbuegycd);
		// 申込件数・承認件数
		approveDataService.getApproveData(anksplhonhancd, anksplbuegycd);
		// 成約件数、金額
		winDataService.getWinData(anksplhonhancd, anksplbuegycd);
		// 満了予定契約
		eotGridListService.getEotGridList(anksplhonhancd, anksplbuegycd, "");
	}

	/**
	 * 日本GEからの案内情報を取得する
	 * 
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return guideInfoDto 案内情報
	 */
	public GuideInfoDto getGuideInfo(String anksplhonhancd, String anksplbuegycd) {

		// ストアコードより、日本GEからの案内情報を取得する
		GuideInfoDto guideInfoDto = secondMapper.getGuideInfo(anksplhonhancd, anksplbuegycd);

		if (guideInfoDto != null) {

			// 写真のパスを再編集する(写真無の場合、デフォルト写真を表示する)
			if (StringUtil.isBlank(guideInfoDto.getPhotoFilePath())) {
				guideInfoDto.setPhotoFilePath(SystemConstant.DEFAULT_PHOTO_SESSION_VALUE);
			} else {
				guideInfoDto.setPhotoFilePath(StringUtil.nullToBlank(guideInfoDto.getPhotoFilePath()));
			}

			// フォマットメッセージの編集
			String formatMessage = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.MSG021);
			formatMessage = formatMessage.replaceAll("\\{0\\}", guideInfoDto.getContactName());
			formatMessage = formatMessage.replaceAll("\\{1\\}", StringUtil.nullToBlank(guideInfoDto.getMailAddr()));
			guideInfoDto.setFormatMessage(formatMessage);
		} else {
			guideInfoDto = new GuideInfoDto();
		}

		return guideInfoDto;
	}

	/**
	 * ログインの場合、法人格情報を取得した、CACHEへ保存する
	 * 
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @param userId         ユーザーID
	 */
	public void getCropCacheDataFromDB(String anksplhonhancd, String anksplbuegycd, String userId) {

		// userIdが存在する場合、ユーザーがログインしています、CACHEをクリアします
		if (!StringUtil.isBlank(userId)) {
			logger.debug("userIdが存在、CACHEをクリア！");
			cache.clear();
		}
		// 法人格情報
		this.getCropList(anksplhonhancd, anksplbuegycd);

	}

	/**
	 * 法人格を取得する
	 *
	 * @param anksplhonhancd サプライヤ本社コード
	 * @param anksplbuegycd  サプライヤ営業所コード
	 * @return List 法人格
	 */
	@SuppressWarnings("unchecked")
	public List<CropListDto> getCropList(String anksplhonhancd, String anksplbuegycd) {
		// 法人格情報のCacheを作成する
		CropListCache croplistCache = new CropListCache();

		// 検索条件の設定
		croplistCache.setAnksplbuegycd(anksplbuegycd);
		croplistCache.setAnksplhonhancd(anksplhonhancd);

		// CacheのKey値を設定
		String CropCacheKey = anksplhonhancd + anksplbuegycd + SystemConstant.HYOUJI_CACHE_CROPLIST;

		// Cacheから成約件数、金額データを抽出する
		return CacheBase.getListFromCache(CropCacheKey, croplistCache, getCacheDataFromDBMapper);
	}

	public String getAlertMailTo() {
		// UN1M999にメールのTOを取得
		List<CommonMasterDto> alertmailAddrList = systemInfoMapper.getCommonInfoFromCommonMaster("ALERT_MAIL");
		String toStr = "";
		if (alertmailAddrList.size() == 1) {
			toStr = alertmailAddrList.get(0).getParamenter1();
		} else if (alertmailAddrList.size() > 1) {
			for (int i = 0; i < alertmailAddrList.size(); i++) {
				toStr = toStr + alertmailAddrList.get(i).getParamenter1() + ",";
			}
			toStr = toStr.substring(0, toStr.length() - 1);
		}
		return toStr;
	}

	/**
	 * IPアドレスを取得する。
	 * 
	 * @param request
	 * @return IPアドレス
	 */
	public String getIpAddr(HttpServletRequest request) {
		StringBuffer ipString = new StringBuffer();
		// IP Header
		String[] ipFrom = { "x-forwarded-for", "Proxy-Client-IP", "WL-Proxy-Client-IP", "Other" };
		String ipAddr = "";
		for (String ipkbn : ipFrom) {
			// IPアドレスの取得する。
			if (!ipkbn.equals("Other")) {
				ipAddr = request.getHeader(ipkbn);
			} else {
				ipAddr = request.getRemoteAddr();
			}
			logger.info("ipFrom " + ipkbn + ":" + ipAddr);
			// SQL用IPアドレス
			if (!StringUtil.isBlank(ipAddr) && !"unknown".equalsIgnoreCase(ipAddr)) {
				String[] ips = ipAddr.split(",");
				for (String perId : ips) {
					if (perId == null) {
						continue;
					}
					ipString.append(perId.trim() + ",");
				}
			}
		}
		String ip = ipString.toString().substring(0, ipString.toString().length() - 1);
		logger.info("Request IP Address:" + ip);
		return ip;
	}
}
