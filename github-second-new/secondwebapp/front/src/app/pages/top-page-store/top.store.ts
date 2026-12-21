import { patchState, signalStore, withHooks, withMethods, withState, withComputed } from "@ngrx/signals";
import { debounceTime, distinctUntilChanged, pipe, switchMap, tap } from "rxjs";
import { rxMethod } from "@ngrx/signals/rxjs-interop";
import { GlobalStore } from "../../store/global.store";
import { withCommonState } from "../../store/features/common.feature";
import { inject } from "@angular/core";
import { CommonEvent } from "../../common/common-event";
import { LoginResponseDto } from "../../model";

export const TopStore = signalStore(

    withCommonState(),

    withState({
        loginData: {} as LoginResponseDto
    }),

    withHooks({
        onInit(store) {
            const globalStore = inject(GlobalStore);
            patchState(store, {
                loginData: globalStore.loginData()!
            });
        },
        onDestroy() {
        }
    }),

    withComputed (({ loginData }) => ({    
        sanyoAgent : () => loginData().sanyoAgent,
        canUseTELMousikomi: () => loginData().canUseTELMousikomi,
        canUseWebmousikomi: () => loginData().canUseWebmousikomi,
        canUseMousikomi: () => loginData().canUseMousikomi,
        canUseShiharai: () => loginData().canUseShiharai,
        canUsePay: () => loginData().canUsePay,
        userAnksplhonhancd: () => loginData().userAnksplhonhancd,
        ankHikiuke: () => loginData().ankHikiuke,
        loginFromA022: () => loginData().loginFromA022,
        displayManryoLink: () => loginData().manryoLinkDisplayFlg,
        gupDisplayFlg: () => loginData().gupDisplayFlg,
        alert: () => loginData().alert,
        alert2: () => loginData().alert2,
        IS02: () => loginData().is02
    })),

    withMethods((
        store,
        globalStore = inject(GlobalStore),
        comEvent = inject(CommonEvent)
    ) => ({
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
            ),

            // loginFromA022をクリア
            clearLoginFromA022: () => {
                globalStore.clearLoginFromA022();
            }


        })
    ),

);