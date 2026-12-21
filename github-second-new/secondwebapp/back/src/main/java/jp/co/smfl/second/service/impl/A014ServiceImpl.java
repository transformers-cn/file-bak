package jp.co.smfl.second.service.impl;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.SystemConstantMessage;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A014Dto;
import jp.co.smfl.second.mapper.A014Mapper;
import jp.co.smfl.second.service.A014Service;

@Service
public class A014ServiceImpl implements A014Service {
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	@Autowired
	A014Mapper a014Mapper;

	// 担当者情報照会
	public List<A014Dto> getSerachListA(A014Dto a014Dto) {
		return a014Mapper.getSerachListA(a014Dto);
	}

	public void createExcel(A014Dto a014Dto) {
		logger.debug("S+アカウント一覧Excelの作成　Start");
		// アカウントリストを取得
		List<A014Dto> accountList = this.getSerachListA(a014Dto);
		String dir = SystemConstantMessage.getPropertyString("ACCOUNTGRIDEXCEL_FOLDER");
		String outDir = SystemConstantMessage.getPropertyString("ACCOUNTDOWNLOAD_FOLDER");
		logger.debug("SECOND.xlsxのpath：" + dir);

		try (FileInputStream excelFileInputStream = new FileInputStream(dir + "SECOND.xlsx");
				XSSFWorkbook workbook = new XSSFWorkbook(excelFileInputStream);) {
			if (!StringUtil.isBlank(accountList) && accountList.size() > 0) {
				XSSFSheet sheet = workbook.getSheetAt(0);
				int rowBaseIndex = 6;
				int columnBaseIndex = 5;
				for (int i = 0; i < accountList.size(); i++) {
					int columnIndex = 0;
					// アカウントＩＤ
					logger.debug("アカウントＩＤ　＞＞　" + accountList.get(i).getAnkAccountId());

					// アカウント名
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex)
							.setCellValue(accountList.get(i).getKnjuserName());
					logger.debug("アカウント名　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex));
					columnIndex++;

					// メールアドレス
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(accountList.get(i).getAnkEmail());
					logger.debug("メールアドレス　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 「三井住友ファイナンス＆リース株式会社欄 ST№」は出力対象外
					columnIndex++;

					// 審査申込
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkCanUseWebmousikom()));
					logger.debug("審査申込　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 申込照会
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkCanUseMousikomisy()));
					logger.debug("申込照会　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 申込情報CSVダウンロード
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkCandlCsvMousikomisy()));
					logger.debug("申込情報CSVダウンロード　＞＞　"
							+ sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 契約照会
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkCanUseShiharaisyo()));
					logger.debug("契約照会　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 契約情報CSVダウンロード
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkCandlCsvShiharaisyo()));
					logger.debug("契約情報CSVダウンロード　＞＞　"
							+ sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 入金照会
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkCanUsePaymentPlan()));
					logger.debug("入金照会　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 入金情報CSVダウンロード
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkCandlCsvPaymentPlan()));
					logger.debug("入金情報CSVダウンロード　＞＞　"
							+ sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 管轄子店管理
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkCanUseToriadukai()));
					logger.debug("子取扱店照会　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 電子注文承認
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkDigitalOrderFlg()));
					logger.debug("電子注文承認　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 窓口担当者
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkAdminFlg()));
					logger.debug("窓口担当者　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// アカウント管理者
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr(accountList.get(i).getAnkAccountManager()));
					logger.debug(
							"アカウント管理者　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 参照範囲区分
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(numToStr2(accountList.get(i).getAnkRange()));
					logger.debug("参照範囲区分　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 所属部署
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(accountList.get(i).getAnkUserDeptName());
					logger.debug("所属部署　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 電話番号
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(accountList.get(i).getAnkUserTel());
					logger.debug("電話番号　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// 携帯電話番号
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(accountList.get(i).getAnkUserKtTel());
					logger.debug("携帯電話番号　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// サプライヤ本社コード入力
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(accountList.get(i).getAnkSplHonhanCd());
					logger.debug(
							"サプライヤ本社コード入力　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// サプライヤ営業所コード入力
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(accountList.get(i).getAnkSplBuegyCd());
					logger.debug("サプライヤ営業所コード入力　＞＞　"
							+ sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
					columnIndex++;

					// ストアコード入力
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex)
							.setCellValue(accountList.get(i).getAnkStrcd());
					logger.debug(
							"ストアコード入力　＞＞　" + sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + columnIndex));
				}
				for (int i = accountList.size(); i < 4000; i++) {
					// 「管轄子店管理」
//					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + 10).setCellType(CellType.FORMULA);
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + 10)
							.setCellFormula("IF(F" + String.valueOf(i + rowBaseIndex + 1) + "<>\"\",\"不要\",\"\")");

					// 「参照範囲区分」
//					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + 14).setCellType(CellType.FORMULA);
					sheet.getRow(i + rowBaseIndex).getCell(columnBaseIndex + 14).setCellFormula(
							"IF(F" + String.valueOf(i + rowBaseIndex + 1) + "<>\"\",\"02：営業所範囲内全て\",\"\")");
				}
				// system日付
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
				String sysday = sdf.format(new Date());
				sheet.getRow(1).getCell(columnBaseIndex + 10).setCellValue(sysday);
				sheet.setForceFormulaRecalculation(true);
			}

			FileOutputStream excelFileOutPutStream = new FileOutputStream(
					outDir + a014Dto.getSearchSplHonhanCd() + ".xlsx");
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

	private String numToStr(String numFlg) {

		String strFlg = "不要";
		if ("1".equals(numFlg)) {
			strFlg = "要";
		}

		return strFlg;
	}

	private String numToStr2(String param) {
		String strFlg = "02：営業所範囲内全て";
		if ("00".equals(param)) {
			strFlg = "00：グループ内全て";
		} else if ("01".equals(param)) {
			strFlg = "01：本社範囲内全て";
		}
		return strFlg;
	}

}
