package jp.co.gesc.second.service.impl;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.dao.A014Dao;
import jp.co.gesc.second.service.A014Service;
import jp.co.gesc.second.valueobject.A014VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.xssf.usermodel.XSSFFormulaEvaluator;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
* Classification: GE Confidential
* File Name: A014ServiceImpl.java (担当者照会サービス実装)
*　　　　 
* Created: 2008/7/8
* Original Author: Sun Yao(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public class A014ServiceImpl extends BaseBusinessServiceImpl implements A014Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A014Dao a014dao;
	
	//担当者情報照会 
	public List getSerachList(A014VO a014vo) {
		
		return a014dao.getSerachList(a014vo);
	}
	public A014Dao getA014dao() {
		return a014dao;
	}
	public void setA014dao(A014Dao a014dao) {
		this.a014dao = a014dao;
	}
	//担当者情報照会 
	public List getSerachListA(A014VO a014vo) {
		
		return a014dao.getSerachListA(a014vo);
	}
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err) {
		
		addBusinessMessage(err);

	}
	
	/**
	 * セットメセッジ
	 */ 	
	public void setMessage(String messageID, String replaceValue[]) {
		addBusinessMessage(messageID, replaceValue);
	}
	
	// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 start
	@Override
	public void createExcel(String hontenCd) {
		logger.debug("S+アカウント一覧Excelの作成　Start");
		A014VO a014vo = new A014VO();
		//検索条件の設定
		a014vo.setHontenCd(hontenCd);
		//アカウントリストを取得
		List<A014VO> items = this.getSerachListA(a014vo);
		try {
			HttpServletRequest request = null;
			String dir = SystemConstantMessage.getPropertyString("ACCOUNTGRIDEXCEL_FOLDER");
			logger.debug("SECOND.xlsxのpath：" + dir);
			FileInputStream excelFileInputStream = new FileInputStream(dir + "SECOND.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook(excelFileInputStream);
			excelFileInputStream.close();
			if(!StringUtil.isBlank(items) && items.size()>0){
				XSSFFormulaEvaluator eval=new XSSFFormulaEvaluator(workbook); 
				XSSFSheet sheet = workbook.getSheetAt(0);
				int rowBaseIndex = 6;
				int columnBaseIndex = 5;
				for(int i=0; i<items.size(); i++){
					logger.debug("user id　＞＞　" + items.get(i).getAnkuserId());
					//アカウント名
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex).setCellValue(items.get(i).getKnjuserName());
					logger.debug("アカウント名　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex));
					//メールアドレス
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 1).setCellValue(items.get(i).getAnkEmail());
					logger.debug("メールアドレス　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 1));
					//審査申込
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 3).setCellValue(numToStr(items.get(i).getAnkCanUseWebmousikom()));
					logger.debug("審査申込　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 3));
					//申込照会
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 4).setCellValue(numToStr(items.get(i).getAnkCanUseMousikomisy()));
					logger.debug("申込照会　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 4));
					//契約照会
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 5).setCellValue(numToStr(items.get(i).getAnkCanUseShiharaisyo()));
					logger.debug("契約照会　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 5));
					//入金照会
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 6).setCellValue(numToStr(items.get(i).getAnkCanUsePaymentPlan()));
					logger.debug("入金照会　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 6));
					//子取扱店照会
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 7).setCellValue(numToStr(items.get(i).getAnkCanUseToriadukai()));
					logger.debug("子取扱店照会　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 7));
					//窓口担当者
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 8).setCellValue(numToStr(items.get(i).getAnkAdminFlg()));
					logger.debug("窓口担当者　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 8));
					//所属部署
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 9).setCellValue(items.get(i).getAnkUserDeptName());
					logger.debug("所属部署　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 9));
					//電話番号
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 10).setCellValue(items.get(i).getAnkUserTel());
					logger.debug("電話番号　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 10));
					//ストアコ－ド
					sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 11).setCellValue(items.get(i).getAnkuserId().substring(0, 6));
					logger.debug("ストアコ－ド　＞＞　" + sheet.getRow(i+rowBaseIndex).getCell(columnBaseIndex + 11));
				}
				//system日付
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
				String sysday = sdf.format(new Date());
				sheet.getRow(1).getCell(columnBaseIndex + 10).setCellValue(sysday);
				sheet.setForceFormulaRecalculation(true);
			}
			FileOutputStream excelFileOutPutStream = new FileOutputStream(dir + hontenCd + ".xlsx");
			workbook.write(excelFileOutPutStream);
			excelFileOutPutStream.flush();
			excelFileOutPutStream.close();
			logger.debug("S+アカウント一覧Excelの作成　End");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
	
	private String numToStr(String numFlg){
		String strFlg = "不要";
		if("1".equals(numFlg)){
			strFlg = "要";
		}
		return strFlg;
	}
	// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 end
}