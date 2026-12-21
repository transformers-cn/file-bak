import { AfterViewInit, Component, inject, OnDestroy, OnInit, signal, ViewChild, ElementRef } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ActivatedRoute } from '@angular/router';
import { AuthStore } from '../../store/auth.store';
import { Title } from '@angular/platform-browser';
import { LoginResponse } from '../../model';
import { firstValueFrom } from 'rxjs';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { GlobalStore } from '../../store/global.store';
import { AuthApiService } from '../../service/auth-api.service';
import { getErrorMessage } from '../../constants/error.message';

interface LoginErrorResponse {
  msg?: string,
  message?: string,
  errorCode?: string,
  data?: {
    errors?: Array<{ message: string }>
  }
}

@Component({
  selector: 'app-a001',
  standalone: true,
  imports: [ReactiveFormsModule],
  //providers : [AuthStore],
  templateUrl: './a001.html',
  styleUrl: './a001.scss',
})

export class A001 implements OnInit, AfterViewInit, OnDestroy {
  DIGITAL_SOLUTION: string = "https://www.smfl.co.jp/strength/digital.html#anc-03";
  SMARTSECOND_CONTACTFORM: string = "https://dm.smfl.jp/smartsecond_contactform";
  APPSTORE_DOWNLOAD: string = "https://itunes.apple.com/jp/app/smart-second/id1288454040?mt=8";
  COMPANY_DOMAIN_URL: string = "https://www.smfl.co.jp/";
  PRIVACY_INFROMATION_URL: string = "https://www.smfl.co.jp/info/privacy.html";
  COOKIE_POLICY_URL: string = "https://www.smfl.co.jp/info/cookie_policy.html";
  OTHER_TRADEMARK: string = "https://www.smfl.co.jp/other-trademark/";

