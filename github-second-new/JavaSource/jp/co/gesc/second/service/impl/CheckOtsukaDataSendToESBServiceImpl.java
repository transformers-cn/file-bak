//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.dao.SystemInfoDao;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.PcToAcosUtility;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.StringUtility;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.valueobject.CommonMasterVO;
import jp.co.gesc.second.dao.CheckOtsukaDataSendToESBDao;
import jp.co.gesc.second.service.CheckOtsukaDataSendToESBService;
import jp.co.gesc.second.valueobject.ErrorLogVo;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
import jp.co.gesc.second.valueobject.SalesISRAdminMailInfoVO;
import jp.co.gesc.second.valueobject.SendOtsukaVo;
import jp.co.gesc.second.webservice.WebserviceManager;

import jp.gecapital.schema.ei.ito.apl.AplInqOutType;
import jp.gecapital.schema.ei.ito.apl.AplRegInType;
import jp.gecapital.schema.ei.ito.apl.AplRegOutType;
import jp.gecapital.schema.ei.ito.apl.ItoBuKenInfoType;
//import jp.gecapital.www.schema.ei.ito.apl.AplInqOutType;
//import jp.gecapital.www.schema.ei.ito.apl.AplRegInType;
//import jp.gecapital.www.schema.ei.ito.apl.AplRegOutType;
//import jp.gecapital.www.schema.ei.ito.apl.ItoBuKenInfoType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplPService.ESBAplPPortType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplPService.ESBAplPService;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplPService.ESBAplPServiceLocator;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplPortType;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplService;
//import jp.gecapital.www.wsdl.ei.ito.ESBAplService.ESBAplServiceLocator;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.params.ConnRoutePNames;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.util.EntityUtils;

import com.ibm.ws.webservices.engine.client.Stub;


/**
*
* File Name: CheckOtsukaDataSendToESBServiceImpl.java (大塚のデータをチェックした後で、ESBへ送信する)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2013/03/21		WANGSHUAI		与信依頼データＥＳＢ送信処理
*	3.0		2013/05/21		Jiangmq			SBK:0009900015 整合性チェックのメール送信修正
*	4.0		2013/05/23		Jiangmq			SBK:0009900017 法人名ｶﾅの全角半角変換修正
*	5.0		2013/05/24		Jiangmq			SBK:0009900020 申込者氏名カナＥＳＢ送信編集
*	6.0		2013/06/06		Jiangmq			SBK:0009900023 既存申込チェック
*	7.0		2015/08/10		ShanYi			WebService 
**/
public class CheckOtsukaDataSendToESBServiceImpl extends BaseBusinessServiceImpl implements CheckOtsukaDataSendToESBService {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();		
	
	private CheckOtsukaDataSendToESBDao sendToESBDao;
	//Add 20150810 start.
	private WebserviceManager webserviceManager;
	//Add 20150810 end.
	public void setSendToESBDao(CheckOtsukaDataSendToESBDao sendToESBDao) {
		this.sendToESBDao = sendToESBDao;
	}
	
	public CheckOtsukaDataSendToESBDao getSendToESBDao() {
		return this.sendToESBDao;
	}

	private SystemInfoDao systemInfoDao;
	public SystemInfoDao getSystemInfoDao() {
		return systemInfoDao;
	}

	public void setSystemInfoDao(SystemInfoDao systemInfoDao) {
		this.systemInfoDao = systemInfoDao;
	}

