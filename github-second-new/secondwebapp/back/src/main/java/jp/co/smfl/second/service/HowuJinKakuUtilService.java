package jp.co.smfl.second.service;

import java.util.List;

import jp.co.smfl.second.dto.A027Dto01;

/**
 * 概要： HowuJinKakuUtilService.java (法人格チェック用)
 * 作成者： wd807033
 * 作成日: 2026/09/22
 * 変更履歴： 
 *   2026/09/22 wd807033 新規作成
 * 
 */
public interface HowuJinKakuUtilService {

	/**
	 * 法人呼称を探します
	 * 
	 */
	public List<A027Dto01> getKnjCodeName();

	/**
	 * 法人格（カナ）を探します
	 * 
	 */
	public List<A027Dto01> getKanaNameA027();

}
