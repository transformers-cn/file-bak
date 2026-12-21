package jp.co.gesc.second.service.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.dao.UWListDao;
import jp.co.gesc.second.service.UWListService;
import jp.co.gesc.second.valueobject.UWListVO;

/**
 * 
 * File Name: UWListServiceImpl.java (審査結果一覧)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/14		liq   　     新規作成
**/
public class UWListServiceImpl extends BaseBusinessServiceImpl implements
		UWListService {

	/** 審査結果一覧UWListDao */
	public UWListDao uwListDao;
	
	/**
	 * 審査結果一覧を取得する
	 * 
	 * @param uwListVO
	 *            審査結果VO
	 * @return List 審査結果
	 */
	public List getUWList(UWListVO uwListVO) {

		// WEB申込番号文字列
		String webNoList = "";
		// 整理番号文字列
		String ankSeiriNoList = "";
		// WEB申込番号はマップ化
		Map<Integer, String> webNoMap = new HashMap<Integer, String>();
		// 整理番号はマップ化
		Map<Integer, String> ankSeiriNoMap = new HashMap<Integer, String>();
		// Web申込番号で取得した整理番号はマップ化
		Map<String, String> itoSeiriNoMap = new HashMap<String, String>();

		// Second申込履歴データ（審査結果VOリスト）を取得
		List<UWListVO> uwList = uwListDao.getUWList(uwListVO);
		for (int index = 0; index < uwList.size(); index++) {
			UWListVO uwMenuListVO = uwList.get(index);
			// 審査結果VOリスト.審査結果VO.番号区分 ＝ "1" の場合は、下記処理を実行する。
			if ("1".equals(uwList.get(index).getBangoukb())) {
                // 取得した整理番号はNullである場合は、
				uwMenuListVO.setAnkseirino("");
				// 番号区分にNullを設定する
				uwMenuListVO.setBangoukb(null);
				// 申込者名を設定する
				uwMenuListVO.setKnjkeinamn(StringUtil.nullToBlank(uwMenuListVO.getKnjkeinamn()));
				// 審査結果VOリスト.審査結果VO.契約書出力の制御フラグ＝"0"
				uwMenuListVO
						.setKeiyakusyutsuryokuflg(StringUtil.nullToBlank(SystemConstant.KEIYAKUSYUTSURYOKU_FLY));
				// 審査結果VOリスト.審査結果VO.審査ステータス＝"審査中"
				uwMenuListVO.setKnjhantei(StringUtil.nullToBlank(SystemConstant.INVEST_NAME));
			}
			// 審査結果VOリスト.審査結果VO.番号区分 ＝ "2" の場合は、下記処理を実行する。
			else if ("2".equals(uwList.get(index).getBangoukb())) {
				// 申込番号を設定する
				webNoMap.put(index, uwList.get(index).getNo());
				// 検索条件を作成する（Web申込番号）
				webNoList = webNoList + uwList.get(index).getNo() + ",";
			}
			// 審査結果VOリスト.審査結果VO.番号区分 ＝ "3" の場合は、下記処理を実行する。
			else if ("3".equals(uwList.get(index).getBangoukb())) {
				// 整理番号を設定する
				ankSeiriNoMap.put(index, uwList.get(index).getNo());
				// 検索条件を作成する（整理番号）
				ankSeiriNoList = ankSeiriNoList + "'" + uwList.get(index).getNo() +  "'"
						+ ",";
			}
		}
		// 審査結果VOリスト.審査結果VO.WEB申込番号より、ITOから整理番号を取得する
		if (StringUtil.isNotEmpty(webNoList)) {
			// 検索条件を作成する（Web申込番号）
			webNoList = webNoList.substring(0, webNoList.length() - 1);

			// 検索条件を設定する
			uwListVO.setAnkWebMouNo(webNoList);
			// ITOから、整理番号を取得する
			List<UWListVO> seinoList = this.getSeinoList(uwListVO);

			for (UWListVO uwlistvo : seinoList) {
				// キー：Web申込番号、Value：整理番号
				itoSeiriNoMap.put(uwlistvo.getWmf_web_mouno(), uwlistvo
						.getAnkseirino());
			}
			// Indexより、Web申込番号を取得する
			Iterator itwebNoMap = webNoMap.keySet().iterator();
			while (itwebNoMap.hasNext()) {
				// キーを取得しゅする
				Integer indexKey = (Integer) itwebNoMap.next();
				// Web申込番号を取得する
				String webNoValue = webNoMap.get(indexKey);
				// 取得した整理番号はNullである場合は、
				if (StringUtil.isEmpty(itoSeiriNoMap.get(webNoValue))) {
					UWListVO uwWebNoVo = uwList.get(indexKey);
					// 番号区分にNullを設定する
					uwWebNoVo.setBangoukb(null);
					// 取得した整理番号はNullである場合は、
					uwWebNoVo.setAnkseirino("");
					// 申込者名を設定する
					uwWebNoVo.setKnjkeinamn(StringUtil.nullToBlank(uwWebNoVo.getKnjkeinamn()));
					// 契約書出力の制御フラグ＝"0"
					uwWebNoVo
							.setKeiyakusyutsuryokuflg(StringUtil.nullToBlank(SystemConstant.KEIYAKUSYUTSURYOKU_FLY));
					// 審査ステータス＝"審査中"
					uwWebNoVo.setKnjhantei(StringUtil.nullToBlank(SystemConstant.INVEST_NAME));
				}
				// 上記以外場合は、下記処理を実行する
				else {
					// 整理番号を設定する
					ankSeiriNoMap.put(indexKey, itoSeiriNoMap.get(webNoValue));
					// 検索条件を作成する（整理番号）
					ankSeiriNoList = ankSeiriNoList
							+ "'"+itoSeiriNoMap.get(webNoValue) + "'"+",";
				}
			}
		}

		// 整理番号で取得した審査結果をマップ化
		Map<String, UWListVO> itoResultMap = new HashMap<String, UWListVO>();

		if (StringUtil.isNotEmpty(ankSeiriNoList)) {

			// 検索条件を作成する（整理番号）
			ankSeiriNoList = ankSeiriNoList.substring(0, ankSeiriNoList
					.length() - 1);
			// 検索条件を設定する
			uwListVO.setAnkseirino(ankSeiriNoList);
			
			// ITOから、審査結果を取得する
			List<UWListVO> allDataList = this.getAllDataList(uwListVO);

			for (UWListVO itoData : allDataList) {
				// キー：整理番号、Value：審査結果VO
				itoResultMap.put(itoData.getAnkseirino(), itoData);
			}

			// Indexより、整理番号を取得する
			Iterator itSeiriNoMap = ankSeiriNoMap.keySet().iterator();
			while (itSeiriNoMap.hasNext()) {
				// キーを取得しゅする
				Integer indexKey = (Integer) itSeiriNoMap.next();
				// 整理番号を取得する
				String seiriNoValue = ankSeiriNoMap.get(indexKey);
				// 審査結果を設定する
				uwList.set(indexKey, itoResultMap.get(seiriNoValue));
			}
		}

		return uwList;
	}

	/**
	 * 整理番号を取得する
	 * 
	 * @param uwListVO
	 *            審査結果VO
	 * @return List 整理番号
	 */
	public List getSeinoList(UWListVO uwListVO) {
		
		return uwListDao.getSeinoList(uwListVO);
	}
	
	/**
	 * ITO審査結果一覧を取得する
	 *
	 * @param uwListVO 審査結果VO
	 * @return List ITO審査結果
	 */
	public List getAllDataList(UWListVO uwListVO) {
		return uwListDao.getAllDataList(uwListVO);
	}
	
	public UWListDao getUwListDao() {
		return uwListDao;
	}

	public void setUwListDao(UWListDao uwListDao) {
		this.uwListDao = uwListDao;
	}

}
