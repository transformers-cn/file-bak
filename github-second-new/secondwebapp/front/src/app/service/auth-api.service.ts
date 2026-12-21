import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { map, Observable } from 'rxjs';
import { LoginResponse } from '../model';

interface Result<T> {
    code: number;
    data: T;
}

@Injectable({ providedIn: 'root'})
export class AuthApiService {
    private readonly http = inject(HttpClient);
    getIs01(): Observable<LoginResponse> {
        return this.http.get<LoginResponse>('/api/auth/init', { withCredentials: false });
    }
    // CSRF token
    csrf(): Observable<{ token: string }> {
        return this.http.get<{ token: string }>('/api/auth/csrf', { withCredentials: true });
    }

    // jwt HttpOnlyCookie
    login(username: string, password: string, userAgent: string, saveUserIDFlg: string, actType: string): Observable<LoginResponse> {
        //return this.http.post<LoginResponse>('/api/auth/login', { username, password });
        return this.http.post<LoginResponse>(
        '/api/auth/login', { username, password, userAgent, saveUserIDFlg, actType }
      )
    }

    // F5
    me(): Observable<LoginResponse> {
        return this.http.get<LoginResponse>('/api/auth/me', { withCredentials: true });
    }

    // Cookie auth
    logout(): Observable<{ message: string }> {
        return this.http.post<{ message: string }>('/api/auth/logout', {}, { withCredentials: true});
    }

    getCsrfToken(): Observable<string | null> {
        return this.http.get<Result<string>>('/api/auth/csrf').pipe(
            map((csrf) => csrf.code === 200 && csrf.data ? csrf.data : null)
        );
    }

    testGuard(ankSplHonhanCd: string, ankSplBuegyCd: string): Observable<LoginResponse> {
        const params = new HttpParams().set('ankSplHonhanCd', ankSplHonhanCd).set('ankSplBuegyCd', ankSplBuegyCd);
        return this.http.get<LoginResponse>('/api/auth/testGuard', { params });
    }

    loginFromAccountSelection(username: string): Observable<LoginResponse> {
        return this.http.post<LoginResponse>(
        '/api/auth/login?ankAccountId=002205000SJ1100E&accSelect=1', {username}
      )
    }
}
