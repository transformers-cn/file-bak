package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import jp.co.smfl.second.dto.AddressMasterDto;
import jp.co.smfl.second.dto.ErrorLogDto;
import jp.co.smfl.second.dto.GetDataFromOtsukaDto;
import jp.co.smfl.second.dto.OtsukaToSecondHoujinDto;
import jp.co.smfl.second.dto.OtsukaToSecondHukkenDto;
import jp.co.smfl.second.dto.OtsukaToSecondMisekaDto;
import jp.co.smfl.second.dto.SalesIsrAdminMailInfoDto;
import jp.co.smfl.second.dto.SendOtsukaDto;

/**
 * 大塚商会与信連携MyBatisマッパーインタフェース
 */
@Mapper
public interface GetDataFromOtsukaMapper {

    /**
     * 汎用マスタ（UN1M999）からパラメータ1リストを取得する
     * @param infoType 情報区分
     * @return パラメータ1リスト
     */
    List<String> selectCommonMasterParam1List(@Param("infoType") String infoType);

    /**
     * DB有効フラグ（UN2M201）を取得する
     * @param tableNames 対象テーブル名リスト
     * @return 有効フラグ合計値
     */
    String selectDbEnableFlag(@Param("tableNames") List<String> tableNames);

    /**
     * 店課コードからサプライヤ情報（UN1M017・UN2M003）を取得する
     * @param otsukamisekacd 大塚店課コード
     * @return 店課マッピングリスト
     */
    List<OtsukaToSecondMisekaDto> selectMisekaByOtsukaCd(@Param("otsukamisekacd") String otsukamisekacd);

    /**
     * 物件種類からITO機種コード（UN1M015・UN1M010）を取得する
     * @param otsukabushukjnm 大塚物件種類名
     * @return 物件マッピングリスト
     */
    List<OtsukaToSecondHukkenDto> selectHukkenByBushuNm(@Param("otsukabushukjnm") String otsukabushukjnm);

    /**
     * ITO機種マスタ（UN2M007）から商品名漢字を取得する
     * @param itomodelCd ITO機種コード
     * @return 商品名漢字リスト
     */
    List<String> selectItemKanjiNmFromIto(@Param("itomodelCd") String itomodelCd);

    /**
     * 法人格名からSECOND法人格コード（UN1M016）を取得する
     * @param otsukahojinkjnm 大塚法人格名
     * @return 法人格マッピングリスト
     */
    List<OtsukaToSecondHoujinDto> selectHoujinByHojinNm(@Param("otsukahojinkjnm") String otsukahojinkjnm);

    /**
     * 郵便番号から住所マスタ（UN2M004）を取得する
     * @param zipcd 郵便番号
     * @return 住所マスタリスト
     */
    List<AddressMasterDto> selectAddressListByZip(@Param("zipcd") String zipcd);

    /**
     * 初回依頼管理番号から既存整理番号（UN1M013）を取得する
     * @param lastIraino 初回依頼管理番号
     * @return 整理番号リスト
     */
    List<String> selectSeirinoByLastIraino(@Param("lastIraino") String lastIraino);

    /**
     * 大塚商会申込情報テーブル（UN1M013）へ申込データを登録する
     * @param vo 申込情報VO
     * @return 登録件数
     */
    int insertRequestInfoUn1m013(GetDataFromOtsukaDto vo);

    /**
     * 調査依頼管理番号から申込情報（UN1M013）を取得する
     * @param iraino 調査依頼管理番号
     * @return 申込情報リスト
     */
    List<GetDataFromOtsukaDto> selectOtsukaRequestByIraiNo(@Param("iraino") String iraino);

    /**
     * 申込情報（UN1M013）のエラーフラグおよびESB送信フラグを更新する
     * @param vo 申込情報VO
     * @return 更新件数
     */
    int updateOtsukaFlag(GetDataFromOtsukaDto vo);

    /**
     * 申込情報（UN1M013）のESB送信フラグを更新する
     * @param vo 申込情報VO
     * @return 更新件数
     */
    int updateOtsukaSendEsbFlg(GetDataFromOtsukaDto vo);

    /**
     * エラーログテーブル（UN1M018）へエラー情報を登録する
     * @param errorLogDto エラーログDTO
     * @return 登録件数
     */
    int insertIntoErrorLog(ErrorLogDto errorLogDto);

    /**
     * 営業およびISRのメールアドレス（UN2M003・UN2M006）を取得する
     * @param param 検索条件DTO
     * @return メールアドレスDTO
     */
    SalesIsrAdminMailInfoDto selectSalesIsrMailAddr(SalesIsrAdminMailInfoDto param);

    /**
     * 大塚商会審査結果テーブル（UN1M014）へ審査結果を登録する
     * @param sendOtsukaDto 審査結果DTO
     * @return 登録件数
     */
    int insertIntoOtsukaResult(SendOtsukaDto sendOtsukaDto);

    /**
     * 大塚商会審査結果テーブル（UN1M014）の送信ステータスを更新する
     * @param sendOtsukaDto 審査結果DTO
     * @return 更新件数
     */
    int updateSendInfoStatus(SendOtsukaDto sendOtsukaDto);

    /**
     * 大塚商会審査結果テーブル（UN1M014）の受信ステータスを更新する
     * @param sendOtsukaDto 審査結果DTO
     * @return 更新件数
     */
    int updateRecInfoStatus(SendOtsukaDto sendOtsukaDto);

    /**
     * ITO既存申込テーブルから重複申込の整理番号を取得する
     * @param selectkey2 ハイフン除去済電話番号
     * @param itomodelCodes ITO機種コード上3桁リスト
     * @return 整理番号リスト
     */
    List<String> selectExistingItoAplNo(
            @Param("selectkey2") String selectkey2,
            @Param("itomodelCodes") List<String> itomodelCodes);
}
