import { ChangeDetectorRef, Component, inject, OnInit, signal } from "@angular/core";
import { FormsModule } from "@angular/forms";
import { CommonModule } from "@angular/common";
import { firstValueFrom } from "rxjs";
import { Router } from '@angular/router';
import { Title } from '@angular/platform-browser';
import { IncludeSearchHeader } from "../include-search-header/include-search-header";
import { IncludeSearchFooter } from "../include-search-footer/include-search-footer";
import { SearchCommonForm } from "../../model";
import { getErrorMessage } from "../../constants/error.message";
import { IncludeHeaderNew3 } from "../include-header-new3/include-header-new3";
import { A02704ApiService, A02702Response, A02704_CorporateInfoResponse, A02704_CorporateInfoRequest, A02704_TsrNumberInfoResponse, A02704_CorporateDetailInfoResponse } from "../../service/a02704-api-service";
import { PopupService } from "../../service/popup.service";
import { UtilityService } from "../../common/utility-service";
import { A02704Store } from "./a027_04.store";
import { GlobalStore } from '../../store/global.store';

// 法人名
interface HojinName {
    value: string;
}

// 郵便番号入力欄1
interface ZipNum01 {
    value: string;
    tabindex: string;
    disabled?: boolean;
}

// 郵便番号入力欄2
interface ZipNum02 {
    value: string;
    tabindex: string;
    disabled?: boolean;
}

// 都道府県
interface Prefectural {
    code: string;
    value: string;
    disabled?: boolean;
}

// 市区町村
interface Municipality {
    parentCd: string;
    code: string;
    value: string;
    disabled?: boolean;
}

// 大字通称
interface Kazatuusyo {
    parentCd: string;
    code: string;
    value: string;
    disabled?: boolean;
}

// 字丁目
interface Kazacyome {
    parentCd: string;
    code: string;
    value: string;
    disabled?: boolean;
}

// 番地以降
interface BuildingName {
    value: string;
    tabindex: string;
    disabled?: boolean;
}

// 電話番号
interface ContractorTel {
    contractorTelVal01: string;
    contractorTelVal02: string;
    contractorTelVal03: string;
}

// 業種
interface Industry {
    value: string;
}

interface PageEvent {
    num: number;
    btnNm: string;
}

@Component({
    imports: [IncludeHeaderNew3,
        IncludeSearchHeader,
        IncludeSearchFooter,
        FormsModule,
        CommonModule
    ],
    providers: [A02704Store],
    selector: 'app-a027_04',
    styleUrl: './a027_04.scss',
    templateUrl: './a027_04.html',
})
export class A027_04 implements OnInit {
    constructor(private popup: PopupService, private cdr: ChangeDetectorRef, private readonly router: Router) { }

    private readonly title = inject(Title);
    readonly a02704Service = inject(A02704ApiService);
    readonly utilityService = inject(UtilityService);
    readonly store = inject(A02704Store);
    readonly globalStore = inject(GlobalStore);

    HOUJIN_BANGOU_URL: string = "https://www.houjin-bangou.nta.go.jp/";

    searchParam: A02704_CorporateInfoRequest = {
        name: '',
        address: '',
        telephone: '',
        postCode: '',
        industry: '',
        branch: false,
        closed: false,
        sortOrder: '',
        isPositiveOrder: false,
        prefecture: ''
    }

    chooseData: any = {
        number: '',             // 法人番号
        tsrDunsNumber: '',      // TSRコード
        tdbTDBCode: '',         // TDBコード
        name: '',               // 商号又は名称
        address: '',            // 所在地
        telephone: '',          // 電話番号
        industry: '',           // 業種
        extTSROrCorporate: '',  // 大字通称名
    }

    returnData: any = {
        /**************確定&該当なし**************/
        //ボタン区分
        buttonKbn: '',
        //TSRコード
        dunsNo: '',
        //法人番号
        corporateNumber: '',
        //電話番号
        phone_no: '',
        //法人カナ名
        applicantKana_nm: '',
        //法人漢字名、法人格無しの商号
        applicantKanji_nm: '',
        //法人格（区分）
        corporatedesignation_cls: '',
        //法人格前後表記（区分）
        corporatedesignationba_cls: '',
        //郵便番号
        postal_cd: '',
        //住所以下名漢字＝番地以降名漢字
        addressKanjiDetail_nm: '',
        //住所以下名カナ＝番地以降名カナ、取得不可
        addressKanaDetail_nm: '',
        //住所漢字（都道府県＋市区町村＋大字通称＋字丁目）
        municipality_kanji_nm: '',
        //住所カナ（都道府県＋市区町村＋大字通称＋字丁目）
        municipality_kana_nm: '',
        //TDBコード
        tdbCd: '',
        //取引先コード
        partners_cd: '',
        //ITO取引先コード
        applicant_no: '',
        //取引先部署コード
        departmentCode: '',
        //都道府県コード
        ktodofukencd: '',
        //市区町村コード
        ksikucyosncd: '',
        //字通称コード
        kazatuusyocd: '',
        //字丁目コード
        kazacyomecd: '',
        // 法人検索フラグ
        hojinKensakuFlg: '1',
        // opera取得した住所（企業入力画面表示用）
        operaJyusyoKanji: ''
        /**************確定&該当なし**************/
    }

    loading: boolean = false;

    // 法人名
    inputedHojinName: HojinName = { value: '' };

    // 郵便番号入力欄1
    inputedZipNum01: ZipNum01 = { value: '', tabindex: '0', disabled: false };

    // 郵便番号入力欄2
    inputedZipNum02: ZipNum02 = { value: '', tabindex: '0', disabled: false };

    // 都道府県
    selectedPrefectural: Prefectural = { code: '', value: '', disabled: false };
    prefecturalList: Prefectural[] = [{ code: '00', value: 'すべて' }];

    // 市区町村
    selectedMunicipality: Municipality = { parentCd: '', code: '', value: '', disabled: true };
    municipalityList: Municipality[] = [];

    // 大字通称
    selectedTuusyo: Kazatuusyo = { parentCd: '', code: '', value: '', disabled: true };
    kazatuusyoList: Kazatuusyo[] = [];

    // 字丁目
    selectedCyome: Kazacyome = { parentCd: '', code: '', value: '', disabled: true };
    kazacyomeList: Kazacyome[] = [];

    // 番地以降
    inputedBuildingName: BuildingName = { value: '', tabindex: '-1', disabled: true };

    // 電話番号
    contractorTel: ContractorTel = { contractorTelVal01: '', contractorTelVal02: '', contractorTelVal03: '' };

    // 業種
    selectedIndustry: Industry = { value: '' };

    // 法人情報リスト
    corporateInfoList: A02704_CorporateInfoResponse[] = [];
    displaycorporateInfoList = signal<A02704_CorporateInfoResponse[]>([]);

