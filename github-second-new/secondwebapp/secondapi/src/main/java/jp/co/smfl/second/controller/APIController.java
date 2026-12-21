package jp.co.smfl.second.controller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.second.service.APIService;

public abstract class APIController {

	/** Log4jの配置 */
    protected final Log logger = LogFactory.getLog(getClass());
    
    @Autowired
	private APIService apiService;
    
    protected void handle(HttpServletRequest request, HttpServletResponse response) {
    	try {
    		Object ojb = apiService.handle(request, response, () -> process(request, response));
    		apiService.writeJsonString(response, ojb);
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    
    protected abstract Object process(HttpServletRequest request, HttpServletResponse response);
}
