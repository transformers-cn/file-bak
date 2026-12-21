package jp.co.gesc.second.api.dao;

import java.util.List;

import jp.co.gesc.second.api.model.Address;
import jp.co.gesc.second.api.model.ApplicationDetail;
import jp.co.gesc.second.api.model.Product;

public interface APIApplicationGetDao {

    public ApplicationDetail getApplication(String ankWebMouNo);

    public String getCorporateCaseCode(String corporateCase);

    public Address getApplicantAddress(String ankZip,String ankJis);

    public String getSSOByUserId(String userId);

    public List<Product> getWebApplicationProduct(Long numSeq);
	
    public List<String> getAplOperatorsFromItoDB(String storeCode);
}