    // 住所情報
    addressInfo: A02702Response[] = [];

    // TSR詳細情報リスト
    tsrInfo: A02704_TsrNumberInfoResponse | null = null;
    // 国税庁法人番号詳細情報リスト
    corporateDetailInfo: A02704_CorporateDetailInfoResponse | null = null;

    pageSize = signal(10);
    totalCount: number = 0;
    maxRows: number = 10;
    oldMaxRows: number = 10;
    currentPage: number = 1;
    pageInfo: PageEvent = { num: 0, btnNm: '' };
    minPageNum: number = 0;
    maxPageNum: number = 0;
    pagesCount: number = 0;
    maxPageCount: number = 0;
    btnCount: number = 0;
    selected: boolean = false;

    topErrorMessage: string = '';

    errorMessages: any = {
        zipNumVal01: '',
        zipNumVal02: '',
        contractorTelVal01: '',
        contractorTelVal02: '',
        contractorTelVal03: '',
        contractorTelVal: '',
        hojinNameAndContractorTel: ''
    };

    pageChange: SearchCommonForm = {
        pageCountNum: 0, // 検索ページ
        minPageNum: 0,   // 検索ページ(MIN)
        maxPageNum: 0,   // 検索ページ(MAX)
        maxPageCount: 0, // ページ(MAX)
        pagesCount: 0    // 総ページ数
    }

    /**************確定&該当なし**************/
    //ボタン区分
    buttonKbn = '';
    //TSRコード
    dunsNo = '';
    //法人番号
    corporateNumber = '';
    //電話番号
    phone_no = '';
    //法人カナ名
    applicantKana_nm = '';
    //法人漢字名、法人格無しの商号
    applicantKanji_nm = '';
    //法人格（区分）
    corporatedesignation_cls = '';
    //法人格前後表記（区分）
    corporatedesignationba_cls = '';
    //郵便番号
    postal_cd = '';
    //住所以下名漢字＝番地以降名漢字
    addressKanjiDetail_nm = '';
    //住所以下名カナ＝番地以降名カナ、取得不可
    addressKanaDetail_nm = '';
    //住所漢字（都道府県＋市区町村＋大字通称＋字丁目）
    municipality_kanji_nm = '';
    //住所カナ（都道府県＋市区町村＋大字通称＋字丁目）
    municipality_kana_nm = '';
    //TDBコード
    tdbCd = '';
    //取引先コード
    partners_cd = '';
    //ITO取引先コード
    applicant_no = '';
    //取引先部署コード
    departmentCode = '';
    //都道府県コード
    ktodofukencd = '';
    //市区町村コード
    ksikucyosncd = '';
    //字通称コード
    kazatuusyocd = '';
    //字丁目コード
    kazacyomecd = '';
    // 法人検索フラグ
    hojinKensakuFlg = '1';
    // opera取得した住所（企業入力画面表示用）
    operaJyusyoKanji = '';
    /**************確定&該当なし**************/

    /********HTTPリクエスト．パラメータ********/
    // 法人名
    search_hojinName = '';
    // 電話番号1
    search_denwa1 = '';
    // 電話番号2
    search_denwa2 = '';
    // 電話番号3
    search_denwa3 = '';
    // 都道府県
    search_knjtkk1 = '';
    /********HTTPリクエスト．パラメータ********/

    ngOnInit(): void {
        this.title.setTitle('法人検索 | 三井住友ファイナンス＆リース SECOND PLUS');
        this.loading = true;
        this.inputedHojinName.value = this.popup.getInputData()["search_hojinName"];
        this.contractorTel.contractorTelVal01 = this.popup.getInputData()["search_denwa1"];
        this.contractorTel.contractorTelVal02 = this.popup.getInputData()["search_denwa2"];
        this.contractorTel.contractorTelVal03 = this.popup.getInputData()["search_denwa3"];
        // 権限をチェック用
        this.store.setInitStoreLoginData(this.popup.getInputData()["sanyoAgent"], this.popup.getInputData()["canUseWebmousikomi"], this.popup.getInputData()["canUseTELMousikomi"]);
        if ('' == this.popup.getInputData()["search_knjtkk1"] || null == this.popup.getInputData()["search_knjtkk1"]) {
            this.selectedPrefectural.code = '00';
        } else {
            this.selectedPrefectural.code = this.popup.getInputData()["search_knjtkk1"];
        }
        this.init();
    }

    // 初期化
    async init(): Promise<void> {
        this.loading = true;
        try {
            // 商号又は名称
            let name = this.inputedHojinName.value;
            // 都道府県
            let todofukencd = this.selectedPrefectural.value.trim();
            if (todofukencd == 'すべて') {
                todofukencd = '';
            }
            // 市区町村
            let sikucyosncd = this.selectedMunicipality.value.trim();
            if (sikucyosncd == 'すべて') {
                sikucyosncd = '';
            }
            // 大字通称
            let kazatuusyocd = this.selectedTuusyo.value.trim();
            if (kazatuusyocd == 'すべて') {
                kazatuusyocd = '';
            }
            // 字丁目
            let azacyomecd = this.selectedCyome.value.trim();
            if (azacyomecd == 'すべて') {
                azacyomecd = '';
            }
            // 所在地
            let address = todofukencd.trim() + sikucyosncd.trim() + kazatuusyocd.trim() + azacyomecd.trim();
            // 電話番号
            let telephone = '' + this.contractorTel.contractorTelVal01 + this.contractorTel.contractorTelVal02 + this.contractorTel.contractorTelVal03;
            // 郵便番号
            let postCode = '' + this.inputedZipNum01.value + this.inputedZipNum02.value;
            // 業種
            let industry = this.selectedIndustry.value;

            this.searchParam = {
                name: name,
                address: address,
                telephone: telephone,
                postCode: postCode,
                industry: industry,
                branch: false,
                closed: false,
                sortOrder: 'postCode',
                isPositiveOrder: true,
                prefecture: address
            }

            this.currentPage = 1;
            if (!this.utilityService.checkEmpty(name) || !this.utilityService.checkEmpty(postCode) || !this.utilityService.checkEmpty(address) || !this.utilityService.checkEmpty(telephone) || !this.utilityService.checkEmpty(industry)) {
                // 法人情報リスト取得
                await this.getCorporateInfo(this.searchParam, 1);
                // 都道府県リスト取得
                await this.getPrefecturalList();
            }
        } catch (error) {
            console.log(error);
        } finally {
            this.loading = false;
            this.cdr.markForCheck();
        }
        this.pagesCount = Math.max(1, Math.ceil(this.totalCount / this.maxRows));
        this.btnCount = this.pagesCount < 5 ? this.pagesCount : 5;
        this.initPageData();
    }

