import { Component, EventEmitter, Input, Output, inject, signal } from '@angular/core';
import { CommonEvent } from '../../common/common-event';
import { RouterModule } from '@angular/router';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Router } from '@angular/router';
import { FooterStore } from './footer.store';

@Component({
  selector: 'app-include-footer-new-store',
  standalone: true,
  imports: [RouterModule],
  providers : [FooterStore],
  templateUrl: './include-footer-new-store.html',
  styleUrl: './include-footer-new-store.scss',
})
export class IncludeFooterNewStore {
  constructor(private readonly comEvent: CommonEvent, private http: HttpClient, private readonly router: Router){}
  readonly store = inject(FooterStore);

  // 「メールアドレス/パスワード変更」 : 開く/閉じる
  accountFlg: boolean = false;
  toggleAccountInfo(event: MouseEvent, accountWrap: HTMLElement) {
    if (!accountWrap.contains(event.target as HTMLElement) || this.accountFlg === true) {
      this.accountFlg = false;
    } else {
      this.accountFlg = true;
    }
  }

  COMPANY_DOMAIN_URL: string = "https://www.smfl.co.jp/";
  PRIVACY_INFROMATION_URL: string = "https://www.smfl.co.jp/info/privacy.html";
  FILE_SECOND_MAIL_MANUAL: string = "SECOND_MAIL_MANUAL.pdf";
  FILE_SECOND_SS_START_MANUAL: string = "SECOND_SS_START_MANUAL.pdf";
  ExitFlg: string = "";

  ngOnInit(): void {
    // ExitFlg初期化
    if (this.store.ankSplBuegyCd() !== this.store.userAnksplbuegycd()) {
      if (this.store.sanyoAgent() === '0'  && (this.store.ankAdminflg() === '1' || this.store.userIdNum() === '000') && this.store.ankAcarsFlg() === '1' ) {
        this.ExitFlg = '1';
      }
    } else {
      if ((this.store.sanyoAgent() === '0' && this.store.ankAcarsFlg() !== '1') || (this.store.sanyoAgent() === '1' && this.store.isPrivilegeUser() === '1')) {
        if (this.store.ankStoreFlag() === '1') {
          this.ExitFlg = '1';
        }
      } else if (this.store.sanyoAgent() === '0' && (this.store.ankAdminflg() === '1' || this.store.userIdNum() === '000') && this.store.ankAcarsFlg() === '1') {
        this.ExitFlg = '1';
      }
    }    
  }

  // ファイルをダウンロード
  fileOutput(fileName: string): void {
    let params = new HttpParams()
      .set('fileDir','SECOND_DOC')
      .set('fileName',fileName)
      .set('anksplhonhancd',this.store.ankSplHonhanCd());
    
    this.http.get('/api/pdfOutPut', {
      params: params, 
      responseType: 'blob'
    }).subscribe({
        next: (blob: Blob) => {
          const suffix = fileName.split('.').pop()?.toLocaleLowerCase();
          if (suffix === 'pdf') {
            const blobUrl = URL.createObjectURL(blob);
            window.open(blobUrl, 'new');
          } else {
            this.downloadBlobFile(blob, fileName);
          }
          this.router.navigate(['Top_page_store']);
        },
        error: () => {
          const url = this.router.createUrlTree(['/GlobalError']).toString();
          window.open(url, 'new');
        }
      
    });

  }

  // ファイルをダウンロード
  private downloadBlobFile(blob: Blob, fileName: string) {
    const url = URL.createObjectURL(blob);
    const aTag = document.createElement('a');
    aTag.href = url;
    aTag.download = fileName;

    document.body.appendChild(aTag);
    aTag.click();
    document.body.removeChild(aTag);
    URL.revokeObjectURL(url);
  }

  // 画面へ遷移
  openWin(flag: string): void {
    this.store.openWin(flag);
  }



}
