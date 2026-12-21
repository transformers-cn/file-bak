package jp.co.smfl.second.dto;

import java.io.Serializable;

import lombok.Data;

/**
 * 概要： CorporateInfoResponseDto.java (法人検索結果DTO)
 * 作成者： wd807033
 * 作成日: 2026/12/01
 * 変更履歴： 
 *   2026/12/01 wd807033 新規作成
 * 
 */
@Data
public class CorporateInfoResponseDto implements Serializable {
	
	private static final long serialVersionUID = 5997502572955719431L;
	
	private String number;
	private String name;
	private String address;
	private String lastFetchedDate;
	private String hasTDB;
	private String isExpired;
	private String closeDate;
	private String telephone;
	private String postCode;
	private String industryDivision;
	private String industryParentCode;
	private String industryCode;
	private String industry;
	private String tsrStatusCode;
	private String tsrIsBranch;
	private String hasClosed;
	private String tsrDunsNumber;
	private String tdbTDBCode;
	private String tsrBranchName;
	private String branch;
	private String cpnAddress;
	private String tdbOriginAddress;
	private String tsrAddress;
	private String cpnName;
	private String tdbName;
	private String tsrName;
	private String tdbTelephone;
	private String tsrTelephone;
	private String associateCorporate;
	private String associateTDB;
	private String associateTSR;
	private String hasCpnClosed;
	private String hasTDBClosed;
	private String hasTSRClosed;
	private String hasScrumClosed;
	private String extTSROrCorporate;
	private String intTSROrCorporateOrTDB;
	private String latitude;
	private String longitude;
	private String tdbSettlingMonth;
	private String faxNum;
	private String smflId;
	private String tdbOrdinalName;
	private String tdbCompanyType;
	private String tdbPresidentName;
	private String tdbPresidentNameKana;
	private String tdbIndustryType;
	private String scrumCode;
	private String scrumName;
	private String scrumTelephone;
	private String scrumAddress;

}
