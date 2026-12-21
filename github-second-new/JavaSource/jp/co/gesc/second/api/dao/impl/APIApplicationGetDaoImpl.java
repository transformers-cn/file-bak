package jp.co.gesc.second.api.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APIApplicationGetDao;
import jp.co.gesc.second.api.model.Address;
import jp.co.gesc.second.api.model.ApplicationDetail;
import jp.co.gesc.second.api.model.Product;
public class APIApplicationGetDaoImpl extends SqlMapClientDaoSupport implements APIApplicationGetDao {

    @Override
    public ApplicationDetail getApplication(String ankWebMouNo) {

        List<ApplicationDetail> ApplicationDetails = getSqlMapClientTemplate().queryForList("getWebbMoushikomi", ankWebMouNo);
        if (ApplicationDetails!=null && ApplicationDetails.size()>0)
            return (ApplicationDetails.get(0));
        else
            return null;
    }

    @Override
    public String getCorporateCaseCode(String corporateCase) {

         return  (String)getSqlMapClientTemplate().queryForObject("getCorporateCaseCode", corporateCase);
    }

    @Override
    public Address getApplicantAddress(String ankZip, String ankJis) {

        Map<String,String> param = new HashMap<String,String>();
        param.put("ankJis", ankJis);
        param.put("ankZip", ankZip);

        //return  (Address)getSqlMapClientTemplate().queryForObject("getApplicantAddress", param);
        List<Address> addresses = getSqlMapClientTemplate().queryForList("getApplicantAddress", param);
        if (addresses!=null && addresses.size()>0)
            return (addresses.get(0));
        else
            return null;
    }

    public String getSSOByUserId(String userId) {

        return  (String)getSqlMapClientTemplate().queryForObject("getSSOByUserId", userId);

    }

    @Override
    public List<Product> getWebApplicationProduct(Long numSeq) {
        
        return getSqlMapClientTemplate().queryForList("getWebApplicationProduct", numSeq);
    }

    public List<String> getAplOperatorsFromItoDB(String storeCode){
        return getSqlMapClientTemplate().queryForList("getAplOperatorsFromItoDB", storeCode);
    }




}