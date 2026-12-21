package jp.co.smfl.second.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.HtmlUtility;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.StringUtility;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.second.dto.A027Dto01;
import jp.co.smfl.second.dto.A027RequestDto02;
import jp.co.smfl.second.dto.A027ResponseDto02;
import jp.co.smfl.second.mapper.A02702Mapper;
import jp.co.smfl.second.service.A02702Service;

/**
 * 概要： A02702Service.java (郵便番号・住所検索画面サービス)
 * 作成者： wd802648
 * 作成日: 2026/11/06
 */
@Service
public class A02702ServiceImpl implements A02702Service {

	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	
	@Autowired
	private SecondBizMonitor secondBizMonitor;
	
	@Autowired
	private A02702Mapper mapper;
	
	private String className = getClass().getName();

	/** 商品名表示切り替えScript用. 名称リスト */
	private String menuItem = "";

	/** 商品名表示切り替えScript用. 値リスト */
	private String menuValue = "";

	/** 商品名表示切り替えScript用. 数リスト */
	private String menuCount = "";
	
	@Override
	public List<A027ResponseDto02> searchAddress02(A027RequestDto02 inDto) {
		logger.debug(writeBizLog(className + " going into " + inDto.getMode()));
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 住所情報取得処理 開始"));
		List<A027ResponseDto02> resultList = mapper.getAddrList(inDto);
		
		if (resultList != null && !resultList.isEmpty()) {
			resultList.forEach(this::fillDefaults);
		}
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 住所情報取得処理 終了"));
		
		return resultList;
	}

	@Override
	public List<A027ResponseDto02> getKnjSkkanjiList01() {
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 都道府県情報取得処理 開始"));
		List<A027ResponseDto02> knjSkkanjiList = new ArrayList<A027ResponseDto02>();
		List<CTSDto> resultList = mapper.getKnjSkkanjiList01();
		
		if (resultList != null && !resultList.isEmpty()) {
			knjSkkanjiList = resultList.stream()
					.map(item -> {
						A027ResponseDto02 dto = new A027ResponseDto02();
						dto.setAnktodofukencd(item.getElementID());
						dto.setAnktodofukennm(item.getElementName());
						return dto;
					}).collect(Collectors.toList());
		}
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 都道府県情報取得処理 終了"));
		return knjSkkanjiList;
	}

	@Override
	public List<A027ResponseDto02> getKnjSkkanjiList02(A027RequestDto02 inDto) {
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 市区町村報取得処理 開始"));
		
		List<A027ResponseDto02> knjSkkanjiList = new ArrayList<A027ResponseDto02>();
		List<CTSDto> resultList = mapper.getKnjSkkanjiList02(inDto);
		
		if (resultList != null && !resultList.isEmpty()) {
			knjSkkanjiList = resultList.stream()
					.map(item -> {
						A027ResponseDto02 dto = new A027ResponseDto02();
						dto.setAnksikucyosncd(item.getElementID());
						dto.setAnksikucyosnnm(item.getElementName());
						return dto;
					}).collect(Collectors.toList());
		}
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 市区町村報取得処理 終了"));
		
		return knjSkkanjiList;
	}

	@Override
	public List<A027ResponseDto02> getKnjSkkanjiList03(A027RequestDto02 inDto) {
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 大字通称情報取得処理 開始"));
		
		List<A027ResponseDto02> knjSkkanjiList = new ArrayList<A027ResponseDto02>();
		List<CTSDto> resultList = mapper.getKnjSkkanjiList03(inDto);
		
		if (resultList != null && !resultList.isEmpty()) {
			knjSkkanjiList = resultList.stream()
					.map(item -> {
						A027ResponseDto02 dto = new A027ResponseDto02();
						dto.setAnkazatuusyocd(item.getElementID());
						dto.setAnkazatuusyonm(item.getElementName());
						return dto;
					}).collect(Collectors.toList());
		}
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 大字通称情報取得処理 終了"));
		
		return knjSkkanjiList;
	}

