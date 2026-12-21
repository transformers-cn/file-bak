package jp.co.gesc.second.api.service;

import jp.co.gesc.second.api.base.APIResponse;

/**
*
* File Name: APIFavoritesGetService.java (Ç®ãCÇ…ì¸ÇËåüçı)
*
* Created: 2017/5/04
* Original Author: YQ
*
*-----------------------------------------------------------
*Å@Version    When            Who            Why
*-----------------------------------------------------------
*    1.0        2017/5/04        YQ            êVãKçÏê¨
**/
public interface APIFavoritesStoreService {

    public APIResponse getFavoritesStores(String userId);

    public APIResponse postFavoritesStore(String userId, String storeCode);

    public APIResponse deleteFavoritesStore(String userId, String storeCd);

}
