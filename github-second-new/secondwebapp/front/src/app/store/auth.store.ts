import { inject } from '@angular/core';
import { patchState, signalStore, withMethods, withState } from '@ngrx/signals';
import { firstValueFrom } from 'rxjs';
import { LoginResponseDto } from '../model';
import { AuthApiService } from "../service/auth-api.service";
import { GlobalStore } from './global.store';
import { HttpErrorResponse } from '@angular/common/http';
import { Router } from '@angular/router';

export const AuthStore = signalStore (
    { providedIn: 'root' },
    withState({
        loading: false,
        user: null as LoginResponseDto | null,
        csrfToken: null as string | null,
        authFailureCode: null as string | null,
        errorMessages: [] as string[]
    }),
    withMethods((store, globalStore = inject(GlobalStore), api = inject(AuthApiService), router = inject(Router)) => ({
        setLoading(loading: boolean) {
            patchState(store, { loading });
        },
        setErrorMessages(errorMessages: string[]) {
            patchState(store, { errorMessages });
        },
        async loadIs01(): Promise<void> {
            try {
                const resultResponse = await firstValueFrom(api.getIs01());
                //console.log("is01=" + loginInit.loginResponseDto.is01);
                console.log("loadIs01 start");
                console.log(resultResponse.data.nextPage);
                console.log(resultResponse);
                //console.log(data.data.loginResponseDto);
                console.log("loadIs01 end");
                patchState(store, { user: resultResponse.data.loginResponseDto });
            } catch {
                patchState(store, { user: null });
            }
        },
        // F5
        async restore(): Promise<boolean> {
            try {
                const user = await firstValueFrom(api.me());
                //patchState(store, { user: user.data.loginResponseDto });
                const csrfToken = await firstValueFrom(api.getCsrfToken());
                if (!csrfToken) {
                    throw new Error('Unable to restore CSRF token.');
                }
                patchState(store, { user: user.data.loginResponseDto, csrfToken });
                globalStore.setGlobalStoreLoginData(user.data.loginResponseDto);
                return true;
            //} catch {
            //    patchState(store, { user: null });
            //    globalStore.setGlobalStoreLoginData(null);
            } catch (error) {
                this.clear();
                router.navigate(['GlobalError']);
                return false;
                // if (error instanceof HttpErrorResponse && error.status === 401) {
                //     const errorCode: unknown = error.error?.errorCode;
                //     if (typeof errorCode === 'string') {
                //         patchState(store, { authFailureCode: errorCode });
                //     }
                //     return false;
                // }
                // throw error;
            }
        },
        // setSignalStore(user: LoginResponseDto, csrfToken: string) {
        //     patchState(store, { user, csrfToken, authFailureCode: null });
        //     globalStore.setGlobalStoreLoginData(user);
        // },
        setSignalStore(user: LoginResponseDto, csrfToken?: string) {
            patchState(store, { 
                user, 
                ...(csrfToken != undefined ? { csrfToken } : {}), 
                authFailureCode: null 
            });
            globalStore.setGlobalStoreLoginData(user);
        },
        clear() {
            patchState(store, { user: null, csrfToken: null, authFailureCode: null });
            globalStore.setGlobalStoreLoginData(null);
        },
        setSignalStoreByC002(csrfToken: string) {
            patchState(store, { csrfToken, authFailureCode: null });
        },
    }))
);