	@Override
	public List<A027ResponseDto02> getKnjSkkanjiList04(A027RequestDto02 inDto) {
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 字丁目情報取得処理 開始"));
		
		List<A027ResponseDto02> knjSkkanjiList = new ArrayList<A027ResponseDto02>();
		List<CTSDto> resultList = mapper.getKnjSkkanjiList04(inDto);
		
		if (resultList != null && !resultList.isEmpty()) {
			knjSkkanjiList = resultList.stream()
					.map(item -> {
						A027ResponseDto02 dto = new A027ResponseDto02();
						dto.setAnkazacyomecd(item.getElementID());
						dto.setAnkazacyomenm(item.getElementName());
						return dto;
					}).collect(Collectors.toList());
		}
		logger.info(writeBizLog(className + " >>>>>>>>>>>>> 字丁目情報取得処理 終了"));
		
		return knjSkkanjiList;
	}

	@Override
	public List<A027ResponseDto02> getAddrList(A027Dto01 a027Dto01) {
		logger.debug(writeBizLog("going into " + className + ".getAddrList"));
		A027RequestDto02 addrBean = new A027RequestDto02();
		// 郵便番号は検索条件に格納する。
		addrBean.setAnkZip(a027Dto01.getZipNo1() + a027Dto01.getZipNo2());
		// 都道府県は検索条件に格納する。
		addrBean.setKnjtkkPm(a027Dto01.getKnjtkk1());
		// 市区町村をセットする
		addrBean.setKnjskkPm(a027Dto01.getKnjskk1());
		// 大字通称をセットする
		addrBean.setKazatuusyoPm(a027Dto01.getKazatuusyo1());
		// 字丁目をセットする
		addrBean.setKazacyomePm(a027Dto01.getKazacyome1());

		// 住所情報を検索しだす。
		List<A027ResponseDto02> addrList = mapper.getAddrList(addrBean);
		if (addrList != null && addrList.size() > 0) {
			//町域漢字地名の文字化け対処
			addrList.forEach(item -> {
				item.setZipNo1(item.getAnkZip().substring(0, 3));
				item.setZipNo2(item.getAnkZip().substring(3));
				item.setKnjMckanji(StringUtility.formatKnjMckanji(item.getKnjMckanji()));
			});
		}

		logger.debug(writeBizLog("going out " + className + ".getAddrList"));
		return addrList;
	}
	
	@Override
	public A027Dto01 init(A027Dto01 a027Dto01) {
		logger.debug(writeBizLog("going into " + className + ".init"));

		if (a027Dto01.getKnjtkk() == null) {
			a027Dto01.setKnjtkk(doKnjSkkanjiData(mapper.getKnjSkkanjiList01()));
		}
		// 市区町村表示切り替えScript用の各種リストを作成する.
		this.createMenu(a027Dto01);
		// 市区町村選択optionの初期表示を返す.
		this.getFormatHinNemOption(a027Dto01);

		logger.debug(writeBizLog("going out " + className + ".init"));

		return a027Dto01;
	}

//  既存ソースにこの方法が利用されていません(SQL廃止しました)
//	@Override
//	public List getAddressByShikucdAndZipno(A027VO02 a027vo02) {
//		return a02702dao.getAddressByShikucdAndZipno(a027vo02);
//	}

	@Override
	public A027Dto01 getKnjskkList(A027Dto01 a027Dto01) {
		logger.debug(writeBizLog("going into " + className + ".init"));
		A027RequestDto02 addrBean = new A027RequestDto02();
		// 都道府県は検索条件に格納する。
		addrBean.setKnjtkkPm(a027Dto01.getAnktodofukencd());
		// 市区町村リストをセットする。
		a027Dto01.setKnjskk(doDefaultData(mapper.getKnjSkkanjiList02(addrBean)));
		logger.debug(writeBizLog("going out " + className + ".init"));
		return a027Dto01;
	}

