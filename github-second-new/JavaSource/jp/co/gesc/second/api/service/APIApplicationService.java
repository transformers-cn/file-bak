package jp.co.gesc.second.api.service;

import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.model.Application;
import jp.co.gesc.second.api.model.RequestHeader;

public interface APIApplicationService {

    public APIResponse postApplication(RequestHeader reqHeader, Application apl);

    public APIResponse patchApplication(RequestHeader reqHeader, Application apl);

    public APIResponse putApplication(RequestHeader reqHeader, Application apl);

    public APIResponse getApplicationOperators(String storeCode) ;

    public APIResponse getApplication(String ankWebMouNo);

	public APIResponse getAplOperatorsFromItoDB(String storeCode);
}
