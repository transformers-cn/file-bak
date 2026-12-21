package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.SvfSingleService;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SvfPropertyUtil;
import jp.co.gesc.second.dao.A038Dao;
import jp.co.gesc.second.service.A038Service;
import jp.co.gesc.second.valueobject.A038VO;
import jp.co.gesc.second.valueobject.A038VO01;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A038ServiceImpl.java (FX注文書発行サービス)
*　　　　 
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/9/18		 shanyi		         新規作成
**/
public class A038ServiceImpl extends BaseBusinessServiceImpl implements A038Service {

	private final Log logger = LogFactory.getLog(getClass());
	
	private SvfSingleService svfService;

	private A038Dao a038dao;
	
	public A038Dao getA038dao() {
		return a038dao;
	}

	public void setA038dao(A038Dao a038dao) {
		this.a038dao = a038dao;
	}
	
	public SvfSingleService getSvfService() {
		return svfService;
	}

	public void setSvfService(SvfSingleService svfService) {
		this.svfService = svfService;
	}
	
	/**
	 * FX注文書発行用情報を取得する。
	 * @param aplNo 整理番号
	 * @return FX注文書情報
	 */
	@Override
	public A038VO getFxInfo(String aplNo) {
		return a038dao.getFxInfo(aplNo);
	}

	/**
	 * FX注文書物件情報を取得する。
	 */
	@Override
	public List getFxBukkenList(A038VO01 a038VO01) {
		return a038dao.getFxBukkenList(a038VO01);
	}

	/**
	 * FX注文書を作成する。
	 */
	@Override
	public String createFxPdfFile(String pdfPath, String userID, A038VO a038VO) {
		
		logger.debug("Start : createFxPdfFile()");
		
		//ＳＶＦの初期化
		svfService.initialize(userID);
		String svfFormName = SvfPropertyUtil.getInstance().getPropertyString(SystemConstant.SVF_FxOrder1_FORM_NAME_KEY);
		svfService.VrSetSpoolFileName2(pdfPath, userID, SystemConstant.SVF_FxOrder1_FORM_NAME_KEY);
		
		//SVFのフォームを設定します
		svfService.VrSetForm(svfFormName, SystemConstant.MODE_REPORTWRITER);

		// PDFファイルを出力
		ouputFxPDF(a038VO);

		//出力ページ設定
		svfService.VrPage("1");
		
		//設定完了のフォームを吐き出す
		svfService.VrEndRecord();
		svfService.VrPrint();
		
		//合わせてSVFの終了処理を行う
		svfService.close();

		logger.debug("Finish: createFxPdfFile()");
		return svfService.getFileName();
	}


	private void ouputFxPDF (A038VO a038VO) {
		SvfPropertyUtil config = SvfPropertyUtil.getInstance();
		String signImage = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY) + "image/sign.bmp";
		svfService.VrsOut("sign", signImage);
		
		//申込番号
		logger.debug("申込番号 >>>>>> " + a038VO.getAplNo());
		svfService.VrsOut("aplNo", a038VO.getAplNo());
		
		logger.debug("発行日 >>>>>> " + a038VO.getIssueDate());
		if(!StringUtil.isBlank(a038VO.getIssueDate())){
			//発行日 - 年
			logger.debug("発行日 - 年 >>>>>> " + a038VO.getIssueDate().substring(0, 4));
			svfService.VrsOut("issueDatY", a038VO.getIssueDate().substring(0,4));
			
			//発行日 - 月
			logger.debug("発行日 - 月 >>>>>> " + a038VO.getIssueDate().substring(4, 6));
			svfService.VrsOut("issueDatM", a038VO.getIssueDate().substring(4,6));
			
			//発行日 - 日
			logger.debug("発行日 - 日 >>>>>> " + a038VO.getIssueDate().substring(6, 8));
			svfService.VrsOut("issueDatD", a038VO.getIssueDate().substring(6,8));
		}
		
		//ストア名
		logger.debug("ストア名 >>>>>> " + a038VO.getStoreNm());
		if(!StringUtil.isBlank(a038VO.getStoreNm())){
			String storeName = a038VO.getStoreNm();
			//ストア名（漢字） ＋ 全角スペース ＋ ”御中” 
			String lastStr = storeName.substring(storeName.length()-1,storeName.length());
			if("　".equals(lastStr)){
				storeName = storeName + "御中";
			} else {
				storeName = storeName + "　" + "御中";
			}
			logger.debug("ストア名 >>>>>> " + storeName);
			svfService.VrsOut("storeNm", storeName);
		}
			
