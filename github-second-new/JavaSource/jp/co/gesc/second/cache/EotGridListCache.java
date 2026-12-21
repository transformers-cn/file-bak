package jp.co.gesc.second.cache;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import org.apache.commons.lang.time.DateFormatUtils;

import jp.co.gesc.base.cache.CacheCreation;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.DateControl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.valueobject.EOTGridBukkennListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;
import jp.co.gesc.second.valueobject.EOTGridListVO;

/**
 * 
 * File Name: EotGridListCache.java (満了予定契約)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/21	JiangHaoRan   　 新規作成
*　2.0		2014/04/26	SunJiaYang   　  GEA3-SECOND No.6:契約照会のCSV出力
*　3.0		2015/06/02	Jiangmq			GUP
*
**/
public class EotGridListCache extends CacheCreation {

	//ストアID
	private String storeId;

	public String getStoreId() {
		return storeId;
	}

	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

	// add 2015/06/02 Jiangmq for GUP Start
	private String searchFlg;
	
	private String geFlg;
	
	public String getGeFlg() {
		return geFlg;
	}

	public void setGeFlg(String geFlg) {
		this.geFlg = geFlg;
	}

	public String getSearchFlg() {
		return searchFlg;
	}

	public void setSearchFlg(String searchFlg) {
		this.searchFlg = searchFlg;
	}
	// add 2015/06/02 Jiangmq for GUP End
	/** 
	 * 満了予定契約を取得する
	 *
	 * @param getcachedatafromdbdao　満了予定契約を取得用Dao
	 * @return List　満了予定契約情報
	 */
	public List getFromDatabase(GetCacheDataFromDBDao getcachedatafromdbdao) {

		// 契約/物件情報リストを取得する
		// mod 2015/06/02 Jiangmq for GUP
		List<EOTGridListVO> relultlist = getcachedatafromdbdao.getEOTGridKeiyakuList(storeId, searchFlg);

		// 満了予定契約リスト
		List<EOTGridKeiyakuListVO> eotGridKeiyakuList = null;

		// 物件情報リスト
		List<EOTGridBukkennListVO> eotGridBukkennList = null;

		if (relultlist != null && relultlist.size() > 0) {

			// 判断用契約営業部コード
			String ankkeieigcd = null;

			// 判断用契約番号
			String ankkeino = null;

			// 判断用業務区分
			String ankgkbn = null;

			// 満了予定契約リストVO
			EOTGridKeiyakuListVO eotGridKeiyakuListVO = null;
			// 物件情報リストVO
			EOTGridBukkennListVO eotGridBukkennListVO = null;
			// 満了予定契約リストを初期化する
			eotGridKeiyakuList = new ArrayList<EOTGridKeiyakuListVO>();

			for (int index = 0; index < relultlist.size(); index++) {
				EOTGridListVO eotGridListVO = relultlist.get(index);
				if (ankkeino == null) {
					// 判断用契約番号
					ankkeino = eotGridListVO.getAnkkeino();
					// 判断用契約営業部コード
					ankkeieigcd = eotGridListVO.getAnkkeieigcd();
					// 判断用業務区分
					ankgkbn = eotGridListVO.getAnkgkbn();

					// 満了予定契約リストVOを新規する
					eotGridKeiyakuListVO = new EOTGridKeiyakuListVO();

					// 契約情報編集する
					editKeiyaku(eotGridKeiyakuListVO, eotGridListVO);

					if (StringUtil.isNotEmpty(eotGridListVO.getAnkbushucd())) {
						// 物件情報リストを新規する
						eotGridBukkennList = new ArrayList<EOTGridBukkennListVO>();
						// 物件情報リストVOを新規する
						eotGridBukkennListVO = new EOTGridBukkennListVO();
						// 物件情報編集
						editBuuken(eotGridBukkennList, eotGridBukkennListVO, eotGridListVO);
					}

				} else {
					if (editKey(ankkeieigcd, ankkeino, ankgkbn).equals(
							editKey(eotGridListVO.getAnkkeieigcd(), eotGridListVO.getAnkkeino(), eotGridListVO
									.getAnkgkbn()))) {

						// 物件情報リストVOを新規する
						eotGridBukkennListVO = new EOTGridBukkennListVO();
						editBuuken(eotGridBukkennList, eotGridBukkennListVO, eotGridListVO);

					} else {
						// 満了予定契約リストVOに物件情報リストを設定する
						eotGridKeiyakuListVO.setEotGridBukkennList(eotGridBukkennList);
						// 満了予定契約リストに満了予定契約リストVOを設定する
						eotGridKeiyakuList.add(eotGridKeiyakuListVO);

						// 判断用契約番号
						ankkeino = eotGridListVO.getAnkkeino();
						// 判断用契約営業部コード
						ankkeieigcd = eotGridListVO.getAnkkeieigcd();
						// 判断用業務区分
						ankgkbn = eotGridListVO.getAnkgkbn();

						// 満了予定契約リストVOを初期化する
						eotGridKeiyakuListVO = new EOTGridKeiyakuListVO();

						// 契約情報編集する
						editKeiyaku(eotGridKeiyakuListVO, eotGridListVO);

						// 物件情報リストを初期化する
						eotGridBukkennList = null;
						if (StringUtil.isNotEmpty(eotGridListVO.getAnkbushucd())) {
							// 物件情報リストを新規する
							eotGridBukkennList = new ArrayList<EOTGridBukkennListVO>();
							// 物件情報リストVOを新規する
							eotGridBukkennListVO = new EOTGridBukkennListVO();
							// 物件情報編集
							editBuuken(eotGridBukkennList, eotGridBukkennListVO, eotGridListVO);
						}
					}
				}
				// 最終件処理
				if (index == relultlist.size() - 1) {
					// 満了予定契約リストVOに物件情報リストを設定する
					eotGridKeiyakuListVO.setEotGridBukkennList(eotGridBukkennList);
					// 満了予定契約リストに満了予定契約リストVOを設定する
					eotGridKeiyakuList.add(eotGridKeiyakuListVO);
				}
			}
		}
		return eotGridKeiyakuList;
	}

