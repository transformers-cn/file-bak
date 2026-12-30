package jp.co.smfl.second.dto;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

/**
 * 概要： TsrNumberResponseDto.java (TSR詳細DTO)
 * 作成者： wd807033
 * 作成日: 2026/12/01
 * 変更履歴： 
 *   2026/12/01 wd807033 新規作成
 * 
 */
@Data
public class TsrNumberResponseDto implements Serializable {
	
	private static final long serialVersionUID = 5997502572955719431L;
	@JsonProperty("filler")
	private String filler;
	@JsonProperty("dunsNumber")
	private String dunsNumber;
	@JsonProperty("businessName")
	private String businessName;
	@JsonProperty("tradestyleSecondaryName")
	private String tradestyleSecondaryName;
	@JsonProperty("registeredAddIndicator")
	private String registeredAddIndicator;
	@JsonProperty("streetAddress")
	private String streetAddress;
	@JsonProperty("streetAddress2")
	private String streetAddress2;
	@JsonProperty("cityName")
	private String cityName;
	@JsonProperty("stateProvinceName")
	private String stateProvinceName;
	@JsonProperty("countryName")
	private String countryName;
	@JsonProperty("cityCode")
	private String cityCode;
	@JsonProperty("countyCode")
	private String countyCode;
	@JsonProperty("stateProvinceCode")
	private String stateProvinceCode;
	@JsonProperty("stateProvinceAbbr")
	private String stateProvinceAbbr;
	@JsonProperty("countryCode")
	private String countryCode;
	@JsonProperty("postalCodeForStreetAdd")
	private String postalCodeForStreetAdd;
	@JsonProperty("continentCode")
	private String continentCode;
	@JsonProperty("mailingAddress")
	private String mailingAddress;
	@JsonProperty("mailingCityName")
	private String mailingCityName;
	@JsonProperty("mailingCountyName")
	private String mailingCountyName;
	@JsonProperty("mailingStateProName")
	private String mailingStateProName;
	@JsonProperty("mailingCountryName")
	private String mailingCountryName;
	@JsonProperty("mailingCityCode")
	private String mailingCityCode;
	@JsonProperty("mailingCountyCode")
	private String mailingCountyCode;
	@JsonProperty("mailingStateProCode")
	private String mailingStateProCode;
	@JsonProperty("mailingStateProAbbr")
	private String mailingStateProAbbr;
	@JsonProperty("mailingCountryCode")
	private String mailingCountryCode;
	@JsonProperty("postalCodeMailingAdd")
	private String postalCodeMailingAdd;
	@JsonProperty("mailingContinentCode")
	private String mailingContinentCode;
	@JsonProperty("nationalIdeNumber")
	private String nationalIdeNumber;
	@JsonProperty("nationalIdeSystem")
	private String nationalIdeSystem;
	@JsonProperty("countryTelAccessCode")
	private String countryTelAccessCode;
	@JsonProperty("telephoneNumber")
	private String telephoneNumber;
	@JsonProperty("cableTelex")
	private String cableTelex;
	@JsonProperty("faxNumber")
	private String faxNumber;
	@JsonProperty("chiefExecutiveOffName")
	private String chiefExecutiveOffName;
	@JsonProperty("chiefExecutiveOffTitle")
	private String chiefExecutiveOffTitle;
	@JsonProperty("lineOfBusiness")
	private String lineOfBusiness;
	@JsonProperty("uS1987Sic1")
	private String uS1987Sic1;
	@JsonProperty("uS1987Sic2")
	private String uS1987Sic2;
	@JsonProperty("uS1987Sic3")
	private String uS1987Sic3;
	@JsonProperty("uS1987Sic4")
	private String uS1987Sic4;
	@JsonProperty("uS1987Sic5")
	private String uS1987Sic5;
	@JsonProperty("uS1987Sic6")
	private String uS1987Sic6;
	@JsonProperty("primaryLocalActCode")
	private String primaryLocalActCode;
	@JsonProperty("activityIndicator")
	private String activityIndicator;
	@JsonProperty("yearStarted")
	private String yearStarted;
	@JsonProperty("annualSalesLocal")
	private String annualSalesLocal;
	@JsonProperty("annualSalesIndicator")
	private String annualSalesIndicator;
	@JsonProperty("annualSalesInUSDol")
	private String annualSalesInUSDol;
	@JsonProperty("currencyCode")
	private String currencyCode;
	@JsonProperty("employeesHere")
	private String employeesHere;
	@JsonProperty("employeesHereIndicator")
	private String employeesHereIndicator;
	@JsonProperty("employeesTotal")
	private String employeesTotal;
	@JsonProperty("employeesTotalIndicator")
	private String employeesTotalIndicator;
	@JsonProperty("includePrinciplesI")
	private String includePrinciplesI;
	@JsonProperty("importExportAgentI")
	private String importExportAgentI;
	@JsonProperty("legalStatus")
	private String legalStatus;
	@JsonProperty("controlIndicator")
	private String controlIndicator;
	@JsonProperty("statusCode")
	private String statusCode;
	@JsonProperty("isBranch")
	private String isBranch;
	@JsonProperty("subsidiaryCode")
	private String subsidiaryCode;
	@JsonProperty("filler2")
	private String filler2;
	@JsonProperty("previousDunsNumber")
	private String previousDunsNumber;
	@JsonProperty("reportDate")
	private String reportDate;
	@JsonProperty("filler3")
	private String filler3;
	@JsonProperty("parentDunsNumber")
	private String parentDunsNumber;
	@JsonProperty("parentBusinessName")
	private String parentBusinessName;
	@JsonProperty("parentStreetAddress")
	private String parentStreetAddress;
	@JsonProperty("parentCity")
	private String parentCity;
	@JsonProperty("parentStateProvince")
	private String parentStateProvince;
	@JsonProperty("parentCountryName")
	private String parentCountryName;
	@JsonProperty("parentCityCode")
	private String parentCityCode;
	@JsonProperty("parentCountyCode")
	private String parentCountyCode;
	@JsonProperty("parentStateProAbbr")
	private String parentStateProAbbr;
	@JsonProperty("parentCountryCode")
	private String parentCountryCode;
	@JsonProperty("parentPostalCode")
	private String parentPostalCode;
	@JsonProperty("parentContinentCode")
	private String parentContinentCode;
	@JsonProperty("marketableFlag")
	private String marketableFlag;
	@JsonProperty("dUDunsNumber")
	private String dUDunsNumber;
	@JsonProperty("dUBusinessName")
	private String dUBusinessName;
	@JsonProperty("dUStreetAddress")
	private String dUStreetAddress;
	@JsonProperty("dUCityName")
	private String dUCityName;
	@JsonProperty("dUStateProvinceName")
	private String dUStateProvinceName;
	@JsonProperty("dUCityCode")
	private String dUCityCode;
	@JsonProperty("dUCountryCode")
	private String dUCountryCode;
	@JsonProperty("dUStateAbbreviation")
	private String dUStateAbbreviation;
	@JsonProperty("dUPostalCode")
	private String dUPostalCode;
	@JsonProperty("gUIndicator")
	private String gUIndicator;
	@JsonProperty("stopDistributionFlag")
	private String stopDistributionFlag;
	@JsonProperty("gUDunsNumber")
	private String gUDunsNumber;
	@JsonProperty("gUName")
	private String gUName;
	@JsonProperty("gUStreetAddress")
	private String gUStreetAddress;
	@JsonProperty("gUCityName")
	private String gUCityName;
	@JsonProperty("gUStateProvince")
	private String gUStateProvince;
	@JsonProperty("gUCountryName")
	private String gUCountryName;
	@JsonProperty("gUCityCode")
	private String gUCityCode;
	@JsonProperty("gUCountyCode")
	private String gUCountyCode;
	@JsonProperty("gUStateProvinceAbbr")
	private String gUStateProvinceAbbr;
	@JsonProperty("gUCountryCode")
	private String gUCountryCode;
	@JsonProperty("gUPostalCode")
	private String gUPostalCode;
	@JsonProperty("gUContinentCode")
	private String gUContinentCode;
	@JsonProperty("numberOfFamilyMembers")
	private String numberOfFamilyMembers;
	@JsonProperty("diasCode")
	private String diasCode;
	@JsonProperty("hierarchyCode")
	private String hierarchyCode;
	@JsonProperty("familyUpdateDate")
	private String familyUpdateDate;
	@JsonProperty("userArea")
	private String userArea;
	@JsonProperty("businessNameJapanese")
	private String businessNameJapanese;
	@JsonProperty("businessNameKana")
	private String businessNameKana;
	@JsonProperty("prefectureJapanese")
	private String prefectureJapanese;
	@JsonProperty("cityJapanese")
	private String cityJapanese;
	@JsonProperty("streetAddress1Japanese")
	private String streetAddress1Japanese;
	@JsonProperty("streetAddress2Japanese")
	private String streetAddress2Japanese;
	@JsonProperty("ceoNameJapanese")
	private String ceoNameJapanese;
	@JsonProperty("branchName")
	private String branchName;
	@JsonProperty("corporateCase")
	private String corporateCase;
	@JsonProperty("corporateCaseBorA")
	private String corporateCaseBorA;
	@JsonProperty("odinalName")
	private String odinalName;
	@JsonProperty("streetName")
	private String streetName;
	@JsonProperty("lineOfBusinessJP")
	private String lineOfBusinessJP;
	@JsonProperty("url")
	private String url;
	@JsonProperty("juridicalPersonalityFlg")
	private String juridicalPersonalityFlg;
	@JsonProperty("latitude")
	private String latitude;
	@JsonProperty("longitude")
	private String longitude;
	@JsonProperty("coordinateStatus")
	private String coordinateStatus;
	@JsonProperty("streetCode")
	private String streetCode;
	@JsonProperty("lastModifiedDate")
	private String lastModifiedDate;
	@JsonProperty("branchList")
	private List<?> branchList;
}
