package jp.co.smfl.second.service.impl;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.second.dto.A027Dto01;
import jp.co.smfl.second.mapper.HowuJinKakuUtilMapper;
import jp.co.smfl.second.service.HowuJinKakuUtilService;

/**
 * 概要： HowuJinKakuUtilServiceImpl.java (法人格チェック用)
 * 作成者： wd807033
 * 作成日: 2026/09/22
 * 変更履歴： 
 *   2026/09/22 wd807033 新規作成
 * 
 */
@Service
public class HowuJinKakuUtilServiceImpl extends BaseBusinessServiceImpl implements HowuJinKakuUtilService {

	/* ログクラスインスタンス */
	private static final Logger logger = LogManager.getLogger(HowuJinKakuUtilServiceImpl.class);

	@Autowired
	HowuJinKakuUtilMapper a027Mapper;

	/**
	 * 法人格名称を取得する
	 */
	public List<A027Dto01> getKnjCodeName() {
		List<A027Dto01> knjList = a027Mapper.getKnjCodeName();
		return knjList;
	}

	/**
	 * 法人格カナを取得する
	 */
	@Override
	public List<A027Dto01> getKanaNameA027() {
		List<A027Dto01> knjList = a027Mapper.getKanaNameA027();
		return knjList;
	}
}