	/**
	 * 申込データチェック
	 * <br>
	 * @param vo
	 * @return
	 */
	public boolean checkOtsukaRequestData(GetDataFromOtsukaVo vo, List<String> errorMessages) throws Exception {
		logger.info("going into " + className + ".checkOtsukaRequestData");
		logger.info("申込データ整合性チェック Start");
		boolean checkFlg = true;
		
		//ADD 2013/06/06 Jiangmq SBK:0009900023 既存申込チェック Start
		if (!StringUtil.isEmpty(vo.getTelno()) && !StringUtil.isEmpty(vo.getAnkhinban1())) {
			// 検索条件を編集する
			// 電話番号
			vo.setSelectkey2(vo.getTelno().replaceAll("-", SystemConstant.STRING_BLANK));
			
			// SECOND品番上3桁
			String[] itomodel_cd = new String[2];
			
			if (vo.getAnkhinban1().length() >= 3) {
				itomodel_cd[0] = vo.getAnkhinban1().substring(0, 3);
			}
			
			if (StringUtil.nullToBlank(vo.getAnkhinban2()).length() >= 3) {
				itomodel_cd[1] = vo.getAnkhinban2().substring(0, 3);
			}
			
			vo.setItomodel_cd(itomodel_cd);
			
			String existAplNo = isExistInITO(vo);
			
			if (!StringUtil.isEmpty(StringUtil.nullToBlank(existAplNo))) {
				checkFlg = false;
				logger.error("この申込と同じ案件と思われる申込が既にITO内に存在します。整理番号：" + StringUtil.nullToBlank(existAplNo));
				errorMessages.add("この申込と同じ案件と思われる申込が既にITO内に存在します。整理番号：" + StringUtil.nullToBlank(existAplNo));
				return checkFlg;
			}
		}
		//ADD 2013/06/06 Jiangmq SBK:0009900023 既存申込チェック End
		
		/*
		 * 項目名: 調査依頼管理№
		 * 項目ID: IRAINO
		 * チェック内容:大塚商会申込情報テーブルに該当調査依頼管理Noのレコードが2件以上の場合
		 * メッセージ:同じ与信依頼管理Noのデータです。
		 */
		logger.info("調査依頼管理№=[" + vo.getIraino() + "]");
		if(!StringUtil.isEmpty(vo.getIraino())) {
			List iraiNos = sendToESBDao.getOtsukaRequestByIraiNo(vo.getIraino());
			if(iraiNos.size() >= 2) {
				if(checkFlg) checkFlg = false;
				logger.error("同じ与信依頼管理Noのデータです。");
				errorMessages.add("同じ与信依頼管理Noのデータです。");
			}
		}
		
		logger.info("初回依頼管理№=[" + vo.getLastiraino() + "]");
		/*
		 * 項目名: 初回依頼管理№
		 * 項目ID: LASTIRAINO
		 * チェック内容:変更区分=2変更、且つ　初回依頼管理No<>null　の場合
		 * メッセージ:変更申込です。申込内容変更をお願いします。
		 */
		if(SystemConstant.HENKOUSN_MODIFY.equals(vo.getHenkousn()) && !StringUtil.isEmpty(vo.getLastiraino())) {
			if(checkFlg) checkFlg = false;
			logger.error("変更申込です。申込内容変更をお願いします。");
			errorMessages.add("変更申込です。申込内容変更をお願いします。");
		}
		
		/*
		 * 項目名: 初回依頼管理№
		 * 項目ID: LASTIRAINO
		 * チェック内容:変更区分がnull　且つ　「初回依頼管理№」<>null　の場合
		 * メッセージ:変更申込です。申込内容変更をお願いします。
		 */
		if(StringUtil.isEmpty(vo.getHenkousn()) && !StringUtil.isEmpty(vo.getLastiraino())) {
			if(checkFlg) checkFlg = false;
			logger.error("変更申込です。申込内容変更をお願いします。");
			errorMessages.add("変更申込です。申込内容変更をお願いします。");
		}
		
		logger.info("整理番号=[" + vo.getSeirino() + "]");
		/*
		 * 項目名: 初回依頼管理№
		 * 項目ID: LASTIRAINO
		 * チェック内容:変更区分<>1新規、且つ　初回依頼管理No<>null　且つ　整理番号=null　の場合
		 * メッセージ:変更申込ですが、初回依頼管理Noに該当するITO申込が取得できません。
		 */
		if(!SystemConstant.HENKOUSN_CREATE.equals(vo.getHenkousn()) && !StringUtil.isEmpty(vo.getLastiraino()) && StringUtil.isEmpty(vo.getSeirino())) {
			if(checkFlg) checkFlg = false;
			logger.error("変更申込ですが、初回依頼管理Noに該当するITO申込が取得できません。");
			errorMessages.add("変更申込ですが、初回依頼管理Noに該当するITO申込が取得できません。");
		}
		
		logger.info("変更区分=[" + vo.getHenkousn() + "]");
		/*
		 * 項目名: 変更区分
		 * 項目ID: HENKOUSN
		 * チェック内容:変更区分の値ある場合、変更区分≠「1」、「2」新規、変更
		 * メッセージ:変更区分が新規、変更以外の異常な値です。
		 */
		if(!StringUtil.isEmpty(vo.getHenkousn()) && !SystemConstant.HENKOUSN_CREATE.equals(vo.getHenkousn()) && !SystemConstant.HENKOUSN_MODIFY.equals(vo.getHenkousn())) {
			if(checkFlg) checkFlg = false;
			logger.error("変更区分が新規、変更以外の異常な値です。");
			errorMessages.add("変更区分が新規、変更以外の異常な値です。");
		}
		
		logger.info("店課コード=[" + vo.getVenddeptcd() + "]");
		/*
		 * 項目名: 店課コード
		 * 項目ID: VENDDEPTCD
		 * チェック内容:店課コードがnull
		 * メッセージ:店課が指定されていません。
		 */
		if(StringUtil.isEmpty(vo.getVenddeptcd())) {
			if(checkFlg) checkFlg = false;
			logger.error("店課が指定されていません。");
			errorMessages.add("店課が指定されていません。");
		}
		
		logger.info("ストアコード=[" + vo.getAnkstrcd() + "]");
		/*
		 * 項目名: ストアコード
		 * 項目ID: ANKSTRCD
		 * チェック内容:ストアコードがnull（店課コードは「店課マスタ」には存在しない）
		 * メッセージ:店課がSECONDのストアとマッピングできません。
		 */
		if(StringUtil.isEmpty(vo.getAnkstrcd())) {
			if(checkFlg) checkFlg = false;
			logger.error("店課がSECOND PLUSのストアとマッピングできません。");
			errorMessages.add("店課がSECOND PLUSのストアとマッピングできません。");
		}
		
		logger.info("担当者名（漢字=[" + vo.getVendtantonm() + "]");
		/*
		 * 項目名: 担当者名（漢字
		 * 項目ID: VENDTANTONM
		 * チェック内容:担当者名（漢字がnull
		 * メッセージ:担当者（漢字）が入力されていません。
		 */
		if(StringUtil.isEmpty(vo.getVendtantonm())) {
			if(checkFlg) checkFlg = false;
			logger.error("担当者（漢字）が入力されていません。");
			errorMessages.add("担当者（漢字）が入力されていません。");
		}
		/*
		 * 項目名: 担当者名（漢字
		 * 項目ID: VENDTANTONM
		 * チェック内容:半角文字含むの場合
		 * メッセージ:担当者名（漢字）に半角文字が混在しています。
		 */
		if(!StringCheck.isANKCheck2(vo.getVendtantonm())) {
			if(checkFlg) checkFlg = false;
			logger.error("担当者名（漢字）に半角文字が混在しています。");
			errorMessages.add("担当者名（漢字）に半角文字が混在しています。");
		}
		
		logger.info("契約区分=[" + vo.getKeiyakukbn() + "]");
		/*
		 * 項目名: 契約区分(1リース　２割賦)
		 * 項目ID: KEIYAKUKBN
		 * チェック内容:契約区分≠「1」リース
		 * メッセージ:契約区分はリースではありません。
		 */
		if(!SystemConstant.KEIYAKUKBN_OTSUKA_LEASE.equals(vo.getKeiyakukbn())) {
			if(checkFlg) checkFlg = false;
			logger.error("契約区分がリースではありません。");
			errorMessages.add("契約区分がリースではありません。");
		}
		
		logger.info("リース料（月額）=[" + vo.getMonlamt() + "]");
		/*
		 * 項目名: リース料（月額）
		 * 項目ID: MONLAMT
		 * チェック内容:リース料（月額）は10桁以上で入力された
		 * メッセージ:リース料（月額）に10桁以上の値が設定されています。
		 */
		if(!StringUtil.isEmpty(vo.getMonlamt()) && vo.getMonlamt().length() > 10) {
			if(checkFlg) checkFlg = false;
			logger.error("リース料（月額）に10桁以上の値が設定されています。");
			errorMessages.add("リース料（月額）に10桁以上の値が設定されています。");
		}
		
		logger.info("購入額（物件価格）=[" + vo.getVendamt() + "]");
		/*
		 * 項目名: 購入額（物件価格）
		 * 項目ID: VENDAMT
		 * チェック内容:購入額（物件価格）は10桁以上で入力された
		 * メッセージ:物件価格合計（税抜）に10桁以上の値が設定されています。
		 */
		if(!StringUtil.isEmpty(vo.getVendamt()) && vo.getVendamt().length() > 10) {
			if(checkFlg) checkFlg = false;
			logger.error("物件価格合計（税抜）に10桁以上の値が設定されています。");
			errorMessages.add("物件価格合計（税抜）に10桁以上の値が設定されています。");
		}
		
		/*
		 * 項目名: リース料（月額）		購入額（物件価格）
		 * 項目ID: MONLAMT				VENDAMT
		 * チェック内容:リース料（月額）か購入額（物件価格）の両方は入力されない
		 * メッセージ:リース料（月額）と購入額（物件価格）が、どちらも設定されていません。
		 */
		if(StringUtil.isEmpty(vo.getMonlamt()) && StringUtil.isEmpty(vo.getVendamt())) {
			if(checkFlg) checkFlg = false;
			logger.error("リース料（月額）と購入額（物件価格）が、どちらも設定されていません。");
			errorMessages.add("リース料（月額）と購入額（物件価格）が、どちらも設定されていません。");
		}
		
		logger.info("物件種類=[" + vo.getBukkentype() + "]");
		/*
		 * 項目名: 物件種類
		 * 項目ID: BUKKENTYPE
		 * チェック内容:物件種類がnull
		 * メッセージ:物件種類が設定されていません。
		 */
		if(StringUtil.isEmpty(vo.getBukkentype())) {
			if(checkFlg) checkFlg = false;
			logger.error("物件種類が設定されていません。");
			errorMessages.add("物件種類が設定されていません。");
		}
		
		logger.info("ＩＴＯ機種コード=[" + vo.getAnkhinban1() + "]");
		/*
		 * 項目名: ＩＴＯ機種コード
		 * 項目ID: ANKHINBAN2
		 * チェック内容:ＩＴＯ機種コードがnull（物件種類は「物件マスタ」には存在しない）
		 * メッセージ:物件種類をSECONDの物件種類とマッピングできません。
		 */
		if(StringUtil.isEmpty(vo.getAnkhinban1())) {
			if(checkFlg) checkFlg = false;
			logger.error("物件種類をSECONDの物件種類とマッピングできません。");
			errorMessages.add("物件種類をSECOND PLUSの物件種類とマッピングできません。");
		}
		
		logger.info("契約先法人格=[" + vo.getHoujinkaku() + "]");
		/*
		 * 項目名: 契約先法人格
		 * 項目ID: HOUJINKAKU
		 * チェック内容:契約先法人格がnull
		 * メッセージ:契約先法人格が入力されていません。
		 */
		if(StringUtil.isEmpty(vo.getHoujinkaku())) {
			if(checkFlg) checkFlg = false;
			logger.error("契約先法人格が入力されていません。");
			errorMessages.add("契約先法人格が入力されていません。");
		}
		
		logger.info("SECOND法人格=[" + vo.getSecondhoujin() + "]");
		/*
		 * 項目名: SECOND法人格
		 * 項目ID: SECONDHOUJIN
		 * チェック内容:SECOND法人格がnull（契約先法人格は「法人格マスタ」には存在しない）
		 * メッセージ:契約先法人格をSECONDの法人格マスタとマッピングできません。
		 */
		if(StringUtil.isEmpty(vo.getSecondhoujin())) {
			if(checkFlg) checkFlg = false;
			logger.error("契約先法人格をSECOND PLUSの法人格マスタとマッピングできません。");
			errorMessages.add("契約先法人格をSECOND PLUSの法人格マスタとマッピングできません。");
		}
		
		logger.info("郵便番号=[" + vo.getZipcd() + "]");
		/*
		 * 項目名: 郵便番号
		 * 項目ID: ZIPCD
		 * チェック内容:郵便番号がｎｕｌｌ（住所が未入力）
		 * メッセージ:郵便番号が設定されていません。
		 */
		if(StringUtil.isEmpty(vo.getZipcd())) {
			if(checkFlg) checkFlg = false;
			logger.error("郵便番号が設定されていません。");
			errorMessages.add("郵便番号が設定されていません。");
		}
		
		/*
		 * 項目名: 郵便番号
		 * 項目ID: ZIPCD
		 * チェック内容:郵便番号より住所マスタに存在しない場合
		 * メッセージ:郵便番号が正しくありません。
		 */
		if(!StringUtil.isEmpty(vo.getZipcd())) {
			int jyuusyo = this.sendToESBDao.countZipList(vo.getZipcd());
			if(jyuusyo == 0) {
				if(checkFlg) checkFlg = false;
				logger.error("郵便番号が正しくありません。");
				errorMessages.add("郵便番号が正しくありません。");
			}
		}
		
		logger.info("市区コード=[" + vo.getShikucd() + "]");
		/*
		 * 項目名: 市区コード
		 * 項目ID: SHIKUCD
		 * チェック内容:市区コードがnull
		 * メッセージ:郵便番号から市区コードを取得できません。
		 */
		if(StringUtil.isEmpty(vo.getShikucd())) {
			if(checkFlg) checkFlg = false;
			logger.error("郵便番号から市区コードを取得できません。");
			errorMessages.add("郵便番号から市区コードを取得できません。");
		}
		
		logger.info("リース期間=[" + vo.getContmons() + "]");
		/*
		 * 項目名: リース期間
		 * 項目ID: CONTMONS
		 * チェック内容:リース期間がnull
		 * メッセージ:リース期間が入力されていません。
		 */
		if(StringUtil.isEmpty(vo.getContmons())) {
			if(checkFlg) checkFlg = false;
			logger.error("リース期間が入力されていません。");
			errorMessages.add("リース期間が入力されていません。");
		} else {
			/*
			 * 項目名: リース期間 * 12
			 * 項目ID: CONTMONS
			 * チェック内容:リース期間は9以上で入力された
			 * メッセージ:リース期間に9年以上の値が入力されています。
			 */
			try {
				int contmons = Integer.parseInt(vo.getContmons()) * 12;
				if(contmons > 108) {
					if(checkFlg) checkFlg = false;
					logger.error("リース期間に9年以上の値が入力されています。");
					errorMessages.add("リース期間に9年以上の値が入力されています。");
				}
			} catch (Exception e) {
				if(checkFlg) checkFlg = false;
				logger.error("リース期間に9年以上の値が入力されています。");
				errorMessages.add("リース期間に9年以上の値が入力されています。");
			}
		}
		
		logger.info("契約先名（法人格除く）=[" + vo.getChosanm() + "]");
		/*
		 * 項目名: 契約先名（法人格除く）
		 * 項目ID: CHOSANM
		 * チェック内容:契約先名（法人格除く）がnull
		 * メッセージ:契約先名（法人格除く）が入力されていません。
		 */
		if(StringUtil.isEmpty(vo.getChosanm())) {
			if(checkFlg) checkFlg = false;
			logger.error("契約先名（法人格除く）が入力されていません。");
			errorMessages.add("契約先名（法人格除く）が入力されていません。");
		}
		/*
		 * 項目名: 契約先名（法人格除く）
		 * 項目ID: CHOSANM
		 * チェック内容: ・契約先名（法人格除く）に利用できない文字を入力された
		 * メッセージ: 契約先名（法人格除く）に利用できない文字が入力されています。
		 */
		if(!StringCheck.isANKCheck2(vo.getChosanm())) {
			if(checkFlg) checkFlg = false;
			logger.error("契約先名（法人格除く）に利用できない文字が入力されています。");
			errorMessages.add("契約先名（法人格除く）に利用できない文字が入力されています。");
		}
		
		logger.info("契約先名（法人格除く・カナ）=[" + vo.getChosanmkn() + "]");
		/*
		 * 項目名: 契約先名（法人格除く・カナ）
		 * 項目ID: CHOSANMKN
		 * チェック内容:契約先名（法人格除く・カナ）がnull
		 * メッセージ:契約先名（法人格除く・カナ）が入力されていません。
		 */
		if(StringUtil.isEmpty(vo.getChosanmkn())) {
			if(checkFlg) checkFlg = false;
			logger.error("契約先名（法人格除く・カナ）が入力されていません。");
			errorMessages.add("契約先名（法人格除く・カナ）が入力されていません。");
		}
		/*
		 * 項目名: 契約先名（法人格除く・カナ）
		 * 項目ID: CHOSANMKN
		 * チェック内容:契約先名（法人格除く・カナ）に利用できない文字が入力された(全半角)
		 * メッセージ: 契約先名（法人格除く・カナ）に利用できない文字が入力されています。
		 */
		if(!StringCheck.isANKCheck2(vo.getChosanmkn())) {
			if(checkFlg) checkFlg = false;
			logger.error("契約先名（法人格除く・カナ）に利用できない文字が入力されています。");
			errorMessages.add("契約先名（法人格除く・カナ）に利用できない文字が入力されています。");
		}
		
		logger.info("市区町村以下名（漢字）=[" + vo.getAddrikanm() + "]");
		/*
		 * 項目名: 市区町村以下名（漢字）
		 * 項目ID: ADDRIKANM
		 * チェック内容:市区町村以下名（漢字）がnull
		 * メッセージ:市区町村以下名（漢字）が入力されていません。
		 */
		if(StringUtil.isEmpty(vo.getAddrikanm())) {
			if(checkFlg) checkFlg = false;
			logger.error("市区町村以下名（漢字）が入力されていません。");
			errorMessages.add("市区町村以下名（漢字）が入力されていません。");
		}
		/*
		 * 項目名: 市区町村以下名（漢字）
		 * 項目ID: ADDRIKANM
		 * チェック内容:住所に利用できない文字を入力された
		 * メッセージ:市区町村以下名（漢字）に利用できない文字が入力されています。
		 */
		if(!StringCheck.isANKCheck2(vo.getAddrikanm())) {
			if(checkFlg) checkFlg = false;
			logger.error("市区町村以下名（漢字）に利用できない文字が入力されています。");
			errorMessages.add("市区町村以下名（漢字）に利用できない文字が入力されています。");
		}
		
		logger.info("電話番号=[" + vo.getTelno() + "]");
		/*
		 * 項目名: 電話番号
		 * 項目ID: TELNO
		 * チェック内容:電話番号がnull
		 * メッセージ: 電話番号が指定されていません。
		 */
		if(StringUtil.isEmpty(vo.getTelno())) {
			if(checkFlg) checkFlg = false;
			logger.error("電話番号が設定されていません。");
			errorMessages.add("電話番号が設定されていません。");
		}
		/*
		 * 項目名: 電話番号
		 * 項目ID: TELNO
		 * チェック内容: 
		 * 				・電話番号に-、数字以外の文字が有る場合はエラー
		 * 				・電話番号が-を除き数字の桁数　≠　10、11の場合はエラー
		 * 				・-(長音）でないこと。
		 * 				・-を含めて16桁を超えないこと。
		 * メッセージ: 電話番号の内容に異常があります。
		 */
		if(!StringUtil.isUnderLength(vo.getTelno(), 16)) {
			// -を含めて16桁を超えないこと。
			if(checkFlg) checkFlg = false;
			logger.error("電話番号の内容に異常があります。");
			errorMessages.add("電話番号の内容に異常があります。");
		} else {
			// -を含めて16桁を超えること。
			if(vo.getTelno().indexOf("-") == -1) {
				// -(長音）でないこと。
				if(checkFlg) checkFlg = false;
				logger.error("電話番号の内容に異常があります。");
				errorMessages.add("電話番号の内容に異常があります。");
			} else {
				String temp = vo.getTelno();
				temp = temp.replace("-", "");
				for(int i = 0; i < 10; i++) {
					temp = temp.replace(i + "", "");
				}
				if(temp.length() != 0) {
					// 電話番号に-、数字以外の文字が有る場合
					if(checkFlg) checkFlg = false;
					logger.error("電話番号の内容に異常があります。");
					errorMessages.add("電話番号の内容に異常があります。");
				} else {
					temp = vo.getTelno();
					temp = temp.replace("-", "");
					if(temp.length() != 10 && temp.length() != 11) {
						// 電話番号が-を除き数字の桁数　≠　10、11の場合
						if(checkFlg) checkFlg = false;
						logger.error("電話番号の内容に異常があります。");
						errorMessages.add("電話番号の内容に異常があります。");
					}
				}
			}
		}
		
		logger.info("TDB企業番号=[" + vo.getKigyono() + "]");
		/*
		 * 項目名: TDB企業番号
		 * 項目ID: KIGYONO
		 * チェック内容:数字ではない場合
		 * メッセージ:TDB企業番号が半角数字ではありません。
		 */
		if(!StringUtil.isEmpty(vo.getKigyono())) {
			try {
				Long.parseLong(vo.getKigyono());
			} catch (Exception e) {
				if(checkFlg) checkFlg = false;
				logger.error("TDB企業番号が半角数字ではありません。");
				errorMessages.add("TDB企業番号が半角数字ではありません。");
			}
		}
		
		logger.info("物件名=[" + vo.getBukkennm() + "]");
		/*
		 * 項目名: 物件名
		 * 項目ID: BUKKENNM
		 * チェック内容:半角文字含むの場合、
		 * メッセージ:物件名に半角文字が混在しています。
		 */
		if(!StringCheck.isANKCheck2(vo.getBukkennm())) {
			if(checkFlg) checkFlg = false;
			logger.error("物件名に半角文字が混在しています。");
			errorMessages.add("物件名に半角文字が混在しています。");
		}
		logger.info("申込データ整合性チェック End");
		logger.info("going out " + className + ".checkOtsukaRequestData");
		return checkFlg;
	}
	//ADD BY WANGSHUAI 20130321 FOR 与信依頼データＥＳＢ送信処理 START
	/**
	 * ESB送信フラグを更新する
	 * <br>
	 * @param vo
	 * @return
	 */
	public boolean updateSendEsbFLG(GetDataFromOtsukaVo vo) throws Exception {
		logger.info("going into " + className + ".updateSendEsbFLG");
		int result = this.sendToESBDao.updateOtsukaSendEsbFLG(vo);
		logger.info("going out " + className + ".updateSendEsbFLG");
		return result == 1;
	}
	//ADD BY WANGSHUAI 20130321 FOR 与信依頼データＥＳＢ送信処理 END
	/**
	 * エラーフラグを更新する
	 * <br>
	 * @param vo
	 * @return
	 */
	public boolean updateFlag(GetDataFromOtsukaVo vo) throws Exception {
		logger.info("going into " + className + ".updateFlag");
		int result = this.sendToESBDao.updateOtsukaFlag(vo);
		logger.info("going out " + className + ".updateFlag");
		return result == 1;
	}

