package jp.co.smfl.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.Converter;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A027RequestDto02;
import jp.co.smfl.second.dto.A027ResponseDto02;
import jp.co.smfl.second.mapper.A02702Mapper;
import jp.co.smfl.second.service.AddressUtilService;

/**
 * 概要： AddressUtilServiceImpl.java (住所コード解析)
 * 作成者： wd802648
 * 作成日: 2026/11/06
 */
@Service
public class AddressUtilServiceImpl extends BaseBusinessServiceImpl implements AddressUtilService {
	
	private final Logger logger = LoggerFactory.getLogger(getClass());

	private String[] returnAdd = new String[15];
	
	private String addrikanm_all = "";
	
	@Autowired
	private A02702Mapper mapper;

	/**
	 * 住所漢字でコードを取得する（0:都道府県CD 2:市区町村CD 4:大字通称CD 6:字丁目CD 9:番地以降漢字）
	 * 
	 * @param zip		郵便番号
	 * @param address	住所漢字
	 */
	public String[] getAddressCodeAry(String zip, String address) {
		logger.debug("住所解析　処理開始　＞＞＞＞＞＞＞＞＞＞＞＞＞＞＞＞＞＞");

		String[] code = new String[] { "", "", "", "", "", 
				   "", "", "", "0", "",
				   "", "", "", "", "" };
		try {
			logger.debug("郵便番号　>>>　" + zip);
			logger.debug("解析前の住所漢字　>>>　" + address);

			//mapping前の番地以降
			code[9] = address;
			
			if (!StringUtil.isBlank(zip)) {
				addrikanm_all = address;
				code = this.addressMapping(zip, code);
				
				code[0] = StringUtil.nullStrToBlank(code[0]);
				code[1] = StringUtil.nullStrToBlank(code[1]);
				code[2] = StringUtil.nullStrToBlank(code[2]);
				code[3] = StringUtil.nullStrToBlank(code[3]);
				code[4] = StringUtil.nullStrToBlank(code[4]);
				code[5] = StringUtil.nullStrToBlank(code[5]);
				code[6] = StringUtil.nullStrToBlank(code[6]);
				code[7] = StringUtil.nullStrToBlank(code[7]);
				code[8] = StringUtil.nullStrToBlank(code[8]);
				code[9] = StringUtil.nullStrToBlank(code[9]);
				code[10] = StringUtil.nullStrToBlank(code[10]);
				code[11] = StringUtil.nullStrToBlank(code[11]);
				code[12] = StringUtil.nullStrToBlank(code[12]);
				code[13] = StringUtil.nullStrToBlank(code[13]);
				code[14] = StringUtil.nullStrToBlank(code[14]);
			}
			
			logger.debug("解析結果（1：成功、0：失敗）＞＞＞" + code[8]);
			logger.debug("都道府県コード＞＞＞" + code[0]);
			logger.debug("都道府県漢字＞＞＞" + code[1]);
			logger.debug("都道府県カナ＞＞＞" + code[10]);
			logger.debug("市区町村コード＞＞＞" + code[2]);
			logger.debug("市区町村漢字＞＞＞" + code[3]);
			logger.debug("市区町村カナ＞＞＞" + code[11]);
			logger.debug("大字通称コード＞＞＞" + code[4]);
			logger.debug("大字通称漢字＞＞＞" + code[5]);
			logger.debug("大字通称カナ＞＞＞" + code[12]);
			logger.debug("字丁目コード＞＞＞" + code[6]);
			logger.debug("字丁目漢字＞＞＞" + code[7]);
			logger.debug("字丁目カナ＞＞＞" + code[13]);
			logger.debug("番地以降漢字＞＞＞" + code[9]);
			logger.debug("エラーメッセージ＞＞＞" + code[14]);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		logger.debug("住所解析　処理終了　＞＞＞＞＞＞＞＞＞＞＞＞＞＞＞＞＞＞");
		return code;
	}

	/**
	 * 解析結果
	 * 
	 * @param zipcd
	 * @return String[]
	 * @throws Exception
	 */
	public String[] addressMapping(String zipcd,String[] code) throws Exception {
		returnAdd = code;
		addrikanm_all = addrikanm_all.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
		try {

			//郵便により、住所コードを取得
			List<A027ResponseDto02> jyusyoList = mapper.getJyusyoListByZip(zipcd);
			
			//住所マスタのレコード
			int jyusyoListSize = jyusyoList.size();
			
			logger.debug(">>>>>> jyusyoList.size = " + jyusyoListSize);
			
			//住所マスタに郵便番号が不存在の場合、郵便番号が不正、解析失敗。
			if(jyusyoListSize == 0){
				
				returnAdd[14] = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR541); //郵便番号が正しくありません。
				return returnAdd;
				
			//レコード=1場合
			}
			else {
				/**　*********************************************都道府県 & 市区町村 mapping start *********************************************** */
				A027ResponseDto02 jyuusyoVo = new A027ResponseDto02();
				jyuusyoVo.setAnkZip(zipcd);
				A027RequestDto02 inputDto = new A027RequestDto02();
				inputDto.setAnkZip(zipcd);
				List<A027ResponseDto02> todoSikuList = mapper.getTodoSikuListByZip(inputDto);
				
				logger.debug(">>>>>> todoSikuList.size = " + todoSikuList.size());
				
				if(todoSikuList.size() == 1) {
					jyuusyoVo = todoSikuList.get(0);
					
					returnAdd[0] = jyuusyoVo.getAnktodofukencd();	// 都道府県code
					returnAdd[1] = jyuusyoVo.getAnktodofukennm();	// 都道府県漢字
					returnAdd[10] = jyuusyoVo.getAnktodofukenkn();	// 都道府県カナ
					returnAdd[2] = jyuusyoVo.getAnksikucyosncd();	// 市区町村code
					returnAdd[3] = jyuusyoVo.getAnksikucyosnnm();	// 市区町村漢字
					returnAdd[11] = jyuusyoVo.getAnksikucyosnkn();	// 市区町村カナ
					
					// SECOND側取得した都道府県を削除する
					ArrayList regexs = new ArrayList();
					regexs.add(jyuusyoVo.getAnktodofukennm());
					String[] ret = StringUtil.replaceFirstStringOnlyOnce(addrikanm_all, regexs, SystemConstant.STRING_BLANK);
					//都道府県削除した住所
					addrikanm_all = ret[0];
					
					// SECOND側取得した市区郡町村を削除する
					regexs = new ArrayList();
					regexs.add(jyuusyoVo.getAnksikucyosnnm());
					ret = StringUtil.replaceFirstStringOnlyOnce(addrikanm_all, regexs, SystemConstant.STRING_BLANK);
					//市区郡町村削除した住所漢字
					addrikanm_all = ret[0];
					
				} else if (todoSikuList.size() > 1) {
					
					// 大塚側取得した市区町村以下名(漢字)はSECOND側取得した都道府県を削除する
					ArrayList regexs = new ArrayList();
					for (int index = 0; index < todoSikuList.size(); index ++) {
						jyuusyoVo = todoSikuList.get(index);
						regexs.add(jyuusyoVo.getAnktodofukennm());
					}
					String[] ret = StringUtil.replaceFirstStringOnlyOnce(addrikanm_all, regexs, SystemConstant.STRING_BLANK);
					
					if (!StringUtil.isEmpty(ret[1])) {
						jyuusyoVo = todoSikuList.get(Integer.parseInt(ret[1]));
						returnAdd[0] = jyuusyoVo.getAnktodofukencd();	// 都道府県code
						returnAdd[1] = jyuusyoVo.getAnktodofukennm();	// 都道府県漢字
						returnAdd[10] = jyuusyoVo.getAnktodofukenkn();	// 都道府県カナ
					}
					
					// 大塚側取得した市区町村以下名(漢字)はSECOND側取得した市区郡町村を削除する
					regexs = new ArrayList();
					for (int index = 0; index < todoSikuList.size(); index ++) {
						jyuusyoVo = todoSikuList.get(index);
						regexs.add(jyuusyoVo.getAnksikucyosnnm());
					}
					ret = StringUtil.replaceFirstStringOnlyOnce(ret[0], regexs, SystemConstant.STRING_BLANK); //ret[0]：都道府県を削除した住所漢字
					
					// ret[0]：市区郡町村を削除した住所漢字
					addrikanm_all = ret[0];
					
					if (!StringUtil.isEmpty(ret[1])) {
						jyuusyoVo = todoSikuList.get(Integer.parseInt(ret[1]));
						returnAdd[0] = jyuusyoVo.getAnktodofukencd();	// 都道府県code
						returnAdd[1] = jyuusyoVo.getAnktodofukennm();	// 都道府県漢字
						returnAdd[10] = jyuusyoVo.getAnktodofukenkn();	// 都道府県カナ
						returnAdd[2] = jyuusyoVo.getAnksikucyosncd();	// 市区町村code
						returnAdd[3] = jyuusyoVo.getAnksikucyosnnm();	// 市区町村漢字
						returnAdd[11] = jyuusyoVo.getAnksikucyosnkn();	// 市区町村カナ
					}
				}
				
				/**　*********************************************大字通称 & 字丁目 mapping start *********************************************** */
				// 都道府県code≠空 & 市区町村code≠空：  大字通称 mappingを行う。
				if(!StringUtil.isBlank(returnAdd[0]) && !StringUtil.isBlank(returnAdd[2])){
					
					A027RequestDto02 a027vo02 = new A027RequestDto02();

					// 郵便番号
					a027vo02.setAnkZip(zipcd);

					// 都道府県コード
					a027vo02.setAnktodofukencd(returnAdd[0]);

					// 市区町村コード
					a027vo02.setAnksikucyosncd(returnAdd[2]);
					
					//郵便番号、都道府県コードと市区町村コードにより、大字通称リストを取得
					List<A027ResponseDto02> azatuusyoList = mapper.getAzatuusyoList(a027vo02);
					
					//大字通称を解析処理を行う
					boolean mappingCode3 = this.mappingAzatuusyo(azatuusyoList);
					
					/**　*************** 字丁目 mapping start *************** */
					//大字通称mapping成功　且つ　大字通称コード≠000、字丁目mapping処理を行う。
					if(mappingCode3 && !StringUtil.isBlank(returnAdd[4]) && !"000".equals(returnAdd[4])){

						// 大字通称コード
						a027vo02.setAnkazatuusyocd(returnAdd[4]);
						
						//　郵便番号、都道府県コード、市区町村コード、大字通称コードにより、字丁目リストを取得する
						List<A027ResponseDto02> azacyomeDataList = mapper.getAzacyomeList(a027vo02);
						
						//字丁目を解析処理を行う
						this.mappingAzacyomecd(azacyomeDataList);
						
					}
					/**　*************** 字丁目 mapping end ***************　*/
					
				}
				/**　*********************************************大字通称 & 字丁目 mapping end *************************************************　*/
			}
		} catch (Exception e) {
			logger.debug(e.getMessage());
			StackTraceElement elements[] = e.getStackTrace();
			for (int i = 0; i < elements.length; i++) {
				logger.debug(elements[i].toString());
			}
		}
		
		returnAdd[9] = addrikanm_all;
		return returnAdd;
	}

