package jp.co.gesc.second.api.service.impl;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.ServletContext;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.Hiduke;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.second.api.base.APIConstant;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.dao.APIAccountDao;
import jp.co.gesc.second.api.dao.APICommonDao;
import jp.co.gesc.second.api.model.Account;
import jp.co.gesc.second.api.model.AccountStore;
import jp.co.gesc.second.api.model.AossmsParameter;
import jp.co.gesc.second.api.model.DeviceToken;
import jp.co.gesc.second.api.model.OnedayPassword;
import jp.co.gesc.second.api.model.SSOUser;
import jp.co.gesc.second.api.model.Store;
import jp.co.gesc.second.api.model.StoreInfo;
import jp.co.gesc.second.api.model.UserInfo;
import jp.co.gesc.second.api.service.APIAccountService;
import jp.co.gesc.second.api.util.APIFileUtil;
import jp.co.gesc.second.api.util.Common;
import jp.co.gesc.second.api.util.MailUtil;
import jp.co.gesc.second.dao.A002Dao;
import jp.co.gesc.second.dao.A023Dao;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.SendPasswordResetService;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.A023VO;
import jp.co.gesc.second.valueobject.SendPasswordResetVO;
import jp.co.gesc.second.valueobject.UN1M058VO;

import org.apache.commons.lang.StringUtils;

public class APIAccountServiceImpl extends BaseBusinessServiceImpl implements APIAccountService {


    private SecondService secondService;

    private SendPasswordResetService sendPasswordResetService;

    private APIAccountDao apiAccountDao;

    private A002Dao a002dao;

    private A023Dao a023dao;

    private APICommonDao apiCommonDao;
    
    private A002Service a002Service;
	/**
     * @return secondService
     */
    public SecondService getSecondService() {
        return secondService;
    }

    /**
     * @param secondService
     *            セットする secondService
     */
    public void setSecondService(SecondService secondService) {

        this.secondService = secondService;
    }



    public A002Service getA002Service() {
		return a002Service;
	}

	public void setA002Service(A002Service a002Service) {
		this.a002Service = a002Service;
	}

	/**
     * @return sendPasswordResetService
     */
    public SendPasswordResetService getSendPasswordResetService() {
        return sendPasswordResetService;
    }

    /**
     * @param sendPasswordResetService セットする sendPasswordResetService
     */
    public void setSendPasswordResetService(SendPasswordResetService sendPasswordResetService) {
        this.sendPasswordResetService = sendPasswordResetService;
    }

    /**
     * @return apiAccountDao
     */
    public APIAccountDao getApiAccountDao() {
        return apiAccountDao;
    }

    /**
     * @param apiAccountDao セットする apiAccountDao
     */
    public void setApiAccountDao(APIAccountDao apiAccountDao) {
        this.apiAccountDao = apiAccountDao;
    }

    /**
     * @return a002dao
     */
    public A002Dao getA002dao() {
        return a002dao;
    }

    /**
     * @param a002dao セットする a002dao
     */
    public void setA002dao(A002Dao a002dao) {
        this.a002dao = a002dao;
    }

    /**
     * @return a023dao
     */
    public A023Dao getA023dao() {
        return a023dao;
    }

