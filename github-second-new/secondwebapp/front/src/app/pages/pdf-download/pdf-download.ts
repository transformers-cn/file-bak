import { ChangeDetectorRef, Component, inject, OnInit } from "@angular/core";
import { ActivatedRoute } from "@angular/router";
import { PDFDownloadService } from "../../service/pdf-download-service";
import { firstValueFrom } from "rxjs";
import { FormsModule } from "@angular/forms";
import { CommonModule } from "@angular/common";
import { getErrorMessage } from "../../constants/error.message";

interface Condition {
    passCode: string;
    downUuid: string;
}

@Component({
  imports: [FormsModule, CommonModule,],
  selector: 'app-pdf-download',
  styleUrl: './pdf-download.scss',
  templateUrl: './pdf-download.html',
})
export class PDFDownload implements OnInit {

    constructor(private readonly route: ActivatedRoute, private cdr: ChangeDetectorRef) {}

    readonly downloadService = inject(PDFDownloadService);

    downloadId: any = '';
    passCode: any = '';
    errorMsg: any = '';
    flg: number = 0;
    downCondition: Condition = {
        passCode: '',
        downUuid: ''
    };

    ngOnInit(): void {
        this.downloadId = this.route.snapshot.queryParamMap.get('downloadId');
        this.init();
    }

    async init() {
        try {
            let data = await firstValueFrom(this.downloadService.init(this.downloadId));
            this.errorMsg = data;
            this.flg = data ? 1 : 0;
        } catch (error) {
            console.log(error);
        } finally {
            this.cdr.markForCheck();
        }
    }

    async checkPassCode() {
        console.log(this.passCode);
        if (!this.passCode) {
            this.errorMsg = getErrorMessage('ERR647');
            return;
        }
        this.downCondition.passCode = this.passCode;
        this.downCondition.downUuid = this.downloadId;
        console.log(this.downCondition)
        await this.pdfDownload();
    }

    async pdfDownload() {
        try {
            const res = await firstValueFrom(this.downloadService.pdfDownload(this.downCondition));
            const contentType = res.headers.get('Content-Type') || '';
            if (contentType.includes('application/json') || contentType.includes('text/plain')) {
                this.errorMsg = await res.body?.text();
            } else {
                const blob = res.body!;
                const url = window.URL.createObjectURL(blob);
                const a = document.createElement('a');
                a.href = url;
                a.download = this.parseFileName(res.headers.get('Content-Disposition')) || 'download.bin';
                document.body.appendChild(a);
                a.click();
                document.body.removeChild(a);
                window.URL.revokeObjectURL(url);
                this.errorMsg = '';
            }
        } catch (error) {
            console.log(error);
        } finally {
            this.passCode = '';
            this.cdr.markForCheck();
        }
    }

    parseFileName(disposition: string | null): string {
        if (!disposition) return '';
        const match = /filename\*?=(?:UTF-8'')?"?([^";]+)"?/i.exec(disposition);
        return match ? decodeURIComponent(match[1]) : '';
    }
}