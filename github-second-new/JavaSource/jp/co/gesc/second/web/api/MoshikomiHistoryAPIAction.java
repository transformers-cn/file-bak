package jp.co.gesc.second.web.api;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A02703Service;
import jp.co.gesc.second.valueobject.A007VO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;

/**
 * 
 * File Name: AddressAPIAction.java (申し込み履歴API)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2014/10/23		Tomy   　     新規作成
**/
public class MoshikomiHistoryAPIAction extends APIBaseAction {
	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		// gson化
		Gson gson = new Gson();

//		申込履歴情報：
//		取得方法：A02703ServiceImplのgetAplHistroy
//		パラメータ：String storeCode(ストアコード)
//		            String applicantkana_nm(申込者名)
//		            String phone_no1(電話番号1)
//		            String phone_no2(電話番号2)
//		            String phone_no3(電話番号3)
//		            String sessionId (sessionId)
//
//		戻る値：List<A007VO>
//		A007VO. AnkSessionId                    =>sessionId
//		                A007VO. AnkRequestNameKana              =>申込者名カナ
//		A007VO. AnkRequestNameKanji             =>申込者名漢字
//		A007VO. KnjStrTanTo                     =>案件担当者名
//		A007VO. KnjStatus                       =>ステータス
//		A007VO. OrgKnjBiko                      =>取組条件
//		A007VO. AnkRequestYmd                   =>受付日
//		A007VO. AnkTyumonNo                     =>承認番号
//		A007VO. KnjShoHin                       =>商品名
//		A007VO. PropertyNum                     =>数量
//		A007VO. PropertyNumNew                  =>他の物件台数
//		A007VO. Sum_cd                          =>本社コード
//		A007VO. KnjSeido                        =>制度
//		A007VO. MonthAmt                        =>月額リース料
//		A007VO. MoneyAmt                        =>申込金額
//		A007VO. NumRequestKin                   =>金額/支払総額
//		A007VO. CollectTimes                    =>期間/回数
//		A007VO. Partners_cd                     =>取引先CD
//		A007VO. Corporatedesignationba_cls      =>呼称（前・後） 区分CD
//		A007VO. Corporatedesignationba          =>呼称（前・後） 区分
//		A007VO. Corporatedesignation_cls        =>法人呼称CD
//		A007VO. Corporatedesignation            =>法人呼称
//		A007VO. ApplicantKanji_nm               =>法人名
//		A007VO. ApplicantKana_nm                =>法人名（フリガナ）
//		A007VO. Phone_no                        =>代表電話番号
//		A007VO. Postal_cd                       =>郵便番号
//		A007VO. Municipality_kanji_nm           =>住所
//		A007VO. AddressKanjiDetail_nm           =>以下住所
//		A007VO. AddressKanji_nm                 =>住所2
//		A007VO. Municipality_kana_nm            =>住所（フリガナ）
//		A007VO. AddressKanaDetail_nm            =>以下住所（フリガナ）
//		A007VO. AddressKana_nm                  =>住所2（フリガナ）
//		A007VO. Applicant_no                    => ITO取引先コード
//		A007VO. Shikucd                         =>市区コード

		// 申し込み履歴DataServiceの宣言
		A02703Service a02703Service = (A02703Service) getService("A02703_SERVICE", request);
		
		List<A007VO> a007VOList = a02703Service.getAplHistroy("SSGXXG", "ｶﾅ", "", "", "", "");
		
	
		// 申し込み履歴
		WriteJsonString(response,a007VOList);
		return null;
	}
}
