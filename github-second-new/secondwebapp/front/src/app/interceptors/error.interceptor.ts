import { HttpInterceptorFn, HttpErrorResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';
import { AuthStore } from '../store/auth.store';

type GlobalErrorType = 'DATABASE_ERROR' | 'VALIDATION_ERROR' | 'NETWORK_ERROR' | 'INTERNAL_ERROR' | 'FORBIDDEN' | 'CSRF_INVALID';
const konwnErrorTypes: GlobalErrorType[] = [
    'DATABASE_ERROR',
    'VALIDATION_ERROR',
    'NETWORK_ERROR',
    'INTERNAL_ERROR',
    'FORBIDDEN',
    'CSRF_INVALID'
];
// 401 INVALID_CREDENTILS 登録NG、ユーザまたはパスワードが間違った
// 401 AUTHENTICATION_REQUIRED F5押下後、JWTが無し
// 401 TOKEN_EXPIRED F5押下後、JWTが期限切れ
// 401 INVALID_TOKEN F5押下後、JWTが改ざん、または内容が無効
// 403 FORBIDDEN 禁止
// 403 CSRF_INVALID CSRFチェックNG
function getGlobalErrorType(error: HttpErrorResponse): GlobalErrorType | null {
    if (error.status === 0) {
        return 'NETWORK_ERROR';
    }
    const errorCode: unknown = error.error?.errorCode;
    if (error.status === 403 && (errorCode === 'FORBIDDEN' || errorCode === 'CSRF_INVALID')) {
        return errorCode;
    }
    const errorType: unknown = error.error?.errorType;
    if (typeof errorType === 'string') {
        const knownErrorType = konwnErrorTypes.find((type) => type === errorType);
        if (knownErrorType) {
            return knownErrorType;
        }
    }
    return error.status >= 500 ? 'INTERNAL_ERROR' : null;
}

export const errorInterceptor: HttpInterceptorFn = 
    (request, next) => {
        const router = inject(Router);
        const store = inject(AuthStore);
        return next(request).pipe(
            catchError((error: HttpErrorResponse) => {

                // POP画面にJwt_Tokenの有効期限が切れた場合、エラー画面に遷移する
                if (window.opener && error.status === 401) {
                    store.clear();
                    void router.navigate(['/GlobalError'], { queryParams: { authError: 'TOKEN_EXPIRED' } });
                    return throwError(() => error);
                }

                if (request.url === '/api/auth/login') {
                    const errorType = getGlobalErrorType(error);
                    if (errorType) {
                        void router.navigate(['/global-error'], { queryParams: { type: errorType } });
                    }
                    return throwError(() => error);
                }
                //if (request.url === '/api/auth/me' && error.status === 401) {
                //    store.clear();
                //    return throwError(() => error);
                //}
                if (request.url === '/api/auth/me') {
                    if (error.status === 401) {
                        store.clear();
                        return throwError(() => error);
                    //} else {
                    //    alert('API Error:' + error.message);
                    }
                    //return throwError(() => error);
                }
                //if (error.status === 401 || error.status === 403) {
                if (error.status === 401) {
                    store.clear();
                    router.navigate(['/index']);
                } else {
                    // TODO alter('API Error:' + error.message);
                    const errorType = getGlobalErrorType(error);
                    if (errorType) {
                        void router.navigate(['/global-error'], { queryParams: { type: errorType } });
                    } else {
                        //alert('API Error:' + error.message);
                        void router.navigate(['/global-error'], { queryParams: { type: 'INTERNAL_ERROR' } });
                    }
                }
                return throwError(() => error)
            })
        );
    };