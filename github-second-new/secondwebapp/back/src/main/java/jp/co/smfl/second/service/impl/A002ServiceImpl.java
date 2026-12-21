package jp.co.smfl.second.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.second.dto.A002Dto;
import jp.co.smfl.second.dto.UN1M058Dto;
import jp.co.smfl.second.mapper.A002Mapper;
import jp.co.smfl.second.mapper.Un1m058Mapper;
import jp.co.smfl.second.service.A002Service;

@Service
public class A002ServiceImpl extends BaseBusinessServiceImpl implements A002Service {

	/** Log4jの定義 */
	//private final Log logger = LogFactory.getLog(getClass());

	@Autowired
	private A002Mapper a002Mapper;
	@Autowired
	private Un1m058Mapper un1m058Mapper;

	/**
	 * @return the un1m058Dao
	 */
	public Un1m058Mapper getUn1m058Dao() {
		return un1m058Mapper;
	}

	/**
	 * @param un1m058Dao the un1m058Dao to set
	 */
	public void setUn1m058Dao(Un1m058Mapper un1m058Dao) {
		this.un1m058Mapper = un1m058Dao;
	}

	public A002Mapper getSedA002dao() {
		return a002Mapper;
	}

	public void setSedA002dao(A002Mapper a002Mapper) {
		this.a002Mapper = a002Mapper;
	}

	/**
	 * ユーザIDの確認
	 */
	public boolean isHaveUser(A002Dto sedA002Dto, int flag) {

		String count = new String();

		if (flag == 1) { // userIdの桁数:11
			count = a002Mapper.getCountA002VO(sedA002Dto);
		}

		if (flag == 2) { // userIdの桁数:8
			count = a002Mapper.getCountUserA002VO(sedA002Dto);
		}

		if ("0".equals(count)) {

			addBusinessMessage(MessageConstant.ERR006);

			return false;

		} else {

			return true;

		}

	}

	/**
	 * ストアコードの確認
	 */
	public boolean isHaveStore(A002Dto sedA002VO) {

		String count = a002Mapper.getCountStoreA002VO(sedA002VO);

		if ("0".equals(count)) {

			addBusinessMessage(MessageConstant.ERR006);

			return false;

		} else {

			return true;

		}

	}

	/**
	 * ユーザ情報
	 */
	public A002Dto getSearchA002VO(A002Dto sedA002VO) {

		sedA002VO = a002Mapper.getSerachA002VO(sedA002VO);

		return sedA002VO;

	}

	/**
	 * ストア情報
	 */
	public A002Dto getSearchStoreA002VO(A002Dto sedA002VO) {

		sedA002VO = a002Mapper.getSearchStoreA002VO(sedA002VO);

		return sedA002VO;

	}

	/**
	 * 旧ユーザIDで、登録する場合、ストア情報を取得する
	 */
	public A002Dto getSearchStore2A002VO(A002Dto sedA002VO) {

		sedA002VO = a002Mapper.getSearchStore2A002VO(sedA002VO);

		return sedA002VO;

	}

	/**
	 * 取引区分（引受書有無）設定
	 */
	public A002Dto getHikiukeA002VO(A002Dto a002VO, A002Dto sedA002StoreVO) {
		A002Dto tmpA002VO = new A002Dto();
		// ｺｰﾄﾞ１
		tmpA002VO.setAnkCode1(SystemConstant.CODE1_HIKIUKE);
		// ｺｰﾄﾞ２(取消理由ｺｰﾄﾞ)
		tmpA002VO.setAnkCode2(sedA002StoreVO.getAnkTksrycd());

		tmpA002VO = a002Mapper.getHikiukeA002VO(tmpA002VO);

		if (tmpA002VO != null) {
			// ﾌﾗｸﾞ
			a002VO.setAnkFlg0(tmpA002VO.getAnkFlg0());
		}

		return a002VO;
	}

	/**
	 * パスワード入力失敗回数の更新
	 */
	public int updatePwdFailedCNT(A002Dto a002vo) {
		int upCount = a002Mapper.updatePwdFailedCNT(a002vo);
		return upCount;
	}

	/**
	 * セットメセッジ
	 */
	public void setMessage(String err) {

		addBusinessMessage(err);

	}

	/**
	 * ユーザ情報 by email
	 */
	public List<A002Dto> getAccountListByEmail(A002Dto sedA002VO) {
		List<A002Dto> list = a002Mapper.getAccountListByEmail(sedA002VO);
		return list;
	}

	/**
	 * ユーザcount by email
	 */
	public String getAccountCountByMail(A002Dto sedA002VO) {
		String count = a002Mapper.getAccountCountByMail(sedA002VO);
		return count;
	}

	/**
	 * ストアcount by email
	 */
	public String getStoreCountByMail(A002Dto sedA002VO) {
		String count = a002Mapper.getStoreCountByMail(sedA002VO);
		return count;
	}

	public void updateGupFlg(A002Dto a002vo) {
		a002Mapper.updateGupFlg(a002vo);
	}

	/**
	 * ログインIPチェツク
	 */
	public boolean isIPCheck(List<String> ipAddr) {
		String count = un1m058Mapper.getIpDetail(ipAddr);
		if (Long.valueOf(count) > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isIPCheckByStoreKbn(UN1M058Dto un1m058Dto) {
		String count = un1m058Mapper.getIpCnt(un1m058Dto);
		if (Long.valueOf(count) > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public int updateAnkUserAESPwd(A002Dto a002vo) {
		int upCount = a002Mapper.updateAnkUserAESPwd(a002vo);
		return upCount;
	}

	@Override
	public String getStoreCntByHontenCd(A002Dto a002vo) {
		return a002Mapper.getStoreCntByHontenCd(a002vo);
	}

	public String getSecondPlusKbn(String anksplhonhancd, String anksplbuegycd) {
		return a002Mapper.getSecondPlusKbn(anksplhonhancd, anksplbuegycd);
	}

	/**
	 * 登録画面で入力したメールアドレスに対するグループがダイキンの判断
	 * 
	 * @param ankEmail
	 * @return true:ダイキン／false：以外
	 */
	public boolean isDaikinGroupByMail(String ankEmail) {
		Integer cnt = a002Mapper.isDaikinGroupByMail(ankEmail);
		return cnt > 0;
	}

	/**
	 * ログインユーザ情報を取得
	 */
	public A002Dto getUserInfo(A002Dto a002VO) {
		return a002Mapper.getUserInfo(a002VO);
	}

	/**
	 * ユーザ情報の中にサプライヤ本社CD＋サプライヤ営業所CDが無効データ数量を取得
	 */
	public int getNoSplCount(String instr) {
		return a002Mapper.getNoSplCount(instr);
	}

	@Override
	public int updAnkSCDLastLoginDate(String ankAccountId) {
		return a002Mapper.updAnkSCDLastLoginDate(ankAccountId);
	}

}