	/**
	 * 都道府県、市区町村によって大字通称リストを取得する 
	 */
	@Override
	public A027Dto01 getKazatuusyoList(A027Dto01 a027Dto01) {
		logger.debug(writeBizLog("going into " + className + ".init"));
		A027RequestDto02 addrBean = new A027RequestDto02();
		// 都道府県は検索条件に格納する。
		addrBean.setKnjtkkPm(a027Dto01.getAnktodofukencd());
		// 市区町村は検索条件に格納する。
		addrBean.setKnjskkPm(a027Dto01.getAnksikucyosncd());
		// 大字通称リストをセットする。
		a027Dto01.setKazatuusyo(doDefaultData(mapper.getKnjSkkanjiList03(addrBean)));
		logger.debug(writeBizLog("going out " + className + ".init"));
		return a027Dto01;
		    
	}

	/**
	 * 都道府県、市区町村、大字通称によって字丁目リストを取得する
	 */
	@Override
	public A027Dto01 getKazacyomeList(A027Dto01 a027Dto01) {
		logger.debug(writeBizLog("going into " + className + ".init"));
		A027RequestDto02 addrBean = new A027RequestDto02();
		// 都道府県は検索条件に格納する。
		addrBean.setKnjtkkPm(a027Dto01.getAnktodofukencd());
		// 市区町村は検索条件に格納する。
		addrBean.setKnjskkPm(a027Dto01.getAnksikucyosncd());
		// 大字通称は検索条件に格納する。
		addrBean.setKazatuusyoPm(a027Dto01.getAnkazatuusyocd());
		// 字丁目リストをセットする。
		a027Dto01.setKazacyome(doDefaultData(mapper.getKnjSkkanjiList04(addrBean)));
		logger.debug(writeBizLog("going out " + className + ".init"));

		return a027Dto01;
	}
	
	@Override
	public A027ResponseDto02 getAddressCode(A027RequestDto02 a027vo02){
		
		A027ResponseDto02 jyusyoData = new A027ResponseDto02();
		
		// 郵便番号
		String ankZip = a027vo02.getAnkZip();
		
		// 番地以降
		String addRikaNm = "";

		// 郵便番号が非空の場合、住所コードをmapping
		if(!StringUtil.isBlank(ankZip)){
			
			// 住所漢字
			String addressNm = "";
			
			if(!StringUtil.isBlank(a027vo02.getAddressNm())){
				
				//opera取得した住所漢字は全角スペースと半角スペースを削除、「－」へ変換
				addressNm = a027vo02.getAddressNm().replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
				
				//mapping用住所漢字を設定。
				a027vo02.setAddressNm(addressNm);
				
				// 郵便番号と住所漢字を基に、テーブル「住所M」から住所コード情報を取得する。
				jyusyoData = mapper.getAddressCdByZipnoAndAddressNm(a027vo02);
			}
			
			if(!StringUtil.isBlank(jyusyoData)){
				//番地以降を取得する。
				addRikaNm = this.editAddRikaNm(addressNm, jyusyoData);
				
			//DBに住所コードを取得できないの場合、住所解析処理を行う。
			} else {
				jyusyoData = new A027ResponseDto02();
				
				// 住所解析処理を行う。
				String[] mappingAddress = new String[100]; // TODO addressUtilServiceまだ実装しないので、一時使用
				// String[] mappingAddress = addressUtilService.getAddressCodeAry(ankZip, addressNm); TODO addressUtilServiceまだ実装しない
				
				//都道府県コード
				jyusyoData.setAnktodofukencd(mappingAddress[0]);
				//都道府県名
				jyusyoData.setAnktodofukennm(mappingAddress[1]);
				//都道府県カナ名
				jyusyoData.setAnktodofukenkn(mappingAddress[10]);

				//市区町村コード
				jyusyoData.setAnksikucyosncd(mappingAddress[2]);
				//市区町村名
				jyusyoData.setAnksikucyosnnm(mappingAddress[3]);
				//市区町村カナ名
				jyusyoData.setAnksikucyosnkn(mappingAddress[11]);
				
				//大字通称コード
				jyusyoData.setAnkazatuusyocd(mappingAddress[4]);
				//大字通称名
				jyusyoData.setAnkazatuusyonm(mappingAddress[5]);
				//大字通称カナ名
				jyusyoData.setAnkazatuusyokn(mappingAddress[12]);
				
				//字丁目コード
				jyusyoData.setAnkazacyomecd(mappingAddress[6]);
				//字丁目名
				jyusyoData.setAnkazacyomenm(mappingAddress[7]);
				//字丁目カナ名
				jyusyoData.setAnkazacyomekn(mappingAddress[13]);
				
				//番地以降
				addRikaNm = mappingAddress[9];
			}
		}
		//番地以降を設定する。
		jyusyoData.setAddRikaNm(addRikaNm);
		logger.debug(writeBizLog("番地以降＞＞＞" + jyusyoData.getAddRikaNm()));
		return jyusyoData;
	}
	
