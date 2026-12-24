import { ChangeDetectorRef, Component, inject, OnInit } from "@angular/core";
import { IncludeHeaderNew3 } from "../include-header-new3/include-header-new3";
import { PopupService } from "../../service/popup.service";
import { FormsModule } from "@angular/forms";
import { CommonModule } from "@angular/common";
import { A02702ApiService, A02702Response } from "../../service/a02702-api-service";
import { firstValueFrom } from "rxjs";
import { IncludeSearchHeader } from "../include-search-header/include-search-header";
import { SearchCommonForm } from "../../model";
import { IncludeSearchFooter } from "../include-search-footer/include-search-footer";
import { showErrorMessage } from "../show-error-message/show-error-message";
import { getErrorMessage } from "../../constants/error.message";
import { AuthStore } from "../../store/auth.store";
import { UtilityService } from "../../common/utility-service";

interface SearchOption {
    mode: string;         // 検索区分
    zipNumVal01: string;  // 郵便番号入力欄1
    zipNumVal02: string;  // 郵便番号入力欄2
    prefectural: string;  // 都道府県
    municipality: string; // 市区町村
    kazatuusyo: string;   // 大字通称
    kazacyome: string;    // 字丁目
}

interface Prefectural {
    code: string;
    value: string;
    disabled?: boolean;
}

interface Municipality {
    parentCd: string;
    code: string;
    value: string;
    disabled?: boolean;
}

interface Kazatuusyo {
    parentCd: string;
    code: string;
    value: string;
    disabled?: boolean;
}

interface Kazacyome {
    parentCd: string;
    code: string;
    value: string;
    disabled?: boolean;
}

interface PageEvent {
  num: number;
  btnNm: string;
}

@Component({
    imports: [
        IncludeHeaderNew3, 
        FormsModule, 
        CommonModule, 
        IncludeSearchHeader, 
        IncludeSearchFooter, 
        showErrorMessage
    ],
    selector: 'app-a027_02',
    templateUrl: './a027_02.html',
    styleUrl: './a027_02.scss',
})
export class A027_02 implements OnInit {

    readonly a02702Service = inject(A02702ApiService);
    readonly authStore = inject(AuthStore);
    readonly utilityService = inject(UtilityService);

    searchOption: SearchOption = {
        mode: '',
        zipNumVal01: '',
        zipNumVal02: '',
        prefectural: '',
        municipality: '',
        kazatuusyo: '',
        kazacyome: ''
    };

    returnData: any = {
        ankZip: '',          // 郵便番号
        anktodofukencd: '',  // 都道府県コード
        anksikucyosncd: '',  // 市区町村コード
        ankazatuusyocd: '',  // 大字通称コード
        ankazacyomecd: '',   // 字丁目コード
        anktodofukennm: '',  // 都道府県名
        anksikucyosnnm: '',  // 市区町村名
        ankazatuusyonm: '',  // 大字通称名
        ankazacyomenm: '',   // 字丁目名
        anktodofukenkn: '',  // 都道府県カナ
        anksikucyosnkn: '',  // 市区町村カナ
        ankazatuusyokn: '',  // 大字通称カナ
        ankazacyomekn: '',   // 字丁目カナ
    };

    selectedPrefectural: Prefectural = { code: '', value: '', disabled: false };
    prefecturalList: Prefectural[] = [{ code: '00', value: '選択してください' }];

    selectedMunicipality: Municipality = { parentCd: '', code: '', value: '', disabled: true };
    municipalityList: Municipality[] = [];

    selectedKazatuusyo: Kazatuusyo = { parentCd: '', code: '', value: '', disabled: true };
    kazatuusyoList: Kazatuusyo[] = [];

    selectedKazacyome: Kazacyome = { parentCd: '', code: '', value: '', disabled: true };
    kazacyomeList: Kazacyome[] = [];

    loading: boolean = false;

