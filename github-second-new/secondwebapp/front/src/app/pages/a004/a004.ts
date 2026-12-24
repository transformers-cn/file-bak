import { Component, inject, signal } from '@angular/core';
import { Router } from "@angular/router";
import { PopupService } from "../../service/popup.service";
import { NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { A006Popup } from '../a006-popup/a006-popup';
import { A006Popup1 } from '../a006-popup-1/a006-popup-1';
import { PopService } from '../angularCDKOverlay-popup/pop.service';
@Component({
  imports: [],
  selector: 'app-a004',
  templateUrl: './a004.html',
  styleUrl: './a004.scss',
})
export class A004 {
  private readonly router = inject(Router);
  private popWindow: Window | null = null;

  readonly modalVisible = signal(false);
  private ngbModal = inject(NgbModal);

  result: any = null;

  constructor(private popup: PopupService) {}

  async openA027_02Pop() {
    console.log('A027_02呼び出し');
    // this.router.navigate(['A027_02']);
    // const url = this.router.serializeUrl(this.router.createUrlTree(['/A027_02']));
    // const features = 'width=1200,height=800,resizable=yes,scrollbars=yes';
    // window.open('/A027_02', '123', features);
    this.result = await this.popup.open({
      url: '/A027_02',
      data: { mode: 'SELINI', zipNumVal01: '900', zipNumVal02: '' },
      // windowName: 'XXXXXXXXXXXXXXXXXXXXXX',
      // width: 1500,
      // height: 1500
    });
    console.log(this.result);
  }

  async openA027_04Pop() {
    console.log('A027_04呼び出し');
    this.result = await this.popup.open({
      url: '/A027_04',
      data: {
        mode: 'SELINI',
        search_hojinName: '番号',
        search_denwa1: '131',
        search_denwa2: '5678',
        search_denwa3: '0821',
        search_knjtkk1: '06',
      },
    });
    console.log(this.result);
  }

  async openA006(): Promise<void> {
    await this.router.navigate(['A006']);
  }

  async openA006_06Pop() {
    console.log('A006呼び出し');
    this.openPopup();
  }
  async closeA006_06Pop() {
    console.log('A006呼び出し');
    this.modalVisible.set(false);
  }
  openPopup() {
    const modalRef = this.ngbModal.open(A006Popup, {
      backdrop: 'static',
      size: 'xl',
      windowClass: 'a006'
    });
    modalRef.result.then((result) => {
      if ('close' === result) {
      }
    });
  }

  async openA006_06Pop1() {
    console.log('A006new呼び出し');
    this.openPopup1();
  }

  private popService = inject(PopService);
  async openPopup1() {
    // const modalRef = this.ngbModal.open(A006Popup1, {
    //   backdrop: 'static',
    //   size: 'xl',
    //   windowClass: 'a006'
    // });
    // modalRef.result.then((result) => {
    //   if ('close' === result) {
    //   }
    // });
    const result = await this.popService.open(A006Popup1, {
      title: '既契約引用 | 三井住友ファイナンス＆リース SECOND PLUS',
      content: ''
    });
    console.log('弹窗关闭，结果：', result);
  }
}