	/**
	 * 与信依頼受信チェック失敗の時、運用管理者へこのメールを発信する
	 * <br>
	 * @param vo
	 * @param errorMessages
	 */
	public void sendMailToManager(GetDataFromOtsukaVo vo, List<String> errorMessages, String mailContentTitle, String mailSubject){
		logger.info("going into " + className + ".sendMailToManager");
		MailInfo mailInfo = new MailInfo();
		// 差出人のメールアドレス
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString("MAIL_FROM"));
		// "与信調査依頼データESBへ送信失敗（管理No."　+　調査依頼管理№　+　"）"
		mailInfo.setSubject(mailSubject + "（管理No．："+ vo.getIraino() + "）");
		mailInfo.setContent(this.getEmailContent(vo, errorMessages, mailContentTitle));
		
		// 運用管理者のメールアドレス
		List adminMailAddrList = systemInfoDao.getCommonInfoFromCommonMaster(SystemConstant.INFOTYPE_ADMIN_OTSUKA);
		if (adminMailAddrList != null && adminMailAddrList.size() > 0) {
			for (int index = 0; index < adminMailAddrList.size(); index ++) {
				CommonMasterVO commonMasterVO = (CommonMasterVO)adminMailAddrList.get(index);
				mailInfo.setTo(StringUtil.nullToBlank(commonMasterVO.getParamenter1()));
				
				this.logger.debug("IT運用管理者メールのFrom：" +mailInfo.getFrom());
				this.logger.info("IT運用管理者メールのTo：" +mailInfo.getTo());
				this.logger.debug("IT運用管理者メールのSubject：" +mailInfo.getSubject());
				this.logger.debug("IT運用管理者メールのContent：" +mailInfo.getContent());
				try {
					SendMail.sendMail(mailInfo);
					logger.info("IT運用管理者へのメールを発信成功");
				} catch (Exception e) {
					e.printStackTrace();
					logger.error("IT運用管理者へのメールを発信失敗： " + e.getMessage());
				}
			}
		}

