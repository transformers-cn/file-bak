import { Component, inject, Input, OnInit } from "@angular/core";
import { IncludeHeaderNew3 } from '../include-header-new3/include-header-new3';
import { CommonModule } from "@angular/common";
import { FormsModule } from "@angular/forms";
import { NgbActiveModal } from "@ng-bootstrap/ng-bootstrap";
import { IncludeFooterNew3 } from "../include-footer-new3/include-footer-new3";
import { getErrorMessage } from "../../constants/error.message";

interface RowItem {
    ankbungenbango: string;      // 特約番号
    ankbungencd: string;         // 特約文言コード
    ankbungenmsg: string;        // 電子契約書特約文言
    ankbungennm: string;         // 特約名称
}

interface RtnData {
    tokuyaku: string;            // 電子契約書特約文言
    tokuyakuCode: string;        // 特約文言コード
}

@Component({
    imports: [
        IncludeHeaderNew3,
        IncludeFooterNew3,
        FormsModule,
        CommonModule
    ],
    selector: 'app-a007_03',
    templateUrl: './a007_03.html',
    styleUrl: './a007_03.scss',
})
export class A007_03 implements OnInit {

    ngbActiveModal = inject(NgbActiveModal);

    // 特約文言データ（A007_01画面を取得し、A007_03画面に送る）
    @Input() tokuyakuMsgList: RowItem[] = [];

    returnData: RtnData = {
        tokuyaku: '',            // 電子契約書特約文言
        tokuyakuCode: ''         // 特約文言コード
    }

    selectedCds: string[] = [];

    ngOnInit(): void {
        console.log("↓特約文言データ↓");
        console.log(this.tokuyakuMsgList);
    }

    // 選択かどうか
    isSelected(code: string): boolean {
        return this.selectedCds.includes(code);
    }

    // 「選択」ボタンを押下
    select(code: string): void {
        if (this.selectedCds.includes(code)) {
            this.selectedCds = this.selectedCds.filter(item => item !== code);
        } else {
            this.selectedCds.push(code);
        }
    }

    // 行選択
    selectRow(code: string) {
        this.select(code);
    }

    // リセットボタン押下
    reset() {
        this.selectedCds = [];
        this.returnData = {
            tokuyaku: '',
            tokuyakuCode: ''
        }
    }

    // 追加ボタン押下
    add() {
        if (this.selectedCds.length == 0) {
            alert(getErrorMessage('ERR640'));
            return;
        }
        this.returnData.tokuyaku = '';
        this.returnData.tokuyakuCode = '';
        
        const data = this.getSelectData();
        data.forEach((item: any) => {
            if (item.ankbungenmsg != '') {
                if (this.returnData.tokuyaku.length != 0) {
                    this.returnData.tokuyaku += '\n\n';
                }
                this.returnData.tokuyaku += item.ankbungenmsg
            }
            if (item.ankbungencd != '') {
                if (this.returnData.tokuyakuCode.length == 0) {
                    this.returnData.tokuyakuCode = item.ankbungencd;
                } else {
                    this.returnData.tokuyakuCode += "," + item.ankbungencd;
                }
            }
        });
        this.ngbActiveModal.close(this.returnData);
    }
    
    // 閉じるボタン押下
    close() {
        if (this.selectedCds.length == 0) {
            this.ngbActiveModal.close(this.returnData);
            return;
        }
        const isYn = confirm(getErrorMessage('ERR641'))
        if (isYn) {
            this.ngbActiveModal.close(this.returnData);
        }
    }

    // 選択されたデータ
    getSelectData() {
        return this.tokuyakuMsgList.filter(item => this.selectedCds.includes(item.ankbungencd));
    }
}