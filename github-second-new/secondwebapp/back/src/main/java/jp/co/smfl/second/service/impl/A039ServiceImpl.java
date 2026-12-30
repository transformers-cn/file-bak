package jp.co.smfl.second.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.second.dto.UN1M058Dto;
import jp.co.smfl.second.mapper.A039Mapper;
import jp.co.smfl.second.service.A039Service;

@Service
public class A039ServiceImpl implements A039Service {

	@Autowired
	private A039Mapper mapper;
	
	@Override
	public boolean getIPCneckKbnByStore(UN1M058Dto un1m058vo) {
		String count = mapper.getIPCneckKbn(un1m058vo);
		if (Long.valueOf(count) > 0) {
			return true;
		} else {
			return false;
		}
	}

}