	public void getFormatHinNemOption(A027Dto01 a027Dto01) {
		logger.debug(writeBizLog("going into " + className + ".getFormatHinNemOption"));

		String ret = ""; // 戻り値
		String kbn = ""; // 都道府県
		String value = ""; // 市区町村
		List knjskk = a027Dto01.getKnjskk();
		kbn = a027Dto01.getAnktodofukencd();
		value = a027Dto01.getAnksikucyosncd();
		if (knjskk != null) {
			for (int index = 0; index < knjskk.size(); index++) {
				CTSDto table = (CTSDto) knjskk.get(index);
				
				if (kbn.equals(table.getElementID())) {
					if("".equals(ret)){
						ret += "<option value=\"" + "\" style=\"color:#000000;\"" + ">" + " ";
					}
					
					ret += "<option value=\"" + table.getElementCode()
							+ "\" style=\"color:#000000;\"";

					if (value != null && !"".equals(value)
							&& value.equals(table.getElementCode())) {
						ret += " selected";
					}
					ret += ">";
					ret += HtmlUtility.encode(table.getElementName()) + " ";
				}
			}
		}

		a027Dto01.setKnjskkOption(ret);

		logger.debug(writeBizLog("going out " + className + ".getFormatHinNemOption"));
	}
	
	/**
	 * 都道府県
	 * @param knjskkanjiList
	 * @return
	 */
	private List doKnjSkkanjiData(List knjskkanjiList){
		boolean isZero = false;
		for (Object object : knjskkanjiList) {
			CTSDto data = (CTSDto)object;
			if(data.getElementID().equals(SystemConstant.TWO_ZERO)){
				data.setElementName("選択してください");
				isZero = true;
				break;
			}
		}
		
		if(!isZero){
			CTSDto data = new CTSDto();
			data.setElementID(SystemConstant.TWO_ZERO);
			data.setElementName("選択してください");
			knjskkanjiList.add(0, data);
		}
		
		return knjskkanjiList;
	}

	/**
	 * 商品名表示切り替えScript用の各種リストを作成する.
	 */
	private void createMenu(A027Dto01 a027Dto01) {
		logger.debug(writeBizLog("going into " + className + ".createMenu"));

		String elementID = "";
		String buf1 = "";
		String buf2 = "";
		int count = 0;
		List knjskk = a027Dto01.getKnjskk();
		if (knjskk != null) {
			elementID = ((CTSDto) knjskk.get(0)).getElementID();

			menuItem += "[\"\"],";
			menuValue += "[\"\"],";
			menuCount += "1,";

			count = 0;
			buf1 = "[";
			buf2 = "[";

			for (int index = 0; index < knjskk.size(); index++) {
				CTSDto table = (CTSDto) knjskk.get(index);

				if (!elementID.equals(table.getElementID())) {
					menuItem += buf1 + "],";
					menuValue += buf2 + "],";
					menuCount += String.valueOf(count) + ", ";

					elementID = table.getElementID();
					count = 0;
					buf1 = "[";
					buf2 = "[";
				}
				if (buf1.length() == 1) {
					buf1 += "\"\"";
					buf2 += "\"\"";
					count++;
				}

				if (buf1.length() > 1) {
					buf1 += ",";
					buf2 += ",";
				}
				buf1 += "\"" + HtmlUtility.encode(table.getElementName())
						+ "\"";
				buf2 += "\"" + table.getElementCode() + "\"";
				count++;

			}

			menuItem += buf1 + "]";
			menuValue += buf2 + "]";
			menuCount += String.valueOf(count);
		}

		// to a027vo01
		a027Dto01.setMenuItem(menuItem);
		a027Dto01.setMenuValue(menuValue);
		a027Dto01.setMenuCount(menuCount);

		logger.debug(writeBizLog("going out " + className + ".createMenu"));
	}
	
