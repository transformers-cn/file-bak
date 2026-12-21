package jp.co.gesc.second.api.service.impl;


import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.sun.org.apache.xml.internal.security.utils.Base64;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.dao.APISendHistoryDetailDao;
import jp.co.gesc.second.api.model.SendHistoryDetail;
import jp.co.gesc.second.api.service.APISendHistoryDetailService;

/**
*
* File Name: APISendHistoryServiceImpl.java (書類履歴送信明細サービス)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     新規作成
**/
public class APISendHistoryDetailServiceImpl extends BaseBusinessServiceImpl implements APISendHistoryDetailService {

    private APISendHistoryDetailDao apiSendHistoryDetailDao;
    
    /**
     * @return apiSendHistoryDetailDao
     */
    public APISendHistoryDetailDao getApiSendHistoryDetailDao() {
		return apiSendHistoryDetailDao;
	}

    /**
     * @param apiSendHistoryDetailDao セットする apiSendHistoryDetailDao
     */
	public void setApiSendHistoryDetailDao(APISendHistoryDetailDao apiSendHistoryDetailDao) {
		this.apiSendHistoryDetailDao = apiSendHistoryDetailDao;
	}

	@Override
	public APIResponse getSendHistoryDetailList(String sendId, HttpServletRequest request) {

        APIResponse res = new APIResponse();

        String IMAGE_TEMP_PATH = SystemConstantPropertyUtil.getInstance().getPropertyString("IMAGE_APPLE_PATH");
        byte[] date = null;
        InputStream in = null;
        String imgFile = "";
        List<SendHistoryDetail> hisDetails = apiSendHistoryDetailDao.getSendHistoryDetailList(sendId);
        if (null != hisDetails && hisDetails.size() > 0) {
        	for (int i=0; i<hisDetails.size(); i++) {
        		imgFile = IMAGE_TEMP_PATH + hisDetails.get(i).getImageFilePathName();
        		try{
        			in = new FileInputStream(imgFile);
        			date = new byte[in.available()];
        			in.read(date);
        			in.close();
        		}catch(IOException e){
        			e.printStackTrace();
        		}
        		String imgBase64Str = Base64.encode(date).toString();
        		hisDetails.get(i).setImageFilePathName(imgBase64Str);
        	}
        }
        return res.setBizSuccess(hisDetails);
    }
	
}