	/**
	 * 想定残高編集（既存機能）
	 * 
	 * @return 想定残高
	 */
	private String getSouteiZandaka(EOTGridListVO eotGridListVO) {

		String numSotzanzen = "0";
		if (StringUtil.isNotEmpty(eotGridListVO.getNumsotzanzen())) {
			numSotzanzen = eotGridListVO.getNumsotzanzen();
		}

		String souteiZan = numSotzanzen;
		if (eotGridListVO.getAnktblksnymd() != null && eotGridListVO.getAnktblksnymd().length() == 8) {
			// 更新したダミー日付
			String updatebi = eotGridListVO.getAnktblksnymd();
			String hikakubi = DateUtil.addDay(eotGridListVO.getAnktblksnymd(), 1).substring(0, 6)
					+ eotGridListVO.getAnkshihabi();
			// OTRにより、更新したダミー日付≧ダミー日付＋１日の年月＋支払日の場合、想定残高は（後）でセットする。
			if (updatebi.compareTo(hikakubi) >= 0) {
				souteiZan = eotGridListVO.getNumsotzango();
			}
		}

		return souteiZan;

	}

	/**
	 * 「完了日」を取得する
	 * 
	 * @param ankKanym 完了日
	 * @return 表示用「完了日」
	 */
	private int getDate(String ankKanym) {

		// 日付を保持します
		GregorianCalendar calendar = new GregorianCalendar();

		if (ankKanym == null || "".equals(ankKanym)) {

			// 年を設定します。
			calendar.set(Calendar.YEAR, 0);

			// 月を設定します。
			calendar.set(Calendar.MONTH, 0 - 1);

			// 日を設定します。
			calendar.set(Calendar.DAY_OF_MONTH, 10);

		} else if (ankKanym.length() <= 2) {

			int year = Integer.parseInt(ankKanym);

			// 年を設定します。
			calendar.set(Calendar.YEAR, year);

			// 月を設定します。
			calendar.set(Calendar.MONTH, 0 - 1);

			// 日を設定します。
			calendar.set(Calendar.DAY_OF_MONTH, 10);

		} else {

			int length = ankKanym.length();

			int year = Integer.parseInt(ankKanym.substring(0, length - 2));

			int month = Integer.parseInt(ankKanym.substring(length - 2));

			// 既に２桁年の範囲外ならそのままとする
			if (year >= 0 && year < 100) {

				// ３桁以下ならしきい値で区切って４桁に変換
				if (year < 50) {

					year = year + 2000;

				} else {

					year = year + 1900;

				}

			}

			// 年を設定します。
			calendar.set(Calendar.YEAR, year);

			// 月を設定します。
			calendar.set(Calendar.MONTH, month - 1);

			// 日を設定します。
			calendar.set(Calendar.DAY_OF_MONTH, 10);

		}

		int month = calendar.get(Calendar.MONTH) + 1;

		return Integer.parseInt("" + calendar.get(Calendar.YEAR) + StringUtil.zeroPadding("" + month, 2)
				+ calendar.get(Calendar.DATE));

	}
	
