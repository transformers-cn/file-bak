import { ChangeDetectorRef, Component, TemplateRef, ViewChild, EventEmitter, inject, OnInit, Output , signal} from "@angular/core";
import { Title } from '@angular/platform-browser';
import { FormsModule } from "@angular/forms";
import { CommonModule } from "@angular/common";
import { IncludeHeaderNew3 } from '../include-header-new3/include-header-new3';
import { IncludeSearchHeader } from '../include-search-header/include-search-header';
import { IncludeSearchFooter } from '../include-search-footer/include-search-footer';
import { IncludeFooterNew3 } from '../include-footer-new3/include-footer-new3';
import { showErrorMessage } from "../show-error-message/show-error-message";
import { UtilityService } from "../../common/utility-service";
import { IncludeFooterNew } from "../include-footer-new/include-footer-new";
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';
import { ElementRef } from '@angular/core';
import { DragDrop } from '@angular/cdk/drag-drop'
// 詳しく見る start
import { CdkAccordionModule } from '@angular/cdk/accordion'
// 詳しく見る end
import { A006PopupApiService, A006PopupResponse } from "../../service/a006Popup-api-service";
import { firstValueFrom } from "rxjs";
// import { MatDialog } from '@angular/material/dialog';
// import { CdkDrag } from '@angular/cdk/drag-drop';
import { Dialog, DialogRef } from '@angular/cdk/dialog';
import { GlobalStore } from "../../store/global.store";
import { LoginResponseDto, SearchCommonForm } from '../../model';
import { A006ApiService,A006ResponseInfo,A006RequestDto,A026Dto01,A027Dto01,A006ResponseDto,CTSDto,A006Dto,A006SubDto } from '../../service/a006-api-service';
import { GoogleAnalyticsService } from '../../service/google-analytics-service';
import { AuthStore } from '../../store/auth.store';
import { Router } from '@angular/router';
interface SearchOption {
    mode: string;         // 検索区分
    // loginData: LoginResponseDto;
    // zipNumVal01: string;  // 郵便番号入力欄1
    // zipNumVal02: string;  // 郵便番号入力欄2
    // prefectural: string;  // 都道府県
    // municipality: string; // 市区町村
    // kazatuusyo: string;   // 大字通称
    // kazacyome: string;    // 字丁目
}
@Component({
  imports: [IncludeHeaderNew3,IncludeFooterNew,IncludeSearchHeader,IncludeSearchFooter,IncludeFooterNew3,
    FormsModule,CdkAccordionModule,
    CommonModule,
    // CdkDrag,
    showErrorMessage
  ],
  selector: 'app-a006-popup',
  styleUrl: './a006-popup.scss',
  templateUrl: './a006-popup.html',
  // standalone: true
})
export class A006Popup implements OnInit {
  private readonly title = inject(Title);
  readonly authStore = inject(AuthStore);
  readonly utilityService = inject(UtilityService);
  readonly a006ApiService = inject(A006ApiService);
  readonly googleAnalyticsService = inject(GoogleAnalyticsService);
  readonly a006PopupApiService = inject(A006PopupApiService);
  ngbActiveModal = inject(NgbActiveModal);

  a006RequestDto: any = {};
  a006ResponseInfo: any = {};
  a006ResponseDto: any = {};
  a027vo01: any = {};

  pageChange: SearchCommonForm = {
    pageCountNum: 0, // 検索ページ
    minPageNum: 0, // 検索ページ(MIN)
    maxPageNum: 0, // 検索ページ(MAX)
    maxPageCount: 0, // ページ(MAX)
    pagesCount: 0, // 総ページ数
  };

  yoshikiflg: string = '';

  storeListSize: string = '';

  loading: boolean = false;

  message: string = '';

  csvDisFlg: string = '';

  canUseTELMousikomi: string = '';

  private dragDrop = inject(DragDrop);
  
  constructor(private elementRef: ElementRef,private cdr: ChangeDetectorRef,
    private readonly router: Router,) { 
    setTimeout(() => {
      this.setModalDrag(elementRef, '.a006Pop-modal-header');
    }, 0);
  }

