package jp.co.smfl.second.service;

import java.util.List;

import jp.co.smfl.second.dto.A027Dto01;
import jp.co.smfl.second.dto.A027RequestDto02;
import jp.co.smfl.second.dto.A027ResponseDto02;

/**
 * 概要： A02702Service.java (郵便番号・住所検索画面インタフェース)
 * 作成者： wd802648
 * 作成日: 2026/11/06
 */
public interface A02702Service {
	
	/**
	 * 住所情報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	public List<A027ResponseDto02> searchAddress02(A027RequestDto02 inDto);

	/**
	 * 都道府県情報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	public List<A027ResponseDto02> getKnjSkkanjiList01();
	
	/**
	 * 市区町村報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	public List<A027ResponseDto02> getKnjSkkanjiList02(A027RequestDto02 inDto);
	
	/**
	 * 大字通称情報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	public List<A027ResponseDto02> getKnjSkkanjiList03(A027RequestDto02 inDto);
	
	/**
	 * 字丁目情報取得処理
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	public List<A027ResponseDto02> getKnjSkkanjiList04(A027RequestDto02 inDto);
	
	/**
	 * 郵便番号によって住所を探します
	 * （共通用）
	 * @param a027Dto01 入力パラメータ
	 * @return　出力結果
	 */
	public List<A027ResponseDto02> getAddrList(A027Dto01 a027Dto01);
	
	/**
	 * 処理を初期化します
	 * （共通用）
	 * @param dto 入力パラメータ
	 * @return　出力結果
	 */
	public A027Dto01 init(A027Dto01 dto);
	
	/**
	 * 都道府県によって市区町村リストを取得する 
	 * （共通用）
	 * @param a027Dto01 入力パラメータ
	 * @return　出力結果
	 */
	public A027Dto01 getKnjskkList(A027Dto01 a027Dto01); 
	
	/**
	 * 都道府県、市区町村によって大字通称リストを取得する 
	 * （共通用）
	 * @param a027Dto01 入力パラメータ
	 * @return　出力結果
	 */
	public A027Dto01 getKazatuusyoList(A027Dto01 a027Dto01);
	
	/**
	 * 都道府県、市区町村、大字通称によって字丁目リストを取得する
	 * （共通用）
	 * @param a027Dto01 入力パラメータ
	 * @return　出力結果
	 */
	public A027Dto01 getKazacyomeList(A027Dto01 a027Dto01);
	
	/**
	 * 住所情報設定
	 * @param a027Dto02 入力パラメータ
	 * @return　出力結果
	 */
	public A027ResponseDto02 getAddressCode(A027RequestDto02 a027Dto02);
}
