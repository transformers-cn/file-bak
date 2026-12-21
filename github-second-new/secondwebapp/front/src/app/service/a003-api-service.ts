import { HttpClient, HttpParams } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { LoginResponse } from "../model";

@Injectable({ providedIn: 'root' })
export class A003ApiService {

    private readonly http = inject(HttpClient);
    private apiUrl: string = '/api/a004/init';

    toNext(mode: string): Observable<LoginResponse> {
        console.log(mode);
        const params = new HttpParams().set('mode', mode);
        return this.http.post<LoginResponse>(this.apiUrl, null, { params });
    }
}