  // 契約者名カナ
  contractorNameVal = '';

  //"STA".equals(mode)
  mode: string = 'STA'; 

  allowMultiple: boolean = true;

// pop start
  @ViewChild('popupTpl') popupTpl!: TemplateRef<unknown>;

  private dialog = inject(Dialog);
  private dialogRef?: DialogRef;

  popupOpen() {
    this.dialogRef = this.dialog.open(this.popupTpl, {
      width: '400px',
      panelClass: 'custom-dialog-panel'
    });
  }
  closePopup() {
    this.dialogRef?.close();
  }
// pop end
  readonly globalStore = inject(GlobalStore);
  searchOption: SearchOption = {
    mode: '',
    // zipNumVal01: '',
    // zipNumVal02: '',
    // prefectural: '',
    // municipality: '',
    // kazatuusyo: '',
    // kazacyome: ''
  };

  ngOnInit(): void {
    this.title.setTitle('契約照会 | 三井住友ファイナンス＆リース SECOND PLUS');
    this.init();
  }


  // 契約者名カナblur
  async onblurContractorNameVal(contractorNameVal: HTMLInputElement) {
    this.contractorNameVal = await this.utilityService.hira2kata(contractorNameVal.value);
    this.contractorNameVal = await this.utilityService.spaceReplaceZen(contractorNameVal.value);
    this.contractorNameVal = await this.utilityService.byteToDoubleByte(contractorNameVal.value);
  }
  /**
   * 閉じるボタン
   * @param data データ
   */
  close() {
    console.log("close")
    this.ngbActiveModal.close('close');
  }

  async setModalDrag(elementRef: ElementRef, className: string){
    const dom = elementRef.nativeElement.parentElement;
    const dragModal = this.dragDrop.createDrag(dom);
    const title = dom.querySelector(className);
    dragModal.withHandles([title]);
  }

  setParamsForSearch() {
      return {
          mode: this.searchOption.mode,
          loginInfo: this.globalStore.loginData()!
          // ankZip: this.searchOption.zipNumVal01 + this.searchOption.zipNumVal02, 
          // knjtkkPm: this.toString(this.searchOption.prefectural), 
          // knjskkPm: this.toString(this.searchOption.municipality), 
          // kazatuusyoPm: this.toString(this.searchOption.kazatuusyo),
          // kazacyomePm: this.toString(this.searchOption.kazacyome)
      };
  }
      // ページ情報初期設定
    // initPageData() {
    //     this.pageInfo.num = 1;
    //     this.pageInfo.btnNm = '';
    //     this.currentPage = 1;
    //     this.minPageNum = 1;
    //     this.maxPageNum = this.minPageNum + this.btnCount;
    //     this.maxPageCount = this.maxPageNum;

    //     this.pageChange = {
    //         pageCountNum : this.currentPage,
    //         minPageNum : this.minPageNum,
    //         maxPageNum : this.maxPageNum,
    //         pagesCount : this.pagesCount,
    //         maxPageCount : this.maxPageCount
    //     }
    // }
  async init() {

    this.a006RequestDto.loginInfo = this.authStore.user();
    this.a006RequestDto.maxRows= 10;
    this.a006RequestDto.searchPage= 1;
    
    this.a006ResponseInfo = await firstValueFrom(this.a006PopupApiService.doInit(this.a006RequestDto));
    // console.log('a006ResponseInfo==========' + this.a006ResponseInfo); 
    // this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;

    const nextPage = this.a006ResponseInfo.nextPage;
    if (nextPage == 'GlobalError') {
      this.router.navigate(['GlobalError'], {
        queryParams: { errorCode: this.a006ResponseInfo.errorKbn },
      });
    } else if (nextPage == 'A006Popup') {
      if (this.a006ResponseInfo.a006ResponseDto)
        this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
        // this.a006RequestDto.storeListCollectionSelect =
        //   this.a006ResponseDto.storeListCollectionSelect;
    }
    this.setFlag();

    this.pageChange = {
        // pageCountNum : this.currentPage,
        // minPageNum : this.minPageNum,
        // maxPageNum : this.maxPageNum,
        // pagesCount : this.pagesCount,
        // maxPageCount : this.maxPageCount
        // current: 1;min: 1;max: 6;maxPage: 10;maxPageCount: 6
        pageCountNum: 1, // 検索ページ
        minPageNum: 1, // 検索ページ(MIN)
        maxPageNum: 6, // 検索ページ(MAX)
        maxPageCount: 10, // ページ(MAX)
        pagesCount: 2, // 総ページ数
    }

    // this.totalCount = this.a006PopupSearchList.length;
    // this.topErrorMessage = this.totalCount != 0 ? '' : getErrorMessage('ERR069');
    // this.setDisplayAddressData();

  }