		logger.info("going out " + className + ".sendMailToManager");
	}
	
	/**
	 * メールの内容を作成する
	 * <br>
	 * @param vo
	 * @return
	 */
	private String getEmailContent(GetDataFromOtsukaVo vo, List<String> errorMessages, String mailContentTitle) {
		//メールの表示
		this.logger.debug("メールの店課コード：[" + vo.getVenddeptcd() + "]");
		this.logger.debug("メールの店課名：[" + vo.getVenddeptnm() + "]");
		this.logger.debug("メールの担当者名（漢字：[" + vo.getVendtantonm() + "]");
		this.logger.debug("メールの担当者カナ：[" + vo.getVendtantonmkn() + "]");
		this.logger.debug("メールの担当者TEL：[" + vo.getVendtelno() + "]");
		this.logger.debug("メールの担当者FAX：[" + vo.getVendfaxno() + "]");
		this.logger.debug("メールの法人個人区分：[" + vo.getHojinid() + "]");
		this.logger.debug("メールの法人格前後区分：[" + vo.getMaeatokbn() + "]");
		this.logger.debug("メールの契約先法人格：[" + vo.getHoujinkaku() + "]");
		this.logger.debug("メールの契約先名（法人格除く）：[" + vo.getChosanm() + "]");
		this.logger.debug("メールの契約先カナ名：[" + vo.getChosanmkn() + "]");
		this.logger.debug("メールの調査依頼管理№：[" + vo.getIraino() + "]");
		this.logger.debug("メールの郵便番号：[" + vo.getZipcd() + "]");
		this.logger.debug("メールのTDB企業番号：[" + vo.getKigyono() + "]");
		this.logger.debug("メールの都道府県漢字地名：[" + vo.getSetchiaddrikanm() + "]");
		this.logger.debug("メールの電話番号：[" + vo.getTelno() + "]");
		this.logger.debug("メールの業種名：[" + vo.getGyoshunm() + "]");
		this.logger.debug("メールの業歴：[" + vo.getGyorekiyears() + "]");
		this.logger.debug("メールの設立年月：[" + vo.getSetsuritsudt() + "]");
		this.logger.debug("メールの従業員数：[" + vo.getEmployee() + "]");
		this.logger.debug("メールの計算指定区分：[" + vo.getCalckbn() + "]");
		this.logger.debug("メールのリース料（月額）：[" + vo.getMonlamt() + "]");
		this.logger.debug("メールの購入額（物件価格）：[" + vo.getVendamt() + "]");
		this.logger.debug("メールのリース期間：[" + vo.getContmons() + "]");
		this.logger.debug("メールの物件種類：[" + vo.getBukkentype() + "]");
		this.logger.debug("メールの物件名：[" + vo.getBukkennm() + "]");
		this.logger.debug("メールの新しい変更区分：[" + vo.getIraiShinki() + "]");
		this.logger.debug("メールの整理番号：[" + vo.getSeirino() + "]");
		//sendmailbody
		StringBuffer sbuffer = new StringBuffer();
		sbuffer.append("いつもお世話になっております。");
		sbuffer.append("\n");
		sbuffer.append("\n");
		sbuffer.append(mailContentTitle);
		sbuffer.append("\n");
		sbuffer.append("\n");
		for (int index = 0 ; index < errorMessages.size(); index ++) {
			sbuffer.append("【" + errorMessages.get(index) + "】");
			sbuffer.append("\n");
		}
		sbuffer.append("*******************************　与信調査依頼　************************************");
		// 変更区分が1の場合"新規"、2の場合、"変更"	UN1M013_HENKOUSN
		String henkouKubun = "";
		if("1".equals(vo.getIraiShinki())) {
			henkouKubun = "新規";
		} else {
			henkouKubun = "変更";
		}
		sbuffer.append("\n");
		sbuffer.append("変更区分：" + henkouKubun);
		sbuffer.append("\n");
		// 整理番号の値がある場合、整理番号を表示	UN1M013_SEIRINO
		if(!StringUtil.isEmpty(vo.getSeirino())) {
			sbuffer.append("整理番号：" + vo.getSeirino());
		}
		sbuffer.append("\n");
		sbuffer.append("\n");
		// 固定："株式会社大塚商会"
		sbuffer.append("株式会社大塚商会");
		sbuffer.append("\n");
		// 店課コード
		sbuffer.append("店課コード：" + vo.getVenddeptcd());
		sbuffer.append("\n");
		// 店課名
		sbuffer.append("部課名　　：" + vo.getVenddeptnm());
		sbuffer.append("\n");
		// 担当者名（漢字
		sbuffer.append("担当者　　：" + vo.getVendtantonm());
		sbuffer.append("\n");
		// 担当者カナ
		sbuffer.append("担当者カナ：" + vo.getVendtantonmkn());
		sbuffer.append("\n");
		// 担当者名TEL
		sbuffer.append("TEL：" + vo.getVendtelno());
		sbuffer.append("\n");
		// 担当者FAX
		sbuffer.append("FAX：" + vo.getVendfaxno());
		sbuffer.append("\n");
		sbuffer.append("\n");
		sbuffer.append("【契約先情報】：");
		if (SystemConstant.HOJIN_KOJIN_KUBUN_HOJIN.equals(vo.getHojinid())) {
			sbuffer.append("法人");
		} else if (SystemConstant.HOJIN_KOJIN_KUBUN_KOJIN.equals(vo.getHojinid())) {
			sbuffer.append("個人");
		} else {
			sbuffer.append("その他:" + vo.getHojinid());
		}
		sbuffer.append("\n");
		// 法人格
		String houjin = "";
		//MOD 2013/05/21 Jiangmq SBK:0009900015 整合性チェックのメール送信修正 法人格が「--------------」の場合、メールに法人格を表示しない Start
		// 契約先法人格
		String houjinkaku = vo.getHoujinkaku();
		if ("--------------".equals(houjinkaku)) {
			houjinkaku = SystemConstant.STRING_BLANK;
		}
		if("1".equals(vo.getMaeatokbn())) {
			// 法人格前後区分が1の場合
			// 契約先法人格　+　契約先名（法人格除く）
			houjin = houjinkaku + vo.getChosanm();
		} else if("2".equals(vo.getMaeatokbn())) {
			// 法人格前後区分が2の場合
			// 契約先名（法人格除く）　+　契約先法人格
			houjin = vo.getChosanm() + houjinkaku;
		}
		//MOD 2013/05/21 Jiangmq SBK:0009900015 整合性チェックのメール送信修正 法人格が「--------------」の場合、メールに法人格を表示しない End
		sbuffer.append("契約先　　　：" + houjin);
		sbuffer.append("          ");
		// 調査依頼管理№
		sbuffer.append("管理No.：" + vo.getIraino());
		sbuffer.append("\n");
		// 契約先カナ名
		sbuffer.append("契約先カナ名：" + vo.getChosanmkn());
		sbuffer.append("\n");
		// 郵便番号（前3桁）+"-"+郵便番号（後4桁）
		String mailZip = "";
		if(!StringUtil.isEmpty(vo.getZipcd()) && vo.getZipcd().length() > 3) {
			mailZip = vo.getZipcd().substring(0, 3) + "-" + vo.getZipcd().substring(3);
		}
		sbuffer.append("郵便番号　　：" + mailZip);
		sbuffer.append("          ");
		// TDB企業番号
		sbuffer.append("企業情報：" + vo.getKigyono());
		sbuffer.append("\n");
		// 郵便番号より住所マスタから検索した漢字名　+　市区町村以下名
		sbuffer.append("住所　　　　：" + StringUtil.nullToBlank(vo.getSetchiaddrikanm()));
		sbuffer.append("\n");
		// 電話番号
		sbuffer.append("電話番号　　：" + vo.getTelno());
		sbuffer.append("\n");
		// 業種名
		sbuffer.append("業種　　　　：" + vo.getGyoshunm());
		sbuffer.append("     ");
		// 業歴　+　"年"　（値がない場合、"年"も表示しません）
		String gyorekiyears = StringUtil.isEmpty(vo.getGyorekiyears()) ? "" : (vo.getGyorekiyears() + "年");
		sbuffer.append("業歴：" + gyorekiyears);
		sbuffer.append("     ");
		// 設立年月 format "YYYY/MM"
		String setsuritsud = "";
		if(!StringUtil.isEmpty(vo.getSetsuritsudt()) && vo.getSetsuritsudt().length() >= 6) {
			setsuritsud = vo.getSetsuritsudt().substring(0, 4) + "/" + vo.getSetsuritsudt().substring(4, 6);
		}
		sbuffer.append("設立：" + setsuritsud);
		sbuffer.append("     ");
		// 従業員数　+　"人"　（値がない場合、"人"も表示しません）
		String employee = StringUtil.isEmpty(vo.getEmployee()) ? "" : (vo.getEmployee() + "人");
		sbuffer.append("従業員数：" + employee);
		sbuffer.append("\n");
		sbuffer.append("\n");
		sbuffer.append("【物件情報】");
		sbuffer.append("\n");
		// 計算区分 1:リース料を提示/2:購入代金を提示
		if("1".equals(vo.getCalckbn())) {
			// 1:リース料を提示
			sbuffer.append("計算指定区分：リース料を提示");
			sbuffer.append("\n");
		} else if("2".equals(vo.getCalckbn())) {
			// 2:購入代金を提示
			sbuffer.append("計算指定区分：購入代金を提示");
			sbuffer.append("\n");
		} else {
			sbuffer.append("計算指定区分：" + StringUtil.nullToBlank(vo.getCalckbn()));
			sbuffer.append("\n");
		}
		/*
		 * 計算指定区分が1（リース料提示）の場合
		 * "リース料："　+　リース料（月額）
		 * 計算指定区分が2（購入代金提示）の場合
		 * "購入代金："　+　購入額（物件価格）
		 */
		String ryokin = "";
		String monlamtTmp = "";
		String vendamTmp = "";
		try {
			monlamtTmp = NumberUtil.formatNumber(vo.getMonlamt(), "###,###");
		} catch (Exception e) {
			monlamtTmp = vo.getMonlamt();
		}
		try {
			vendamTmp = NumberUtil.formatNumber(vo.getVendamt(), "###,###");
		} catch (Exception e) {
			vendamTmp = vo.getVendamt();
		}
		if("1".equals(vo.getCalckbn())) {
			// 1（リース料提示）の場合, リース料（月額）
			ryokin = "リース料　　：" + monlamtTmp;
		} else if("2".equals(vo.getCalckbn())) {
			// 2（購入代金提示）の場合, 購入額（物件価格）
			ryokin = "購入代金　　：" + vendamTmp;
		} else {
			ryokin = "その他　　　：";
		}
		sbuffer.append(ryokin);
		sbuffer.append("     ");
		// リース期間（年数）　+　"年"
		BigDecimal contmons = null;
		try {
			contmons = new BigDecimal(vo.getContmons());
		} catch (Exception e) {
			contmons = null;
		}
		String kikan = contmons == null ? "" : contmons.intValue() + "年";
		sbuffer.append("期間　：" + kikan);
		sbuffer.append("\n");
		// 物件種類
		sbuffer.append("物件種類　　：" + vo.getBukkentype());
		sbuffer.append("     ");
		// 物件名
		sbuffer.append("物件名：" + vo.getBukkennm());
		sbuffer.append("\n");
		sbuffer.append("\n");
		sbuffer.append("【連絡事項】");
		sbuffer.append("\n");
		// 連絡事項
		sbuffer.append(vo.getInfovendor());
		sbuffer.append("\n");
		sbuffer.append("\n");
		sbuffer.append("***********************************************************************************");
		return sbuffer.toString();
	}
	
	//	ADD BY WANGSHUAI 2013/03/19 FOR 与信依頼データＥＳＢ送信処理 START
	/**
	 * 与信依頼データＥＳＢへ送信
	 * @param GetDataFromOtsukaVo
	 * @return
	 * */
	public boolean sendCreditDataToESB(GetDataFromOtsukaVo getDataFromOtsukaVo) throws Exception {
		logger.info("going into " + className + ".sendCreditDataToESB");
		boolean esbFlag = true;
		try {
			//Webサービスの実例を作成する
//			ESBAplPService service = new ESBAplPServiceLocator();
//			ESBAplPPortType port = service.getESBAplPService();
			//送信データの作成
			AplRegInType aplReqIn = new AplRegInType();
			this.logger.info("与信依頼データＥＳＢへ送信パラメータ作成開始　＞＞＞＞＞＞　");
			//ストアコード(Store_CD)=SECONDストアコード(UN1M0013_ANKSTRCD)
			aplReqIn.setStoreCD(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getAnkstrcd()));
			this.logger.info("ストアコード　＞＞　" + aplReqIn.getStoreCD());

			//ストア名称(Store_Name)=SECONDストア名(UN1M0013_KNJSTRNAMN)
			aplReqIn.setStoreName(getDataFromOtsukaVo.getKnjstrnamn());
			this.logger.info("ストア名称　＞＞　" + aplReqIn.getStoreName());

			//取引先コード(ParrtNers_CD)=""
			aplReqIn.setParrtNersCD("");
			this.logger.info("取引先コード　＞＞　" + aplReqIn.getParrtNersCD());

			//大塚から届いた法人格が「--------------」、SECOND法人格（SECONDHOUJIN）が0の場合、
			//法人格と法人格前後区分はなにもセットしないようにESBへ送信してください。 
			if (SystemConstant.SECONDHOUJIN_DEFAULT.equals(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getSecondhoujin()))) {
				//法人呼称区分(CorporateDesignation_CLS)=""
				aplReqIn.setCorporateDesignationCLS(SystemConstant.STRING_BLANK);
				//法人呼称前後区分(CorporateDesignationBA_CLS)=""
				aplReqIn.setCorporateDesignationBACLS(SystemConstant.STRING_BLANK);
			} else {
				//法人呼称区分(CorporateDesignation_CLS)=SECOND法人格(UN1M0013_SECONDHOUJIN)
				aplReqIn.setCorporateDesignationCLS(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getSecondhoujin()));
				//法人呼称前後区分(CorporateDesignationBA_CLS)=法人格前後区分（１前　２後）(法人格前後区分（１前　２後）)
				aplReqIn.setCorporateDesignationBACLS(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getMaeatokbn()));
			}
			
			this.logger.info("法人呼称区分　＞＞　"+ aplReqIn.getCorporateDesignationCLS());
			this.logger.info("法人呼称前後区分　＞＞　"+ aplReqIn.getCorporateDesignationBACLS());

			//申込者氏名カナ(ApplicantKana_NM)=契約先名（法人格除く・カナ）(UN1M0013_CHOSANMKN)
			//全角から半角へ転換
			//MOD 2013/05/23 Jiangmq SBK:0009900017 法人名ｶﾅの全角半角変換修正
			//MOD 2013/05/24 Jiangmq SBK:0009900020 申込者氏名カナＥＳＢ送信編集
			aplReqIn.setApplicantKanaNM(StringUtility.getSubstring(PcToAcosUtility.pcToAcosForOtsuka(getDataFromOtsukaVo.getChosanmkn()), 30));
			this.logger.info("申込者氏名カナ　＞＞　" + aplReqIn.getApplicantKanaNM());

			//申込者氏名漢字(ApplicantKanji_NM)=契約先名（法人格除く）(UN1M0013_CHOSANM)
			aplReqIn.setApplicantKanjiNM(getDataFromOtsukaVo.getChosanm());
			this.logger.info("申込者氏名漢字　＞＞　" + aplReqIn.getApplicantKanjiNM());

			//勤務先部署名漢字(WorkDeptKanji_NM)=""
			aplReqIn.setWorkDeptKanjiNM("");
			this.logger.info("勤務先部署名漢字　＞＞　" + aplReqIn.getWorkDeptKanjiNM());

			//担当者名(WorkContactKanji_NM)=""
			aplReqIn.setWorkContactKanjiNM("");
			this.logger.info("担当者名　＞＞　" + aplReqIn.getWorkContactKanjiNM());

			//郵便番号(Postal_CD)=郵便番号(UN1M0013_ZIPCD)
			aplReqIn.setPostalCD(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getZipcd()));
			this.logger.info("郵便番号　＞＞　" + aplReqIn.getPostalCD());

			//市区コード(Municipality_CD)=市区コード(UN1M0013_SHIKUCD)
			aplReqIn.setMunicipalityCD(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getShikucd()));
			this.logger.info("市区コード　＞＞　" + aplReqIn.getMunicipalityCD());

			//住所漢字以下名(AddressKanjiDetail_NM)=市区町村以下名(getDataFromOtsukaVo.getAddrikanmForESB())
			//60桁以上の場合超える文字カート
			if (getDataFromOtsukaVo.getAddrikanmForESB() != null && StringUtil.trimAll(getDataFromOtsukaVo.getAddrikanmForESB()).length() > 30) {
				aplReqIn.setAddressKanjiDetailNM(StringUtil.trimAll(getDataFromOtsukaVo.getAddrikanmForESB()).substring(0, 30));
			} else {
				aplReqIn.setAddressKanjiDetailNM(StringUtil.trimAll(getDataFromOtsukaVo.getAddrikanmForESB()));
			}
			this.logger.info("住所漢字以下名　＞＞　" + aplReqIn.getAddressKanjiDetailNM());

			//住所カナ以下名(AddressKanaDetail_NM)=市区町村以下名（カナ）(getDataFromOtsukaVo.getAddrikanmknForESB())
			//全角から半角へ転換、50桁以上の場合超える文字カート
			String addrikanmkn = StringUtil.trimAll(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getAddrikanmknForESB()));
			if (addrikanmkn != null && addrikanmkn.length() > 50) {
				aplReqIn.setAddressKanaDetailNM(addrikanmkn.substring(0, 50));
			} else {
				aplReqIn.setAddressKanaDetailNM(addrikanmkn);
			}
			this.logger.info("住所カナ以下名　＞＞　"+ aplReqIn.getAddressKanaDetailNM());

			//代表者名カナ(RepKana_NM)=""
			aplReqIn.setRepKanaNM("");
			this.logger.info("代表者名カナ　＞＞　" + aplReqIn.getRepKanaNM());

			//代表者名(Rep_NM)=""
			aplReqIn.setRepNM("");
			this.logger.info("代表者名　＞＞　" + aplReqIn.getRepNM());

			//電話番号(Phone_NO)=電話番号(UN1M0013_TELNO)
			aplReqIn.setPhoneNO(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getTelno()));
			this.logger.info("電話番号　＞＞　" + aplReqIn.getPhoneNO());

			//勤務先本代電話番号(WorkRepPhone_NO)=""
			aplReqIn.setWorkRepPhoneNO("");
			this.logger.info("勤務先本代電話番号　＞＞　" + aplReqIn.getWorkRepPhoneNO());

			//設立年月(Est_YM)=""
			aplReqIn.setEstYM("");
			this.logger.info("設立年月　＞＞　" + aplReqIn.getEstYM());

			//業種(Industry)=""
			aplReqIn.setIndustry("");
			this.logger.info("業種　＞＞　" + aplReqIn.getIndustry());

			//資本金(Capital)=""
			aplReqIn.setCapital(StringUtil.StringToLong(""));
			this.logger.info("資本金　＞＞　" + aplReqIn.getCapital());

			//年商(AnnualSales)=""
			aplReqIn.setAnnualSales(StringUtil.StringToLong(""));
			this.logger.info("年商　＞＞　" + aplReqIn.getAnnualSales());

			//様式番号（略）(StyleNO)=1:リース
			aplReqIn.setStyleNO(SystemConstant.WEBTORSYU_LEASE);
			this.logger.info("様式番号（略）　＞＞　" + aplReqIn.getStyleNO());

			//「自社」の場合、申込形態＝「3:グレードアップ」でセットしてください
			// 以外の場合、既存のまま、「1：新規」でセットください。
			if (SystemConstant.CANCEL_CONT_SN_ZISYA.equals(getDataFromOtsukaVo.getCancelcontsn())) {
				//申込形態(StyleType)=3:グレードアップ
				aplReqIn.setStyleType(SystemConstant.STRMSG_WEBMOUKEI_GRADE_UP);
			} else {
				//申込形態(StyleType)=1:新規
				aplReqIn.setStyleType(SystemConstant.STRMSG_WEBMOUKEI_CREATE);
			}
			this.logger.info("申込形態　＞＞　" + aplReqIn.getStyleType());
			
			//物件情報１
			ItoBuKenInfoType arrBuKenInfoType1 = new ItoBuKenInfoType();
			//ITO機種コ－ド(ITOMODEL_CD)=SECOND品番1(UN1M0013_ANKHINBAN1)
			arrBuKenInfoType1.setITOMODELCD(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getAnkhinban1()));
			//物件名1(Property_NM)=物件名(UN1M0013_BUKKENNM)、SECOND商品名1(UN1M0013_KNJHINNAM1)
			//物件名は値がある場合、物件名でセット
			if (!StringUtil.isEmpty(getDataFromOtsukaVo.getBukkennm())) {
				arrBuKenInfoType1.setPropertyNM(StringUtility.getSubstring(getDataFromOtsukaVo.getBukkennm(), SystemConstant.MAX_HINNAM));
			}
			//物件名ない場合、SECOND品番より、物件マスタから商品名を取得してセット
			else {
				arrBuKenInfoType1.setPropertyNM(StringUtility.getSubstring(getDataFromOtsukaVo.getKnjhinnam1(), SystemConstant.MAX_HINNAM));
			}
			//型式1(PROPERTYMODEL)=""
			arrBuKenInfoType1.setPROPERTYMODEL("");
			//数量1(Property_NUM)=1
			arrBuKenInfoType1.setPropertyNUM(1);
			
			//物件情報2
			ItoBuKenInfoType arrBuKenInfoType2 = new ItoBuKenInfoType();
			if (!StringUtil.isEmpty(getDataFromOtsukaVo.getAnkhinban2())) {
				//ITO機種コ－ド(ITOMODEL_CD)=SECOND品番2(UN1M0013_ANKHINBAN2)
				arrBuKenInfoType2.setITOMODELCD(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getAnkhinban2()));
				//物件名2(Property_NM)=物件名(UN1M0013_BUKKENNM)、SECOND商品名1(UN1M0013_KNJHINNAM1)
				//物件名は値がある場合、物件名でセット
				if (!StringUtil.isEmpty(getDataFromOtsukaVo.getBukkennm())) {
					arrBuKenInfoType2.setPropertyNM(StringUtility.getSubstring(getDataFromOtsukaVo.getBukkennm(), SystemConstant.MAX_HINNAM));
				}
				//物件名ない場合、SECOND品番より、物件マスタから商品名を取得してセット
				else {
					arrBuKenInfoType2.setPropertyNM(StringUtility.getSubstring(getDataFromOtsukaVo.getKnjhinnam2(), SystemConstant.MAX_HINNAM));
				}
				//型式1(PROPERTYMODEL)=""
				arrBuKenInfoType2.setPROPERTYMODEL("");
				//数量1(Property_NUM)=1
				arrBuKenInfoType2.setPropertyNUM(1);
			} else {
				arrBuKenInfoType2.setITOMODELCD("");
				arrBuKenInfoType2.setPropertyNM("");
				arrBuKenInfoType2.setPROPERTYMODEL("");
				arrBuKenInfoType2.setPropertyNUM(0);
			}

			//物件情報
		//	aplReqIn.setItoBuKenInfo(new ItoBuKenInfoType[] {arrBuKenInfoType1, arrBuKenInfoType2});
			aplReqIn.getItoBuKenInfo().add(arrBuKenInfoType1);
			aplReqIn.getItoBuKenInfo().add(arrBuKenInfoType2);
