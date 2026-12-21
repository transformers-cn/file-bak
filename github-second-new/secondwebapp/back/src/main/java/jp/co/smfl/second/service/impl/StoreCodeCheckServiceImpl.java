package jp.co.smfl.second.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.second.dto.StoreCodeDto;
import jp.co.smfl.second.mapper.StoreCodeMapper;
import jp.co.smfl.second.service.StoreCodeCheckService;

@Service
public class StoreCodeCheckServiceImpl extends BaseBusinessServiceImpl implements StoreCodeCheckService {

	/** Log4jの定義 */
	//private final Log logger = LogFactory.getLog(getClass());
	@Autowired
	private StoreCodeMapper storeCodeMapper;

	// 旧入金機能が使用されるため、このソースを保留
	public StoreCodeDto getStoreCodeCount(StoreCodeDto storeCodeDto) {
		storeCodeDto = storeCodeMapper.getSerachStoreCountOld(storeCodeDto);

		return storeCodeDto;
	}

	public StoreCodeDto getStoreCodeCount(String ankSplHonhanCd1, String ankSplBuegyCd1, String ankSplHonhanCd2,
			String ankSplBuegyCd2) {
		StoreCodeDto storeCodeDto = storeCodeMapper.getSerachStoreCount(ankSplHonhanCd1, ankSplBuegyCd1, ankSplHonhanCd2,
				ankSplBuegyCd2);
		return storeCodeDto;
	}

	public StoreCodeMapper getStoreCodeMapper() {
		return storeCodeMapper;
	}

	public void setStoreCodeMapper(StoreCodeMapper storeCodeMapper) {
		this.storeCodeMapper = storeCodeMapper;
	}

}
