import { HttpClient, HttpParams } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { PageResult } from "../model";

export interface BusinessMessages { code: string; message: string; }
export interface A02704ResponseInfo {
    nextPage: string;
    errorKbn: string;
    businessMessages: BusinessMessages[] | null;
    a027ResponseDto02List: A02702Response[] | null;
}

export interface A02702Response {
    ankZip: string;          // 郵便番号
    anktodofukencd: string;  // 都道府県コード
    anksikucyosncd: string;  // 市区町村コード
    ankazatuusyocd: string;  // 大字通称コード
    ankazacyomecd: string;   // 字丁目コード
    anktodofukennm: string;  // 都道府県名
    anksikucyosnnm: string;  // 市区町村名
    ankazatuusyonm: string;  // 大字通称名
    ankazacyomenm: string;   // 字丁目名
    anktodofukenkn: string;  // 都道府県カナ
    anksikucyosnkn: string;  // 市区町村カナ
    ankazatuusyokn: string;  // 大字通称カナ
    ankazacyomekn: string;   // 字丁目カナ
    applicantKanaNm: string; // 法人カナ名
    addRikaNm: string;       // 番地以降漢字
}

export interface A02704_CorporateInfoResponse {
    number: string;            // 法人番号
    name: string;              // 商号又は名称
    address: string;           // 所在地
    telephone: string;         // 電話番号
    industry: string;          // 業種
    tsrDunsNumber: string;     // TSRコード
    tdbTDBCode: string;        // TDBコード
    extTSROrCorporate: string; // 大字通称名
}

export interface A02704_CorporateInfoRequest {
    name: string;             // 商号又は名称
    address: string;          // 所在地
    telephone: string;        // 電話番号
    postCode: string;         // 郵便番号
    industry: string;         // 業種
    branch: boolean;          // 支店を含む
    closed: boolean;          // 閉鎖を含む
    sortOrder: string;        // レスポンスをソート
    isPositiveOrder: boolean; // 昇順でソート
    prefecture: string;       // 都道府県名　
}

export interface A02704_TsrNumberInfoResponse {
    filler: string;
    dunsNumber: string;
    businessName: string;
    tradestyleSecondaryName: string;
    registeredAddIndicator: string;
    streetAddress: string;
    streetAddress2: string;
    cityName: string;
    stateProvinceName: string;
    countryName: string;
    cityCode: string;
    countyCode: string;
    stateProvinceCode: string;
    stateProvinceAbbr: string;
    countryCode: string;
    postalCodeForStreetAdd: string;
    continentCode: string;
    mailingAddress: string;
    mailingCityName: string;
    mailingCountyName: string;
    mailingStateProName: string;
    mailingCountryName: string;
    mailingCityCode: string;
    mailingCountyCode: string;
    mailingStateProCode: string;
    mailingStateProAbbr: string;
    mailingCountryCode: string;
    postalCodeMailingAdd: string;
    mailingContinentCode: string;
    nationalIdeNumber: string;
    nationalIdeSystem: string;
    countryTelAccessCode: string;
    telephoneNumber: string;
    cableTelex: string;
    faxNumber: string;
    chiefExecutiveOffName: string;
    chiefExecutiveOffTitle: string;
    lineOfBusiness: string;
    uS1987Sic1: string;
    uS1987Sic2: string;
    uS1987Sic3: string;
    uS1987Sic4: string;
    uS1987Sic5: string;
    uS1987Sic6: string;
    primaryLocalActCode: string;
    activityIndicator: string;
    yearStarted: string;
    annualSalesLocal: string;
    annualSalesIndicator: string;
    annualSalesInUSDol: string;
    currencyCode: string;
    employeesHere: string;
    employeesHereIndicator: string;
    employeesTotal: string;
    employeesTotalIndicator: string;
    includePrinciplesI: string;
    importExportAgentI: string;
    legalStatus: string;
    controlIndicator: string;
    statusCode: string;
    isBranch: string;
    subsidiaryCode: string;
    filler2: string;
    previousDunsNumber: string;
    reportDate: string;
    filler3: string;
    parentDunsNumber: string;
    parentBusinessName: string;
    parentStreetAddress: string;
    parentCity: string;
    parentStateProvince: string;
    parentCountryName: string;
    parentCityCode: string;
    parentCountyCode: string;
    parentStateProAbbr: string;
    parentCountryCode: string;
    parentPostalCode: string;
    parentContinentCode: string;
    marketableFlag: string;
    dUDunsNumber: string;
    dUBusinessName: string;
    dUStreetAddress: string;
    dUCityName: string;
    dUStateProvinceName: string;
    dUCityCode: string;
    dUCountryCode: string;
    dUStateAbbreviation: string;
    dUPostalCode: string;
    gUIndicator: string;
    stopDistributionFlag: string;
    gUDunsNumber: string;
    gUName: string;
    gUStreetAddress: string;
    gUCityName: string;
    gUStateProvince: string;
    gUCountryName: string;
    gUCityCode: string;
    gUCountyCode: string;
    gUStateProvinceAbbr: string;
    gUCountryCode: string;
    gUPostalCode: string;
    gUContinentCode: string;
    numberOfFamilyMembers: string;
    diasCode: string;
    hierarchyCode: string;
    familyUpdateDate: string;
    userArea: string;
    businessNameJapanese: string;
    businessNameKana: string;
    prefectureJapanese: string;
    cityJapanese: string;
    streetAddress1Japanese: string;
    streetAddress2Japanese: string;
    ceoNameJapanese: string;
    branchName: string;
    corporateCase: string;
    corporateCaseBorA: string;
    odinalName: string;
    streetName: string;
    lineOfBusinessJP: string;
    url: string;
    juridicalPersonalityFlg: string;
    latitude: string;
    longitude: string;
    coordinateStatus: string;
    streetCode: string;
}

