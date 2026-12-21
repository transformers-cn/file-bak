package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.A002Dto;

@Mapper
public interface C003Mapper {

	/**
	 * ストアの情報を取得する
	 */
	public List<A002Dto> getSerachListStore(A002Dto sedA002VO);
	
	/**
	 * ストアの情報を取得する
	 */
	public A002Dto getSerachStoreVO(A002Dto sedA002VO);

	/**
	 * 管轄中ストア数を取得する。
	 */
	public String getCountKankatuStore(A002Dto sedA002VO);
	
	/**
	 * 管轄中ストアのリストを取得する
	 */
	public List<A002Dto> getSerachListFromUn1m062(A002Dto sedA002VO);

	/**
	 * 参照範囲区分がGROUPの場合、画面表示情報取得
	 * @param sedA002VO
	 * @return
	 */
	public List<A002Dto> selDispInfoByGroup(A002Dto sedA002VO);
	/**
	 * FX本社を判断
	 * @param anksplhonhancd
	 * @return
	 */
	public Integer isHonsyaFx(String anksplhonhancd);
	/**
	 * モバイル環境でグループ集計のCSVダウンロード可否を判断
	 * @param ankAccountId
	 * @return
	 */
	public boolean isCsvValidOnMobileByGroup(String ankAccountId);

}
