package jp.co.gesc.second.dao;
import java.util.List;
import jp.co.gesc.second.valueobject.GetSearchUserInfoVO;

public interface GetSearchUserInfoDao {
	public List getSerachList(GetSearchUserInfoVO getSearchUserInfoVO);
}
