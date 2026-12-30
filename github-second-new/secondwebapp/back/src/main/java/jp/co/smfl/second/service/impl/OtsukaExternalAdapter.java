package jp.co.smfl.second.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.CommonStringUtil;
import jp.co.smfl.base.util.PcToAcosUtility;
import jp.co.smfl.second.config.OtsukaProperties;
import jp.co.smfl.second.dto.AddressMasterDto;
import jp.co.smfl.second.dto.GetDataFromOtsukaDto;
import jp.co.smfl.second.dto.OtsukaToSecondHoujinDto;
import jp.co.smfl.second.dto.OtsukaToSecondHukkenDto;
import jp.co.smfl.second.dto.OtsukaToSecondMisekaDto;
import jp.co.smfl.second.dto.SendOtsukaDto;
import jp.co.smfl.second.mapper.GetDataFromOtsukaMapper;
import jp.co.smfl.second.webservice.WebserviceManager;
import jp.gecapital.schema.ei.ito.apl.AplRegInType;
import jp.gecapital.schema.ei.ito.apl.ItoBuKenInfoType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 大塚商会連携におけるDB操作およびESB電文編集アダプタクラス
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OtsukaExternalAdapter {

    private final GetDataFromOtsukaMapper otsukaMapper;
    private final WebserviceManager webserviceManager;
    private final OtsukaProperties props;

    private final AtomicInteger pocSeqGenerator = new AtomicInteger(1000);

    /**
     * 店課マスタからサプライヤコードを補完する
     * @param vo 大塚商会与信依頼VO
     */
    public void enrichMisekaMaster(GetDataFromOtsukaDto vo) {
        if (props.getPoc().isEnabled()) {
            if ("ERR_MISEKA".equals(vo.getVenddeptcd())) {
                return;
            }
            vo.setAnkstrcd("ST001");
            vo.setKnjstrnamn("Sample Corp");
            vo.setAnksplgrpcd("G001");
            vo.setAnksplhonhancd("100000001");
            vo.setAnksplbuegycd("SJ01");
            return;
        }
        List<OtsukaToSecondMisekaDto> list = otsukaMapper.selectMisekaByOtsukaCd(vo.getVenddeptcd());
        if (list != null && !list.isEmpty()) {
            OtsukaToSecondMisekaDto m = list.getFirst();
            vo.setAnkstrcd(m.getSecondankstrcd());
            vo.setKnjstrnamn(m.getSecondknjstrnamn());
            vo.setAnksplgrpcd(m.getAnksplgrpcd());
            vo.setAnksplhonhancd(m.getAnksplhonhancd());
            vo.setAnksplbuegycd(m.getAnksplbuegycd());
        }
    }

    /**
     * 物件マスタおよびITO機種マスタから品番と商品名を補完する
     * @param vo 大塚商会与信依頼VO
     */
    public void enrichHukkenMaster(GetDataFromOtsukaDto vo) {
        if (props.getPoc().isEnabled()) {
            if ("ERR_BUKKEN".equals(vo.getBukkentype())) {
                return;
            }
            vo.setAnkhinban1("PC1001");
            vo.setKnjhinnam1("Personal Computer Set");
            return;
        }
        List<OtsukaToSecondHukkenDto> list = otsukaMapper.selectHukkenByBushuNm(vo.getBukkentype());
        if (list != null && !list.isEmpty()) {
            vo.setAnkhinban1(list.get(0).getSecondankcode2());
            vo.setKnjhinnam1(list.get(0).getSecondknjcodename());
            if (list.size() > 1) {
                vo.setAnkhinban2(list.get(1).getSecondankcode2());
                vo.setKnjhinnam2(list.get(1).getSecondknjcodename());
            }
        }
        if (!StringUtils.hasText(vo.getBukkennm())) {
            if (StringUtils.hasText(vo.getAnkhinban1()) && !StringUtils.hasText(vo.getKnjhinnam1())) {
                List<String> names = otsukaMapper.selectItemKanjiNmFromIto(vo.getAnkhinban1());
                if (names != null && !names.isEmpty()) {
                    vo.setKnjhinnam1(names.getFirst());
                }
            }
            if (StringUtils.hasText(vo.getAnkhinban2()) && !StringUtils.hasText(vo.getKnjhinnam2())) {
                List<String> names = otsukaMapper.selectItemKanjiNmFromIto(vo.getAnkhinban2());
                if (names != null && !names.isEmpty()) {
                    vo.setKnjhinnam2(names.getFirst());
                }
            }
        }
    }

    /**
     * 法人格マスタからSECOND法人格コードを補完する
     * @param vo 大塚商会与信依頼VO
     */
    public void enrichHoujinMaster(GetDataFromOtsukaDto vo) {
        if (props.getPoc().isEnabled()) {
            if ("ERR_HOUJIN".equals(vo.getHoujinkaku())) {
                return;
            }
            vo.setSecondhoujin("01");
            return;
        }
        List<OtsukaToSecondHoujinDto> list = otsukaMapper.selectHoujinByHojinNm(vo.getHoujinkaku());
        if (list != null && !list.isEmpty()) {
            vo.setSecondhoujin(list.getFirst().getSecondankcode2());
        }
    }

    /**
     * 郵便番号から住所マスタを検索し都道府県および市区町村コードを補完する
     * @param vo 大塚商会与信依頼VO
     */
    public void enrichAddressCodes(GetDataFromOtsukaDto vo) {
        if (props.getPoc().isEnabled()) {
            if ("0000000".equals(vo.getZipcd())) {
                vo.setAddressMappingErrmsg("Invalid postal code in PoC test.");
                return;
            }
            vo.setCntorknjtdcd("23");
            vo.setCntorankshikucd("23100");
            vo.setCntorjcomnmcd("001");
            vo.setCntorjchoumecd("001");
            vo.setAddrikanmForESB(vo.getAddrikanm());
            vo.setAddrikanmkn("");
            vo.setAddrikanmknForESB("");
            return;
        }
        List<AddressMasterDto> list = otsukaMapper.selectAddressListByZip(vo.getZipcd());
        if (list == null || list.isEmpty()) {
            vo.setAddressMappingErrmsg("Postal code not found in UN2M004.");
            return;
        }
        AddressMasterDto addr = list.getFirst();
        vo.setCntorknjtdcd(addr.getAnktodofukencd());
        vo.setCntorankshikucd(addr.getAnksikucyosncd());
        vo.setCntorjcomnmcd(addr.getAnkazatuusyocd());
        vo.setCntorjchoumecd(addr.getAnkazacyomecd());
        String stripped = vo.getAddrikanm().replaceFirst(addr.getAnktodofukennm(), "")
                .replaceFirst(addr.getAnksikucyosnnm(), "");
        vo.setAddrikanmForESB(stripped);
        vo.setAddrikanmkn("");
        vo.setAddrikanmknForESB("");
    }

    /**
     * 初回依頼管理番号から既存整理番号を取得する
     * @param lastIraiNo 初回依頼管理番号
     * @return 整理番号
     */
    public String findSeirinoByLastIraiNo(String lastIraiNo) {
        if (!StringUtils.hasText(lastIraiNo)) {
            return "";
        }
        if (props.getPoc().isEnabled()) {
            return "SR" + lastIraiNo;
        }
        List<String> list = otsukaMapper.selectSeirinoByLastIraino(lastIraiNo);
        return (list != null && !list.isEmpty() && list.getFirst() != null) ? list.getFirst() : "";
    }

    /**
     * 大塚商会申込情報テーブル（UN1M013）へ申込レコードを登録する
     * @param vo 大塚商会与信依頼VO
     * @return 登録件数
     */
    public int insertIntoUN1M013(GetDataFromOtsukaDto vo) {
        if (props.getPoc().isEnabled()) {
            if (props.getPoc().isSimulateDbInsertFail()) {
                log.error("[PoC] Simulated UN1M013 insert failure for iraino={}", vo.getIraino());
                return 0;
            }
            vo.setNumseq(pocSeqGenerator.incrementAndGet());
            log.info("[PoC] UN1M013 inserted: numseq={}, iraino={}, iraiShinki={}, seirino={}, hojinid={}",
                    vo.getNumseq(), vo.getIraino(), vo.getIraiShinki(), vo.getSeirino(), vo.getHojinid());
            return 1;
        }
        return otsukaMapper.insertRequestInfoUn1m013(vo);
    }

    /**
     * ITO内の重複申込整理番号を検索する
     * @param telNoNoHyphen ハイフン除去済電話番号
     * @param modelCodes ITO機種コード上3桁リスト
     * @return 既存整理番号
     */
    public String findExistingItoAplNo(String telNoNoHyphen, List<String> modelCodes) {
        if (props.getPoc().isEnabled()) {
            return "0999999999".equals(telNoNoHyphen) ? "EXIST999" : "";
        }
        List<String> list = otsukaMapper.selectExistingItoAplNo(telNoNoHyphen, modelCodes);
        return (list != null && !list.isEmpty()) ? String.join(",", list) : "";
    }

    /**
     * UN1M013内の同一調査依頼管理番号件数を取得する
     * @param iraiNo 調査依頼管理番号
     * @return レコード件数
     */
    public int countOtsukaRequestByIraiNo(String iraiNo) {
        if (props.getPoc().isEnabled()) {
            return 1;
        }
        List<?> list = otsukaMapper.selectOtsukaRequestByIraiNo(iraiNo);
        return list == null ? 0 : list.size();
    }

    /**
     * ESB申込登録リクエストを編集しWebサービスを呼び出す
     * @param vo 大塚商会与信依頼VO
     * @return ESB送信成功の場合true
     */
    public boolean callEsbAplReg(GetDataFromOtsukaDto vo) {
        if (props.getPoc().isEnabled()) {
            if (props.getPoc().isSimulateEsbFail()) {
                log.error("[PoC] Simulated ESB AplReg failure. iraino={}", vo.getIraino());
                return false;
            }
            log.info("[PoC] ESB AplReg succeeded. iraino={}", vo.getIraino());
            return true;
        }
        return webserviceManager.aplReg_Otsuka(buildAplRegRequest(vo));
    }

    /**
     * UN1M013のESB送信フラグおよびエラーフラグを更新する
     * @param vo 大塚商会与信依頼VO
     * @param isEsbSuccess ESB送信成功フラグ
     */
    public void updateUn1m013Status(GetDataFromOtsukaDto vo, boolean isEsbSuccess) {
        if (props.getPoc().isEnabled()) {
            log.info("[PoC] UN1M013 status updated: iraino={}, sendesbflg={}, errorflg={}", vo.getIraino(),
                    vo.getSendesbflg(), vo.getErrorflg());
            return;
        }
        if (isEsbSuccess) {
            otsukaMapper.updateOtsukaSendEsbFlg(vo);
        } else {
            otsukaMapper.updateOtsukaFlag(vo);
        }
    }

    /**
     * 個人案件の審査結果NGをUN1M014へ登録し大塚商会へ結果通知を実行する
     * @param vo 大塚商会与信依頼VO
     */
    public void executeIndividualNgCallback(GetDataFromOtsukaDto vo) {
        if (props.getPoc().isEnabled()) {
            log.info("[PoC] UN1M014 inserted (KEKKA=NG) and Otsuka HTTP GET callback executed for iraino={}",
                    vo.getIraino());
            return;
        }
        String now = new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date());
		SendOtsukaDto sendOtsukaVo = new SendOtsukaDto();
		// 調査依頼管理№
		if (CommonStringUtil.nullToBlank(vo.getIraino()).getBytes().length > 8) {
			sendOtsukaVo.setIraino(CommonStringUtil.nullToBlank(vo.getIraino()).substring(0, 8));
		} else {
			sendOtsukaVo.setIraino(vo.getIraino());
		}		
		sendOtsukaVo.setKekka(SystemConstant.KEKKA_NG);		
		sendOtsukaVo.setComent1(SystemConstant.COMENT1_KOJIN);
		sendOtsukaVo.setCreatedate(now.substring(0, 8));
		sendOtsukaVo.setCreatetime(now.substring(9, 15));
		sendOtsukaVo.setSendinfostatus("0");
		sendOtsukaVo.setRecinfostatus("0");
		otsukaMapper.insertIntoOtsukaResult(sendOtsukaVo);
	}

	/**
	 * 大塚商会与信依頼VOからESB申込登録用SOAPリクエストを生成する
	 * 
	 * @param vo 大塚商会与信依頼VO
	 * @return ESB申込登録リクエスト
	 */
	private AplRegInType buildAplRegRequest(GetDataFromOtsukaDto vo) {
		AplRegInType req = new AplRegInType();
		req.setStoreCD(PcToAcosUtility.pcToAcos(CommonStringUtil.nullToBlank(vo.getAnksplhonhancd())));
		req.setStoreeigyoCd(CommonStringUtil.nullToBlank(vo.getAnksplbuegycd()));
		req.setSupgroupCd(CommonStringUtil.nullToBlank(vo.getAnksplgrpcd()));
		req.setStoreName(CommonStringUtil.nullToBlank(vo.getKnjstrnamn()));
		req.setApplicantCls(CommonStringUtil.nullToBlank(vo.getHojinid()));
		req.setParrtNersCD("");
		req.setParrtdepartmentCd("");
		if (SystemConstant.SECONDHOUJIN_DEFAULT.equals(PcToAcosUtility.pcToAcos(CommonStringUtil.nullToBlank(vo.getSecondhoujin())))) {
			req.setCorporateDesignationCLS(SystemConstant.STRING_BLANK);
			req.setCorporateDesignationBACLS(SystemConstant.STRING_BLANK);
		} else {
			req.setCorporateDesignationCLS(
					PcToAcosUtility.pcToAcos(CommonStringUtil.nullToBlank(vo.getSecondhoujin())));
			req.setCorporateDesignationBACLS(PcToAcosUtility.pcToAcos(CommonStringUtil.nullToBlank(vo.getMaeatokbn())));
		}
		req.setApplicantKanaNM(CommonStringUtil.truncate(CommonStringUtil.nullToBlank(vo.getChosanmkn()), 30));
		req.setApplicantKanjiNM(CommonStringUtil.nullToBlank(vo.getChosanm()));
		req.setWorkDeptKanjiNM("");
		req.setWorkContactKanjiNM("");
		req.setPostalCD(PcToAcosUtility.pcToAcos(CommonStringUtil.nullToBlank(vo.getZipcd())));
		req.setApplicantprefectureCd(CommonStringUtil.nullToBlank(vo.getCntorknjtdcd()));
		req.setApplicantmunicipalityCd(CommonStringUtil.nullToBlank(vo.getCntorankshikucd()));
		req.setApplicantpopularnameCd(CommonStringUtil.nullToBlank(vo.getCntorjcomnmcd()));
		req.setApplicantchomeCd(CommonStringUtil.nullToBlank(vo.getCntorjchoumecd()));
		String addrDetail = CommonStringUtil.nullToBlank(vo.getAddrikanmForESB()).replaceAll("[\s　]+", "");
		req.setAddressKanjiDetailNM(CommonStringUtil.truncate(addrDetail, 30));
		req.setAddressKanaDetailNM("");
		req.setRepKanaNM("");
		req.setRepNM("");
		req.setApplicantPhoneNO(PcToAcosUtility.pcToAcos(CommonStringUtil.nullToBlank(vo.getTelno())));
		req.setWorkRepPhoneNO("");
		req.setEstYM("");
		req.setIndustry("");
		req.setCapital(0L);
		req.setAnnualSales(0L);
		req.setStyleNO(SystemConstant.WEBTORSYU_LEASE);
		String styleType = switch (CommonStringUtil.nullToBlank(vo.getCancelcontsn())) {
		case SystemConstant.CANCEL_CONT_SN_ZISYA -> SystemConstant.STRMSG_WEBMOUKEI_GRADE_UP;
		case SystemConstant.CANCEL_CONT_SN_OTHER, SystemConstant.CANCEL_CONT_SN_ZISYA_OTHER -> SystemConstant.MOUKEI_OTHER;
		default -> SystemConstant.STRMSG_WEBMOUKEI_CREATE;
		};
		req.setStyleType(styleType);
		req.setOwnedstoreCd("");
		req.setOwnedstoredepartmentCd("");
		req.setOwnedstoreNm("");
		req.setOwnedstoreKn("");
		req.setOwnedbrithday("");
		req.setOwnedsexy("");
		req.setOwnedstoreTel("");
		req.setOwnedstorePostbango("");
		req.setOwnedstoreAddress("");
		req.setOwnedstoreFurigana("");
		req.setOwnedstoreprefectureCd("");
		req.setOwnedstoremunicipalityCd("");
		req.setOwnedstorepopularnameCd("");
		req.setOwnedstorechomeCd("");
		req.setAssociatedsalestoreNm("");
		req.setAssociatedsupplierNm1("");
		req.setAssociatedsupplierNm2("");
		req.getItoBuKenInfolist().add(buildBukkenItem(vo.getAnkhinban1(), vo.getBukkennm(), vo.getKnjhinnam1()));
		if (StringUtils.hasText(vo.getAnkhinban2())) {
			req.getItoBuKenInfolist().add(buildBukkenItem(vo.getAnkhinban2(), vo.getBukkennm(), vo.getKnjhinnam2()));
		}
		long collectTimes = CommonStringUtil.parseLongSafe(vo.getContmons()) * 12L;
		long monthAmt = CommonStringUtil.parseLongSafe(vo.getMonlamt());
		req.setCollectTimes(collectTimes);
		req.setMonthAMTLeaseAMT(monthAmt);
		req.setPROPERTYPRICE(CommonStringUtil.parseLongSafe(vo.getVendamt()));
		req.setCNTAMT(SystemConstant.CALCKBN_1.equals(vo.getCalckbn()) ? String.valueOf(monthAmt * collectTimes) : "0");
		req.setGEContactCD("");
		req.setGEContactNM(CommonStringUtil.nullToBlank(vo.getVendtantonm()));
		req.setRCPTMean(SystemConstant.ANKUKEHOU_WEB);
		String aplComment = switch (CommonStringUtil.nullToBlank(vo.getCancelcontsn())) {
			case SystemConstant.CANCEL_CONT_SN_ZISYA -> "★GU★　解約金：" + CommonStringUtil.formatAmount(vo.getCancelinfo5()) + "円（税抜）　取引先CD："
					+ CommonStringUtil.nullToBlank(vo.getCancelinfo1()) + "　予定日："
					+ CommonStringUtil.nullToBlank(vo.getCancelcontdt());
			case SystemConstant.CANCEL_CONT_SN_OTHER -> "他社解約金：" + CommonStringUtil.formatAmount(vo.getCancelinfo6()) + "円（税抜）";
			case SystemConstant.CANCEL_CONT_SN_ZISYA_OTHER -> "★自社他社混在★　他社解約金：" + CommonStringUtil.formatAmount(vo.getCancelinfo6()) + "円（税抜）";
			default -> SystemConstant.STRING_BLANK;
		};
		req.setAPLComment(aplComment);
		req.setFAXAPLRCPTDTTM("");
		String kigyoNo = PcToAcosUtility.pcToAcos(CommonStringUtil.nullToBlank(vo.getKigyono()));
		req.setTDBCD(SystemConstant.TDBCODE_DEFAULT.equals(kigyoNo) ? SystemConstant.STRING_BLANK : kigyoNo);
		req.setApplicantNo(SystemConstant.STRING_BLANK);
		req.setGaibutantouCd(SystemConstant.STRING_BLANK);
		req.setAutoFaxFlg("0");
		req.setIraiNo(CommonStringUtil.nullToBlank(vo.getIraino()));
		req.setTenkacd(CommonStringUtil.nullToBlank(vo.getVenddeptcd()));
		req.setVendtantonmkn(PcToAcosUtility.pcToAcosForOtsuka(CommonStringUtil.nullToBlank(vo.getVendtantonmkn())));
		req.setCalcKbn(CommonStringUtil.nullToBlank(vo.getCalckbn()));
		req.setInfovendor(CommonStringUtil.nullToBlank(vo.getInfovendor()));
		req.setMoukbn(SystemConstant.MOUKBN_01);
		req.setNumseq(String.valueOf(vo.getNumseq()));
		req.setCancelContSn(CommonStringUtil.nullToBlank(vo.getCancelcontsn()));
		req.setCancelContKbn(CommonStringUtil.nullToBlank(vo.getCancelcontkbn()));
		req.setCancelContDt(CommonStringUtil.nullToBlank(vo.getCancelcontdt()));
		req.setCancelInfo1(CommonStringUtil.nullToBlank(vo.getCancelinfo1()));
		req.setCancelInfo2(CommonStringUtil.nullToBlank(vo.getCancelinfo2()));
		req.setCancelInfo3(CommonStringUtil.nullToBlank(vo.getCancelinfo3()));
		req.setCancelInfo4(CommonStringUtil.nullToBlank(vo.getCancelinfo4()));
		req.setCancelInfo5(CommonStringUtil.nullToBlank(vo.getCancelinfo5()));
		req.setCancelInfo6(CommonStringUtil.nullToBlank(vo.getCancelinfo6()));
		req.setCancelInfo7(CommonStringUtil.nullToBlank(vo.getCancelinfo7()));
		return req;
	}

	/**
	 * ITO物件情報明細を生成する
	 * 
	 * @param hinban      ITO機種コード
	 * @param bukkenNm    入力物件名
	 * @param masterHinNm マスタ商品名
	 * @return ITO物件情報明細
	 */
	private ItoBuKenInfoType buildBukkenItem(String hinban, String bukkenNm, String masterHinNm) {
		ItoBuKenInfoType item = new ItoBuKenInfoType();
		item.setITOMODELCD(PcToAcosUtility.pcToAcos(CommonStringUtil.nullToBlank(hinban)));
		String name = StringUtils.hasText(bukkenNm) ? bukkenNm : CommonStringUtil.nullToBlank(masterHinNm);
		item.setPropertyNM(CommonStringUtil.truncate(name, SystemConstant.MAX_HINNAM));
		item.setPROPERTYMODEL("");
		item.setPropertyNUM(1);
		item.setINSTALATIONPLACECLS("");
		item.setINSTALATIONPOSTALCD("");
		item.setInstalationmunicipalityCd("");
		item.setInstalationpopularnameCd("");
		item.setInstalationchomeCd("");
		item.setINSTALATIONLOCATIONDETAILNM("");
		return item;
	}
}