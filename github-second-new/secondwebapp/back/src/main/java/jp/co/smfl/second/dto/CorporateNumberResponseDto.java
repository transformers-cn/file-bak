package jp.co.smfl.second.dto;

import java.io.Serializable;

import lombok.Data;

/**
 * 概要： CorporateNumberResponseDto.java (国税庁法人番号詳細情報DTO)
 * 作成者： wd807033
 * 作成日: 2026/12/01
 * 変更履歴： 
 *   2026/12/01 wd807033 新規作成
 * 
 */
@Data
public class CorporateNumberResponseDto implements Serializable {
	
	private static final long serialVersionUID = 5997502572955719431L;
	private String name;
	private String corporateNumber;
	private String ordinalName;
	private String corporateCase;
	private String corporateCaseBorA;
	private String address;
	private String addressImageid;
	private String postCode;
	private String streetNumber;
	private String cityCode;
	private String fullCityCode;
	private String addressOutside;
	private String addressOutsideimageid;
	private String assignmentDate;
	private String changeCause;
	private String changeDate;
	private String tsrLineOfBusinessJP;
	private String cityName;
	private String closeCause;
	private String closeDate;
	private String correct;
	private String kind;
	private String nameImageid;
	private String prefectureCode;
	private String prefectureName;
	private String process;
	private String successorCorporateNumber;
	private String tdbCode;
	private String tsrPhoneNumber;
	private String updateDate;
	private String latitude;
	private String longitude;
	private String lastModifiedDate;
	private String TSRCode;

}