	private List doDefaultData(List knjskkanjiList){
		boolean isZero = false;
		for (Object object : knjskkanjiList) {
			CTSDto data = (CTSDto)object;
			if(data.getElementID().equals(SystemConstant.THREE_ZERO)){
				data.setElementName("すべて");
				isZero = true;
				break;
			}
		}
		
		if(!isZero){
			CTSDto data = new CTSDto();
			data.setElementID(SystemConstant.THREE_ZERO);
			data.setElementName("すべて");
			knjskkanjiList.add(0, data);
		}
		
		return knjskkanjiList;
	}
	
	/**
	 * 番地以降漢字を編集する
	 * @param addressNm		opera取得した住所漢字
	 * @param jyusyoData	DB取得した住所データ
	 */
	private String editAddRikaNm(String addressNm, A027ResponseDto02 jyusyoData){
		
		//住所漢字（都道府県名＋市区町村名＋大字通称名＋字丁目名）
		StringBuilder jyusyoKanji = new StringBuilder();
		
		//番地以降名漢字		
		StringBuilder addRikaNm = new StringBuilder();
		
		jyusyoKanji.append(jyusyoData.getAnktodofukennm()); //都道府県名
		jyusyoKanji.append(jyusyoData.getAnksikucyosnnm()); //市区町村名
		
		//DBの大字通称名が非空
		if(StringUtil.isNotEmpty(jyusyoData.getAnkazatuusyonm())){
			//add 大字通称名
			jyusyoKanji.append(jyusyoData.getAnkazatuusyonm());
		}
		
		boolean flag = false;
		
		//DBの字丁目名が非空
		if(StringUtil.isNotEmpty(jyusyoData.getAnkazacyomenm())){
			//opera取得した住所はDBの字丁目名が含まれているかどうかを判断する。
			flag = addressNm.contains(jyusyoData.getAnkazacyomenm());
			if(flag){
				//add字丁目名
				jyusyoKanji.append(jyusyoData.getAnkazacyomenm());
			}
		}
		
		//DBの字丁目名が含まれない　＆　DBの字丁目カナ名が非空　＆　DBの字丁目名が含まれている
		if(!flag && StringUtil.isNotEmpty(jyusyoData.getAnkazacyomekn()) && addressNm.contains(jyusyoData.getAnkazacyomekn())){
			//add字丁目カナ名
			jyusyoKanji.append(jyusyoData.getAnkazacyomekn());
		}
		
		addRikaNm.append(addressNm.replace(jyusyoKanji.toString(), StringUtil.EMPTY));
		return addRikaNm.toString();
	}
	
