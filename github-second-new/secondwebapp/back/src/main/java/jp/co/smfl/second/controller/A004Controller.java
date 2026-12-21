package jp.co.smfl.second.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.second.dto.LoginResponseInfo;

/**
 * TODO テスト用
 */
@RestController
@RequestMapping("/api/a004")
public class A004Controller extends BaseController {
	
	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	@PostMapping("/init")
	public Result<LoginResponseInfo> init(@RequestParam("mode") String mode) {
		
		logger.info("A004 mode is " + mode);
		logger.info("A004 action is running!");
		return Result.success(new LoginResponseInfo("A004", null, null));
	}

}
