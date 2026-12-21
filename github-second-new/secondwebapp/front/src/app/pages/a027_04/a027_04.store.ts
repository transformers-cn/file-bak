import { patchState, signalStore, withHooks, withMethods, withState, withComputed } from "@ngrx/signals";
import { GlobalStore } from "../../store/global.store";
import { withCommonState } from "../../store/features/common.feature";
import { inject } from "@angular/core";
import { LoginResponseDto } from "../../model";

export const A02704Store = signalStore(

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

    withComputed(({ loginData }) => ({
        // テスト用
        sanyoAgent: () => '0',
        canUseTELMousikomi: () => '0',
        canUseWebmousikomi: () => '1'
        // sanyoAgent : () => loginData().sanyoAgent,
        // canUseTELMousikomi: () => loginData().canUseTELMousikomi,
        // canUseWebmousikomi: () => loginData().canUseWebmousikomi
    })),


);