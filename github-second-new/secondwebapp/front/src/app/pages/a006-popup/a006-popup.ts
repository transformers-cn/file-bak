import { ChangeDetectorRef, Component, TemplateRef, ViewChild, inject, OnInit, signal, Injector, Optional, Inject} from '@angular/core';
import { FormsModule } from "@angular/forms";
import { CommonModule } from "@angular/common";
import { IncludeHeaderNew3 } from '../include-header-new3/include-header-new3';
import { IncludeSearchHeader } from '../include-search-header/include-search-header';
import { IncludeFooterNew3 } from '../include-footer-new3/include-footer-new3';
import { showErrorMessage } from "../show-error-message/show-error-message";
import { UtilityService } from "../../common/utility-service";
import { ElementRef } from '@angular/core';
import { CdkAccordionModule } from '@angular/cdk/accordion'
import { A006ApiService, PageEvent } from '../../service/a006-api-service';
import { firstValueFrom } from "rxjs";
import { Dialog, DialogRef } from '@angular/cdk/dialog';
import { createDragRef } from '@angular/cdk/drag-drop';
import { GlobalStore } from '../../store/global.store';
import { BusinessMessages, SearchCommonForm } from '../../model';
import { GoogleAnalyticsService } from '../../service/google-analytics-service';
import { AuthStore } from '../../store/auth.store';
import { Router } from '@angular/router';
import { getErrorMessage } from '../../constants/error.message';
import { POP_DATA, POP_CLOSE_CALLBACK, PopData, PopResult } from '../angularCDKOverlay-popup/pop-token';
import { IncludeSearchFooter } from '../include-search-footer/include-search-footer';
import { GlobalError } from '../global-error/global-error';

@Component({
  imports: [
    IncludeHeaderNew3,
    IncludeSearchHeader,
    IncludeFooterNew3,
    FormsModule,
    CdkAccordionModule,
    CommonModule,
    // CdkDrag,
    showErrorMessage,
    IncludeSearchFooter,
    GlobalError,
  ],
  selector: 'app-a006-popup',
  styleUrl: './a006-popup.scss',
  templateUrl: './a006-popup.html',
  // standalone: true
})
export class A006Popup implements OnInit {
  constructor(
    private cdr: ChangeDetectorRef,
    private readonly router: Router,
    @Optional() @Inject(POP_DATA) public data: PopData | null,
    @Optional() @Inject(POP_CLOSE_CALLBACK) private closeCallback?: (r: PopResult) => void,
  ) {}

  readonly authStore = inject(AuthStore);
  readonly utilityService = inject(UtilityService);
  readonly a006ApiService = inject(A006ApiService);
  readonly googleAnalyticsService = inject(GoogleAnalyticsService);
  private injector = inject(Injector);

  private readonly item_bgcolor_checked = '#e7f2ff';
  private readonly item_bgcolor_unchecked = '#ffffff';