export interface A02704_CorporateDetailInfoResponse {
    name: string;
    corporateNumber: string;
    ordinalName: string;
    corporateCase: string;
    corporateCaseBorA: string;
    address: string;
    addressImageid: string;
    postCode: string;
    streetNumber: string;
    cityCode: string;
    fullCityCode: string;
    addressOutside: string;
    addressOutsideimageid: string;
    assignmentDate: string;
    changeCause: string;
    changeDate: string;
    tsrLineOfBusinessJP: string;
    cityName: string;
    closeCause: string;
    closeDate: string;
    correct: string;
    kind: string;
    nameImageid: string;
    prefectureCode: string;
    prefectureName: string;
    process: string;
    successorCorporateNumber: string;
    tdbCode: string;
    tsrPhoneNumber: string;
    updateDate: string;
    latitude: string;
    longitude: string;
    lastModifiedDate: string;
    TSRCode: string;
}

@Injectable({ providedIn: 'root' })
export class A02704ApiService {

    private readonly http = inject(HttpClient);
    private getCorporateInfoUrl: string = '/api/a02704/getExternalCorporate_A02704';
    private getTSRInfoUrl: string = '/api/a02704/getTSRInfoByNumber_A02704';
    private getCorporateDetailInfoUrl: string = '/api/a02704/getCorporateDetailByCorporateNumber_A02704';
    private getPrefecturalApiUrl: string = '/api/a02704/getKnjskk_A02704';
    private getMunicipalityApiUrl: string = '/api/a02704/selectKnjskk_A02704';
    private getKazatuusyoApiUrl: string = '/api/a02704/getKazatuusyo_A02704';
    private getKazacyomeApiUrl: string = '/api/a02704/getKazacyome_A02704';
    private getAddressApiUrl: string = '/api/a02704/getAddressCdByZipnoAndAddressNm';

    // 法人情報取得
    getCorporateInfoList(serachParams: any, page: number, size: number): Observable<PageResult<A02704_CorporateInfoResponse>> {
        let params = new HttpParams().set('page', page).set('size', size);
        Object.entries(serachParams).forEach(([k, v]) => params = params.set(k, String(v)));
        return this.http.get<PageResult<A02704_CorporateInfoResponse>>(this.getCorporateInfoUrl, { params });
    }

