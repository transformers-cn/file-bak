package jp.co.smfl.second.service.impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.dto.IndyoshiKiDto;
import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.DateUtil;
import jp.co.smfl.base.util.KanaSearchUtil;
import jp.co.smfl.base.util.NumberUtil;
import jp.co.smfl.base.util.SearchIndyoshikiUtil;
import jp.co.smfl.base.util.StringCheck;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.UnicodeConverter;
import jp.co.smfl.second.dto.A006Dto;
import jp.co.smfl.second.dto.A006SubDto;
import jp.co.smfl.second.dto.A006SumDto;
import jp.co.smfl.second.dto.A027Dto01;
import jp.co.smfl.second.dto.UpdateDateDto;
import jp.co.smfl.second.mapper.A006Mapper;
import jp.co.smfl.second.service.A006Service;
import jp.co.smfl.second.service.SecondService;
import jp.co.smfl.second.service.UpdateDateService;

/**
 * 概要： A006ServiceImpl.java (契約内容照会サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
@Service
public class A006ServiceImpl extends BaseBusinessServiceImpl implements A006Service {
	
	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	A006Mapper a006Mapper;

	private SimpleDateFormat sdfNengetsu = new SimpleDateFormat("yyyyMM");
	
	// 月数
	int month;
	
	@Autowired
	UpdateDateService updateDateservice;
	
	@Autowired
	SecondService secondService;
	
	@Autowired
	SystemInfoService systemInfoService;
	
	/**
	 * <p>検索条件</p>
	 * 
	 * @param a006Dto
	 * @param mode
	 * @return A006Dto
	 */
	public A006Dto editDataForSearch(A006Dto a006Dto, String mode) {
		if (!"DWN".equals(mode)) {
			if (a006Dto.getAnkTyumonNo() != null && !"".equals(a006Dto.getAnkTyumonNo()) && a006Dto.getAnkTyumonNo().getBytes().length == 10) {
				a006Dto.setAnkSeino(a006Dto.getAnkTyumonNo());
			} else {
				a006Dto.setAnkMouym("");
				a006Dto.setAnkSeino("");
			}
			a006Dto.setAnkKentelno(a006Dto.getAnkTelno1() + a006Dto.getAnkTelno2() + a006Dto.getAnkTelno3());
		}
		if (!"3".equals(a006Dto.getIsContractFlg())) {
			// 指定された値により
			if (a006Dto.getKanryoNengetsu() != null && !"".equals(a006Dto.getKanryoNengetsu().trim())) {
				switch(Integer.parseInt(a006Dto.getKanryoNengetsu())){
				case 3:						// ２ヶ月以内分
					// 指定月数を決定
					month = 2;
					break;
				case 4:						// ３ヶ月以内分
					// 指定月数を決定
					month = 3;
					break;
				case 5:						// 半年以内分
					// 指定月数を決定
					month = 6;
					break;
				case 6:						// １年以内分
					// 指定月数を決定
					month = 12;
					break;
				case 7:						// ２年以内分
					// 指定月数を決定
					month = 24;
					break;
				default:	// その他
					// 何にもしない
				}
			}
			// 現在日付を取得
			Calendar cal = Calendar.getInstance();
			// 日付を年月文字列に
			a006Dto.setNengetsu(sdfNengetsu.format(cal.getTime()));
			// 現在日付のクローンを作成
			Calendar calClone = (Calendar)cal.clone();
			calClone.add(Calendar.MONTH, month-1);
			a006Dto.setZennengetsu(sdfNengetsu.format(calClone.getTime()));
			// 検索用の契約名称
			a006Dto.setKensakuKeiyakusyaName(a006Dto.getKensakuKeiyakusyaName());
			//検索用注文番号作成
			if(!StringUtil.isEmpty(a006Dto.getAnkMouym()) && !StringUtil.isEmpty(a006Dto.getAnkSeino())) {
				if (StringCheck.isNumberCheck(a006Dto.getAnkMouym())) {
					if(a006Dto.getAnkMouym().getBytes().length == 4&&
							Integer.parseInt(a006Dto.getAnkMouym().substring(2,4)) <= 12 &&
							Integer.parseInt(a006Dto.getAnkMouym().substring(0,2)) > 0){
			
						 String strAnkMosym = String.valueOf(DateUtil.chgWarekiToSeireki(Integer.parseInt(a006Dto.getAnkMouym())+"01","H"));
						 a006Dto.setAnkMouymWa(strAnkMosym.substring(0,6));
					}
				}
				a006Dto.setAnkMouymSei("20" + a006Dto.getAnkMouym());
			} else if("".equals(a006Dto.getAnkMouym()) && !"".equals(a006Dto.getAnkSeino())&&a006Dto.getAnkMouym().getBytes().length == 6) {
				a006Dto.setAnkSeino(a006Dto.getAnkSeino() + "1");
			}
		}
		return a006Dto;
	}
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a006Dto
	 * @param mode
	 * @return List
	 */
	public List<A006Dto> getSerachList(A006Dto a006Dto, String mode) throws Exception {
		// 既契約引用のカナ名検索
		if (StringUtil.isNotBlank(a006Dto.getKnjKenkeinam())) {
			logger.debug("カナ名　変換前==" + a006Dto.getKnjKenkeinam());
			String search_hojin_H = KanaSearchUtil.convertHojin(a006Dto.getKnjKenkeinam());
			String search_hojin_K = KanaSearchUtil.convertKojin(a006Dto.getKnjKenkeinam());
			logger.debug("法人カナ名　変換後==" + search_hojin_H);
			logger.debug("個人カナ名　変換後==" + search_hojin_K);
			a006Dto.setKnjKenkeinam(search_hojin_H);
			a006Dto.setKnjKenkeinamKojin(search_hojin_K);
		// 契約照会のカナ名検索
		} else if (StringUtil.isNotBlank(a006Dto.getKensakuKeiyakusyaName())) {
			logger.debug("カナ名　変換前=" + a006Dto.getKensakuKeiyakusyaName());
			String search_hojin_H = KanaSearchUtil.convertHojin(a006Dto.getKensakuKeiyakusyaName());
			String search_hojin_K = KanaSearchUtil.convertKojin(a006Dto.getKensakuKeiyakusyaName());
			logger.debug("法人カナ名　変換後=" + search_hojin_H);
			logger.debug("個人カナ名　変換後=" + search_hojin_K);
			a006Dto.setKensakuKeiyakusyaName(search_hojin_H);
			a006Dto.setKnjKenkeinamKojin(search_hojin_K);
		}
		List<A006SumDto> a006SumDtoList = null;
		if (!"3".equals(a006Dto.getIsContractFlg())) {
			a006SumDtoList = a006Mapper.getSerachListA006(editDataForSearch(a006Dto,mode));
			
		} else {
			a006SumDtoList = a006Mapper.getSerachListA006(a006Dto);
		}
		List<A006Dto> a006DtoList = editKeiyakuAndBukkenList(a006SumDtoList);
		// String kanryoYM;
		String zipno;
		String keino;
		// String storeCode = a006Dto.getStoreCode();
		if ((a006DtoList != null) && (a006DtoList.size() > 0)) {
			Iterator<A006Dto> iterator = a006DtoList.iterator();
			String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
			UpdateDateDto updateDateDto = updateDateservice.getAnkTblKsnymdList(ankTblName);
	        while(iterator.hasNext()){
	        	a006Dto = (A006Dto)iterator.next();
	        	if (!"DWN".equals(mode)) {
		        	// 金額を999,999に編集
		        	if ("0".equals(a006Dto.getNumGetgak())) {
		        		a006Dto.setNumGetgak("0");			// 月額
		        	} else {
		        		a006Dto.setNumGetgak(NumberUtil.formatNumber(a006Dto.getNumGetgak(),"###,###"));			// 月額
		        	}
		        	if ("0".equals(a006Dto.getNumKeikin())) {
		        		a006Dto.setNumKeikin("");	// 契約金額
		        	} else {
		        		a006Dto.setNumKeikin(NumberUtil.formatNumber(a006Dto.getNumKeikin(),"###,###"));	// 契約金額
		        	}
	        	} else {
	        		a006Dto.setNumGetgak(NumberUtil.formatNumber(a006Dto.getNumGetgak(),"###,###"));	// 月額にコマンを追加
	        		a006Dto.setNumKeikin(NumberUtil.formatNumber(a006Dto.getNumKeikin(),"###,###"));	// 契約金額にコマンを追加
		        	// 契約情報.取引種類区分は"3"以外の場合
		        	if (!"3".equals(a006Dto.getSecTorihikisyuruikbn())) {
		        		// 月額／支払総額
		        		// 契約情報.月額（２回目以降）は0以外の場合、
		        		if (!"0".equals(a006Dto.getNumGetgak())) {
		        			// 契約情報.月額（２回目以降）
		        			a006Dto.setMoneyAmt(a006Dto.getNumGetgak());
		        		} else {
							// 契約情報.契約金額
		        			a006Dto.setMoneyAmt(a006Dto.getNumKeikin());
						}
		        		// 期間／回数
		        		// 契約情報.契約回数　＋"ヶ月"
		        		a006Dto.setNumKeicnt(a006Dto.getNumKeicnt() + "ヶ月");
		        	} 
		        	// 契約情報.取引種類区分は"3"の場合、
		        	else if ("3".equals(a006Dto.getSecTorihikisyuruikbn())) {
		        		// 月額／支払総額
						// 契約情報.契約金額
		        		a006Dto.setMoneyAmt(a006Dto.getNumKeikin());
		        		// 期間／回数
		        		//契約情報.契約回数
		        		a006Dto.setNumKeicnt(a006Dto.getNumKeicnt() + "回");
					}
	        	}
	        	a006Dto.setOrderfileAmount(NumberUtil.formatNumber(a006Dto.getOrderfileAmount(),"###,###"));
	        	if(!StringUtil.isBlank(a006Dto.getOrderfileIssueDate())) {
	        		a006Dto.setOrderfileIssueDate(DateUtil.formatDate(a006Dto.getOrderfileIssueDate(),DateUtil.getFormatString("0")));
	        	}
				// 保守料
				if (!StringUtil.isBlank(a006Dto.getMfSubtotal())) {
					a006Dto.setMfSubtotal(NumberUtil.formatNumber(a006Dto.getMfSubtotal(), "###,###"));
				}
				// 手数料
				if (!StringUtil.isBlank(a006Dto.getHdlSubtotal())) {
					a006Dto.setHdlSubtotal(NumberUtil.formatNumber(a006Dto.getHdlSubtotal(), "###,###"));
				}
				// 他請求
				if (!StringUtil.isBlank(a006Dto.getCxlSubtotal())) {
					a006Dto.setCxlSubtotal(NumberUtil.formatNumber(a006Dto.getCxlSubtotal(), "###,###"));
				}
	        	a006Dto.setNumSotzango(this.getSouteiZandaka(a006Dto, updateDateDto));					// 想定残高
	        	a006Dto.setNumSotzango(NumberUtil.formatNumber(a006Dto.getNumSotzango(),"###,###"));	// 想定残高
				// 想定残高のメッセージ設定：　「（xx月xx日引落後）」を表示
	        	a006Dto.setZangoMsg(getZengoMsg(a006Dto, updateDateDto, a006Dto.getNumSotzango()));
				// SECOND利用区分 = 0 の場合
				if ("0".equals(a006Dto.getAnkSecondRkbn())) {
					// 『＊＊＊　●●月○○日現在』を編集。
					String zangoMsg2 = "＊＊＊　" + updateDateDto.getAnkTblKsnymdWeek().substring(4, 6) + "月"
							+ updateDateDto.getAnkTblKsnymdWeek().substring(6) + "日現在";
					// 「（xx月xx日引落後）」 + 『＊＊＊　●●月○○日現在』を設定。
					a006Dto.setZangoMsg(a006Dto.getZangoMsg() + zangoMsg2);
				}
	        	// 日付をH99.99に編集
	        	String ankKanym = StringUtil.trimAll(a006Dto.getAnkKanym());
	        	if (StringUtil.isBlank(ankKanym)) {
	        		a006Dto.setAnkKanym("");
	        	} else {
	        		a006Dto.setAnkKanym(DateUtil.formatDate(String.valueOf(this.getDate(ankKanym)),DateUtil.getFormatMonthString("0")));
	        	}
	        	// 郵便番号を999-9999に編集
	        	zipno = a006Dto.getAnkZipno();
	        	if (zipno == null) {
	        		a006Dto.setAnkZipno("");
	        	} else if (zipno.length() < 3) {
	        		a006Dto.setAnkZipno(zipno);
	        	} else {
	        		a006Dto.setAnkZipno(zipno.substring(0, 3) + "-" + zipno.substring(3));
	        	}
	        	//申込日≠ブランク　かつ　整理番号≠ブランクの場合
	        	if(!"".equals(a006Dto.getAnkMouym()) && a006Dto.getAnkMouym() !=null && !"".equals(a006Dto.getAnkSeino()) 
	        	   && a006Dto.getAnkSeino() !=null){
	        		a006Dto.setAnkTyumonNo(a006Dto.getAnkSeino());
	        	}else{
	        		a006Dto.setAnkTyumonNo("");//承認番号
	        	}
	        	// 契約番号表示処理
	        	// 相手先契約番号 ”ankAKeino”の値はNULLの場合、新データと認識する
	        	if (!StringUtil.isBlank(a006Dto.getAnkKeinoOld())) {
	        		// 新データの契約番号は　契約番号で表示する
	        		keino = a006Dto.getAnkKeino().substring(0, 9) + "-" +a006Dto.getAnkKeino().substring(9, 11) + "(" + a006Dto.getAnkKeinoOld() + ")"; 
		        // 相手先契約番号 ”ankAKeino”の値はNULL以外の場合、旧データと認識する
	        	} else {
	        		// 旧データの契約番号は　相手先契約営業部コード △相手先契約番号（ANKAKEIEIGCD△ANKAKEINO）で表示する
	        		keino = a006Dto.getAnkKeino().substring(0, 9) + "-" +a006Dto.getAnkKeino().substring(9, 11);
	        	}
	        	a006Dto.setAnkKeino(keino);
	        	String org_kiyakuName = a006Dto.getKnjKeinam();
	        	// String chg_kiyakuName = convertName(a006Dto.getKnjKeinam());
	        			        	
	        	// 法人個人区分（ankkohokbn）　　０，１ の場合　契約者名（knjkeinam）を表示 (社内と社外、契約者名編集なし)
	        	if ("0".equals(a006Dto.getAnkKohokbn()) || "1".equals(a006Dto.getAnkKohokbn())) {
	        		a006Dto.setKnjKeinam(org_kiyakuName);		        		
	        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が ２ の場合　屋号（knjyago）を表示 (社内と社外)	
	        	} else if ("2".equals(a006Dto.getAnkKohokbn()) && "1".equals(a006Dto.getAnkKeinamkbn())) {
	        		a006Dto.setKnjKeinam(StringUtil.nullToBlank(a006Dto.getKnjYago()));		        		
	        	// 法人個人区分（ankkohokbn）　　２ の場合で、かつ　契約者名表示区分(ankkeinamkbn)　が １ の場合	
	        	} else if ("2".equals(a006Dto.getAnkKohokbn()) && "0".equals(a006Dto.getAnkKeinamkbn())) {
	        		  a006Dto.setKnjKeinam(org_kiyakuName);
	        	}
	        	// 法人個人区分が"3"（個人） の場合
	        	else if ("3".equals(a006Dto.getAnkKohokbn())) {
					//契約者名を表示 
	        		a006Dto.setKnjKeinam(org_kiyakuName);
				}
				// 契約者名
				a006Dto.setKnjKeinam(UnicodeConverter.toEncodedString(a006Dto.getKnjKeinam(), "MS932"));
				logger.debug("契約者>>" + a006Dto.getKnjKeinam());

				// 商品名(代表物件名)
				a006Dto.setKnjHinnam(UnicodeConverter.toEncodedString(a006Dto.getKnjHinnam(), "MS932"));
				logger.debug("代表物件>>" + a006Dto.getKnjHinnam());

				// 住所
				a006Dto.setKnjJusho(UnicodeConverter.toEncodedString(a006Dto.getKnjJusho(), "MS932"));
				logger.debug("住所>>" + a006Dto.getKnjJusho());

				// 販売店
				a006Dto.setDealernm(UnicodeConverter.toEncodedString(a006Dto.getDealernm(), "MS932"));
				logger.debug("販売店>>" + a006Dto.getDealernm());

				// 供給先1
				a006Dto.setSupplynm1(UnicodeConverter.toEncodedString(a006Dto.getSupplynm1(), "MS932"));
				logger.debug("供給先1>>" + a006Dto.getSupplynm1());

				// 供給先2
				a006Dto.setSupplynm2(UnicodeConverter.toEncodedString(a006Dto.getSupplynm2(), "MS932"));
				logger.debug("供給先2>>" + a006Dto.getSupplynm2());
	        }
			
		}
		
		return a006DtoList;
	}
	/**
	 * @param dataBean
	 * @return 0/1 正常/エァー 
	 * @throws Exception
	 */
	public Map<String, Object> checkErrorInput(A006Dto dataBean) throws Exception {
		Map<String, Object> checkResult = new HashMap<>();
		List<BusinessMessage> businessMessagesList = new ArrayList<>();
		String flag = "0";
		// 引用契約照会モードのバリデーションチェック
		if ("1".equals(dataBean.getFlag())) {
			//検索用法人名 桁数チェック （0桁以上60桁以下入力チェック）
			if (StringUtil.isNotEmpty(dataBean.getKnjKenkeinam())) { 
				if (dataBean.getKnjKenkeinam().getBytes().length > SystemConstant.MAX_KENSAKUKEIYAKUSYANAME) {
					businessMessagesList.add(new BusinessMessage("",
							MessageConstant.ERR014, 
							addBusinessMessages(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_KENSAKUKEIYAKUSYANAME, String.valueOf(SystemConstant.MAX_KENSAKUKEIYAKUSYANAME / 2)})));
//					addBusinessMessage(MessageConstant.ERR014, new String[]{SystemConstant.STRMSG_KENSAKUKEIYAKUSYANAME, String.valueOf(SystemConstant.MAX_KENSAKUKEIYAKUSYANAME / 2)});
					flag = "1";
				}
			}
			
			//検索用電話番号 書式チェック
			if(!StringUtil.isEmpty(dataBean.getAnkKentelno())) {
				if (!StringCheck.isNumberCheck(dataBean.getAnkKentelno())) { //共通化対応　Mod chenxf 2009/11/10
					businessMessagesList.add(new BusinessMessage("errors"+ SystemConstant.Error_ANKKENTELNO,
							MessageConstant.ERR079, 
							addBusinessMessages(MessageConstant.ERR079)));
//					addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_ANKKENTELNO);
					flag = "1";
				}
			
				//検索用電話番号 桁数チェック （0桁以上14桁以下入力チェック
				if (dataBean.getAnkKentelno().getBytes().length > SystemConstant.MAX_ANKKENTELNO) {
					businessMessagesList.add(new BusinessMessage("errors"+ SystemConstant.Error_ANKKENTELNO,
							MessageConstant.ERR082, 
							addBusinessMessages(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_ANKKENTELNO)})));
//					addBusinessMessage(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_ANKKENTELNO)},SystemConstant.Error_ANKKENTELNO);
					flag = "1";
				}
			}
			
		// 契約一覧照会モードのバリデーションチェック	
		} else {
			if(!StringUtil.isEmpty(dataBean.getAnkKentelno())) {
				//検索用電話番号 桁数チェック （0桁以上14桁以下入力チェック
				if (dataBean.getAnkKentelno().getBytes().length > SystemConstant.MAX_ANKKENTELNO) {
					businessMessagesList.add(new BusinessMessage("errors"+ SystemConstant.Error_ANKKENTELNO,
							MessageConstant.ERR082, 
							addBusinessMessages(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_ANKKENTELNO)})));
//					addBusinessMessage(MessageConstant.ERR082, new String[]{String.valueOf(SystemConstant.MAX_ANKKENTELNO)},SystemConstant.Error_ANKKENTELNO);
					flag = "1";
				}
			}
		}
		
		checkResult.put("flag", flag);
		checkResult.putIfAbsent("businessMessages", businessMessagesList);
		return checkResult;
	}

	/**
	 * 変えてグループを数えます
	 * @param selectCollection
	 * @return CTSDto[]
	 */
	public CTSDto[] convertSelectCollection(CTSDto[] selectCollection) {
			
		CTSDto[] newSelectCollection = new  CTSDto[selectCollection.length - 1];
		
		for (int i=0; i<newSelectCollection.length;i++) {
			newSelectCollection[i] = selectCollection[i + 1];
		}
						
		return newSelectCollection;
	}
	
	/**
	 * エラーメッセージを出力
	 * 
	 * @param errMsg　エラーメッセージ
	 */
	public void setMessage(String errMsg){
		addBusinessMessage(errMsg);
	}
	
	// 廃止
