package jp.co.gesc.second.api.dao;

import java.util.List;

import jp.co.gesc.second.api.model.FavoritesStore;
import jp.co.gesc.second.api.model.Store;

public interface APIFavoritesStoreDao {

    public List<Store> getFavoritesStores(String userId);

    public Store getFavoritesStore(String userId,String storeCode);

    public int deleteFavoritesStore(String userId,String storeCode);

    public void postFavoritesStore(FavoritesStore store);

}