		//担当部門名
		logger.debug("担当部門名 >>>>>> " + a038VO.getButenName());
		if(!StringUtil.isBlank(a038VO.getButenName())){
			svfService.VrsOut("butenName", a038VO.getButenName());
		}
		
		//担当者名 
		logger.debug("担当者名  >>>>>> " + a038VO.getTantousyaName());
		if(!StringUtil.isBlank(a038VO.getTantousyaName())){
			svfService.VrsOut("tantousyaName", a038VO.getTantousyaName());
		}
		
		//電話番号
		logger.debug("電話番号  >>>>>> " + a038VO.getTelNo());
		if(!StringUtil.isBlank(a038VO.getTelNo())){
			svfService.VrsOut("telNo", a038VO.getTelNo());
		}
		
		//顧客名
		String businessNm = "";
		//法人の場合、「申込者情報」の「申込者氏名漢字」（法人呼称付き）
		if("3".equals(a038VO.getApplicantCls())){
			//法人呼称前後区分：　1前、2後、3不明
			if("1".equals(a038VO.getCorporatedesignationbaCls())){
				//法人呼称 + 申込者氏名漢字
				businessNm = a038VO.getClsNm1() + a038VO.getApplicantkanjiNm();
			} else if("2".equals(a038VO.getCorporatedesignationbaCls())){
				//申込者氏名漢字 + 法人呼称
				businessNm = a038VO.getApplicantkanjiNm() + a038VO.getClsNm1();
			} else {
				//申込者氏名漢字
				businessNm = a038VO.getApplicantkanjiNm();
			}
		} else if("1".equals(a038VO.getApplicantCls())){
		//個人の場合、「申込者情報」の「申込者氏名漢字」
			businessNm = a038VO.getApplicantkanjiNm();
		} else if("2".equals(a038VO.getApplicantCls())){
		//個人事業者の場合、
			//「申込者情報」の「勤務先部署名漢字」＝ブランクの場合、「申込者情報」の「申込者氏名漢字」。
			if(StringUtil.isEmpty(a038VO.getWorkdeptkanjiNm())){
				businessNm = a038VO.getApplicantkanjiNm();
			} else {
			//以外の場合、「申込者情報」の「勤務先部署名漢字」＋全角スペース＋「申込者情報」の「申込者氏名漢字」
				businessNm = a038VO.getWorkdeptkanjiNm() + "　" + a038VO.getApplicantkanjiNm();
			}
		}
		logger.debug("顧客名  >>>>>> " + businessNm);
		svfService.VrsOut("businessNm",businessNm);
		
		// 明細を設定する。
		//物件情報を取得する。
		A038VO01 a038VO01 = new A038VO01();
		a038VO01.setAplNo(a038VO.getAplNo());
		a038VO01.setSeqNo(a038VO.getSeqNo());
		List<A038VO01> getFxBukkenList = this.getFxBukkenList(a038VO01);
		if (StringUtil.isBlank(getFxBukkenList) || getFxBukkenList.size()==0) {
			// 明細レコード終了
			svfService.VrEndRecord();
		} else {
			int subtotal = 0;
			for (A038VO01 fxBukkenInfo : getFxBukkenList) {

				//品名
				logger.debug("品名  >>>>>> " + fxBukkenInfo.getPropertyInf());
				if(!StringUtil.isBlank(fxBukkenInfo.getPropertyInf())){
					svfService.VrsOut("propertyName",fxBukkenInfo.getPropertyInf());
				}
				
				//納入場所
				logger.debug("納入場所  >>>>>> " + fxBukkenInfo.getInstalationLocation());
				if(!StringUtil.isBlank(fxBukkenInfo.getInstalationLocation())){
					svfService.VrsOut("place",fxBukkenInfo.getInstalationLocation());
				}
				
				//数量
				logger.debug("数量  >>>>>> " + fxBukkenInfo.getPropertyNum());
				if(!StringUtil.isBlank(fxBukkenInfo.getPropertyNum())){
					svfService.VrsOut("propertyNum",fxBukkenInfo.getPropertyNum());
				}
				
				//単価
				logger.debug("単価  >>>>>> " + fxBukkenInfo.getPropertyPrice());
				if(!StringUtil.isBlank(fxBukkenInfo.getPropertyPrice())){
					svfService.VrsOut("propertyprice",fxBukkenInfo.getPropertyPrice());
				}
				
				//販売会社
				logger.debug("販売会社  >>>>>> " + fxBukkenInfo.getSallingCompany());
				if(!StringUtil.isBlank(fxBukkenInfo.getSallingCompany())){
					svfService.VrsOut("store",fxBukkenInfo.getSallingCompany());
				}
				
				//金額
				logger.debug("金額  >>>>>> " + fxBukkenInfo.getPropertyPriceSum());
				if(!StringUtil.isBlank(fxBukkenInfo.getPropertyPriceSum())){
					svfService.VrsOut("propertypriceSum",fxBukkenInfo.getPropertyPriceSum());
					
					//物件代金合計 = 金額の合計
					double getPropertyPriceSumD = NumberUtil.toDouble(fxBukkenInfo.getPropertyPriceSum());
					subtotal = (int) (subtotal + getPropertyPriceSumD);
				}
				
				// 明細レコード終了
				svfService.VrEndRecord();
			}
			
			//物件代金合計
			logger.debug("物件代金合計  >>>>>> " + subtotal);
			svfService.VrsOut("subtotal",String.valueOf(subtotal));

			
			//消費税および地方消費税相当額（円未満切捨） = 物件代金合計 * 税率
			int taxCls = 0;
			logger.debug("税率  >>>>>> =" + a038VO.getConsumptiontaxRt());
			if(!StringUtil.isBlank(a038VO.getConsumptiontaxRt())){
				taxCls = (int) (subtotal * NumberUtil.toDouble(a038VO.getConsumptiontaxRt()));
				svfService.VrsOut("taxCls",String.valueOf(taxCls));
			}
			logger.debug("消費税および地方消費税相当額（円未満切捨）  >>>>>> " + String.valueOf(taxCls));
			
			//総合計 = 物件代金合計＋消費税および地方消費税相当額（円未満切捨）
			String total = String.valueOf(subtotal + taxCls);
			logger.debug("総合計  >>>>>> " + total);
			svfService.VrsOut("total",total);
			svfService.VrsOut("total1",total);
		}
		
