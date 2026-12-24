import { HttpClient, HttpParams } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { LoginResponse } from "../model";

@Injectable({ providedIn: 'root' })
export class AccountSelectionService {

    private readonly http = inject(HttpClient);
    private readonly API_URL = '/api/auth/login';

    login(userInfo: any, selectedAccount: any): Observable<LoginResponse> {
        userInfo.username = userInfo.userId.replace('@', '');
        const params = new HttpParams()
        .set('ankAccountId', selectedAccount.ankAccountId)
        .set('actType', 'login')
        .set('accSelect', '1');
        return this.http.post<LoginResponse>(this.API_URL, userInfo, { params: params } );
    }
}