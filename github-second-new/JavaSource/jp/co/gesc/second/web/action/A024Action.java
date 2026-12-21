package jp.co.gesc.second.web.action;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A024Service;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.second.valueobject.A024VO;
import jp.co.gesc.base.valueobject.LogCommandVO;
import jp.co.gesc.second.web.form.A024Form;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

/**
* Classification: GE Confidential
* File Name: A024Action.java (メールアドレス変更アクション)
*　　　　 
* Created: 2008/7/18
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/18		Sun Yao		新規作成
**/
public class A024Action extends BaseAction {
	public String userID;
	
	//ユーザー権限変数
	public String specialUserPar;
	public String mailAdd;
	public String mailExtra;

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A024Form acctForm = (A024Form) form;
		A024VO a024vo = new A024VO();	
		A024Service a024Service = (A024Service)getService("A024_SERVICE", request);
				
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		//担当者照会のリスト
		List tanTouSyaitems = new ArrayList();
		
		//ユーザー権限を取得
		specialUserPar = (String)request.getSession().getAttribute("isUser");

		a024vo.setUserId((String)request.getSession().getAttribute("userId"));
		
		//担当者情報の照会を行なう
		tanTouSyaitems = a024Service.getSerachList(a024vo);
		
		//検索条件と一致なデータがある場合
		if ((tanTouSyaitems == null) || (tanTouSyaitems.size() == 0)) {
			tanTouSyaitems = new ArrayList();
			
		} else {
			
			a024vo.setMailAdd(((A024VO)tanTouSyaitems.get(0)).getMailAdd());
			a024vo.setMailAddR(((A024VO)tanTouSyaitems.get(0)).getMailAddR());
			a024vo.setMailExtra(((A024VO)tanTouSyaitems.get(0)).getMailExtra());
			a024vo.setMailExtraR(((A024VO)tanTouSyaitems.get(0)).getMailExtraR());
		}

		mailAdd = a024vo.getMailAdd()!=null?a024vo.getMailAdd().trim():"";
		mailExtra = a024vo.getMailExtra()!=null?a024vo.getMailExtra().trim():"";
		
		//メールアドレス変更処理
		if("UPD".equals(acctForm.getMode())){
			a024vo = acctForm.getA024vo();
			a024vo.setUserId((String)request.getSession().getAttribute("userId"));
			
			a024Service.update(a024vo);
			if(mailExtra.equals(a024vo.getMailExtra()) && !mailAdd.equals(a024vo.getMailAdd())){
				a024Service.setMessage(MessageConstant.MSG017);
			} else if(mailAdd.equals(a024vo.getMailAdd()) && !mailExtra.equals(a024vo.getMailExtra())){
				a024Service.setMessage(MessageConstant.MSG018);
			} else if(!mailAdd.equals(a024vo.getMailAdd()) && !mailExtra.equals(a024vo.getMailExtra())){
				a024Service.setMessage(MessageConstant.MSG019);
			}
			
			saveToken(request); 
			acctForm.setA024vo(a024vo);
			//ログを登録
			logService.updateLog("A024", "メールアドレス変更", "変更", request);
			return mapping.findForward("success");
		}
		saveToken(request);
		acctForm.setA024vo(a024vo);
		request.setAttribute("specialUserPar", specialUserPar);
		return mapping.findForward("success");
	}
}