    // 検索ボタン押下
    async search(): Promise<void> {
        if (!this.validate()) {
            this.topErrorMessage = '';
            return;
        }
        if (this.selected) {
            this.chooseData = {
                number: '',
                tsrDunsNumber: '',
                tdbTDBCode: '',
                name: '',
                address: '',
                telephone: '',
                industry: '',
                extTSROrCorporate: '',
            };
            this.selected = false;
        }
        try {
            // 商号又は名称
            let name = this.inputedHojinName.value;
            // 都道府県
            let todofukencd = this.selectedPrefectural.value.trim();
            if (todofukencd == 'すべて') {
                todofukencd = '';
            }
            // 市区町村
            let sikucyosncd = this.selectedMunicipality.value.trim();
            if (sikucyosncd == 'すべて') {
                sikucyosncd = '';
            }
            // 大字通称
            let kazatuusyocd = this.selectedTuusyo.value.trim();
            if (kazatuusyocd == 'すべて') {
                kazatuusyocd = '';
            }
            // 字丁目
            let azacyomecd = this.selectedCyome.value.trim();
            if (azacyomecd == 'すべて') {
                azacyomecd = '';
            }
            // 番地以降
            let buildingName = this.inputedBuildingName.value;
            // 所在地
            let address = todofukencd.trim() + sikucyosncd.trim() + kazatuusyocd.trim() + azacyomecd.trim() + buildingName.trim();
            // 電話番号
            let telephone = '' + this.contractorTel.contractorTelVal01 + this.contractorTel.contractorTelVal02 + this.contractorTel.contractorTelVal03;
            // 郵便番号
            let postCode = '' + this.inputedZipNum01.value + this.inputedZipNum02.value;
            // 業種
            let industry = this.selectedIndustry.value;

            this.searchParam = {
                name: name,
                address: address,
                telephone: telephone,
                postCode: postCode,
                industry: industry,
                branch: false,
                closed: false,
                sortOrder: 'postCode',
                isPositiveOrder: true,
                prefecture: todofukencd
            }
            this.loading = true;
            this.currentPage = 1;
            // 法人情報リスト取得
            await this.getCorporateInfo(this.searchParam, 1);
            // 都道府県リスト取得
            await this.getPrefecturalList();
        } catch (error) {
            console.log(error);
        } finally {
            this.loading = false;
            this.cdr.markForCheck();
        }
        this.loading = false;
        this.pagesCount = Math.max(1, Math.ceil(this.totalCount / this.maxRows));
        this.btnCount = this.pagesCount < 5 ? this.pagesCount : 5;
        this.initPageData();
    }

    // 閉じるボタン押下
    close() {
        this.popup.sendResult(null);
    }

    // 確定ボタン押下
    async chooseSubmit(): Promise<void> {
        this.cleanErrorCss();
        if (!this.selected) {
            this.topErrorMessage = getErrorMessage('ERR624');
            return;
        }
        this.loading = true;
        this.buttonKbn = 'chooseSubmit';
        //TSRコード
        this.dunsNo = this.chooseData.tsrDunsNumber.trim();
        //法人番号
        this.corporateNumber = this.chooseData.number.trim();
        //TDBコード  hidden
        this.tdbCd = this.chooseData.tdbTDBCode.trim();
        //ヒットしたデータソース hidden(TSR/Corporate)
        let extTSROrCorporate = this.utilityService.nullToBlank(this.chooseData.extTSROrCorporate.trim());
        if ('TSR' == extTSROrCorporate) {
            // TSR詳細情報取得
            this.tsrInfo = await firstValueFrom(this.a02704Service.getTSRInfoList(
                this.dunsNo
            ));
            //TSRコード
            this.dunsNo = this.tsrInfo.dunsNumber;
            //電話番号
            this.phone_no = this.tsrInfo.telephoneNumber;
            //法人カナ名
            this.applicantKana_nm = this.tsrInfo.businessNameKana;
            //法人漢字名、法人格無しの商号
            this.applicantKanji_nm = this.tsrInfo.odinalName;
            //法人格（区分）
            this.corporatedesignation_cls = this.tsrInfo.corporateCase.trim();
            //法人格前後表記（区分）
            this.corporatedesignationba_cls = this.tsrInfo.corporateCaseBorA.trim();
            if (this.corporatedesignationba_cls == 'A') {
                this.corporatedesignationba_cls = '2';//後表記
            } else if ('B' == this.corporatedesignationba_cls) {
                this.corporatedesignationba_cls = '1';//前表記
            } else if (this.utilityService.checkEmpty(this.corporatedesignationba_cls)) {
                this.corporatedesignationba_cls = '';
            }
            //郵便番号
            this.postal_cd = this.tsrInfo.postalCodeForStreetAdd;
            //都道府県 + 市区郡名 + 町名１ + 町名２
            let allAddress = this.utilityService.nullToBlank(this.tsrInfo.prefectureJapanese) + this.utilityService.nullToBlank(this.tsrInfo.cityJapanese)
                + this.utilityService.nullToBlank(this.tsrInfo.streetAddress1Japanese) + this.utilityService.nullToBlank(this.tsrInfo.streetAddress2Japanese);
            //住所以下名漢字
            // opera取得した住所（企業入力画面表示用）
            this.operaJyusyoKanji = allAddress;

            try {
                // 住所情報取得
                const resultObj = await firstValueFrom(this.a02704Service.getAddressInfo(
                    this.store.sanyoAgent() ?? '',
                    this.store.canUseWebmousikomi() ?? '',
                    this.store.canUseTELMousikomi() ?? '',
                    this.postal_cd.replace('-', ''),
                    encodeURI(encodeURI(this.operaJyusyoKanji)),
                    encodeURI(encodeURI(this.applicantKana_nm))
                ));

                const a02704NextPage = resultObj.nextPage;
                if (a02704NextPage == 'success') {
                    this.addressInfo = resultObj.a027ResponseDto02List ?? [];
                    // 住所情報設定
                    this.setAddressInfo(this.addressInfo);
                    //A027法人情報入力画面に戻る。
                    this.returnHojin();
                } else if (a02704NextPage == 'GlobalError') {
                    this.router.navigate(['GlobalError'], { queryParams: { errorCode: resultObj.errorKbn } });
                } else if (a02704NextPage == 'dbUnable') {
                    this.router.navigate(['dbUnable']);
                }

            } catch (error) {
                console.log(error);
            } finally {
                this.loading = false;
                this.cdr.markForCheck();
            }

        } else {
            // 国税庁法人番号詳細情報取得
            this.corporateDetailInfo = await firstValueFrom(this.a02704Service.getCorporateDetailInfoList(
                this.corporateNumber
            ));
            this.dunsNo = '';
            //法人漢字名、法人格無しの商号
            this.applicantKanji_nm = this.corporateDetailInfo.ordinalName;
            //法人格（区分）
            this.corporatedesignation_cls = this.corporateDetailInfo.corporateCase.trim();
            //法人格前後表記（区分）
            this.corporatedesignationba_cls = this.corporateDetailInfo.corporateCaseBorA.trim();
            if (this.corporatedesignationba_cls == 'A') {
                this.corporatedesignationba_cls = '2';//後表記
            } else if ('B' == this.corporatedesignationba_cls) {
                this.corporatedesignationba_cls = '1';//前表記
            } else if (this.utilityService.checkEmpty(this.corporatedesignationba_cls)) {
                this.corporatedesignationba_cls = '';
            }
            //郵便番号
            this.postal_cd = this.corporateDetailInfo.postCode;
            //住所以下名漢字
            // opera取得した住所（企業入力画面表示用）
            this.operaJyusyoKanji = this.corporateDetailInfo.address;

            try {
                // 住所情報取得
                const resultObj = await firstValueFrom(this.a02704Service.getAddressInfo(
                    this.store.sanyoAgent() ?? '',
                    this.store.canUseWebmousikomi() ?? '',
                    this.store.canUseTELMousikomi() ?? '',
                    this.postal_cd.replace('-', ''),
                    encodeURI(encodeURI(this.operaJyusyoKanji)),
                    encodeURI(encodeURI(''))
                ));

                const a02704NextPage = resultObj.nextPage;
                if (a02704NextPage == 'success') {
                    this.addressInfo = resultObj.a027ResponseDto02List ?? [];
                    // 住所情報設定
                    this.setAddressInfo(this.addressInfo);
                    //A027法人情報入力画面に戻る。
                    this.returnHojin();
                } else if (a02704NextPage == 'GlobalError') {
                    this.router.navigate(['GlobalError'], { queryParams: { errorCode: resultObj.errorKbn } });
                } else if (a02704NextPage == 'dbUnable') {
                    this.router.navigate(['dbUnable']);
                }

            } catch (error) {
                console.log(error);
            } finally {
                this.loading = false;
                this.cdr.markForCheck();
            }

        }
        this.popup.sendResult(this.returnData);
    }