  // setDisplayAddressData() {
  //   this.displayAddressList = [];
  //   if (this.totalCount == 0) return;
  //   const start = (this.currentPage - 1) * this.maxRows;
  //   const end = start + this.maxRows;
  //   this.displayAddressList = this.addressList.slice(start, end);
  // }
  allCheckboxClick(event:Event) {
    const checked = (event.target as HTMLInputElement).checked;
    // a006ResponseDto.storeListCollectionSelect
    this.a006ResponseDto.storeListCollectionSelect.forEach((i: any) => (i.checked = checked));
    // this.storeList.forEach(i => (i.checked = checked));

    if(checked){
      document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
        if (el) {
          el.style.backgroundColor='#e7f2ff';
        }
      });

      document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
        if (el) {
          el.style.backgroundColor='#fff';
        }
      });
    }else{
      document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
        if (el) {
          el.style.backgroundColor='#fff';
        }
      });

      document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
        if (el) {
          el.style.backgroundColor='#fff';
        }
      });
    }
  }

  async search(){
    // エラー表示を削除
    document
      .querySelectorAll<HTMLElement>('.gesecond-history-quotation-area p.gesecond-error')
      .forEach((el) => {
        el.remove();
      });

    //契約者名
    const contractorNameVal = (document.getElementById("contractorNameVal") as HTMLInputElement).value;
    // 承認番号
    const recognitionNumVal = (document.getElementById("recognitionNum") as HTMLInputElement).value;

    
    //電話番号
    var contractorTelVal01 = (document.getElementById("contractorTelVal01") as HTMLInputElement).value;
    var contractorTelVal02 = (document.getElementById("contractorTelVal02") as HTMLInputElement).value;
    var contractorTelVal03 = (document.getElementById("contractorTelVal03") as HTMLInputElement).value;
    
    //契約者名 全角カナ判定
    const el = document.getElementById('contractorNameVal');
    if (contractorNameVal == '' || contractorNameVal == '全角カナで入力してください') {
    } else if (contractorNameVal.length > 30) {
      if (el) {
        el.classList.add('gesecond-error');
        this.setErrorMessage(el, '全角30文字以内で入力ください。');
      }
    } else if (contractorNameVal !== '' && !this.ChkDoubleByte(contractorNameVal)) {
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
      const el =  document.getElementById('contractorTelVal01');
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

    // const querySelectorAllAfter = document.querySelectorAll<HTMLElement>('.gesecond-history-quotation-area p.gesecond-error').length;
    // console.log('querySelectorAllAfter==='+querySelectorAllAfter);

    // this.loading = true;
    // if( querySelectorAllAfter>0 ){
    //   return false;
    // } else {
    //   this.loading = true;
    // }
    if(document.querySelectorAll<HTMLElement>('.gesecond-history-quotation-area p.gesecond-error').length > 0){
      // return false;
    } else {
      this.loading = true;

      this.a006RequestDto.loginInfo = this.authStore.user();
      this.a006RequestDto.isContractFlg = '2';
      this.a006RequestDto.mode = 'SEL';
      this.a006RequestDto.knjKenkeinam = this.utilityService.fnConvertForSearch(contractorNameVal);
      
      this.a006ResponseInfo = await firstValueFrom(this.a006PopupApiService.doSearch(this.a006RequestDto));
      const nextPage = this.a006ResponseInfo.nextPage;
      if (nextPage == 'GlobalError') {
        this.router.navigate(['GlobalError'], {
          queryParams: { errorCode: this.a006ResponseInfo.errorKbn },
        });
      } else if (nextPage == 'A006Popup') {
        if (this.a006ResponseInfo.a006ResponseDto)
          this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
      }

      // if (this.a006ResponseInfo.a006ResponseDto){
      //   this.a006ResponseDto = this.a006ResponseInfo.a006ResponseDto;
      // }
      this.loading = false;
    }
    // if($("p.gesecond-error").size() > 0){
    //     $('html,body').animate({ scrollTop: $("p.gesecond-error:first").offset().top-40 }, 'slow');
    //     return false;
    // }
    // //エラーが無い際にform[name="_dummy_"]をサブミット
    // else { 
    //     $("body").append('<div id="loading-wrapper"><div id="loading"><p>データ送信中です</p><br /><img src="images/ajax-loader.gif" alt=""></div></div>');
    //     $('#loading-wrapper').height($("body").height());
    //     $('#loading-wrapper').width($("body").width());
    //     setTimeout(function(){
    //     $('form[name="_dummy_"]').submit();
    //     }, 1000);
    
    //     $(window).unload(function(){
    //     $("#loading").remove();
    //   });
    // }



  }

/**************************************************************
 * 関数名		：ChkDoubleByte
 * 引数			：対象文字列(word)
 * 戻り値		：Boolean ( true / false )
 * 機能説明		：引数に与えられた文字列が、文字種「全角」のみで構成されているかを
 * 				  確認するプログラム。
 *				  半角文字、または全角拡張文字が入力されている場合は、falseを返す。
 **************************************************************/
 ChkDoubleByte (word: any): boolean {
	var parent=/^[　＆．’・，＃（）＊‐ー−／゛゜０-９Ａ-Ｚａ-ｚ\u30A0-\u30FF]*$/;
	if(parent.test(word)){
		return true
	}else{
		return false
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



  maxRowsChange(event: Event) {}

  pageChangeOutput(event: any) {}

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

      this.closePopup();
    }
  }

  showCanntSelMsg(rowindex: any,selBtnFlg: any,index:any){}
  // ankkeieigcd,ankkeino,ankgkbn,keiyakuId
  selKaiyaku(ankKeieigcd: any, ankKeino_p: any, ankGkbn: any, keiyakuId: any){
    console.log("keiyakuId==="+keiyakuId);
    var googleKyNo = (document.getElementById(keiyakuId) as Element).innerHTML;
    console.log("googleKyNo==="+googleKyNo);

    	// //google analytics 20140422 追加
      // var googleKyNo = $("#" + keiyakuId).text();
      // sendEvents( "geEventCommon" ,"「選択」ボタンを押下,契約番号" + googleKyNo);
      // //google analytics 20140422 追加

      // var ua = navigator.userAgent.toLowerCase();
      // var knjKenkeinamFlg = document.forms["A006Form"].elements["knjKenkeinamFlg"].value;
      // if (ua.match(/ipad/i) == "ipad") {
      //   window.parent.setKaiyaku(ankkeieigcd,ankkeino,ankgkbn,knjKenkeinamFlg);
      //   window.parent.resetKeiyakuArea();
      // } else {
      //   window.opener.setKaiyaku(ankkeieigcd,ankkeino,ankgkbn,knjKenkeinamFlg);
      //   window.close();
      // }
  }
  // cuspayNo,cuspayDepNo,keiyakuId,ankKohokbn
  async citation(cuspayNo: any, cuspayDepNo: any, keiyakuId: any, ankKohokbn: any) {
    	var googleKyNo = (document.getElementById(keiyakuId) as Element).innerHTML;
      console.log("googleKyNo==="+googleKyNo);
      // var googleKyNo = $("#" + keiyakuId).text();
      // sendEvents( "geEventCommon" ,"「引用」ボタンを押下,契約番号" + googleKyNo);
      document.querySelectorAll<HTMLElement>('.gesecond-history-quotation-area p.gesecond-error')
      .forEach((el) => {
        el.remove();
      });
      this.loading = true;

      this.a006ResponseInfo = await firstValueFrom(this.a006PopupApiService.doCitation(this.a006RequestDto));
      
      // setTimeout(function(){
      //   var flg = true;
      //   $.ajax({
      //     url: "A006.do",
      //     data: {
      //       mode           	: "CHKTIME",
      //     },
      //     async:false,
      //     type: "POST",
      //     success: function(data){
      //       if(data.state == false){
      //         $("#loading-wrapper").remove();
      //         alert(data.message);
      //         flg = false;
      //       }
      //     },
      //     error: function(xhr, textStatus, errorThrown){
      //       console.log(errorThrown);
      //     }
      //   });
      //   if(flg){
      //     $.ajax({
      //       url: "A006.do",
      //       data: {
      //         mode           	: "CHK",
      //         cuspayNo: cuspayNo,
      //         cuspayDepNo : cuspayDepNo,
      //         mowuSikomiKbSelect : ankKohokbn
      //       },
      //       async:false,
      //       type: "POST",
      //       success: function(data){
      //         if(data.state == true){
      //           var ua = navigator.userAgent.toLowerCase();
      //           if (ua.match(/ipad/i) == "ipad") {
      //             //20230816 mod by yinwuchen for PROJRET-1312 Start
      //             window.parent.setContract(cuspayNo,cuspayDepNo,googleKyNo.split('(')[0]);
      //             //window.parent.setContract(cuspayNo,cuspayDepNo);
      //             window.parent.resetKeiyakuArea();
      //           } else {
      //             window.opener.setContract(cuspayNo,cuspayDepNo,googleKyNo.split('(')[0]);
      //             //window.opener.setContract(cuspayNo,cuspayDepNo);
      //             //20230816 mod by yinwuchen for PROJRET-1312 End
      //             window.close();
      //           }
      //         }else{
      //           $("#loading-wrapper").remove();
      //           if(data.msgflg == "1"){
      //           $("#" + keiyakuId).addClass("gesecond-error").parents(".gesecond-basic-panel-A01").prepend('<p class="gesecond-error" style="font-size:87.5%;padding-left: 15px;">'+data.message+'</p>');
      //           }else{
      //             alert(data.message);
      //           }	
      //         }
                
              
      //       },
      //       error: function(xhr, textStatus, errorThrown){
      //         console.log(errorThrown);
      //       }
      //     });
      //   //add 2019/01/15 yinwuchen for 既契約引用  End
      //   }
      // },1000);
      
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
  readonly stateMsgShow = signal(true);
    onStateChange() {
    if (this.a006RequestDto.contractState == '64') {
      this.stateMsgShow.set(false);
    } else {
      this.stateMsgShow.set(true);
    }
  }
  setErrorMessage(el: HTMLElement, message: string) {
    const p = document.createElement('p');
    p.className = 'gesecond-error';
    p.textContent = message;
    el.parentElement?.appendChild(p);
  }
  setFlag() {
    let isMobileFlag = '';
    let userAgent = this.a006RequestDto.loginInfo?.userAgent;
    if (userAgent == 'ipad') {
      isMobileFlag = '1';
    }

    this.canUseTELMousikomi = this.a006RequestDto.loginInfo?.canUseTELMousikomi;
    let mobileCsvDl = this.a006RequestDto.loginInfo?.ankMobileCsvdl;
    let csvShiharaisyoFlag = this.a006RequestDto.loginInfo?.ankCanDlCsvsHiharaisyo;
    let sanyoAgent = this.a006RequestDto.loginInfo?.sanyoAgent;
    let csvFlag = this.a006RequestDto.loginInfo?.isSpecialUser;
    this.yoshikiflg = this.a006RequestDto.loginInfo?.yoshikiFlg;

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

    this.a006RequestDto.kanryoNengetsu = '1';
    this.a006RequestDto.digitalcontractFlag = '9';
    this.a006RequestDto.digitalorderfileFlag = '9';
    this.a006RequestDto.contractState = '';
  }

  itemCheckboxClick() {
    var hasAllChecked = true;
    var index = 0;
    document.querySelectorAll<HTMLInputElement>('.item-checkbox')
      .forEach((el) => {
        const elSpan = document.getElementById('storeName-'+index) as HTMLTextAreaElement;
        if(el.checked){
          elSpan.style.backgroundColor ='#e7f2ff';
        }else{
          hasAllChecked = false;
          elSpan.style.backgroundColor ='#fff';
        }
        index =  index+1;
      });

    if(hasAllChecked){
      const elAllCheckbox = document.getElementById('allCheckbox') as HTMLInputElement;
      elAllCheckbox.checked = true;
      document.querySelectorAll<HTMLInputElement>('.div-item-storeNameAll').forEach((el) => {
        if (el) {
          el.style.backgroundColor='#e7f2ff';
        }
      });

      document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
        if (el) {
          el.style.backgroundColor='#fff';
        }
      });
    }else{
      const elAllCheckbox = document.getElementById('allCheckbox') as HTMLInputElement;
      elAllCheckbox.checked = false;
      document.querySelectorAll<HTMLInputElement>('.div-item-storeNameAll').forEach((el) => {
        if (el) {
          el.style.backgroundColor='#fff';
        }
      });
    }
  }

  documentReady(){
		if(navigator.userAgent.indexOf("MSIE 8.0")>0 || navigator.userAgent.indexOf("MSIE 9.0")>0){
      const issueymdFr = document.getElementById('issueymdFr') as HTMLInputElement;
      this.utilityService.changeColor(issueymdFr);
      this.utilityService.changToHolder(issueymdFr);
      const issueymdTo = document.getElementById('issueymdTo') as HTMLInputElement;
      this.utilityService.changeColor(issueymdTo);
      this.utilityService.changToHolder(issueymdTo);
      
      issueymdFr?.addEventListener('focus',()=>{
        if (issueymdFr.placeholder == '') {
          issueymdFr.placeholder = 'YYYY/MM/DD';
          issueymdFr.style.color = '#b2b2b2';
          this.utilityService.changeColor(issueymdFr);
        }
      });
      issueymdFr?.addEventListener('blur',()=>{
				if(issueymdFr.placeholder == ""){
					this.utilityService.changeColor(issueymdFr);
				}
      });

      issueymdTo?.addEventListener('focus',()=>{
        if (issueymdTo.placeholder == '') {
          issueymdTo.placeholder = 'YYYY/MM/DD';
          issueymdTo.style.color = '#b2b2b2';
          this.utilityService.changeColor(issueymdTo);
        }
      });
      issueymdTo?.addEventListener('blur',()=>{
				if(issueymdTo.placeholder == ""){
					this.utilityService.changeColor(issueymdTo);
				}
      });
		} else {
      const issueymdFr = document.getElementById('issueymdFr') as HTMLInputElement;
      issueymdFr.placeholder = 'YYYY/MM/DD';

      const issueymdTo = document.getElementById('issueymdFr') as HTMLInputElement;
      issueymdTo.placeholder = 'YYYY/MM/DD';

      issueymdFr?.onchange;
      issueymdTo?.onchange;

		}

		const orderfileAmountFrom = document.getElementById('orderfileAmountFrom') as HTMLInputElement;
    orderfileAmountFrom?.blur;

    const orderfileAmountTo = document.getElementById('orderfileAmountTo') as HTMLInputElement;
    orderfileAmountTo?.blur;
		// メンテナンス業務手数料
    const mf_subtotalFrom = document.getElementById('mf_subtotalFrom') as HTMLInputElement;
    mf_subtotalFrom?.blur;
    const mf_subtotalTo = document.getElementById('mf_subtotalTo') as HTMLInputElement;
    mf_subtotalTo?.blur;
		// 手数料
    const hdl_subtotalFrom = document.getElementById('hdl_subtotalFrom') as HTMLInputElement;
    hdl_subtotalFrom?.blur;
    const hdl_subtotalTo = document.getElementById('hdl_subtotalTo') as HTMLInputElement;
    hdl_subtotalTo?.blur;
		// 他請求
    const cxl_subtotalFrom = document.getElementById('cxl_subtotalFrom') as HTMLInputElement;
    cxl_subtotalFrom?.blur;
    const cxl_subtotalTo = document.getElementById('cxl_subtotalTo') as HTMLInputElement;
    cxl_subtotalTo?.blur;

    const orderfileFlag = document.getElementById('orderfileFlag') as HTMLInputElement;
    orderfileFlag.onchange=(event: Event) => {
			if(orderfileFlag.value == "1"){
        const orderfileInput = document.querySelector('ul.orderfileInput') as HTMLUListElement;
        orderfileInput.style.display = '';
			} else {
				const orderfileInput = document.querySelector('ul.orderfileInput') as HTMLUListElement;
        orderfileInput.style.display = 'none';
        
        const issueymdFr = document.getElementById('issueymdFr') as HTMLInputElement;
        issueymdFr.placeholder = '';
        const issueymdTo = document.getElementById('issueymdTo') as HTMLInputElement;
        issueymdTo.placeholder = '';
        const orderfileAmountFrom = document.getElementById('orderfileAmountFrom') as HTMLInputElement;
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
			};
    };

    orderfileFlag.onchange;


// 		$("#selectstore").change(function(){
			
// 			// 20230303 mod by SY for WR-026881_CSVファイル出力機能拡張 start
// //			if($("#selectstore").val() == ""){
// 			if ($("#selectedSplCd").val() == "ALL") {
// 			// 20230303 mod by SY for WR-026881_CSVファイル出力機能拡張 end
// 				$("#storeDigitalorderfileFlag").val("1")
// 				if($("#orderfileFlagUl").is(":hidden") == true) {
// 					$("#orderfileFlag").val("9");
// 					$("#orderfileFlag").change();
// 					$("#orderfileFlagUl").show();
// 				}
// 			} else {
// 				$.ajax({
// 					url: "A006.do",
// 					data: {
// 						mode :"getOrderFileFlag",
// 						// 20230303 mod by SY for WR-026881_CSVファイル出力機能拡張 start
// //						searchStoreCD :$("#selectstore").val()
// 						searchStoreCD : $("#selectedSplCd").val()
// 						// 20230303 mod by SY for WR-026881_CSVファイル出力機能拡張 end
// 					},
// 					async:false,
// 					type: "POST",
// 					success: function(data){
// 						if(data.OrderFileFlag == "1") {
// 							$("#storeDigitalorderfileFlag").val("1");
// 							if($("#orderfileFlagUl").is(":hidden") == true) {
// 								$("#orderfileFlag").val("9");
// 								$("#orderfileFlag").change();
// 								$("#orderfileFlagUl").show();
// 							}
// 						} else {
// 							$("#storeDigitalorderfileFlag").val("0");
// 							if($("#orderfileFlagUl").is(":hidden") == false) {
// 								$("#orderfileFlag").val("0");
// 								$("#orderfileFlag").change();
// 								$("#orderfileFlagUl").hide();
// 							}
							
// 						}
// 					},
// 					error: function(xhr, textStatus, errorThrown){
// 						console.log(errorThrown);
// 					}
// 					});
// 			}
			
// 		})

// 		// 20230303 add by SY for WR-026881_CSVファイル出力機能拡張 start
// 		$(".div-item-storeName").on("click", function() {
// 			// itemCheckboxClick()を呼出
// 			$(this).parent().find("input[type='checkbox']").click();
// 		});

// 		$(".div-item-storeNameAll").on("click", function() {
// 			// allCheckboxClick()を呼出
// 			$("#allCheckbox").click();
// 		});
// 		// 20230303 add by SY for WR-026881_CSVファイル出力機能拡張 end
		
// 		$("#selectstore").change();
	};
}
