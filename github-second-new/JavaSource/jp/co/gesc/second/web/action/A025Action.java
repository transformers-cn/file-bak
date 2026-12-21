package jp.co.gesc.second.web.action;

import java.util.Calendar;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.ConvertUtility;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A025Service;
import jp.co.gesc.second.valueobject.A025VO;
import jp.co.gesc.second.web.form.A025Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
/**
*
* File Name: A025Action.java (お問い合わせ窓口)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:06 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/

public class A025Action  extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A025Form acctForm = (A025Form) form;
		
		A025Service sedA025Service = (A025Service)getService("A025_SERVICE", request);
		
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);

		if ("INI".equals(acctForm.getMode())) {
			// ストア選択場合
			
			saveToken(request);
			
			return mapping.findForward("success");
			
		} else if ("INS".equals(acctForm.getMode())) {
			
			// 問合せ区分
			String ankToikBn = acctForm.getSedA025VO().getAnkToikBn();
			
			Calendar cal = Calendar.getInstance();
			
			A025VO sedA025VO = acctForm.getSedA025VO();
			
			// 問い合せ窓口テーブルの登録日付
			sedA025VO.setAnkTrkYmd(ConvertUtility.to0PadString( cal.get(Calendar.YEAR) ,4 ) + 
					ConvertUtility.to0PadString( cal.get(Calendar.MONTH) + 1, 2 ) + 
					ConvertUtility.to0PadString( cal.get(Calendar.DATE), 2 ));

			// 問い合せ窓口テーブルの登録時間
			sedA025VO.setAnkTrkTm(ConvertUtility.to0PadString( cal.get(Calendar.HOUR_OF_DAY), 2 ) + 
					ConvertUtility.to0PadString( cal.get(Calendar.MINUTE), 2 ) + 
					ConvertUtility.to0PadString( cal.get(Calendar.SECOND), 2 ) +
                    ConvertUtility.to0PadString( cal.get(Calendar.MILLISECOND), 3 ));
			
			// 問い合せ窓口テーブルのユーザーＩＤ
			sedA025VO.setAnkUserId((String)request.getSession().getAttribute("userId"));
			
			// 問い合せ窓口テーブルのストアコード
			sedA025VO.setAnkStrCd((String)request.getSession().getAttribute("StoreCode"));
			
			// 問い合せ窓口テーブルのユーザー名称
			sedA025VO.setKnjUserNam((String)request.getSession().getAttribute("UserName"));
			
			// 問い合せ窓口テーブルのストア名称
			sedA025VO.setKnjStrNamn((String)request.getSession().getAttribute("StoreName"));
			
			// 問い合せ窓口テーブルのメールアドレス
			sedA025VO.setAnkEmail((String)request.getSession().getAttribute("UserEmail"));
			
			// 問い合せ窓口テーブルの問合せ区分
			sedA025VO.setAnkToikBn(ankToikBn);
			
			// 問い合せ窓口テーブルの問合せ区分名称
			String ankToiName = this.ankToikBnHenkan(ankToikBn);
			
			sedA025VO.setAnkToiName(ankToiName);
			
			// 表題と内容のスペースを削除する。
			sedA025VO.setKnjHyoDai(sedA025VO.getKnjHyoDai().trim());
			
			sedA025VO.setKnjNaiYo(sedA025VO.getKnjNaiYo().trim());
			
			try {
				
				// 問い合せ窓口テーブル(UN1M004)に挿入処理(INSERT)を行なった
				sedA025Service.insertA025(sedA025VO);
				
				MailInfo mailInfo = new MailInfo();
		        // FORM 
		        mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString("INQUIRY_FROM"));
		        // TO 
		        mailInfo.setTo(MailPropertyUtil.getInstance().getPropertyString("INQUIRY_TO"));
		        
		        // 問合せ表題
		        mailInfo.setSubject(createMailSubject(sedA025VO));
		        
		        // 問合せ内容
		        String knjNaiYo = sedA025VO.getKnjNaiYo();
		        
//		        knjNaiYo = knjNaiYo.replaceAll("\r\n", "<br>");
		        
		        sedA025VO.setKnjNaiYo(knjNaiYo);
		        
		        mailInfo.setContent(createMailContents(sedA025VO));
		        
		        SendMail.sendMail(mailInfo);
				
				// 問題がなければ「正常に受付を完了いたしました」とメッセージを表示し、
				request.setAttribute("mes", "正常に受付を完了いたしました。");

				// 各項目をクリアせずに画面を再表示
				acctForm.getSedA025VO().setAnkToikBn("");
				
				acctForm.getSedA025VO().setKnjHyoDai("");
				
				acctForm.getSedA025VO().setKnjNaiYo("");
				
				saveToken(request);
				
				logService.updateLog("A025", "お問い合わせ窓口", "送信", request);
				
				
				
			} catch(Exception ex) {
				
				// 問題が発生した場合は、「メール送信に失敗しました」とメッセージ表示を行なう
				request.setAttribute("mes", "メール送信に失敗しました。");
				
				// 各項目をクリアせずに画面を再表示
				acctForm.getSedA025VO().setAnkToikBn("");
				
				acctForm.getSedA025VO().setKnjHyoDai("");
				
				acctForm.getSedA025VO().setKnjNaiYo("");
				
				saveToken(request);
				
				logService.updateLog("A025", "お問い合わせ窓口", "送信", request);
				
			}
			
			return mapping.findForward("success2");
			
		}
		
		return mapping.findForward("success");
		
	}
	
	
	/**
	 * 選択された問い合わせ区分より名称を判断
	 */
	private String ankToikBnHenkan (String ankToikBn){
		
		String ankToikBnHenkan = "";
		
		switch(Integer.parseInt(ankToikBn)){

			case 1:
				
				ankToikBnHenkan = "ご質問";
				
				break;
				
			case 2:
				
				ankToikBnHenkan = "ご意見";
				
				break;
				
			case 3:
				
				ankToikBnHenkan = "ご要望";
				
				break;
				
			case 4:
				
				ankToikBnHenkan = "営業的なご質問";
				
				break;
				
			case 5:
				
				ankToikBnHenkan = "住所/電話等のご変更届け";
				
				break;
				
		}
		
		return ankToikBnHenkan;
		
	}
	
	
	/**
	 * リクエストからメールのコンテンツを作成する
	 */
	private String createMailContents(A025VO sedA025VO){
		
        StringBuffer sb = new StringBuffer();
        
        sb.append("\r\nストアコード：");
        
        sb.append(sedA025VO.getAnkStrCd());
        
        sb.append("\r\nストア名称：");
        
        sb.append(sedA025VO.getKnjStrNamn());
        
        sb.append("\r\nユーザーＩＤ：");
        
        sb.append(sedA025VO.getAnkUserId());
        
        sb.append("\r\nユーザー名称：");
        
        sb.append(sedA025VO.getKnjUserNam());
        
        sb.append("\r\nメールアドレス：");
        
        sb.append(sedA025VO.getAnkEmail());
        
        sb.append("\r\n\r\n問合せ区分：");
        
        sb.append(sedA025VO.getAnkToiName());
        
        sb.append("\r\n表題：");
        
        sb.append(sedA025VO.getKnjHyoDai());
        
        sb.append("\r\n\r\n");
        
        sb.append(sedA025VO.getKnjNaiYo());
        
        return sb.toString();
        
    }

    /**
     * リクエストからメールの表題を作成する
     */
    private String createMailSubject(A025VO sedA025VO){
    	
        StringBuffer sb = new StringBuffer();
        
        sb.append("問合せ（");
        
        sb.append(sedA025VO.getKnjStrNamn());
        
        sb.append(")");
        
        return sb.toString();
        
    }

}
