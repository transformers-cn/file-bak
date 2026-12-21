import { ChangeDetectorRef, Component, inject, OnInit, signal , AfterViewInit} from "@angular/core";
import { Title } from '@angular/platform-browser';
import { FormsModule } from "@angular/forms";
import { CommonModule } from "@angular/common";
import { IncludeHeaderNew } from '../include-header-new/include-header-new';
import { showErrorMessage } from "../show-error-message/show-error-message";
import { UtilityService } from "../../common/utility-service";
import { IncludeSearchHeader } from '../include-search-header/include-search-header';
import { IncludeSearchFooter } from '../include-search-footer/include-search-footer';
import { IncludeFooterNew } from '../include-footer-new/include-footer-new';
import { SearchCommonForm } from '../../model';
import { A006ApiService, CTSDto, PageEvent } from '../../service/a006-api-service';
import { GoogleAnalyticsService } from '../../service/google-analytics-service';
import { firstValueFrom } from 'rxjs';
import { AuthStore } from '../../store/auth.store';
import { Router } from '@angular/router';
import { CdkAccordionModule } from '@angular/cdk/accordion';

@Component({
  imports: [
    IncludeHeaderNew,
    FormsModule,
    CommonModule,
    showErrorMessage,
    IncludeSearchHeader,
    IncludeSearchFooter,
    IncludeFooterNew,
    CdkAccordionModule,
  ],
  selector: 'app-a006',
  standalone: true,
  templateUrl: './a006.html',
  styleUrl: './a006.scss',
})
export class A006 implements OnInit {
  constructor(
    private cdr: ChangeDetectorRef,
    private readonly router: Router,
  ) {}

  private readonly title = inject(Title);
  readonly authStore = inject(AuthStore);
  readonly utilityService = inject(UtilityService);
  readonly a006ApiService = inject(A006ApiService);
  readonly googleAnalyticsService = inject(GoogleAnalyticsService);

  private readonly item_bgcolor_checked = '#cceeff';
  private readonly item_bgcolor_unchecked = '#ffffff';

  // ngAfterViewInit(){

  //       Zapatec.calendar.setup({
  //           inputField : "issueymdFr",
	// 	        button : "issueymdFrImg",
  //           ifFormat: '%Y-%m-%d',
  //           showsTime: false,
  //           singleClick: true,
  //           weekNumbers: false
  //       });
  //   }

  a006RequestDto: any = {
    a006Dto: {
      knjKenkeinam: '',
      kensakuKeiyakusyaName: '',
      kanryoNengetsu: '',
      ankTelno1: '',
      ankTelno2: '',
      ankTelno3: '',
      ankTyumonNo: '',
      digitalcontractFlag: '',
      digitalorderfileFlag: '',
      orderfileIssueDateFrom: '',
      orderfileIssueDateTo: '',
      orderfileAmountFrom: '',
      orderfileAmountTo: '',
      mf_subtotalFrom: '',
      mf_subtotalTo: '',
      hdl_subtotalFrom: '',
      hdl_subtotalTo: '',
      cxl_subtotalFrom: '',
      cxl_subtotalTo: '',
      contractState: '',
    },
    kanryoNengetsuCollectionSelect: [],
    knjTdkanjiCollectionSelect: [],
    stateListCollectionSelect: [],
    storeListCollectionSelect: [],
    digitalcontractListCollectionSelect: [],
    digitalorderfileListCollectionSelect: [],
  };

  a006ResponseInfo: any = {};
  a006ResponseDto: any = {};

  pageChange: SearchCommonForm = {
    pageCountNum: 0, // 検索ページ
    minPageNum: 0, // 検索ページ(MIN)
    maxPageNum: 0, // 検索ページ(MAX)
    maxPageCount: 0, // ページ(MAX)
    pagesCount: 0, // 総ページ数
  };

  csvDisFlg: string = '';

  canUseTELMousikomi: string = '';

  canUseWebmousikomi: string = '';

  ankRange: string = '';

