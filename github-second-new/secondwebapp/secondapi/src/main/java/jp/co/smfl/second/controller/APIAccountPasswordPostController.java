package jp.co.smfl.second.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.second.dto.APIResponseDto;
import jp.co.smfl.second.service.APIAccountService;

/**
 * 概要： APIAccountPasswordPostController.java (Broker経由のパスワード忘れたController)
 * メモ：　現行ソース（APIAccountPasswordPostAction.java）、新ソース（APIAccountPasswordPostController.java）
 * 作成者： wd802648
 * 作成日: 2026/11/20
 */
@RestController
@RequestMapping("/api")
public class APIAccountPasswordPostController extends APIController {

	@Autowired
	private APIAccountService apiAccountService;
	
	/**
	 * パスワード忘れた
	 * 
	 * @param request リクエスト
	 * @param response レスポンス
	 * @throws Exception 異常
	 */
	@PostMapping("/accounts/password/post")
	public void apiAccountPasswordPost(HttpServletRequest request, HttpServletResponse response) throws Exception {
		handle(request, response);
	}
	
	@Override
	protected Object process(HttpServletRequest request, HttpServletResponse response) {
		
		// 送信宛
		String mailTo = request.getParameter("mailTo");
      
		APIResponseDto apiRs = null;
		try {
			apiRs = apiAccountService.postAccountPassword(mailTo, request.getServletContext());
		} catch (Exception e) {
			e.printStackTrace();
		}
      
		return apiRs;
	}
}
