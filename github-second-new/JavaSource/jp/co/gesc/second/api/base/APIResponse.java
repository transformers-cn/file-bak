package jp.co.gesc.second.api.base;

import java.util.List;

import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.web.action.ActionStatus;

public class APIResponse extends ActionStatus {

    private Integer datacnt;

    public Integer getDatacnt() {
        return datacnt;
    }

    public void setDatacnt(Integer datacnt) {
        this.datacnt = datacnt;
    }


    public APIResponse () {
        setTraceInfo(null);
        setMessage(null);
        setMessageCode(null);
        setStatus(null);
        setData(null);
    }

   public APIResponse setBizError(String messageCode,String ... replaceValues) {
        setStatus(ERROR_BUSINESS);
        setMessageCode(messageCode);
        String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageCode);
        for (int i=0; i<replaceValues.length; i++) {
            ret = ret.replaceAll("\\{"+i+"\\}", replaceValues[i]);
        }
        setMessage(ret);
        return this;
    }


//    public APIResponse setBizError(String status,String message) {
//        setStatus(ERROR_BUSINESS);
//        setMessage(message);
//        return this;
//    }

    public APIResponse setBizSuccess(Object data) {
        setStatus(NORMORL);
        if (data!= null) {
            setData(data);
            if (data instanceof List)
                setDatacnt(((List)data).size());
        }
        return this;
    }

    public <T> APIResponse setBizSuccess(List<T> data,int maxCount) {
        setStatus(NORMORL);
        setDatacnt(0);
        if (data!= null) {
            if (data.size()>maxCount)
                setData(data.subList(0, maxCount));
            else
                setData(data);
            setDatacnt(data.size());
        }
        return this;
    }

}
