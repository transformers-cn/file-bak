package jp.co.gesc.second.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.second.dao.ApplyStatusGridListDao;
import jp.co.gesc.second.service.ApplyStatusGridListService;
import jp.co.gesc.second.valueobject.ApplyStatusGridListVO;


import oracle.sql.Datum;
import oracle.sql.STRUCT;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
/**
*
* File Name: ApplyStatusGridListServiceImpl.java (申込案件ステータス)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public class ApplyStatusGridListServiceImpl extends BaseBusinessServiceImpl implements
		ApplyStatusGridListService {

	private ApplyStatusGridListDao ApplyStatusGridListDao;

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private String className = getClass().getName();
	
	/**
	 * <P>申込案件ステータス件数取得 </P>
	 * 
	 * @param ApplyStatusGridListVO applyStatusGridListVO  入力パラメタ
	 * 
	 * @return List<ApplyStatusGridListVO> applystatusgridlist 画面表示結果リスト
	 * 
	 * @throws なし
	 * 
	 */
	public List<ApplyStatusGridListVO> getApplyStatusGridList(
			ApplyStatusGridListVO applyStatusGridListVO) {
		//ログ　処理開始
		logger.debug("going into " + className + ".getApplyStatusGridList");
		
		List<ApplyStatusGridListVO> relultlist = ApplyStatusGridListDao.getApplyStatusGridList(applyStatusGridListVO);
		
		//表示リスト初期化
		List<ApplyStatusGridListVO> applystatusgridlist = new ArrayList<ApplyStatusGridListVO>();
		
		//件数初期化 検索結果がない場合、0件で設定
		String CNT_AGREE ="0"; //可決
		String CNT_INVEST = "0"; //審査中
		String CNT_AGAIN = "0"; //再申込依頼
		String CNT_CONFIRMING ="0";//契約確認中
		String CNT_CONFIRMED = "0";//契約確認済
		
		//検索結果が存在する場合、1件だけ
		if (relultlist!=null && relultlist.size()>0) {
			 CNT_AGREE = relultlist.get(0).getCNT_AGREE(); //可決件数
			 CNT_INVEST = relultlist.get(0).getCNT_INVEST(); //審査中件数
			 CNT_AGAIN = relultlist.get(0).getCNT_APL_AGAIN(); //再申込依頼件数
			 CNT_CONFIRMING = relultlist.get(0).getCNT_CONFIRMING();//契約確認中件数
			 CNT_CONFIRMED = relultlist.get(0).getCNT_CONFIRMED();//契約確認済件数
		}
		//画面レイアウトによって、検索結果を編集する。
		//例：1 可決 50
		for (int idx=1;idx<=5;idx++) {
			//可決 
			ApplyStatusGridListVO applyStatusGridListVOtemp = new ApplyStatusGridListVO();
			
			applyStatusGridListVOtemp.setNo(String.valueOf(idx));//番号
			
			if (idx == 1) {
				//可決 
				applyStatusGridListVOtemp.setAnkmousikomicnt(CNT_AGREE);		  //ステータス件数
				applyStatusGridListVOtemp.setKnjhantei(SystemConstant.AGREE_NAME);//ステータス名前
			} else if (idx == 2) {
				//審査中 
				applyStatusGridListVOtemp.setAnkmousikomicnt(CNT_INVEST);		  //ステータス件数
				applyStatusGridListVOtemp.setKnjhantei(SystemConstant.INVEST_NAME);//ステータス名前
			} else if (idx == 3) {
				//再申込依頼件数
				applyStatusGridListVOtemp.setAnkmousikomicnt(CNT_AGAIN);		 //ステータス件数
				applyStatusGridListVOtemp.setKnjhantei(SystemConstant.AGAIN_NAME);//ステータス名前
			} else if (idx == 4) {
				//契約確認中件数 
				applyStatusGridListVOtemp.setAnkmousikomicnt(CNT_CONFIRMING);	//ステータス件数
				applyStatusGridListVOtemp.setKnjhantei(SystemConstant.CONFIRMING_NAME);//ステータス名前
			} else if (idx == 5) {
				//契約確認済 
				applyStatusGridListVOtemp.setAnkmousikomicnt(CNT_CONFIRMED);	//ステータス件数
				applyStatusGridListVOtemp.setKnjhantei(SystemConstant.CONFIRMED_NAME);//ステータス名前
			}
			
			applystatusgridlist.add(applyStatusGridListVOtemp);
		}
		//ログ　処理終了
		logger.debug("going out " + className + ".getApplyStatusGridList");
		
		return applystatusgridlist;
	}


	public ApplyStatusGridListDao getApplyStatusGridListDao() {
		return ApplyStatusGridListDao;
	}

	public void setApplyStatusGridListDao(ApplyStatusGridListDao ApplyStatusGridListDao) {
		this.ApplyStatusGridListDao = ApplyStatusGridListDao;
	}

}
