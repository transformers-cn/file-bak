import { Component, OnInit, inject } from '@angular/core';
import { Router } from '@angular/router';
import { firstValueFrom } from 'rxjs';
import { AuthApiService } from '../../service/auth-api.service';
import { LoginResponse } from '../../model';
import { AuthStore } from '../../store/auth.store';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AccountSelectionService } from '../../service/account-selection-service';
import { GoogleAnalyticsService } from '../../service/google-analytics-service';
import { GlobalStore } from '../../store/global.store';

@Component({
  imports: [
	FormsModule, 
	CommonModule
  ],
  selector: 'app-account-selection',
  styleUrl: './account-selection.scss',
  templateUrl: './account-selection.html',
})
export class AccountSelection implements OnInit {

	constructor(private readonly router: Router, private googleEvent: GoogleAnalyticsService){}

	private readonly authApiService = inject(AuthApiService);
	private readonly authStore = inject(AuthStore);
	private readonly accountSelectionService = inject(AccountSelectionService);
    private readonly globalStore = inject(GlobalStore);

	accList: any[] = [];
	userInfo: any = null;
	loading: boolean = false;

	hiddenItem: any = {
		ankAccountId: '',
		canUseWebSsoId: '',
		sanyoAgent: '',
		ankSplcd: ''
	};

	ngOnInit(): void {
		this.init();
	}

	ngAfterViewInit(): void {
		this.hiddenItem.ankAccountId = this.authStore.user()?.ankAccountId;
		this.hiddenItem.canUseWebSsoId = this.authStore.user()?.canUseWebSsoId;
		this.hiddenItem.sanyoAgent = this.authStore.user()?.sanyoAgent;
		this.hiddenItem.ankSplcd = this.authStore.user()?.ankSplcd;
	}

	// 初期設定
	init() {
		this.loading = true;
		this.userInfo = {...this.authStore.user(), loginInfo: this.globalStore.loginData()};
		this.accList = this.userInfo.accList;
		this.loading = false;
	}

	// 選択ボタン押下
	async login(item: any) {
        let selStoreID = item.ankAccountId ? item.ankAccountId.substring(0, 13) : '';
        this.googleEvent.sendEvents("geEventCommon","「選択」ボタンを押下,サプライヤコード" + selStoreID);
		this.loading = true;
		let res: LoginResponse | undefined;
		try {
			res = await firstValueFrom(this.accountSelectionService.login(this.userInfo, item));
			console.log(res);
			const loginData = res.data;
			const businessMessages = loginData.businessMessages ?? [];

			// nextPage=='ng'の場合
			if (loginData.nextPage == 'ng') {
				if (loginData.businessMessages !== null && loginData.businessMessages.length > 0) {
					this.authStore.setErrorMessages(businessMessages.length ? businessMessages.map((item) => item.message) : [res.message || 'Login failed']);
					this.router.navigate(['A001']);
				}
				return;
			}
			this.router.navigate([loginData.nextPage]);
			this.authStore.setSignalStore(loginData.loginResponseDto);
		} catch (error) {
			this.router.navigate(['GlobalError']);
		} finally {
			this.loading = false;
		}
	}

	// ログアウトボタン押下
	logout() {
		this.loading = true;
		this.authApiService.logout().subscribe(() => {
			this.loading = false;
			this.router.navigate(['/index']);
		});
	}

}