	/**
	 * 大字通称 mapping
	 */
	private boolean mappingAzatuusyo(List<A027ResponseDto02> azatuusyoList){
		
		String beforeStr = addrikanm_all;
		
		for (A027ResponseDto02 zatuusyoData : azatuusyoList) {
			addrikanm_all = beforeStr;
			returnAdd[4] = "";// 大字通称code
			returnAdd[5] = "";// 大字通称name
			returnAdd[12] = "";// 大字通称カナ			
			String regexs = zatuusyoData.getAnkazatuusyonm();// 大字通称name
			if (!StringUtil.isBlank(regexs)) {
				regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
				if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
					addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称を削除
					returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
					returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
					returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
					break;
				}
			}
		}
		
		//上記遍歴後、大字通称code取得できない場合、もう一回遍歴
		if (StringUtil.isBlank(returnAdd[4])) {
			for (A027ResponseDto02 zatuusyoData : azatuusyoList) {
				addrikanm_all = beforeStr;
				returnAdd[4] = "";// 大字通称code
				returnAdd[5] = "";// 大字通称name
				returnAdd[12] = "";// 大字通称カナ			
				if (!StringUtil.isBlank(zatuusyoData.getAnkazatuusyonm())) {
					String regexs = zatuusyoData.getAnkazatuusyonm();// 大字通称name
					regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
					
//					regexs = zatuusyoData.getAnkazatuusyonm();// 大字通称name
//					regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
//					regexs = regexs.replace("ケ", "ヶ");
//					if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
//						addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称nameを削除
//						returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
//						returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
//						returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
//					}
					
					/** *****************************************大字通称名に「丁目」を含む　start***************************************　*/
					// 「丁目」を含む
					if (regexs.indexOf("丁目") != -1) {
						// *************** "丁目"　→　"－"　変換　　mapping start ***************//
						regexs = (zatuusyoData.getAnkazatuusyonm()).replace("丁目", "－");// 大字通称name
						regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
						if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
							addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称を削除
							returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
							returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
							returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
							break;
						// *************** "丁目"　→　"－"　変換　　mapping end *****************//
						} else {
							// *************** 丁目 → －　且つ　漢字数字 → int数字　変換　　mapping start ***************//
							while (!StringUtil.isBlank(Converter.getKanjiNumber(regexs))) {
								String kanjiNumStr = Converter.getKanjiNumber(regexs);
								String intNum = Converter.convertKanjiNumberToIntNumber(kanjiNumStr);
								regexs = regexs.replaceFirst(kanjiNumStr, intNum);
								if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
									addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称を削除
									returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
									returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
									returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
									break;
								}
							}
							// *************** 丁目 → －　且つ　漢字数字 → int数字　変換　　mapping end ***************//
							
							// *************** 丁目 → －　且つ　int数字 → 漢字数字　変換　　mapping start *************//
							while (!StringUtil.isBlank(Converter.getIntNumber(regexs))) {
								String intNumStr = Converter.getIntNumber(regexs);
								String kanjiNum = Converter.getKanjiNumber(intNumStr);
								regexs = regexs.replaceFirst(intNumStr, kanjiNum);
								if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
									addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称を削除
									returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
									returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
									returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
									break;
								} 
							}
							// *************** 丁目 → －　且つ　int数字 → 漢字数字　変換　　mapping start *************//
							
							// *************** 丁目 → －　且つ　小（ァ） → 大（ア）　変換　　mapping start ***************//
							if (StringUtil.isBlank(returnAdd[4])) {
								while (!StringUtil.isBlank(Converter.getSmallStr(regexs))) {
									String smallStr = Converter.getSmallStr(regexs);
									String bigstr = Converter.smallToBig(smallStr);
									regexs = regexs.replaceFirst(smallStr, bigstr);
									if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
										addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称nameを削除
										returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
										returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
										returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
										break;
									}
								}
							}
							// *************** 丁目 → －　且つ　小（ァ） → 大（ア）　変換　　mapping end ***************//
						}
					/** *****************************************大字通称名に「丁目」を含む　end*****************************************　*/
					/** *****************************************大字通称名に「丁目」を含まない　start*****************************************　*/
					} else {
						// *************** 漢字数字　→　int数字　変換　　mapping start *****************//
						while (!StringUtil.isBlank(Converter.getKanjiNumber(regexs))) {
							String kanjiNumStr = Converter.getKanjiNumber(regexs);
							String intNum = Converter.convertKanjiNumberToIntNumber(kanjiNumStr);
							regexs = regexs.replaceFirst(kanjiNumStr, intNum);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称を削除
								returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
								returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
								returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
								break;
							}
						}
						// *************** 漢字数字　→　int数字　変換　　mapping end *****************//
						
						// *************** int数字　→　漢字数字　変換　　mapping start ***************//
						regexs = zatuusyoData.getAnkazatuusyonm();// 大字通称name
						regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
						while (!StringUtil.isBlank(Converter.getIntNumber(regexs))) {
							String intNumStr = Converter.getIntNumber(regexs);
							String kanjiNum = Converter.getKanjiNumber(intNumStr);
							regexs = regexs.replaceFirst(intNumStr, kanjiNum);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称を削除
								returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
								returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
								returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
								break;
							} 
						}
						// *************** int数字　→　漢字数字　変換　　mapping end ***************//
						
						// *************** 小（ァ） → 大（ア）　変換　　mapping start ***************//
						regexs = zatuusyoData.getAnkazatuusyonm();// 大字通称name
						regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
						while (!StringUtil.isBlank(Converter.getSmallStr(regexs))) {
							String smallStr = Converter.getSmallStr(regexs);
							String bigstr = Converter.smallToBig(smallStr);
							regexs = regexs.replaceFirst(smallStr, bigstr);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称nameを削除
								returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
								returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
								returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
								break;
							}
						}
						// *************** 小（ァ） → 大（ア）　変換　　mapping end ***************//
					}
					/** *****************************************大字通称名に「丁目」を含まない　end*****************************************　*/
					
					/** ****************************** 「階」　→　「Ｆ」　変換　mapping start ****************************************************************/
					// 大字通称漢字は「階」を含む
					if (zatuusyoData.getAnkazatuusyonm().indexOf("階") != -1) {
						//大字通称漢字
						regexs = zatuusyoData.getAnkazatuusyonm();
						regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
						regexs = regexs.replaceFirst("階", "Ｆ");
						if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
							addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称nameを削除
							returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
							returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
							returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
							break;
						}
						
						// *************** 「階」　→　「Ｆ」 & 漢字数字　→　int数字　変換　　mapping start *****************//
						while (!StringUtil.isBlank(Converter.getKanjiNumber(regexs))) {
							String kanjiNumStr = Converter.getKanjiNumber(regexs);
							String intNum = Converter.convertKanjiNumberToIntNumber(kanjiNumStr);
							regexs = regexs.replaceFirst(kanjiNumStr, intNum);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称nameを削除
								returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
								returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
								returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
								break;
							}
						}
						// *************** 「階」　→　「Ｆ」 & 漢字数字　→　int数字　変換　　mapping end *****************//
						
						// *************** 「階」　→　「Ｆ」 & int数字　→　漢字数字　変換　　mapping start ***************//
						while (!StringUtil.isBlank(Converter.getIntNumber(regexs))) {
							String intNumStr = Converter.getIntNumber(regexs);
							String kanjiNum = Converter.getKanjiNumber(intNumStr);
							regexs = regexs.replaceFirst(intNumStr, kanjiNum);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称nameを削除
								returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
								returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
								returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
								break;
							}
						}
						// *************** 「階」　→　「Ｆ」 & int数字　→　漢字数字　変換　　mapping end ***************//

						// *************** 「階」　→　「Ｆ」 & 小（ァ） → 大（ア）　変換　　mapping start ***************//
						while (!StringUtil.isBlank(Converter.getSmallStr(regexs))) {
							String smallStr = Converter.getSmallStr(regexs);
							String bigstr = Converter.smallToBig(smallStr);
							regexs = regexs.replaceFirst(smallStr, bigstr);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 大字通称nameを削除
								returnAdd[4] = zatuusyoData.getAnkazatuusyocd();// 大字通称code
								returnAdd[5] = zatuusyoData.getAnkazatuusyonm();// 大字通称name
								returnAdd[12] = zatuusyoData.getAnkazatuusyokn();// 大字通称カナ
								break;
							}
						}
						// *************** 「階」　→　「Ｆ」 & 小（ァ） → 大（ア）　変換　　mapping end ***************//
					}
					/** ****************************** 「階」　→　「Ｆ」　変換　mapping end ******************************************************************/
				}
			}
		}
		
		if (StringUtil.isBlank(returnAdd[4])) {// 大字通称code
			// 最終record
			A027ResponseDto02 azatuusyoLastData = azatuusyoList.get(azatuusyoList.size() - 1);
			
			//大字通称コードは"000"の場合
			if ("000".equals(azatuusyoLastData.getAnkazatuusyocd())) {
				returnAdd[4] = azatuusyoLastData.getAnkazatuusyocd();// 大字通称code
				returnAdd[5] = azatuusyoLastData.getAnkazatuusyonm();// 大字通称name
				returnAdd[12] = azatuusyoLastData.getAnkazatuusyokn();// 大字通称カナ
				
				returnAdd[6] = "000";// 字丁目code
				returnAdd[7] = "";// 字丁目name
				returnAdd[13] = "";// 字丁目カナ
				returnAdd[8] = "1";// 解析結果（1：成功）
			}
		}
		
		if (!StringUtil.isBlank(returnAdd[4])) {
			return true;
		} else {
			return false;
		}
	}
	
	
	/**
	 * 字丁目を解析処理
	 * @param azacyomeDataList	ＤＢに取得した字丁目リスト
	 * @return
	 */
	private void mappingAzacyomecd(List<A027ResponseDto02> azacyomeDataList){
		
		String beforeStr = addrikanm_all;

		for (A027ResponseDto02 azacyomeData : azacyomeDataList) {
			addrikanm_all = beforeStr;
			returnAdd[6] = "";
			returnAdd[7] = "";
			returnAdd[13] = "";
			
			// 字丁目名漢字　（例：１丁目）
			if(!StringUtil.isBlank(azacyomeData.getAnkazacyomenm())){
				String regexs = azacyomeData.getAnkazacyomenm();
				regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
				if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
					addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
					returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
					returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
					returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
					returnAdd[8] = "1";// 解析結果（1：成功）
					break;
				}
			}
			
			// 字丁目名カナ　（例：１－）
			if(!StringUtil.isBlank(azacyomeData.getAnkazacyomekn())){
				String regexs = azacyomeData.getAnkazacyomekn();
				regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
				if (!StringUtil.isBlank(regexs) && regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
					addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
					returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
					returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
					returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
					returnAdd[8] = "1";// 解析結果（1：成功）
					break;
				}
				
			}
		}
		
		//上記遍歴後、字丁目code取得できない場合、もう一回遍歴
		if (StringUtil.isBlank(returnAdd[6])) {
			for (A027ResponseDto02 azacyomeData : azacyomeDataList) {
				addrikanm_all = beforeStr;
				returnAdd[6] = "";
				returnAdd[7] = "";
				returnAdd[13] = "";

				// 字丁目名漢字
				if (!StringUtil.isBlank(azacyomeData.getAnkazacyomenm())) {
					// *************** 漢字数字　→　int数字　変換　　mapping start *****************//
					//字丁目名漢字
					String regexs = azacyomeData.getAnkazacyomenm();
					regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
					while (!StringUtil.isBlank(Converter.getKanjiNumber(regexs))) {
						String kanjiNumStr = Converter.getKanjiNumber(regexs);
						String intNum = Converter.convertKanjiNumberToIntNumber(kanjiNumStr);
						regexs = regexs.replaceFirst(kanjiNumStr, intNum);
						if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
							addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
							returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
							returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
							returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
							returnAdd[8] = "1";// 解析結果（1：成功）
							break;
						}
					}
					// *************** 漢字数字　→　int数字　変換　　mapping end *****************//
					
					// *************** int数字　→　漢字数字　変換　　mapping start ***************//
					//字丁目名漢字
					regexs = azacyomeData.getAnkazacyomenm();
					regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
					while (!StringUtil.isBlank(Converter.getIntNumber(regexs))) {
						String intNumStr = Converter.getIntNumber(regexs);
						String kanjiNum = Converter.getKanjiNumber(intNumStr);
						regexs = regexs.replaceFirst(intNumStr, kanjiNum);
						if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
							addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
							returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
							returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
							returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
							returnAdd[8] = "1";// 解析結果（1：成功）
							break;
						}
					}
					// *************** int数字　→　漢字数字　変換　　mapping end ***************//
					
					// *************** 小（ァ） → 大（ア）　変換　　mapping start ***************//
					//字丁目名漢字
					regexs = azacyomeData.getAnkazacyomenm();
					regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
					while (!StringUtil.isBlank(Converter.getSmallStr(regexs))) {
						String smallStr = Converter.getSmallStr(regexs);
						String bigstr = Converter.smallToBig(smallStr);
						regexs = regexs.replaceFirst(smallStr, bigstr);
						if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
							addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
							returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
							returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
							returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
							returnAdd[8] = "1";// 解析結果（1：成功）
							break;
						}
					}
					// *************** 小（ァ） → 大（ア）　変換　　mapping end ***************//
					
					// ****************************** 「丁目」を含む　＆　「丁目」が非最終文字　→　「丁目」を削除した　mapping start ******************************//
					// 字丁目名漢字
					regexs = azacyomeData.getAnkazacyomenm();
					regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
					int lastindex = regexs.lastIndexOf("丁目");
					
					// 「丁目」を含む　＆　「丁目」が非最終文字
					if (lastindex != -1 && lastindex + 1 != regexs.length() - 1) {
						// *************** 「丁目」を削除した　mapping start ***************//
						// 文字「丁目」を削除する。
						regexs = regexs.replace("丁目", "");
						if (!StringUtil.isBlank(regexs) && regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
							addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
							returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
							returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
							returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
							returnAdd[8] = "1";// 解析結果（1：成功）
							break;
						}
						// *************** 「丁目」を削除した　mapping start ***************//
						
						// *************** 「丁目」を削除 & 漢字数字　→　int数字　変換　　mapping start *****************//
						while (!StringUtil.isBlank(Converter.getKanjiNumber(regexs))) {
							String kanjiNumStr = Converter.getKanjiNumber(regexs);
							String intNum = Converter.convertKanjiNumberToIntNumber(kanjiNumStr);
							regexs = regexs.replaceFirst(kanjiNumStr, intNum);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
								returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
								returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
								returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
								returnAdd[8] = "1";// 解析結果（1：成功）
								break;
							}
						}
						// *************** 「丁目」を削除 & 漢字数字　→　int数字　変換　　mapping end *****************//
						
						// *************** 「丁目」を削除 & int数字　→　漢字数字　変換　　mapping start ***************//
						while (!StringUtil.isBlank(Converter.getIntNumber(regexs))) {
							String intNumStr = Converter.getIntNumber(regexs);
							String kanjiNum = Converter.getKanjiNumber(intNumStr);
							regexs = regexs.replaceFirst(intNumStr, kanjiNum);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
								returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
								returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
								returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
								returnAdd[8] = "1";// 解析結果（1：成功）
								break;
							}
						}
						// *************** 「丁目」を削除 & int数字　→　漢字数字　変換　　mapping end ***************//
						
						// *************** 「丁目」を削除 & 小（ァ） → 大（ア）　変換　　mapping start ***************//
						// 字丁目名漢字
						while (!StringUtil.isBlank(Converter.getSmallStr(regexs))) {
							String smallStr = Converter.getSmallStr(regexs);
							String bigstr = Converter.smallToBig(smallStr);
							regexs = regexs.replaceFirst(smallStr, bigstr);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
								returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
								returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
								returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
								returnAdd[8] = "1";// 解析結果（1：成功）
								break;
							}
						}
						// *************** 「丁目」を削除 & 小（ァ） → 大（ア）　変換　　mapping end ***************//
						
					}
					// ****************************** 「丁目」を含む　＆　「丁目」が非最終文字　→　「丁目」を削除した　mapping end ******************************//

					/** ****************************** 「階」　→　「Ｆ」　変換　mapping start ****************************************************************/
					// 丁目名漢字は「階」を含む
					if (azacyomeData.getAnkazacyomenm().indexOf("階") != -1) {
						regexs = azacyomeData.getAnkazacyomenm();// 字丁目名漢字
						regexs = regexs.replace(" ", "").replace("　", "").replace("―", "－").replace("‐", "－").replace("ー", "－");
						regexs = regexs.replaceFirst("階", "Ｆ");
						if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
							addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目nameを削除
							returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
							returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
							returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
							returnAdd[8] = "1";// 解析結果（1：成功）
							break;
						}
						
						// *************** 「階」　→　「Ｆ」 & 漢字数字　→　int数字　変換　　mapping start *****************//
						while (!StringUtil.isBlank(Converter.getKanjiNumber(regexs))) {
							String kanjiNumStr = Converter.getKanjiNumber(regexs);
							String intNum = Converter.convertKanjiNumberToIntNumber(kanjiNumStr);
							regexs = regexs.replaceFirst(kanjiNumStr, intNum);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
								returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
								returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
								returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
								returnAdd[8] = "1";// 解析結果（1：成功）
								break;
							}
						}
						// *************** 「階」　→　「Ｆ」 & 漢字数字　→　int数字　変換　　mapping end *****************//
						
						// *************** 「階」　→　「Ｆ」 & int数字　→　漢字数字　変換　　mapping start ***************//
						while (!StringUtil.isBlank(Converter.getIntNumber(regexs))) {
							String intNumStr = Converter.getIntNumber(regexs);
							String kanjiNum = Converter.getKanjiNumber(intNumStr);
							regexs = regexs.replaceFirst(intNumStr, kanjiNum);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
								returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
								returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
								returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
								returnAdd[8] = "1";// 解析結果（1：成功）
								break;
							}
						}
						// *************** 「階」　→　「Ｆ」 & int数字　→　漢字数字　変換　　mapping end ***************//

						// *************** 「階」　→　「Ｆ」 & 小（ァ） → 大（ア）　変換　　mapping start ***************//
						while (!StringUtil.isBlank(Converter.getSmallStr(regexs))) {
							String smallStr = Converter.getSmallStr(regexs);
							String bigstr = Converter.smallToBig(smallStr);
							regexs = regexs.replaceFirst(smallStr, bigstr);
							if (regexs.length() <= addrikanm_all.length() && regexs.equals(addrikanm_all.substring(0, regexs.length()))) {
								addrikanm_all = addrikanm_all.substring(regexs.length());// 字丁目を削除
								returnAdd[6] = azacyomeData.getAnkazacyomecd();// 字丁目code
								returnAdd[7] = azacyomeData.getAnkazacyomenm();// 字丁目name
								returnAdd[13] = azacyomeData.getAnkazacyomekn();// 字丁目カナ
								returnAdd[8] = "1";// 解析結果（1：成功）
								break;
							}
						}
						// *************** 「階」　→　「Ｆ」 & 小（ァ） → 大（ア）　変換　　mapping end ***************//
					}
					/** ****************************** 「階」　→　「Ｆ」　変換　mapping end ******************************************************************/
				}
			}
		}

		// 字丁目code=空
		if (StringUtil.isBlank(returnAdd[6])) {
			//最終レコード
			A027ResponseDto02 azacyomeLastData = azacyomeDataList.get(azacyomeDataList.size() - 1);

			//字丁目コードは"000"の場合
			if ("000".equals(azacyomeLastData.getAnkazacyomecd())) {
				returnAdd[6] = azacyomeLastData.getAnkazacyomecd();// 字丁目code
				returnAdd[7] = azacyomeLastData.getAnkazacyomenm();// 字丁目name
				returnAdd[13] = azacyomeLastData.getAnkazacyomekn();// 字丁目カナ
				returnAdd[8] = "1";// 解析結果（1：成功）
			}
		}
	}
}