	/**
	 * 契約情報編集する
	 * 
	 * @param eotGridKeiyakuListVO 契約情報リストVO
	 * @param eotGridListVO 計約情報
	 */
	private void editKeiyaku(EOTGridKeiyakuListVO eotGridKeiyakuListVO, EOTGridListVO eotGridListVO) {

		// 「契約ステータス」編集
		eotGridKeiyakuListVO.setAnksts_a(eotGridListVO.getAnksts_a());
		// 「契約番号」編集
		eotGridKeiyakuListVO.setAnkkeino(StringUtil.isEmpty(eotGridListVO.getAnkakeino()) ? eotGridListVO.getAnkkeino()
				: StringUtil.nullToBlank(eotGridListVO.getAnkakeieigcd()) + "　" + eotGridListVO.getAnkakeino());
		// 「契約者名」編集
		eotGridKeiyakuListVO.setKnjkeinam(editKiyakuName(eotGridListVO.getKnjkeinam(), eotGridListVO.getAnkkohokbn(),
				eotGridListVO.getAnkkeinamkbn(), eotGridListVO.getKnjyago()));
		// 「所在地」編集
		eotGridKeiyakuListVO.setKnjjusho(eotGridListVO.getKnjjusho());
		// 「代表物件名」編集
		eotGridKeiyakuListVO.setKnjhinnam(eotGridListVO.getKnjhinnam());
		// 「月額リース料」編集
		eotGridKeiyakuListVO.setNumgetgak(eotGridListVO.getNumgetgak());
		// Add By Sunjiayang 2014/04/26 for GEA3-SECOND No.6:契約照会のCSV出力 Start
		// 契約期間
		eotGridKeiyakuListVO.setNumkeicnt(eotGridListVO.getNumkeicnt());
		// Add By Sunjiayang 2014/04/26 for GEA3-SECOND No.6:契約照会のCSV出力 End
		// 「満了期間指定」編集
		eotGridKeiyakuListVO.setManriobishitei(eotGridListVO.getManriobishitei());
		// 「想定残高」編集
		eotGridKeiyakuListVO.setNumsotzango(getSouteiZandaka(eotGridListVO));
		// 「支払完了年月」編集(H99.99)
		String kanryoYM = DateUtil.chgSeirekiToWareki(this.getDate(eotGridListVO.getAnkkanym()));
		if (kanryoYM == null) {
			eotGridKeiyakuListVO.setAnkkanym("");
		} else if (kanryoYM.length() < 5) {
			eotGridKeiyakuListVO.setAnkkanym(kanryoYM);
		} else {
			eotGridKeiyakuListVO.setAnkkanym(kanryoYM.substring(0, 3) + "." + kanryoYM.substring(3, 5));
		}
		// 「取引先番号」
		eotGridKeiyakuListVO.setAnkkokno(eotGridListVO.getAnkkokno());
		// 「満了日」編集
		eotGridKeiyakuListVO.setAnkmanriobi(eotGridListVO.getAnkmanriobi());
		// 「解約フラグ」編集
		eotGridKeiyakuListVO.setCloseflg(eotGridListVO.getCloseflg());
		// 「税率区分」編集
		eotGridKeiyakuListVO.setTaxkbn(eotGridListVO.getTaxkbn());
		// 「個人法人区分」編集
		eotGridKeiyakuListVO.setAnkkohokbn(eotGridListVO.getAnkkohokbn());
		// ストアコード
		eotGridKeiyakuListVO.setAnkstrcd(eotGridListVO.getAnkstrcd());
		// 整理番号
		eotGridKeiyakuListVO.setAnkakeino(eotGridListVO.getAnkakeino());
		// APPLICANT_NO 申込者番号
//		eotGridKeiyakuListVO.setAnkkeino(eotGridListVO.getAnkkeino());
		// 法人名カナ
		eotGridKeiyakuListVO.setAnktkkana(eotGridListVO.getAnktkkana());
		// 法人名漢字
		eotGridKeiyakuListVO.setKnjtkkanji(eotGridListVO.getKnjtkkanji());
		// 法人電話番号
		eotGridKeiyakuListVO.setAnktelno(eotGridListVO.getAnktelno());
		// 「満了予定期間指定」編集
		if ("0".equals(eotGridListVO.getManriobishitei())) {
			eotGridKeiyakuListVO.setManriobishitei(SystemConstant.SEP_HALFYEAR);
		} else if ("1".equals(eotGridListVO.getManriobishitei())) {
			eotGridKeiyakuListVO.setManriobishitei(SystemConstant.SEP_HALF2ONEYEAR);
		} else if ("2".equals(eotGridListVO.getManriobishitei())) {
			eotGridKeiyakuListVO.setManriobishitei(SystemConstant.SEP_ONE2TWOYEAR);
		} else if ("3".equals(eotGridListVO.getManriobishitei())) {
			eotGridKeiyakuListVO.setManriobishitei(SystemConstant.SEP_TWO2THREEYEAR);
		} else {
			eotGridKeiyakuListVO.setManriobishitei("");
		}
		// 「apl_no」 
		eotGridKeiyakuListVO.setAplNo(StringUtil.isEmpty(eotGridListVO.getAnkakeino()) ? eotGridListVO.getAnkkeino() : StringUtil.nullToBlank(eotGridListVO.getAnkakeino()));
		eotGridKeiyakuListVO.setItoAnkkeino(eotGridListVO.getItoAnkkeino());
		eotGridKeiyakuListVO.setAnkUserID(eotGridListVO.getAnkUserID());
		eotGridKeiyakuListVO.setKnjUserName(eotGridListVO.getKnjUserName());
		eotGridKeiyakuListVO.setSendTime(eotGridListVO.getSendTime());
		eotGridKeiyakuListVO.setAnkStrCd(eotGridListVO.getAnkStrCd());
		
	}
	
