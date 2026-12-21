package jp.co.smfl.second.cache;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.smfl.base.cache.CacheCreation;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.DateUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.EOTGridBukkennListDto;
import jp.co.smfl.second.dto.EOTGridKeiyakuListDto;
import jp.co.smfl.second.dto.EOTGridListDto;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;

/**
 * 概要： EotGridListCache.java (満了予定契約)
 * 作成者： wd807033
 * 作成日: 2026/09/14
 * 変更履歴： 
 *   2026/09/14 wd807033 新規作成
 * 
 */
public class EotGridListCache extends CacheCreation {

	// サプライヤ本社コード
	private String anksplhonhancd;
	// サプライヤ営業所コード
	private String anksplbuegycd;
	//
	private String searchFlg;
	//
	private String geFlg;

	/**
	 * サプライヤ本社コード を取得する
	 */
	public String getAnksplhonhancd() {
		return anksplhonhancd;
	}

	/**
	 * サプライヤ本社コード をセットする
	 */
	public void setAnksplhonhancd(String anksplhonhancd) {
		this.anksplhonhancd = anksplhonhancd;
	}

	/**
	 * サプライヤ営業所コード を取得する
	 */
	public String getAnksplbuegycd() {
		return anksplbuegycd;
	}

	/**
	 * サプライヤ営業所コード をセットする
	 */
	public void setAnksplbuegycd(String anksplbuegycd) {
		this.anksplbuegycd = anksplbuegycd;
	}

	public String getSearchFlg() {
		return searchFlg;
	}

	public void setSearchFlg(String searchFlg) {
		this.searchFlg = searchFlg;
	}

	public String getGeFlg() {
		return geFlg;
	}

	public void setGeFlg(String geFlg) {
		this.geFlg = geFlg;
	}

