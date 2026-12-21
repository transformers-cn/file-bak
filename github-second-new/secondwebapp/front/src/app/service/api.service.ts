import { Injectable } from '@angular/core'
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from "rxjs";
import { LoginResponse } from '../model';

@Injectable({
    providedIn: 'root',
})
export class ApiService {
    constructor(
        private http: HttpClient
    ){}

    // サービス開始
    startService(mode: string, ankSplHonhanCd: string, ankSplBuegyCd: string): Observable<LoginResponse> {
        const queryParams = new HttpParams() 
            .set('mode', mode)
            .set('ankSplHonhanCd', ankSplHonhanCd)
            .set('ankSplBuegyCd', ankSplBuegyCd);
        return this.http.get<LoginResponse>('/api/startService', { params: queryParams, withCredentials: false });
    }

    // ログアウト
    internalLogout(): Observable<{ message: string }> {
        return this.http.post<{ message: string }>('/api/internalLogout', {}, { withCredentials: true});
    }

    // 社外HOME
    goHome(queryParams: any): Observable<LoginResponse> {
        return this.http.post<LoginResponse>('/api/getTopPageInfo', {params: queryParams});
    }

    // 社外HOME
    goHomeView(queryParams: any): Observable<LoginResponse> {
        return this.http.post<LoginResponse>('/api/isHonsyaFx', {params: queryParams});
    }

    // C003Store
    goC003Store(queryParams: any): Observable<LoginResponse> {
        return this.http.post<LoginResponse>('/api/store', {params: queryParams});
    }
};