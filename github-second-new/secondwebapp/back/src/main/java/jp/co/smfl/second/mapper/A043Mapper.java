package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.A043Dto;
import jp.co.smfl.second.dto.A044Dto;
import jp.co.smfl.second.dto.A044Dto01;

/**
 * 概要： A043Mapper.java (電子書面手続きログイン画面)
 * 作成者： wd802648
 * 作成日: 2026/12/23
 */
@Mapper
public interface A043Mapper {

	/**
	 * ダウンロード情報取得
	 * 
	 * @param downUuid
	 * @return
	 */
	public List<A043Dto> getDownloadInfo2(String downUuid);

	/**
	 * パスワードエラー回数と最終エラー日時をクリア
	 * 
	 * @param aplNo
	 * @param seqNo
	 * @return
	 */
	public int updateClearPwdError(String aplNo, String seqNo);

	/**
	 * パスワードのエラー情報を更新
	 * 
	 * @param aplNo
	 * @param seqNo
	 * @return
	 */
	public int updatePwdError(String aplNo, String seqNo);
	
	/**
	 * 申込情報を取得
	 * 
	 * @param aplNo
	 * @return
	 */
	public A044Dto getSupplierDocMousikomiInfo(String aplNo);
	
	/**
	 * サプライヤ連携書類を取得
	 * 
	 * @param aplNo
	 * @return
	 */
	public List<A044Dto01> getSupplierDocList(String aplNo);

}
