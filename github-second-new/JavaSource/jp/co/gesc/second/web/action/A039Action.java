package jp.co.gesc.second.web.action;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.A039Service;
import jp.co.gesc.second.valueobject.A039VO;
import jp.co.gesc.second.valueobject.A039VO01;
import jp.co.gesc.second.valueobject.SECOMOrderfileDownloadVO;
import jp.co.gesc.second.valueobject.UN1M058VO;
import jp.co.gesc.second.web.form.A039Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: A039Action.java (SECOM注文書ダウンロード用アクション)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/07/06		  ShanYi		新規作成
*
************************************************************/
public class A039Action extends BaseAction{
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		A039Service a039Service = (A039Service)getService("A039_SERVICE", request);

		/* タイプの転換を強制します*/
		A039Form a039Form = (A039Form)form;
		
		A039VO a039vo = a039Form.getA039vo();
		
		//　アクションモード
		String mode = request.getParameter("mode");

		// ダウンロードIDを取得、メールのリンクからparamの値は有り、その他場合は無し
		String downloadId = (String) request.getParameter("downloadId");

		// URLのチェック
		if(StringUtil.isBlank(mode) && !StringUtil.isBlank(downloadId)){
			A002Service a002Service = (A002Service)getService("A002_SERVICE", request);
			//IPチェックを行う
			UN1M058VO un1m058vo = new UN1M058VO();
			un1m058vo.setAnkIpAddress(this.getIpAddr(request));
			//UN1M058テーブルのストア区分を設定。
			un1m058vo.setAnkStoreKbn(SystemConstant.SECOM_KBN_IP);
			boolean ipCheckRes = a002Service.isIPCheckByStoreKbn(un1m058vo);
			// IPチェックは失敗
			if(!ipCheckRes){
				addBusinessMessage(request, MessageConstant.ERR118);
				request.setAttribute("errorCode", "SECOM_ERR");
				logger.debug("IPチェックは失敗");
				return mapping.findForward("checkFailed");
			}
			
			List SECOMDownloadInfoList= a039Service.getDownloadInfo(downloadId);
			//ダウンロードＩＤは無し
			if(StringUtil.isBlank(SECOMDownloadInfoList)){
				addBusinessMessage(request, MessageConstant.ERR132);
				request.setAttribute("errorCode", "SECOM_ERR");
				logger.debug("ダウンロードＩＤは無し");
				return mapping.findForward("checkFailed");
			} else {
				SECOMOrderfileDownloadVO secomDownloadVo = (SECOMOrderfileDownloadVO) SECOMDownloadInfoList.get(0);
				String errorMsg = this.checkDownloadInfo(secomDownloadVo);
				if(!StringUtil.isBlank(errorMsg)){
					addBusinessMessage(request, errorMsg);
					request.setAttribute("errorCode", "SECOM_ERR");
					return mapping.findForward("checkFailed");
				}
				a039Form.setDownUuid(secomDownloadVo.getDownUuid());
				a039Form.getA039vo().setSeqNo(secomDownloadVo.getSeqNo());
				//チェック成功、セコム注文書ダウンロード用のログイン画面に遷移する。
				return mapping.findForward("A039");
			}
			
		//ログイン成功、初期照会
		} else if("INI".equals(mode)){
			
			//タウンロード情報を取得
			SECOMOrderfileDownloadVO downloadInfo = (SECOMOrderfileDownloadVO) a039Service.getDownloadInfo(a039Form.getDownUuid()).get(0);
			
			//パスコードのチェックは失敗、ログイン画面にエラーメッセージを表示
			if(!a039Form.getPassCode().equals(downloadInfo.getPassCode())){
				addBusinessMessage(request, MessageConstant.ERR133);
				return mapping.findForward("A039");
			}
			
			//整理番号
			a039Form.getA039vo().setAplNo(downloadInfo.getAplNo());
			//連番
			a039Form.getA039vo().setSeqNo(downloadInfo.getSeqNo());
			
			//申込情報取得
			A039VO chumonSyoMousikomiInfoVO = a039Service.getChumonSyoMousikomiInfo(a039Form.getA039vo());
			
			//物件情報取得
			List chumonSyoBukkenList = a039Service.getChumonSyoBukkenList(chumonSyoMousikomiInfoVO);
			List bukkenList = chumonSyoMousikomiInfoVO.getBukkenList();
			//小計
			int subtotal = 0;
			if(!StringUtil.isBlank(chumonSyoBukkenList)){
				for(int i=0; i<chumonSyoBukkenList.size(); i++){
					A039VO01 bukkenVO = (A039VO01)chumonSyoBukkenList.get(i);
					
					// 小計=全物件の金額 (単価*数量)の合計
					subtotal = subtotal + Integer.parseInt(bukkenVO.getPropertyPriceSum());
					
					//単価のフォーマット
					bukkenVO.setPropertyPrice(NumberUtil.formatNumber(String.valueOf(bukkenVO.getPropertyPrice()), "###,###"));
					
					//金額 (単価*数量)のフォーマット
					bukkenVO.setPropertyPriceSum(NumberUtil.formatNumber(String.valueOf(bukkenVO.getPropertyPriceSum()), "###,###"));
					bukkenList.add(bukkenVO);
				}
				chumonSyoMousikomiInfoVO.setSubtotal(NumberUtil.formatNumber(String.valueOf(subtotal), "###,###"));
				
				// 消費税 = 税率*小計(小数以下切捨)
				int tax = (int) (NumberUtil.toDouble(chumonSyoMousikomiInfoVO.getConsumptiontaxRt()) * subtotal);
				// 消費税のフォーマット
				chumonSyoMousikomiInfoVO.setTax(NumberUtil.formatNumber(String.valueOf(tax), "###,###"));
				
				// 合計 = 小計＋消費税
				chumonSyoMousikomiInfoVO.setTotal(NumberUtil.formatNumber(String.valueOf(subtotal + tax), "###,###"));
			}
			//画面の申込情報を設定する。
			a039Form.setA039vo(this.mousikomiInfoEdit(chumonSyoMousikomiInfoVO));
			
			logger.debug("A039  SECOM注文書ダウンロード  ログイン");
			
			//画面遷移
			return mapping.findForward("A040");
			
		/**「承認」ボタン押下*/
		} else if ("SYN".equals(mode)){
			//【注文書状態】を【S請完（注文請完了）】に変更する。
			a039vo.setSecomOrderFileStatus("3");
			a039Service.updateSecomOrderFileStatus(a039vo);
			
			logger.debug("A039  SECOM注文書ダウンロード  承認");
			
			//画面遷移
			return mapping.findForward("A040");
			
		/**「承認取消し」ボタンをクリック*/
		} else if ("SYNCAL".equals(mode)){
			//【注文書状態】を【S請待（請処理待）】に変更する。
			a039vo.setSecomOrderFileStatus("2");
			a039Service.updateSecomOrderFileStatus(a039vo);
			
			logger.debug("A039  SECOM注文書ダウンロード  承認取消し");
			
			//画面遷移
			return mapping.findForward("A040");
			
		/**「PDFダウンロード」ボタンをクリック*/
		} else if ("PDF".equals(mode)){
			SECOMOrderfileDownloadVO secomDownloadVo = (SECOMOrderfileDownloadVO) a039Service.getDownloadInfo(a039Form.getDownUuid()).get(0);
			String errorMsg = this.checkDownloadInfo(secomDownloadVo);
			if(!StringUtil.isBlank(errorMsg)){
				addBusinessMessage(request, errorMsg);
				request.setAttribute("errorCode", "SECOM_ERR");
				return mapping.findForward("checkFailed");
			}

			a039vo.setSeqNo(secomDownloadVo.getSeqNo());
			a039vo.setAplNo(secomDownloadVo.getAplNo());
			a039Service.delOrderBlob(a039vo.getAplNo());
			a039Service.insertOrderBlob(a039vo);
			A039VO pdfVo = new A039VO();
			pdfVo = a039Service.getPdfFile(a039vo);
			//チェック成功、セコム注文書を出力する。
			this.createPdfFile(pdfVo.getPdfFile(), a039vo.getAplNo(), request, response);
			
			//ダウンロード回数を更新
			a039Service.updateDownloadCntForSECOM(a039Form.getDownUuid());
				
			logger.debug("A039  SECOM注文書ダウンロード  PDFダウンロード");
			
		}
			
