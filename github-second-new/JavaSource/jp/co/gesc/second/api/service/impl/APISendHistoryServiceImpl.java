package jp.co.gesc.second.api.service.impl;

import java.util.List;

import org.apache.commons.lang.StringUtils;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.api.base.APIConstant;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.dao.APICommonDao;
import jp.co.gesc.second.api.dao.APISendHistoryDao;
import jp.co.gesc.second.api.dao.APISendHistoryDetailDao;
import jp.co.gesc.second.api.model.SendHistory;
import jp.co.gesc.second.api.model.SendHistoryDetail;
import jp.co.gesc.second.api.service.APISendHistoryService;
/**
*
* File Name: APISendHistoryServiceImpl.java (書類履歴送信サービス)
*
* Created: 2018/09/17
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/09/17      WangYaoguo     新規作成
**/
public class APISendHistoryServiceImpl extends BaseBusinessServiceImpl implements APISendHistoryService {

    private APISendHistoryDao apiSendHistoryDao;
    
    private APISendHistoryDetailDao apiSendHistoryDetailDao;

	public APISendHistoryDetailDao getApiSendHistoryDetailDao() {
		return apiSendHistoryDetailDao;
	}

	public void setApiSendHistoryDetailDao(
			APISendHistoryDetailDao apiSendHistoryDetailDao) {
		this.apiSendHistoryDetailDao = apiSendHistoryDetailDao;
	}

	private APICommonDao apiCommonDao;

    /**
     * @return apiSendHistoryDao
     */
    public APISendHistoryDao getApiSendHistoryDao() {
		return apiSendHistoryDao;
	}

    /**
     * @param apiSendHistoryDao セットする apiSendHistoryDao
     */
	public void setApiSendHistoryDao(APISendHistoryDao apiSendHistoryDao) {
		this.apiSendHistoryDao = apiSendHistoryDao;
	}

    /**
     * @return apiCommonDao
     */
    public APICommonDao getApiCommonDao() {
        return apiCommonDao;
    }

    /**
     * @param apiCommonDao セットする apiCommonDao
     */
    public void setApiCommonDao(APICommonDao apiCommonDao) {
        this.apiCommonDao = apiCommonDao;
    }

	@Override
	/**
	 * 送信履歴情報一覧
	 */
	public APIResponse getSendHistoryList(String userId) {

        APIResponse res = new APIResponse();
        
        if (StringUtil.isEmpty(userId)) {
            return res.setBizError(MessageConstant.ERR012,"ユーザーID");
        }
        
        List<SendHistory> histories = apiSendHistoryDao.getSendHistory(userId);

        return res.setBizSuccess(histories);
    }
	
	
	/**
	 * 継続処理
	 */
    public APIResponse putSendHistoryStatus(String sendId) {

        APIResponse res = new APIResponse();
        
        SendHistory sendHistory = new SendHistory();
        sendHistory.setSendId(sendId);
        sendHistory.setStatus(APIConstant.API_SEND_STATUS_BASE_CHECKING);
        sendHistory.setDescription("オペレーターがチェックしています。しばらくお待ち下さい。");
        apiSendHistoryDao.updateSendHistoryStatusByFaxFrontier(sendHistory);
        
        return res.setBizSuccess(null);
    }
    
    /**
     * FAX FRONTIER
     */
    public APIResponse postSendHistoryFaxFrontier(String sendId,String imageNo,String description,String status) {
        APIResponse res = new APIResponse();
        
        SendHistory sendHistory = new SendHistory();
        sendHistory.setSendId(sendId);
        sendHistory.setStatus(status);
        sendHistory.setDescription(description);
        int count = apiSendHistoryDao.updateSendHistoryStatusByFaxFrontier(sendHistory);
        res.setDatacnt(count);
        if (StringUtils.isNotEmpty(imageNo)) {
        	String[] imageNum = imageNo.split(",");
        	for (int i = 0; i < imageNum.length; i++) {
        		SendHistoryDetail detail = new SendHistoryDetail();
        		detail.setImageNo(imageNum[i]);
        		detail.setSendId(sendId);
        		// 簡易チェックNG または　本チェックNGの場合
        		if (APIConstant.API_SEND_STATUS_CHECK_NG.equals(status) || APIConstant.API_SEND_STATUS_BASE_CHECKING_NG.equals(status)) {
        			detail.setCheckFlg("1");
        		} else {
        			detail.setCheckFlg("0");
        		}
        		apiSendHistoryDetailDao.updateSendHistoryDetailByFaxFrontier(detail);
            }
        }
        return res.setBizSuccess(null);
    }
    
    /**
     * 送信ステータスを取得
     */
    public APIResponse getStatusBySendId(String sendId) {
        APIResponse res = new APIResponse();
        
        if (StringUtil.isEmpty(sendId)) {
            return res.setBizError(MessageConstant.ERR012,"送信ID");
        }
        String status = apiSendHistoryDao.getStatusBySendId(sendId);

        return res.setBizSuccess(status);
    }
    
}
