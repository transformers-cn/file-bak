package jp.co.smfl.second.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.second.dto.A043RequestDto;
import jp.co.smfl.second.dto.A043ResponseDto;

/**
 * 概要： A043Service.java (電子書面手続きログイン画面インタフェース)
 * 作成者： wd802648
 * 作成日: 2026/12/23
 */
public interface A043Service {

	public A043ResponseDto init(HttpServletRequest request) throws Exception;
	
	public A043ResponseDto login(A043RequestDto inDto, HttpServletResponse response) throws Exception;
}