    /**
     * @param a023dao セットする a023dao
     */
    public void setA023dao(A023Dao a023dao) {
        this.a023dao = a023dao;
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

    private int getStoreCountByMail(String mail) {
        A002VO a002VO = new A002VO();
        a002VO.setAnkEmail(mail);
        String count =  a002dao.getStoreCountByMail(a002VO);
        return Integer.parseInt(count);
    }


    @SuppressWarnings("unchecked")
    private List<A002VO> getAccountListByEmail(String mail) {
        //List<A002VO> list = a002dao.getAccountListByEmail(a002VO);
		List<A002VO> list = apiAccountDao.getSmartSecondAccountListByEmail(mail);
        return list;
    }

    /**
     * パスワード変更の判断
     *
     * @param strPwdSetDate パスワード設定日付
     * @param StrPwdChangeDate 変更日
     * @param strMinPwdChangeDays パスワード最短変更期間
     * @return boolean 変更可能/不可能
     */
    private boolean canChangePWD(String strPwdSetDate,String StrPwdChangeDate, String strMinPwdChangeDays) throws Exception{
        boolean bolCanChangePWD = true;

        //パスワード設定日＋最短変更期間
        strPwdSetDate = DateUtil.addDay(strPwdSetDate, Integer.parseInt(strMinPwdChangeDays));

        //パスワード設定日＋最短変更期間 と変更日の比較
        int i = compareDate(strPwdSetDate, StrPwdChangeDate);
        //パスワード設定日＋最短変更期間 < 設定日の場合、変更可能
        if (i<=0) {
            bolCanChangePWD = true;
        } else {
            bolCanChangePWD = false;
        }

        return bolCanChangePWD;
    }

    /**
     * パスワード設定日＋最短変更期間 と変更日の比較
     *
     * @param String パスワード設定日＋最短変更期間
     * @param String 変更日
     * @return int
     */
    private int compareDate(String dt1,String dt2) {
        int result = 0;

        int temp1 = Integer.parseInt(dt1);
        int temp2 = Integer.parseInt(dt2);

        if (temp1 < temp2) {
            result = -1;
        } else if (temp1 == temp2) {
            result = 0;
        } else {
            result = 1;
        }

        return result;
    }

    /**
     *
     * @param userId ユーザーID
     * @return List ストアユーザ情報
     */
    @SuppressWarnings("unchecked")
    private List<A023VO> getAccountPasswordHistory(String userId) {
        A023VO a023vo1  = new A023VO();
        a023vo1.setUserId(userId);
        return a023dao.getSerachList(a023vo1);
    }

    private  SendPasswordResetVO getUserMailByUserId(String userId) {
        SendPasswordResetVO sendpasswordresetvo = new SendPasswordResetVO();
        sendpasswordresetvo.setAnkUserid(userId);
        return sendPasswordResetService.getSerachList(sendpasswordresetvo);
    }
    
    private boolean isCanChangePassword(String userId,String oldPassword,String newPassword,APIResponse res) throws Exception {
    	
        A023VO[] arr_pwdHisInfo= new A023VO[10];//DBからパスワード履歴配列
        String DBPwdSetDate = "";//DBからパスワード設定日付
        String DBPasswordSHA = "";//DBからパスワード
        String ankEmail = "";//メールアドレス

    	//ストアコードXXXのパスワード変更
    	//TODO
        List<A023VO> tanTouSyaitems = this.getAccountPasswordHistory(userId);
        if (tanTouSyaitems != null && tanTouSyaitems.size() != 0) {
            A023VO tanTouSyaVO = (A023VO)tanTouSyaitems.get(0);
            arr_pwdHisInfo[0] = new A023VO(tanTouSyaVO.getAnkpwdhistory1(),tanTouSyaVO.getAnkpwdhissetdate1());
            arr_pwdHisInfo[1] = new A023VO(tanTouSyaVO.getAnkpwdhistory2(),tanTouSyaVO.getAnkpwdhissetdate2());
            arr_pwdHisInfo[2] = new A023VO(tanTouSyaVO.getAnkpwdhistory3(),tanTouSyaVO.getAnkpwdhissetdate3());
            arr_pwdHisInfo[3] = new A023VO(tanTouSyaVO.getAnkpwdhistory4(),tanTouSyaVO.getAnkpwdhissetdate4());
            arr_pwdHisInfo[4] = new A023VO(tanTouSyaVO.getAnkpwdhistory5(),tanTouSyaVO.getAnkpwdhissetdate5());
            arr_pwdHisInfo[5] = new A023VO(tanTouSyaVO.getAnkpwdhistory6(),tanTouSyaVO.getAnkpwdhissetdate6());
            arr_pwdHisInfo[6] = new A023VO(tanTouSyaVO.getAnkpwdhistory7(),tanTouSyaVO.getAnkpwdhissetdate7());
            arr_pwdHisInfo[7] = new A023VO(tanTouSyaVO.getAnkpwdhistory8(),tanTouSyaVO.getAnkpwdhissetdate8());
            arr_pwdHisInfo[8] = new A023VO(tanTouSyaVO.getAnkpwdhistory9(),tanTouSyaVO.getAnkpwdhissetdate9());
            arr_pwdHisInfo[9] = new A023VO(tanTouSyaVO.getAnkpwdhistory10(),tanTouSyaVO.getAnkpwdhissetdate10());

            DBPasswordSHA = tanTouSyaVO.getAnkuserPwd();
            DBPasswordSHA = DBPasswordSHA!=null?DBPasswordSHA.trim():"";

            //パスワード設定日付
            DBPwdSetDate = tanTouSyaVO.getAnkPwdSetDate();
            DBPwdSetDate = DBPwdSetDate!=null?DBPwdSetDate.trim():"19900101";

            //メールアドレス
            ankEmail = tanTouSyaVO.getAnkEmail();
        }

        //現行パスワードを新アルゴリズムでエンコードする
        String oldPasswordSHA= PwdUtil.ConvertToHash(userId,oldPassword,SystemConstant.ALG_SHA256).trim();
        //パスワードの内容が正しくありません。
        if(!oldPasswordSHA.equals(DBPasswordSHA)){
            res.setBizError( MessageConstant.ERR047);
            return false;
        }
        
        //新しいパスワードを新アルゴリズムでエンコードする
        String newPasswordSHA= PwdUtil.ConvertToHash(userId,newPassword,SystemConstant.ALG_SHA256).trim();
        
        //新パスワードは旧パスワードと同じ、新パスワードはメールの場合
        if(newPasswordSHA.equals(DBPasswordSHA)){
            res.setBizError( MessageConstant.ERR035);
            return false;
        }
        
        if (newPassword.equalsIgnoreCase(ankEmail)) {
        	res.setBizError( MessageConstant.ERR035);
        	return false;
        }

        String newPasswordAES= PwdUtil.encryptB64(newPassword).trim();
        

        //新パスワードは以前設定したパスワードと同じ場合
        for (int i = 0; i < arr_pwdHisInfo.length; i++) {
            if (newPasswordSHA.equals(arr_pwdHisInfo[i].getAnkpwdhis())) {
                res.setBizError( MessageConstant.ERR036);
                return false;
            }
        }

        // パスワード最短変更期間
        String strMinPwdChangeDays = SystemConstantMessage.getPropertyString(SystemConstant.MIN_PWD_CHANGE_DAYS);

        //最短変更期間はNULL以外且つゼロ以外の場合に、変更期間チェックを行う
        String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format( new Date());
        if (!StringUtil.isBlank(strMinPwdChangeDays) && !"0".equals(strMinPwdChangeDays)) {
            // パスワード変更日 - 前回変更日　＜＝　最短変更期間の場合、変更不可
            if (!canChangePWD(DBPwdSetDate,simpleDateFormat,strMinPwdChangeDays)) {
                res.setBizError( MessageConstant.ERR029,strMinPwdChangeDays);
                return false;
            }
        }
        return true;
    	
    }
    
    private boolean changePassword(String userId,String oldPassword,String newPassword) throws Exception {
    	
        A023VO[] arr_pwdHisInfo= new A023VO[10];//DBからパスワード履歴配列
        String DBPwdSetDate = "";//DBからパスワード設定日付
        String DBPasswordSHA = "";//DBからパスワード
        String ankEmail = "";//メールアドレス
        
        List<A023VO> tanTouSyaitems = this.getAccountPasswordHistory(userId);
        if (tanTouSyaitems != null && tanTouSyaitems.size() != 0) {
            A023VO tanTouSyaVO = (A023VO)tanTouSyaitems.get(0);
            arr_pwdHisInfo[0] = new A023VO(tanTouSyaVO.getAnkpwdhistory1(),tanTouSyaVO.getAnkpwdhissetdate1());
            arr_pwdHisInfo[1] = new A023VO(tanTouSyaVO.getAnkpwdhistory2(),tanTouSyaVO.getAnkpwdhissetdate2());
            arr_pwdHisInfo[2] = new A023VO(tanTouSyaVO.getAnkpwdhistory3(),tanTouSyaVO.getAnkpwdhissetdate3());
            arr_pwdHisInfo[3] = new A023VO(tanTouSyaVO.getAnkpwdhistory4(),tanTouSyaVO.getAnkpwdhissetdate4());
            arr_pwdHisInfo[4] = new A023VO(tanTouSyaVO.getAnkpwdhistory5(),tanTouSyaVO.getAnkpwdhissetdate5());
            arr_pwdHisInfo[5] = new A023VO(tanTouSyaVO.getAnkpwdhistory6(),tanTouSyaVO.getAnkpwdhissetdate6());
            arr_pwdHisInfo[6] = new A023VO(tanTouSyaVO.getAnkpwdhistory7(),tanTouSyaVO.getAnkpwdhissetdate7());
            arr_pwdHisInfo[7] = new A023VO(tanTouSyaVO.getAnkpwdhistory8(),tanTouSyaVO.getAnkpwdhissetdate8());
            arr_pwdHisInfo[8] = new A023VO(tanTouSyaVO.getAnkpwdhistory9(),tanTouSyaVO.getAnkpwdhissetdate9());
            arr_pwdHisInfo[9] = new A023VO(tanTouSyaVO.getAnkpwdhistory10(),tanTouSyaVO.getAnkpwdhissetdate10());

            DBPasswordSHA = tanTouSyaVO.getAnkuserPwd();
            DBPasswordSHA = DBPasswordSHA!=null?DBPasswordSHA.trim():"";

            //パスワード設定日付
            DBPwdSetDate = tanTouSyaVO.getAnkPwdSetDate();
            DBPwdSetDate = DBPwdSetDate!=null?DBPwdSetDate.trim():"19900101";

            //メールアドレス
            ankEmail = tanTouSyaVO.getAnkEmail();
        }

        //現行パスワードを新アルゴリズムでエンコードする
        String oldPasswordSHA= PwdUtil.ConvertToHash(userId,oldPassword,SystemConstant.ALG_SHA256).trim();
        String newPasswordSHA= PwdUtil.ConvertToHash(userId,newPassword,SystemConstant.ALG_SHA256).trim();
        String newPasswordAES= PwdUtil.encryptB64(newPassword).trim();
                
        A023VO a023vo  = new A023VO();
        boolean haveNull = false;

        // パスワード履歴にヌルが存在したら、パスワードを該当履歴に格納
        for (int i = 0; i < arr_pwdHisInfo.length; i++) {
            if (StringUtil.isBlank(arr_pwdHisInfo[i].getAnkpwdhis())) {
                arr_pwdHisInfo[i].setAnkpwdhis(DBPasswordSHA);
                arr_pwdHisInfo[i].setAnkpwdhissetdate(DBPwdSetDate);
                haveNull = true;
                break;
            }
        }

        // パスワード履歴にヌルが存在しなかったら、履歴を配列の頭に移動し、旧パスワードを履歴10に格納する。
        if (!haveNull) {
            arr_pwdHisInfo[0] = new A023VO(arr_pwdHisInfo[1]);
            arr_pwdHisInfo[1] = new A023VO(arr_pwdHisInfo[2]);
            arr_pwdHisInfo[2] = new A023VO(arr_pwdHisInfo[3]);
            arr_pwdHisInfo[3] = new A023VO(arr_pwdHisInfo[4]);
            arr_pwdHisInfo[4] = new A023VO(arr_pwdHisInfo[5]);
            arr_pwdHisInfo[5] = new A023VO(arr_pwdHisInfo[6]);
            arr_pwdHisInfo[6] = new A023VO(arr_pwdHisInfo[7]);
            arr_pwdHisInfo[7] = new A023VO(arr_pwdHisInfo[8]);
            arr_pwdHisInfo[8] = new A023VO(arr_pwdHisInfo[9]);
            arr_pwdHisInfo[9] = new A023VO(DBPasswordSHA,DBPwdSetDate);
        }

        // 配列の値で、パスワード履歴を更新
        a023vo.setAnkpwdhistory1(arr_pwdHisInfo[0].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate1(arr_pwdHisInfo[0].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory2(arr_pwdHisInfo[1].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate2(arr_pwdHisInfo[1].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory3(arr_pwdHisInfo[2].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate3(arr_pwdHisInfo[2].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory4(arr_pwdHisInfo[3].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate4(arr_pwdHisInfo[3].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory5(arr_pwdHisInfo[4].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate5(arr_pwdHisInfo[4].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory6(arr_pwdHisInfo[5].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate6(arr_pwdHisInfo[5].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory7(arr_pwdHisInfo[6].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate7(arr_pwdHisInfo[6].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory8(arr_pwdHisInfo[7].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate8(arr_pwdHisInfo[7].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory9(arr_pwdHisInfo[8].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate9(arr_pwdHisInfo[8].getAnkpwdhissetdate());

        a023vo.setAnkpwdhistory10(arr_pwdHisInfo[9].getAnkpwdhis());
        a023vo.setAnkpwdhissetdate10(arr_pwdHisInfo[9].getAnkpwdhissetdate());

        //パスワード（新）を新アルゴリズムでエンコードしDB登録する。
        a023vo.setNewPwd(newPasswordSHA);

        // パスワードAESCODE
        a023vo.setAnkUserAESPwd(newPasswordAES);

        String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format( new Date());
        a023vo.setAnkPwdSetDate(simpleDateFormat);

        a023vo.setUserId(userId);
        a023dao.update(a023vo);	
        return true;
    }

    //アカウント情報照会
    @Override
    public APIResponse getAccountSettings(String userId,String ip) {

        APIResponse res = new APIResponse();
        String userid=userId;
        String accountFlag = null;
        
        if (StringUtil.isEmpty(userId))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");


        Pattern smflcregex = Pattern.compile("^[0-9]{9}$");
        Matcher smflcmatcher = smflcregex.matcher(userid);
        if (smflcmatcher.matches()) {
            // 社内ユーザー
            SSOUser ssoUser= apiAccountDao.getUserInfoBySSO(userId);

         // 社内ユーザー存在しない
            if (ssoUser == null)
                return res.setBizError(MessageConstant.ERR006);

            Account account = new Account();
            account.setLoginUserId(userId);                //ログインID
            account.setUserId(ssoUser.getContactCode());   //ユーザーID
            account.setUserName(ssoUser.getContactName()); //ログインユーザー名（漢字名・カナ名）
            account.setUserDeptName(ssoUser.getDeptName());//営業所名（漢字）
            account.setUserRights("1");                    //ＷＥＢ申込利用
            account.setUserType(APIConstant.API_USER_TYPE_INTERNAL);                     //1：社内、2：社外
            account.setStoreSmartSecondkbn("1");
            // add by wangwm 2018.11.15 大和冷機対応  Start
            account.setStoreSendRecordFlag("1"); // 書類送信履歴機能 使用可:1 使用不可:0
            // add by wangwm 2018.11.15 大和冷機対応  End
            return res.setBizSuccess(account);
        } else {

            // 社外ユーザー（ストアコードXXXの場合）
            Pattern storeregex = Pattern.compile("^[A-Z]{6}[A-Z0-9]{3}$");
            Matcher storematcher = storeregex.matcher(userid);
            // ユーザー存在しない
            if (!storematcher.matches())
                return res.setBizError(MessageConstant.ERR006);

            String storeCode = userid.substring(0,6);
            List<String> tableNameList = new ArrayList<String>();
            tableNameList.add(SystemConstant.TB_STOREMASTER);
            int tableFlag = secondService.IsDBEnale(tableNameList);
            // テーブル利用不可能能の場合
            if (tableFlag == 0)
                return res.setBizError( MessageConstant.ERR005);

            // 社外ユーザー情報
            UserInfo  userInfo=apiAccountDao.getUserInfoById(userId);
            // ユーザー存在しない
            if (userInfo == null)
                return res.setBizError( MessageConstant.ERR006);

            //パスワード入力失敗回数 >= 最大失敗回数　⇒　ログイン不可
            String maxPwdFailedCNT =  SystemConstantMessage.getPropertyString(SystemConstant.MAX_PWD_FAILED_CNT);
            if (!StringUtil.isBlank(maxPwdFailedCNT) && !"0".equals(maxPwdFailedCNT)) {
            	if (NumberUtil.toInt(userInfo.getPwdFailedcnt()) >= Integer.parseInt(maxPwdFailedCNT)) {
    				//res.setStatus("2");
    				//res.setMessageCode(MessageConstant.ERR030);
    				//res.setMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR030));
    				//return res;
            		accountFlag ="1";
            	}
            }

            //有効期限の計算
			String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format( new java.util.Date());
			Hiduke todayHiduke = new Hiduke(simpleDateFormat);
			Hiduke expireSyokiHiduke = new Hiduke(userInfo.getPwdSetDate());
			expireSyokiHiduke.addMonth(Integer.parseInt(SystemConstantPropertyUtil
					.getInstance().getPropertyString(SystemConstant.TERM_TUJYO_PWD)));

			//パスワード有効期限を超えたた
			if (todayHiduke.isAfter(expireSyokiHiduke)) {
				//res.setStatus("2");
				//res.setMessageCode(MessageConstant.ERR001);
				//res.setMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR001));
				//return res;
				accountFlag ="2";
			}
			
			//アカウント初期化チェック
			if ("0".equals(userInfo.getUserPwdInitFlg())) {
				accountFlag ="3";
			}
		    // add by ld 2018.05.15 社外契約照会対応  Start
			//契約内容一覧照会 1：利用可能、その他：利用不可
			String contractFlag = null;
			if ("0".equals(userInfo.getCanUseShiharaisyo())) {
				contractFlag ="0";
			}
		    // add by ld 2018.05.15 社外契約照会対応   End
            String userId000 = storeCode + SystemConstant.THREE_ZERO;
            UserInfo  userInfo000=apiAccountDao.getUserInfoById(userId000);
            //ユーザー存在しない
            if (userInfo000 == null)
                return res.setBizError( MessageConstant.ERR006);

            //SECONDサービス開始フラグ 1：稼動、その他：停止
            if (!"1".equals(userInfo000.getStatusSecondStarted()))
                return res.setBizError( MessageConstant.ERR005);

            StoreInfo storeInfo =apiAccountDao.getStoreInfoById(storeCode);
            // ストア存在しない
            if (storeInfo == null)
                return res.setBizError( MessageConstant.ERR026);


            //取引区分＝”９”の場合
            if ("9".equals(storeInfo.getStoreTradeType())) {
                //取引理由
                if (!"1".equals(storeInfo.getStoreCancelFlg()))
                    return res.setBizError( MessageConstant.ERR005);

            } else {
            //取引区分≠”９”の場合
                //取消日≠ブランク場合
                if (!StringUtil.isEmpty(storeInfo.getStoreCancelDate()))
                    return res.setBizError( MessageConstant.ERR005);
            }

            if(!"0".equals(storeInfo.getStoreFxFlag())
            		//IPアプリ区分 1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
					&& ("1".equals(storeInfo.getAnkIpAppKbn()) || "3".equals(storeInfo.getAnkIpAppKbn()))){
				if (StringUtil.isBlank(ip))
					return res.setBizError( MessageConstant.ERR118);
				
	    		String[] ipArray=ip.split(",");
	    		if (ipArray==null || ipArray.length<1) 
	    			return res.setBizError( MessageConstant.ERR118);
	    		
	    		String IpStrings= "";
	    		int ipCnt=0;
	    		for (String ipItem:ipArray) {
	    			if (StringUtil.isBlank(ipItem))
	    				continue;
	    			
	    			if (ipCnt ==0)
	    				IpStrings = "'"+ipItem +"'";
	    			else 
	    				IpStrings = IpStrings+",'"+ipItem +"'";
	    			ipCnt = ipCnt+1;
	    		}
	    		
	    		if (StringUtil.isBlank(IpStrings))
	    			return res.setBizError( MessageConstant.ERR118);
	    		
				UN1M058VO un1m058vo = new UN1M058VO();
				un1m058vo.setAnkIpAddress(IpStrings);
				un1m058vo.setAnkStoreKbn(storeInfo.getStoreFxFlag());
				if (!a002Service.isIPCheckByStoreKbn(un1m058vo))
	    			return res.setBizError( MessageConstant.ERR118);
			}

            Account account = new Account();

            Store store = apiCommonDao.getStoreStyles(storeInfo.getStoreCode());
            if (store != null) {
                store = Common.setStoreLeaseLoan(store);
                account.setLeaseFlag(store.getLeaseFlag());
                account.setLoanFlag(store.getLoanFlag());
            }

            account.setUserType(APIConstant.API_USER_TYPE_EXTERNAL);                 // 1：社内、2：社外
            account.setLoginUserId(userId);                    // ログインID
            account.setUserId(userInfo.getUserId());                // ユーザーID
            account.setUserName(userInfo.getUserName());            // ログインユーザー名（漢字名・カナ名）
            account.setUserRights(userInfo.getCanUseWebmousikom()); //SECONDサービス開始フラグ

            account.setStoreCode(storeInfo.getStoreCode()); // ストアコード
            account.setStoreName(storeInfo.getStoreName()); // ストア名（漢字名・カナ名）
            // modify by ld 2018.12.17 Web Smart Second対応 Start
            //account.setStoreSmartSecondkbn(storeInfo.getStoreSmartSecondKbn());
            if ("1".equals(storeInfo.getStoreSmartSecondKbn()) && "1".equals(storeInfo.getStoreWebSmartSecondKbn())) {
            	//Smart Second利用可、web Smart Second利用可
            	//スマセコとWebスマセコ は同時に利用できません。
            	return res.setBizError(MessageConstant.ERR142);
            } else if ("1".equals(storeInfo.getStoreSmartSecondKbn()) && "0".equals(storeInfo.getStoreWebSmartSecondKbn())) {
            	//Smart Second利用可、web Smart Second利用不可
            	account.setStoreSmartSecondkbn("1");
            } else if ("0".equals(storeInfo.getStoreSmartSecondKbn()) && "1".equals(storeInfo.getStoreWebSmartSecondKbn())) {
            	//Smart Second利用不可、web Smart Second利用可
            	account.setStoreSmartSecondkbn("2");
            } else if ("0".equals(storeInfo.getStoreSmartSecondKbn()) && "0".equals(storeInfo.getStoreWebSmartSecondKbn())) {
            	//Smart Second利用不可、web Smart Second不可
            	account.setStoreSmartSecondkbn("0");
            }
            // modify by ld 2018.12.17 Web Smart Second対応 End
            account.setAccountFlag(accountFlag);
            account.setStoreTradeType(storeInfo.getStoreSecondkbn()); // ＳＥＣＯＮＤ利用区分
            // add by ld 2018.05.15 社外契約照会対応  Start
            account.setContractFlag(contractFlag); // 契約内容一覧照会(1:利用できる、以外利用できない)
            // add by ld 2018.05.15 社外契約照会対応   End
            // add by wangwm 2018.11.15 大和冷機対応  Start
            account.setStoreSendRecordFlag(storeInfo.getStoreSendRecordFlag()); // 書類送信履歴機能 使用可:1 使用不可:0
            // add by wangwm 2018.11.15 大和冷機対応  End
            
            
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
    //アカウントの取扱ストア取得
    @Override
    public APIResponse getAccountStoresByMail(String mail) {
        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(mail))
            return res.setBizError( MessageConstant.ERR012,"メールアドレス");

        if (getStoreCountByMail(mail)>1)
            return res.setBizError( MessageConstant.ERR115);

        List<A002VO> accountList = getAccountListByEmail(mail);

        if (accountList==null || accountList.size()==0)
            return res.setBizError( MessageConstant.ERR006);

        Boolean isSecondPlus = false;
        for (A002VO  a002VO : accountList) {
            if ("1".equals(a002VO.getAnkAcars())) {
                isSecondPlus = true;
                break;
            }
        }

        if (isSecondPlus == false)
            return res.setBizError( MessageConstant.ERR006);

        List<AccountStore> accountStores = new ArrayList<AccountStore>();
        for (A002VO  a002VO : accountList) {
            AccountStore accountStore = new AccountStore();
            accountStore.setUserId(a002VO.getAnkUserId());
            accountStore.setStoreCode(a002VO.getAnkStrCd());
            accountStore.setStoreName(a002VO.getKnjStrNamN());
            accountStores.add(accountStore);
        }

        return res.setBizSuccess(accountStores);
    }



    //パスワード変更
    @Override
    public APIResponse putAccountPassword(String loginUserId, String oldPassword, String newPassword) throws Exception{

        APIResponse res = new APIResponse();
        
        if (StringUtil.isEmpty(loginUserId))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");
        
        if (StringUtil.isEmpty(oldPassword))
            return res.setBizError( MessageConstant.ERR012,"現在パスワード");

        if (StringUtil.isEmpty(newPassword))
            return res.setBizError( MessageConstant.ERR012,"新しいパスワード");
        
        if (!Common.checkPassword(newPassword))
            return res.setBizError( MessageConstant.ERR121);

        switch (Common.userType(loginUserId)) {
        	case APIConstant.API_USER_TYPE_INTERNAL:
        		return res.setBizError(MessageConstant.ERR120);
        	default:

            // 社外ユーザー（ストアコードXXXの場合）
            Pattern storeregex = Pattern.compile("^[A-Z]{6}[A-Z0-9]{3}$");
            Matcher storematcher = storeregex.matcher(loginUserId);
            if (storematcher.matches()){
            	//ストアコードXXXでログインした場合
            	if (!apiCommonDao.isExistExternalUser(loginUserId))
                    return res.setBizError( MessageConstant.ERR096);

            	if (!isCanChangePassword(loginUserId,oldPassword,newPassword,res))
            		return res;
            	
                changePassword(loginUserId, oldPassword, newPassword);
            	return res.setBizSuccess(null); 	
            		             
            }
            
            if (loginUserId.contains("@")) {
            	//メールでログインした場合
                //////////////////////////////////////////////////////////
                //メールで本店を検索(初期化済み)
                //SELECT DISTINCT ANKHONTENCD  
                //FROM UN1M001 T1 
                //     LEFT UN2M003 T2 ON T1.ANKUSERID like T2.ANKSTRCD || '%'
                //     LEFT UN1M001 T3 ON T1.ANKHONTENCD= T3.ANKSTRCD
                //WHERE T1.ANKEMAIL = #mail#
                //  AND T1.ANKUSERPWDINITFLG = '1'
                //  AND T1.ANKUSERDELETEFLG = '0'
                //  AND T3.ANKACARS = '1'
                List<String> hontens= apiAccountDao.getHonTenByMail(loginUserId);
                //0本店場合
                if (hontens == null || hontens.size()==0)
                	return res.setBizError( MessageConstant.ERR096);
                
                //複数本店場合
                if (hontens.size()>1) {
                	return res.setBizError( MessageConstant.ERR115);
                }

                //1件本店場合        
                //メールでユーザーIDを検索
                //SELECT ANKUSERID  
                //FROM UN1M001 T1 
                //     LEFT UN2M003 T2 ON T1.ANKUSERID like T2.ANKSTRCD || '%'
                //     LEFT UN1M001 T3 ON T1.ANKHONTENCD= T3.ANKSTRCD
                //WHERE T1.ANKEMAIL = #mail#
                //  AND T1.ANKUSERPWDINITFLG = '1'
                //  AND T1.ANKUSERDELETEFLG = '0'
                //  AND T3.ANKACARS = '1'
                List<String> userIds=apiAccountDao.getUserIdByMail(loginUserId);
                if (userIds == null || userIds.size()==0)
                	return res.setBizError( MessageConstant.ERR096);
                
                for (String userIdItem1:userIds) {
                	//パスワード変更可能チェック
                	if (!isCanChangePassword(userIdItem1,oldPassword,newPassword,res))
                		return res;
                }

                for (String userIdItem2:userIds){
                	//パスワード変更
                	changePassword(userIdItem2, oldPassword, newPassword);
                }
                return res.setBizSuccess(null);
            } 
            
            return res.setBizError( MessageConstant.ERR096);
        }

        
/////////////////////////////////////////////////////////////////        
        

    }
    //初期パスワード変更
    public APIResponse putAccountInitPassword (String loginUserId, String newPassword) throws Exception {
    	
    	APIResponse res = new APIResponse();
    	
        if (StringUtil.isEmpty(loginUserId)) {
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");
        }
        if (StringUtil.isEmpty(newPassword)) {
            return res.setBizError( MessageConstant.ERR012,"新しいパスワード");
        }
        String userId = "";
        List<String> userIdList= apiAccountDao.getUserIdByMailforInit(loginUserId);
        userId = userIdList.get(0);
        //パスワード変更
        changePassword(userId, "000000", newPassword);
        return res.setBizSuccess(null);

    }
    //パスワード忘れた
    @Override
    public APIResponse postAccountPassword(String mail, ServletContext path) throws Exception {

        APIResponse res = new APIResponse();

        if (mail == null || "".equals(mail) )
            return res.setBizError(MessageConstant.ERR012,"送信宛");

        List<String> userIds = apiAccountDao.getUserIdListByMail(mail);
        if(userIds == null ||userIds.size()==0)
            return res.setBizError(MessageConstant.ERR123);

        if(userIds.size()>1)
            return res.setBizError(MessageConstant.ERR122);

        SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
        String SystemTime = sysdate.format(new Date());
        SendPasswordResetVO resetvo = getUserMailByUserId(userIds.get(0));

        if (resetvo == null)
            return res.setBizError(MessageConstant.ERR123);

        if (!mail.equalsIgnoreCase(resetvo.getAnkeMail()))
            return res.setBizError(MessageConstant.ERR097);


        //メールの内容を設定
        String ReseUser = resetvo.getAnkUserid();
        String PasswordReseURL = "";
        PasswordReseURL    += ReseUser;
        PasswordReseURL += SystemTime;

        PasswordReseURL = PwdUtil.ConvertToHash(resetvo.getAnkUserid(),PasswordReseURL,SystemConstant.ALG_SHA256).trim();
        //URLの "+/="に"123"置換します
        if(PasswordReseURL.indexOf("+")!=-1){
            PasswordReseURL = PasswordReseURL.replace("+", "1");
        }
        if(PasswordReseURL.indexOf("/")!=-1){
            PasswordReseURL = PasswordReseURL.replace("/", "2");
        }
        if(PasswordReseURL.indexOf("=")!=-1){
            PasswordReseURL = PasswordReseURL.replace("=", "3");
        }

        String pageurl = SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.SECOND_LOGIN_URL);
        //send reset mail
        Map<String,String> map = new HashMap<String,String>();
        map.put("pwdurl", pageurl+"PasswordReset.do?id="+PasswordReseURL.trim() + ReseUser + "&m=" + mail);
        map.put("reseturl", pageurl+"SendPasswordResetL.do");

        if (MailUtil.sendMail(resetvo.getAnkeMail(), "ML000002", map, "resetPwd.ftl", path)) {
            //パスワード再設定依頼メール送信日時を更新
            resetvo.setSendEmailtime(SystemTime);
            sendPasswordResetService.updateSendEmailTime(resetvo);
            return res.setBizSuccess(null);
        } else {
            res.setStatus("1");
        }

        return res;

    }



    public APIResponse postDeviceTokenInfo(String userId,String deviceToken) {

        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(userId))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");

        if (StringUtil.isEmpty(deviceToken))
            return res.setBizError( MessageConstant.ERR012,"デバイストークン");

        if (deviceToken.getBytes().length > 256 ) {
            return res.setBizError( MessageConstant.ERR013,"デバイストークン","256");
        }

        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError( MessageConstant.ERR096);
            break;
        case APIConstant.API_USER_TYPE_EXTERNAL:
            if (!apiCommonDao.isExistExternalUser(userId))
                return res.setBizError( MessageConstant.ERR096);
            break;
        default:
            return res.setBizError( MessageConstant.ERR096);

        }

        DeviceToken apiDeviceTokenvo = new DeviceToken();

        apiDeviceTokenvo.setDeviceToken(deviceToken);
        apiDeviceTokenvo = apiAccountDao.selectDeviceTokenInfo(apiDeviceTokenvo);

        if (apiDeviceTokenvo == null ){
            apiDeviceTokenvo = new DeviceToken();
            apiDeviceTokenvo.setDeviceToken(deviceToken);
            apiDeviceTokenvo.setUserId(userId);
            apiAccountDao.insertDeviceTokenInfo(apiDeviceTokenvo);
        }else{
            apiDeviceTokenvo.setUserId(userId);
            apiAccountDao.updateDeviceTokenInfo(apiDeviceTokenvo);
        }
        return res.setBizSuccess(null);
    }
    // MOD 2018/12/12 Wangwm 大和向けカスタマイズ  Start
    @Override
    public APIResponse getAccountAuthByStoreCd(String userId, String storeCode, ServletContext context) {
    	
    	String strCmpHH = SystemConstantPropertyUtil.getInstance().getPropertyString("INVALID_TIME");
    	if(strCmpHH == null || "".equals(strCmpHH)){
    		strCmpHH = "24";
    	}
    	//無効時間をPropertyファイルに取得
        int intCmpHH = Integer.parseInt(strCmpHH);
        int intHH = Integer.parseInt(DateUtil.getNowTimeMilSec().substring(0, 2));
        int intPlusDate =0;
        if(intHH >= intCmpHH){
        	intPlusDate = 1;
        }
        
    	APIResponse res = new APIResponse();
    	String validationFlg = apiAccountDao.getAccountAuthByStoreCd(storeCode);
    	OnedayPassword onedayPassword = apiAccountDao.selectOneDayPasswordInfo(userId);
    	AossmsParameter param = new AossmsParameter();
    	if (StringUtils.isEmpty(validationFlg) || "0".equals(validationFlg)) {
    		res.setStatus("0");
    		return res;
    	} else if ("2".equals(validationFlg)) {
	        if (null != onedayPassword) {
	        	if (!onedayPassword.getLoginDate().equals(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate))) {
	        		sendMessage(userId,"update",storeCode,context);
	        		param.setResult("mailed");
	        	} 
	        	//add by wensg start
	        	else if(!"1".equals(onedayPassword.getLoginSuccessFlg()) && getValidationEffectiveFlg(onedayPassword.getLoginTime())){
	        		sendMessage(userId,"update",storeCode,context);
	        		param.setResult("mailed");
	        	}
	        	//add by wensg end
	        	else {
	        		if ("1".equals(onedayPassword.getLoginSuccessFlg())) {
	        			param.setResult("nothing");
	        		} else {
	        			param.setResult("mailed");
	        		}
	        	}
	        } else {
	        	sendMessage(userId,"insert",storeCode,context);
	        	param.setResult("mailed");
	        }
	    	res.setData(param);
    		res.setStatus("0");
    		return res;
    	} else {
        	// AOSSMS用パラメータ
        	param = new AossmsParameter();
        	String randomCount = onedayPasswordEdit(userId);
        	if (null == randomCount) {
        		if ("1".equals(onedayPassword.getLoginSuccessFlg())) {
        			param.setResult("nothing");
        		} else {
        			param.setResult("success");
        		}
        	} else {
        		String phoneNumber = apiAccountDao.getUserPhoneNumByUserId(userId);
        		APIFileUtil.sendPasswordByAossms(phoneNumber, randomCount);
        		param.setResult("success");
        	}
        	res.setData(param);
        	res.setStatus("0");
        	return res;
    	}
    }
	@Override
    public APIResponse getValidationCd(String userId,String validationCd) {

    	//無効時間をPropertyファイルに取得
    	String strCmpHH = SystemConstantPropertyUtil.getInstance().getPropertyString("INVALID_TIME");
    	if(strCmpHH == null || "".equals(strCmpHH)){
    		strCmpHH = "24";
    	}
        int intCmpHH = Integer.parseInt(strCmpHH);
        int intHH = Integer.parseInt(DateUtil.getNowTimeMilSec().substring(0, 2));
        int intPlusDate =0;
        if(intHH >= intCmpHH){
        	intPlusDate = 1;
        }
        APIResponse res = new APIResponse();
        OnedayPassword onedayPassword = apiAccountDao.selectOneDayPasswordInfo(userId);
        boolean checkFlg = false;
        if (4 == onedayPassword.getLoginErrCount()) {
        	// 外部APIの検証コードは入力された検証コードと比較
        	if (!onedayPassword.getValidationCd().equals(validationCd)) {
        		apiAccountDao.lockAccount(userId);
        		res.setDatacnt(2);
        		return res.setBizError(null);
        	} else {
        		if (!onedayPassword.getLoginDate().equals(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate))) {
            		res.setDatacnt(3);
            		return res.setBizError(null);
        		} 
        		//add by wensg start
        		else if (!"1".equals(onedayPassword.getLoginSuccessFlg()) && getValidationEffectiveFlg(onedayPassword.getLoginTime())) {
            		res.setDatacnt(4);
            		return res.setBizError(null);
        		} 
        		//add by wensg end 
        		OnedayPassword update = new OnedayPassword();
        		update.setLoginErrCount(0);
        		update.setValidationCd(validationCd);
        		apiAccountDao.resetPwdFailCnt(userId);
        		apiAccountDao.resetErrCount(userId);
            	update.setUserId(userId);
            	update.setLoginSuccessFlg("1");
            	update.setLoginDate(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate));
            	//TODO
            	update.setLoginTime(DateUtil.getNowTimeMilSec().substring(0, 4));
            	apiAccountDao.updateOnedayPasswordInfo(update);
        	}
        } else {
        	int count = onedayPassword.getLoginErrCount();
        	OnedayPassword update = new OnedayPassword();
        	if (!onedayPassword.getValidationCd().equals(validationCd)) {
        		update.setLoginErrCount(count + 1);
            	update.setUserId(userId);
            	update.setLoginSuccessFlg("0");
            	apiAccountDao.updateOnedayPasswordCount(update);
        		checkFlg = true;
        	} else {
        		if (!onedayPassword.getLoginDate().equals(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate))) {
            		res.setDatacnt(3);
            		return res.setBizError(null);
        		} 
        		//add by wensg start
        		else if (!"1".equals(onedayPassword.getLoginSuccessFlg()) && getValidationEffectiveFlg(onedayPassword.getLoginTime())) {
            		res.setDatacnt(4);
            		return res.setBizError(null);
        		} 
        		//add by wensg end 
        		update.setLoginErrCount(0);
        		update.setValidationCd(validationCd);
        		update.setLoginSuccessFlg("1");
            	update.setUserId(userId);
            	update.setLoginDate(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate));
            	//TODO
            	update.setLoginTime(DateUtil.getNowTimeMilSec().substring(0, 4));
            	apiAccountDao.updateOnedayPasswordInfo(update);
        		apiAccountDao.resetPwdFailCnt(userId);
        		apiAccountDao.resetErrCount(userId);
        	}
        }
    	if (checkFlg) {
    		res.setDatacnt(1);
    		return res.setBizError(null);
    	}
    	res.setDatacnt(0);
    return res;
    }
    
    private String onedayPasswordEdit(String userId) {
    	
    	//無効時間をPropertyファイルに取得
    	String strCmpHH = SystemConstantPropertyUtil.getInstance().getPropertyString("INVALID_TIME");
    	if(strCmpHH == null || "".equals(strCmpHH)){
    		strCmpHH = "24";
    	}
        int intCmpHH = Integer.parseInt(strCmpHH);
        int intHH = Integer.parseInt(DateUtil.getNowTimeMilSec().substring(0, 2));
        int intPlusDate =0;
        if(intHH >= intCmpHH){
        	intPlusDate = 1;
        }
        
    	String validationCode = String.valueOf((int)((Math.random()*9 + 1) * 1000));
    	OnedayPassword onedayPassword = apiAccountDao.selectOneDayPasswordInfo(userId);
    	if (null == onedayPassword) {
    		OnedayPassword insert = new OnedayPassword();
    		insert.setLoginErrCount(0);
    		insert.setValidationCd(validationCode);
        	insert.setUserId(userId);
        	insert.setLoginSuccessFlg("0");
        	insert.setLoginDate(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate));
        	//TODO
        	insert.setLoginTime(DateUtil.getNowTimeMilSec().substring(0, 4));
        	apiAccountDao.insertOnedayPasswordInfo(insert);
    	} else {
    		if (!onedayPassword.getLoginDate().equals(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate))) {
        		OnedayPassword update = new OnedayPassword();
            	update.setUserId(userId);
            	update.setLoginSuccessFlg("0");
            	update.setValidationCd(validationCode);
            	update.setLoginDate(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate));
            	//TODO
            	update.setLoginTime(DateUtil.getNowTimeMilSec().substring(0, 4));
            	apiAccountDao.updateOnedayPasswordInfo(update);
            	return validationCode;
    		} 
    		//add by wensg begin 
    		else if(!"1".equals(onedayPassword.getLoginSuccessFlg()) && getValidationEffectiveFlg(onedayPassword.getLoginTime())){
    			OnedayPassword update = new OnedayPassword();
            	update.setUserId(userId);
            	update.setLoginSuccessFlg("0");
            	update.setValidationCd(validationCode);
            	update.setLoginDate(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate));
            	//TODO
            	update.setLoginTime(DateUtil.getNowTimeMilSec().substring(0, 4));
            	apiAccountDao.updateOnedayPasswordInfo(update);
            	return validationCode;
    		}
    		//add by wensg end 
    		
    		else {
    			return null;
    		}
    	}
    	return validationCode;
    }
    
    private boolean getValidationEffectiveFlg(String loginTime) {
    	String strNowTime = DateUtil.getNowTimeMilSec().substring(0, 4);
    	int intValidationEffectiveTime = Integer.parseInt(SystemConstantPropertyUtil.getInstance().getPropertyString("VALIDATION_EFFECTIVE_TIME"));
    	Integer intervals = Integer.parseInt(strNowTime) - Integer.parseInt(loginTime.trim());
    	if((intervals - intValidationEffectiveTime) > 0){
    		  return true;
    	}
		return false;
	}
    /**
     * ショートメール送付
     * @param mailInfo
     * @param randomCount
     */
    private void sendMessage(String userId, String flg, String storeCode, ServletContext context) {
    	
    	//無効時間をPropertyファイルに取得
    	String strCmpHH = SystemConstantPropertyUtil.getInstance().getPropertyString("INVALID_TIME");
    	if(strCmpHH == null || "".equals(strCmpHH)){
    		strCmpHH = "24";
    	}
        int intCmpHH = Integer.parseInt(strCmpHH);
    	//有効期限をPropertyファイルに取得
        String minute = SystemConstantPropertyUtil.getInstance().getPropertyString("VALIDATION_EFFECTIVE_TIME");
        int intHH = Integer.parseInt(DateUtil.getNowTimeMilSec().substring(0, 2));
        int intPlusDate =0;
        if(intHH >= intCmpHH){
        	intPlusDate = 1;
        }
       	UserInfo userInfo = apiAccountDao.getUserInfoById(userId);
        int randomCount = (int)((Math.random()*9 + 1) * 1000);
		
        Map<String,String> map = new HashMap<String,String>();
        map.put("password", String.valueOf(randomCount));
	    map.put("minute", minute);
        try {
			MailUtil.sendMail(userInfo.getEmail(), MessageConstant.ML000012, map, "secondPassword.ftl", context);
		} catch (Exception e) {
			e.printStackTrace();
		}
    	if ("insert".equals(flg)) {
    		OnedayPassword insert = new OnedayPassword();
        	insert.setUserId(userId);
    		insert.setLoginErrCount(0);
    		insert.setValidationCd(String.valueOf(randomCount));
        	insert.setLoginSuccessFlg("0");
        	insert.setLoginDate(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate));
        	//TODO
        	insert.setLoginTime(DateUtil.getNowTimeMilSec().substring(0, 4));
        	apiAccountDao.insertOnedayPasswordInfo(insert);
    	} else {
    		OnedayPassword update = new OnedayPassword();
        	update.setUserId(userId);
        	update.setValidationCd(String.valueOf(randomCount));
        	update.setLoginSuccessFlg("0");
        	update.setLoginDate(DateUtil.addDay(DateUtil.getNowDate(),intPlusDate));
        	//TODO
        	update.setLoginTime(DateUtil.getNowTimeMilSec().substring(0, 4));
        	apiAccountDao.updateOnedayPasswordInfo(update);
    	}
    }
    // MOD 2018/12/12 Wangwm 大和向けカスタマイズ  End
}
