package jp.co.gesc.second.thread;

import java.util.List;
import java.util.TimerTask;

import jp.co.gesc.second.service.AcdRequestService;
import jp.co.gesc.second.valueobject.AcdRequestVO;
public class ACDRequestTimerTask extends TimerTask {
	AcdRequestService acdRequestService;
	
	public AcdRequestService getAcdRequestService() {
		return acdRequestService;
	}

	public void setAcdRequestService(AcdRequestService acdRequestService) {
		this.acdRequestService = acdRequestService;
	}

	@Override
	public void run() {
		System.out.println("I'm the method in timer");
		AcdRequestVO acdRequestVO = new AcdRequestVO();
		
		List<AcdRequestVO> acdRequestList = acdRequestService.getTargetDataFromSecondRequestTable(acdRequestVO);
		
		for (AcdRequestVO acdRequestVOLoopElement : acdRequestList) {
			try {
//				acdRequestService.insertIntoAcdRequestTable(acdRequestVOLoopElement);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
	}
}