		return null;
	}
	
	/**
	 * IPアドレスを取得する。
	 * @param request
	 * @return　IPアドレス
	 */
	private String getIpAddr(HttpServletRequest request) {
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
			// SQL用IPアドレス
			if (!StringUtil.isBlank(ipAddr) && !"unknown".equalsIgnoreCase(ipAddr)) {
				ipString.append("'" + ipAddr + "',");
			}
		}
		String ip = ipString.toString().substring(0,ipString.toString().length() - 1);
		logger.info("Request IP Address:" + ip);
		return ip;
	}
	
	/**
	 * 注文書取戻し認証＆メール有効期間認証、
	 * @param downloadVo
	 * @return エラーメッセージ
	 */
	private String checkDownloadInfo(SECOMOrderfileDownloadVO downloadVo){
		try {
			
			//取り消しフラグを判断(1:取り消し、以外:正常)
			if("1".equals(downloadVo.getCancelFlag())){
				logger.debug("注文書取戻し");
				return MessageConstant.ERR139;
			}

			String validityDate = downloadVo.getValidityDate();
			String nowDateTime = DateUtil.getNowTime();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddhhmmss");
			// 有効期間 < システム時間 ⇒ エラーメッセージに表示
			if(sdf.parse(validityDate).getTime() < sdf.parse(nowDateTime).getTime()){
				logger.debug("有効期間が切れています。");
				return MessageConstant.ERR140;
			}
			
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return "";
	}
	
	/**
	 * 申込情報を編集
	 * @param chumonSyoMousikomiInfoVO（ＤＢの申込情報）
	 * @return　申込情報
	 */
	private A039VO mousikomiInfoEdit(A039VO chumonSyoMousikomiInfoVO){
		
		// 発行日はYYYY/MM/DDフォーマット
		if(!StringUtil.isBlank(chumonSyoMousikomiInfoVO.getIssueDate()) && !"0".equals(chumonSyoMousikomiInfoVO.getIssueDate())) {
			chumonSyoMousikomiInfoVO.setIssueDate(DateUtil.getDateString(chumonSyoMousikomiInfoVO.getIssueDate()));
		} else {
			chumonSyoMousikomiInfoVO.setIssueDate("");
		}
		
		// 商号・代表社名（画面表示用）を設定
		String businessNm = "";
		//個人法人区分が「3：法人」の場合
		if("3".equals(chumonSyoMousikomiInfoVO.getApplicantCls())){
			//法人呼称前後区分=1の場合
			if("1".equals(chumonSyoMousikomiInfoVO.getCorporatedesignationbaCls())){
				//商号・代表社名＝法人呼称＋全角スペース＋申込者氏名漢字
				businessNm = chumonSyoMousikomiInfoVO.getClsNm1() + "　" + chumonSyoMousikomiInfoVO.getApplicantkanjiNm();
			} else {
				//商号・代表社名＝申込者氏名漢字＋全角スペース＋法人呼称
				businessNm = chumonSyoMousikomiInfoVO.getApplicantkanjiNm() + "　" + chumonSyoMousikomiInfoVO.getClsNm1();
			}
			
		//個人法人区分が「2：個人事業者」の場合
		} else if ("2".equals(chumonSyoMousikomiInfoVO.getApplicantCls())){
			//勤務先部署名漢字＝ブランクの場合
			if(StringUtil.isBlank(chumonSyoMousikomiInfoVO.getWorkdeptkanjiNm())){
				//商号・代表社名＝申込者氏名漢字
				businessNm = chumonSyoMousikomiInfoVO.getApplicantkanjiNm();
						
			//勤務先部署名漢字≠ブランクの場合
			} else {
				//商号・代表社名＝勤務先部署名漢字＋全角スペース＋申込者氏名漢字
				businessNm = chumonSyoMousikomiInfoVO.getWorkdeptkanjiNm() + "　" + chumonSyoMousikomiInfoVO.getApplicantkanjiNm();
			}
			
		} else {
			//商号・代表社名＝申込者氏名漢字
			businessNm = chumonSyoMousikomiInfoVO.getApplicantkanjiNm();
		}
		chumonSyoMousikomiInfoVO.setBusinessNm(businessNm);
		
		// 所在地（画面表示用）を設定
		String businessAddr = "";
		//個人法人区分が「2：個人事業者」の場合
		if("2".equals(chumonSyoMousikomiInfoVO.getApplicantCls())){
			//勤務先市町村コード＝ブランクの場合
			if(StringUtil.isBlank(chumonSyoMousikomiInfoVO.getWorkMunicipalityCd())){
				//本人住所＝ブランクの場合
				if(StringUtil.isBlank(chumonSyoMousikomiInfoVO.getAa01hb00Honnin())){
					//所在地＝住所以下名
					businessAddr = chumonSyoMousikomiInfoVO.getAddresskanjidetailNm();
				//本人住所≠ブランクの場合
				} else {
					//所在地＝本人住所＋全角スペース＋住所以下名
					businessAddr = chumonSyoMousikomiInfoVO.getAa01hb00Honnin() + "　" + chumonSyoMousikomiInfoVO.getAddresskanjidetailNm();
				}
				
			//勤務先市町村コード≠ブランクの場合
			} else {
				//勤務先住所＝ブランクの場合
				if(StringUtil.isBlank(chumonSyoMousikomiInfoVO.getAa01hb00Work())){
					//所在地＝勤務先住所漢字以下名
					businessAddr = chumonSyoMousikomiInfoVO.getWorkaddressdetailNm();
					
				//本人住所≠ブランクの場合
				} else {
					//所在地＝勤務先住所＋全角スペース＋勤務先住所漢字以下名
					businessAddr = chumonSyoMousikomiInfoVO.getAa01hb00Work() + "　" + chumonSyoMousikomiInfoVO.getWorkaddressdetailNm();
				}
			}
		} else {
			//本人住所＝ブランクの場合
			if(StringUtil.isBlank(chumonSyoMousikomiInfoVO.getAa01hb00Honnin())){
				//所在地＝住所以下名
				businessAddr = chumonSyoMousikomiInfoVO.getAddresskanjidetailNm();
				
			//本人住所≠ブランクの場合
			} else {
				//所在地＝本人住所＋全角スペース＋住所以下名
				businessAddr = chumonSyoMousikomiInfoVO.getAa01hb00Honnin() + "　" + chumonSyoMousikomiInfoVO.getAddresskanjidetailNm();
			}
		}
		chumonSyoMousikomiInfoVO.setBusinessAddr(businessAddr);
		
		// 搬入期日はYYYY/MM/DDフォーマット
		if(!StringUtil.isBlank(chumonSyoMousikomiInfoVO.getInstalationDate()) && !"0".equals(chumonSyoMousikomiInfoVO.getInstalationDate())) {
			chumonSyoMousikomiInfoVO.setInstalationDate(DateUtil.getDateString(chumonSyoMousikomiInfoVO.getInstalationDate()));
		} else {
			chumonSyoMousikomiInfoVO.setInstalationDate("");
		}
		
		return chumonSyoMousikomiInfoVO;
	}
	
	/**
	 * PDFファイルを作成する。
	 * @param DB_pdfFile：T_ORDER_BLOBのPDF_FILE
	 */
	private void createPdfFile(byte[] DB_pdfFile, String aplNo, HttpServletRequest request, HttpServletResponse response) {
		try {
			logger.debug("PDFのダウンロードは処理開始");
			String fileName = "SECOM_ChumonSyo_" + aplNo + DateUtil.getNowMilSec() + SystemConstant.PDFSUFFIX;
			logger.debug("fileName=" + fileName);
			byte[] buffer = new byte[1024];
			response.setContentType("application/pdf");
			response.setHeader("Content-Disposition","attachment;filename=" + fileName);
			response.addHeader("Cache-Control", "no-cache");
			ServletOutputStream outputStream = response.getOutputStream();
			InputStream iStream = new ByteArrayInputStream(DB_pdfFile);
			int size = 0;
			while((size = iStream.read(buffer)) != -1)
			{
				outputStream.write(buffer, 0, size);
			}
			iStream.close();
			outputStream.close();
			outputStream.flush();
			logger.debug("PDFのダウンロードは処理終了");
		} catch (IOException e1) {
			logger.debug("ダウンロード異常終了しました。");
			addBusinessMessage(request, MessageConstant.ERR134);
			e1.printStackTrace();
		}catch (Exception e) {
			logger.debug("ダウンロード異常終了しました。");
			addBusinessMessage(request, MessageConstant.ERR134);
			e.printStackTrace();
		}
	}
}





