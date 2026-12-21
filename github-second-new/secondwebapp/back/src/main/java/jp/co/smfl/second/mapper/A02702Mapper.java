package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.second.dto.A027RequestDto02;
import jp.co.smfl.second.dto.A027ResponseDto02;

/**
 * 概要： A02702Mapper.java (郵便番号・住所検索画面)
 * 作成者： wd802648
 * 作成日: 2026/11/06
 */
@Mapper
public interface A02702Mapper {

	/**
	 * 住所情報取得SQL
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	List<A027ResponseDto02> getAddrList(A027RequestDto02 inDto);

	/**
	 * 都道府県情報取得SQL
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	List<CTSDto> getKnjSkkanjiList01();
	
	/**
	 * 市区町村報取得SQL
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	List<CTSDto> getKnjSkkanjiList02(A027RequestDto02 inDto);
	
	/**
	 * 大字通称情報取得SQL
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	List<CTSDto> getKnjSkkanjiList03(A027RequestDto02 inDto);
	
	/**
	 * 字丁目情報取得SQL
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	List<CTSDto> getKnjSkkanjiList04(A027RequestDto02 inDto);
	
	/**
	 * 住所コードリスト取得SQL
	 * （共通用）
	 * @param inDto 入力パラメータ
	 * @return　出力結果
	 */
	A027ResponseDto02 getAddressCdByZipnoAndAddressNm(A027RequestDto02 inDto);
	
	/**
	 * 郵便により、住所コードを取得
	 * （共通用）
	 * @param zipcd 郵便
	 * @return 出力結果
	 */
	public List<A027ResponseDto02> getJyusyoListByZip(String zipcd);
	
	/**
	 * 郵便番号により、都道府県＆市区町村リストを取得する
	 * @param a027Dto02	（郵便番号）
	 * @return	都道府県＆市区町村リスト
	 */
	public List<A027ResponseDto02> getTodoSikuListByZip(A027RequestDto02 a027Dto02);
	
	
	/**
	 * 郵便番号、都道府県コードと市区町村コードにより、大字通称リストを取得する
	 * @param a027Dto02	（郵便番号、都道府県コード、市区町村コード）
	 * @return	大字通称リスト
	 */
	public List<A027ResponseDto02> getAzatuusyoList(A027RequestDto02 a027Dto02);

	
	/**
	 * 郵便番号、都道府県コード、市区町村コード、大字通称コードにより、字丁目リストを取得する
	 * @param a027Dto02	（郵便番号、都道府県コード、市区町村コード、大字通称コード）
	 * @return	字丁目リスト
	 */
	public List<A027ResponseDto02> getAzacyomeList(A027RequestDto02 a027Dto02);
}