  a006RequestDto: any = {
    a006Dto: {
      knjKenkeinam: '',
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
  a006ResponseDto: any = {
    a006Dto: {},
  };

  pageChange: SearchCommonForm = {
    pageCountNum: 0, // 検索ページ
    minPageNum: 0, // 検索ページ(MIN)
    maxPageNum: 0, // 検索ページ(MAX)
    maxPageCount: 0, // ページ(MAX)
    pagesCount: 0, // 総ページ数
  };

  yoshikiflg: string = '';

  loading: boolean = false;

  errors: BusinessMessages[] = [];
  errorsANKKENTELNO: BusinessMessages[] = [];
  readonly globalErrorShow = signal(false);
  errorCode: string = '';

  allowMultiple: boolean = true;

  // pop start
  @ViewChild('popupTpl') popupTpl!: TemplateRef<unknown>;

  private dialog = inject(Dialog);
  private dialogRef?: DialogRef;

  popupClose() {
    this.dialogRef?.close();
  }
  // pop end

  readonly globalStore = inject(GlobalStore);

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
  inputValue: any;

  close(action: PopResult['action']) {
    this.closeCallback?.({ action, payload: this.inputValue });
  }

  async setModalDrag(elementRef: ElementRef, className: string) {
    const dom = elementRef.nativeElement.parentElement;
    const dragModal = createDragRef(this.injector, dom);
    const title = dom.querySelector(className);
    dragModal.withHandles([title]);
  }

  // 初期化
  async init() {
    this.loading = true;
    try {
      this.a006RequestDto.searchHojin = this.data?.requestDto?.a006Dto?.knjKenkeinam;
      // ankTelno1
      this.a006RequestDto.searchDenwa1 = this.data?.requestDto?.a006Dto?.ankTelno1;
      // ankTelno2
      this.a006RequestDto.searchDenwa2 = this.data?.requestDto?.a006Dto?.ankTelno2;
      // ankTelno3
      this.a006RequestDto.searchDenwa3 = this.data?.requestDto?.a006Dto?.ankTelno3;
      this.a006RequestDto.isContractFlg = this.data?.requestDto?.a006Dto?.isContractFlg;
      this.a006RequestDto.mowuSikomiKbSelect = this.data?.requestDto?.a006Dto?.mowuSikomiKbSelect;
      this.a006RequestDto.loginInfo = this.authStore.user();
      this.a006RequestDto.searchPage = 1;
      this.a006RequestDto.maxRows = 10;
      this.initPageData();
      this.a006ResponseInfo = await firstValueFrom(
        this.a006ApiService.doPopupInit(this.a006RequestDto),
      );
      this.errors = [];
      this.errorsANKKENTELNO = [];
      const nextPage = this.a006ResponseInfo.nextPage;
      if (nextPage == 'GlobalError') {
        this.errorCode = this.a006ResponseInfo.errorKbn;
        this.globalErrorShow.set(true);
      } else if (nextPage == 'A006Popup') {
        this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
        this.a006RequestDto.a006Dto = this.a006ResponseDto.a006Dto;
        this.a006RequestDto.knjKenkeinam = this.a006RequestDto.a006Dto.knjKenkeinam;
        this.totalCount = this.a006ResponseDto.itemsCount;
        this.pageChange = this.utilityService.setPageData(
          this.pageInfo.btnNm,
          this.totalCount,
          this.currentPage,
          this.a006RequestDto.maxRows,
          this.pageChange,
        );
        this.initView();
      } else if (nextPage == 'ng') {
        this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
        this.a006RequestDto.a006Dto = this.a006ResponseDto.a006Dto;
        this.a006RequestDto.knjKenkeinam = this.a006RequestDto.a006Dto.knjKenkeinam;
        this.initView();
        this.a006ResponseInfo.businessMessages.forEach((error: BusinessMessages) => {
          if (error.errorKey == '') {
            this.errors.push(error);
          } else {
            this.errorsANKKENTELNO.push(error);
          }
        });
      }
    } catch (error) {
      this.globalErrorShow.set(true);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

  historyshow() {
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

    if (
      document.querySelectorAll<HTMLElement>('.gesecond-history-quotation-area p.gesecond-error')
        .length > 0
    ) {
      return;
    } else {
      this.initPageData();
      this.search();
    }
  }

  private async search() {
    this.loading = true;
    try {
      this.a006RequestDto.a006Dto.knjKenkeinam = this.utilityService.fnConvertForSearch(
        this.utilityService.nullToEmpty(this.a006RequestDto.knjKenkeinam),
      );
      this.a006RequestDto.searchPage = this.currentPage;
      this.a006RequestDto.previousResponse = this.a006ResponseDto;
      this.a006ResponseInfo = await firstValueFrom(
        this.a006ApiService.doPopupSearch(this.a006RequestDto),
      );
      this.errors = [];
      this.errorsANKKENTELNO = [];
      const nextPage = this.a006ResponseInfo.nextPage;
      if (nextPage == 'A006Popup') {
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
        this.errorCode = this.a006ResponseInfo.errorKbn;
        this.globalErrorShow.set(true);
      } else {
        await this.router.navigate([nextPage]);
      }
    } catch (error) {
      this.globalErrorShow.set(true);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }

  maxRowsChange() {
    const el = document.getElementById('selectSearchResults') as HTMLSelectElement | null;
    if (!el) return;
    this.a006RequestDto.maxRows = Number(el.value);
    this.historyshow();
  }

  pageChangeOutput(event: any) {
    this.pageInfo = event;
    this.currentPage = this.pageInfo.num;
    this.search();
  }

  initView() {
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
    this.onStateChange();
  }

  readonly stateMsgShow = signal(true);

  onStateChange() {
    if (this.a006RequestDto.a006Dto.contractState == '64') {
      this.stateMsgShow.set(false);
    } else {
      this.stateMsgShow.set(true);
    }
  }

  popupOpen() {
    this.dialogRef = this.dialog.open(this.popupTpl, {
      width: '400px',
      panelClass: 'custom-dialog-panel',
      disableClose: true,
    });

    setTimeout(() => {
      document.querySelectorAll<HTMLElement>('.cdk-overlay-backdrop-showing').forEach((el) => {
        el.style.backgroundColor = '#ffffffcc';
      });
      // 表示したエラーメッセージを削除
      document
        .querySelectorAll<HTMLElement>('#popupErrMsg span.gesecond-error')
        .forEach((el) => el.remove());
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
    }, 0);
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
      this.globalErrorShow.set(true);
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
      this.popupClose();
    }
  }

  async citation(
    cuspayNo: string,
    cuspayDepNo: string,
    keiyakuId: string,
    keiyakuNo: string,
    ankKohokbn: string,
  ) {
    document
      .querySelectorAll<HTMLElement>('.gesecond-basic-panel-A01 p.gesecond-error')
      .forEach((el) => {
        el.remove();
      });
    this.googleAnalyticsService.sendEvents(
      'geEventCommon',
      '「引用」ボタンを押下,契約番号' + keiyakuNo,
    );
    this.loading = true;
    try {
      this.a006RequestDto.cuspayNo = cuspayNo;
      this.a006RequestDto.cuspayDepNo = cuspayDepNo;
      this.a006RequestDto.mowuSikomiKbSelect = ankKohokbn;
      this.a006RequestDto.previousResponse = this.a006ResponseDto;
      this.a006ResponseInfo = await firstValueFrom(
        this.a006ApiService.doPopupCitation(this.a006RequestDto),
      );
      this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
      const nextPage = this.a006ResponseInfo.nextPage;
      const state = this.a006ResponseDto.state;
      if (!state) {
        if (
          this.a006ResponseDto.msgflg === '' ||
          this.a006ResponseDto.msgflg === undefined ||
          this.a006ResponseDto.msgflg === '2'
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
        // TO DO
        this.inputValue = {
          cuspayNo: cuspayNo,
          cuspayDepNo: cuspayDepNo,
          googleKyNo: keiyakuNo.split('(')[0],
        };
        console.log('this.inputValue', this.inputValue);
        this.close('confirm');
      }
    } catch (error) {
      this.globalErrorShow.set(true);
    } finally {
      this.loading = false;
      this.cdr.markForCheck();
    }
  }
}
