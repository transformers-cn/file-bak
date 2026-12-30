import { ChangeDetectorRef,Component, inject, signal } from '@angular/core';
import { Router, Routes } from "@angular/router";
import { PopupService } from "../../service/popup.service";
import { A006Popup } from '../a006-popup/a006-popup';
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

  result: any = null;
  popResult: any ={
    "action": "",
    "payload": {
        "cuspayNo": "",
        "cuspayDepNo": "",
        "googleKyNo": ""
    }
  }

  constructor(private cdr: ChangeDetectorRef,private popup: PopupService) {}

  async openA027_02Pop() {
    console.log('A027_02呼び出し');
    this.result = await this.popup.open({
      url: '/A027_02',
      data: { mode: 'SELINI', zipNumVal01: '900', zipNumVal02: '' },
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
        searchDenwa1: '131',
        searchDenwa2: '5678',
        searchDenwa3: '0821',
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

  private popService = inject(PopService);
  async openPopup() {
    this.popResult = await this.popService.open(A006Popup, {
      title: '既契約引用 | 三井住友ファイナンス＆リース SECOND PLUS',
      content: '',
      requestDto:{
        a006Dto: {
                  "knjKenkeinam": "",
                  "ankTelno1": "",
                  "ankTelno2": "",
                  "ankTelno3": "8849",
                  "mowuSikomiKbSelect": "1",
                  "isContractFlg":"2"
                }
      }
    });
    console.log('close pop,this.popResult:', this.popResult);
    this.cdr.markForCheck();
  }
}
