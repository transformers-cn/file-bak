package jp.co.smfl.second.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.co.smfl.second.dto.A027RequestDto02;
import jp.co.smfl.second.dto.A027ResponseDto02;
import jp.co.smfl.second.service.A02702Service;

/**
 * 概要： A02702Controller.java (郵便番号・住所検索画面Controller)
 * 作成者： wd802648
 * 作成日: 2026/11/06
 */
@RestController
@RequestMapping("/api/a02702")
public class A02702Controller {
	
	@Autowired
	private A02702Service service;
	
	/**
	 * 住所情報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	@GetMapping("/searchAddress02")
	public List<A027ResponseDto02> forward(A027RequestDto02 inDto) {
		return service.searchAddress02(inDto);
	}
	
	/**
	 * 都道府県情報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	@GetMapping("/getKnjskk")
	public List<A027ResponseDto02> getKnjSkkanjiList01() {
		return service.getKnjSkkanjiList01();
	}
	
	/**
	 * 市区町村報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	@GetMapping("/selectKnjskk")
	public List<A027ResponseDto02> getKnjSkkanjiList02(A027RequestDto02 inDto) {
		return service.getKnjSkkanjiList02(inDto);
	}
	
	/**
	 * 大字通称情報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	@GetMapping("/getKazatuusyo")
	public List<A027ResponseDto02> getKnjSkkanjiList03(A027RequestDto02 inDto) {
		return service.getKnjSkkanjiList03(inDto);
	}
	
	/**
	 * 字丁目情報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	@GetMapping("/getKazacyome")
	public List<A027ResponseDto02> getKnjSkkanjiList04(A027RequestDto02 inDto) {
		return service.getKnjSkkanjiList04(inDto);
	}
}
