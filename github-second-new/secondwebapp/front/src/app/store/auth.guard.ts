import { inject } from '@angular/core';
import { CanActivateFn, Router, UrlTree } from '@angular/router';
import { AuthStore } from './auth.store';

export const authGuard: CanActivateFn = async (): Promise<boolean | UrlTree> => {
    const authStore = inject(AuthStore);
    const router = inject(Router);
    if (authStore.user() && authStore.csrfToken()) {
        return true;
    }
    const restored = await authStore.restore();
    if (restored) {
        return true;
    }
    const authFailureCode = authStore.authFailureCode();
    if (authFailureCode === 'TOKEN_EXPIRED') {
        return router.createUrlTree(['/GlobalError'], {
            queryParams: { authError: authFailureCode }
        });
    }
    return router.createUrlTree(['/index'], {
        queryParams: authFailureCode ? { authError: authFailureCode } : undefined
    });
};



    //return await authStore.restore() ? true : router.createUrlTree(['/login']);

    // return await authStore.restore() 
    //     ? true
    //     : router.createUrlTree(['/login'], {
    //         queryParams: authStore.authFailureCode() 
    //          ? { authError: authStore.authFailureCode() } 
    //          : undefined
    //     });
