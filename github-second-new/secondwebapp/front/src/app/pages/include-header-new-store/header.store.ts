import { patchState, signalStore, withHooks, withMethods, withState, withComputed } from "@ngrx/signals";
import { debounceTime, distinctUntilChanged, pipe, switchMap, tap } from "rxjs";
import { computed, inject } from "@angular/core";
import { Router } from '@angular/router';
import { rxMethod } from "@ngrx/signals/rxjs-interop";// npm install @ngrx/signals@21.1.1 --legacy-peer-deps
import { tapResponse } from "@ngrx/operators";// npm install @ngrx/operators@21.1.1 --legacy-peer-deps
import { GlobalStore } from "../../store/global.store";
import { withCommonState } from "../../store/features/common.feature";
import { ApiService } from "../../service/api.service";
import { AuthApiService } from "../../service/auth-api.service";
import { CommonEvent } from "../../common/common-event";
import { LoginResponseDto } from "../../model";
import { LoginResponse } from "../../model";

export const HeaderStore = signalStore(
    // constructor(private router: Router){}

    withCommonState(),

    withState({
        loginData: {} as LoginResponseDto
    }),

    withHooks({
        onInit(store) {
            const globalStore = inject(GlobalStore)
            patchState(store, {
                loginData: globalStore.loginData()!
            });
            
        },
        onDestroy() {
        }
    }),

    withComputed (({ loginData }) => ({    
        ankAccountId: () => loginData().ankAccountId,
        displayFlg : () => loginData().displayFlg,
        sanyoAgent : () => loginData().sanyoAgent,
        userName: () => loginData().userName,
        canUseTELMousikomi: () => loginData().canUseTELMousikomi,
        canUseWebmousikomi: () => loginData().canUseWebmousikomi,
        canUseMousikomi: () => loginData().canUseMousikomi,
        canUseShiharai: () => loginData().canUseShiharai,
        canUsePay: () => loginData().canUsePay,
        knjstrnamn: () => loginData().knjstrnamn,
        ankHikiuke: () => loginData().ankHikiuke,
        isUser: () => loginData().isUser,
        ankSplhonhancd: () => loginData().ankSplhonhancd,
        ankSplbuegycd: () => loginData().ankSplbuegycd,
        isFromC000: () => loginData().isFromC000,
        canUseStoreInput: () => loginData().canUseStoreInput,
        storeFlg: () => loginData().storeFlg,
        SECOND_IN_LOGOUT_URL: () => '/mellon/logout?ReturnTo=https://smfl-dev.okta.com/',
    })),

    withMethods((
        store,
        apiService = inject(ApiService),
        authApiService = inject(AuthApiService),
        globalStore = inject(GlobalStore),
        router = inject(Router),
        comEvent = inject(CommonEvent)
    ) => ({
            logout: rxMethod<void>(
                pipe(
                    debounceTime(1000),
                    distinctUntilChanged(),
                    tap(() => {
                        patchState(store, {
                            loading: true, 
                            errorMessage: null
                        });
                    }),
                    switchMap(() => {
                        if (store.loginData.isUser() == "1") {
                            return apiService.internalLogout().pipe(
                                tapResponse({
                                    next: () => {
                                        patchState(store, { loading: false });
                                        // シグナルストア(root)がクリアされる
                                        globalStore.clearGlobalStoreData();
                                        if (store.loginData().isFromC000 == "yes") {
                                            // 社内の場合:C000画面から
                                            router.navigate(['/relogin']);
                                        } else {
                                            // 社内の場合:okta
                                            const baseUrl = 'http://localhost:9080/';
                                            const returnTo = '/mellon/logout?ReturnTo=https://smfl-dev.okta.com/';
                                            window.location.href = new URL(returnTo, baseUrl).href;
                                        }                             
                                    },
                                    error: () => {
                                        patchState(store, {
                                            loading: false,
                                            errorMessage: 'Logout failed.'
                                        });
                                        router.navigate(['/GlobalError'])
                                    }
                                })
                            )
                        } else {
                            // 社外の場合
                            return authApiService.logout().pipe(
                                tap(() => {
                                    router.navigate(['/index']);
                                })
                            )
                        }
                    })
                )
            ),

            home: rxMethod<void>(
                pipe(
                    debounceTime(1000),
                    distinctUntilChanged(),
                    tap(() => {
                        patchState(store, {
                            loading: true, 
                            errorMessage: null
                        });
                    }),
                    switchMap(() => {
                        if (store.loginData.isUser() == '1') {
                            return apiService.goHomeView(globalStore.loginData).pipe(
                                tapResponse({
                                    next: (resHomeView: LoginResponse) => {
                                        patchState(store, { loading: false });
                                        if (resHomeView.data.nextPage == "success") {
                                            return apiService.goC003Store(globalStore.loginData).pipe(
                                                tapResponse({
                                                    next: (resC003: LoginResponse) => {
                                                        patchState(store, { loading: false });
                                                        if (resC003.data.nextPage == "success") {
                                                            router.navigate(['Top_page_store']);
                                                        }                        
                                                    },
                                                    error: () => {
                                                        patchState(store, {
                                                            loading: false,
                                                            errorMessage: 'GoHome failed.'
                                                        });
                                                        router.navigate(['/GlobalError'])
                                                    }
                                                })
                                            ) 
                                            return;
                                        } else if (resHomeView.data.nextPage == "A035") {
                                            patchState(store, { loading: false });
                                            router.navigate(['/A035']);
                                            return;
                                        }
                                        return;                           
                                    },
                                    error: () => {
                                        patchState(store, {
                                            loading: false,
                                            errorMessage: 'GoHome failed.'
                                        });
                                        router.navigate(['/GlobalError'])
                                    }
                                })
                            )
                        } else {
                            return apiService.goHome(globalStore.loginData).pipe(
                                tapResponse({
                                    next: (resHome: LoginResponse) => {
                                        patchState(store, { loading: false });
                                        // 満了予定契約一覧
                                        globalStore.updateByHome(resHome.data.loginResponseDto);
                                        if (resHome.data.nextPage == "success") {
                                            router.navigate(['Top_page_store']);
                                        } else if (resHome.data.nextPage == "A035") {
                                            router.navigate(['/A035']);
                                        }                            
                                    },
                                    error: () => {
                                        patchState(store, {
                                            loading: false,
                                            errorMessage: 'GoHome failed.'
                                        });
                                        router.navigate(['/GlobalError'])
                                    }
                                })
                            )     
                        }
                    })
                )
            ),

            openWin: rxMethod<string>(
                pipe(
                    tap(() => {
                      patchState(store, {
                            loading: true, 
                            errorMessage: null
                      });  
                    }),
                    debounceTime(1000),
                    distinctUntilChanged(),
                    tap((flag) => {
                        comEvent.openWin(flag);
                        patchState(store, {
                            loading: false 
                        }); 
                    }),
                )
            )

        })
    ),

);
