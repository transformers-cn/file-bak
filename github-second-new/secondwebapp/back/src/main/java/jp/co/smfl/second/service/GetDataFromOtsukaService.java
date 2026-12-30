package jp.co.smfl.second.service;

import jp.co.smfl.second.dto.GetDataFromOtsukaReqDto;

/**
 * 大塚商会与信依頼データ取込サービスインタフェース
 */
public interface GetDataFromOtsukaService {

    /**
     * 大塚商会与信依頼データの取込処理を実行し応答用JavaScriptを返却する
     * @param reqDto 大塚商会与信依頼リクエストDTO
     * @param clientIp クライアントIPアドレス
     * @return 応答HTMLに埋め込むJavaScript文字列
     */
    String executeOtsukaIntake(GetDataFromOtsukaReqDto reqDto, String clientIp);
}
