import { ChangeDetectorRef, Component, inject, OnInit, signal,  AfterViewInit, PLATFORM_ID, NgZone} from '@angular/core';
import { Title } from '@angular/platform-browser';
import { FormsModule } from "@angular/forms";
import { CommonModule, DOCUMENT, isPlatformBrowser } from "@angular/common";
import { showErrorMessage } from "../show-error-message/show-error-message";
import { UtilityService } from "../../common/utility-service";
import { IncludeSearchHeader } from '../include-search-header/include-search-header';
import { IncludeSearchFooter } from '../include-search-footer/include-search-footer';
import { BusinessMessages, SearchCommonForm } from '../../model';
import { A006ApiService, PageEvent } from '../../service/a006-api-service';
import { GoogleAnalyticsService } from '../../service/google-analytics-service';
import { firstValueFrom } from 'rxjs';
import { AuthStore } from '../../store/auth.store';
import { Router } from '@angular/router';
import { CdkAccordionModule } from '@angular/cdk/accordion';
import { IncludeHeaderNew } from '../include-header-new/include-header-new';
import { IncludeFooterNew } from '../include-footer-new/include-footer-new';
import { getErrorMessage } from '../../constants/error.message';

@Component({
  imports: [
    FormsModule,
    CommonModule,
    showErrorMessage,
    IncludeSearchHeader,
    IncludeSearchFooter,
    CdkAccordionModule,
    IncludeHeaderNew,
    IncludeFooterNew,
  ],
  selector: 'app-a006',
  standalone: true,
  templateUrl: './a006.html',
  styleUrl: './a006.scss',
})
export class A006 implements OnInit,AfterViewInit {
  constructor(
    private cdr: ChangeDetectorRef,
    private readonly router: Router,
  ) {}

  private readonly title = inject(Title);
  readonly authStore = inject(AuthStore);
  readonly utilityService = inject(UtilityService);
  readonly a006ApiService = inject(A006ApiService);
  readonly googleAnalyticsService = inject(GoogleAnalyticsService);

  private readonly item_bgcolor_checked = '#e7f2ff';
  private readonly item_bgcolor_unchecked = '#ffffff';

  // calendar start
  private document = inject(DOCUMENT);
  private platformId = inject(PLATFORM_ID);
  private ngZone = inject(NgZone);
  scripts = [
    'assets/zapatec/utils/tooltips.js',
    'assets/zapatec/src/calendar.js',
    'assets/zapatec/lang/calendar-en.js',
    'assets/zapatec/src/calendar-setup.js',
  ];

  private loadScriptSequentially(urls: string[]): Promise<void> {
    if((window as any)['Zapatec']?.['Calendar']){
      return Promise.resolve();
    }

    return urls.reduce<Promise<void>>((promise, url) => {
      return promise.then(
        () =>
          new Promise<void>((resolve, reject) => {
            const scriptElement = this.document.createElement('script');
            scriptElement.src = url;
            scriptElement.async = false;
            scriptElement.onload = () => resolve();
            scriptElement.onerror = () => reject(new Error('false'));
            this.document.body.appendChild(scriptElement);
          }),
      );
    }, Promise.resolve<void>(undefined));
  }

  ngAfterViewInit(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    this.ngZone.runOutsideAngular(() => {
      setTimeout(() => {
        this.loadScriptSequentially(this.scripts).then(() => {
          (window as any).Zapatec.Calendar.setup({
            inputField: 'issueymdFr',
            button: 'issueymdFrImg',
            ifFormat: '%Y/%m/%d',
            fixedMirrorParent: document.body,
          });
          (window as any).Zapatec.Calendar.setup({
            inputField: 'issueymdTo',
            button: 'issueymdToImg',
            ifFormat: '%Y/%m/%d',
            fixedMirrorParent: document.body,
          });
        });
      }, 0);
    });
  }
  // calendar end