//	/**
//	 * <p>検索条件により、一覧検索</p>
//	 * 
//	 * @param a006Dto
//	 * @return List
//	 */
//	public List<A006Dto> getSearchShiten(A006Dto a006Dto) {
//		if(a006Dto.getAnkStrcd()!=null &&!"".equals(a006Dto.getAnkStrcd())){
//			a006Dto.setSearchShiten("");
//		}
//		List<A006Dto> list = a006Mapper.getSearchShiten(a006Dto);
//		//郵便番号はXXX－XXXXで表示
//		for (int index = 0;index < list.size(); index ++) {
//			A006Dto itemA006Dto = (A006Dto) list.get(index);
//			String zipNo = StringUtil.nullToBlank(itemA006Dto.getAnkZipno());
//			if (zipNo.length() > 3) {
//				itemA006Dto.setAnkZipno(zipNo.substring(0, 3) + "-" + zipNo.substring(3));
//			}
//		}
//		return list;
//	}

	// 廃止
//	/**
//	 * 解約したい契約を取得する
//	 * 
//	 * @param a006Dto
//	 * @return List
//	 */
//	public List<A006Dto> getKaiyaku(A006Dto a006Dto) throws Exception {
//
//		List<A006SumDto> a006SumDtoList = a006Mapper.getKaiyaku(a006Dto);
//
//		return editKeiyakuAndBukkenList(a006SumDtoList);
//	}
	
	/**
	 * 判断用Keyを編集する
	 * 
	 * @param numleasecnt
	 * @param ankkeino
	 * @return 編集後Key
	 */
	private String editKey(String numleasecnt, String ankkeino) {

		StringBuffer key = new StringBuffer();
		
		key.append(numleasecnt);
		key.append("_");
		key.append(ankkeino);
		
		return key.toString();
	}
	
	/**
	 * 契約/物件を編集する
	 * 
	 * @param a006SumDtoList
	 * @return 契約/物件
	 * @throws Exception
	 */
	private List<A006Dto> editKeiyakuAndBukkenList(List<A006SumDto> a006SumDtoList) throws Exception {
		SearchIndyoshikiUtil sIndyoshikiUtil = new SearchIndyoshikiUtil(systemInfoService);
		// 物件情報リストを初期化する
		List<A006SubDto> a006SubDtoList = null;
		// 契約リストを初期化する
		List<A006Dto> a006DtoList = null;
		if (a006SumDtoList != null && a006SumDtoList.size() > 0) {
			// 契約リストを新規する
			a006DtoList = new ArrayList<A006Dto>();
			// 判断用再リース回数
			String numleasecnt = null;
			// 判断用契約番号
			String ankkeino = null;
			// 契約リストDTO
			A006Dto a006Dto_Tem = null;
			// 物件情報リストDTO
			A006SubDto a006SubDto_tem = null;
			for (int index = 0; index < a006SumDtoList.size(); index++) {
				A006SumDto a006SumDto = a006SumDtoList.get(index);
				//様式マッピングリスト情報取得
				IndyoshiKiDto getindyoshiKi= sIndyoshikiUtil.getIndyoshiKiDto(a006SumDto.getTorihikisyuruikbn(), null, a006SumDto.getYoshikiNo(), a006SumDto.getCoopmsNo());
				if(!StringUtil.isBlank(getindyoshiKi)){
					//SECOND表示様式名称をセットする
					a006SumDto.setIndYoshikiName(getindyoshiKi.getIndYoshikiName());
					// 「メンテナンス業務手数料」の表示有無(1：表示、0：非表示)
					if ("721".equals(getindyoshiKi.getItoYoshikiCd())
							&& !StringUtil.isBlank(a006SumDto.getMfSubtotal())) {
						a006SumDto.setMfShowFlg("1");
					} else {
						a006SumDto.setMfShowFlg("0");
					}
					// 「手数料等」の表示有無(1：表示、0：非表示)
					if (!"810".equals(getindyoshiKi.getItoYoshikiCd()) && !"820".equals(getindyoshiKi.getItoYoshikiCd())
							&& !StringUtil.isBlank(a006SumDto.getHdlSubtotal())) {
						a006SumDto.setHdlShowFlg("1");

					} else {
						a006SumDto.setHdlShowFlg("0");
					}
				}
				// 「他請求」の表示有無(1：表示、0：非表示)
				if ("6".equals(a006SumDto.getMoukei()) && !StringUtil.isBlank(a006SumDto.getCxlSubtotal())) {
					a006SumDto.setCxlShowFlg("1");
				} else {
					a006SumDto.setCxlShowFlg("0");
				}
				if (ankkeino == null) {
					// 判断用契約番号
					ankkeino = a006SumDto.getAnkKeino();
					// 判断用再リース回数
					numleasecnt = a006SumDto.getNumleasecnt();
					// 契約リストDTOを初期化する
					a006Dto_Tem = new A006Dto();
					// 契約情報編集する
					BeanUtils.copyProperties(a006Dto_Tem, a006SumDto);
					// 物件番号<>NULL
					if (StringUtil.isNotEmpty(a006SumDto.getAnkbushucd())) {
						// 物件情報リストを初期化する
						a006SubDtoList = new ArrayList<A006SubDto>();
						// 物件情報リストDTOを初期化する
						a006SubDto_tem = new A006SubDto();
						// 物件情報編集
						// 物件名
						a006SumDto.setKnjbushukjnm(UnicodeConverter.toEncodedString(a006SumDto.getKnjbushukjnm(), "MS932"));
						// メーカー名
						a006SumDto.setKnjmekanm(UnicodeConverter.toEncodedString(a006SumDto.getKnjmekanm(), "MS932"));
						// 型式
						a006SumDto.setAnkkata(UnicodeConverter.toEncodedString(a006SumDto.getAnkkata(), "MS932"));
						// 物件設置先
						a006SumDto.setKnjsechijusho(UnicodeConverter.toEncodedString(a006SumDto.getKnjsechijusho(), "MS932"));
						//台数
						a006SumDto.setNumtaisuu(NumberUtil.formatNumber(a006SumDto.getNumtaisuu(), "###,###"));
						BeanUtils.copyProperties(a006SubDto_tem, a006SumDto);
						//残価
						a006SubDto_tem.setAnkzanka(NumberUtil.formatNumber(a006SubDto_tem.getAnkzanka(), "###,###"));
						a006SubDtoList.add(a006SubDto_tem);
					}
				} else {
					if (editKey(numleasecnt, ankkeino).equals(
							editKey(a006SumDto.getNumleasecnt(), a006SumDto.getAnkKeino()))) {
						// 物件情報リストDTOを新規する
						a006SubDto_tem = new A006SubDto();
						// 物件情報編集
						// 物件名
						a006SumDto.setKnjbushukjnm(UnicodeConverter.toEncodedString(a006SumDto.getKnjbushukjnm(), "MS932"));
						// メーカー名
						a006SumDto.setKnjmekanm(UnicodeConverter.toEncodedString(a006SumDto.getKnjmekanm(), "MS932"));
						// 型式
						a006SumDto.setAnkkata(UnicodeConverter.toEncodedString(a006SumDto.getAnkkata(), "MS932"));
						// 物件設置先
						a006SumDto.setKnjsechijusho(UnicodeConverter.toEncodedString(a006SumDto.getKnjsechijusho(), "MS932"));
						a006SumDto.setNumtaisuu(NumberUtil.formatNumber(a006SumDto.getNumtaisuu(), "###,###"));
						BeanUtils.copyProperties(a006SubDto_tem, a006SumDto);
						a006SubDto_tem.setAnkzanka(NumberUtil.formatNumber(a006SubDto_tem.getAnkzanka(), "###,###"));
						a006SubDtoList.add(a006SubDto_tem);
					} else {
						// 契約リストDTOに物件情報リストを設定する
						a006Dto_Tem.setItemSub(a006SubDtoList);
						// 契約リストに契約リストDTOを設定する
						a006DtoList.add(a006Dto_Tem);
						// 判断用契約番号
						ankkeino = a006SumDto.getAnkKeino();
						// 判断用再リース回数
						numleasecnt = a006SumDto.getNumleasecnt();
						// 契約リストDTOを新規する
						a006Dto_Tem = new A006Dto();
						// 契約情報編集する
						BeanUtils.copyProperties(a006Dto_Tem, a006SumDto);
						// 物件情報リストを初期化する
						a006SubDtoList = null;
						if (StringUtil.isNotEmpty(a006SumDto.getAnkbushucd())) {
							// 物件情報リストを新規する
							a006SubDtoList = new ArrayList<A006SubDto>();
							// 物件情報リストDTOを新規する
							a006SubDto_tem = new A006SubDto();
							// 物件情報編集
							// 物件名
							a006SumDto.setKnjbushukjnm(UnicodeConverter.toEncodedString(a006SumDto.getKnjbushukjnm(), "MS932"));
							// メーカー名
							a006SumDto.setKnjmekanm(UnicodeConverter.toEncodedString(a006SumDto.getKnjmekanm(), "MS932"));
							// 型式
							a006SumDto.setAnkkata(UnicodeConverter.toEncodedString(a006SumDto.getAnkkata(), "MS932"));
							// 物件設置先
							a006SumDto.setKnjsechijusho(UnicodeConverter.toEncodedString(a006SumDto.getKnjsechijusho(), "MS932"));
							a006SumDto.setNumtaisuu(NumberUtil.formatNumber(a006SumDto.getNumtaisuu(), "###,###"));
							BeanUtils.copyProperties(a006SubDto_tem, a006SumDto);
							a006SubDto_tem.setAnkzanka(NumberUtil.formatNumber(a006SubDto_tem.getAnkzanka(), "###,###"));
							a006SubDtoList.add(a006SubDto_tem);
						}
					}
				}
				// 最終件処理
				if (index == a006SumDtoList.size() - 1) {
					// 契約リストDTOに物件情報リストを設定する
					if (a006SubDtoList == null) {
						a006SubDtoList = new ArrayList<A006SubDto>();
					}
					a006Dto_Tem.setItemSub(a006SubDtoList);
					// 契約リストに契約リストDTOを設定する
					a006DtoList.add(a006Dto_Tem);
				}
			}
		}
		return a006DtoList;
	}
	
	/*
	 * 日付を文字列を元に設定する
	 */
	public int getDate(String ankKanym) {
		// 日付を保持します
        GregorianCalendar calendar = new GregorianCalendar();
    	if (ankKanym == null || "".equals(ankKanym)) {
    		// 年を設定します。
            calendar.set(Calendar.YEAR, 0);
    		// 月を設定します。
            calendar.set(Calendar.MONTH, 0 - 1);
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
    	} else if (ankKanym.length() <= 2) {
    		int year = Integer.parseInt(ankKanym);
    		// 年を設定します。
            calendar.set(Calendar.YEAR, year);
    		// 月を設定します。
            calendar.set(Calendar.MONTH, 0 - 1);
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
    	} else {
    		int length = ankKanym.length( );
    		int year = Integer.parseInt(ankKanym.substring(0, length-2));
    		int month = Integer.parseInt(ankKanym.substring(length-2));
    		// 既に２桁年の範囲外ならそのままとする
            if (year >= 0 && year < 100) {
            	// ３桁以下ならしきい値で区切って４桁に変換
            	if (year < 50) {
            		year = year + 2000;
            	} else {
            		year = year + 1900;
            	}
            }
            // 年を設定します。
            calendar.set(Calendar.YEAR, year);
    		// 月を設定します。
            calendar.set(Calendar.MONTH, month - 1);
            // 日を設定します。
            calendar.set(Calendar.DAY_OF_MONTH, 10);
    	}
        
        int month = calendar.get(Calendar.MONTH) + 1;
        
        return Integer.parseInt("" + calendar.get(Calendar.YEAR) + StringUtil.zeroPadding(""+month,2) + calendar.get(Calendar.DATE));
			
	}	
	
	/**
	 * 想定残高を計算。
	 * 
	 * ①　取込日付（バッチ）を取得
     * ・SECOND利用サプライヤ（SECOND利用区分 ≠ 0）の場合	=>	取込日付（バッチ）= 契約データ更新日付．更新日付（日次連携用:UN2M203.ANKTBLKSNYMD）
     * ・上記以外（SECOND利用区分 = 0）の場合			=>	取込日付（バッチ）= 契約データ更新日付．更新日付（週次連携用:UN2M203.ANKTBLKSNYMD_WEEK）
     * 
     * ②　想定残高を取得
     * ・取込日付（バッチ）の日>=契約情報．支払日の場合	=>	契約情報．想定残高（後）を設定
     * ・上記以外の場合							=>	契約情報．想定残高（前）を設定
     * 
     * @return 想定残高
     */
	public String getSouteiZandaka(A006Dto a006Dto, UpdateDateDto updateDateDto) {
		// 取込日付（バッチ）を取得。
		String keiyakuBatchDate = "";
		if ("0".equals(a006Dto.getAnkSecondRkbn())) {
			if (!StringUtil.isBlank(updateDateDto.getAnkTblKsnymdWeek())) {
				keiyakuBatchDate = updateDateDto.getAnkTblKsnymdWeek();
			}
		} else {
			if (!StringUtil.isBlank(updateDateDto.getAnkTblKsnymd())) {
				keiyakuBatchDate = updateDateDto.getAnkTblKsnymd();
			}
		}
		// 想定残高（前）
		Long numSotzanzen = Long.valueOf(a006Dto.getNumSotzanzen());
        if (a006Dto.getNumSotzanzen() == null || "".equals(a006Dto.getNumSotzanzen())) {
        	numSotzanzen = 0L;
        }
        long souteiZan = numSotzanzen;
		if (!StringUtil.isBlank(keiyakuBatchDate) && keiyakuBatchDate.length() == 8) {
			// 取込日付（バッチ）の日
			int tblKsnymd = Integer.parseInt(keiyakuBatchDate.substring(6));
			// 契約情報．支払日
			int shihabi = Integer.parseInt(a006Dto.getAnkShihabi());
			// 取込日付（バッチ）の日＞＝契約情報．支払日の場合
			if(tblKsnymd >= shihabi){
				//想定残高（後）を設定
				souteiZan = Long.valueOf(a006Dto.getNumSotzango());
			}
        }
        
        return "" + souteiZan;
        
	}
	
	public String getZengoMsg(A006Dto a006Dto, UpdateDateDto updateDateDto, String zango) {
		// 1. 想定残高（前）=0 且つ 想定残高（後）=0の場合、このメッセージが空白になる
		long zangoBef = 0L;
		if (a006Dto.getNumSotzanzen() != null && !"".equals(a006Dto.getNumSotzanzen())) {
			zangoBef = Long.valueOf(a006Dto.getNumSotzanzen().replaceAll(",", ""));
		}
		long zangoAft = 0L;
		if (a006Dto.getNumSotzango() != null && !"".equals(a006Dto.getNumSotzango())) {
			zangoAft = Long.valueOf(a006Dto.getNumSotzango().replaceAll(",", ""));
		}
		if (zangoBef == 0L && zangoAft == 0L) {
			return "";
		}
		// 2.残高 = 契約金額の場合、このメッセージは空白になる
		long zangoDisp = 0L;
		if (!StringUtil.isEmpty(zango)) {
			zangoDisp = Long.valueOf(zango.replaceAll(",", ""));
		}
		if (zangoDisp == 0L) {
			return "";
		}
		long numkeikin = 0L;
		if (!StringUtil.isEmpty(a006Dto.getNumKeikin())) {
			numkeikin = Long.valueOf(a006Dto.getNumKeikin().replaceAll(",", ""));
		}
		if (numkeikin == 0L) {
			return "";
		}
		if (numkeikin == zangoDisp) {
			return "";
		}
		/**
		 * 3.1 取込日付（バッチ）を取得
	     * ・SECOND利用サプライヤ（SECOND利用区分 ≠ 0）の場合	=>	取込日付（バッチ）= 契約データ更新日付．更新日付（日次連携用:UN2M203.ANKTBLKSNYMD）
	     * ・上記以外（SECOND利用区分 = 0）の場合			=>	取込日付（バッチ）= 契約データ更新日付．更新日付（週次連携用:UN2M203.ANKTBLKSNYMD_WEEK）
	     * 
	     * 3.2 表示文字を設定
	     * ・取込日付（バッチ）の日 >= 契約情報．支払日の場合	=>	「取込日付（バッチ）の月     + "月" + 契約情報．支払日 + "日引落後"」に戻る
	     * ・以外場合									=>	「取込日付（バッチ）の前月 + "月" + 契約情報．支払日 + "日引落後"」に戻る
		 */
		String keiyakuBatchDate = "";
		if ("0".equals(a006Dto.getAnkSecondRkbn())) {
			if (!StringUtil.isBlank(updateDateDto.getAnkTblKsnymdWeek())) {
				keiyakuBatchDate = updateDateDto.getAnkTblKsnymdWeek();
			}
		} else {
			if (!StringUtil.isBlank(updateDateDto.getAnkTblKsnymd())) {
				keiyakuBatchDate = updateDateDto.getAnkTblKsnymd();
			}
		}

		StringBuilder sbZangoMsg = new StringBuilder();
		// 想定残高のメッセージ設定
    	if (!StringUtil.isBlank(keiyakuBatchDate) && keiyakuBatchDate.length() == 8) {
        	sbZangoMsg.append("（");
        	int tblKsnymd = Integer.parseInt(keiyakuBatchDate.substring(6));
			int shihabi = Integer.parseInt(a006Dto.getAnkShihabi());
			SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
			Date updDate;
			try {
				updDate = formatter.parse(keiyakuBatchDate);
			} catch (ParseException e) {
				e.printStackTrace();
				return "";
			}
			if(tblKsnymd < shihabi){
				updDate = DateUtil.addMonth(updDate, -1);
			}
			Calendar updCal = Calendar.getInstance();
			updCal.setTime(updDate);
        	sbZangoMsg.append((updCal.get(Calendar.MONTH) + 1) + "月");
        	sbZangoMsg.append(shihabi + "日引落後）");
        	a006Dto.setZangoMsg(sbZangoMsg.toString());
        }
        return sbZangoMsg.toString();
	}
	
    /**
     *  契約内容一覧照会の 検索条件 を扱うクラス
     * 
     */
	public  String convertName(String strName){
		char[] chars = strName.toCharArray();
		for(int i = 0;i<chars.length;i++)
		{
			if(chars[i]=='　'){
				String[] fruit = strName.split("　");
				strName = fruit[0] + "　様";
				return strName;
			}
		}	
		
		float intLength=0;
		float fltLength =0;
		 
		intLength = strName.length();	
		intLength = intLength/2;
		fltLength =   (float)(Math.round(intLength*1))/1;
		
		strName = (String) strName.subSequence(0,(int)fltLength);
		strName = strName + "　様";
		return strName;
			
	}

	//個人基本情報チェック
	@Override
	public HashMap<String, Object> checkDataNotNull(A027Dto01 checkDto) {
		HashMap<String, Object> check = new HashMap<String, Object>();
		String regex = "\\d+-\\d+-\\d+";
		String message;
		check.put("messageCode", "");
		check.put("message", "");
		check.put("state", true);
		if ("1".equals(checkDto.getMowuSikomiKbSelect())) {
			if (StringUtil.isBlank(checkDto.getKeiNam_N())) {
				check.put("messageCode", MessageConstant.ERR125);
				message = addAppMessage(MessageConstant.ERR125,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;
			}
			if (!StringUtil.isBlank(checkDto.getKeiTelNo()) && !checkDto.getKeiTelNo().matches(regex)) {
				check.put("messageCode", MessageConstant.ERR540);
				message = addAppMessage(MessageConstant.ERR540,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;
			}
		}
		if ("2".equals(checkDto.getMowuSikomiKbSelect())) {
			//取引先名漢字チェック	
			if(StringUtil.isBlank(checkDto.getAcc_name())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			
			//取引先名(カナ）チェック
			if(StringUtil.isBlank(checkDto.getAcc_name_kana())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			
			//取引先電話番号チェック
			if(StringUtil.isBlank(checkDto.getIndividual_phone01())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			//生年月日チェック
			if(StringUtil.isBlank(checkDto.getBirth_date())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			
			//郵便番号チェック	
			if(StringUtil.isBlank(checkDto.getIndividual_zip01())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			
			//住所番地漢字チェック
			if(StringUtil.isBlank(checkDto.getAddress_name())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			
			//住所番地カナ	チェック
			if(StringUtil.isBlank(checkDto.getAddress_name_kana())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			
			//都道府県コードチェック
			if(StringUtil.isBlank(checkDto.getIndividualAddressPrefectureCd())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			
			//市区町村コードチェック
			if(StringUtil.isBlank(checkDto.getIndividualAddressMunicipalityCd())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			
			//字通称コードチェック	
			if(StringUtil.isBlank(checkDto.getIndividualAddressPopularNameCd())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;
			}
			
			//字丁目コードチェック
			if(StringUtil.isBlank(checkDto.getIndividualAddressChomeCd())){
				check.put("messageCode", MessageConstant.ERR536);
				message = addAppMessage(MessageConstant.ERR536,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			//取引先電話番号チェック
			if(StringUtil.isBlank(checkDto.getIndividual_phone02()) || StringUtil.isBlank(checkDto.getIndividual_phone03())){
				check.put("messageCode", MessageConstant.ERR540);
				message = addAppMessage(MessageConstant.ERR540,new String[]{""});
				check.put("message",message);
				check.put("state", false);
				return check;	
			}
			// 事業所電話チェック
			if (!StringUtil.isBlank(checkDto.getEmployment_tel01()) || !StringUtil.isBlank(checkDto.getEmployment_tel02()) || !StringUtil.isBlank(checkDto.getEmployment_tel03())) {
				if (StringUtil.isBlank(checkDto.getEmployment_tel01()) || StringUtil.isBlank(checkDto.getEmployment_tel02()) || StringUtil.isBlank(checkDto.getEmployment_tel03())) {
					check.put("messageCode", MessageConstant.ERR540);
					message = addAppMessage(MessageConstant.ERR540, new String[] { "" });
					check.put("message", message);
					check.put("state", false);
					return check;
				}
			}
		}
		return check;
	}

	/** 
     * サプライヤの電子注文区分を取得する
     *        
     *  @return 電子注文区分
     */ 
	public String getOrderFileFlag(String honhanCd, String buegyCd) {
		
		String orderFileFlag = a006Mapper.getOrderFileFlag( honhanCd, buegyCd);
		return orderFileFlag;
	}
	
	/** 
     * SECOND通用マスタにセコム電子注文可のサプライヤコードを取得する
     *        
     *  @return セコム電子注文可のサプライヤコード
     */ 
	public List<String> getSecomOrderSplCode(String infoType) {
		return a006Mapper.getSecomOrderSplCode(infoType);
	}

	/** 
     * 電子ダウンロードコードを取得する
     *        
     *  @return 電子ダウンロードコード
     */ 
	public String getDigitalorderfileId(String aplNo) {
		return a006Mapper.getDigitalorderfileId(aplNo);
	}
	

	@Override
	public boolean getDigitalOrderfileFlagIsON(List<String> searchSplCdList) {
		String count = a006Mapper.getDigitalOrderfileFlagIsON(searchSplCdList);
		if ("0".equals(count)) {
			return false;
		} else {
			return true;
		}
	}

	@Override
	public String editSearchSplCdForDB(String selectedSplCodes) {
		String[] splCdArr = selectedSplCodes.split(",");
		StringBuffer splCode = new StringBuffer();
		for (String cd : splCdArr) {
			if (StringUtil.isBlank(cd)) {
				continue;
			}
			splCode.append("" + cd + ",");
		}
		String splCdStr = splCode.toString().substring(0, splCode.toString().length() - 1);
		return splCdStr.replaceAll("_", "");
	}

	@Override
	public String getKeiyakuCount(A006Dto a006Dto) {
		String count = a006Mapper.getKeiyakuCount(a006Dto);
		return count;
	}

	@Override
	public int getDigitalOrderfileFlag_Honsya(String ankSplHonhanCd) {
		return a006Mapper.getDigitalOrderfileFlag_Honsya(ankSplHonhanCd);
	}

	@Override
	public int getCnt_mf(String ankSplHonhanCd, String ankSplbuegyCd, String ankRange) {
		return a006Mapper.getCnt_mf(ankSplHonhanCd, ankSplbuegyCd, ankRange);
	}

	@Override
	public int getCnt_hdl(String ankSplHonhanCd, String ankSplbuegyCd, String ankRange) {
		return a006Mapper.getCnt_hdl(ankSplHonhanCd, ankSplbuegyCd, ankRange);
	}

	@Override
	public int getCnt_cxl(String ankSplHonhanCd, String ankSplbuegyCd, String ankRange) {
		return a006Mapper.getCnt_cxl(ankSplHonhanCd, ankSplbuegyCd, ankRange);
	}
	
}