    // TSR詳細情報取得
    getTSRInfoList(dunsNo: string): Observable<A02704_TsrNumberInfoResponse> {
        let params = new HttpParams().set('dunsNo', dunsNo);
        return this.http.get<A02704_TsrNumberInfoResponse>(this.getTSRInfoUrl, { params });
    }

    // 国税庁法人番号詳細情報取得
    getCorporateDetailInfoList(corporateNumber: string): Observable<A02704_CorporateDetailInfoResponse> {
        let params = new HttpParams().set('corporateNumber', corporateNumber);
        return this.http.get<A02704_CorporateDetailInfoResponse>(this.getCorporateDetailInfoUrl, { params });
    }

    // 都道府県情報取得
    getPrefecturalList(sanyoAgent: string, canUseWebmousikomi: string, canUseTELMousikomi: string): Observable<A02704ResponseInfo> {
        let params = new HttpParams()
            .set('sanyoAgent', sanyoAgent)
            .set('canUseWebmousikomi', canUseWebmousikomi)
            .set('canUseTELMousikomi', canUseTELMousikomi);
        return this.http.get<A02704ResponseInfo>(this.getPrefecturalApiUrl, { params });
    }

    // 市区町村情報取得
    getMunicipalityList(sanyoAgent: string, canUseWebmousikomi: string, canUseTELMousikomi: string, knjtkkPm: string): Observable<A02704ResponseInfo> {
        let params = new HttpParams()
            .set('sanyoAgent', sanyoAgent)
            .set('canUseWebmousikomi', canUseWebmousikomi)
            .set('canUseTELMousikomi', canUseTELMousikomi)
            .set('knjtkkPm', knjtkkPm);
        return this.http.get<A02704ResponseInfo>(this.getMunicipalityApiUrl, { params });
    }

    // 大字通称情報取得
    getKazatuusyoList(sanyoAgent: string, canUseWebmousikomi: string, canUseTELMousikomi: string, knjtkkPm: string, knjskkPm: string): Observable<A02704ResponseInfo> {
        let params = new HttpParams()
            .set('sanyoAgent', sanyoAgent)
            .set('canUseWebmousikomi', canUseWebmousikomi)
            .set('canUseTELMousikomi', canUseTELMousikomi)
            .set('knjtkkPm', knjtkkPm)
            .set('knjskkPm', knjskkPm);
        return this.http.get<A02704ResponseInfo>(this.getKazatuusyoApiUrl, { params });
    }

    // 字丁目情報取得
    getKazacyomeList(sanyoAgent: string, canUseWebmousikomi: string, canUseTELMousikomi: string, knjtkkPm: string, knjskkPm: string, kazatuusyoPm: string): Observable<A02704ResponseInfo> {
        let params = new HttpParams()
            .set('sanyoAgent', sanyoAgent)
            .set('canUseWebmousikomi', canUseWebmousikomi)
            .set('canUseTELMousikomi', canUseTELMousikomi)
            .set('knjtkkPm', knjtkkPm)
            .set('knjskkPm', knjskkPm)
            .set('kazatuusyoPm', kazatuusyoPm);
        return this.http.get<A02704ResponseInfo>(this.getKazacyomeApiUrl, { params });
    }

    // 住所情報取得
    getAddressInfo(sanyoAgent: string, canUseWebmousikomi: string, canUseTELMousikomi: string, zipNo: string, addressNm: string, applicantKanaNm: string): Observable<A02704ResponseInfo> {
        let params = new HttpParams()
            .set('sanyoAgent', sanyoAgent)
            .set('canUseWebmousikomi', canUseWebmousikomi)
            .set('canUseTELMousikomi', canUseTELMousikomi)
            .set('zipNo', zipNo)
            .set('addressNm', addressNm)
            .set('applicantKanaNm', applicantKanaNm);
        return this.http.get<A02704ResponseInfo>(this.getAddressApiUrl, { params });
    }

}