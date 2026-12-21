package jp.co.gesc.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.second.dao.ApproveGridListDao;
import jp.co.gesc.second.service.ApproveGridListService;
import jp.co.gesc.second.valueobject.ApplyStatusGridListVO;
import jp.co.gesc.second.valueobject.ApproveGridListVO;
import jp.co.gesc.second.valueobject.ApprovedSubGridListVO;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
/**
*
* File Name: ApproveGridListServiceImpl.java (グリッド_可決申込一覧)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public class ApproveGridListServiceImpl extends BaseBusinessServiceImpl implements
		ApproveGridListService {

	private ApproveGridListDao ApproveGridListDao;

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private String className = getClass().getName();

	/**
	 * <P>グリッド_可決申込一覧取得</P>
	 * 
	 * @param ApproveGridListVO approveGridListVO  入力パラメタ
	 * 
	 * @return List<ApproveGridListVO> approveGridList 画面表示結果リスト
	 * 
	 * @throws なし
	 * 
	 */
	public List<ApproveGridListVO> getApproveGridList(
			ApproveGridListVO approveGridListVO) {
		//ログ　処理開始
		logger.debug("going into " + className + ".getApproveGridList");

		List<ApproveGridListVO> relultlist = ApproveGridListDao.getApproveGridList(approveGridListVO);
		
		List<ApproveGridListVO> approveGridList = new ArrayList<ApproveGridListVO>();
		
		
		
		
		if (relultlist !=null && relultlist.size() >0) {
			
			//DB=>画面設定
			for (ApproveGridListVO approveGridListVOtemp:relultlist) {
				
				// SubGridに表示する為のオブジェクトの初期化
				ApprovedSubGridListVO  subgrid =  new ApprovedSubGridListVO();
				
				ApproveGridListVO approveGridListVO_GAMAN = new ApproveGridListVO();
				
				approveGridListVO_GAMAN.setKariapproveno(StringUtil.nullToBlank(approveGridListVOtemp.getKARIAPPROVENO_DB()));//（仮）承認番号
				approveGridListVO_GAMAN.setAnkmosnm(StringUtil.nullToBlank(approveGridListVOtemp.getANKMOSNM_DB()));//申込者名
				approveGridListVO_GAMAN.setKnjeigyousername(StringUtil.nullToBlank(approveGridListVOtemp.getKNJEIGYOUSERNAME_DB()));//案件担当者名
				approveGridListVO_GAMAN.setAnksts(StringUtil.nullToBlank(approveGridListVOtemp.getANKSTS_DB()));//ステータス
				approveGridListVO_GAMAN.setDaibukken(StringUtil.nullToBlank(approveGridListVOtemp.getDAIBUKKEN_DB()));//代表物件
				approveGridListVO_GAMAN.setAnkmosymd(StringUtil.nullToBlank(approveGridListVOtemp.getANKMOSYMD_DB()));//申込受付日
				approveGridListVO_GAMAN.setAnkseirino(StringUtil.nullToBlank(approveGridListVOtemp.getKARIAPPROVENO_DB()));//整理番号(Hidden)  （仮）承認番号===>整理番号(Hidden)
				approveGridListVO_GAMAN.setAnknewmodifyflg(StringUtil.nullToBlank(approveGridListVOtemp.getKEIYAKU_FILE_FLAG_DB()));//契約出力ボタンFlag
				approveGridListVO_GAMAN.setApplicant_cls(StringUtil.nullToBlank(approveGridListVOtemp.getAPPLICANT_CLS_DB()));//個人法人区分
				
				// SubGridに表示する値のセット
				subgrid.setMonlamt(StringUtil.nullToBlank(approveGridListVOtemp.getMONLAMT_DB()));//リース料
				subgrid.setNumkeicnt(StringUtil.nullToBlank(approveGridListVOtemp.getNUMKEICNT_DB()));//回数
				subgrid.setTorikomizyouken(StringUtil.nullToBlank(approveGridListVOtemp.getTORIKUMICONDITION_DB()));//取組条件
				subgrid.setANKWEBTORSYU_DB(StringUtil.nullToBlank(approveGridListVOtemp.getANKWEBTORSYU_DB()));//取引種類
				subgrid.setVendamt(StringUtil.nullToBlank(approveGridListVOtemp.getVENDAMT_DB()));//物件金額
				
				
				// 可決申込一覧のSubGridの値をリストに追加
				List<ApprovedSubGridListVO> subgridList = new ArrayList<ApprovedSubGridListVO>();
				subgridList.add(subgrid);
				approveGridListVO_GAMAN.setSubGridApprovedList(subgridList);	
				
				approveGridList.add(approveGridListVO_GAMAN);
			}
		}
		//ログ　処理終了
		logger.debug("going out " + className + ".getApproveGridList");
		return approveGridList;
		
	}


	public ApproveGridListDao getApproveGridListDao() {
		return ApproveGridListDao;
	}

	public void setApproveGridListDao(ApproveGridListDao ApproveGridListDao) {
		this.ApproveGridListDao = ApproveGridListDao;
	}

}
