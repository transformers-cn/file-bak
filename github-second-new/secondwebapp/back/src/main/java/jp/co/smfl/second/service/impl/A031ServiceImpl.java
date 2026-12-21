package jp.co.smfl.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.A031Service;

/**
 * 概要： A031ServiceImpl.java (A031サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/10/22
 * 変更履歴： 
 *   2026/10/22 wd807033 新規作成
 * 
 */
@Service
public class A031ServiceImpl implements A031Service {
	
	public LoginResponseInfo a031getData (String ankSplHonhanCd, String ankSplBuegyCd, String ankseirino) throws Exception {
		
		LoginResponseDto loginResponsedto = new LoginResponseDto();
		List<BusinessMessage> businessErrors = new ArrayList<>();
//		businessErrors = new ArrayList<>();
//		businessErrors.add(new BusinessMessage(MessageConstant.ERR149,
//				MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR149)));
		return new LoginResponseInfo("confirm",null,loginResponsedto);
	}

}
