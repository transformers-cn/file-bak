package jp.co.gesc.second.api.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.dao.APIMessageDao;
import jp.co.gesc.second.api.model.Message;
import jp.co.gesc.second.api.service.APIMessageService;

public class APIMessageServiceImpl extends BaseBusinessServiceImpl implements APIMessageService {

    private APIMessageDao apiMessageDao;



    /**
     * @return apiMessagesDao
     */
    public APIMessageDao getApiMessageDao() {
        return apiMessageDao;
    }



    /**
     * @param apiMessagesDao ƒZƒbƒg‚·‚é apiMessagesDao
     */
    public void setApiMessageDao(APIMessageDao apiMessageDao) {
        this.apiMessageDao = apiMessageDao;
    }



    @Override
    public APIResponse getMessgaes() {
        APIResponse res = new APIResponse();

        List<Message> messages=  apiMessageDao.getMessages();

        if (messages!=null && messages.size()>0) {
            for (Message message:messages) {
                if (StringCheck.isDateCheck(message.getCreateDate()))
                    message.setCreateDate(DateUtil.formatDate(message.getCreateDate(),"yyyy/MM/dd"));
            }
        }

        return res.setBizSuccess(messages);
    }

    @Override
    public APIResponse getTopMessage() {

        APIResponse res = new APIResponse();        
        List<Message> topMessages = apiMessageDao.getTopMessages();
        if (topMessages!=null && topMessages.size()>0)
            return res.setBizSuccess(topMessages.get(0));
        else
            return res.setBizSuccess(null);

    }

}
