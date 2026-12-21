import { Component, inject, ViewChild, ElementRef, signal, OnInit, computed, effect } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule, ValidatorFn, AbstractControl, ValidationErrors} from '@angular/forms';
import { CommonModule } from '@angular/common';
import { finalize, Subscription, timer, firstValueFrom } from 'rxjs';
import { CommonEvent } from '../../common/common-event';
import { IncludeFooterNew7 } from '../include-footer-new7/include-footer-new7';
import { IncludeHeaderC002 } from '../include-header-C002/include-header-C002';
import { ApiService } from '../../service/api.service';
import { NormalizeService } from '../../service/normalize.service';
import { getErrorMessage } from '../../constants/error.message';
import { C002Store } from './C002.store';
import { GlobalStore } from '../../store/global.store';
import { Title, DomSanitizer } from '@angular/platform-browser';
import { LoginResponse, LoginResponseDto } from '../../model';
import { Router, ActivatedRoute, Params } from '@angular/router';
import { AuthApiService } from '../../service/auth-api.service';
import { AuthStore } from '../../store/auth.store';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-c002',
  standalone: true,
  imports: [CommonModule,ReactiveFormsModule,IncludeHeaderC002,IncludeFooterNew7],
  providers : [C002Store],
  templateUrl: './c002.html',
  styleUrl: './c002.scss',
})
export class C002 implements OnInit {

  private readonly title = inject(Title);
  readonly authApiService = inject(AuthApiService);

  // シグナルストアの取得
  readonly globalStore = inject(GlobalStore);
  readonly store = inject(C002Store);
  readonly authStore = inject(AuthStore);

  // 変数の宣言
    form!: FormGroup;
    errorMessage_back = signal<string>('');
    errorMessage_front = signal<string>('');

    // 活性化・表示するかどうか
    canStartService = signal<boolean>(false);
    showCsvDownload = signal<boolean>(false);

    // ローディング
    loading = signal(false);

    // 画面アクセス時、サプライヤ本社コード入力欄にカーソルを当てる。
    @ViewChild('ankSplHonhanCdInput')
    ankSplHonhanCdInput!: ElementRef<HTMLInputElement>
    ngAfterViewInit(): void {
        this.focusAnkSplHonhanCd();
    }

    // コンストラクタ：Service類を使えるようにする。Angularからもらう。
    constructor(
        private fb: FormBuilder,
        private comEvent: CommonEvent,
        private api: ApiService,
        private nml: NormalizeService,
        private router: Router,
        private route: ActivatedRoute
    ){}

    // 画面初期表示
    ngOnInit() {

        this.title.setTitle('サプライヤコード入力 | 三井住友ファイナンス＆リース SECOND PLUS');
        // 2-1. エラー表示をクリアする。
        this.errorMessage_back.set('');
        this.errorMessage_front.set('');

        const errorCode = this.route.snapshot.queryParams['errorCode'];
        if (errorCode) {
            this.errorMessage_back.set(getErrorMessage(errorCode));
        }

        const canUseStaffMaintain = this.store.canUseStaffMaintain();
        const isSpecialUser = this.store.isSpecialUser();

        //2-3. 参照した認可情報に基づき、画面項目の活性/非活性および表示/非表示を設定する。
        this.canStartService.set((canUseStaffMaintain == "1"));
        this.showCsvDownload.set((isSpecialUser == "1"));

        // 2-4. 画面入力項目と変数の初期化を行う。
        this.form = this.fb.group({
            ankSplHonhanCd: [this.store.ankSplhonhancd() ? this.store.ankSplhonhancd() : '', [Validators.required, Validators.pattern(/^(?:[A-Za-z0-9]{6}|[A-Za-z0-9]{9})$/)]],
            ankSplBuegyCd: [
                {value: this.store.ankSplbuegycd() ? this.store.ankSplbuegycd() : '', disabled: this.store.ankSplbuegycd() ? false : true},
                [Validators.required, Validators.pattern(/^[A-Za-z0-9]{4}$/),this.sjValidator()]]
            });
        // サプライヤ本社コードが9桁入力された場合のみ、サプライヤ営業所コードが活性化する。
        this.form.get('ankSplHonhanCd')?.valueChanges.subscribe((value) => {
            if (value && value.length==9){
                this.form.get('ankSplBuegyCd')?.enable();
            } else {
                this.form.get('ankSplBuegyCd')?.setValue('');
                this.form.get('ankSplBuegyCd')?.disable();
            }
        });
    }


    normalizeInput(controlName:string){
        const value = String(this.form.get(controlName)?.value ?? '');
        const converted = this.nml.normalize(value);
        this.form.patchValue({ [controlName]: converted})
    }

