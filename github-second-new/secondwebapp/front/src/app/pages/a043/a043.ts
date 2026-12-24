import { ChangeDetectorRef, Component, inject, OnInit } from "@angular/core";
import { CommonModule } from "@angular/common";
import { FormsModule } from "@angular/forms";
import { getErrorMessage } from "../../constants/error.message";
import { IncludeHeaderNew2 } from "../include-header-new2/include-header-new2";
import { IncludeFooterNew7 } from "../include-footer-new7/include-footer-new7";
import { A043Service } from "../../service/a043-api-service";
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

    ngOnInit(): void {
        this.downloadId = this.route.snapshot.queryParamMap.get('downloadId');
        this.init();
    }

    // 初期化
    async init() {
        try {
            let data = await firstValueFrom(this.a043Service.init(this.downloadId));
            console.log(data);
            if (data && data.businessMessage) {
                this.router.navigate(['GlobalError'], { state: { error: data.businessMessage } }); // TODO　共通Error画面まだ実装、パラメータ設定が再確認要
            }
        } catch (error) {
            console.log(error);
        } finally {
            this.cdr.markForCheck();
        }
    }

}