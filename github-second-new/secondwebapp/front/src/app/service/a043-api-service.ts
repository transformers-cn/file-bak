import { HttpClient, HttpParams } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { A043_INIT_API_URL } from "../constants/api.url.constant";

export interface A043ResponseDto {
    nextPage: string;
    errorKbn: string;
    businessMessage: string;
    downUuid: string;
	backFlg: string;
	aplNo: string;
	fromFlg: string;
    // a027ResponseDto02List: A02702Response[] | null;
}

@Injectable({ providedIn: 'root' })
export class A043Service {

    private readonly http = inject(HttpClient);

    init(downloadId: any): Observable<A043ResponseDto> {
        const params = new HttpParams()
        .set('downloadId', downloadId);
        return this.http.get<A043ResponseDto>(A043_INIT_API_URL, { params: params });
    }

    // pdfDownload(downCondition: any): Observable<HttpResponse<Blob>> {
    //     return this.http.post(A043_LOGIN_API_URL, downCondition, { 
    //         responseType: 'blob',
    //         observe: 'response'
    //     });
    // }
}