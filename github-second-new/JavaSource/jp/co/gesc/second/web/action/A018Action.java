package jp.co.gesc.second.web.action;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.service.A018Service;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.A018VO;
import jp.co.gesc.second.web.form.A018Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

/**
* Classification: GE Confidential
* File Name: A018Action.java (SECOND PLUSユーザ アカウント削除アクション)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/02/13		  ShanYi		新規作成
**/
public class A018Action extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A018Form acctForm = (A018Form) form;
		A018VO a018vo = acctForm.getA018vo();
		
		//メニューからの処理モード
		if ("SELINI".equals(acctForm.getMode())) {
			a018vo.setKnjuserName("");
			a018vo.setAnkEmail("");
			acctForm.setPageList(null);
		} else if ("SEL".equals(acctForm.getMode())) {
			A018Service a018Service = (A018Service)getService("A018_SERVICE", request);
			//ストアコードを取得
			String storeCD = (String)request.getSession().getAttribute("StoreCode");
			//検索条件の設定
			a018vo.setStoreCd(storeCD);
			List<A018VO> accountitems = new ArrayList();
			//アカウント検索
			accountitems = a018Service.getAccountByEmailOrNameList(a018vo);
			//検索条件と一致なデータがある場合
			if(StringUtil.isBlank(accountitems) || accountitems.size() == 0){
				accountitems = new ArrayList();
				acctForm.setPageList(null);
				request.setAttribute("errMsgFlg", "1");
				return mapping.findForward("A018");
			}
			
			// プロパーティファイルからパスワードの最大失敗入力回数を取得
			String maxPwdFailedCnt =  SystemConstantMessage.getPropertyString(SystemConstant.MAX_PWD_FAILED_CNT);
			
			// システム日付を取得
			String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format( new java.util.Date());
			Hiduke todayHiduke = new Hiduke(simpleDateFormat);
			for (A018VO item : accountitems) {
				item.setPwdLockedFlg("0");
				// 最大失敗入力回数はヌル、ゼロ以外の場合、チェックを行う
				if(!StringUtil.isBlank(maxPwdFailedCnt) && !"0".equals(maxPwdFailedCnt)){
					//パスワード入力失敗回数 >= 最大失敗回数　⇒　パスワードロック
					if(Integer.parseInt(item.getAnkPwdFailedCnt()) >= Integer.parseInt(maxPwdFailedCnt)){
						item.setPwdLockedFlg("1");
						continue;
					}
				}
				
				Hiduke pwdSetDate = new Hiduke(item.getAnkPwdSetDate());
				if("0".equals(item.getAnkUserPwdInitFlg())){
					// 初期化後パスワード有効期間 (TERM_SYOKI_PWD=180日)
					pwdSetDate.addDay(Integer.parseInt(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.TERM_SYOKI_PWD)));
					pwdSetDate.addDay(-1);
					// 当日日付がパスワード有効期間の判定
					// 有効期間外、パスワードロック
					if (todayHiduke.isAfter(pwdSetDate)) {
						item.setPwdLockedFlg("1");
						continue;
					}
				} else {
					// 通常時パスワード有効期間 (TERM_TUJYO_PWD=六ヶ月)
					pwdSetDate.addMonth(Integer.parseInt(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.TERM_TUJYO_PWD)));
					// 有効期間外、パスワードロック
					if (todayHiduke.isAfter(pwdSetDate)) {
						item.setPwdLockedFlg("1");
						continue;
					}
				}
			}
			
			PagedListHolder itemList = new PagedListHolder(accountitems);
			// 画面一覧対象の設定
			acctForm.setPageList(itemList);
			acctForm.setPageSize("10");
			acctForm.setMinPageNum("1");
			acctForm.setPageCountNum("1");
			if(accountitems.size()%2==0){
				acctForm.setMaxPageCount(String.valueOf(accountitems.size()/2));
			}else{
				acctForm.setMaxPageCount(String.valueOf(accountitems.size()/2+1));
			}
			if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
				acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
			} else {
				acctForm.setMaxPageNum("6");
			}
			//アカウント削除後、画面「アカウント情報管理」へ遷移する、「Second PLUSユーザーＩＤ ＋ "を削除しました。"」のメッセジー出した。
			if(!StringUtil.isBlank(request.getAttribute("deletedMsg"))){
				request.setAttribute("deletedMsg", request.getAttribute("deletedMsg").toString());
			}
		} else if ("logicDel".equals(acctForm.getMode())) {
			A016Service a016Service = (A016Service)getService("A016_SERVICE", request);
			//アカウントの論理削除
			A016VO a016vo = new A016VO();
			a016vo.setAnkuserId(acctForm.getUserId());
			a016Service.delete(a016vo);
			//画面「アカウント情報管理」へ遷移する、「Second PLUSユーザーＩＤ ＋ "を削除しました。"」のメッセジー出した。
			request.setAttribute("deletedMsg", acctForm.getUserEmail() + "を削除しました。");
			return mapping.findForward("SEL");
		} else if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
			acctForm.setPageCountNum(request.getParameter("pageCountNum"));
		}
		return mapping.findForward("A018");
	}
}