		//納入期限
		logger.debug("納入期限 >>>>>> " + a038VO.getInstalationDate());
		if(!StringUtil.isBlank(a038VO.getInstalationDate())){
			//納入期限 - 年
			logger.debug("納入期限 - 年 >>>>>> " + a038VO.getInstalationDate().substring(0, 4));
			svfService.VrsOut("instalationDateY", a038VO.getInstalationDate().substring(0, 4));
			
			//納入期限 - 月
			logger.debug("納入期限 - 月 >>>>>> " + a038VO.getInstalationDate().substring(4, 6));
			svfService.VrsOut("instalationDateM", a038VO.getInstalationDate().substring(4, 6));
			
			//納入期限 - 日
			logger.debug("納入期限 - 日 >>>>>> " + a038VO.getInstalationDate().substring(6, 8));
			svfService.VrsOut("instalationDateD", a038VO.getInstalationDate().substring(6, 8));
		}
		
		//支払予定日
		logger.debug("支払予定日 >>>>>> " + a038VO.getPayDat());
		if(!StringUtil.isBlank(a038VO.getPayDat())){
			//支払予定日 - 年
			logger.debug("支払予定日 - 年 >>>>>> " + a038VO.getPayDat().substring(0, 4));
			svfService.VrsOut("payDatY", a038VO.getPayDat().substring(0, 4));
			
			//支払予定日 - 月
			logger.debug("支払予定日 - 月 >>>>>> " + a038VO.getPayDat().substring(4, 6));
			svfService.VrsOut("payDatM", a038VO.getPayDat().substring(4, 6));
			
			//支払予定日 - 日
			logger.debug("支払予定日 - 日 >>>>>> " + a038VO.getPayDat().substring(6, 8));
			svfService.VrsOut("payDatD", a038VO.getPayDat().substring(6, 8));
		}
		
		//連絡事項
		logger.debug("連絡事項 >>>>>> " + a038VO.getContactComment());
		if(!StringUtil.isBlank(a038VO.getContactComment())){
			svfService.VrsOut("memo1", a038VO.getContactComment());
		}
		
		//連番
		logger.debug("連番 >>>>>> " + a038VO.getFxOrderFileVersion());
		if(!StringUtil.isBlank(a038VO.getFxOrderFileVersion())){
			svfService.VrsOut("seqNo", a038VO.getFxOrderFileVersion());
		}
		
	}

	/**
	 * ITO DBリンクの「注文書管理」情報の「FX注文書ステータス」を更新する。
	 */
	@Override
	public int updateFxOrderFileStatus(A038VO a038vo) {
		return a038dao.updateFxOrderFileStatus(a038vo);
	}
	
}