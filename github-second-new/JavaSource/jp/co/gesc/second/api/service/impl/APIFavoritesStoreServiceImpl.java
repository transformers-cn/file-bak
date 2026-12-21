package jp.co.gesc.second.api.service.impl;

import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.api.base.APIConstant;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.dao.APICommonDao;
import jp.co.gesc.second.api.dao.APIFavoritesStoreDao;
import jp.co.gesc.second.api.model.FavoritesStore;
import jp.co.gesc.second.api.model.Store;
import jp.co.gesc.second.api.service.APIFavoritesStoreService;
import jp.co.gesc.second.api.util.Common;

/**
*
* File Name: APIFavoritesGetServiceImpl.java (お気に入り検索)
*
* Created: 2017/5/04
* Original Author: YQ
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0        2017/5/04        YQ            新規作成
**/
public class APIFavoritesStoreServiceImpl extends BaseBusinessServiceImpl implements APIFavoritesStoreService {

    private APIFavoritesStoreDao apiFavoritesStoreDao;

    private APICommonDao apiCommonDao;


    /**
     * @return apiFavoritesStoreDao
     */
    public APIFavoritesStoreDao getApiFavoritesStoreDao() {
        return apiFavoritesStoreDao;
    }


    /**
     * @param apiFavoritesStoreDao セットする apiFavoritesStoreDao
     */
    public void setApiFavoritesStoreDao(APIFavoritesStoreDao apiFavoritesStoreDao) {
        this.apiFavoritesStoreDao = apiFavoritesStoreDao;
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


    /**
     * お気に入り検索
     *
     * @param userId ユーザーId
     * @return APIResponse
     */

    public APIResponse getFavoritesStores(String userId) {

        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(userId))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");

        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError( MessageConstant.ERR096);

            List<Store> stores = apiFavoritesStoreDao.getFavoritesStores(userId);

            if (stores!=null && stores.size()>0) {
                for(Store store:stores) {
                    Common.setStoreLeaseLoan(store);
                }
            }

            return res.setBizSuccess(stores);

        case APIConstant.API_USER_TYPE_EXTERNAL :
            return res.setBizError( MessageConstant.ERR124);
        default:
            return res.setBizError( MessageConstant.ERR096);
        }
    }


    @Override
    public APIResponse postFavoritesStore(String userId, String storeCode) {
        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(userId))
            return res.setBizError(MessageConstant.ERR012,"ユーザーID");

        if (StringUtil.isEmpty(storeCode))
            return res.setBizError( MessageConstant.ERR012,"ストアコード");

        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL:
            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError( MessageConstant.ERR096);

            if (!apiCommonDao.isExistStore(storeCode))
                return res.setBizError(MessageConstant.ERR026);

            Store store = apiFavoritesStoreDao.getFavoritesStore(userId, storeCode);

            if (store==null) {
            	FavoritesStore fstore = new FavoritesStore();
            	fstore.setUserId(userId);
            	fstore.setStoreCode(storeCode);
                apiFavoritesStoreDao.postFavoritesStore(fstore);
            }
            return res.setBizSuccess(null);

        case APIConstant.API_USER_TYPE_EXTERNAL :
            return res.setBizError( MessageConstant.ERR124);
        default:
            return res.setBizError(MessageConstant.ERR096);

        }
    }


    @Override
    public APIResponse deleteFavoritesStore(String userId, String storeCode) {
        APIResponse res = new APIResponse();

        if (StringUtil.isEmpty(userId))
            return res.setBizError( MessageConstant.ERR012,"ユーザーID");

        if (StringUtil.isEmpty(storeCode))
            return res.setBizError( MessageConstant.ERR012,"ストアコード");


        switch (Common.userType(userId)) {
        case APIConstant.API_USER_TYPE_INTERNAL :
            if (!apiCommonDao.isExistInternalUser(userId))
                return res.setBizError( MessageConstant.ERR096);

            apiFavoritesStoreDao.deleteFavoritesStore(userId, storeCode);
            return res.setBizSuccess(null);

        case APIConstant.API_USER_TYPE_EXTERNAL :
            return res.setBizError( MessageConstant.ERR124);

        default:
            return res.setBizError(MessageConstant.ERR096);
        }
    }

}
