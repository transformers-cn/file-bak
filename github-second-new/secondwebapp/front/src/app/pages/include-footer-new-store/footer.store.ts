import { patchState, signalStore, withHooks, withMethods, withState, withComputed } from "@ngrx/signals";
import { debounceTime, distinctUntilChanged, pipe, switchMap, tap } from "rxjs";
import { rxMethod } from "@ngrx/signals/rxjs-interop";
import { GlobalStore } from "../../store/global.store";
import { withCommonState } from "../../store/features/common.feature";
import { inject } from "@angular/core";
import { CommonEvent } from "../../common/common-event";
import { LoginResponseDto } from "../../model";

export const FooterStore = signalStore(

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
        sanyoAgent : () => loginData().sanyoAgent,
        ankAdminflg: () => loginData().ankAdminflg,
        userIdNum: () => loginData().userIdNum,
        ankAcarsFlg: () => loginData().ankAcars,
        isPrivilegeUser: () => loginData().isPrivilegeUser,
        ankStoreFlag: () => loginData().ankStoreFlag,
        isDaikinLogin: () => loginData().ankSplgrpcd === loginData().constDaikinGroupcd && loginData().constDaikinGroupcd != null,
        canUseStoreInput: () => loginData().canUseStoreInput,
        ankHontenCd: () => loginData().ankhontencd,
        canBusyoUpdate: () => loginData().canBusyoUpdate,
        ankSplBuegyCd: () => loginData().ankSplbuegycd,
        userAnksplbuegycd: () => loginData().userAnksplbuegycd,
        ankSplHonhanCd: () => loginData().ankSplhonhancd ?? ''
    })),

    withMethods((
        store,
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
            )
        })
    ),

);