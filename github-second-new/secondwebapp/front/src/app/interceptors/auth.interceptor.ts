import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthStore } from '../store/auth.store';

export const authInterceptor: HttpInterceptorFn = 
    (request, next) => {
        const store = inject(AuthStore);
        let clone = request.clone({ withCredentials: true });
        if (['POST', 'PUT', 'DELETE'].includes(request.method)) {
            const csrf = store.csrfToken();
            if (csrf) {
                clone = clone.clone({
                    headers: clone.headers.set('X-CSRF-TOKEN', csrf)
                });
            }
        }
        return next(clone);
    };