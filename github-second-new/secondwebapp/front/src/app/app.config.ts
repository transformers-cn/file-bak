import { ApplicationConfig } from '@angular/core';
import { provideRouter } from '@angular/router';
import { routes } from './app.routes';
import { provideHttpClient, withInterceptors, withNoXsrfProtection } from '@angular/common/http';
import { authInterceptor } from './interceptors/auth.interceptor';
import { errorInterceptor } from './interceptors/error.interceptor';
//import { catchError, firstValueFrom, of } from 'rxjs'
//import { firstValueFrom } from 'rxjs'
//import { LoginResponse } from './model';
//import { AuthApiService } from './service/auth-api.service';

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideHttpClient(
      withNoXsrfProtection(),
      withInterceptors([authInterceptor, errorInterceptor])
    )
  ]
};

// export function initializeApp(
//   http: HttpClient,
//   store: InstanceType<typeof AuthStore>,
//   authApiService: AuthApiService,
//   router: Router
// ) {
//   return async () => {
//     //let me: { code: number; data: LoginResponse };
//     let me: LoginResponse;
//     try {
//       console.log("call me 1");
//       //me: LoginResponse  = await firstValueFrom(http.get<{ code: number; data: LoginResponse }>('/api/auth/me'));
//       me = await firstValueFrom(http.get<LoginResponse>('/api/auth/me'));
//     } catch (error) {
//       store.clear();
//       if (!(error instanceof HttpErrorResponse)) {
//         throw error;
//       }
//       return;
//     }
//     console.log("me.code=" + me.code);
//     if (me.code !== 200) {
//       store.clear();
//       return;
//     }
//     console.log("me.data.loginResponseDto star");
//     console.log(me.data.loginResponseDto);
//     console.log("me.data.loginResponseDto end");
    
//     try {
//       const csrfToken = await firstValueFrom(authApiService.getCsrfToken());
//       if (!csrfToken) {
//         store.clear();
//         await router.navigate(['/login']);
//         return;
//       }
//       store.setSignalStore(me.data.loginResponseDto, csrfToken);
//     } catch (error) {
//       store.clear();
//       if (!(error instanceof HttpErrorResponse)) {
//         throw error;
//       }
//       if (error.status != 401 && error.status != 403) {
//         await router.navigate(['/login']);
//       }
//     }
//   };
// }

// export const appConfig: ApplicationConfig = {
//   providers: [
//     provideRouter(
//       routes
//     ),
//     provideHttpClient(
//       withNoXsrfProtection(),
//       withInterceptors([authInterceptor, errorInterceptor])
//     ), 
//     provideAppInitializer(() => 
//       initializeApp(inject(HttpClient), inject(AuthStore), inject(AuthApiService), inject(Router))()
//     )
//   ]
// };