    // 該当なしボタン押下
    gaitouNaci() {
        this.buttonKbn = 'gaitouNaciButton';
        this.partners_cd = '';
        this.corporatedesignationba_cls = '';
        this.corporatedesignation_cls = '';
        this.applicantKanji_nm = '';
        this.applicantKana_nm = '';
        this.phone_no = '';
        this.postal_cd = '';
        this.municipality_kanji_nm = '';
        this.addressKanjiDetail_nm = '';
        this.municipality_kana_nm = '';
        this.addressKanaDetail_nm = '';
        this.applicant_no = '';
        this.tdbCd = '';
        this.corporateNumber = '';
        this.dunsNo = '';

        // A027法人情報入力画面に戻る。
        this.returnHojin();
    }

    // 法人情報取得
    async getCorporateInfo(searchParam: A02704_CorporateInfoRequest, page: number) {
        try {
            const response = await firstValueFrom(this.a02704Service.getCorporateInfoList(
                searchParam, page, this.pageSize()
            ));
            this.corporateInfoList = response.list;
            this.totalCount = response.total;
            this.topErrorMessage = this.totalCount != 0 ? '' : getErrorMessage('ERR618');
            this.currentPage = response.page;
            this.pagesCount = response.totalPages;
            this.setDisplayCorporateInfoData();
        } catch (error: any) {
            alert('法人検索システムに異常が発生しました。\nお手数ですが全項目を入力して申込を進めてください。');
        }
    }

    // 法人情報表示設定
    setDisplayCorporateInfoData() {
        this.displaycorporateInfoList.set([]);
        if (this.totalCount == 0) return;
        this.displaycorporateInfoList.set(this.corporateInfoList);
    }

