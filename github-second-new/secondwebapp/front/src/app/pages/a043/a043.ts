import { ChangeDetectorRef, Component, inject, OnInit } from "@angular/core";
import { CommonModule } from "@angular/common";
import { FormsModule } from "@angular/forms";
import { getErrorMessage } from "../../constants/error.message";
import { IncludeHeaderNew2 } from "../include-header-new2/include-header-new2";
import { IncludeFooterNew7 } from "../include-footer-new7/include-footer-new7";
import { A043RequestDto, A043Service } from "../../service/a043-api-service";
import { ActivatedRoute, Router } from "@angular/router";
import { firstValueFrom } from "rxjs";

@Component({
    imports: [
        FormsModule,
        CommonModule,
        IncludeHeaderNew2,
        IncludeFooterNew7
    ],
    selector: 'app-a043',
    templateUrl: './a043.html',
    styleUrl: './a043.scss',
})
export class A043 implements OnInit {

    constructor(
        private readonly route: ActivatedRoute, 
        private cdr: ChangeDetectorRef, 
        private readonly router: Router) {}

    readonly a043Service = inject(A043Service);

    downloadId: any = '';
    passCode: any = '';
    errorMsg: string = '';
    errorStyle: boolean = false;
    loading: boolean = false;
    params: A043RequestDto = {
        downUuid: '',
        passCode: '',
        cToken: ''
    };

    ngOnInit(): void {
        console.log("A043初期化");
        this.downloadId = this.route.snapshot.queryParamMap.get('downloadId');
        this.init();
    }

    // 初期化
    async init() {
        this.loading = true;
        try {
            let data = await firstValueFrom(this.a043Service.init(this.downloadId));
            console.log(data);
            if (data) {
                this.params.downUuid = data.downUuid;
                this.params.cToken = data.cToken;
                if (data.businessMessage) {
                    this.router.navigate(['GlobalError'], { state: { error: data.businessMessage } }); // TODO　共通Error画面まだ実装、パラメータ設定が再確認要
                }
            }
        } catch (error) {
            console.log(error);
        } finally {
            this.loading = false;
            this.cdr.markForCheck();
        }
    }

    async login() {
        this.errorMsg = '';
        this.errorStyle = false;

        if (!this.passCode) {
            this.errorMsg = getErrorMessage('ERR587');
            // パスワードが未入力場合のみ
            this.errorStyle = true;
            return;
        }

        this.loading = true;
        this.params.passCode = this.passCode;
        console.log(this.params);
        try {
            let data = await firstValueFrom(this.a043Service.login(this.params));
            console.log(data);
            if (data) {
                if (data.businessMessage) {
                    if (data.businessMessage == 'ERR05') {
                        this.router.navigate(['GlobalError'], { state: { error: data.businessMessage } }); // TODO　共通Error画面まだ実装、パラメータ設定が再確認要
                    } else {
                        this.errorMsg = data.businessMessage;
                    }
                } else {
                    this.params.cToken = data.cToken;
                    // A044画面のデータを設定する
                    this.router.navigate([data.nextPage], { state: { data: data.a044Data } });
                }
            }
        } catch (error) {
            console.log(error);
        } finally {
            this.passCode = '';
            this.params.passCode = '';
            this.loading = false;
            this.cdr.markForCheck();
        }
    }
}