  ankSplbuegycd: string = '';

  yoshikiFlg: string = '';

  ankSplhonhancd: string = '';

  ankukehouWeb: string = '';

  ankukehouTel: string = '';

  denshikeiyakuMannualAnimation: string = '';

  loading: boolean = false;

  message: string = '';

  allowMultiple: boolean = true;

  totalCount: number = 0;
  maxRows: number = 10;
  currentPage: number = 1;
  pageInfo: PageEvent = { num: 0, btnNm: '' };
  minPageNum: number = 0;
  maxPageNum: number = 0;
  pagesCount: number = 0;
  maxPageCount: number = 0;
  btnCount: number = 0;

  // ページ情報初期設定
  initPageData() {
    this.pageInfo.num = 1;
    this.pageInfo.btnNm = '';
    this.currentPage = 1;
    this.minPageNum = 1;
  }

  ngOnInit(): void {
    this.title.setTitle('契約照会 | 三井住友ファイナンス＆リース SECOND PLUS');
    this.init();
  }

  // 初期化
  async init(): Promise<void> {
    this.loading = true;
    try {
      await this.doInit();
    } catch (error) {
      console.log(error);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

  async doInit() {
    this.a006RequestDto.loginInfo = this.authStore.user();
    this.a006ResponseInfo = await firstValueFrom(this.a006ApiService.doInit(this.a006RequestDto));
    const nextPage = this.a006ResponseInfo.nextPage;
    if (nextPage == 'GlobalError') {
      this.router.navigate(['GlobalError'], {
        queryParams: { errorCode: this.a006ResponseInfo.errorKbn },
      });
    } else if (nextPage == 'A006') {
      if (this.a006ResponseInfo.a006ResponseDto)
        this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
      this.copyAllPropsWithNullToEmpty(this.a006ResponseDto, this.a006RequestDto);
      this.a006RequestDto.a006Dto.isContractFlg = '1';
      this.initPageData();
      this.setFlag();
    }
  }

  executeSearch() {
    // エラー表示を削除
    document
      .querySelectorAll<HTMLElement>('.gesecond-history-quotation-area p.gesecond-error')
      .forEach((el) => {
        el.remove();
      });

    // 半角カナ
    let contractorNameVal = (document.getElementById('contractorNameVal') as HTMLInputElement)
      .value;
    let recognitionNumVal = (document.getElementById('recognitionNum') as HTMLInputElement).value;

    // 電話番号
    let contractorTelVal01 = (document.getElementById('contractorTelVal01') as HTMLInputElement)
      .value;
    let contractorTelVal02 = (document.getElementById('contractorTelVal02') as HTMLInputElement)
      .value;
    let contractorTelVal03 = (document.getElementById('contractorTelVal03') as HTMLInputElement)
      .value;

    // 全角カナ判定
    const el = document.getElementById('contractorNameVal');
    if (contractorNameVal == '' || contractorNameVal == '全角カナで入力してください') {
    } else if (contractorNameVal.length > 30) {
      if (el) {
        el.classList.add('gesecond-error');
        this.setErrorMessage(el, '全角30文字以内で入力ください。');
      }
    } else if (contractorNameVal !== '' && !this.utilityService.chkDoubleByte(contractorNameVal)) {
      if (el) {
        el.classList.add('gesecond-error');
        this.setErrorMessage(el, '全角カナで入力してください。');
      }
    }

    // 電話番号　半角数字判定 (入力がある場合のみバリデート)
    if (
      (contractorTelVal01 !== '' && !contractorTelVal01.match(/^[0-9]+$/)) ||
      (contractorTelVal02 !== '' && !contractorTelVal02.match(/^[0-9]+$/)) ||
      (contractorTelVal03 !== '' && !contractorTelVal03.match(/^[0-9]+$/))
    ) {
      const ids = ['contractorTelVal01', 'contractorTelVal02', 'contractorTelVal03'];
      for (const id of ids) {
        const el = document.getElementById(id);
        if (el) {
          el.classList.add('gesecond-error');
        }
      }
      const el = document.getElementById('contractorTelVal01');
      if (el) this.setErrorMessage(el, '半角数字で入力してください。');
    }

    // 10桁の半角数字判定 (入力がある場合のみバリデート)
    if (recognitionNumVal == '' || recognitionNumVal == '半角数字10桁') {
    } else if (!recognitionNumVal.match(/^[0-9]+$/)) {
      document.querySelectorAll<HTMLElement>('.chknocapsonly10').forEach((el) => {
        if (el) {
          el.classList.add('gesecond-error');
          this.setErrorMessage(el, '半角数字で入力ください。');
        }
      });
    } else if (recognitionNumVal.length != 10) {
      document.querySelectorAll<HTMLElement>('.chknocapsonly10').forEach((el) => {
        if (el) {
          el.classList.add('gesecond-error');
          this.setErrorMessage(el, '10桁の半角数字で入力してください。');
        }
      });
    }

    const ua = navigator.userAgent;
    if (ua.indexOf('MSIE 8.0') > 0 || ua.indexOf('MSIE 9.0') > 0) {
      for (const id of ['issueymdFr', 'issueymdTo']) {
        const el = document.getElementById(id);
        if (el) {
          el.dispatchEvent(new FocusEvent('blur', { bubbles: false }));
          el.dispatchEvent(new FocusEvent('focusout', { bubbles: true }));
        }
      }
    }

    this.chkorderfileIssueDate();
    this.chkorderfileAmount();

    // メンテナンス業務手数料をチェック
    const mf_subtotalFrom = document.getElementById('mf_subtotalFrom') as HTMLInputElement;
    const mf_subtotalTo = document.getElementById('mf_subtotalTo') as HTMLInputElement;
    if (mf_subtotalFrom && mf_subtotalTo) this.chkMoney(mf_subtotalFrom, mf_subtotalTo);
    // 手数料をチェック
    const hdl_subtotalFrom = document.getElementById('hdl_subtotalFrom') as HTMLInputElement;
    const hdl_subtotalTo = document.getElementById('hdl_subtotalTo') as HTMLInputElement;
    if (hdl_subtotalFrom && hdl_subtotalTo) this.chkMoney(mf_subtotalFrom, mf_subtotalTo);
    // 他請求をチェック
    const cxl_subtotalFrom = document.getElementById('cxl_subtotalFrom') as HTMLInputElement;
    const cxl_subtotalTo = document.getElementById('cxl_subtotalTo') as HTMLInputElement;
    if (cxl_subtotalFrom && cxl_subtotalTo) this.chkMoney(cxl_subtotalFrom, cxl_subtotalTo);

    if (
      document.querySelectorAll<HTMLElement>('.gesecond-history-quotation-area p.gesecond-error')
        .length > 0
    ) {
      if (ua.indexOf('MSIE 8.0') > 0 || ua.indexOf('MSIE 9.0') > 0) {
        for (const id of ['issueymdFr', 'issueymdTo']) {
          const el = document.getElementById(id);
          if (el) {
            el.dispatchEvent(new FocusEvent('blur', { bubbles: false }));
            el.dispatchEvent(new FocusEvent('focusout', { bubbles: true }));
          }
        }
      }
      return;
    } else {
      this.search();
    }
  }

  async search(): Promise<void> {
    this.loading = true;
    try {
      await this.doSearch();
    } catch (error) {
      console.log(error);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

  maxRowsChange(event: Event) {
    const selectedSize = event;
    if (!Number.isInteger(selectedSize)) return;
    this.maxRows = Number(selectedSize);
    this.initPageData();
    this.setPageData();
    this.search();
  }

  pageChangeOutput(event: any) {
    this.pageInfo = event;
    this.currentPage = this.pageInfo.num;
    this.setPageData();
    this.search();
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
      pageCountNum: this.currentPage,
      minPageNum: this.minPageNum,
      maxPageNum: this.maxPageNum,
      pagesCount: this.pagesCount,
      maxPageCount: this.maxPageCount,
    };
  }

  async doSearch() {
    this.a006RequestDto.a006Dto.kensakuKeiyakusyaName = this.utilityService.fnConvertForSearch(
      this.nullToEmpty(this.a006RequestDto.kensakuKeiyakusyaName),
    );
    this.a006RequestDto.searchPage = this.currentPage;
    this.a006ResponseInfo = await firstValueFrom(this.a006ApiService.doSearch(this.a006RequestDto));
    const nextPage = this.a006ResponseInfo.nextPage;
    if (nextPage == 'GlobalError') {
      this.router.navigate(['GlobalError'], {
        queryParams: { errorCode: this.a006ResponseInfo.errorKbn },
      });
    } else if (nextPage == 'A006') {
      this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
      this.totalCount = this.a006ResponseDto.itemsCount;
      this.setPageData();
    }
  }

  nullToEmpty(value: any) {
    return value === null || value === undefined ? '' : value;
  }

  copyAllPropsWithNullToEmpty<S extends object, T extends object>(source: S, target: T): T {
    for (const key of Object.keys(source) as (keyof S)[]) {
      if (!(key in target)) continue;

      const value = source[key];
      (target as any)[key] = value === null || value === undefined ? '' : value;
    }
    return target;
  }

  setFlag() {
    let isMobileFlag = '';
    let userAgent = this.authStore.user()?.userAgent;
    if (userAgent == 'ipad') {
      isMobileFlag = '1';
    }

    this.canUseTELMousikomi = this.a006RequestDto.loginInfo?.canUseTELMousikomi;
    this.canUseWebmousikomi = this.a006RequestDto.loginInfo?.canUseWebmousikomi;
    this.ankRange = this.a006RequestDto.loginInfo?.ankRange;
    this.ankSplhonhancd = this.a006RequestDto.loginInfo?.ankSplhonhancd;
    this.ankSplbuegycd = this.a006RequestDto.loginInfo?.ankSplbuegycd;
    this.yoshikiFlg = this.a006RequestDto.loginInfo?.yoshikiFlg;
    let mobileCsvDl = this.a006RequestDto.loginInfo?.ankMobileCsvdl;
    let csvShiharaisyoFlag = this.a006RequestDto.loginInfo?.ankCanDlCsvsHiharaisyo;
    let sanyoAgent = this.a006RequestDto.loginInfo?.sanyoAgent;
    let csvFlag = this.a006RequestDto.loginInfo?.isSpecialUser;

    if (sanyoAgent == '0') {
      if (isMobileFlag == '1') {
        if (mobileCsvDl == '0') {
          this.csvDisFlg = '0';
        } else {
          if (csvShiharaisyoFlag == '0') {
            this.csvDisFlg = '0';
          } else {
            this.csvDisFlg = '1';
          }
        }
      } else {
        if (csvShiharaisyoFlag == '0') {
          this.csvDisFlg = '0';
        } else {
          this.csvDisFlg = '1';
        }
      }
    }
    // 社内の場合
    if (sanyoAgent == '1') {
      if (csvFlag == '1') {
        this.csvDisFlg = '1';
      } else {
        this.csvDisFlg = '0';
      }
    }

    let loginCD_hasKeiyaku = this.a006ResponseDto.loginCD_hasKeiyaku;
    let loginCD1 = this.a006RequestDto.loginInfo.ankSplhonhancd;
    let loginCD2 = this.a006RequestDto.loginInfo.ankSplbuegycd;
    let loginCD = loginCD1 + '_' + loginCD2;

    const el = document.getElementById('selectstore') as HTMLTextAreaElement;
    // ログインサプライヤは契約データがある。
    if ('1' == loginCD_hasKeiyaku) {
      let strNm = this.a006RequestDto.loginInfo.knjstrnamn;
      el.value = loginCD2 + ' ' + strNm;
      this.a006RequestDto.selectedSplCd = loginCD;
    } else {
      el.value = 'すべて';
      this.a006RequestDto.selectedSplCd = 'ALL';
    }
  }

  readonly stateMsgShow = signal(true);

  onStateChange() {
    if (this.a006RequestDto.contractState == '64') {
      this.stateMsgShow.set(false);
    } else {
      this.stateMsgShow.set(true);
    }
  }

  async formatKana(inputObj: HTMLInputElement) {
    inputObj.value = this.utilityService.hira2kata(inputObj.value);
    inputObj.value = await this.utilityService.byteToDoubleByte(inputObj.value);
    inputObj.value = await this.utilityService.spaceReplaceZen(inputObj.value);
  }

  async formatVal(inputObj: HTMLInputElement) {
    inputObj.value = await this.utilityService.doubleByteToByte(inputObj.value);
    inputObj.value = await this.utilityService.onblurSmallKana(inputObj.value);
  }

  formatDate(inputObj: HTMLInputElement) {
    this.utilityService.changeColor(inputObj);
    inputObj.value = this.utilityService.chkFormatDate(inputObj.value);
  }

  removeComma(inputObj: HTMLInputElement) {
    inputObj.value = this.utilityService.numCommaDel(inputObj.value);
  }

  async addComma(inputObj: HTMLInputElement) {
    const temp = await this.utilityService.doubleByteToByte(inputObj.value);
    inputObj.value = this.utilityService.numCommaSet(Number(temp));
    inputObj.value = await this.utilityService.onblurSmallKana(inputObj.value);
  }

  /** popup閉じるボタン */
  popupClose() {
    const popupBox = document.getElementById('popupBox');
    if (popupBox) {
      popupBox.style.display = 'none';
    }
    document.getElementById('popup-wrapper')?.remove();
  }

  /** popup loading */
  popupWrapper() {
    const wrapper = document.createElement('div');
    wrapper.id = 'popup-wrapper';
    document.body.appendChild(wrapper);
    wrapper.style.height = `${document.body.clientHeight}px`;
  }

  popupOpen() {
    this.popupWrapper();
    // 表示したエラーメッセージを削除
    document
      .querySelectorAll<HTMLElement>('#popupErrMsg span.gesecond-error')
      .forEach((el) => el.remove());
    const popupBox = document.getElementById('popupBox');
    if (popupBox) {
      popupBox.style.display = 'block';
    }
    // 初期値を設定
    const defaultCD: string = this.a006RequestDto.selectedSplCd;
    const allCheckbox = document.getElementById('allCheckbox') as HTMLInputElement | null;
    // 「すべて」以外の設定
    if (defaultCD !== 'ALL' && defaultCD !== '') {
      // 「すべて」はOFFに設定
      if (allCheckbox) {
        allCheckbox.checked = false;
      }
      document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
        el.style.backgroundColor = this.item_bgcolor_unchecked;
      });
      document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
        const val: string = el.value;
        const target =
          el.parentElement?.parentElement?.querySelector<HTMLElement>('div.div-item-storeName');
        if (defaultCD.indexOf(val) > -1) {
          el.checked = true;
          if (target) {
            target.style.backgroundColor = this.item_bgcolor_checked;
          }
        } else {
          el.checked = false;
          if (target) {
            target.style.backgroundColor = this.item_bgcolor_unchecked;
          }
        }
      });
    } else if (defaultCD === 'ALL') {
      // 「すべて」の設定
      if (this.a006RequestDto.popupSubmitFlg === '1') {
        if (allCheckbox) allCheckbox.checked = true;
        document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
          el.checked = true;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_checked;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
      } else {
        if (allCheckbox) allCheckbox.checked = false;
        document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
          el.checked = false;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
      }
    }
  }

  OpenFileWindow(ankTyumonNo: string) {}

  DownloadOrderFile(ankTyumonNo: string) {}

  popupSubmit() {
    // 表示したエラーメッセージを削除
    document
      .querySelectorAll<HTMLElement>('#popupErrMsg span.gesecond-error')
      .forEach((el) => el.remove());

    let chooseCD = '';
    let chooseName = '';

    // 選択する対象を取得
    document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
      if (el.checked) {
        if (chooseCD == '') {
          chooseCD = el.value;
          const target =
            el.parentElement?.parentElement?.querySelector<HTMLElement>('span.item-elementName');
          if (target) chooseName = target.innerText;
        } else {
          chooseCD += ',' + el.value;
          const target =
            el.parentElement?.parentElement?.querySelector<HTMLElement>('span.item-elementName');
          if (target) chooseName += '\n' + target.innerText;
        }
      }
    });

    const allCheckbox = document.getElementById('allCheckbox') as HTMLInputElement | null;
    if (allCheckbox) {
      if (allCheckbox.checked) {
        chooseCD = 'ALL';
      }
    }

    // 何も選択しない
    if (null == chooseCD || '' == chooseCD || 'null' == chooseCD) {
      const popupErrMsg = document.getElementById('popupErrMsg') as HTMLDivElement;
      if (popupErrMsg) {
        popupErrMsg.innerHTML =
          '<span class="gesecond-error" style="margin-left:35px;font-size: 87.5%; color:#cc0000;">検索する対象部署を選択してください。</span>';
      }
    } else {
      this.a006RequestDto.popupSubmitFlg = '1';
      this.a006RequestDto.selectedSplCd = chooseCD;
      const selectstore = document.getElementById('selectstore') as HTMLTextAreaElement;
      if (selectstore) {
        selectstore.value = chooseName;
      }
      // 「サプライヤ検索」POPに選択するCDを変更時、[電子注文]の表示を制御。
      this.storeChange();
      this.popupClose();
    }
  }

  storeChange() {}

  allCheckboxClick() {
    const allCheckbox = document.getElementById('allCheckbox') as HTMLInputElement | null;
    if (allCheckbox) {
      if (allCheckbox.checked) {
        document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
          el.checked = true;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_checked;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
      } else {
        document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
          el.checked = false;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
      }
    }
  }

  sinkiMosikomi(
    mosikomiFlg: string,
    typeSelect: string,
    keiyakuId: string,
    keiyakuNo: string,
    department_code: string,
    cuspayNo: string,
    mowuSikomiKbSelect: string,
  ) {
    document
      .querySelectorAll<HTMLElement>('.gesecond-basic-panel-A01 p.gesecond-error')
      .forEach((el) => {
        el.remove();
      });
    this.googleAnalyticsService.sendEvents(
      'geEventCommon',
      '「新規審査申込」ボタンを押下,契約番号' + keiyakuNo,
    );
    this.loading = true;

    document.getElementById('loading')?.remove();
  }

  doSubmit() {
    if (
      typeof this.a006ResponseDto.kensakuKeiyakusyaName != 'undefined' &&
      typeof this.a006RequestDto.kensakuKeiyakusyaName != 'undefined'
    ) {
      this.a006ResponseDto.kensakuKeiyakusyaName = this.utilityService.fnConvertForSearch(
        this.a006RequestDto.kensakuKeiyakusyaName,
      );
    }
    if (Number(this.a006ResponseDto.itemsCount) >= 1500) {
      alert('出力にお時間が掛かる場合がございます。しばらくお待ち下さい。');
    }
    //submit
  }

  setErrorMessage(el: HTMLElement, message: string) {
    const p = document.createElement('p');
    p.className = 'gesecond-error';
    p.textContent = message;
    el.parentElement?.appendChild(p);
  }

  chkorderfileIssueDate() {
    const container = document.getElementById('orderfileIssueDd');
    if (container) {
      container.querySelectorAll<HTMLElement>('p.gesecond-error').forEach((el) => el.remove());
      container
        .querySelectorAll<HTMLElement>('*')
        .forEach((el) => el.classList.remove('gesecond-error'));
    }
    const frEl = document.getElementById('issueymdFr') as HTMLInputElement | null;
    const toEl = document.getElementById('issueymdTo') as HTMLInputElement | null;
    const frVal = frEl?.value ?? '';
    const toVal = toEl?.value ?? '';
    if (frVal !== '' && toVal !== '') {
      if (frVal > toVal) {
        frEl?.classList.add('gesecond-error');
        toEl?.classList.add('gesecond-error');
        container?.insertAdjacentHTML(
          'beforeend',
          '<p class="gesecond-error" style="clear:both;">電子注文日の範囲指定が間違っています。<br/>修正してください。</p>',
        );
      }
    }
  }

  chkorderfileAmount() {
    const orderfileAmountFrom = document.getElementById(
      'orderfileAmountFrom',
    ) as HTMLInputElement | null;
    const orderfileAmountTo = document.getElementById(
      'orderfileAmountTo',
    ) as HTMLInputElement | null;
    if (!orderfileAmountFrom || !orderfileAmountTo) return;

    if (
      orderfileAmountFrom.value != '' &&
      !this.utilityService.numCommaDel(orderfileAmountFrom.value).match(/^[0-9]+$/)
    ) {
      orderfileAmountFrom.classList.add('gesecond-error');
    }
    if (
      orderfileAmountTo.value != '' &&
      !this.utilityService.numCommaDel(orderfileAmountTo.value).match(/^[0-9]+$/)
    ) {
      orderfileAmountTo.classList.add('gesecond-error');
    }
    if (
      (orderfileAmountTo.value != '' &&
        !this.utilityService.numCommaDel(orderfileAmountTo.value).match(/^[0-9]+$/)) ||
      (orderfileAmountFrom.value != '' &&
        !this.utilityService.numCommaDel(orderfileAmountFrom.value).match(/^[0-9]+$/))
    ) {
      this.setErrorMessage(orderfileAmountTo, '半角数字で入力してください。');
    }
    if (this.utilityService.numCommaDel(orderfileAmountTo.value).length > 10) {
      //半角数字10文字以内で入力ください。
      const el = document.getElementById('orderfileAmountFrom');
      orderfileAmountFrom.classList.add('gesecond-error');
    }
    if (this.utilityService.numCommaDel(orderfileAmountFrom.value).length > 10) {
      //半角数字10文字以内で入力ください。
      orderfileAmountTo.classList.add('gesecond-error');
    }
    if (
      this.utilityService.numCommaDel(orderfileAmountTo.value).length > 10 ||
      this.utilityService.numCommaDel(orderfileAmountFrom.value).length > 10
    ) {
      this.setErrorMessage(orderfileAmountTo, '半角数字10文字以内で入力ください。');
    }
    const existingErrors =
      orderfileAmountFrom.parentElement?.querySelectorAll('p.gesecond-error').length ?? 0;
    if (existingErrors !== 0) {
      return;
    }
    orderfileAmountFrom.classList.remove('gesecond-error');
    orderfileAmountTo.classList.remove('gesecond-error');
    const fromVal = orderfileAmountFrom.value;
    const toVal = orderfileAmountTo.value;
    if (fromVal !== '' && toVal !== '') {
      const fromNum = parseInt(this.utilityService.numCommaDel(fromVal), 10);
      const toNum = parseInt(this.utilityService.numCommaDel(toVal), 10);
      if (fromNum > toNum) {
        orderfileAmountFrom.classList.add('gesecond-error');
        orderfileAmountTo.classList.add('gesecond-error');
        orderfileAmountFrom.parentElement?.insertAdjacentHTML(
          'beforeend',
          '<p class="gesecond-error" style="clear:both;">電子注文金額の範囲指定が間違っています。<br/>修正してください。</p>',
        );
      }
    }
  }

  chkMoney(searchFromId: HTMLInputElement, searchToId: HTMLInputElement) {
    // 前回のエラーを削除
    searchFromId.classList.remove('gesecond-error');
    searchToId.classList.remove('gesecond-error');
    // 半角数字のチェック
    if (
      searchFromId.value != '' &&
      !this.utilityService.numCommaDel(searchFromId.value).match(/^[0-9]+$/)
    ) {
      searchFromId.classList.add('gesecond-error');
    }
    if (
      searchToId.value != '' &&
      !this.utilityService.numCommaDel(searchToId.value).match(/^[0-9]+$/)
    ) {
      searchToId.classList.add('gesecond-error');
    }
    if (
      (searchToId.value != '' &&
        !this.utilityService.numCommaDel(searchToId.value).match(/^[0-9]+$/)) ||
      (searchFromId.value != '' &&
        !this.utilityService.numCommaDel(searchFromId.value).match(/^[0-9]+$/))
    ) {
      this.setErrorMessage(searchToId, '半角数字で入力してください。');
    }
    // 半角数字10文字以内のチェック
    if (this.utilityService.numCommaDel(searchToId.value).length > 10) {
      searchToId.classList.add('gesecond-error');
    }
    if (this.utilityService.numCommaDel(searchFromId.value).length > 10) {
      searchFromId.classList.add('gesecond-error');
    }
    if (
      this.utilityService.numCommaDel(searchToId.value).length > 10 ||
      this.utilityService.numCommaDel(searchFromId.value).length > 10
    ) {
      this.setErrorMessage(searchToId, '半角数字10文字以内で入力ください。');
    }
    // 金額From<Toのチェック
    if (searchFromId.value != '' && searchToId.value != '') {
      if (
        parseInt(this.utilityService.numCommaDel(searchFromId.value)) >
        parseInt(this.utilityService.numCommaDel(searchToId.value))
      ) {
        searchFromId.classList.add('gesecond-error');
        searchToId.classList.add('gesecond-error');
        searchFromId.parentElement?.insertAdjacentHTML(
          'beforeend',
          '<p class="gesecond-error" style="clear:both;">範囲指定が間違っています。<br/>修正してください。</p>',
        );
      }
    }
  }

  orderfileFlagChange(event: Event) {
    let orderfileFlag = String(event);
    if (orderfileFlag == '1') {
      const orderfileInput = document.querySelector('ul.orderfileInput') as HTMLUListElement;
      orderfileInput.style.display = '';
    } else {
      const orderfileInput = document.querySelector('ul.orderfileInput') as HTMLUListElement;
      orderfileInput.style.display = 'none';

      const issueymdFr = document.getElementById('issueymdFr') as HTMLInputElement;
      issueymdFr.placeholder = '';
      const issueymdTo = document.getElementById('issueymdTo') as HTMLInputElement;
      issueymdTo.placeholder = '';
      const orderfileAmountFrom = document.getElementById(
        'orderfileAmountFrom',
      ) as HTMLInputElement;
      orderfileAmountFrom.placeholder = '';
      const orderfileAmountTo = document.getElementById('orderfileAmountTo') as HTMLInputElement;
      orderfileAmountTo.placeholder = '';
      // メンテナンス業務手数料
      const mf_subtotalFrom = document.getElementById('mf_subtotalFrom') as HTMLInputElement;
      mf_subtotalFrom.placeholder = '';
      const mf_subtotalTo = document.getElementById('mf_subtotalTo') as HTMLInputElement;
      mf_subtotalTo.placeholder = '';
      // 手数料
      const hdl_subtotalFrom = document.getElementById('hdl_subtotalFrom') as HTMLInputElement;
      hdl_subtotalFrom.placeholder = '';
      const hdl_subtotalTo = document.getElementById('hdl_subtotalTo') as HTMLInputElement;
      hdl_subtotalTo.placeholder = '';
      // 他請求
      const cxl_subtotalFrom = document.getElementById('cxl_subtotalFrom') as HTMLInputElement;
      cxl_subtotalFrom.placeholder = '';
      const cxl_subtotalTo = document.getElementById('cxl_subtotalTo') as HTMLInputElement;
      cxl_subtotalTo.placeholder = '';
    }
  }
}