	/**
	 * 満了予定契約を取得する
	 *
	 * @param getCacheDataFromDBMapper 満了予定契約を取得用Mapper
	 * @return List 満了予定契約情報
	 */
	public List<EOTGridKeiyakuListDto> getFromDatabase(GetCacheDataFromDBMapper getCacheDataFromDBMapper) {

		Map<String, String> mapParam = new HashMap<>();
		mapParam.put("anksplhonhancd", anksplhonhancd);
		mapParam.put("anksplbuegycd", anksplbuegycd);
		mapParam.put("searchFlg", searchFlg);
		if (!StringUtil.isBlank(searchFlg) && searchFlg.startsWith("GUP")) {
			if ("GUPGE".equals(searchFlg)) {
				mapParam.put("geFlg", "GE");
			} else {
				mapParam.put("geFlg", "");
			}
			mapParam.put("searchFlg", "GUP");
		}
		mapParam.put("constKnjbushukjnm", "．");
		mapParam.put("constAnkkata", "－");

		// 契約/物件情報リストを取得する
		List<EOTGridListDto> relultlist = new ArrayList<EOTGridListDto>();
		if ("GUPGE".equals(searchFlg)) {
			relultlist = getCacheDataFromDBMapper.getEOTGridKeiyakuListGE(mapParam);
		} else {
			relultlist = getCacheDataFromDBMapper.getEOTGridKeiyakuList(mapParam);
		}

		// 満了予定契約リスト
		List<EOTGridKeiyakuListDto> eotGridKeiyakuList = null;

		// 物件情報リスト
		List<EOTGridBukkennListDto> eotGridBukkennList = null;

		if (relultlist != null && relultlist.size() > 0) {

			// 判断用契約営業部コード
			String ankkeieigcd = null;

			// 判断用契約番号
			String ankkeino = null;

			// 満了予定契約リストDto
			EOTGridKeiyakuListDto eotGridKeiyakuListDto = null;
			// 物件情報リストDto
			EOTGridBukkennListDto eotGridBukkennListDto = null;
			// 満了予定契約リストを初期化する
			eotGridKeiyakuList = new ArrayList<EOTGridKeiyakuListDto>();

			for (int index = 0; index < relultlist.size(); index++) {
				EOTGridListDto eotGridListDto = relultlist.get(index);
				if (ankkeino == null) {
					// 判断用契約番号
					ankkeino = eotGridListDto.getAnkkeino();
					// 判断用契約営業部コード
					ankkeieigcd = eotGridListDto.getAnkkeieigcd();

					// 満了予定契約リストDtoを新規する
					eotGridKeiyakuListDto = new EOTGridKeiyakuListDto();

					// 契約情報編集する
					editKeiyaku(eotGridKeiyakuListDto, eotGridListDto);

					if (StringUtil.isNotEmpty(eotGridListDto.getAnkbushucd())) {
						// 物件情報リストを新規する
						eotGridBukkennList = new ArrayList<EOTGridBukkennListDto>();
						// 物件情報リストDtoを新規する
						eotGridBukkennListDto = new EOTGridBukkennListDto();
						// 物件情報編集
						editBuuken(eotGridBukkennList, eotGridBukkennListDto, eotGridListDto);
					}

				} else {
					if (editKey(ankkeieigcd, ankkeino)
							.equals(editKey(eotGridListDto.getAnkkeieigcd(), eotGridListDto.getAnkkeino()))) {
						// 物件情報リストDtoを新規する
						eotGridBukkennListDto = new EOTGridBukkennListDto();
						editBuuken(eotGridBukkennList, eotGridBukkennListDto, eotGridListDto);

					} else {
						// 満了予定契約リストDtoに物件情報リストを設定する
						eotGridKeiyakuListDto.setEotGridBukkennList(eotGridBukkennList);
						// 満了予定契約リストに満了予定契約リストDtoを設定する
						eotGridKeiyakuList.add(eotGridKeiyakuListDto);

						// 判断用契約番号
						ankkeino = eotGridListDto.getAnkkeino();
						// 判断用契約営業部コード
						ankkeieigcd = eotGridListDto.getAnkkeieigcd();
						// 満了予定契約リストDtoを初期化する
						eotGridKeiyakuListDto = new EOTGridKeiyakuListDto();

						// 契約情報編集する
						editKeiyaku(eotGridKeiyakuListDto, eotGridListDto);

						// 物件情報リストを初期化する
						eotGridBukkennList = null;
						if (StringUtil.isNotEmpty(eotGridListDto.getAnkbushucd())) {
							// 物件情報リストを新規する
							eotGridBukkennList = new ArrayList<EOTGridBukkennListDto>();
							// 物件情報リストDtoを新規する
							eotGridBukkennListDto = new EOTGridBukkennListDto();
							// 物件情報編集
							editBuuken(eotGridBukkennList, eotGridBukkennListDto, eotGridListDto);
						}
					}
				}
				// 最終件処理
				if (index == relultlist.size() - 1) {
					// 満了予定契約リストDtoに物件情報リストを設定する
					eotGridKeiyakuListDto.setEotGridBukkennList(eotGridBukkennList);
					// 満了予定契約リストに満了予定契約リストDtoを設定する
					eotGridKeiyakuList.add(eotGridKeiyakuListDto);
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
	private String getSouteiZandaka(EOTGridListDto eotGridListDto) {
		/**
		 * 想定残高を計算。
		 * 
		 * ① 取込日付（バッチ）を取得 ・SECOND利用サプライヤ（SECOND利用区分 ≠ 0）の場合 => 取込日付（バッチ）=
		 * 契約データ更新日付．更新日付（日次連携用:UN2M203.ANKTBLKSNYMD） ・上記以外（SECOND利用区分 = 0）の場合 =>
		 * 取込日付（バッチ）= 契約データ更新日付．更新日付（週次連携用:UN2M203.ANKTBLKSNYMD_WEEK）
		 * 
		 * ② 想定残高を取得 ・取込日付（バッチ）の日>=契約情報．支払日の場合 => 契約情報．想定残高（後）を設定 ・上記以外の場合 =>
		 * 契約情報．想定残高（前）を設定
		 */
		// 取込日付（バッチ）を取得。
		String keiyakuBatchDate = "";
		if ("0".equals(eotGridListDto.getAnkSecondRkbn())) {
			if (!StringUtil.isBlank(eotGridListDto.getAnkTblKsnymdWeek())) {
				keiyakuBatchDate = eotGridListDto.getAnkTblKsnymdWeek();
			}
		} else {
			if (!StringUtil.isBlank(eotGridListDto.getAnktblksnymd())) {
				keiyakuBatchDate = eotGridListDto.getAnktblksnymd();
			}
		}

		// 想定残高（前）
		Long numSotzanzen = Long.valueOf(eotGridListDto.getNumsotzanzen());
		if (eotGridListDto.getNumsotzanzen() == null || "".equals(eotGridListDto.getNumsotzanzen())) {
			numSotzanzen = 0L;
		}

		long souteiZan = numSotzanzen;

		if (!StringUtil.isBlank(keiyakuBatchDate) && keiyakuBatchDate.length() == 8) {
			// 取込日付（バッチ）の日
			int tblKsnymd = Integer.parseInt(keiyakuBatchDate.substring(6));

			// 契約情報．支払日
			int shihabi = Integer.parseInt(eotGridListDto.getAnkshihabi());

			// 取込日付（バッチ）の日＞＝契約情報．支払日の場合
			if (tblKsnymd >= shihabi) {
				// 想定残高（後）を設定
				souteiZan = Long.valueOf(eotGridListDto.getNumsotzango());
			}
		}

		return "" + souteiZan;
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

		return Integer.parseInt(
				"" + calendar.get(Calendar.YEAR) + StringUtil.zeroPadding("" + month, 2) + calendar.get(Calendar.DATE));

	}

	/**
	 * 契約情報編集する
	 * 
	 * @param eotGridKeiyakuListDto 契約情報リストDto
	 * @param eotGridListDto        計約情報Dto
	 */
	private void editKeiyaku(EOTGridKeiyakuListDto eotGridKeiyakuListDto, EOTGridListDto eotGridListDto) {

		// 「契約ステータス」編集
		eotGridKeiyakuListDto.setAnksts_a(eotGridListDto.getAnksts_a());
		// 「契約番号」編集
		// レコード．契約番号を設定
		eotGridKeiyakuListDto.setAnkkeino(
				eotGridListDto.getAnkkeino().substring(0, 9) + "-" + eotGridListDto.getAnkkeino().substring(9));
		// 「契約者名」編集
		eotGridKeiyakuListDto.setKnjkeinam(editKiyakuName(eotGridListDto.getKnjkeinam(), eotGridListDto.getAnkkohokbn(),
				eotGridListDto.getAnkkeinamkbn(), eotGridListDto.getKnjyago()));
		// 「所在地」編集
		eotGridKeiyakuListDto.setKnjjusho(eotGridListDto.getKnjjusho());
		// 「代表物件名」編集
		eotGridKeiyakuListDto.setKnjhinnam(eotGridListDto.getKnjhinnam());
		// 「月額リース料」編集
		eotGridKeiyakuListDto.setNumgetgak(eotGridListDto.getNumgetgak());
		// 契約期間
		eotGridKeiyakuListDto.setNumkeicnt(eotGridListDto.getNumkeicnt());
		// 「満了期間指定」編集
		eotGridKeiyakuListDto.setManriobishitei(eotGridListDto.getManriobishitei());
		// 「想定残高」編集
		eotGridKeiyakuListDto.setNumsotzango(getSouteiZandaka(eotGridListDto));
		// 「支払完了年月」編集(H99.99)
		String kanryoYM = DateUtil.chgSeirekiToWareki(this.getDate(eotGridListDto.getAnkkanym()));
		if (kanryoYM == null) {
			eotGridKeiyakuListDto.setAnkkanym("");
		} else if (kanryoYM.length() < 5) {
			eotGridKeiyakuListDto.setAnkkanym(kanryoYM);
		} else {
			eotGridKeiyakuListDto.setAnkkanym(kanryoYM.substring(0, 3) + "." + kanryoYM.substring(3, 5));
		}
		// 「取引先番号」
		eotGridKeiyakuListDto.setAnkkokno(eotGridListDto.getAnkkokno());
		// 「満了日」編集
		eotGridKeiyakuListDto.setAnkmanriobi(eotGridListDto.getAnkmanriobi());
		// 「解約フラグ」編集
		eotGridKeiyakuListDto.setCloseflg(eotGridListDto.getCloseflg());
		// 「税率区分」編集
		eotGridKeiyakuListDto.setTaxkbn(eotGridListDto.getTaxkbn());
		// 「個人法人区分」編集
		eotGridKeiyakuListDto.setAnkkohokbn(eotGridListDto.getAnkkohokbn());
		// サプライヤコード
		eotGridKeiyakuListDto.setAnkstrcd(eotGridListDto.getAnksplhonhancd() + " " + eotGridListDto.getAnksplbuegycd());
		// 整理番号
		eotGridKeiyakuListDto.setAnkakeino(eotGridListDto.getAnkakeino());
		// 法人名カナ
		eotGridKeiyakuListDto.setAnktkkana(eotGridListDto.getAnktkkana());
		// 法人名漢字
		eotGridKeiyakuListDto.setKnjtkkanji(eotGridListDto.getKnjtkkanji());
		// 法人電話番号
		eotGridKeiyakuListDto.setAnktelno(eotGridListDto.getAnktelno());
		// 「満了予定期間指定」編集
		if ("0".equals(eotGridListDto.getManriobishitei())) {
			eotGridKeiyakuListDto.setManriobishitei(SystemConstant.SEP_HALFYEAR);
		} else if ("1".equals(eotGridListDto.getManriobishitei())) {
			eotGridKeiyakuListDto.setManriobishitei(SystemConstant.SEP_HALF2ONEYEAR);
		} else if ("2".equals(eotGridListDto.getManriobishitei())) {
			eotGridKeiyakuListDto.setManriobishitei(SystemConstant.SEP_ONE2TWOYEAR);
		} else if ("3".equals(eotGridListDto.getManriobishitei())) {
			eotGridKeiyakuListDto.setManriobishitei(SystemConstant.SEP_TWO2THREEYEAR);
		} else {
			eotGridKeiyakuListDto.setManriobishitei("");
		}
		// レコード．契約番号を設定
		eotGridKeiyakuListDto.setAplNo(eotGridListDto.getAnkkeino());
		eotGridKeiyakuListDto.setItoAnkkeino(eotGridListDto.getItoAnkkeino());
		eotGridKeiyakuListDto.setAnkUserID(eotGridListDto.getAnkUserID());
		eotGridKeiyakuListDto.setKnjUserName(eotGridListDto.getKnjUserName());
		eotGridKeiyakuListDto.setSendTime(eotGridListDto.getSendTime());
		eotGridKeiyakuListDto.setCuspayno(eotGridListDto.getCuspayno());
		eotGridKeiyakuListDto.setCuspaydepno(eotGridListDto.getCuspaydepno());
		eotGridKeiyakuListDto.setTorihikisyuruikbn(eotGridListDto.getTorihikisyuruikbn());
		// 都道府県コード
		eotGridKeiyakuListDto.setToDoFuKenCd(eotGridListDto.getInstalationprefecturescd());
		// 市区町村コード
		eotGridKeiyakuListDto.setSikuCyosnCd(eotGridListDto.getInstalationcitycd());
		// 字通称コード
		eotGridKeiyakuListDto.setTuusyoCd(eotGridListDto.getInstalationtowncd());
		// 字丁目コード
		eotGridKeiyakuListDto.setCyomeCd(eotGridListDto.getInstalationchomecd());
		// 再リース回数
		eotGridKeiyakuListDto.setNumLeaseCnt(eotGridListDto.getNumLeaseCnt());
	}

	/**
	 * 物件情報編集する
	 * 
	 * @param eotGridBukkennList    物件情報リスト
	 * @param eotGridBukkennListDto 物件情報リストDto
	 * @param eotGridListDto        契約情報Dto
	 */
	private void editBuuken(List<EOTGridBukkennListDto> eotGridBukkennList, EOTGridBukkennListDto eotGridBukkennListDto,
			EOTGridListDto eotGridListDto) {
		// 「物件ステータス」編集
		eotGridBukkennListDto.setAnksts_b(eotGridListDto.getAnksts_b());
		// 「物件番号」編集
		eotGridBukkennListDto.setAnkbushucd(eotGridListDto.getAnkbushucd());
		// 「物件名」編集
		eotGridBukkennListDto.setKnjbushukjnm(eotGridListDto.getKnjbushukjnm());
		// 「メーカー名」編集
		eotGridBukkennListDto.setKnjmekanm(eotGridListDto.getKnjmekanm());
		// 「型式（品番）」編集
		eotGridBukkennListDto.setAnkkata(eotGridListDto.getAnkkata());
		// 「製造番号」編集
		eotGridBukkennListDto.setAnkseizaonum(eotGridListDto.getAnkseizaonum());
		// 「台数」編集
		eotGridBukkennListDto.setNumtaisuu(eotGridListDto.getNumtaisuu());
		// 「設置先」編集
		eotGridBukkennListDto.setKnjsechijusho(eotGridListDto.getKnjsechijusho());
		// 物件情報リストに物件情報Dtoを設定する
		eotGridBukkennList.add(eotGridBukkennListDto);
	}

	/**
	 * 判断用Keyを編集する
	 * 
	 * @param ankkeieigcd
	 * @param ankkeino
	 * @return 編集後Key
	 */
	private String editKey(String ankkeieigcd, String ankkeino) {

		StringBuffer key = new StringBuffer();

		key.append(ankkeieigcd);
		key.append("_");
		key.append(ankkeino);

		return key.toString();
	}

	/**
	 * 契約名編集する
	 * 
	 * @param nm           契約者名
	 * @param ankkohokbn   個人法人区分
	 * @param ankkeinamkbn 契約者名表示区分
	 * @param yago         屋号
	 * @return 編集した契約名
	 */
	private String editKiyakuName(String nm, String ankkohokbn, String ankkeinamkbn, String yago) {
		// ・入力引数．法人個人区分が "1"（法人） の場合
		if ("1".equals(ankkohokbn)) {
			return nm;
			// ・入力引数．法人個人区分が "2"（個人事業者） の場合、入力引数．契約者名表示区分 が1 の場合
		} else if ("2".equals(ankkohokbn) && "1".equals(ankkeinamkbn)) {
			return StringUtil.nullToBlank(yago);
			// ・入力引数．法人個人区分が "2"（個人事業者） の場合、入力引数．契約者名表示区分 が0 の場合
		} else if ("2".equals(ankkohokbn) && "0".equals(ankkeinamkbn)) {
			return convertName(nm);
			// 法人個人区分が 0(みなし法人) の場合
		} else if ("0".equals(ankkohokbn)) {
			return nm;
			// 法人個人区分が 3(個人) の場合
		} else if ("3".equals(ankkohokbn)) {
			return nm;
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