  private readonly title = inject(Title);
  readonly globalStore = inject(GlobalStore);
  readonly authStore = inject(AuthStore);
  readonly authApiService = inject(AuthApiService);
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);

  private resizeHandler = () => {
    const bodyHeight = document.body.clientHeight;
    const bodyWidth = document.body.clientWidth;
    const div = document.getElementById('loading-wrapper');
    if (div) {
      div.style.height = `${bodyHeight}`;
      div.style.width = `${bodyWidth}`;
    }
  }
  usernameError = signal(false);
  passwordError = signal(false);
  userAgent: string = '';
  alert1: string | null = null;
  alert2: string | null = null;
  http = inject(HttpClient);

  // 画面アクセス時、ユーザーID入力欄にカーソルを当てる。
  @ViewChild('usernameInput')
  usernameInput!: ElementRef<HTMLInputElement>

  // 初期処理
  ngOnInit() {
    this.title.setTitle('ログイン | 三井住友ファイナンス＆リース SECOND PLUS');
    const authError = this.route.snapshot.queryParamMap.get('authError');
    if (authError === 'AUTHENTICATION_REQUIRED') {
      this.authStore.setErrorMessages(['Please sign in to continue.']);
    } else if (authError === 'TOKEN_EXPIRED') {
      this.authStore.setErrorMessages(['Your login has expired. Please sign in again.']);
    } else if (authError === 'INVALID_TOKEN') {
      this.authStore.setErrorMessages(['Your login token is invalid. Please sign in agin.']);
    }
    // アカウント選択から遷移の場合
    const errorCode = this.route.snapshot.queryParams['errorCode'];
    if (errorCode) {
      this.authStore.setErrorMessages([getErrorMessage(errorCode)]);
    }
    
    void this.authStore.loadIs01();
    const ua = navigator.userAgent.toLowerCase();
    if (/ipad/i.test(ua) || (/macintosh/i.test(ua) && navigator.maxTouchPoints > 1)) {
      this.userAgent = "ipad";
    } else if (/firefox|fxios/i.test(ua)) {
      this.userAgent = "firefox";
    } else if (ua.includes('msie') || ua.includes('trident')) {
      this.userAgent = "msie";
    } else if (ua.includes('edg/') || ua.includes('edge/')) {
      this.userAgent = "edge";
    } else if (ua.includes('chrome')) {
      this.userAgent = "chrome";
    }
  }

  // 初期後処理
  ngAfterViewInit(): void {
    // 画面アクセス時、ユーザーID入力欄にカーソルを当てる。
    this.usernameInput.nativeElement.focus();
    // Alertメッセージ
    this.alert1 = this.authStore.user()?.alert ?? null;
    this.alert2 = this.authStore.user()?.alert2 ?? null;
    if (this.alert1 !== '' && this.alert1 !== null) {
      setTimeout(() => {
        alert(this.alert1);
      }, 1000);
    }
    if (this.alert2 !== '' && this.alert2 !== null) {
      setTimeout(() => {
        alert(this.alert2);
      }, 1000);
    }
    this.resizeHandler();
    window.addEventListener('resize', this.resizeHandler);
  }

  ngOnDestroy(): void {
    window.removeEventListener('resize', this.resizeHandler);
  }

  // お問合せ/お申込ボタンを押下
  openUrl(url: string): void {
    window.open(url, '_blank', 'noopener,noreferrer');
  }

  // 「パスワード紛失・有効期限切れ等の場合はこちら」リンクを押下
  sendPasswordReset(event: Event): void {
    const url = this.router.serializeUrl(this.router.createUrlTree(['/SendPasswordResetL']));
    window.open(url, '_blank', 'noopener,noreferrer')
  }

  onUsernameFocus(): void {
    this.usernameError.set(false);
  }

  onPasswordFocus(): void {
    this.passwordError.set(false);
  }

  async login(usernameInput: HTMLInputElement, passwordInput: HTMLInputElement): Promise<void> {
    if (this.authStore.loading()) {
      return;
    }
    this.authStore.setLoading(true);
    try {
      const username = usernameInput.value;
      const password = passwordInput.value;
      const usernameEmpty = username.trim() === '';
      const passwordEmpty = password.trim() === '';
      this.usernameError.set(usernameEmpty);
      this.passwordError.set(passwordEmpty);
      if (usernameEmpty || passwordEmpty) {
        return;
      }
      this.authStore.setErrorMessages([]);
      let res: LoginResponse;
      //const loginFormData = new FormData();
      //loginFormData.append("username", username);
      //loginFormData.append("password", password);
      //loginFormData.append("userAgent", this.userAgent);
      //loginFormData.append("saveUserIDFlg", "0");
      //loginFormData.append("actType", "login");
      try {
        res = await firstValueFrom(this.authApiService.login(username, password, this.userAgent, "0", "login"));
        // ビジネスエラーがある場合、ユーザー名とパスワードをクリアして、ユーザー名にフォーカスを設定
        if (res.data.businessMessages !== null && res.data.businessMessages.length > 0) {
          usernameInput.value = '';
          passwordInput.value = '';
          usernameInput.focus();
        }
      } catch (error) {
        // GlobalError共通エラー画面へ遷移
        this.router.navigate(['GlobalError']);
        // console.log("login=" + error);
        // if (!(error instanceof HttpErrorResponse)) {
        //   throw error;
        // }
        // const result = error.error as LoginErrorResponse | null;
        // const errors = result?.data?.errors;
        // //this.authStore.setErrorMessages(errors?.length ? errors.map((item) => item.message) : [result?.msg ?? 'Login failed']);
        // const message = result?.errorCode === 'INVALID_CREDENTIALS'
        //   ? 'Invalid username or password.'
        //   : result?.message ?? result?.msg ?? 'Login failed';
        // this.authStore.setErrorMessages(errors?.length ? errors.map((item) => item.message) : [message]);
        // usernameInput.value = '';
        // passwordInput.value = '';
        // usernameInput.focus();
        return;
      }

      const loginData = res.data;
      const businessMessages = loginData.businessMessages ?? [];

      // nextPage=='ng'の場合
      if (loginData.nextPage == 'ng') {
        if (res.data.businessMessages !== null && res.data.businessMessages.length > 0) {
          this.authStore.setErrorMessages(businessMessages.length ? businessMessages.map((item) => item.message) : [res.message || 'Login failed']);
        }
        usernameInput.value = '';
        passwordInput.value = '';
        usernameInput.focus();
        return;
      }
      // nextPage=='iperr_daikin'の場合
      if (loginData.nextPage == 'iperr_daikin') {
        // IpErrorDaikin画面へ遷移
        await this.router.navigate([loginData.nextPage]);
      }
      // nextPage=='dbUnable'の場合
      if (loginData.nextPage == 'dbUnable') {
        // WebServiceEnd画面へ遷移
        await this.router.navigate([loginData.nextPage]);
      }
      // nextPage=='GlobalError'の場合
      if (loginData.nextPage == 'GlobalError') {
        // GlobalError共通エラー画面へ遷移
        await this.router.navigate([loginData.nextPage]);
      }

      if (res.code !== 200  //|| (loginData.businessMessages != null && loginData.businessMessages.length > 0) 
        || businessMessages.length > 0
        || !loginData.loginResponseDto || !loginData.nextPage) {
        this.authStore.setErrorMessages(businessMessages.length ? businessMessages.map((item) => item.message) : [res.message || 'Login failed']);
        return;
      }
      console.log("login start");
      console.log(loginData.loginResponseDto);
      console.log("login end");
      try {
        const csrfToken = await firstValueFrom(this.authApiService.getCsrfToken());
        if (!csrfToken) {
          this.authStore.clear();
          this.authStore.setErrorMessages(['Unable to finish signing in. Please try again.']);
          return;
        }
        this.authStore.setSignalStore(loginData.loginResponseDto, csrfToken);
      } catch (error) {
        this.authStore.clear();
        if (!(error instanceof HttpErrorResponse)) {
          throw error;
        }
        this.authStore.setErrorMessages(['Unable to finish signing in. Please try again.']);
        return;
      }
      // loginData.nextPage= 'A004'; //'A003'; Completion_notification // TODO テスト用
    //   console.log("next page is " + loginData.nextPage);
      await this.router.navigate([loginData.nextPage]);
    } finally {
      this.authStore.setLoading(false);
    }
  }
}