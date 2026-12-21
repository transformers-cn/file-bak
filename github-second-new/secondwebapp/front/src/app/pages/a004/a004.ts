import { Component, inject, signal } from "@angular/core";
import { Router } from "@angular/router";
import { PopupService } from "../../service/popup.service";
import { NgbDateStruct, NgbDatepickerI18n, NgbCalendar, NgbModal, NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';
// import { ModalService } from '@open-rlb/ng-bootstrap'
import { A006Popup } from "../a006-popup/a006-popup";
// import { take } from "rxjs";
// import { Dialog } from '@angular/cdk/dialog';
@Component({
    // imports: [ A006Popup ],
    selector: 'app-a004',
    templateUrl: './a004.html',
    styleUrl: './a004.scss',
})
export class A004 {

    private readonly router = inject(Router);
    readonly modalVisible = signal(false);
    private popWindow: Window | null = null;

    // private modalService = inject(ModalService);
    // private dialog = inject(Dialog);
    private ngbModal = inject(NgbModal);

    result: any = null;

    constructor(private popup: PopupService) {}

    async openA027_02Pop() {
        console.log("A027_02呼び出し");
        // this.router.navigate(['A027_02']);
        // const url = this.router.serializeUrl(this.router.createUrlTree(['/A027_02']));
        // const features = 'width=1200,height=800,resizable=yes,scrollbars=yes';
        // window.open('/A027_02', '123', features);
        this.result = await this.popup.open({
            url: '/A027_02',
            data: {mode: 'SELINI', zipNumVal01: '900', zipNumVal02: ''},
            // windowName: 'XXXXXXXXXXXXXXXXXXXXXX',
            // width: 1500,
            // height: 1500
        });
        console.log(this.result);
    }

    async openA027_04Pop() {
        console.log("A027_04呼び出し");
        this.result = await this.popup.open({
            url: '/A027_04',
            data: {mode: 'SELINI', search_hojinName: '番号', search_denwa1: '131', search_denwa2: '5678', search_denwa3: '0821', search_knjtkk1: '06'}
        });
        console.log(this.result);
    }
    
    async openA006_06Pop() {
        console.log("A006呼び出し");
        // this.modalVisible.set(true);
        this.openPopup();
        // this.info();
        // this.confirm();
        // this.result = await this.popup.open({
        //     url: '/A006_POPUP',
        //     data: {mode: 'SELINI', search_hojinName: '番号', search_denwa1: '131', search_denwa2: '5678', search_denwa3: '0821', search_knjtkk1: '06'}
        // });
        // console.log(this.result);
    }
    async closeA006_06Pop() {
        console.log("A006呼び出し");
        this.modalVisible.set(false);
        // this.result = await this.popup.open({
        //     url: '/A006_POPUP',
        //     data: {mode: 'SELINI', search_hojinName: '番号', search_denwa1: '131', search_denwa2: '5678', search_denwa3: '0821', search_knjtkk1: '06'}
        // });
        // console.log(this.result);
    }
    // info() {
    //     this.modalService.openSimpleModal('提示','保存成功','タイトル','承知','success')
    //     .pipe(take(1))
    //     .subscribe(r => console.log('閉じる原因：',r.reason));
    // }
    // confirm() {
    //     this.modalService.openConfirmModal('削除確認','削除してもいいでしょうか？','ワーニング','削除','取消','warning')
    //     .pipe(take(1))
    //     .subscribe(r =>{
    //             if (r.reason === 'ok'){
    //             console.log('削除する');
    //         }
    //     });
    // }
    openPopup(){
        // const dialogRef = this.dialog.open(A006Popup);

        const modalRef = this.ngbModal.open(A006Popup, { backdrop: 'static', size: 'xl', windowClass: 'a006' });
    // modalRef.componentInstance.H00043InputOption = {
    //   storeInqOutType: this.c00002kakuninkeka.faxStoreInqOutType,
    //   faxId: this.c00002kakuninkeka.faxId,
    //   aplNo: this.c00002kakuninkeka.faxAplNo,
    //   salescomment: '',
    //   pageId: '1',
    //   conditionComment: '',
    //   amtRate: ''
    // };
    modalRef.result.then((result) => {
      if ('close' === result) {
        // const rdata = { 'msg': [], 'code': 1 };
        // this.npValidateMessageComponent.ajaxCheckError({ key: 'destroy', rdata });
        // this.npValidateMessageComponent.ajaxCheckError({ key: 'initialization', rdata });
        // this.npValidateMessageComponent.ajaxCheckError({ key: 'linkForGoToC01', rdata });
        // this.npValidateMessageComponent.ajaxCheckError({ key: 'passcommentUpdata', rdata }, ['passcommentUpdata']);
        // this.npValidateMessageComponent.ajaxCheckError({ key: 'passcommentInsert', rdata }, ['transitional']);
        // this.npValidateMessageComponent.ajaxCheckError({ key: 'checkJikoMoushikomi', rdata });
        // this.npValidateMessageComponent.ajaxCheckError({ key: 'dataChangeFlg', rdata });
      }
    });
    }
}