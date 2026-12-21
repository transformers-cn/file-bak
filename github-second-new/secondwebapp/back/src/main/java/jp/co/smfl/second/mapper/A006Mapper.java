package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import jp.co.smfl.second.dto.A006Dto;
import jp.co.smfl.second.dto.A006SumDto;

/**
 * 概要： A006Mapper.java (契約内容照会Mapperインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
@Mapper
public interface A006Mapper {
	
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a006Dto
	 * @return List
	 */
	List<A006SumDto> getSerachListShiten(A006Dto a006Dto);
	List<A006SumDto> getSerachListA006(A006Dto a006Dto);
//	List<A006SumDto> getSerachList(A006Dto a006Dto);
	
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param sed001vo01
	 * @return List
	 */	
	List<A006Dto> getSearchShiten (A006Dto a006Dto);
	
	/**
	 * 解約したい契約を取得する
	 * 
	 * @param a006VO
	 * @return List
	 */
	List<A006SumDto> getKaiyaku(A006Dto a006Dto);
	
	/**
	 * 電子注文区分を取得する
	 * 
	 * @param サプライヤコード
	 * @return String
	 */
	String getOrderFileFlag(@Param("ankSplHonHanCd") String honhanCd, @Param("ankSplBuegyCd") String buegyCd);
	
	/** 
     * SECOND通用マスタにセコム電子注文可のサプライヤコードを取得する
     *        
     *  @return セコム電子注文可のサプライヤコード
     */ 
	List<String> getSecomOrderSplCode(String infoType);

	/** 
     * 電子ダウンロードコードを取得する
     *        
     *  @return 電子ダウンロードコード
     */ 	
	String getDigitalorderfileId(String aplNo);

	/**
	 * 13桁サプライヤCD（複数可能）で、DBに電子注文利用可否を判断
	 * @param searchSplCd
	 * @return
	 */
	String getDigitalOrderfileFlagIsON(@Param("searchSplCdList") List<String> searchSplCdList);
	
	String getKeiyakuCount(A006Dto a006Dto);

	/**
	 * 本社範囲内、電子注文利用可否を取得
	 * 
	 * @param ankSplHonhanCd 本社コード
	 * @return
	 */
	int getDigitalOrderfileFlag_Honsya(@Param("ankSplHonhanCd") String ankSplHonhanCd);

	/**
	 * 保守料ある契約データの件数を取得
	 * 
	 * @param ankSplHonhanCd
	 * @param ankSplbuegyCd
	 * @param ankRange
	 * @return
	 */
	int getCnt_mf(@Param("ankSplHonhanCd") String ankSplHonhanCd, @Param("ankSplbuegyCd") String ankSplbuegyCd, @Param("ankRange") String ankRange);

	/**
	 * 手数料ある契約データの件数を取得
	 * 
	 * @param ankSplHonhanCd
	 * @param ankSplbuegyCd
	 * @param ankRange
	 * @return
	 */
	int getCnt_hdl(@Param("ankSplHonhanCd") String ankSplHonhanCd, @Param("ankSplbuegyCd") String ankSplbuegyCd, @Param("ankRange") String ankRange);

	/**
	 * 他請求ある契約データの件数を取得
	 * 
	 * @param ankSplHonhanCd
	 * @param ankSplbuegyCd
	 * @param ankRange
	 * @return
	 */
	int getCnt_cxl(@Param("ankSplHonhanCd") String ankSplHonhanCd, @Param("ankSplbuegyCd") String ankSplbuegyCd, @Param("ankRange") String ankRange);
	
}