//			this.logger.info("品番1　＞＞　"+ aplReqIn.getItoBuKenInfo()[0].getITOMODEL_CD());
//			this.logger.info("商品名1　＞＞　"+ aplReqIn.getItoBuKenInfo()[0].getProperty_NM());
//			this.logger.info("型式1　＞＞　"+ aplReqIn.getItoBuKenInfo()[0].getPROPERTYMODEL());
//			this.logger.info("数量1　＞＞　"+ aplReqIn.getItoBuKenInfo()[0].getProperty_NUM());
//
//			this.logger.info("品番2　＞＞　"+ aplReqIn.getItoBuKenInfo()[1].getITOMODEL_CD());
//			this.logger.info("商品名2　＞＞　"+ aplReqIn.getItoBuKenInfo()[1].getProperty_NM());
//			this.logger.info("型式2　＞＞　"+ aplReqIn.getItoBuKenInfo()[1].getPROPERTYMODEL());
//			this.logger.info("数量2　＞＞　"+ aplReqIn.getItoBuKenInfo()[1].getProperty_NUM());

			this.logger.info("品番1　＞＞　"+ aplReqIn.getItoBuKenInfo().get(0).getITOMODELCD());
			this.logger.info("商品名1　＞＞　"+ aplReqIn.getItoBuKenInfo().get(0).getPropertyNM());
			this.logger.info("型式1　＞＞　"+ aplReqIn.getItoBuKenInfo().get(0).getPROPERTYMODEL());
			this.logger.info("数量1　＞＞　"+ aplReqIn.getItoBuKenInfo().get(0).getPropertyNUM());

			this.logger.info("品番2　＞＞　"+ aplReqIn.getItoBuKenInfo().get(1).getITOMODELCD());
			this.logger.info("商品名2　＞＞　"+ aplReqIn.getItoBuKenInfo().get(1).getPropertyNM());
			this.logger.info("型式2　＞＞　"+ aplReqIn.getItoBuKenInfo().get(1).getPROPERTYMODEL());
			this.logger.info("数量2　＞＞　"+ aplReqIn.getItoBuKenInfo().get(1).getPropertyNUM());
			

			//回収回数(collectTimes)=リース期間(UN1M0013_CONTMONS)
			aplReqIn.setCollectTimes(StringUtil.StringToLong(String.valueOf(getDataFromOtsukaVo.getContmons())) * 12);
			this.logger.info("回収回数　＞＞　" + aplReqIn.getCollectTimes());

			//月額リース料(Month_AMTLease_AMT)=リース料（月額）(UN1M0013_MONLAMT)
			aplReqIn.setMonthAMTLeaseAMT(StringUtil.StringToLong(String.valueOf(getDataFromOtsukaVo.getMonlamt())));
			this.logger.info("月額リース料　＞＞　" + aplReqIn.getMonthAMTLeaseAMT());

			//物件単価(PROPERTYPRICE)=購入額（物件価格）(UN1M0013_VENDAMT)
			aplReqIn.setPROPERTYPRICE(StringUtil.StringToLong(getDataFromOtsukaVo.getVendamt()));
			this.logger.info("物件価額　＞＞　" + aplReqIn.getPROPERTYPRICE());

			//契約額(CNT_AMT)
			//計算指定区分が1の場合、
			//契約額　= リース料*リース期間
			//計算指定区分が2の場合、0をセット
			if (SystemConstant.CALCKBN_1.equals(getDataFromOtsukaVo.getCalckbn())) {
				try {
					aplReqIn.setCNTAMT(aplReqIn.getMonthAMTLeaseAMT() * aplReqIn.getCollectTimes());
				} catch (Exception e) {
					logger.error("契約額計算の時、エラーは発生します。" + e.getMessage());
					aplReqIn.setCNTAMT(0);
				}
			} else if (SystemConstant.CALCKBN_2.equals(getDataFromOtsukaVo.getCalckbn())) {
				aplReqIn.setCNTAMT(0);
			}
			this.logger.info("契約額　＞＞　" + aplReqIn.getCNTAMT());

			//設置先区分(InstalationPlace_CLS)=""
			aplReqIn.setInstalationPlaceCLS("");
			this.logger.info("設置先区分　＞＞　" + aplReqIn.getInstalationPlaceCLS());

			//設置先郵便番号(InstalationPostal_CD)=""
			aplReqIn.setInstalationPostalCD("");
			this.logger.info("設置先郵便番号　＞＞　" + aplReqIn.getInstalationPostalCD());

			//設置先市町村コード(InstalationMunicipality_CD)=""
			aplReqIn.setInstalationMunicipalityCD("");
			this.logger.info("設置先市町村コード　＞＞　" + aplReqIn.getInstalationMunicipalityCD());

			//設置先所在地以下名漢字(InstalationLocationDetail_NM)=""
			aplReqIn.setInstalationLocationDetailNM("");
			this.logger.info("設置先所在地以下名漢字　＞＞　" + aplReqIn.getInstalationLocationDetailNM());

			//設置先所在地以下名カナ(InstalationLocationDetailKana_NM)
			aplReqIn.setInstalationLocationDetailKanaNM("");
			this.logger.info("設置先所在地以下名カナ　＞＞　" + aplReqIn.getInstalationLocationDetailKanaNM());

			//当社担当者コード(GEContact_CD)=""
			aplReqIn.setGEContactCD("");
			this.logger.info("当社担当者コード　＞＞　" + aplReqIn.getGEContactCD());

			//当社担当者名(GEContact_NM)=担当者名（漢字(UN1M0013_VENDTANTONM)
			aplReqIn.setGEContactNM(getDataFromOtsukaVo.getVendtantonm());
			this.logger.info("当社担当者名　＞＞　" + aplReqIn.getGEContactNM());

			//受付方法(RCPTMean)=固定：6（ＷＥＢ申込）
			aplReqIn.setRCPTMean(SystemConstant.ANKUKEHOU_WEB);
			this.logger.info("受付方法　＞＞　" + aplReqIn.getRCPTMean());
			
			//大塚からのデータで、解約レベルアップサインが「自社」の場合
			//	申込コメント=「“★GU★　”+“予定日：”+解約予定日+“　代表物件：”+解約情報1」
			//以外場合
			//	申込コメント=""
			if (SystemConstant.CANCEL_CONT_SN_ZISYA.equals(getDataFromOtsukaVo.getCancelcontsn())) {
				aplReqIn.setAPLComment("★GU★　予定日：" + getDataFromOtsukaVo.getCancelcontdt() + "　代表物件：" + getDataFromOtsukaVo.getCancelinfo1());
			} else {
				aplReqIn.setAPLComment(SystemConstant.STRING_BLANK);
			}
			this.logger.info("申込コメント　＞＞　" + aplReqIn.getAPLComment());

			//FAX申込受付日時(FAXAPLRCPT_DTTM)=""
			aplReqIn.setFAXAPLRCPTDTTM("");
			this.logger.info("FAX申込受付日時　＞＞　" + aplReqIn.getFAXAPLRCPTDTTM());

			//TDB企業番号が「000000000」の場合、帝国企業コードはなにもセット
			if (SystemConstant.TDBCODE_DEFAULT.equals(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getKigyono()))) {
				//帝国企業コード(TDBCD)=""
				aplReqIn.setTDBCD(SystemConstant.STRING_BLANK);
			} else {
				//帝国企業コード(TDBCD)=TDB企業番号(UN1M0013_KIGYONO)
				aplReqIn.setTDBCD(PcToAcosUtility.pcToAcos(getDataFromOtsukaVo.getKigyono()));
			}
			this.logger.info("帝国企業コード　＞＞　" + aplReqIn.getTDBCD());

			//本社コード(SUM_CD)=""
			aplReqIn.setSumCd("");
			this.logger.info("本社コード　＞＞　" + aplReqIn.getSumCd());

			//申込者番号(APPLICANT_NO)=""
			aplReqIn.setApplicantNo("");
			this.logger.info("申込者番号　＞＞　" + aplReqIn.getApplicantNo());

			//外部申込担当者コード(GAIBUTANTOU_CD)=""
			aplReqIn.setGaibutantouCd("");
			this.logger.info("外部申込担当者コード　＞＞　" + aplReqIn.getGaibutantouCd());

			//AutoFax有無フラグ(AUTO_FAX_FLG)=固定：0
			aplReqIn.setAutoFaxFlg("0");
			this.logger.info("AutoFax有無フラグ　＞＞　" + aplReqIn.getAutoFaxFlg());

			//調査依頼管理№(IRAINO)=調査依頼管理№(UN1M0013_IRAINO)
			aplReqIn.setIraiNo(getDataFromOtsukaVo.getIraino());
			this.logger.info("調査依頼管理№ ＞＞ " + aplReqIn.getIraiNo());

			//店課コード(TENKACD)=店課コード(UN1M0013_VENDDEPTCD)
			aplReqIn.setTenkacd(getDataFromOtsukaVo.getVenddeptcd());
			this.logger.info("店課コード ＞＞ " + aplReqIn.getTenkacd());

			//担当者名（カナ(VENDTANTONMKN)=担当者名（カナ(UN1M0013_VENDTANTONMKN)
			//全角から半角へ転換
			//MOD 2013/05/23 Jiangmq SBK:0009900017 法人名ｶﾅの全角半角変換修正
			aplReqIn.setVendtantonmkn(PcToAcosUtility.pcToAcosForOtsuka(getDataFromOtsukaVo.getVendtantonmkn()));
			this.logger.info("担当者名（カナ ＞＞ " + aplReqIn.getVendtantonmkn());

			//計算指定区分(CALCKBN)=計算指定区分(UN1M0013_CALCKBN)
			aplReqIn.setCalcKbn(getDataFromOtsukaVo.getCalckbn());
			this.logger.info("計算指定区分 ＞＞ " + aplReqIn.getCalcKbn());

			//備考欄(INFOVENDOR)=連絡事項(UN1M0013_INFOVENDOR)
			aplReqIn.setInfovendor(getDataFromOtsukaVo.getInfovendor());
			this.logger.info("備考欄 ＞＞ " + aplReqIn.getInfovendor());

			//申込元区分(MOUKBN)=固定：01大塚商会
			aplReqIn.setMOUKBN(SystemConstant.MOUKBN_01);
			this.logger.info("申込元区分 ＞＞ " + aplReqIn.getMOUKBN());

			//シーケンスNo(NUMSEQ)=シーケンスNo(UN1M0013_NUMSEQ)
			aplReqIn.setNUMSEQ(String.valueOf(getDataFromOtsukaVo.getNumseq()));
			this.logger.info("シーケンスNo　＞＞　" + aplReqIn.getNUMSEQ());
			
			//解約レベルアップサイン(CANCELCONTSN)=解約レベルアップサイン(UN1M0013_CANCELCONTSN)
			aplReqIn.setCancelContSn(getDataFromOtsukaVo.getCancelcontsn());
			this.logger.info("解約レベルアップサイン　＞＞　" + aplReqIn.getCancelContSn());
			
			//解約区分(CANCELCONTKBN)=解約区分(UN1M0013_CANCELCONTKBN)
			aplReqIn.setCancelContKbn(getDataFromOtsukaVo.getCancelcontkbn());
			this.logger.info("解約区分　＞＞　" + aplReqIn.getCancelContKbn());
			
			//解約予定日(CANCELCONTDT)=解約予定日(UN1M0013_CANCELCONTDT)
			aplReqIn.setCancelContDt(getDataFromOtsukaVo.getCancelcontdt());
			this.logger.info("解約予定日　＞＞　" + aplReqIn.getCancelContDt());
			
			//解約情報１(CANCELINFO1)=解約情報１(UN1M0013_CANCELINFO1)
			aplReqIn.setCancelInfo1(getDataFromOtsukaVo.getCancelinfo1());
			this.logger.info("解約情報１　＞＞　" + aplReqIn.getCancelInfo1());
			
			//解約情報２(CANCELINFO2)=解約情報２(UN1M0013_CANCELINFO2)
			aplReqIn.setCancelInfo2(getDataFromOtsukaVo.getCancelinfo2());
			this.logger.info("解約情報２　＞＞　" + aplReqIn.getCancelInfo2());
			
			//解約情報３(CANCELINFO3)=解約情報３(UN1M0013_CANCELINFO3)
			aplReqIn.setCancelInfo3(getDataFromOtsukaVo.getCancelinfo3());
			this.logger.info("解約情報３　＞＞　" + aplReqIn.getCancelInfo3());
			
			//解約情報４(CANCELINFO4)=解約情報４(UN1M0013_CANCELINFO4)
			aplReqIn.setCancelInfo4(getDataFromOtsukaVo.getCancelinfo4());
			this.logger.info("解約情報４　＞＞　" + aplReqIn.getCancelInfo4());
			
			//解約情報５(CANCELINFO5)=解約情報５(UN1M0013_CANCELINFO5)
			aplReqIn.setCancelInfo5(getDataFromOtsukaVo.getCancelinfo5());
			this.logger.info("解約情報５　＞＞　" + aplReqIn.getCancelInfo5());
			
			//解約情報６(CANCELINFO6)=解約情報６(UN1M0013_CANCELINFO6)
			aplReqIn.setCancelInfo6(getDataFromOtsukaVo.getCancelinfo6());
			this.logger.info("解約情報６　＞＞　" + aplReqIn.getCancelInfo6());
			
			//解約情報７(CANCELINFO7)=解約情報７(UN1M0013_CANCELINFO7)
			aplReqIn.setCancelInfo7(getDataFromOtsukaVo.getCancelinfo7());
			this.logger.info("解約情報７　＞＞　" + aplReqIn.getCancelInfo7());

			this.logger.info("パラメータ作成終了　＞＞＞＞＞＞　");

			this.logger.info("Webサービス処理開始＞＞＞＞＞＞＞　");

			//ESB接続情報をセットする。
