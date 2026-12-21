package jp.co.gesc.second.api.dao;
import java.util.List;
import java.util.Map;

import jp.co.gesc.second.api.model.Contract;
import jp.co.gesc.second.api.model.ContractPaperLink;
import jp.co.gesc.second.api.model.ContractProduct;
import jp.co.gesc.second.api.model.SendToMst;
import jp.co.gesc.second.api.model.Un1m057;

public interface APIContractDao {

    public List<Contract> searchContracts(Map param);

    public Contract getContract(String contractCode);

    public List<ContractProduct> getContractDetails(String contractCode);

    public void insertContractLink(ContractPaperLink contractPaperLink);

    public String getSeqNum();

    public String getMailByUserId(String userId);

    public String getSSOMailByUserId(String userId);
    
    public List<String> getPcMailByStoreCd(String storeCode);
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
    public List<SendToMst> getMailListByStoreCd(String storeCode);
    
    public Un1m057 getDisplayFlgByStoreCd(String storeCode);
    // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
	// add by LD 2019.02.25  #23670 画像送信のjsonにappversionを追加 Start
    public String getAppVersion(String buildVesion);
	// add by LD 2019.02.25  #23670 画像送信のjsonにappversionを追加 End
    
}