    // 都道府県リスト取得
    async getPrefecturalList() {
        const resultObj = await firstValueFrom(this.a02704Service.getPrefecturalList(
            this.store.sanyoAgent() ?? '',
            this.store.canUseWebmousikomi() ?? '',
            this.store.canUseTELMousikomi() ?? ''
        ));
        const a02704NextPage = resultObj.nextPage;
        if (a02704NextPage == 'success') {
            this.prefecturalList = [{ code: '00', value: 'すべて' }];
            const a027ResponseDto02List = resultObj.a027ResponseDto02List;
            if (a027ResponseDto02List) {
                a027ResponseDto02List.forEach((item) => {
                    this.prefecturalList.push({ code: item.anktodofukencd, value: item.anktodofukennm });
                });
            }
            for (const prefectural of this.prefecturalList) {
                if (prefectural.code == this.selectedPrefectural.code) {
                    this.selectedPrefectural = prefectural
                }
            }
            if (this.selectedPrefectural.code != null && this.selectedPrefectural.code != "" && this.selectedPrefectural.code != '00') {

                // 郵便番号入力欄1
                this.inputedZipNum01 = { value: this.inputedZipNum01.value, tabindex: '-1', disabled: true };
                // 郵便番号入力欄2
                this.inputedZipNum02 = { value: this.inputedZipNum02.value, tabindex: '-1', disabled: true };
                // 市区町村
                this.selectedMunicipality = { parentCd: this.selectedMunicipality.parentCd, code: this.selectedMunicipality.code, value: this.selectedMunicipality.value, disabled: false };
                this.municipalityList = [];

                try {
                    // 市区町村リスト取得
                    await this.getMunicipalityList();
                } catch (error) {
                    console.log(error);
                } finally {
                    this.loading = false;
                    this.cdr.markForCheck();
                }
            }
            else {
                // 郵便番号入力欄1
                this.inputedZipNum01 = { value: this.inputedZipNum01.value, tabindex: '0', disabled: false };
                // 郵便番号入力欄2
                this.inputedZipNum02 = { value: this.inputedZipNum02.value, tabindex: '0', disabled: false };
                // 市区町村
                this.selectedMunicipality = { parentCd: '', code: '', value: '', disabled: true };
                this.municipalityList = [];
                // 大字通称
                this.selectedTuusyo = { parentCd: '', code: '', value: '', disabled: true };
                this.kazatuusyoList = [];
                // 字丁目
                this.selectedCyome = { parentCd: '', code: '', value: '', disabled: true };
                this.kazacyomeList = [];
                // 番地以降
                this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };
            }
        } else if (a02704NextPage == 'GlobalError') {
            this.router.navigate(['GlobalError'], { queryParams: { errorCode: resultObj.errorKbn } });
        } else if (a02704NextPage == 'dbUnable') {
            this.router.navigate(['dbUnable']);
        }

    }

    // 市区町村リスト取得
    async getMunicipalityList() {
        const resultObj = await firstValueFrom(this.a02704Service.getMunicipalityList(
            this.store.sanyoAgent() ?? '',
            this.store.canUseWebmousikomi() ?? '',
            this.store.canUseTELMousikomi() ?? '',
            this.toString(this.selectedPrefectural.code)
        ));
        const a02704NextPage = resultObj.nextPage;
        if (a02704NextPage == 'success') {
            this.municipalityList = [];
            const a027ResponseDto02List = resultObj.a027ResponseDto02List;
            if (a027ResponseDto02List) {
                a027ResponseDto02List.forEach((item) => {
                    this.municipalityList.push({ parentCd: this.selectedPrefectural.code, code: item.anksikucyosncd, value: item.anksikucyosnnm });
                });
            }

            if (this.selectedMunicipality.code == '000' || this.selectedMunicipality.code == null || this.selectedMunicipality.code == '') {
                this.municipalityList[0].disabled = this.municipalityList.length === 0;
                this.selectedMunicipality = this.municipalityList[0];
            } else {
                for (const municipality of this.municipalityList) {
                    if (municipality.code == this.selectedMunicipality.code) {
                        this.selectedMunicipality = municipality
                    }
                }
            }

        } else if (a02704NextPage == 'GlobalError') {
            this.router.navigate(['GlobalError'], { queryParams: { errorCode: resultObj.errorKbn } });
        } else if (a02704NextPage == 'dbUnable') {
            this.router.navigate(['dbUnable']);
        }
    }

    // 大字通称リスト取得
    async getTuusyoList() {
        const resultObj = await firstValueFrom(this.a02704Service.getKazatuusyoList(
            this.store.sanyoAgent() ?? '',
            this.store.canUseWebmousikomi() ?? '',
            this.store.canUseTELMousikomi() ?? '',
            this.toString(this.selectedPrefectural.code),
            this.toString(this.selectedMunicipality.code)
        ));
        const a02704NextPage = resultObj.nextPage;
        if (a02704NextPage == 'success') {
            this.kazatuusyoList = [];
            const a027ResponseDto02List = resultObj.a027ResponseDto02List;
            if (a027ResponseDto02List) {
                a027ResponseDto02List.forEach((item) => {
                    this.kazatuusyoList.push({ parentCd: this.selectedMunicipality.code, code: item.ankazatuusyocd, value: item.ankazatuusyonm });
                });
            }
            this.kazatuusyoList[0].disabled = this.kazatuusyoList.length === 0;
            this.selectedTuusyo = this.kazatuusyoList[0];
        } else if (a02704NextPage == 'GlobalError') {
            this.router.navigate(['GlobalError'], { queryParams: { errorCode: resultObj.errorKbn } });
        } else if (a02704NextPage == 'dbUnable') {
            this.router.navigate(['dbUnable']);
        }
    }

    // 字丁目リスト取得
    async getKazacyomeList() {
        const resultObj = await firstValueFrom(this.a02704Service.getKazacyomeList(
            this.store.sanyoAgent() ?? '',
            this.store.canUseWebmousikomi() ?? '',
            this.store.canUseTELMousikomi() ?? '',
            this.toString(this.selectedPrefectural.code),
            this.toString(this.selectedMunicipality.code),
            this.toString(this.selectedTuusyo.code)
        ));
        const a02704NextPage = resultObj.nextPage;
        if (a02704NextPage == 'success') {
            this.kazacyomeList = [];
            const a027ResponseDto02List = resultObj.a027ResponseDto02List;
            if (a027ResponseDto02List) {
                a027ResponseDto02List.forEach((item) => {
                    this.kazacyomeList.push({ parentCd: this.selectedTuusyo.code, code: item.ankazacyomecd, value: item.ankazacyomenm });
                });
            }
            this.kazacyomeList[0].disabled = this.kazacyomeList.length === 0;
            this.selectedCyome = this.kazacyomeList[0];
        } else if (a02704NextPage == 'GlobalError') {
            this.router.navigate(['GlobalError'], { queryParams: { errorCode: resultObj.errorKbn } });
        } else if (a02704NextPage == 'dbUnable') {
            this.router.navigate(['dbUnable']);
        }
    }

    // 都道府県値変更処理
    async prefecturalChange(event: Prefectural) {
        if (this.selectedPrefectural.code != null && this.selectedPrefectural.code != '' && this.selectedPrefectural.code != '00') {
            this.loading = true;
            // 郵便番号入力欄1
            this.inputedZipNum01 = { value: '', tabindex: '-1', disabled: true };
            // 郵便番号入力欄2
            this.inputedZipNum02 = { value: '', tabindex: '-1', disabled: true };
            // 市区町村
            this.selectedMunicipality = { parentCd: '', code: '', value: '', disabled: false };
            this.municipalityList = [];
            // 大字通称
            this.selectedTuusyo = { parentCd: '', code: '', value: '', disabled: true };
            this.kazatuusyoList = [];
            // 字丁目
            this.selectedCyome = { parentCd: '', code: '', value: '', disabled: true };
            this.kazacyomeList = [];
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };

            this.selectedPrefectural.code = event.code === '00' ? '' : event.code;
            this.selectedMunicipality.code = '';
            this.selectedTuusyo.code = '';
            this.selectedCyome.code = '';
            try {
                await this.getMunicipalityList();
            } catch (error) {
                console.log(error);
            } finally {
                this.loading = false;
                this.cdr.markForCheck();
            }
        } else {
            // 郵便番号入力欄1
            this.inputedZipNum01 = { value: '', tabindex: '0', disabled: false };
            // 郵便番号入力欄2
            this.inputedZipNum02 = { value: '', tabindex: '0', disabled: false };
            // 市区町村
            this.selectedMunicipality = { parentCd: '', code: '', value: '', disabled: true };
            this.municipalityList = [];
            // 大字通称
            this.selectedTuusyo = { parentCd: '', code: '', value: '', disabled: true };
            this.kazatuusyoList = [];
            // 字丁目
            this.selectedCyome = { parentCd: '', code: '', value: '', disabled: true };
            this.kazacyomeList = [];
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };
        }

    }

    // 市区町村値変更処理
    async municipalityChange(event: Municipality) {
        if (this.selectedMunicipality.code != null && this.selectedMunicipality.code != '' && this.selectedMunicipality.code != '000') {
            this.loading = true;
            // 大字通称
            this.selectedTuusyo = { parentCd: '', code: '', value: '', disabled: false };
            this.kazatuusyoList = [];
            // 字丁目
            this.selectedCyome = { parentCd: '', code: '', value: '', disabled: true };
            this.kazacyomeList = [];
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };

            this.selectedMunicipality.code = event.code === '000' ? '' : event.code;
            this.selectedTuusyo.code = '';
            this.selectedCyome.code = '';
            try {
                await this.getTuusyoList();
            } catch (error) {
                console.log(error);
            } finally {
                this.loading = false;
                this.cdr.markForCheck();
            }
        } else {
            // 大字通称
            this.selectedTuusyo = { parentCd: '', code: '', value: '', disabled: true };
            this.kazatuusyoList = [];
            // 字丁目
            this.selectedCyome = { parentCd: '', code: '', value: '', disabled: true };
            this.kazacyomeList = [];
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };
        }
    }

    // 大字通称値変更処理
    async kazatuusyoChange(event: Kazatuusyo) {
        if (this.selectedTuusyo.code != null && this.selectedTuusyo.code != '' && this.selectedTuusyo.code != '000') {
            this.loading = true;
            // 字丁目
            this.selectedCyome = { parentCd: '', code: '', value: '', disabled: false };
            this.kazacyomeList = [];
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };

            this.selectedTuusyo.code = event.code === '000' ? '' : event.code;
            this.selectedCyome.code = '';
            try {
                await this.getKazacyomeList();
            } catch (error) {
                console.log(error);
            } finally {
                this.loading = false;
                this.cdr.markForCheck();
            }
        } else {
            // 字丁目
            this.selectedCyome = { parentCd: '', code: '', value: '', disabled: true };
            this.kazacyomeList = [];
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };
        }
    }

    // 字丁目値変更処理
    async kazacyomeChange(event: Kazacyome) {
        if (this.selectedCyome.value != null && this.selectedCyome.value != '' && this.selectedCyome.code != '000') {
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '0', disabled: false };

            this.selectedCyome.code = event.code === '000' ? '' : event.code;
        } else {
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };
        }

    }

    toString(value: string | null | undefined): string {
        return value ?? '';
    }

    // 法人名blur
    async onblurHojinNameVal(hojinNameVal: HTMLInputElement) {
        this.inputedHojinName.value = await this.utilityService.spaceReplaceZen(hojinNameVal.value);
        this.inputedHojinName.value = await this.utilityService.byteToDoubleByte(this.inputedHojinName.value);
    }

    // 郵便番号入力欄1blur
    async onblurZipNumVal01(zipNumVal01: HTMLInputElement) {
        this.inputedZipNum01.value = await this.utilityService.onblurSmallKana(zipNumVal01.value);
        this.inputedZipNum01.value = await this.utilityService.doubleByteToByte(this.inputedZipNum01.value);
    }

    // 郵便番号入力欄2blur
    async onblurZipNumVal02(zipNumVal02: HTMLInputElement) {
        this.inputedZipNum02.value = await this.utilityService.onblurSmallKana(zipNumVal02.value);
        this.inputedZipNum02.value = await this.utilityService.doubleByteToByte(this.inputedZipNum02.value);
    }

    // 番地以降blur
    async onblurBuildingName(buildingName: HTMLInputElement) {
        this.inputedBuildingName.value = await this.utilityService.spaceReplaceZen(buildingName.value);
        this.inputedBuildingName.value = await this.utilityService.byteToDoubleByte(this.inputedBuildingName.value);
    }

    // 電話番号入力欄1blur
    async onblurContractorTelVal01(contractorTelVal01: HTMLInputElement) {
        this.contractorTel.contractorTelVal01 = await this.utilityService.spaceReplaceHan(contractorTelVal01.value);
        this.contractorTel.contractorTelVal01 = await this.utilityService.onblurSmallKana(this.contractorTel.contractorTelVal01);
        this.contractorTel.contractorTelVal01 = await this.utilityService.doubleByteToByte(this.contractorTel.contractorTelVal01);
    }

    // 電話番号入力欄2blur
    async onblurContractorTelVal02(contractorTelVal02: HTMLInputElement) {
        this.contractorTel.contractorTelVal02 = await this.utilityService.spaceReplaceHan(contractorTelVal02.value);
        this.contractorTel.contractorTelVal02 = await this.utilityService.onblurSmallKana(this.contractorTel.contractorTelVal02);
        this.contractorTel.contractorTelVal02 = await this.utilityService.doubleByteToByte(this.contractorTel.contractorTelVal02);
    }

    // 電話番号入力欄3blur
    async onblurContractorTelVal03(contractorTelVal03: HTMLInputElement) {
        this.contractorTel.contractorTelVal03 = await this.utilityService.spaceReplaceHan(contractorTelVal03.value);
        this.contractorTel.contractorTelVal03 = await this.utilityService.onblurSmallKana(this.contractorTel.contractorTelVal03);
        this.contractorTel.contractorTelVal03 = await this.utilityService.doubleByteToByte(this.contractorTel.contractorTelVal03);
    }

    chkPostNo(event: KeyboardEvent, zipNumVal01: HTMLInputElement, zipNumVal02: HTMLInputElement) {
        if ((this.inputedZipNum01.value != null && this.inputedZipNum01.value != '') || (this.inputedZipNum02.value != null && this.inputedZipNum02.value != '')) {
            // 都道府県
            this.selectedPrefectural = { code: '', value: '', disabled: true };
            // 市区町村
            this.selectedMunicipality = { parentCd: '', code: '', value: '', disabled: true };
            this.municipalityList = [];
            // 大字通称
            this.selectedTuusyo = { parentCd: '', code: '', value: '', disabled: true };
            this.kazatuusyoList = [];
            // 字丁目
            this.selectedCyome = { parentCd: '', code: '', value: '', disabled: true };
            this.kazacyomeList = [];
            // 番地以降
            this.inputedBuildingName = { value: '', tabindex: '-1', disabled: true };
        } else {
            // 都道府県
            this.selectedPrefectural = this.prefecturalList[0];
        }
        const code = event.code;
        const isMainDigit = code >= 'Digit0' && code <= 'Digit9';
        const isNumpadDigit = code >= 'Numpad0' && code <= 'Numpad9';
        if (isMainDigit || isNumpadDigit) {
            if (zipNumVal01.value.length === 3) {
                zipNumVal02.focus();
            }
        }
    }

    cleanErrorCss() {
        Object.keys(this.errorMessages).forEach(k => this.errorMessages[k] = '');
    }

    onFocus() {
        this.cleanErrorCss();
    }

    validate(): boolean {
        this.cleanErrorCss();
        let isError = false;
        // 郵便番号の前３桁が【数字】以外 又は 入力した内容は3桁不足の場合
        if (this.inputedZipNum01.value !== '' && (!this.inputedZipNum01.value.match(/^[0-9]+$/) || this.inputedZipNum01.value.length !== 3)) {
            this.errorMessages.zipNumVal01 = getErrorMessage('ERR606');
            isError = true;
        }
        // 郵便番号1の桁数が、「0」かつ、郵便番号2の桁数が「0」以外の場合
        if (this.inputedZipNum01.value.length === 0 && this.inputedZipNum02.value.length !== 0) {
            this.errorMessages.zipNumVal01 = getErrorMessage('ERR606');
            isError = true;
        }
        // 郵便番号の後４桁が【数字】以外 又は 入力した内容は4桁不足の場合
        if (this.inputedZipNum02.value !== '' && (!this.inputedZipNum02.value.match(/^[0-9]+$/) || this.inputedZipNum02.value.length !== 4)) {
            this.errorMessages.zipNumVal02 = getErrorMessage('ERR607');
            isError = true;
        }
        // 郵郵便番号1の桁数が、「0」以外かつ、郵便番号2の桁数が、「0」の場合
        if (this.inputedZipNum01.value.length !== 0 && this.inputedZipNum02.value.length === 0) {
            this.errorMessages.zipNumVal02 = getErrorMessage('ERR619');
            isError = true;
        }
        // 電話番号 : 電話番号1＋電話番号2＋電話番号3
        let telephone = this.contractorTel.contractorTelVal01 + this.contractorTel.contractorTelVal02 + this.contractorTel.contractorTelVal03;
        // 電話番号1が、空文字以外かつ、数字以外の場合
        if (this.contractorTel.contractorTelVal01 !== '' && !this.contractorTel.contractorTelVal01.match(/^[0-9]+$/)) {
            this.errorMessages.contractorTelVal = getErrorMessage('ERR630');
            this.errorMessages.contractorTelVal01 = 'error';
            isError = true;
        }
        // 電話番号2が、空文字以外かつ、数字以外の場合
        if (this.contractorTel.contractorTelVal02 !== '' && !this.contractorTel.contractorTelVal02.match(/^[0-9]+$/)) {
            this.errorMessages.contractorTelVal = getErrorMessage('ERR620');
            this.errorMessages.contractorTelVal02 = 'error';
            isError = true;
        }
        // 電話番号3が、空文字以外かつ、数字以外の場合
        if (this.contractorTel.contractorTelVal03 !== '' && !this.contractorTel.contractorTelVal03.match(/^[0-9]+$/)) {
            this.errorMessages.contractorTelVal = getErrorMessage('ERR621');
            this.errorMessages.contractorTelVal03 = 'error';
            isError = true;
        }
        // 電話番号1＋電話番号2＋電話番号3の桁数が、14桁より大きいの場合
        if (telephone.length > 14) {
            this.errorMessages.contractorTelVal = getErrorMessage('ERR622');
            this.errorMessages.contractorTelVal01 = 'error';
            this.errorMessages.contractorTelVal02 = 'error';
            this.errorMessages.contractorTelVal03 = 'error';
            isError = true;
        }
        // 電話番号1、電話番号2、電話番号3いずれか未入力の場合
        if (!this.utilityService.checkEmpty(telephone) && (this.contractorTel.contractorTelVal01 === '' || this.contractorTel.contractorTelVal02 === '' || this.contractorTel.contractorTelVal03 === '')) {
            if (this.contractorTel.contractorTelVal01 === '') {
                this.errorMessages.contractorTelVal = getErrorMessage('ERR619');
                this.errorMessages.contractorTelVal01 = 'error';
            }
            if (this.contractorTel.contractorTelVal02 === '') {
                this.errorMessages.contractorTelVal = getErrorMessage('ERR619');
                this.errorMessages.contractorTelVal02 = 'error';
            }
            if (this.contractorTel.contractorTelVal03 === '') {
                this.errorMessages.contractorTelVal = getErrorMessage('ERR619');
                this.errorMessages.contractorTelVal03 = 'error';
            }
            isError = true;
        }
        // 法人名
        let name = this.inputedHojinName.value.trim();
        // 法人名と電話番号いずれか未入力の場合
        if (this.utilityService.checkEmpty(name) && this.utilityService.checkEmpty(telephone)) {
            this.errorMessages.hojinNameAndContractorTel = getErrorMessage('ERR629');
            isError = true;
        }

        if (isError) return false;
        return true;
    }

    // ページ条件設定
    setPageData() {

        this.pagesCount = Math.max(1, Math.ceil(this.totalCount / this.maxRows));
        this.btnCount = this.pagesCount < 5 ? this.pagesCount : 5;

        if (this.pageInfo.btnNm === 'NUM') {
            // 何も設定しない
        } else if (this.pageInfo.btnNm === 'PRE') {
            this.minPageNum = this.minPageNum - 1;
            this.maxPageNum = this.maxPageNum - 1;
            if (this.minPageNum <= 1) {
                this.minPageNum = 1;
                this.maxPageNum = this.minPageNum + this.btnCount;
            }
        } else if (this.pageInfo.btnNm === 'NEX') {
            this.minPageNum = this.minPageNum + 1;
            this.maxPageNum = this.maxPageNum + 1;
            if (this.maxPageNum >= this.pagesCount + 1) {
                this.maxPageNum = this.pagesCount + 1;
                this.minPageNum = this.maxPageNum - this.btnCount;
            }
        } else {
            this.minPageNum = 1;
            this.maxPageNum = this.minPageNum + this.btnCount;
        }
        this.maxPageCount = this.maxPageNum;
        if (this.maxPageCount >= this.pagesCount) {
            this.maxPageCount = this.pagesCount + 1;
        }

        this.pageChange = {
            // 検索ページ
            pageCountNum: this.currentPage,
            // 検索ページ(MIN)
            minPageNum: this.minPageNum,
            // 検索ページ(MAX)
            maxPageNum: this.maxPageNum,
            // 総ページ数
            pagesCount: this.pagesCount,
            // ページ(MAX)
            maxPageCount: this.maxPageCount
        }
    }

    // ページ情報初期設定
    initPageData() {
        this.pageInfo.num = 1;
        this.pageInfo.btnNm = '';
        this.currentPage = 1;
        this.minPageNum = 1;
        this.maxPageNum = this.minPageNum + this.btnCount;
        this.maxPageCount = this.maxPageNum;

        this.pageChange = {
            pageCountNum: this.currentPage,
            minPageNum: this.minPageNum,
            maxPageNum: this.maxPageNum,
            pagesCount: this.pagesCount,
            maxPageCount: this.maxPageCount
        }
    }

    // 行選択
    selectRow(item: any) {
        this.selectCorporateInfo(item);
    }

    // 選択ボタン押下
    selectCorporateInfo(item: any) {
        Object.keys(item).forEach(key => {
            if (key in this.chooseData) {
                this.chooseData[key] = item[key];
            }
        });
    }

    // 法人情報一覧の選択状態
    isSelected(item: any) {
        const currentItem = item.number + item.tsrDunsNumber + item.tdbTDBCode + item.name + item.address + item.telephone + item.industry + item.extTSROrCorporate;
        const selectItem = this.chooseData.number + this.chooseData.tsrDunsNumber + this.chooseData.tdbTDBCode + this.chooseData.name + this.chooseData.address + this.chooseData.telephone + this.chooseData.industry + this.chooseData.extTSROrCorporate;
        if (currentItem === selectItem) this.selected = true;
        return currentItem === selectItem;
    }

    // 次ページ設定
    pageChangeOutput(event: any) {
        if (this.selected) {
            this.chooseData = {
                number: '',
                tsrDunsNumber: '',
                tdbTDBCode: '',
                name: '',
                address: '',
                telephone: '',
                industry: '',
                extTSROrCorporate: '',
            };
            this.selected = false;
        }
        this.pageInfo = event;
        this.currentPage = this.pageInfo.num;
        this.setPageData();
        this.getCorporateInfo(this.searchParam, this.currentPage);
        this.setDisplayCorporateInfoData();
    }

    // 表示件数値変更
    maxRowsChange(event: any) {
        this.pagesCount = Math.max(1, Math.ceil(this.totalCount / this.maxRows));
        this.btnCount = this.pagesCount < 5 ? this.pagesCount : 5;

        if (this.oldMaxRows && this.oldMaxRows !== this.maxRows) {
            this.initPageData();
        }
        this.oldMaxRows = event;

        const selectedSize = event;
        if (!Number.isInteger(selectedSize) || selectedSize < 1) return;
        this.pageSize.set(selectedSize);
        this.currentPage = 1;
        this.getCorporateInfo(this.searchParam, 1);
        this.setDisplayCorporateInfoData();
    }

    // 住所情報設定
    setAddressInfo(addressInfo: A02702Response[]) {
        //都道府県コード
        this.ktodofukencd = this.utilityService.nullToBlank(addressInfo[0].anktodofukencd);
        //市区町村コード
        this.ksikucyosncd = this.utilityService.nullToBlank(addressInfo[0].anksikucyosncd);
        //字通称コード
        this.kazatuusyocd = this.utilityService.nullToBlank(addressInfo[0].ankazatuusyocd);
        //字丁目コード
        this.kazacyomecd = this.utilityService.nullToBlank(addressInfo[0].ankazacyomecd);
        //住所漢字 (都道府県漢字名＋市区町村漢字名＋大字通称漢字名＋字丁目漢字名)
        this.municipality_kanji_nm = this.utilityService.nullToBlank(addressInfo[0].anktodofukennm) + this.utilityService.nullToBlank(addressInfo[0].anksikucyosnnm) + this.utilityService.nullToBlank(addressInfo[0].ankazatuusyonm) + this.utilityService.nullToBlank(addressInfo[0].ankazacyomenm);
        //住所カナ (都道府県カナ名＋市区町村カナ名＋大字通称カナ名＋字丁目カナ名)
        this.municipality_kana_nm = this.utilityService.nullToBlank(addressInfo[0].anktodofukenkn) + this.utilityService.nullToBlank(addressInfo[0].anksikucyosnkn) + this.utilityService.nullToBlank(addressInfo[0].ankazatuusyokn) + this.utilityService.nullToBlank(addressInfo[0].ankazacyomekn);
        // 番地以降漢字
        this.addressKanjiDetail_nm = this.utilityService.nullToBlank(addressInfo[0].addRikaNm);
        //法人カナ名
        this.applicantKana_nm = addressInfo[0].applicantKanaNm;
    }

    // A027法人情報入力画面に戻る。
    returnHojin() {
        if (this.buttonKbn == "chooseSubmit") {
            this.loading = false;
            //法人漢字名のlength>30文字、カットする。
            if (this.applicantKanji_nm.length > 30) {
                this.applicantKanji_nm = this.applicantKanji_nm.slice(0, 30);
            }
            //住所以下名漢字のlength>30文字、カットする。
            if (this.addressKanjiDetail_nm.length > 30) {
                this.addressKanjiDetail_nm = this.addressKanjiDetail_nm.slice(0, 30);
            }
            //法人カナ名
            if (this.applicantKana_nm.length > 30) {
                this.applicantKana_nm = this.applicantKana_nm.slice(0, 30);
            }
            if (!this.utilityService.checkEmpty(this.phone_no) && !this.phone_no.match(/^\d+-\d+-\d+$/)) {
                alert(getErrorMessage('ERR540'));
                return;
            }
            //法人名カナ＝空 or 電話番号＝空
            if (this.utilityService.checkEmpty(this.applicantKana_nm) || this.utilityService.checkEmpty(this.phone_no)) {
                alert(getErrorMessage('ERR623'));
            }
            if (!this.utilityService.checkEmpty(this.phone_no) && this.phone_no.match(/^(060|070|080|090)-\d{4}-\d{4}$/)) {
                this.phone_no = '';
                alert(getErrorMessage('ERR631'));
            }
        }
        this.loading = false;
        this.corporatedesignation_cls = this.utilityService.nullToBlank(this.corporatedesignation_cls);
        this.corporateNumber = this.utilityService.nullToBlank(this.corporateNumber);//法人番号は'null'をブランクに変換
        let seearch_hojinNameVal = this.inputedHojinName.value;//検索用法人名
        let seearch_selectPrefectural = this.selectedPrefectural.code;//検索用都道府県
        let seearch_tel01 = this.contractorTel.contractorTelVal01;//検索用電話1
        let seearch_tel02 = this.contractorTel.contractorTelVal02;//検索用電話2
        let seearch_tel03 = this.contractorTel.contractorTelVal03;//検索用電話3

        this.returnData = {
            seearch_hojinNameVal: seearch_hojinNameVal,
            seearch_selectPrefectural: seearch_selectPrefectural,
            seearch_tel01: seearch_tel01,
            seearch_tel02: seearch_tel02,
            seearch_tel03: seearch_tel03,
            buttonKbn: this.buttonKbn,
            tdbCd: this.tdbCd,
            partners_cd: this.partners_cd,
            corporatedesignationba_cls: this.corporatedesignationba_cls,
            corporatedesignation_cls: this.corporatedesignation_cls,
            applicantKanji_nm: this.applicantKanji_nm,
            applicantKana_nm: this.applicantKana_nm,
            phone_no: this.phone_no,
            postal_cd: this.postal_cd,
            municipality_kanji_nm: this.municipality_kanji_nm,
            addressKanjiDetail_nm: this.addressKanjiDetail_nm,
            municipality_kana_nm: this.municipality_kana_nm,
            addressKanaDetail_nm: this.addressKanaDetail_nm,
            applicant_no: this.applicant_no,
            corporateNumber: this.corporateNumber,
            dunsNo: this.dunsNo,
            departmentCode: this.departmentCode,
            ktodofukencd: this.ktodofukencd,
            ksikucyosncd: this.ksikucyosncd,
            kazatuusyocd: this.kazatuusyocd,
            kazacyomecd: this.kazacyomecd,
            hojinKensakuFlg: this.hojinKensakuFlg,
            operaJyusyoKanji: this.operaJyusyoKanji
        }
        this.popup.sendResult(this.returnData);

    }


}