    // 3-1. サプライヤ検索画面（C004）へ遷移する。
    codeSearch() {
        this.loading.set(true);
        setTimeout(() => {
            this.comEvent.openWin('C004')
        }, 1000)        
    }

    // 4. サービス開始ボタン押下時に実行

    // サービス開始ボタン押下されたかどうかのフラグ
    isStartServiceSubmitted_ankSplHonhanCd: boolean = false;
    isStartServiceSubmitted_ankSplBuegyCd: boolean = false;

    async startService(ankSplHonhanCd: string, ankSplBuegyCd: string): Promise<void> {
        if (!this.canStartService){
            return;
        }

        // ボタン押下したためフラグを更新
        this.isStartServiceSubmitted_ankSplHonhanCd = true;
        this.isStartServiceSubmitted_ankSplBuegyCd = true;

        // 4-1. エラー表示をクリア
        this.errorMessage_back.set('');
        this.errorMessage_front.set('');

        // 4-2. 画面入力項目の入力チェック
        // let ankSplHonhanCd = this.form.get('ankSplHonhanCd')?.value || '';
        // let ankSplBuegyCd = this.form.get('ankSplBuegyCd')?.value || '';
        ankSplHonhanCd = this.nml.normalize(ankSplHonhanCd);
        ankSplBuegyCd = this.nml.normalize(ankSplBuegyCd);


        if (this.form.get('ankSplHonhanCd')?.invalid) {
            this.errorMessage_front.set(getErrorMessage('ERR511'))
            return;
        }
        if (this.form.get('ankSplBuegyCd')?.invalid) {
            if (this.form.get('ankSplBuegyCd')?.hasError('sjError')) {
                this.errorMessage_back.set(getErrorMessage('ERR149'))
                return;
            }
            this.errorMessage_front.set(getErrorMessage('ERR533'))
            return;
        }

        const loadingWrapper = this.loadingWrapper();

        // 4-3. startServiceAPIを呼び出し、formの値をJSON形式でバックエンドに送信
        // 4-4. startServiceAPIからの戻り値をJSON形式で受け取る。
        this.loading.set(true);

        let resultResponse: LoginResponse;
        try {
            resultResponse = await firstValueFrom(this.api.startService("BEGIN", ankSplHonhanCd, ankSplBuegyCd));
            // ログインデータを設定
            this.globalStore.updateC002StartService(resultResponse.data.loginResponseDto);
            // ----------------------------------------------------------------------------------------
            try {
                const csrfToken = await firstValueFrom(this.authApiService.getCsrfToken());
                console.log("####################");
                console.log("csrfToken=" + csrfToken);
                console.log("####################");
                if (!csrfToken) {
                this.authStore.clear();
                this.authStore.setErrorMessages(['Unable to finish signing in. Please try again.']);
                return;
                }
                this.authStore.setSignalStoreByC002(csrfToken);
            } catch (error) {
                this.authStore.clear();
                if (!(error instanceof HttpErrorResponse)) {
                throw error;
                }
                this.authStore.setErrorMessages(['Unable to finish signing in. Please try again.']);
                return;
            }
            // ----------------------------------------------------------------------------------------
            // // ログインデータを設定
            // this.global.updateC002StartService(resultResponse.data.loginResponseDto);
            if (resultResponse.data.nextPage === 'TopPageStore') {
                // TopPageStoreホーム画面へ遷移
                this.router.navigate(['Top_page_store']);
            } else if (resultResponse.data.nextPage === 'A035') {
                // A035注文請処理画面へ遷移
                this.router.navigate(['A035']);
            }

        } catch (error) {
        
        }

    }

    // 5-1. CSVファイルダウンロード画面（C006）へ遷移する。
    csvDownload() {
        if (!this.showCsvDownload){
            return;
        }
        this.loading.set(true);
        setTimeout(() => {
          this.comEvent.openWin('C006')
        }, 1000)        
    }

    //  エラー表示消去
    ResetError() {
        this.isStartServiceSubmitted_ankSplHonhanCd = false;
        this.errorMessage_front.set('')
    }

    private sjValidator(): ValidatorFn {
        return (control: AbstractControl): ValidationErrors | null => {

            const value = control.value;

            if (!value) {
                return null;
            }

            if (!/^[A-Za-z0-9]{4}$/.test(value)){
                return null;
            }

            return value.startsWith('SJ') ? null : {sjError: true};
        };
    }

    private focusAnkSplHonhanCd(): void{
        this.ankSplHonhanCdInput.nativeElement.focus();
        this.ankSplHonhanCdInput.nativeElement.setSelectionRange(0, 0);
    }

    private loadingWrapper(): Subscription{
        return timer(1000).subscribe(() => {
            this.loading.set(false);
        })
    }
}
