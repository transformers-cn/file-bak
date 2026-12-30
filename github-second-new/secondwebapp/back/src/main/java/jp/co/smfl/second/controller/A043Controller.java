package jp.co.smfl.second.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.second.dto.A043RequestDto;
import jp.co.smfl.second.dto.A043ResponseDto;
import jp.co.smfl.second.service.A043Service;

/**
 * 概要： A043Controller.java (電子書面手続きログイン画面Controller)
 * 作成者： wd802648
 * 作成日: 2026/12/23
 */
@RestController
@RequestMapping("/api/a043")
public class A043Controller {

	@Autowired
	private A043Service service;
	
	@GetMapping("/init")
	public A043ResponseDto init(HttpServletRequest request) throws Exception {
		return service.init(request);
	}

	@PostMapping("/login")
	public A043ResponseDto login(@RequestBody A043RequestDto inDto, HttpServletResponse response) throws Exception {
		return service.login(inDto, response);
	}
}
