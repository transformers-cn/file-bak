package jp.co.smfl.second.service.impl;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.ServletContext;
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.constant.SystemConstantMessage;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.Hiduke;
import jp.co.smfl.base.util.NumberUtil;
import jp.co.smfl.base.util.PwdUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.SystemConstantPropertyUtil;
import jp.co.smfl.second.constant.APIConstant;
import jp.co.smfl.second.dto.APIResponseDto;
import jp.co.smfl.second.dto.AccountDto;
import jp.co.smfl.second.dto.SSOUserDto;
import jp.co.smfl.second.dto.SendPasswordResetDto;
import jp.co.smfl.second.dto.StoreDto;
import jp.co.smfl.second.dto.StoreInfoDto;
import jp.co.smfl.second.dto.UserInfoDto;
import jp.co.smfl.second.mapper.APIAccountMapper;
import jp.co.smfl.second.mapper.APICommonMapper;
import jp.co.smfl.second.service.APIAccountService;
import jp.co.smfl.second.service.SecondService;
import jp.co.smfl.second.service.SendPasswordResetService;
import jp.co.smfl.second.util.APIFileUtil;
import jp.co.smfl.second.util.Common;
import jp.co.smfl.second.util.MailUtil;

@Service
public class APIAccountServiceImpl extends BaseBusinessServiceImpl implements APIAccountService {
	
	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());

	@Autowired
	private APIAccountMapper apiAccountMapper;
	
	@Autowired
	private APICommonMapper apiCommonMapper;
	
	@Autowired
	private SendPasswordResetService sendPasswordResetService;
	
	@Autowired
	private SecondService secondService;
	
	// パスワード忘れた
	@Override
	public APIResponseDto postAccountPassword(String mail, ServletContext path) throws Exception {
		
		APIResponseDto res = new APIResponseDto();

        if (StringUtils.isBlank(mail)) {
        	return res.setBizError(MessageConstant.ERR012,"送信宛");
        }

        List<String> userIds = apiAccountMapper.getUserIdListByMail(mail);
        if (userIds == null || userIds.size() == 0) {
            return res.setBizError(MessageConstant.ERR123);
        }

        if (userIds.size() > 1) {
            return res.setBizError(MessageConstant.ERR122);
        }

        SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
        String systemTime = sysdate.format(new Date());
        
        SendPasswordResetDto resetDto = getUserMailByUserId(userIds.get(0));
        
        if (resetDto == null) {
            return res.setBizError(MessageConstant.ERR123);
        }

        if (!mail.equalsIgnoreCase(resetDto.getAnkeMail())) {
            return res.setBizError(MessageConstant.ERR097);
        }

        // メールの内容を設定
        String reseUser = resetDto.getAnkUserid();
        String passwordReseURL = "";
        passwordReseURL += reseUser;
        passwordReseURL += systemTime;

        passwordReseURL = PwdUtil.ConvertToHash(resetDto.getAnkUserid(), passwordReseURL, SystemConstant.ALG_SHA256).trim();
        
        // URLの "+/="に"123"置換します
        if (passwordReseURL.indexOf("+") != -1) {
            passwordReseURL = passwordReseURL.replace("+", "1");
        }
        if (passwordReseURL.indexOf("/") != -1) {
            passwordReseURL = passwordReseURL.replace("/", "2");
        }
        if (passwordReseURL.indexOf("=") != -1) {
            passwordReseURL = passwordReseURL.replace("=", "3");
        }

        String pageurl = SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.SECOND_LOGIN_URL);
        // send reset mail
        Map<String, String> map = new HashMap<String, String>();
        
        String idB64 = PwdUtil.encryptB64(passwordReseURL.trim() + reseUser);

        String mailB64 = "0";
        if ("1".equals(resetDto.getAnkAcars())) {
        	mailB64 = mail;
        }
        mailB64 = PwdUtil.encryptB64(mailB64);
        
        mailB64 = PwdUtil.getEncoded(mailB64);
        idB64 = PwdUtil.getEncoded(idB64);
        // mod PWD再設定時、想定外エラーを対応
        map.put("pwdurl", pageurl + "api/passwordReset?id=" + idB64 + "&m=" + mailB64); // TODO 対応機能まだ実装しない、URL設定確認要
        map.put("reseturl", pageurl + "api/sendPasswordResetL");                        // TODO 対応機能まだ実装しない、URL設定確認要
        if (MailUtil.sendMail(resetDto.getAnkeMail(), "ML000002", map, "resetPwd.ftl", path)) {
            // パスワード再設定依頼メール送信日時を更新
            resetDto.setSendEmailtime(systemTime);
            sendPasswordResetService.updateSendEmailTime(resetDto);
            return res.setBizSuccess(null);
        } else {
            res.setStatus("1");
        }

        return res;
	}

	@Override
	public APIResponseDto getAccountSettings(String userId, String ip) {

        APIResponseDto res = new APIResponseDto();
        String userid = userId;
        String accountFlag = null;
        
        if (StringUtil.isEmpty(userId)) {
            return res.setBizError( MessageConstant.ERR012, "ユーザーID");
        }

        if (APIConstant.API_USER_TYPE_INTERNAL.equals(Common.userType(userid))) {
            // 社内ユーザー
            SSOUserDto ssoUser = apiAccountMapper.getUserInfoBySSO(userId);
            // 社内ユーザー存在しない
            if (ssoUser == null) {
                return res.setBizError(MessageConstant.ERR006);
            }

            AccountDto account = new AccountDto();
            account.setLoginUserId(userId);                // ログインID
            account.setUserId(ssoUser.getContactCode());   // ユーザーID
            account.setUserName(ssoUser.getContactName()); // ログインユーザー名（漢字名・カナ名）
            account.setUserDeptName(ssoUser.getDeptName());// 営業所名（漢字）
            account.setUserRights("1");                    // ＷＥＢ申込利用
            account.setUserType(APIConstant.API_USER_TYPE_INTERNAL);                     // 1：社内、2：社外
            account.setStoreSmartSecondkbn("1");
            account.setStoreSendRecordFlag("1"); // 書類送信履歴機能 使用可:1 使用不可:0
            account.setCheckFlag("0");
            return res.setBizSuccess(account);
        } else {
            if ((userid.contains("@")) || (Common.userType(userid) != APIConstant.API_USER_TYPE_EXTERNAL)) {
                return res.setBizError(MessageConstant.ERR006);
            }
            List<String> tableNameList = new ArrayList<String>();
            tableNameList.add(SystemConstant.TB_STOREMASTER);
            int tableFlag = secondService.IsDBEnale(tableNameList);
            // テーブル利用不可能能の場合
            if (tableFlag == 0) {
                return res.setBizError(MessageConstant.ERR005);
            }

            // 社外ユーザー情報
            UserInfoDto userInfo = apiAccountMapper.getUserInfoById(userId);
            // ユーザー存在しない
            if (userInfo == null) {
                return res.setBizError(MessageConstant.ERR006);
            }

            // パスワード入力失敗回数 >= 最大失敗回数　⇒　ログイン不可
            String maxPwdFailedCNT = SystemConstantMessage.getPropertyString(SystemConstant.MAX_PWD_FAILED_CNT);
            if (!StringUtil.isBlank(maxPwdFailedCNT) && !"0".equals(maxPwdFailedCNT)) {
            	if (NumberUtil.toInt(userInfo.getPwdFailedcnt()) >= Integer.parseInt(maxPwdFailedCNT)) {
            		accountFlag = "1";
            	}
            }

            // 有効期限の計算
			String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format(new java.util.Date());
			Hiduke todayHiduke = new Hiduke(simpleDateFormat);
			Hiduke expireSyokiHiduke = new Hiduke(userInfo.getPwdSetDate());
			expireSyokiHiduke.addMonth(Integer.parseInt(SystemConstantPropertyUtil
					.getInstance().getPropertyString(SystemConstant.TERM_TUJYO_PWD)));

			// パスワード有効期限を超えたた
			if (todayHiduke.isAfter(expireSyokiHiduke)) {
				accountFlag = "2";
			}
			
			// アカウント初期化チェック
			if ("0".equals(userInfo.getUserPwdInitFlg())) {
				accountFlag = "3";
			}

            String storeCode = userInfo.getUserId().substring(0, 13);
            String userId000 = storeCode + SystemConstant.THREE_ZERO;
            UserInfoDto userInfo000 = apiAccountMapper.getUserInfoById(userId000);
            // ユーザー存在しない
            if (userInfo000 == null) {
                return res.setBizError(MessageConstant.ERR006);
            }

            // SECONDサービス開始フラグ 1：稼動、その他：停止
            if (!"1".equals(userInfo000.getStatusSecondStarted())) {
                return res.setBizError(MessageConstant.ERR005);
            }

            StoreInfoDto storeInfo = apiAccountMapper.getStoreInfoById(storeCode);
            // ストア存在しない
            if (storeInfo == null) {
                return res.setBizError(MessageConstant.ERR026);
            }
           
            // 取引区分＝”９”の場合
            if ("9".equals(storeInfo.getStoreTradeType())) {
                // 取引理由
                if (!"1".equals(storeInfo.getStoreCancelFlg())) {
                    return res.setBizError(MessageConstant.ERR005);
                }
            } else {
            // 取引区分≠”９”の場合
                // 取消日≠ブランク場合
                if (!StringUtil.isEmpty(storeInfo.getStoreCancelDate())) {
                    return res.setBizError(MessageConstant.ERR005);
                }
            }
            String canUseWebmousikom = "1";
            String canUseMousikomisy = "1";
            String contractFlag = "1";
            if (!"9".equals(storeInfo.getStoreTradeType())) {
	            if ("1".equals(storeInfo.getStoreSecondkbn())) {
	            	// 審査申込
	            	canUseWebmousikom = "3";
	            	if ("0".equals(userInfo.getCanUseMousikomisy())) {
	            		// 審査結果
	            		canUseMousikomisy = "0";
	            	}
	    			if ("0".equals(userInfo.getCanUseShiharaisyo())) {
	    				// 契約内容一覧照会
	    				contractFlag = "0";
	    			}
	            } else if ("2".equals(storeInfo.getStoreSecondkbn())
	            		|| "3".equals(storeInfo.getStoreSecondkbn())
	            		|| "4".equals(storeInfo.getStoreSecondkbn())
	            		|| "5".equals(storeInfo.getStoreSecondkbn())
	            		|| "6".equals(storeInfo.getStoreSecondkbn())) {
	            	if ("0".equals(userInfo.getCanUseWebmousikom())) {
	            		// 審査申込
		            	canUseWebmousikom = "0";
	            	}
	            	if ("0".equals(userInfo.getCanUseMousikomisy())) {
	            		// 審査結果
	            		canUseMousikomisy = "0";
	            	}
	    			if ("0".equals(userInfo.getCanUseShiharaisyo())) {
	    				// 契約内容一覧照会
	    				contractFlag = "0";
	    			}
	            } else {
	            	return res.setBizError( MessageConstant.ERR005);
	            }
            } else {
            	 if ("1".equals(storeInfo.getStoreSecondkbn())
        			|| "2".equals(storeInfo.getStoreSecondkbn())
            		|| "3".equals(storeInfo.getStoreSecondkbn())
            		|| "4".equals(storeInfo.getStoreSecondkbn())
            		|| "5".equals(storeInfo.getStoreSecondkbn())
            		|| "6".equals(storeInfo.getStoreSecondkbn())){
            		// 審査申込
 	            	canUseWebmousikom = "3";
 	            	// 審査結果
            		canUseMousikomisy = "3";
            		if ("0".equals(userInfo.getCanUseShiharaisyo())) {
	    				// 契約内容一覧照会
	    				contractFlag = "0";
	    			}
            	 } else {
            		return res.setBizError( MessageConstant.ERR005);
            	 }
            }
            // add 20230101 by LD SAM権限反映 End
            if(!"0".equals(storeInfo.getStoreFxFlag())
            		//IPアプリ区分 1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
					&& ("1".equals(storeInfo.getAnkIpAppKbn()) || "3".equals(storeInfo.getAnkIpAppKbn()))){
				if (StringUtil.isBlank(ip)) {
					return res.setBizError(MessageConstant.ERR118);
				}
				
	    		String[] ipArray = ip.split(",");
	    		if (ipArray == null || ipArray.length < 1) { 
	    			return res.setBizError(MessageConstant.ERR118);
	    		}
	    		
	    		String ipStrings = "";
	    		int ipCnt = 0;
	    		for (String ipItem:ipArray) {
	    			if (StringUtil.isBlank(ipItem)) continue;
	    			
	    			ipItem = ipItem.trim();
	    			if (ipCnt == 0) {
	    				ipStrings = "'" + ipItem + "'";
	    			} else {
	    				ipStrings = ipStrings + ",'" + ipItem + "'";
	    			}
	    			ipCnt = ipCnt + 1;
	    		}
	    		
	    		if (StringUtil.isBlank(ipStrings)) {
	    			return res.setBizError(MessageConstant.ERR118);
	    		}
				
				Map<String, String> map = new HashMap<String, String>();
		        map.put("ankIpAddress", ipStrings);
		        map.put("storeCode", storeCode);
		        Integer cnt = apiCommonMapper.getIpCntSmart(map);
		     	if (cnt < 1) {
					return res.setBizError(MessageConstant.ERR118);
		     	}
			}

            AccountDto account = new AccountDto();

            StoreDto store = apiCommonMapper.getStoreStyles(storeInfo.getStoreCode());
            if (store != null) {
                store = Common.setStoreLeaseLoan(store);
                account.setLeaseFlag(store.getLeaseFlag());
                account.setNobeFlag(store.getNobeFlag());
                account.setTateFlag(store.getTateFlag());
            }
            account.setGroupCode(storeInfo.getGroupCode());
            account.setUserType(APIConstant.API_USER_TYPE_EXTERNAL); // 1：社内、2：社外
            account.setLoginUserId(userId);                          // ログインID
            account.setUserId(userInfo.getUserId());                 // ユーザーID
            account.setUserName(userInfo.getUserName());             // ログインユーザー名（漢字名・カナ名）
            account.setUserRights(userInfo.getCanUseWebmousikom());  //SECONDサービス開始フラグ
            account.setStoreCode(storeInfo.getStoreCode());          // ストアコード
            account.setStoreName(storeInfo.getStoreName());          // ストア名（漢字名・カナ名）
            if ("1".equals(storeInfo.getStoreSmartSecondKbn()) && "1".equals(storeInfo.getStoreWebSmartSecondKbn())) {
            	// Smart Second利用可、web Smart Second利用可
            	// スマセコとWebスマセコ は同時に利用できません。
            	return res.setBizError(MessageConstant.ERR142);
            } else if ("1".equals(storeInfo.getStoreSmartSecondKbn()) && "0".equals(storeInfo.getStoreWebSmartSecondKbn())) {
            	// Smart Second利用可、web Smart Second利用不可
            	account.setStoreSmartSecondkbn("1");
            } else if ("0".equals(storeInfo.getStoreSmartSecondKbn()) && "1".equals(storeInfo.getStoreWebSmartSecondKbn())) {
            	// Smart Second利用不可、web Smart Second利用可
            	account.setStoreSmartSecondkbn("2");
            } else if ("0".equals(storeInfo.getStoreSmartSecondKbn()) && "0".equals(storeInfo.getStoreWebSmartSecondKbn())) {
            	// Smart Second利用不可、web Smart Second不可
            	account.setStoreSmartSecondkbn("0");
            }
            account.setAccountFlag(accountFlag);
            account.setStoreTradeType(storeInfo.getStoreSecondkbn()); // ＳＥＣＯＮＤ利用区分
            account.setContractFlag(contractFlag); // 契約内容一覧照会(1:利用できる、以外利用できない)
            account.setStoreSendRecordFlag(storeInfo.getStoreSendRecordFlag()); // 書類送信履歴機能 使用可:1 使用不可:0
            account.setCheckFlag(storeInfo.getSecondNinSyouFlg());
            // 審査申込
            account.setCanUseWebmousikomFlag(canUseWebmousikom);
            // 審査結果
            account.setCanUseMousikomisyFlag(canUseMousikomisy);
            // 取引区分＝”９”の場合
            if ("9".equals(storeInfo.getStoreTradeType())) {
            	String splbuegyCd = userInfo.getUserId().substring(9,11);
            	if ("1".equals(storeInfo.getStoreCancelFlg()) && !"SJ".equals(splbuegyCd)) {
            		account.setStoreCancelFlg(storeInfo.getStoreCancelFlg());
            	}
            }
            if (!"0".equals(storeInfo.getContactDisplay())) {
                account.setContactCode(storeInfo.getContactCode()); // 担当者コード
                account.setContactName(storeInfo.getContactName()); // 担当者漢字名（カナ名）
                account.setContactDeptCode(storeInfo.getContactDeptCode()); // 担当者部課コード
                account.setContactDeptName(storeInfo.getContactDeptName()); // 担当者営業所漢字名（カナ名）
                account.setContactOfficePhone(storeInfo.getContactOfficePhone());// 担当者オフィス電話番号
                account.setContactMobilePhone(storeInfo.getContactMobilePhone());// 担当者携帯電話
                account.setContactMail(storeInfo.getContactMail()); // 担当者PCメール（携帯電話Mail）
                account.setContactDisplay(storeInfo.getContactDisplay()); // 担当者表示フラグ

                // 写真イメージファイル名
                if (!StringUtil.isEmpty(storeInfo.getContactPhoto())) {
                    SystemConstantPropertyUtil scpu = SystemConstantPropertyUtil.getInstance();
                    String photoFile = scpu.getPropertyString(SystemConstant.PHOTO_FOLDER) + storeInfo.getContactPhoto();
                    byte[] photoData;
                    try {
                        photoData = APIFileUtil.toByteArrayByMap(photoFile);
                        account.setContactPhoto(photoData);
                    } catch (IOException e) {
                        logger.warn("写真イメージファイルは存在しません(" + photoFile + ")", e);
                    }
                }
            }
            res.setBizSuccess(account);
        }

    return res;

    }
	
	private SendPasswordResetDto getUserMailByUserId(String userId) {
		
		SendPasswordResetDto sendPasswordResetDto = new SendPasswordResetDto();
		sendPasswordResetDto.setAnkUserid(userId);

        return apiAccountMapper.getSendPasswordResetsm(sendPasswordResetDto);
    }
}