//			Stub stub = (Stub) service.getESBAplPService();
//			// ユーザ
//			stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//			// パスワード
//			stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//			port = (ESBAplPPortType) stub;

			//処理
			//ESB接続情報をセットする。
			boolean flag = webserviceManager.aplReg(aplReqIn);//TODO
			AplRegOutType result=null;
			if (flag) {
				result=(AplRegOutType) webserviceManager.getResult();
			}
			//AplRegOutType result = port.aplReg(aplReqIn);
			this.logger.info("Webサービス処理終了＞＞＞＞＞＞＞　");

			this.logger.info("受信結果の処理開始＞＞＞＞＞＞＞　");
			this.logger.info("result >＞　" + result);
			//ESBへ正常に送信できない場合（レスポンス.ステータス　＝　1）
			if (result == null || !"0".equals(result.getStatus())) {
				this.logger.error("result　＞＞　" + result);
				this.logger.error("ステータス　＞＞　" + result.getStatus());
				this.logger.error("Webサービス異常 >>");
				ErrorLogVo errorLogVo = new ErrorLogVo();
				errorLogVo.setNumseq(String.valueOf(getDataFromOtsukaVo.getNumseq()));
				errorLogVo.setIraino(StringUtil.nullToBlank(getDataFromOtsukaVo.getIraino()));
				errorLogVo.setSyorinm("ＥＳＢへ送信処理");
				errorLogVo.setErrortitle("ＥＳＢ送信失敗");
				errorLogVo.setErrormsg("申込登録Webサービス異常。result=[" + result + "]");
				
				insertIntoErrorLog(errorLogVo);
				esbFlag = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Webサービス異常 >> " + e);
			ErrorLogVo errorLogVo = new ErrorLogVo();
			errorLogVo.setNumseq(String.valueOf(getDataFromOtsukaVo.getNumseq()));
			errorLogVo.setIraino(StringUtil.nullToBlank(getDataFromOtsukaVo.getIraino()));
			errorLogVo.setSyorinm("ＥＳＢへ送信処理");
			errorLogVo.setErrortitle("ＥＳＢ送信失敗");
			errorLogVo.setErrormsg("申込登録Webサービス異常" + e);
			
			insertIntoErrorLog(errorLogVo);
			esbFlag = false;
		}
		logger.info("going out " + className + ".sendCreditDataToESB");
		return esbFlag;
	}
	
	/**
	 * エラーログテーブルにエラー情報を登録
	 * <br>
	 * @param vo
	 */
	public void insertIntoErrorLog(ErrorLogVo errorLogVo){
		logger.info("going into " + className + ".insertIntoErrorLog");
		try {
			sendToESBDao.insertIntoErrorLogSql(errorLogVo);
		} catch (Exception e) {
			logger.error("エラーログテーブルにエラー情報を登録して、エラーが発生しました：" + e.getMessage());
		}
		
		logger.info("going out " + className + ".insertIntoErrorLog");
	}
	
	/**
	 * 整合性チェック失敗に申込変更以外のチェックがある判断
	 * <br>
	 * @param errorMessages
	 * @return retFlg true:申込変更以外のチェックあり/false:申込変更以外のチェックなし
	 */
	public boolean checkFailed(List<String> errorMessages) throws Exception {
		logger.info("going into " + className + ".errorMessages");
		// 申込変更以外のチェックなし
		boolean retFlg = false;
		
		for (int index = 0; index < errorMessages.size(); index ++) {
			String errorMsg = errorMessages.get(index);
			if (!"変更申込です。申込内容変更をお願いします。".equals(errorMsg)) {
				retFlg = true;
				break;
			}
		}
		logger.info("整合性チェック失敗に申込変更以外のチェックがある判断=[" + retFlg + "](true:申込変更以外のチェックあり/false:申込変更以外のチェックなし)");
		logger.info("going out " + className + ".errorMessages");
		return retFlg;
	}
	
	/**
	 * Sales+ISR+IT運用管理者へメールを送信します
	 * <br>
	 * @param vo
	 */
	public void sendMailToSalesISRAdmin(GetDataFromOtsukaVo vo,  List<String> errorMessages, String mailContentTitle) throws Exception {
		logger.info("going into " + className + ".sendMailToSalesISRAdmin");
		
		// SalesのPCメールアドレス
		String salesPcMailAddr = "";
		// SalesのPhoneメールアドレス
		String salesPhoneMailAddr = "";
		
		// ISRのPCメールアドレス
		String isrPcMailAddr = "";
		// ISRのPhoneメールアドレス
		String isrPhoneMailAddr = "";
		
		// 変更申込、且つ　整理番号　<>　""　の場合
		if (SystemConstant.HENKOUSN_MODIFY.equals(vo.getIraiShinki()) && !StringUtil.isEmpty(vo.getSeirino())) {
			// 申込照会WSを呼び出して、整理番号よりSalesとISRのメールアドレスを取得する。
			try {
				
				logger.info("申込照会WSで Sales+ISRのメールアドレスを取得 Start");
				
				//申込照会WS
//				ESBAplService service = new ESBAplServiceLocator();
//				
//				// ESB接続情報をセットする。
//		        Stub stub = (Stub)service.getESBAplService();
//		        // ユーザ
//		        stub.setUsername(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_USER));
//		        // パスワード
//		        stub.setPassword(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ESB_WEBSERVICE_PWD));
//		        ESBAplPortType port = (ESBAplPortType)stub;
				
				logger.info("申込照会WSで Sales+ISRのメールアドレスを取得 整理番号=[" + vo.getSeirino() + "]");
		        
				/** 申込情報取得 */
//				AplInqOutType inqOut = port.aplInq(vo.getSeirino());
				boolean flag = webserviceManager.aplInq(vo.getSeirino());//TODO
				AplInqOutType inqOut =null;
				if(flag){
					inqOut=(AplInqOutType) webserviceManager.getResult();
				}
				if (inqOut != null) {
					salesPcMailAddr = inqOut.getSalePcMail();
					salesPhoneMailAddr = inqOut.getSaleMobileMail();
					isrPcMailAddr = inqOut.getIsrPcMail();
					isrPhoneMailAddr = inqOut.getIsrMobileMail();
					this.logger.info("申込照会WSで Sales+ISRのメールアドレスを取得 SalesのPCメールアドレス：" + salesPcMailAddr);
					this.logger.info("申込照会WSで Sales+ISRのメールアドレスを取得 SalesのPhoneメールアドレス：" + salesPhoneMailAddr);
					this.logger.info("申込照会WSで Sales+ISRのメールアドレスを取得 ISRのPCメールアドレス：" + isrPcMailAddr);
					this.logger.info("申込照会WSで Sales+ISRのメールアドレスを取得 ISRのPhoneメールアドレス：" + isrPhoneMailAddr);
				} else {
					logger.error("申込照会WSでSales+ISRのメールアドレスを取得することが失敗です！申込情報取得できない");
				}
				
				logger.info("申込照会WSで Sales+ISRのメールアドレスを取得 End");
			} catch (Exception e) {
				logger.error("申込照会WSでSales+ISRのメールアドレスを取得することが失敗です！" + e.getMessage());
			}
		}
		// 上記以外の場合
		else {
			// Secondストアコードより、ストアマスタから、SalesとISRのメールアドレスを取得する。
			SalesISRAdminMailInfoVO salesISRMailAddrVO = new SalesISRAdminMailInfoVO();
			
			// Secondストアコード
			salesISRMailAddrVO.setAnkstrcd(vo.getAnkstrcd());
			
			// SalesとISRのメールアドレスを取得する。
			salesISRMailAddrVO = sendToESBDao.getSalesISRMailAddr(salesISRMailAddrVO);
			
			if (salesISRMailAddrVO != null) {
				salesPcMailAddr = salesISRMailAddrVO.getSalesPcMailAddr();
				salesPhoneMailAddr = salesISRMailAddrVO.getSalesPhoneMailAddr();
				isrPcMailAddr = salesISRMailAddrVO.getIsrPcMailAddr();
				isrPhoneMailAddr = salesISRMailAddrVO.getIsrPhoneMailAddr();
				this.logger.info("Secondストアコードより Sales+ISRのメールアドレスを取得 SalesのPCメールアドレス：" + salesPcMailAddr);
				this.logger.info("Secondストアコードより Sales+ISRのメールアドレスを取得 SalesのPhoneメールアドレス：" + salesPhoneMailAddr);
				this.logger.info("Secondストアコードより Sales+ISRのメールアドレスを取得 ISRのPCメールアドレス：" + isrPcMailAddr);
				this.logger.info("Secondストアコードより Sales+ISRのメールアドレスを取得 ISRのPhoneメールアドレス：" + isrPhoneMailAddr);
			}
		}
		// メールの内容を作成する
		String mailContent = this.getEmailContent(vo, errorMessages, mailContentTitle);
		String mailFrom = MailPropertyUtil.getInstance().getPropertyString("MAIL_FROM");
		
		logger.info("SalesのPCメールアドレス=[" + salesPcMailAddr + "]");
		logger.info("SalesのPhoneメールアドレス=[" + salesPhoneMailAddr + "]");
		logger.info("ISRのPCメールアドレス=[" + isrPcMailAddr + "]");
		logger.info("ISRのPhoneメールアドレス=[" + isrPhoneMailAddr + "]");
		// メールを送信用のVO
		MailInfo mailInfo = new MailInfo();
		// 差出人のメールアドレス
		mailInfo.setFrom(mailFrom);
		// メール件名
		mailInfo.setSubject("【要対応・大塚連携】 管理No.："+ vo.getIraino());
		// メール内容
		mailInfo.setContent(mailContent);
		
		// SalesのPCメールを送信する
		if (!StringUtil.isEmpty(salesPcMailAddr)) {
			// SalesのPCメールアドレス
			mailInfo.setTo(salesPcMailAddr);
			this.logger.debug("SalesのPCメールのFrom：" +mailInfo.getFrom());
			this.logger.info("SalesのPCメールのTo：" +mailInfo.getTo());
			this.logger.debug("SalesのPCメールのSubject：" +mailInfo.getSubject());
			this.logger.debug("SalesのPCメールのContent：" +mailInfo.getContent());
			try {
				SendMail.sendMail(mailInfo);
				logger.info("SalesのPCメールを発信成功");
			} catch (Exception e) {
				logger.error("SalesのPCメールを発信失敗： " + e.getMessage());
			}
		}

		// SalesのPhoneメールを送信する
		if (!StringUtil.isEmpty(salesPhoneMailAddr)) {
			// SalesのPhoneメールアドレス
			mailInfo.setTo(salesPhoneMailAddr);
			this.logger.debug("SalesのPhoneメールのFrom：" +mailInfo.getFrom());
			this.logger.info("SalesのPhoneメールのTo：" +mailInfo.getTo());
			this.logger.debug("SalesのPhoneメールのSubject：" +mailInfo.getSubject());
			this.logger.debug("SalesのPhoneメールのContent：" +mailInfo.getContent());
			try {
				SendMail.sendMail(mailInfo);
				logger.info("SalesのPhoneメールを発信成功");
			} catch (Exception e) {
				logger.error("SalesのPhoneメールを発信失敗： " + e.getMessage());
			}
		}
		
		// ISRのPCメールを送信する
		if (!StringUtil.isEmpty(isrPcMailAddr)) {
			// ISRのPcメールアドレス
			mailInfo.setTo(isrPcMailAddr);
			this.logger.debug("ISRのPcメールのFrom：" +mailInfo.getFrom());
			this.logger.info("ISRのPcメールのTo：" +mailInfo.getTo());
			this.logger.debug("ISRのPcメールのSubject：" +mailInfo.getSubject());
			this.logger.debug("ISRのPcメールのContent：" +mailInfo.getContent());
			try {
				SendMail.sendMail(mailInfo);
				logger.info("ISRのPcメールを発信成功");
			} catch (Exception e) {
				logger.error("ISRのPcメールを発信失敗： " + e.getMessage());
			}
		}

		// ISRのPhoneメールを送信する
		if (!StringUtil.isEmpty(isrPhoneMailAddr)) {
			// ISRのPhoneメールアドレス
			mailInfo.setTo(isrPhoneMailAddr);
			this.logger.debug("ISRのPhoneメールのFrom：" +mailInfo.getFrom());
			this.logger.info("ISRのPhoneメールのTo：" +mailInfo.getTo());
			this.logger.debug("ISRのPhoneメールのSubject：" +mailInfo.getSubject());
			this.logger.debug("ISRのPhoneメールのContent：" +mailInfo.getContent());
			try {
				SendMail.sendMail(mailInfo);
				logger.info("ISRのPhoneメールを発信成功");
			} catch (Exception e) {
				logger.error("ISRのPhoneメールを発信失敗： " + e.getMessage());
			}
		}

		
		// 運用管理者メールを送信
		// 運用管理者のメールアドレス
		List adminMailAddrList = systemInfoDao.getCommonInfoFromCommonMaster(SystemConstant.INFOTYPE_ADMIN_OTSUKA);
		if (adminMailAddrList != null && adminMailAddrList.size() > 0) {
			for (int index = 0; index < adminMailAddrList.size(); index ++) {
				CommonMasterVO commonMasterVO = (CommonMasterVO)adminMailAddrList.get(index);
				mailInfo.setTo(StringUtil.nullToBlank(commonMasterVO.getParamenter1()));
				
				this.logger.debug("運用管理者メールのFrom：" + mailInfo.getFrom());
				this.logger.info("運用管理者メールのTo：" + mailInfo.getTo());
				this.logger.debug("運用管理者メールのSubject：" + mailInfo.getSubject());
				this.logger.debug("運用管理者メールのContent：" + mailInfo.getContent());
				try {
					SendMail.sendMail(mailInfo);
					logger.info("運用管理者メールを発信成功");
				} catch (Exception e) {
					e.printStackTrace();
					logger.error("運用管理者メールを発信失敗： " + e.getMessage());
				}
			}
		}
		
		// 大塚のユーザへメールを送信する
		// 大塚のユーザのメールアドレス
		List otsukaUserMailAddrList = systemInfoDao.getCommonInfoFromCommonMaster(SystemConstant.INFOTYPE_USER_OTSUKA);
		if (otsukaUserMailAddrList != null && otsukaUserMailAddrList.size() > 0) {
			for (int index = 0; index < otsukaUserMailAddrList.size(); index ++) {
				CommonMasterVO commonMasterVO = (CommonMasterVO)otsukaUserMailAddrList.get(index);
				mailInfo.setTo(StringUtil.nullToBlank(commonMasterVO.getParamenter1()));
				
				this.logger.debug("大塚のユーザメールのFrom：" + mailInfo.getFrom());
				this.logger.info("大塚のユーザメールのTo：" + mailInfo.getTo());
				this.logger.debug("大塚のユーザメールのSubject：" + mailInfo.getSubject());
				this.logger.debug("大塚のユーザメールのContent：" + mailInfo.getContent());
				try {
					SendMail.sendMail(mailInfo);
					logger.info("大塚のユーザメールを発信成功");
				} catch (Exception e) {
					e.printStackTrace();
					logger.error("大塚のユーザメールを発信失敗： " + e.getMessage());
				}
			}
		}
		logger.info("going out " + className + ".sendMailToSalesISRAdmin");
	}
	
	/**
	 * 個人の場合、審査結果がNGで大塚へ送信する
	 * <br>
	 * @param vo
	 * @return 
	 */
	public void sendNGRetInfoToOtsuka(GetDataFromOtsukaVo vo) throws Exception {
		logger.info("going into " + className + ".sendNGRetInfoToOtsuka");
		
		// 個人の場合も、審査結果テーブルにデータをインサートする
		SendOtsukaVo sendOtsukaVo = new SendOtsukaVo();
		
		// 調査依頼管理№
		if (StringUtil.nullToBlank(vo.getIraino()).getBytes().length > 8) {
			sendOtsukaVo.setIraino(StringUtil.nullToBlank(vo.getIraino()).substring(0, 8));
		} else {
			sendOtsukaVo.setIraino(vo.getIraino());
		}
		
		// 審査結果
		sendOtsukaVo.setKekka(SystemConstant.KEKKA_NG);
		
		// 審査結果コメント１
		sendOtsukaVo.setComent1(SystemConstant.COMENT1_KOJIN);
		
		SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMdd HHmmss");
		
		// 審査結果作成日付
		sendOtsukaVo.setCreatedate(sysdate.format(new Date()).substring(0, 8).toString());
		
		// 審査結果作成時刻
		sendOtsukaVo.setCreatetime(sysdate.format(new Date()).substring(9, 15).toString());
		
		// 審査結果送信ステータス 0：未送信
		sendOtsukaVo.setSendinfostatus("0");
		
		// 審査結果受信ステータス 0：未受信
		sendOtsukaVo.setRecinfostatus("0");
		
		sendToESBDao.insertIntoOtsukaResult(sendOtsukaVo);
		
		SystemConstantPropertyUtil scpu = SystemConstantPropertyUtil.getInstance();
		
		// 大塚へ送信する用URL
		String otuskaURL = scpu.getPropertyString(SystemConstant.SEND_RETINIFO_TO_OTSUKA_URL);
		
		logger.info("大塚へ送信する用URL:[" + otuskaURL + "]");
		// 調査依頼管理№
		logger.info("大塚へ送信する用項目:調査依頼管理№(IRAINO)=[" + vo.getIraino() + "]");
		otuskaURL += "?IRAINO=" + vo.getIraino();
		// 依頼先リース会社コード
		logger.info("大塚へ送信する用項目:依頼先リース会社コード(IRAISAKI)=[" + SystemConstant.IRAISAKI + "]");
		otuskaURL += "&IRAISAKI=" + SystemConstant.IRAISAKI;
		// 審査結果
		logger.info("大塚へ送信する用項目:審査結果(KEKKA)=[" + SystemConstant.KEKKA_NG + "]");
		otuskaURL += "&KEKKA=" + SystemConstant.KEKKA_NG;
		// 審査結果コメント１
		logger.info("大塚へ送信する用項目:審査結果コメント１(COMENT1)編集前=[" + SystemConstant.COMENT1_KOJIN + "]");
		logger.info("大塚へ送信する用項目:審査結果コメント１(COMENT1)編集後=[" + URLEncoder.encode(StringUtil.nullToBlank(SystemConstant.COMENT1_KOJIN)) + "]");
		otuskaURL += "&COMENT1=" + URLEncoder.encode(StringUtil.nullToBlank(SystemConstant.COMENT1_KOJIN));
		
		logger.info("作成した大塚へ送信する用URL:[" + otuskaURL + "]");
		
		// 代理を取得する
		//Modify By YangYi 20150706 Start 大塚個人NG結果返信ーProxyサーバー変更.
		//HttpHost[] httpHosts = { new HttpHost("3.246.36.35", 80), new HttpHost("3.246.36.35", 80), new HttpHost("3.246.36.35", 80), new HttpHost("3.246.36.35", 80), new HttpHost("3.246.36.35", 80) };
		//HttpHost[] httpHosts = { new HttpHost("cis-shang-pitc-ctidcz.proxy.corporate.ge.com", 80), new HttpHost("cis-shang-pitc-ctidcz.proxy.corporate.ge.com", 80), new HttpHost("cis-shang-pitc-ctidcz.proxy.corporate.ge.com", 80), new HttpHost("iss-emea-pitc-londonz.proxy.corporate.ge.com", 80), new HttpHost("iss-emea-pitc-londonz.proxy.corporate.ge.com", 80) };
		HttpHost[] httpHosts = { new HttpHost("DCProxyCLY.i.smflc.co.jp", 443), new HttpHost("DCProxyCLY.i.smflc.co.jp", 443), new HttpHost("DCProxyCLY.i.smflc.co.jp", 443), new HttpHost("DCProxyCLY.i.smflc.co.jp", 443), new HttpHost("DCProxyCLY.i.smflc.co.jp", 443) };
		//Modify By YangYi 20150706 End 大塚個人NG結果返信ーProxyサーバー変更.
		// 送信前に「大塚商会審査結果テーブル」の「審査結果送信ステータス」に1：送信中、審査結果送信日付、審査結果送信時刻(SYSTEM)をセトする
		sendOtsukaVo.setSendinfostatus("1");
		
		sendToESBDao.updateSendinfostatus(sendOtsukaVo);
		
		for (int index = 0; index < 5; index ++) {
			logger.info("第" + (index + 1) + "回の大塚へ送信開始");
			try {
				if (sendRetInfoToOtsuka(otuskaURL, httpHosts, vo, index, sendOtsukaVo)) {
					break;
				}
			} catch (Exception e) {
				logger.error("第" + (index + 1) + "回の大塚へ送信エラー発生" + e);
				
				// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に9：受信エラーをセットする
				sendOtsukaVo.setRecinfostatus("9");
				
				sendToESBDao.updateRecinfostatus(sendOtsukaVo);
				
				// エラーログテーブルにエラー情報を登録前、登録内容を準備
				ErrorLogVo errorLogVo = new ErrorLogVo();
				// シーケンスNO
				errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
				// 調査依頼管理№
				errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
				// 処理名
				errorLogVo.setSyorinm("与信依頼データ取込処理");
				// エラー表題
		        errorLogVo.setErrortitle("個人のデータは第" + (index + 1) + "回の大塚へ送信エラー発生");
		        // エラー内容
		        errorLogVo.setErrormsg("個人のデータは第" + (index + 1) + "回の大塚へ送信エラー発生" + e);
		        // エラーログテーブルにエラー情報を登録
		        insertIntoErrorLog(errorLogVo);
				continue;
			}
			
			logger.info("第" + (index + 1) + "回の大塚へ送信終了");
		}
		
		logger.info("going out " + className + ".sendNGRetInfoToOtsuka");
	}
	
	/**
	 * 大塚へ送信する
	 * <br>
	 * @param otuskaURL
	 * @param httpHosts
	 * @return 
	 */
	private boolean sendRetInfoToOtsuka (String otuskaURL, HttpHost[] httpHosts, GetDataFromOtsukaVo vo, int index, SendOtsukaVo sendOtsukaVo) throws Exception {
		logger.info("going into " + className + ".sendRetInfoToOtsuka");
		
		// 大塚へ送信状態フラグ true:成功/false:失敗
		boolean sendRetInfoFlg = false;
		
		// httpClient
		HttpClient httpClient = new DefaultHttpClient();
		// timeout時間設定
		HttpConnectionParams.setConnectionTimeout(httpClient.getParams(), 90000);   
		HttpConnectionParams.setSoTimeout(httpClient.getParams(), 90000);
		// 代理を設定
		//httpClient.getParams().setParameter(ConnRoutePNames.DEFAULT_PROXY, httpHosts[index]);
		
		// Get送信
		HttpGet httpGet=new HttpGet(otuskaURL);
		HttpResponse response = null;
		try {
			response = httpClient.execute(httpGet);
		} catch (Exception e) {
			logger.error("大塚へNG審査結果を送信して、エラー発生" + e);
			
			// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に9：受信エラーをセットする
			sendOtsukaVo.setRecinfostatus("9");
			
			sendToESBDao.updateRecinfostatus(sendOtsukaVo);
			
			// エラーログテーブルにエラー情報を登録前、登録内容を準備
			ErrorLogVo errorLogVo = new ErrorLogVo();
			// シーケンスNO
			errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
			// 調査依頼管理№
			errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
			// 処理名
			errorLogVo.setSyorinm("与信依頼データ取込処理");
			// エラー表題
	        errorLogVo.setErrortitle("個人のデータは大塚へNG審査結果を送信失敗");
	        // エラー内容
	        errorLogVo.setErrormsg("個人のデータは大塚へNG審査結果を送信失敗" + e);
	        // エラーログテーブルにエラー情報を登録
	        insertIntoErrorLog(errorLogVo);
		}
		
		logger.info("返信レスポンスの状態=[" + response.getStatusLine().getStatusCode() + "]");
		if(response.getStatusLine().getStatusCode()==200){
			String result=EntityUtils.toString(response.getEntity());
			
			// 「大塚商会審査結果テーブル」の「審査結果送信ステータス」に2：送信済、審査結果受信日付、審査結果受信時刻をセットする
			sendOtsukaVo.setSendinfostatus("2");
			
			sendToESBDao.updateSendinfostatus(sendOtsukaVo);
			
			logger.info("返信レスポンスの内容=[" + result + "]");
			if (result != null) {
				if(result.indexOf("<resvflg>") != -1 && result.indexOf("</resvflg>") != -1){
					String strResvflg = result.substring(result.indexOf("<resvflg>")+9,result.indexOf("</resvflg>"));
					String[] strRECINFOSTATUS = strResvflg.split(",");
					if(strRECINFOSTATUS.length >= 3){
						logger.info("返信レスポンスの内容の受信結果=[" + strRECINFOSTATUS[2] + "]");
						
						// 成功
						if (SystemConstant.RESVFLG_SUCCESS.equals(strRECINFOSTATUS[2])) {
							logger.info("大塚へNG審査結果を送信成功、返信レスポンスのの内容の受信結果は成功です！");
							
							// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に1：受信成功をセットする
							sendOtsukaVo.setRecinfostatus("1");
							
							sendToESBDao.updateRecinfostatus(sendOtsukaVo);
							
							// エラーログテーブルにエラー情報を登録前、登録内容を準備
							ErrorLogVo errorLogVo = new ErrorLogVo();
							// シーケンスNO
							errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
							// 調査依頼管理№
							errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
							// 処理名
							errorLogVo.setSyorinm("与信依頼データ取込処理");
							// エラー表題
					        errorLogVo.setErrortitle("個人のデータは大塚へNG審査結果を送信成功");
					        // エラー内容
					        errorLogVo.setErrormsg("返信レスポンスの内容にを受信結果は成功です！");
					        // エラーログテーブルにエラー情報を登録
					        insertIntoErrorLog(errorLogVo);
							// 大塚へ送信状態フラグ true:成功
					        sendRetInfoFlg = true;
						}
						// 失敗
						else if (SystemConstant.RESVFLG_FAILURE.equals(strRECINFOSTATUS[2])) {
							logger.error("大塚へNG審査結果を送信成功、返信レスポンスの内容の受信結果は失敗です！");
							
							// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に2：受信失敗をセットする
							sendOtsukaVo.setRecinfostatus("2");
							
							sendToESBDao.updateRecinfostatus(sendOtsukaVo);
							
							// エラーログテーブルにエラー情報を登録前、登録内容を準備
							ErrorLogVo errorLogVo = new ErrorLogVo();
							// シーケンスNO
							errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
							// 調査依頼管理№
							errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
							// 処理名
							errorLogVo.setSyorinm("与信依頼データ取込処理");
							// エラー表題
					        errorLogVo.setErrortitle("個人のデータは大塚へNG審査結果を送信成功");
					        // エラー内容
					        errorLogVo.setErrormsg("返信レスポンスの内容にを受信結果は失敗です！");
					        // エラーログテーブルにエラー情報を登録
					        insertIntoErrorLog(errorLogVo);
						} 
						// その他
						else {
							logger.error("大塚へNG審査結果を送信成功、返信レスポンスの内容の受信結果はその他です！");
							
							// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に9：受信エラーをセットする
							sendOtsukaVo.setRecinfostatus("9");
							
							sendToESBDao.updateRecinfostatus(sendOtsukaVo);
							
							// エラーログテーブルにエラー情報を登録前、登録内容を準備
							ErrorLogVo errorLogVo = new ErrorLogVo();
							// シーケンスNO
							errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
							// 調査依頼管理№
							errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
							// 処理名
							errorLogVo.setSyorinm("与信依頼データ取込処理");
							// エラー表題
					        errorLogVo.setErrortitle("個人のデータは大塚へNG審査結果を送信成功");
					        // エラー内容
					        errorLogVo.setErrormsg("返信レスポンスの内容にを受信結果はその他です！受信結果=[" + strRECINFOSTATUS[2] + "]");
					        // エラーログテーブルにエラー情報を登録
					        insertIntoErrorLog(errorLogVo);
						}
					} else {
						logger.error("大塚へNG審査結果を送信成功、返信レスポンスの内容にを受信結果を見つかりません！");
						
						// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に9：受信エラーをセットする
						sendOtsukaVo.setRecinfostatus("9");
						
						sendToESBDao.updateRecinfostatus(sendOtsukaVo);
						
						// エラーログテーブルにエラー情報を登録前、登録内容を準備
						ErrorLogVo errorLogVo = new ErrorLogVo();
						// シーケンスNO
						errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
						// 調査依頼管理№
						errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
						// 処理名
						errorLogVo.setSyorinm("与信依頼データ取込処理");
						// エラー表題
				        errorLogVo.setErrortitle("個人のデータは大塚へNG審査結果を送信成功");
				        // エラー内容
				        errorLogVo.setErrormsg("返信レスポンスの内容にを受信結果を見つかりません");
				        // エラーログテーブルにエラー情報を登録
				        insertIntoErrorLog(errorLogVo);
					}
				} else {
					logger.error("大塚へNG審査結果を送信成功、返信レスポンスの内容に<resvflg>を見つかりません！");
					
					// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に9：受信エラーをセットする
					sendOtsukaVo.setRecinfostatus("9");
					
					sendToESBDao.updateRecinfostatus(sendOtsukaVo);
					
					// エラーログテーブルにエラー情報を登録前、登録内容を準備
					ErrorLogVo errorLogVo = new ErrorLogVo();
					// シーケンスNO
					errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
					// 調査依頼管理№
					errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
					// 処理名
					errorLogVo.setSyorinm("与信依頼データ取込処理");
					// エラー表題
			        errorLogVo.setErrortitle("個人のデータは大塚へNG審査結果を送信成功");
			        // エラー内容
			        errorLogVo.setErrormsg("返信レスポンスの内容に<resvflg>を見つかりません");
			        // エラーログテーブルにエラー情報を登録
			        insertIntoErrorLog(errorLogVo);
				}
			} else {
				logger.error("大塚へNG審査結果を送信成功、返信レスポンスの内容=null！");
				
				// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に9：受信エラーをセットする
				sendOtsukaVo.setRecinfostatus("9");
				
				sendToESBDao.updateRecinfostatus(sendOtsukaVo);
				
				// エラーログテーブルにエラー情報を登録前、登録内容を準備
				ErrorLogVo errorLogVo = new ErrorLogVo();
				// シーケンスNO
				errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
				// 調査依頼管理№
				errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
				// 処理名
				errorLogVo.setSyorinm("与信依頼データ取込処理");
				// エラー表題
		        errorLogVo.setErrortitle("個人のデータは大塚へNG審査結果を送信成功");
		        // エラー内容
		        errorLogVo.setErrormsg("返信レスポンスの内容=null");
		        // エラーログテーブルにエラー情報を登録
		        insertIntoErrorLog(errorLogVo);
			}
		} else {
			logger.error("返信レスポンスの状態!=200,大塚へNG審査結果を送信失敗！");
			
			// 「大塚商会審査結果テーブル」の「審査結果受信ステータス」に9：受信エラーをセットする
			sendOtsukaVo.setRecinfostatus("9");
			
			sendToESBDao.updateRecinfostatus(sendOtsukaVo);
			
			// エラーログテーブルにエラー情報を登録前、登録内容を準備
			ErrorLogVo errorLogVo = new ErrorLogVo();
			// シーケンスNO
			errorLogVo.setNumseq(String.valueOf(vo.getNumseq()));
			// 調査依頼管理№
			errorLogVo.setIraino(StringUtil.nullToBlank(vo.getIraino()));
			// 処理名
			errorLogVo.setSyorinm("与信依頼データ取込処理");
			// エラー表題
	        errorLogVo.setErrortitle("個人のデータは大塚へNG審査結果を送信失敗");
	        // エラー内容
	        errorLogVo.setErrormsg("返信レスポンスの状態!=200");
	        // エラーログテーブルにエラー情報を登録
	        insertIntoErrorLog(errorLogVo);
		}
		
		logger.info("going out " + className + ".sendRetInfoToOtsuka");
		return sendRetInfoFlg;
	}
	
	//ADD 2013/06/06 Jiangmq SBK:0009900023 既存申込チェック Start
	/**
	 * 大塚から取り込んだデータは、ITOで既に登録チェック
	 * <br>
	 * @param vo
	 * @return 存在した整理No
	 */
	public String isExistInITO (GetDataFromOtsukaVo vo) throws Exception {
		
		String existAplNo = SystemConstant.STRING_BLANK;
		
		List isExistList = sendToESBDao.isExistInITO(vo);
		
		// 存在する場合
		if (isExistList.size() > 0) {
			for (int index = 0 ; index < isExistList.size(); index ++) {
				if (!StringUtil.isEmpty(StringUtil.nullToBlank(String.valueOf(isExistList.get(index))))) {
					if (index == isExistList.size() - 1) {
						existAplNo += StringUtil.nullToBlank(String.valueOf(isExistList.get(index)));
					} else {
						existAplNo += StringUtil.nullToBlank(String.valueOf(isExistList.get(index))) + ",";
					}
				}
			}
		}
		
		return existAplNo;
	}
	//ADD 2013/06/06 Jiangmq SBK:0009900023 既存申込チェック End
	public WebserviceManager getWebserviceManager() {
		return webserviceManager;
	}

	public void setWebserviceManager(WebserviceManager webserviceManager) {
		this.webserviceManager = webserviceManager;
	}
}