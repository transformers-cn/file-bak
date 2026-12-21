package jp.co.smfl.second.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.second.dto.UpdateDateDto;
import jp.co.smfl.second.mapper.UpdateDateMapper;
import jp.co.smfl.second.service.UpdateDateService;

/**
 * 概要： UpdateDateServiceImpl.java (更新日付)サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
@Service
public class UpdateDateServiceImpl extends BaseBusinessServiceImpl implements UpdateDateService {

	@Autowired
	UpdateDateMapper updateDateMapper;

	public UpdateDateDto getAnkTblKsnymdList(String ankTblKsnymd) {

		return updateDateMapper.getAnkTblKsnymdList(ankTblKsnymd);
	}

}
