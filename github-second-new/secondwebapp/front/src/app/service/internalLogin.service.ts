import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpParams, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { LoginResponse } from '../model';
import { LoginResponseDto } from '../model';

@Injectable({ providedIn: 'root'})
export class InternalLoginService {
    private readonly http = inject(HttpClient);

    // 社員ログイン
    toInternalLogin(): Observable<LoginResponse> {
        const headers = new HttpHeaders()
            .set('SM_USER','w777777');
        return this.http.get<LoginResponse>('/api/internalLogin', { headers: headers, withCredentials: false });
    }

    // ITOログイン
    toExternalSystemLogin(mode: string, ankseirino: string, splHonhanCd: string, splBuegyCd: string): Observable<LoginResponse> {
        const queryParams = new HttpParams() 
            .set('mode', mode)
            .set('ankseirino', ankseirino)
            .set('splHonhanCd', splHonhanCd)
            .set('splBuegyCd', splBuegyCd);
        const headers = new HttpHeaders()
            .set('SM_USER','w777777');
        return this.http.get<LoginResponse>('/api/itoLogin', { params: queryParams, headers: headers, withCredentials: false });
    }

}