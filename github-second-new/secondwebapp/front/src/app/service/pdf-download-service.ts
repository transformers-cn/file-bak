import { HttpClient, HttpParams, HttpResponse } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { PDF_DOWNLOAD_API_URL, PDF_DOWNLOAD_INIT_API_URL } from "../constants/api.url.constant";
import { Observable } from "rxjs";

@Injectable({ providedIn: 'root' })
export class PDFDownloadService {

    private readonly http = inject(HttpClient);

    init(downloadId: any): Observable<string> {
        const params = new HttpParams()
        .set('downloadId', downloadId);
        return this.http.get(PDF_DOWNLOAD_INIT_API_URL, { 
            params: params,
            responseType: 'text'
        });
    }

    pdfDownload(downCondition: any): Observable<HttpResponse<Blob>> {
        return this.http.post(PDF_DOWNLOAD_API_URL, downCondition, { 
            responseType: 'blob',
            observe: 'response'
        });
    }
}