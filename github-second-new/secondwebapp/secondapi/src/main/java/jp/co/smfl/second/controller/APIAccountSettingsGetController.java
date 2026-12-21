package jp.co.smfl.second.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.second.dto.APIResponseDto;
import jp.co.smfl.second.service.APIAccountService;

/**
 * 概要： APIAccountSettingsGetController.java (Broker経由のアカウント情報照会Controller)
 * メモ：　現行ソース（APIAccountSettingsGetAction.java）、新ソース（APIAccountSettingsGetController.java）
 * 作成者： wd802648
 * 作成日: 2026/11/24
 */
@RestController
@RequestMapping("/api")
public class APIAccountSettingsGetController extends APIController {

	@Autowired
	private APIAccountService apiAccountService;

	/**
	 * アカウント情報照会
	 * 
	 * @param request リクエスト
	 * @param response レスポンス
	 * @throws Exception 異常
	 */
	@PutMapping("/accounts/settings/get")
	public void apiAccountSettingsGet(HttpServletRequest request, HttpServletResponse response) throws Exception {
		handle(request, response);
    }

	@Override
	protected Object process(HttpServletRequest request, HttpServletResponse response) {
        String userid = request.getParameter("userId");
        String ip = request.getParameter("ip");
        
        APIResponseDto apiRs = null;
		try {
			apiRs = apiAccountService.getAccountSettings(userid, ip);
		} catch (Exception e) {
			e.printStackTrace();
		}
      
		return apiRs;
	}
}
