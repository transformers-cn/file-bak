package jp.co.smfl.second.controller;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.constant.SystemConstantMessage;
import jp.co.smfl.base.dto.LoginDto;
import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.base.util.CsvWriterUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A014Dto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.A014Service;
import jp.co.smfl.second.service.C003Service;

@RestController
@RequestMapping("/api")
public class DoNothingController {
	
	@Autowired
	private A014Service a014Service;
	
	@Autowired
	private C003Service c003Service;
	
	//
	@GetMapping("/pdfOutPut")
	public void download(@RequestParam(required = false) String fileDir, @RequestParam(required = false) String fileName, @RequestParam(required = false) String anksplhonhancd,  HttpServletResponse response) {
		if (!"".equals(StringUtil.nullToBlank(fileDir)) && !"".equals(StringUtil.nullToBlank(fileName))) {
			String srcFileFullName = fileDir + fileName;
		  	String type = StringUtil.nullToBlank(fileName);
		  	int i = 0;
		  	while (i != -1) {
		  		// 拡張子のマーク
				i = type.indexOf(".");
				/* ファイルの拡張子を取る　 */
				type = type.substring(i + 1);
			}
			// Excelのみ制限;
			if (!type.equals("xlsx") && !type.equals("xls")) {
				srcFileFullName = SystemConstantMessage.getPropertyString("SECOND_DOC") + fileName;
				File fileTmp = new File(srcFileFullName);
				File parentFile = new File(SystemConstantMessage.getPropertyString("SECOND_DOC"));
				if (!parentFile.equals(fileTmp.getParentFile())) {
					srcFileFullName = SystemConstantMessage.getPropertyString("SECOND_DOC"); // 無効ファイルに設定
				}
				CsvWriterUtil.outPDF(response, srcFileFullName);
			} else {
				// サプライヤ本社コード（検索用）
				String searchSplHonhanCd = anksplhonhancd;
				A014Dto a014Dto = new A014Dto();
				// サプライヤ本社コード（検索用）
				a014Dto.setSearchSplHonhanCd(searchSplHonhanCd);
				a014Service.createExcel(a014Dto);
				
				srcFileFullName = SystemConstantMessage.getPropertyString("ACCOUNTDOWNLOAD_FOLDER") + searchSplHonhanCd + ".xlsx";
				CsvWriterUtil.outExcel(response, srcFileFullName,fileName);
			}
		  }
		  
	}
	
	//
	@PostMapping("/isHonsyaFx")
	public Result<LoginResponseInfo> forward(@RequestBody(required = false) LoginResponseDto loginResponseDto,
			HttpServletRequest request, HttpServletResponse response) {
		//サプライヤ本社コード
		String anksplhonhancd = loginResponseDto.getUserAnksplhonhancd();
		if (c003Service.isHonsyaFx(anksplhonhancd)) {
			return Result.success(new LoginResponseInfo("A035", null, loginResponseDto));
		}
		return Result.success(new LoginResponseInfo("success", null, loginResponseDto));
	}
		
	
	
	
	
	  

}
