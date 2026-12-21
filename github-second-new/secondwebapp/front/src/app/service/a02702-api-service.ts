import { HttpClient, HttpParams } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";

export interface A02702Response {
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
export class A02702ApiService {

    private readonly http = inject(HttpClient);
    private getAddressApiUrl: string = '/api/a02702/searchAddress02';
    private getPrefecturalApiUrl: string = '/api/a02702/getKnjskk';
    private getMunicipalityApiUrl: string = '/api/a02702/selectKnjskk';
    private getKazatuusyoApiUrl: string = '/api/a02702/getKazatuusyo';
    private getKazacyomeApiUrl: string = '/api/a02702/getKazacyome';
    

    // 住所情報取得
    getAddressList(serachParams: any): Observable<A02702Response[]> {
        console.log('住所情報取得: ' + JSON.stringify(serachParams));
        let params = new HttpParams();
        Object.entries(serachParams).forEach(([k, v]) => params = params.set(k, String(v)));
        // const params = new HttpParams().set('inParams', serachParams);
        // return this.http.post<LoginResponse>(this.apiUrl, null, { params });
        return this.http.get<A02702Response[]>(this.getAddressApiUrl, { params });
    }

    // 都道府県情報取得
    getPrefecturalList(): Observable<A02702Response[]> {
        return this.http.get<A02702Response[]>(this.getPrefecturalApiUrl, {});
    }

    // 市区町村情報取得
    getMunicipalityList(serachParams: any): Observable<A02702Response[]> {
        console.log('市区町村情報取得: ' + JSON.stringify(serachParams));
        let params = new HttpParams();
        Object.entries(serachParams).forEach(([k, v]) => params = params.set(k, String(v)));
        return this.http.get<A02702Response[]>(this.getMunicipalityApiUrl, { params });
    }

    // 大字通称情報取得
    getKazatuusyoList(serachParams: any): Observable<A02702Response[]> {
        console.log('大字通称情報取得: ' + JSON.stringify(serachParams));
        let params = new HttpParams();
        Object.entries(serachParams).forEach(([k, v]) => params = params.set(k, String(v)));
        return this.http.get<A02702Response[]>(this.getKazatuusyoApiUrl, { params });
    }

    // 字丁目情報取得
    getKazacyomeList(serachParams: any): Observable<A02702Response[]> {
        console.log('字丁目情報取得: ' + JSON.stringify(serachParams));
        let params = new HttpParams();
        Object.entries(serachParams).forEach(([k, v]) => params = params.set(k, String(v)));
        return this.http.get<A02702Response[]>(this.getKazacyomeApiUrl, { params });
    }
}