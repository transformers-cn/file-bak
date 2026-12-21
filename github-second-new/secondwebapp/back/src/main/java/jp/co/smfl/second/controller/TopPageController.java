package jp.co.smfl.second.controller;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.second.dto.A002Dto;
import jp.co.smfl.second.dto.EOTGridKeiyakuListDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.A002Service;
import jp.co.smfl.second.service.C003Service;
import jp.co.smfl.second.service.EOTGridListService;

@RestController
@RequestMapping("/api")
public class TopPageController {

	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());
	
	@Autowired
	private C003Service c003Service;
	
	@Autowired
	private A002Service a002Service;
	
	@Autowired
	private EOTGridListService eotGridListService;
	
	@PostMapping("/getTopPageInfo")
	public Result<LoginResponseInfo> topPage(@RequestBody(required = false) LoginResponseDto loginResponseDto,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		//アかウント ID
		String ankAccountId = loginResponseDto.getAnkAccountId();
		//サプライヤ本社コード
		String anksplhonhancd = loginResponseDto.getUserAnksplhonhancd();
		//サプライヤ営業所コード
		String anksplbuegycd = loginResponseDto.getUserAnksplgrpcd();
		
		A002Dto a002StoreDto = new A002Dto();
		a002StoreDto.setAnksplhonhancd(anksplhonhancd);
		a002StoreDto.setAnksplbuegycd(anksplbuegycd);
		// ストアマスタより、SECOND利用区分、引受書有無、取消日、を取得する	
		a002StoreDto = a002Service.getSearchStoreA002VO(a002StoreDto);
		
		A002Dto a002Dto = new A002Dto();
		a002Dto.setAnkAccountId(ankAccountId);
		a002Dto = a002Service.getSearchA002VO(a002Dto);
		
		String rkbn = a002StoreDto.getAnkSecondRkbn() == null ? ""
				: a002StoreDto.getAnkSecondRkbn().trim();
		
		// 満了予定契約Serviceの宣言
		logger.info("------GUP dispplay-------");
		logger.info("store code: " + a002StoreDto.getAnkStrCd());
		logger.info("user id: " + a002Dto.getAnkUserId());
		logger.info("store GUP FLAG: " + a002StoreDto.getGupStoreFlg());
		logger.info("user GUP FLAG: " + a002Dto.getAnkUserGupFlg());
		logger.info("second KBN IN 3-6: " + rkbn);
		logger.info("user AnkCanUseShiharaisyo FLAG: " + a002Dto.getAnkCanUseShiharaisyo());
		if ("1".equals(a002StoreDto.getGupStoreFlg())) {
			List<EOTGridKeiyakuListDto> eotGridList = eotGridListService.getEotGridList(a002StoreDto.getAnksplhonhancd(), a002StoreDto.getAnksplbuegycd(), "GUP");
			
			logger.info("data count: " +( eotGridList == null ? 0 : eotGridList.size()));
	
			if ((SystemConstant.ANKSECONDRKBN_2.equals(rkbn) || SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
					|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn) || SystemConstant.ANKSECONDRKBN_5.equals(rkbn)
					|| SystemConstant.ANKSECONDRKBN_6.equals(rkbn)) && "1".equals(a002StoreDto.getAnkCanUseShiharaisyo())
					&& (eotGridList != null && eotGridList.size() > 0)) {
				loginResponseDto.setGupData(eotGridList);
				loginResponseDto.setManryoLinkDisplayFlg("1");
			} else {
				loginResponseDto.setGupData(null);
				loginResponseDto.setManryoLinkDisplayFlg("0");
			}
		} else {
			loginResponseDto.setGupData(null);
			loginResponseDto.setManryoLinkDisplayFlg("0");
		}
	
		// FX本社かをチェックする
		if (c003Service.isHonsyaFx(anksplhonhancd)) {
			return Result.success(new LoginResponseInfo("A035", null, loginResponseDto));
		} else {
			return Result.success(new LoginResponseInfo("success", null, loginResponseDto));
		}
	}

}
