package jp.co.gesc.second.web.api;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.second.web.form.FileActionForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;

public class AccountDownloadAPIAction extends APIBaseAction {
	public final static Properties PROPERTIES = new Properties();

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		ActionForward forward = null;
		FileActionForm fileActionForm = (FileActionForm) form;

		// FormFileファイル保存タイプを指定する
		FormFile file = fileActionForm.getFile();

		String dir = SystemConstantMessage.getPropertyString("ACCOUNTGRIDEXCEL_FOLDER");
		//サーバー上の場合： String filepath = servlet.getServletContext().getRealPath("/" + path);
		
		int i = 0;
		String type = file.getFileName();
		while (i != -1) {
			// 拡張子のマーク
			i = type.indexOf(".");
			/* ファイルの拡張子を取る　 */
			type = type.substring(i + 1);
		}
		// Excelのみ制限;
		if (!type.equals("xlsx") && !type.equals("xls")) {
			// 以上じゃない場合、エラーページへ
			forward = mapping.findForward("error");
		} else {
			String fname = file.getFileName();
			// アップロードファイルのObjを作る
			InputStream streamIn = file.getInputStream();
			// int ok=streamIn.available();
			int ok = file.getFileSize();
			String strFee = null;
			// アップロード処理単位はMB，次の単位はkb,更に次はbyte;
			if (ok >= 1024 * 1024) {
				float ok1 = (((float) ok) / 1024f / 1024f);
				DecimalFormat myformat1 = new DecimalFormat("0.00");
				strFee = myformat1.format(ok1) + "M";
				System.out.println(strFee + "M");
			} else if (ok > 1024 && ok <= 1024 * 1024) {
				double ok2 = ((double) ok) / 1024;
				DecimalFormat myformat2 = new DecimalFormat("0.00");
				strFee = myformat2.format(ok2) + "kb";
				System.out.println(strFee + "kb");
			} else if (ok < 1024) {
				System.out.println("ok < 1024");
				strFee = String.valueOf(ok) + "byte";
				System.out.println(strFee);

			}
			logger.info(streamIn.available() + "ファイルサイズbyte");

			// アップロードファイルのクラス
			// アップロード場所を指定
			File uploadFile = new File(dir);
			// Dirを存在するかを判断、ないなら作成する
			if (!uploadFile.exists() || uploadFile == null) {
				uploadFile.mkdirs();
			}

			// アップロードDir+ファイル名
			String path = uploadFile.getPath() + "/" +fname;
			logger.info(path);
			// OutputStreamはターゲットのバイナリ抽象クラスに書込，書込先はpath，FileOutputStreamで書く
			OutputStream streamOut = new FileOutputStream(path);
			int bytesRead = 0;
			byte[] buffer = new byte[8192];

			// バイナリアレーの一部を書き込んで、最大値は8192、読まれたバイナリをbuffer[0]からbuffer[0+8190-1]までの部分に書込
			// streamIn.readメソッドのリータン値は実際読むバイナリ数。最後まで行くと、-1でリータン。bytesReadリータン0なら、何も読んでない事。
			while ((bytesRead = streamIn.read(buffer, 0, 8192)) != -1) {
				// bufferの一部に書き込む、buf[0]で始めて、ドンドンbytesReadに書く。
				streamOut.write(buffer, 0, bytesRead);
			}
			// ストリームをクローズ
			streamOut.close();
			streamIn.close();
			file.destroy();
			String paths = path;
			logger.info(paths);
//			forward = mapping.findForward("upLoadFileResult");

		}
		return null;
	}
	
	//ファイルダウンロード
    public ActionForward downFile(ActionMapping mapping, ActionForm form,
                                  HttpServletRequest request,
                                  HttpServletResponse response) throws
            Exception {
        String path = request.getParameter("path");
        BufferedInputStream bis = null;
        BufferedOutputStream bos = null;
        OutputStream fos = null;
        InputStream fis = null;
        
        //サーバー上の場合： String filepath = servlet.getServletContext().getRealPath("/" + path);
        String filepath=path;
        System.out.println("ダウンロードファイルPath: "+filepath);
        File uploadFile = new File(filepath);
        fis = new FileInputStream(uploadFile);
        bis = new BufferedInputStream(fis);
        fos = response.getOutputStream();
        bos = new BufferedOutputStream(fos);
        //ファイルダウンロード表示の最も重要なコード
        response.setHeader("Content-disposition",
                           "attachment;filename=" +
                           URLEncoder.encode(path, "utf-8"));
        int bytesRead = 0;
        //ストリームの操作
        byte[] buffer = new byte[8192];
        while ((bytesRead = bis.read(buffer, 0, 8192)) != -1) {
            bos.write(buffer, 0, bytesRead);
        }
        bos.flush();
        fis.close();
        bis.close();
        fos.close();
        bos.close();
        return null;
    }
}
