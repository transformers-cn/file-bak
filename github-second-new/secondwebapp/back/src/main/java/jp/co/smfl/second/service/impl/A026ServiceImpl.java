package jp.co.smfl.second.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.DateUtil;
import jp.co.smfl.base.util.StringCheck;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A026Dto01;
import jp.co.smfl.second.mapper.A026Mapper;
import jp.co.smfl.second.service.A026Service;

/**
 * 概要： A026ServiceImpl.java (ＷＥＢ申込(ご担当者情報確認)サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
@Service
public class A026ServiceImpl extends BaseBusinessServiceImpl implements A026Service {

	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());
	private String className = getClass().getName();
	
	@Autowired
	private A026Mapper a026Mapper;
	
	public A026Dto01 getUserInfo(A026Dto01 a026Dto01){
		logger.debug("going into " + className + ".getUserInfo");
		logger.debug("going out " + className + ".getUserInfo");
		return a026Mapper.getUserInfoA026(a026Dto01); 
	}

	/**
	 * <p>担当者入力情報のチェック関数</p>
	 * 
	 * @param A026Dto01
	 * @return A026Dto01
	 */
	public A026Dto01 checkInput(A026Dto01 a026Dto01) {
		logger.debug("going into " + className + ".checkInput");
		String errFlag = "0";

		// 必須入力項目チェック
		// 取扱店担当者
		if (StringUtil.isBlank(a026Dto01.getStoreUserName())) {
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026Dto01.getAnkUkehou())) {
				// WEB申込
				addBusinessMessage(MessageConstant.ERR075, SystemConstant.Error_EIGYOUSERNAME);
			} else {
				// 電話申込
				addBusinessMessage(MessageConstant.ERR075, SystemConstant.Error_TORIASUKAIUSERNAME);
			}
			errFlag = "1";
		}

		// 桁数チェック
		if ("0".equals(errFlag)) {
			// 取引店担当者―全角12文字以内
			if (a026Dto01.getStoreUserName().getBytes().length > SystemConstant.MAX_TORIASUKAIUSERNAME) {
				if (SystemConstant.ANKUKEHOU_WEB.equals(a026Dto01.getAnkUkehou())) {
					// WEB申込
					addBusinessMessage(MessageConstant.ERR077,
							new String[] { String.valueOf(SystemConstant.MAX_TORIASUKAIUSERNAME / 2) },
							SystemConstant.Error_EIGYOUSERNAME);
				} else {
					// 電話申込
					addBusinessMessage(MessageConstant.ERR077,
							new String[] { String.valueOf(SystemConstant.MAX_TORIASUKAIUSERNAME / 2) },
							SystemConstant.Error_TORIASUKAIUSERNAME);
				}
				errFlag = "1";
			}
		}

		// 入力格式チェック
		if ("0".equals(errFlag)) {
			// 取引店担当者―全角
			String type = "";
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026Dto01.getAnkUkehou())) {
				// WEB申込
				type = SystemConstant.Error_EIGYOUSERNAME;
			} else {
				// 電話申込
				type = SystemConstant.Error_TORIASUKAIUSERNAME;
			}
			if (!StringCheck.isANKCheck2(a026Dto01.getStoreUserName())) {
				addBusinessMessage(MessageConstant.ERR090, type);
				errFlag = "1";
			}
		}

		// 申込受付時間チェック
		if (StringUtil.isBlank(StringUtil.nullToBlank(a026Dto01.getUkeMonth()))
				&& StringUtil.isBlank(StringUtil.nullToBlank(a026Dto01.getUkeDay()))
				&& StringUtil.isBlank(StringUtil.nullToBlank(a026Dto01.getUkeHour()))
				&& StringUtil.isBlank(StringUtil.nullToBlank(a026Dto01.getUkeMinute()))) {// 月、日、時、分全部NULLの場合、チェックを実施しません。
		} else {
			// 数字チェック
			if (!StringCheck.isNumberCheck(a026Dto01.getUkeYear().trim())
					|| !StringCheck.isNumberCheck(a026Dto01.getUkeMonth().trim())
					|| !StringCheck.isNumberCheck(a026Dto01.getUkeDay().trim())
					|| !StringCheck.isNumberCheck(a026Dto01.getUkeHour().trim())
					|| !StringCheck.isNumberCheck(a026Dto01.getUkeMinute().trim())) {
				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_UKETUKEYMDHHMM);
				errFlag = "1";
				a026Dto01.setErrFlag(errFlag);
				logger.debug("going out " + className + ".checkInput");
				return a026Dto01;
			}
			// 日付妥当性チェック
			String strYYYY = a026Dto01.getUkeYear().trim();
			String strMM = StringUtil.zeroPadding(a026Dto01.getUkeMonth().trim(), 2);
			String strDD = StringUtil.zeroPadding(a026Dto01.getUkeDay().trim(), 2);

			String strHH = StringUtil.zeroPadding(a026Dto01.getUkeHour().trim(), 2);
			String strMit = StringUtil.zeroPadding(a026Dto01.getUkeMinute().trim(), 2);

			String strUKEYmd = strYYYY + strMM + strDD;
			String strUKEHm = strHH + strMit;
			if (!StringCheck.isDateCheck(strUKEYmd) || !StringCheck.isTimeCheck(strUKEHm)) {
				addBusinessMessage(MessageConstant.ERR086, SystemConstant.Error_UKETUKEYMDHHMM);
				errFlag = "1";
			} else {
				String strUKEYmdhms = strUKEYmd + strUKEHm + "00";
				// 社内用で受付方法を選択し、受付時間を入力する際、未来日を入力したら、エラーとする
				if (Long.parseLong(strUKEYmdhms) > Long.parseLong(DateUtil.getNowTime())) {
					addBusinessMessage(MessageConstant.ERR087, SystemConstant.Error_UKETUKEYMDHHMM);
					errFlag = "1";
				}
			}
			a026Dto01.setUkeYear(strYYYY);
			a026Dto01.setUkeMonth(strMM);
			a026Dto01.setUkeDay(strDD);
			a026Dto01.setUkeHour(strHH);
			a026Dto01.setUkeMinute(strMit);

		}

		// 様式チェック
		if ("0".equals(errFlag)) {
			// テーブル利用可能の場合
			if (a026Dto01.getTableFlag() == 1) {
				a026Dto01.setYouSikiLeaseFlag((checkRadio(a026Dto01).getYouSikiLeaseFlag()));
				a026Dto01.setYouSikiDepayFlag((checkRadio(a026Dto01).getYouSikiDepayFlag()));
				a026Dto01.setYouSikiSpotFlag((checkRadio(a026Dto01).getYouSikiSpotFlag()));
				a026Dto01.setYouSikiAllFlag((checkRadio(a026Dto01).getYouSikiAllFlag()));
			}

			if (SystemConstant.ANKUKEHOU_WEB.equals(a026Dto01.getAnkUkehou())) {
				// WEB申込
			} else {
				// 電話申込
				if (a026Dto01.getAnkyoshinoFlag() == "2" || a026Dto01.getAnkyoshinoFlag() == "3") {
					addBusinessMessage(MessageConstant.ERR072);
					errFlag = "1";
				}
			}
		}

		a026Dto01.setErrFlag(errFlag);
		logger.debug("going out " + className + ".checkInput");
		return a026Dto01;
	}

	public A026Dto01 checkRadio(A026Dto01 a026Dto01){
		logger.debug("going into " + className + ".checkRadio");

		A026Dto01 a026Dto01_Ankyoshino = new A026Dto01();
		List<A026Dto01> ankyoshinoList= a026Mapper.getAnkyoshionA026(a026Dto01);
			
		// リースフラグ
		boolean ANKYOSHINO_701 = false;
		// 延払フラグ
		//boolean ANKYOSHINO_504 = false;
		boolean ANKYOSHINO_507= false;
		// 立替払フラグ
		boolean ANKYOSHINO_503= false;

		for (A026Dto01 a026Dto012 : ankyoshinoList) {
			if(SystemConstant.TEKIYOU_INDEX_LEASE.equals(a026Dto012.getIndyoshikikd())){
				ANKYOSHINO_701 = true;
			}else if(SystemConstant.TEKIYOU_INDEX_TATEKAE.equals(a026Dto012.getIndyoshikikd())){
				ANKYOSHINO_503 = true;
			}else if(SystemConstant.TEKIYOU_INDEX_NOBEBARAYI.equals(a026Dto012.getIndyoshikikd())){
				ANKYOSHINO_507 = true;
			}
		} 
		
		// リースが存在しない、1を設定する
		if (!ANKYOSHINO_701) {
			a026Dto01_Ankyoshino.setYouSikiLeaseFlag("1");
		}
		// 延払が存在しないと、2を設定する
		if (!ANKYOSHINO_507) {
			a026Dto01_Ankyoshino.setYouSikiDepayFlag("2");
		}
		// 立替払が存在しないと、3を設定する
		if (!ANKYOSHINO_503) {
			a026Dto01_Ankyoshino.setYouSikiSpotFlag("3");
		}
		// リース、立替払、延払が存在しない場合、4を設定する
		if (!ANKYOSHINO_701 && !ANKYOSHINO_507 && !ANKYOSHINO_503) {
			a026Dto01_Ankyoshino.setYouSikiAllFlag("4");
		}
		logger.debug("going out " + className + ".checkRadio");
		return a026Dto01_Ankyoshino;
	}

	
	public List<A026Dto01> getAutoComList(A026Dto01 searchCondition){
		logger.debug("going into " + className + ".getAutoComList");

		//オートコンプリート担当者情報を取得する。
		List<A026Dto01> autoComList = a026Mapper.getAutoComListA026(searchCondition);
		
		logger.debug("going out " + className + ".getAutoComList");
		return autoComList;
	}
	
	public List<A026Dto01> getAutoComListSales(A026Dto01 searchCondition){
		logger.debug("going into " + className + ".getAutoComListSales");
		
		//オートコンプリート情報を検索しだす。
		List<A026Dto01> autoComListSales = a026Mapper.getAutoComListSalesA026(searchCondition);
		
		logger.debug("going out " + className + ".getAutoComListSales");
		return autoComListSales;
	}

}