	// 個別項目編集（A02702以外の機能使用可能）
	private void fillDefaults(A027ResponseDto02 dto) {
		
		dto.setAddressKanjiNm(concat(dto.getAnktodofukennm(), dto.getAnksikucyosnnm(), dto.getAnkazatuusyonm(), dto.getAnkazacyomenm()));
		dto.setAddressKanaNm(concat(dto.getAnktodofukenkn(), dto.getAnksikucyosnkn(), dto.getAnkazatuusyokn(), dto.getAnkazacyomekn()));
		
		String strKnjAdd1 = "";
		String strKnjAdd2 = "";
		String strAnkAdd1 = "";
		String strAnkAdd2 = "";
		String zipNo1 = "";
		String zipNo2 = "";
		String strAnkjyusyocd = "";
		
		// 既存："SELINI"の場合設定
		if (StringUtils.isNotBlank(dto.getAnkZip()) && dto.getAnkZip().length() > 3) {
			dto.setZipNo1(dto.getAnkZip().substring(0,3));
			dto.setZipNo2(dto.getAnkZip().substring(3));
		}
		
		// 住所		
		if ("".equals(strKnjAdd1)) {
			strKnjAdd1 += "\""
					+ StringUtil.trimAll(dto.getAnktodofukennm())
					+ StringUtil.trimAll(dto.getAnksikucyosnnm())
					+ StringUtil.trimAll(dto.getAnkazatuusyonm())
					+ StringUtil.trimAll(dto.getAnkazacyomenm())
					+ "\"";
		} else {
			strKnjAdd1 += ",\""
					+ StringUtil.trimAll(dto.getAnktodofukennm())
					+ StringUtil.trimAll(dto.getAnksikucyosnnm())
					+ StringUtil.trimAll(dto.getAnkazatuusyonm())
					+ StringUtil.trimAll(dto.getAnkazacyomenm())
					+ "\"";
		}
		//番地以降地名
		if ("".equals(strKnjAdd2)) {
			strKnjAdd2 += "\""
					+ StringUtil.trimAll("")
					+ "\"";
		} else {
			strKnjAdd2 += ",\""
					+ StringUtil.trimAll("")
					+ "\"";
		}	
		//住所カナ
		if ("".equals(strAnkAdd1)) {
			strAnkAdd1 += "\""
				+ StringUtil.trimAll(dto.getAnktodofukenkn()) 
				+ StringUtil.trimAll(dto.getAnksikucyosnkn())
				+ StringUtil.trimAll(dto.getAnkazatuusyokn())
				+ StringUtil.trimAll(dto.getAnkazacyomekn())
				+ "\"";					
		} else {
			strAnkAdd1 += ",\""
				+ StringUtil.trimAll(dto.getAnktodofukenkn()) 
				+ StringUtil.trimAll(dto.getAnksikucyosnkn())
				+ StringUtil.trimAll(dto.getAnkazatuusyokn())
				+ StringUtil.trimAll(dto.getAnkazacyomekn())
				+ "\"";					
		}
		//番地以降地名カナ	
		if ("".equals(strAnkAdd2)) {
			strAnkAdd2 += "\""
				+ StringUtil.trimAll("")
				+ "\"";					
		} else {
			strAnkAdd2 += ",\""
				+ StringUtil.trimAll("")
				+ "\"";					
		}
		// 住所コード
		if ("".equals(strAnkjyusyocd)) {
			strAnkjyusyocd += "\""
				+ StringUtil.trimAll(dto.getAnktodofukencd())
				+ StringUtil.trimAll(dto.getAnksikucyosncd())
				+ StringUtil.trimAll(dto.getAnkazatuusyocd())
				+ StringUtil.trimAll(dto.getAnkazacyomecd())
				+ "\"";					
		} else {
			strAnkjyusyocd += ",\""
					+ StringUtil.trimAll(dto.getAnktodofukencd())
					+ StringUtil.trimAll(dto.getAnksikucyosncd())
					+ StringUtil.trimAll(dto.getAnkazatuusyocd())
					+ StringUtil.trimAll(dto.getAnkazacyomecd())
					+ "\"";								
		}
		dto.setResultZipNo1(zipNo1);
		dto.setResultZipNo2(zipNo2);
		dto.setKnjAddr1(strKnjAdd1);
		dto.setKnjAddr2(strKnjAdd2);
		dto.setAnkAddr1(strAnkAdd1);
		dto.setAnkAddr2(strAnkAdd2);
		dto.setAnkjyusyocd(strAnkjyusyocd);
		dto.setDispName(StringUtil.trimAll(dto.getKnjTdkanji())
				+ "　　" + StringUtil.trimAll(dto.getKnjSkkanji())
				+ "　　" + dto.getKnjMckanji());
	}
	
	/**
	 * ログ出力
	 * ビジネスログ出力
	 */
	private String writeBizLog(String msg) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		
		return secondBizMonitor.loadSecondBizAppInfo(
					loggerUserInfo == null ? null : loggerUserInfo.accountId(),
					null,
					loggerUserInfo == null ? null : loggerUserInfo.id(),
					msg);
	}
	
	private String concat(String... params) {
		return Arrays.stream(params)
				.filter(Objects::nonNull)
				.collect(Collectors.joining());
	}

}
