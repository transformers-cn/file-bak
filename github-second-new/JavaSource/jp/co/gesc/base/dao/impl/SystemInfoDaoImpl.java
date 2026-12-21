package jp.co.gesc.base.dao.impl;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.gesc.base.dao.SystemInfoDao;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.base.valueobject.UserAppVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
 * 業務処理以外の対象のDAO具象クラス
 */
public class SystemInfoDaoImpl extends SqlMapClientDaoSupport implements SystemInfoDao {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	/**
	 * <p>登録ユーザーのアクセス権限を読み取る</p>
	 * 
	 * @param userid			登録ユーザーID
	 */
	public Map getUserAccessInfoByID(String userid) {
		if (logger.isDebugEnabled()) {
			try {
				logger.debug("###分離レベル###："+getSqlMapClientTemplate().getDataSource().getConnection().getTransactionIsolation());
			} catch (SQLException e) {
				// TODO 自動生成された catch ブロック
				e.printStackTrace();
			}
		}
		Map para = new HashMap();
		para.put("userid", userid);
		return getSqlMapClientTemplate().queryForMap("getUserAccessInfoByID", para, "appliID");
	}

	/**
	 * <p>登録ユーザーのIDによって、ユーザーの情報を取る</p>
	 * 
	 * @param userid			登録ユーザーID
	 * @param userpwd			登録ユーザーパスワード
	 */
	public UserAppVO getUserInfoByID(String userid, String userpwd) {
		Map para = new HashMap();
		para.put("userid", userid);
		para.put("userpwd", userpwd);
		return (UserAppVO) getSqlMapClientTemplate().queryForObject("getUserInfoByID", para);
	}
	
	/**
	 * <p>SelectorIDとシステムデフォルト時間で、DBからCTS情報を読み取る</p>
	 * 
	 * @param selectorID Selector区分
	 * @param appDate システム時間
	 */
	public List getCTSCommonTable(String selectorID) {
		Map para = new HashMap();
		para.put("SELECTOR_ID", selectorID);
		return getSqlMapClientTemplate().queryForList("getCTSCommonTable", para);
	}
	
	/**
	 * <p>都道府県DBに存在しているデータリストを取る</p>
	 * 
	 */
	public List getKnjtdkanjiList() {

		return getSqlMapClientTemplate().queryForList("getKnjtdkanjiList",null);
	}
	
	/**
	 * <p>DBに存在しているテーブルIDのリストを取る</p>
	 * 
	 */
	public List getAllCTSCommonTable() {
		return getSqlMapClientTemplate().queryForList("getAllCTSCommonTable", null);
	}

	/**
	 * <p>Secondシステムお知らせ内容を取る</p>
	 * 
	 */
	public List getSIInformationList() {
		return getSqlMapClientTemplate().queryForList("getSIInformationList", null);
	}
	
	/**
	 * <p>SECOND通用マスタから、運用管理者メールアドレスを取得する</p>
	 * 
	 */
	public List getCommonInfoFromCommonMaster(String infoType) {
		return getSqlMapClientTemplate().queryForList("getParamentersFromCommonMater", infoType);
	}
	
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
	/**
	 *契約照会画面で、検索条件「ステータス」を取得します
	 */
	public List getStateListForContractSearch() {
		return getSqlMapClientTemplate().queryForList("getStateListForContractSearch",null);
	}
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End

	@Override
	public List getAllCompanyStoresByStoreCode(String storeCode) {
		return getSqlMapClientTemplate().queryForList("getAllCompanyStoresByStoreCode",storeCode);
	}

	//20160118 add by shanyi for Digital Marting start
	@Override
	public List getTalkStateListForCampaign(String stateCd) {
		Map<String, String> param = new HashMap<String, String>();
		param.put("stateCd", stateCd);
		return getSqlMapClientTemplate().queryForList("getTalkStateListForCampaign",param);
	}
	//20160118 add by shanyi for Digital Marting end
}