    addressList: A02702Response[] = [];
    displayAddressList: A02702Response[] = [];
    totalCount: number = 0;
    maxRows: number = 10;
    oldMaxRows: number = 10;
    currentPage: number = 1;
    pageInfo: PageEvent = {num: 0, btnNm: ''};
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
        municipality: ''
    };

    pageChange: SearchCommonForm = {
        pageCountNum: 0, // 検索ページ
        minPageNum: 0,   // 検索ページ(MIN)
        maxPageNum: 0,   // 検索ページ(MAX)
        maxPageCount: 0, // ページ(MAX)
        pagesCount: 0    // 総ページ数
    }

    ankAccountId: string | null | undefined = '';
    canUseWebSsoId: string | null | undefined = '';
    sanyoAgent: string | null | undefined = '';
    ankSplcd: string | null | undefined = '';

    constructor(private popup: PopupService, private cdr: ChangeDetectorRef) {}

    ngOnInit(): void {
        this.ankAccountId = this.authStore.user()?.ankAccountId;
        this.canUseWebSsoId = this.authStore.user()?.canUseWebSsoId;
        this.sanyoAgent = this.authStore.user()?.sanyoAgent;
        this.ankSplcd = this.authStore.user()?.ankSplcd;

        // console.log(localStorage.getItem('access_token')); 保留機能確認
        this.searchOption = this.popup.getInputData() as SearchOption;
        console.log("連携パラメータ：　" + JSON.stringify(this.searchOption));
        
        this.init();
    }

    // 初期化
    async init(): Promise<void> {
        this.loading = true;
        try {
            if (this.searchOption.zipNumVal01) {
                await this.getAddress();
            }
            await this.getPrefecturalList();
        } catch (error) {
            console.log(error);
        } finally {
            this.loading = false;
            this.cdr.markForCheck();
        }
        this.setPageData();
    }
    
    // 検索ボタン押下
    async search(): Promise<void> {
        console.log(this.searchOption);

        if (!this.validate()) {
            this.topErrorMessage = '';
            return;
        }
        this.returnData = {
            ankZip: '',        
            anktodofukencd: '',
            anksikucyosncd: '',
            ankazatuusyocd: '',
            ankazacyomecd: '', 
            anktodofukennm: '',
            anksikucyosnnm: '',
            ankazatuusyonm: '',
            ankazacyomenm: '', 
            anktodofukenkn: '',
            anksikucyosnkn: '',
            ankazatuusyokn: '',
            ankazacyomekn: '', 
        };
        this.currentPage = 1;
        this.loading = true;
        try {
            await this.getAddress();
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

    // 確定ボタン押下
    save(): void {
         if (!this.selected || !this.returnData.ankZip) {
            alert(getErrorMessage('ERR611'));
            return;
         }
        this.popup.sendResult(this.returnData);
    }

    // 閉じるボタン押下
    close() {
        this.popup.sendResult(null);
    }

    // 行選択
    selectRow(item: any) {
        this.selectAddress(item);
    }

    // 選択ボタン押下
    selectAddress(item: any) {
        Object.keys(item).forEach(key => {
            if (key in this.returnData) {
                this.returnData[key] = item[key];
            }
        });
        console.log(this.returnData);
    }
 
    // 住所一覧の選択状態
    isSelected(item: any) {
        const currentItem = item.ankZip + item.anktodofukennm + item.anksikucyosnnm + item.ankazatuusyonm + item.ankazacyomenm;
        const selectItem = this.returnData.ankZip + this.returnData.anktodofukennm + this.returnData.anksikucyosnnm + this.returnData.ankazatuusyonm + this.returnData.ankazacyomenm;
        if (currentItem === selectItem) this.selected = true;
        return currentItem === selectItem;
    }

    // 次ページ設定
    pageChangeOutput(event: any) {
        if (this.selected) {
            this.returnData = {
                ankZip: '',        
                anktodofukencd: '',
                anksikucyosncd: '',
                ankazatuusyocd: '',
                ankazacyomecd: '', 
                anktodofukennm: '',
                anksikucyosnnm: '',
                ankazatuusyonm: '',
                ankazacyomenm: '', 
                anktodofukenkn: '',
                anksikucyosnkn: '',
                ankazatuusyokn: '',
                ankazacyomekn: '', 
            };
            this.selected = false;
        }
        this.pageInfo = event;
        this.currentPage = this.pageInfo.num;
        this.setPageData();
        this.setDisplayAddressData();
    }

    // 表示件数値変更
    maxRowsChange(event: any) {
        this.pagesCount = Math.max(1, Math.ceil(this.totalCount / this.maxRows));
        this.btnCount = this.pagesCount < 5 ? this.pagesCount : 5;

        if (this.oldMaxRows && this.oldMaxRows !== this.maxRows) {
            this.initPageData();
        }

        this.oldMaxRows = event;
        this.setDisplayAddressData();
    }

    // 住所情報取得
    async getAddress() {
        this.addressList = await firstValueFrom(this.a02702Service.getAddressList(
            this.setParamsForSearch()
        ));
        this.totalCount = this.addressList.length;
        this.topErrorMessage = this.totalCount != 0 ? '' : getErrorMessage('ERR069');
        this.setDisplayAddressData();
    }

    // 都道府県リスト取得
    async getPrefecturalList() {
        const resultObj = await firstValueFrom(this.a02702Service.getPrefecturalList());
        if (resultObj) {
            resultObj.forEach((item) => {
                this.prefecturalList.push({ code: item.anktodofukencd,  value: item.anktodofukennm });
            });
        }
        this.selectedPrefectural = this.prefecturalList[0];
    }

    // 市区町村リスト取得
    async getMunicipalityList() {
        const resultObj = await firstValueFrom(this.a02702Service.getMunicipalityList(
            this.setParamsForSearch()
        ));
        this.municipalityList = [];
        if (resultObj) {
            resultObj.forEach((item) => {
                this.municipalityList.push({ parentCd: this.selectedPrefectural.code, code: item.anksikucyosncd,  value: item.anksikucyosnnm });
            });
        }
        this.municipalityList[0].disabled = this.municipalityList.length === 0;
        this.selectedMunicipality = this.municipalityList[0];
    }

    // 大字通称リスト取得
    async getKazatuusyoList() {
        const resultObj = await firstValueFrom(this.a02702Service.getKazatuusyoList(
            this.setParamsForSearch()
        ));
        this.kazatuusyoList = [];
        if (resultObj) {
            resultObj.forEach((item) => {
                this.kazatuusyoList.push({ parentCd: this.selectedMunicipality.code, code: item.ankazatuusyocd,  value: item.ankazatuusyonm });
            });
        }
        this.kazatuusyoList[0].disabled = this.kazatuusyoList.length === 0;
        this.selectedKazatuusyo = this.kazatuusyoList[0];
    }

    // 字丁目リスト取得
    async getKazacyomeList() {
        const resultObj = await firstValueFrom(this.a02702Service.getKazacyomeList(
            this.setParamsForSearch()
        ));
        this.kazacyomeList = [];
        if (resultObj) {
            resultObj.forEach((item) => {
                this.kazacyomeList.push({ parentCd: this.selectedKazatuusyo.code, code: item.ankazacyomecd,  value: item.ankazacyomenm });
            });
        }
        this.kazacyomeList[0].disabled = this.kazacyomeList.length === 0;
        this.selectedKazacyome = this.kazacyomeList[0];
    }

    // 都道府県値変更処理
    async prefecturalChange(event: Prefectural) {
        this.loading = true;
        console.log(event);
        this.selectedMunicipality = { parentCd: '', code: '', value: '', disabled: true };
        this.municipalityList = [];
        this.selectedKazatuusyo = { parentCd: '', code: '', value: '', disabled: true };
        this.kazatuusyoList = [];
        this.selectedKazacyome = { parentCd: '', code: '', value: '', disabled: true };
        this.kazacyomeList = [];
        this.searchOption.prefectural = event.code === '00' ? '' : event.code;
        this.searchOption.municipality = '';
        this.searchOption.kazatuusyo = '';
        this.searchOption.kazacyome = '';
        try {
            await this.getMunicipalityList();
        } catch (error) {
            console.log(error);
        } finally {
            this.loading = false;
            this.cdr.markForCheck();
        }
    }

    // 市区町村値変更処理
    async municipalityChange(event: Municipality) {
        this.loading = true;
        console.log(event);
        this.selectedKazatuusyo = { parentCd: '', code: '', value: '', disabled: true };
        this.kazatuusyoList = [];
        this.selectedKazacyome = { parentCd: '', code: '', value: '', disabled: true };
        this.kazacyomeList = [];
        this.searchOption.municipality = event.code === '000' ? '' : event.code;
        this.searchOption.kazatuusyo = '';
        this.searchOption.kazacyome = '';
        try {
            await this.getKazatuusyoList();
        } catch (error) {
            console.log(error);
        } finally {
            this.loading = false;
            this.cdr.markForCheck();
        }
    }

    // 大字通称値変更処理
    async kazatuusyoChange(event: Kazatuusyo) {
        this.loading = true;
        console.log(event);
        this.selectedKazacyome = { parentCd: '', code: '', value: '', disabled: true };
        this.kazacyomeList = [];
        this.searchOption.kazatuusyo = event.code === '000' ? '' : event.code;
        this.searchOption.kazacyome = '';
        try {
            await this.getKazacyomeList();
        } catch (error) {
            console.log(error);
        } finally {
            this.loading = false;
            this.cdr.markForCheck();
        }
    }

    // 字丁目値変更処理
    async kazacyomeChange(event: Kazacyome) {
        console.log(event);
        this.searchOption.kazacyome = event.code === '000' ? '' : event.code;
    }

    toString(value: string | null | undefined): string {
        return value ?? '';
    }

    // 検索条件設定
    setParamsForSearch() {
        return {
            ankZip: this.searchOption.zipNumVal01 + this.searchOption.zipNumVal02, 
            knjtkkPm: this.toString(this.searchOption.prefectural), 
            knjskkPm: this.toString(this.searchOption.municipality), 
            kazatuusyoPm: this.toString(this.searchOption.kazatuusyo),
            kazacyomePm: this.toString(this.searchOption.kazacyome)
        };
    }

    // 郵便番号フォーマット
    formatAnkZip(value: string, interval = 3) {
        if (!value) return;
        return value.slice(0, interval) + '-' + value.slice(interval);
    }

    // ページ条件設定
    setPageData() {

        this.pagesCount = Math.max(1, Math.ceil(this.totalCount / this.maxRows));
        this.btnCount = this.pagesCount < 5 ? this.pagesCount : 5;

        console.log("current: " + this.currentPage + ";maxRows: " + this.maxRows + ";totalRows: " + this.pagesCount);

        if (this.pageInfo.btnNm === 'NUM') {
            // 何も設定しない
        } else if(this.pageInfo.btnNm === 'PRE') {
            this.minPageNum = this.minPageNum - 1;
            this.maxPageNum = this.maxPageNum - 1;
            if (this.minPageNum <= 1) {
                this.minPageNum = 1;
                this.maxPageNum = this.minPageNum + this.btnCount;
            }
        } else if(this.pageInfo.btnNm === 'NEX') {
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

        console.log("current: " + this.currentPage + ";min: " + this.minPageNum + ";max: " + this.maxPageNum + ";maxPage: " + this.pagesCount + ";maxPageCount: " + this.maxPageCount);
        this.pageChange = {
            // 検索ページ
            pageCountNum : this.currentPage,
            // 検索ページ(MIN)
            minPageNum : this.minPageNum,
            // 検索ページ(MAX)
            maxPageNum : this.maxPageNum,
            // 総ページ数
            pagesCount : this.pagesCount,
            // ページ(MAX)
            maxPageCount : this.maxPageCount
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
            pageCountNum : this.currentPage,
            minPageNum : this.minPageNum,
            maxPageNum : this.maxPageNum,
            pagesCount : this.pagesCount,
            maxPageCount : this.maxPageCount
        }
    }

    // 住所情報表示設定
    setDisplayAddressData() {
        this.displayAddressList = [];
        if (this.totalCount == 0) return;
        const start = (this.currentPage - 1) * this.maxRows;
        const end = start + this.maxRows;
        this.displayAddressList = this.addressList.slice(start, end);
    }

    validate(): boolean {
        this.cleanErrorCss();
        let isError = false;
        // 郵便番号の前３桁が【数字】以外 又は 入力した内容は3桁不足の場合
        if (this.searchOption.zipNumVal02.length != 0 && this.searchOption.zipNumVal01.length === 0) {
            this.errorMessages.zipNumVal01 = getErrorMessage('ERR606');
            isError = true;
        }
        if (this.searchOption.zipNumVal01 && (!/^[0-9]+$/.test(this.searchOption.zipNumVal01) || this.searchOption.zipNumVal01.length != 3)) {
            this.errorMessages.zipNumVal01 = getErrorMessage('ERR606');
            isError = true;
        }
        // 郵便番号の後４桁が【数字】以外 又は 入力した内容は4桁不足の場合
        if (this.searchOption.zipNumVal02 && (this.searchOption.zipNumVal02.length != 4 || !/^[0-9]+$/.test(this.searchOption.zipNumVal02))) {
            this.errorMessages.zipNumVal02 = getErrorMessage('ERR607');
            isError = true;
        }
        if (isError) return false;

        // 都道府県又は市区町村を入力しない場合
        if (this.searchOption.prefectural && !this.searchOption.municipality) {
            this.errorMessages.municipality = getErrorMessage('ERR608');
            return false;
        }

        if (!this.searchOption.zipNumVal01 && !this.searchOption.zipNumVal02 && !this.searchOption.municipality) {
            alert(getErrorMessage('ERR610'));
            return false;
        }

        return true;
    }

    cleanErrorCss() {
        Object.keys(this.errorMessages).forEach(k => this.errorMessages[k] = '');
    }

    onFocus() {
        console.log("focus");
        this.cleanErrorCss();
    }

    async onblur01(zipNumVal01: HTMLInputElement) {
        this.searchOption.zipNumVal01 = await this.utilityService.doubleByteToByte(zipNumVal01.value);
        this.searchOption.zipNumVal01 = await this.utilityService.onblurSmallKana(this.searchOption.zipNumVal01);
    }

    async onblur02(zipNumVal02: HTMLInputElement) {
        this.searchOption.zipNumVal02 = await this.utilityService.doubleByteToByte(zipNumVal02.value);
        this.searchOption.zipNumVal02 = await this.utilityService.onblurSmallKana(this.searchOption.zipNumVal02);
    }

    keyup(event: KeyboardEvent, zipNumVal01: HTMLInputElement, zipNumVal02: HTMLInputElement) {
        // const isDigit = /^[0-9]$/.test(event.key);
        const code = event.code;
        const isMainDigit = code >= 'Digit0' && code <= 'Digit9';
        const isNumpadDigit = code >= 'Numpad0' && code <= 'Numpad9';
        if (isMainDigit || isNumpadDigit) {
            if (zipNumVal01.value.length === 3) {
                zipNumVal02.focus();
            }
        }
    }

}