  a006RequestDto: any = {
    a006Dto: {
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
      mfSubtotalFrom: '',
      mfSubtotalTo: '',
      hdlSubtotalFrom: '',
      hdlSubtotalTo: '',
      cxlSubtotalFrom: '',
      cxlSubtotalTo: '',
      contractState: '',
      storeDigitalorderfileFlag: '',
    },
    kanryoNengetsuCollectionSelect: [],
    knjTdkanjiCollectionSelect: [],
    stateListCollectionSelect: [],
    storeListCollectionSelect: [],
    digitalcontractListCollectionSelect: [],
    digitalorderfileListCollectionSelect: [],
    a026Dto01: {},
    a027Dto01: {},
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

  errors: BusinessMessages[] = [];
  errorsANKKENTELNO: BusinessMessages[] = [];

  allowMultiple: boolean = true;

  pageInfo: PageEvent = { num: 0, btnNm: '' };
  currentPage: number = 1;
  totalCount: number = 0;

  // ページ情報初期設定
  initPageData() {
    this.pageInfo.num = 1;
    this.pageInfo.btnNm = '';
    this.currentPage = 1;
    this.pageChange = {
      pageCountNum: 0,
      minPageNum: 0,
      maxPageNum: 0,
      maxPageCount: 0,
      pagesCount: 0,
    };
  }

  ngOnInit(): void {
    this.init();
  }

  // 初期化
  async init() {
    this.loading = true;
    try {
      this.a006RequestDto.loginInfo = this.authStore.user();
      this.a006RequestDto.a006Dto.kanryoNengetsu = '1';
      this.a006RequestDto.a006Dto.digitalcontractFlag = '9';
      this.a006RequestDto.a006Dto.digitalorderfileFlag = '9';
      this.a006RequestDto.maxRows = 10;
      this.a006ResponseInfo = await firstValueFrom(this.a006ApiService.doInit(this.a006RequestDto));
      const nextPage = this.a006ResponseInfo.nextPage;
      if (nextPage == 'GlobalError') {
        this.router.navigate(['GlobalError'], {
          queryParams: { errorCode: this.a006ResponseInfo.errorKbn },
        });
      } else if (nextPage == 'A006') {
        this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
        this.initView();
      }
    } catch (error) {
      this.router.navigate(['GlobalError']);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

  historySearch() {
    // エラー表示を削除
    document
      .querySelectorAll<HTMLElement>('.gesecond-history-quotation-area p.gesecond-error')
      .forEach((el) => {
        el.remove();
      });
    document.querySelectorAll<HTMLElement>('.gesecond-error').forEach((el) => {
      el.classList.remove('gesecond-error');
    });

    // 半角カナ
    let contractorNameVal = (document.getElementById('contractorNameVal') as HTMLInputElement)
      .value;
    // 承認番号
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
        this.utilityService.setErrorMessage(el, getErrorMessage('ERR639'));
      }
    } else if (contractorNameVal !== '' && !this.utilityService.chkDoubleByte(contractorNameVal)) {
      if (el) {
        el.classList.add('gesecond-error');
        this.utilityService.setErrorMessage(el, getErrorMessage('ERR518'));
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
      if (el) this.utilityService.setErrorMessage(el, getErrorMessage('ERR632'));
    }

    // 10桁の半角数字判定 (入力がある場合のみバリデート)
    if (recognitionNumVal == '' || recognitionNumVal == '半角数字10桁') {
    } else if (!recognitionNumVal.match(/^[0-9]+$/)) {
      const el = document.getElementById('recognitionNum');
      if (el) {
        el.classList.add('gesecond-error');
        this.utilityService.setErrorMessage(el, getErrorMessage('ERR634'));
      }
    } else if (recognitionNumVal.length != 10) {
      const el = document.getElementById('recognitionNum');
      if (el) {
        el.classList.add('gesecond-error');
        this.utilityService.setErrorMessage(el, getErrorMessage('ERR634'));
      }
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
    const mfSubtotalFrom = document.getElementById('mfSubtotalFrom') as HTMLInputElement;
    const mfSubtotalTo = document.getElementById('mfSubtotalTo') as HTMLInputElement;
    if (mfSubtotalFrom && mfSubtotalTo) this.chkMoney(mfSubtotalFrom, mfSubtotalTo);
    // 手数料をチェック
    const hdlSubtotalFrom = document.getElementById('hdlSubtotalFrom') as HTMLInputElement;
    const hdlSubtotalTo = document.getElementById('hdlSubtotalTo') as HTMLInputElement;
    if (hdlSubtotalFrom && hdlSubtotalTo) this.chkMoney(hdlSubtotalFrom, hdlSubtotalTo);
    // 他請求をチェック
    const cxlSubtotalFrom = document.getElementById('cxlSubtotalFrom') as HTMLInputElement;
    const cxlSubtotalTo = document.getElementById('cxlSubtotalTo') as HTMLInputElement;
    if (cxlSubtotalFrom && cxlSubtotalTo) this.chkMoney(cxlSubtotalFrom, cxlSubtotalTo);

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
      this.initPageData();
      this.search();
    }
  }

  private async search() {
    this.loading = true;
    try {
      this.a006RequestDto.a006Dto.kensakuKeiyakusyaName = this.utilityService.fnConvertForSearch(
        this.utilityService.nullToEmpty(this.a006RequestDto.kensakuKeiyakusyaName),
      );
      this.a006RequestDto.searchPage = this.currentPage;
      this.a006RequestDto.previousResponse = this.a006ResponseDto;
      this.a006RequestDto.isContractFlg = '1';
      this.a006ResponseInfo = await firstValueFrom(
        this.a006ApiService.doSearch(this.a006RequestDto),
      );
      this.errors = [];
      this.errorsANKKENTELNO = [];
      const nextPage = this.a006ResponseInfo.nextPage;
      if (nextPage == 'A006') {
        this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
        this.totalCount = this.a006ResponseDto.itemsCount;
        this.pageChange = this.utilityService.setPageData(
          this.pageInfo.btnNm,
          this.totalCount,
          this.currentPage,
          this.a006RequestDto.maxRows,
          this.pageChange,
        );
      } else if (nextPage == 'ng') {
        this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
        this.a006ResponseInfo.businessMessages.forEach((error: BusinessMessages) => {
          if (error.errorKey == '') {
            this.errors.push(error);
          } else {
            this.errorsANKKENTELNO.push(error);
          }
        });
      } else if (nextPage == 'GlobalError') {
        this.router.navigate(['GlobalError'], {
          queryParams: { errorCode: this.a006ResponseInfo.errorKbn },
        });
      } else {
        await this.router.navigate([nextPage]);
      }
    } catch (error) {
      this.router.navigate(['GlobalError']);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

  maxRowsChange() {
    const el = document.getElementById('selectSearchResults') as HTMLSelectElement | null;
    if (!el) return;
    this.a006RequestDto.maxRows = Number(el.value);
    this.historySearch();
  }

  pageChangeOutput(event: any) {
    this.pageInfo = event;
    this.currentPage = this.pageInfo.num;
    this.search();
  }

  initView() {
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

    if (
      navigator.userAgent.indexOf('MSIE 8.0') > 0 ||
      navigator.userAgent.indexOf('MSIE 9.0') > 0
    ) {
      const issueymdFr = document.getElementById('issueymdFr') as HTMLInputElement;
      if (issueymdFr) {
        this.utilityService.changeColor(issueymdFr);
        this.utilityService.changToHolder(issueymdFr);
        issueymdFr?.addEventListener('focus', () => {
          if (issueymdFr.placeholder == '') {
            issueymdFr.placeholder = 'YYYY/MM/DD';
            issueymdFr.style.color = '#b2b2b2';
            this.utilityService.changeColor(issueymdFr);
          }
        });
        issueymdFr?.addEventListener('blur', () => {
          if (issueymdFr.placeholder == '') {
            this.utilityService.changeColor(issueymdFr);
          }
        });
      }
      const issueymdTo = document.getElementById('issueymdTo') as HTMLInputElement;
      if (issueymdTo) {
        this.utilityService.changeColor(issueymdTo);
        this.utilityService.changToHolder(issueymdTo);
        issueymdTo?.addEventListener('focus', () => {
          if (issueymdTo.placeholder == '') {
            issueymdTo.placeholder = 'YYYY/MM/DD';
            issueymdTo.style.color = '#b2b2b2';
            this.utilityService.changeColor(issueymdTo);
          }
        });
        issueymdTo?.addEventListener('blur', () => {
          if (issueymdTo.placeholder == '') {
            this.utilityService.changeColor(issueymdTo);
          }
        });
      }
    } else {
      const issueymdFr = document.getElementById('issueymdFr') as HTMLInputElement;
      if (issueymdFr) issueymdFr.placeholder = 'YYYY/MM/DD';
      const issueymdTo = document.getElementById('issueymdTo') as HTMLInputElement;
      if (issueymdTo) issueymdTo.placeholder = 'YYYY/MM/DD';
    }

    const orderfileAmountFrom = document.getElementById('orderfileAmountFrom') as HTMLInputElement;
    if (orderfileAmountFrom) orderfileAmountFrom.blur;
    const orderfileAmountTo = document.getElementById('orderfileAmountTo') as HTMLInputElement;
    if (orderfileAmountTo) orderfileAmountTo.blur;
    // メンテナンス業務手数料
    const mfSubtotalFrom = document.getElementById('mfSubtotalFrom') as HTMLInputElement;
    if (mfSubtotalFrom) mfSubtotalFrom.blur;
    const mfSubtotalTo = document.getElementById('mfSubtotalTo') as HTMLInputElement;
    if (mfSubtotalTo) mfSubtotalTo.blur;
    // 手数料
    const hdlSubtotalFrom = document.getElementById('hdlSubtotalFrom') as HTMLInputElement;
    if (hdlSubtotalFrom) hdlSubtotalFrom.blur;
    const hdlSubtotalTo = document.getElementById('hdlSubtotalTo') as HTMLInputElement;
    if (hdlSubtotalTo) hdlSubtotalTo.blur;
    // 他請求
    const cxlSubtotalFrom = document.getElementById('cxlSubtotalFrom') as HTMLInputElement;
    if (cxlSubtotalFrom) cxlSubtotalFrom.blur;
    const cxlSubtotalTo = document.getElementById('cxlSubtotalTo') as HTMLInputElement;
    if (cxlSubtotalTo) cxlSubtotalTo.blur;
    this.onStateChange();
    this.storeChange();
    this.orderfileFlagChange();
  }

  readonly stateMsgShow = signal(true);

  onStateChange() {
    if (this.a006RequestDto.a006Dto.contractState == '64') {
      this.stateMsgShow.set(false);
    } else {
      this.stateMsgShow.set(true);
    }
  }

  /** popup閉じるボタン */
  popupClose() {
    const popupBox = document.getElementById('popupBox');
    if (popupBox) {
      popupBox.style.display = 'none';
    }
    document.getElementById('popup-wrapper')?.remove();
  }

  popupOpen() {
    this.utilityService.popupWrapper();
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

  OpenFileWindow(ankTyumonNo: string) {
    // TODO
  }

  async DownloadOrderFile(ankTyumonNo: string) {
    this.loading = true;
    try {
      this.a006RequestDto.loginInfo = this.authStore.user();
      this.a006RequestDto.previousResponse = this.a006ResponseDto;
      this.a006ResponseInfo = await firstValueFrom(
        this.a006ApiService.doGetDigitalorderfileId(this.a006RequestDto),
      );
      this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
      const state = this.a006ResponseDto.state;
      if (state) {
        const digitalorderfileId = this.a006ResponseDto.digitalorderfileId;
        //await firstValueFrom(this.a039ApiService.doChumonSyoDownload(digitalorderfileId)); // TODO
      } else {
        this.a006ResponseInfo.businessMessages.forEach((el: BusinessMessages) => alert(el.message));
      }
    } catch (error) {
      this.router.navigate(['GlobalError']);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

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
          '<span class="gesecond-error" style="margin-left:35px;font-size: 87.5%; color:#cc0000;">' +
          getErrorMessage('ERR628') +
          '</span>';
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

  readonly orderfileShow = signal(false);

  storeChange() {
    if (this.a006RequestDto.selectedSplCd == 'ALL') {
      this.a006RequestDto.a006Dto.storeDigitalorderfileFlag = '1';
      if (this.orderfileShow() == true) {
        this.a006RequestDto.a006Dto.digitalorderfileFlag = '9';
        this.orderfileShow.set(false);
      }
    } else {
      this.getOrderFileFlag();
    }
  }

  async getOrderFileFlag() {
    try {
      this.a006RequestDto.searchStoreCD = this.a006RequestDto.selectedSplCd;
      this.a006RequestDto.previousResponse = this.a006ResponseDto;
      this.a006ResponseInfo = await firstValueFrom(
        this.a006ApiService.doGetOrderFileFlag(this.a006RequestDto),
      );
      this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
      if (this.a006ResponseDto.orderFileFlag == '1') {
        this.a006RequestDto.a006Dto.storeDigitalorderfileFlag = '1';
        if (this.orderfileShow()) {
          this.a006RequestDto.a006Dto.digitalorderfileFlag = '9';
          this.orderfileShow.set(false);
        }
      } else {
        this.a006RequestDto.a006Dto.storeDigitalorderfileFlag = '0';
        if (!this.orderfileShow()) {
          this.a006RequestDto.a006Dto.digitalorderfileFlag = '0';
          this.orderfileShow.set(true);
          this.orderfileInputShow.set(true);
        }
      }
    } catch (error) {
      this.router.navigate(['GlobalError']);
    } finally {
      this.cdr.markForCheck();
    }
  }

  async sinkiMosikomi(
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
    try {
      this.a006RequestDto.cuspayNo = cuspayNo;
      this.a006RequestDto.cuspayDepNo = department_code;
      this.a006RequestDto.mowuSikomiKbSelect = mowuSikomiKbSelect;
      this.a006RequestDto.previousResponse = this.a006ResponseDto;
      this.a006ResponseInfo = await firstValueFrom(
        this.a006ApiService.doSinkiMosikomi(this.a006RequestDto),
      );
      this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
      const nextPage = this.a006ResponseInfo.nextPage;
      const state = this.a006ResponseDto.state;
      if (!state) {
        if (
          this.a006ResponseDto.msgflg === '' ||
          this.a006ResponseDto.msgflg === undefined
        ) {
          this.a006ResponseInfo.businessMessages.forEach((el: BusinessMessages) =>
            alert(el.message),
          );
        } else {
          const el = document.getElementById(keiyakuId) as HTMLElement;
          if (el) {
            el.classList.add('gesecond-error');

            const panels: HTMLElement[] = [];
            let p: HTMLElement | null = el.parentElement;
            while (p) {
              if (p.classList.contains('gesecond-basic-panel-A01')) {
                panels.push(p);
              }
              p = p.parentElement;
            }

            for (const panel of panels) {
              const msgP = document.createElement('p');
              msgP.className = 'gesecond-error';
              msgP.style.fontSize = '87.5%';
              msgP.style.paddingLeft = '15px';
              msgP.textContent = this.a006ResponseInfo.businessMessages[0].message;
              panel.insertBefore(msgP, panel.firstChild);
            }
          }
        }
      } else {
        this.a006RequestDto.sinkiFlg = '1';
        this.a006RequestDto.a026Dto01.ankUkehou = mosikomiFlg;
        this.a006RequestDto.a027Dto01.typeSelect = typeSelect;
        this.a006RequestDto.a027Dto01.acc_cd = cuspayNo;
        this.a006RequestDto.a027Dto01.departmentCode = department_code;
        this.a006RequestDto.a027Dto01.mowuSikomiKbSelect = mowuSikomiKbSelect;
        this.a006RequestDto.a027Dto01.gukeiyakuNo = keiyakuNo.split('(')[0];
        this.router.navigate([nextPage], {
          queryParams: {
            ankUkehou: this.a006RequestDto.a026Dto01.ankUkehou,
            sinkiFlg: this.a006RequestDto.sinkiFlg,
          },
        });
      }
    } catch (error) {
      this.router.navigate(['GlobalError']);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

  doSubmit() {
    this.csvDownload();
  }

  async csvDownload() {
    if (Number(this.a006ResponseDto.itemsCount) >= 1500) {
      alert(getErrorMessage('MSG023'));
    }
    this.loading = true;
    try {
      this.a006RequestDto.a006Dto.kensakuKeiyakusyaName = this.utilityService.fnConvertForSearch(
        this.utilityService.nullToEmpty(this.a006RequestDto.kensakuKeiyakusyaName),
      );
      this.a006RequestDto.previousResponse = this.a006ResponseDto;
      this.a006ResponseInfo = await firstValueFrom(this.a006ApiService.doDwn(this.a006RequestDto));
      const nextPage = this.a006ResponseInfo.nextPage;
      if (nextPage == 'A006') {
        this.errors = [];
        await this.downloadCsvFile();
      } else if (nextPage == 'GlobalError') {
        this.router.navigate(['GlobalError'], {
          queryParams: { errorCode: this.a006ResponseInfo.errorKbn },
        });
      } else {
        await this.router.navigate([nextPage]);
      }
    } catch (error) {
      this.router.navigate(['GlobalError']);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

  private async downloadCsvFile() {
    this.a006RequestDto.previousResponse = this.a006ResponseDto;
    const res = await firstValueFrom(this.a006ApiService.exportCsv(this.a006RequestDto));
    const blob = res.body!;
    const fileName = this.utilityService.resolveFileName(
      res.headers.get('Content-Disposition'),
      'Keiyaku.csv',
    );
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = fileName;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
  }

  private chkorderfileIssueDate() {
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
          '<p class="gesecond-error" style="clear:both;">' + getErrorMessage('ERR635') + '</p>',
        );
      }
    }
  }

  private chkorderfileAmount() {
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
      this.utilityService.setErrorMessage(orderfileAmountTo, getErrorMessage('ERR632'));
    }
    if (this.utilityService.numCommaDel(orderfileAmountFrom.value).length > 10) {
      //半角数字10文字以内で入力ください。
      const el = document.getElementById('orderfileAmountFrom');
      orderfileAmountFrom.classList.add('gesecond-error');
    }
    if (this.utilityService.numCommaDel(orderfileAmountTo.value).length > 10) {
      //半角数字10文字以内で入力ください。
      orderfileAmountTo.classList.add('gesecond-error');
    }
    if (
      this.utilityService.numCommaDel(orderfileAmountTo.value).length > 10 ||
      this.utilityService.numCommaDel(orderfileAmountFrom.value).length > 10
    ) {
      this.utilityService.setErrorMessage(orderfileAmountTo, getErrorMessage('ERR633'));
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
          '<p class="gesecond-error" style="clear:both;">' + getErrorMessage('ERR636') + '</p>',
        );
      }
    }
  }

  private chkMoney(searchFromId: HTMLInputElement, searchToId: HTMLInputElement) {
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
      this.utilityService.setErrorMessage(searchToId, getErrorMessage('ERR632'));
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
      this.utilityService.setErrorMessage(searchToId, getErrorMessage('ERR633'));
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
          '<p class="gesecond-error" style="clear:both;">' + getErrorMessage('ERR637') + '</p>',
        );
      }
    }
  }

  readonly orderfileInputShow = signal(true);

  orderfileFlagChange() {
    if (this.a006RequestDto.a006Dto.digitalorderfileFlag == '1') {
      this.orderfileInputShow.set(false);
    } else {
      this.orderfileInputShow.set(true);

      const issueymdFr = document.getElementById('issueymdFr') as HTMLInputElement;
      if (issueymdFr) issueymdFr.value = '';
      const issueymdTo = document.getElementById('issueymdTo') as HTMLInputElement;
      if (issueymdTo) issueymdTo.value = '';
      const orderfileAmountFrom = document.getElementById(
        'orderfileAmountFrom',
      ) as HTMLInputElement;
      if (orderfileAmountFrom) orderfileAmountFrom.value = '';
      const orderfileAmountTo = document.getElementById('orderfileAmountTo') as HTMLInputElement;
      if (orderfileAmountTo) orderfileAmountTo.value = '';
      // メンテナンス業務手数料
      const mfSubtotalFrom = document.getElementById('mfSubtotalFrom') as HTMLInputElement;
      if (mfSubtotalFrom) mfSubtotalFrom.value = '';
      const mfSubtotalTo = document.getElementById('mfSubtotalTo') as HTMLInputElement;
      if (mfSubtotalTo) mfSubtotalTo.value = '';
      // 手数料
      const hdlSubtotalFrom = document.getElementById('hdlSubtotalFrom') as HTMLInputElement;
      if (hdlSubtotalFrom) hdlSubtotalFrom.value = '';
      const hdlSubtotalTo = document.getElementById('hdlSubtotalTo') as HTMLInputElement;
      if (hdlSubtotalTo) hdlSubtotalTo.value = '';
      // 他請求
      const cxlSubtotalFrom = document.getElementById('cxlSubtotalFrom') as HTMLInputElement;
      if (cxlSubtotalFrom) cxlSubtotalFrom.value = '';
      const cxlSubtotalTo = document.getElementById('cxlSubtotalTo') as HTMLInputElement;
      if (cxlSubtotalTo) cxlSubtotalTo.value = '';
    }
  }
}
