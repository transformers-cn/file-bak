package jp.co.gesc.second.web.action;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


/**
*
* File Name: DisplayPhotoAction.java (写真表示用)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/
public class DisplayPhotoAction extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		// 入力ストリーム
		BufferedInputStream in = null;
		// 写真名
		String photoName = request.getParameter("PhotoName");
		SystemConstantPropertyUtil scpu = SystemConstantPropertyUtil.getInstance();
		try {
			// 写真名が存在します
			if(StringUtil.isNotEmpty(photoName)){
				// 写真のファイルを作成する
				String temPathFile = scpu.getPropertyString(SystemConstant.PHOTO_FOLDER) + photoName;
				// 入力ストリーム
				in = new BufferedInputStream(new FileInputStream(temPathFile));
				// 出力ストリーム
				BufferedOutputStream out = new BufferedOutputStream(response.getOutputStream());
				int b = -1;
				while ((b = in.read()) != -1) {
					out.write(b);
				}
				out.flush();
			}
		} finally {
			if (in != null) {
				in.close();
				in = null;
			}
		}
		return null;
	}
}
