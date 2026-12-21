import { patchState, signalStore, withComputed, withHooks, withMethods, withState } from "@ngrx/signals";
import { EOTGridKeiyakuListDto } from '../../model'
import { GlobalStore } from "../../store/global.store";
import { computed, inject } from "@angular/core";

export const GupStore = signalStore(
    withState({
        eotGridList: [] as EOTGridKeiyakuListDto[]
    }),


    withHooks({
        onInit(store) {
            const globalStore = inject(GlobalStore)
            patchState(store, {
                eotGridList: globalStore.loginData()?.gupData
            });
            
        },
        onDestroy() {
        }
    }),

    withComputed((store) => {
        const globalStore = inject(GlobalStore);
        return {
            eotGridList: computed(() => globalStore.loginData()?.gupData)
        }
    })




);