import { HttpClient, HttpParams } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { A006ResponseInfo,A006RequestDto,A026Dto01,A027Dto01,A006ResponseDto,CTSDto,A006Dto,A006SubDto } from './a006-api-service';

export interface A006PopupResponse {
    ankZip: string;          // 郵便番号
    anktodofukencd: string;  // 都道府県コード
    anksikucyosncd: string;  // 市区町村コード
    ankazatuusyocd: string;  // 大字通称コード
    ankazacyomecd: string;   // 字丁目コード
    anktodofukennm: string;  // 都道府県名
    anksikucyosnnm: string;  // 市区町村名
    ankazatuusyonm: string;  // 大字通称名
    ankazacyomenm: string;   // 字丁目名
    anktodofukenkn: string;  // 都道府県カナ
    anksikucyosnkn: string;  // 市区町村カナ
    ankazatuusyokn: string;  // 大字通称カナ
    ankazacyomekn: string;   // 字丁目カナ
}

@Injectable({ providedIn: 'root' })
export class A006PopupApiService {

    private readonly http = inject(HttpClient);
    private a006PopupInit: string = '/api/a006Popup/init';
    private a006PopupSearch: string = '/api/a006Popup/sel';
    private a006PopupCitation: string = '/api/a006Popup/citation';
    

    // 初期処理（契約照会Popup）

    doInit(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
        return this.http.post<A006ResponseInfo>(this.a006PopupInit, a006RequestDto);
    }

    doSearch(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
        return this.http.post<A006ResponseInfo>(this.a006PopupSearch, a006RequestDto);
    }

    doCitation(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
        return this.http.post<A006ResponseInfo>(this.a006PopupCitation, a006RequestDto);
    }

    // init(serachParams: any): Observable<A006PopupResponse[]> {
    //     console.log('初期処理（契約照会Popup）: ' + JSON.stringify(serachParams));
    //     // let params = new HttpParams();
    //     let params = new HttpParams().set('inParams', serachParams);
    //     Object.entries(serachParams).forEach(([k, v]) => params = params.set(k, String(v)));
    //     // const params = new HttpParams().set('inParams', serachParams);
    //     // return this.http.post<LoginResponse>(this.apiUrl, null, { params });
    //     return this.http.get<A006PopupResponse[]>(this.a006PopupInit, { params });
    // }
}