	/**
	 * 物件情報編集する
	 * 
	 * @param eotGridBukkennList 物件情報リスト
	 * @param eotGridBukkennListVO 物件情報リストVO
	 * @param eotGridListVO 契約情報VO
	 */
	private void editBuuken(List<EOTGridBukkennListVO> eotGridBukkennList, EOTGridBukkennListVO eotGridBukkennListVO,
			EOTGridListVO eotGridListVO) {
		// 「物件ステータス」編集
		eotGridBukkennListVO.setAnksts_b(eotGridListVO.getAnksts_b());
		// 「物件番号」編集
		eotGridBukkennListVO.setAnkbushucd(eotGridListVO.getAnkbushucd());
		// 「物件名」編集
		eotGridBukkennListVO.setKnjbushukjnm(eotGridListVO.getKnjbushukjnm());
		// 「メーカー名」編集
		eotGridBukkennListVO.setKnjmekanm(eotGridListVO.getKnjmekanm());
		// 「型式（品番）」編集
		eotGridBukkennListVO.setAnkkata(eotGridListVO.getAnkkata());
		// 「製造番号」編集
		eotGridBukkennListVO.setAnkseizaonum(eotGridListVO.getAnkseizaonum());
		// 「台数」編集
		eotGridBukkennListVO.setNumtaisuu(eotGridListVO.getNumtaisuu());
		// 「設置先」編集
		eotGridBukkennListVO.setKnjsechijusho(eotGridListVO.getKnjsechijusho());
		// 物件情報リストに物件情報VOを設定する
		eotGridBukkennList.add(eotGridBukkennListVO);
	}
	
