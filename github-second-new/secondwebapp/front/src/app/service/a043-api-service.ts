import { HttpClient, HttpParams } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { A043_INIT_API_URL, A043_LOGIN_API_URL } from "../constants/api.url.constant";

export interface A043ResponseDto {
    nextPage: string;
    errorKbn: string;
    businessMessage: string;
    downUuid: string;
	backFlg: string;
	aplNo: string;
    cToken: string;
    a044Data: any;
}

export interface A043RequestDto {
    downUuid: string;
    passCode: string;
    cToken: string;
}

@Injectable({ providedIn: 'root' })
export class A043Service {

    private readonly http = inject(HttpClient);

    init(downloadId: any): Observable<A043ResponseDto> {
        const params = new HttpParams()
        .set('downloadId', downloadId);
        return this.http.get<A043ResponseDto>(A043_INIT_API_URL, { params: params });
    }

    login(params: A043RequestDto): Observable<A043ResponseDto> {
        return this.http.post<A043ResponseDto>(A043_LOGIN_API_URL, params, {});
    }
}