import { patchState, signalStore, withHooks, withMethods, withState } from "@ngrx/signals";
import { GlobalStore } from "../../store/global.store";
import { withCommonState } from "../../store/features/common.feature";
import { inject } from "@angular/core";

export const C002Store = signalStore(

    withCommonState(),

    withState({
        canUseStaffMaintain: '',
        isSpecialUser: '',
        ankSplhonhancd: '',
        ankSplbuegycd: ''
    }),

    withHooks({
        onInit(store) {
            const globalStore = inject(GlobalStore)
            patchState(store, {
                canUseStaffMaintain : globalStore.loginData()?.canUseStaffMaintain ?? '',
                isSpecialUser: globalStore.loginData()?.isSpecialUser ?? '',
                ankSplhonhancd: globalStore.loginData()?.ankSplhonhancd ?? '',
                ankSplbuegycd: globalStore.loginData()?.ankSplbuegycd ?? ''
            });
            
        },
        onDestroy() {
        }
    }),

);