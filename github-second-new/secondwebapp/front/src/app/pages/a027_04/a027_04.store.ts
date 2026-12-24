import { patchState, signalStore, withHooks, withMethods, withState, withComputed } from "@ngrx/signals";
import { GlobalStore } from "../../store/global.store";
import { withCommonState } from "../../store/features/common.feature";
import { inject } from "@angular/core";
import { LoginResponseDto } from "../../model";

export const A02704Store = signalStore(

    withCommonState(),

    withState({
        loginData: {} as LoginResponseDto,
        sanyoAgent: '' as string,
        canUseTELMousikomi: '' as string,
        canUseWebmousikomi: '' as string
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

    // withComputed(({ loginData }) => ({
    //     sanyoAgent: () => loginData().sanyoAgent,
    //     canUseTELMousikomi: () => loginData().canUseTELMousikomi,
    //     canUseWebmousikomi: () => loginData().canUseWebmousikomi
    // })),

    withMethods((store) => ({
        setInitStoreLoginData(sanyoAgent: any, canUseWebmousikomi: any, canUseTELMousikomi: any) {
            patchState(store, {
                sanyoAgent: sanyoAgent,
                canUseWebmousikomi: canUseWebmousikomi,
                canUseTELMousikomi: canUseTELMousikomi
            });
        },
    }))

);