	/**
	 * 判断用Keyを編集する
	 * 
	 * @param ankkeieigcd
	 * @param ankkeino
	 * @param ankgkbn
	 * @param ankkenno
	 * @return 編集後Key
	 */
	private String editKey(String ankkeieigcd, String ankkeino, String ankgkbn) {

		StringBuffer key = new StringBuffer();
		
		key.append(ankkeieigcd);
		key.append("_");
		key.append(ankkeino);
		key.append("_");
		key.append(ankgkbn);
		
		return key.toString();
	}
	
	/**
	 * 契約名編集する
	 * 
	 * @param nm 契約者名
	 * @param ankkohokbn 個人法人区分
	 * @param ankkeinamkbn 契約者名表示区分
	 * @param yago 屋号
	 * @return 編集した契約名
	 */
	private String editKiyakuName(String nm, String ankkohokbn, String ankkeinamkbn, String yago) {

		// 法人個人区分（ankkohokbn） ０，１ の場合 契約者名（knjkeinam）を表示
		// (社内と社外、契約者名編集なし)
		if ("0".equals(ankkohokbn) || "1".equals(ankkohokbn)) {
			return nm;
			// 法人個人区分（ankkohokbn） ２ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
			// ２ の場合 屋号（knjyago）を表示 (社内と社外)
		} else if ("2".equals(ankkohokbn) && "2".equals(ankkeinamkbn)) {
			return StringUtil.nullToBlank(yago);
			// 法人個人区分（ankkohokbn） ２ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
			// １ の場合
		} else if ("2".equals(ankkohokbn) && "1".equals(ankkeinamkbn)) {
			return convertName(nm);
			// 法人個人区分（ankkohokbn） ３ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
			// ２ の場合 屋号（knjyago）を表示 (社内と社外)
		} else if ("3".equals(ankkohokbn) && "2".equals(ankkeinamkbn)) {
			return StringUtil.nullToBlank(yago);
			// 法人個人区分（ankkohokbn） ３ の場合で、かつ 契約者名表示区分(ankkeinamkbn) が
			// １ の場合
		} else if ("3".equals(ankkohokbn) && "1".equals(ankkeinamkbn)) {
			return convertName(nm);
		}
		return "";
	}
	
	/**
	 * 個人名編集する
	 * 
	 * @param strName 個人名
	 * @return 編集した個人名
	 */
	private String convertName(String strName) {

		char[] chars = strName.toCharArray();
		for (int i = 0; i < chars.length; i++) {
			if (chars[i] == '　') {
				String[] fruit = strName.split("　");
				strName = fruit[0] + "　様";
				return strName;
			}
		}

		float intLength = 0;
		float fltLength = 0;

		intLength = strName.length();
		intLength = intLength / 2;
		fltLength = (float) (Math.round(intLength * 1)) / 1;

		strName = (String) strName.subSequence(0, (int) fltLength);
		strName = strName + "　様";
		return strName;

	}
}
