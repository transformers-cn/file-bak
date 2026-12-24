import { Routes } from '@angular/router';
import { TopPageStore } from './pages/top-page-store/top-page-store';
import { A026 } from './pages/a026/a026';
import { A006 } from './pages/a006/a006';
import { A007 } from './pages/a007/a007';
import { B008 } from './pages/b008/b008';
import { A025 } from './pages/a025/a025';
import { C002 } from './pages/c002/c002';
import { A023 } from './pages/a023/a023';
import { A024 } from './pages/a024/a024';
import { Store } from './pages/store/store';
import { A014 } from './pages/a014/a014';
import { Assist } from './pages/assist/assist';
import { SearchShiten } from './pages/search-shiten/search-shiten';
import { Gup } from './pages/gup/gup';
import { A022 } from './pages/a022/a022';
import { A018 } from './pages/a018/a018';
import { A035 } from './pages/a035/a035';
import { A001 } from './pages/a001/a001';
import { C001 } from './pages/c001/c001';
import { A041 } from './pages/a041/a041';
import { C000 } from './pages/c000/c000';
import { C004 } from './pages/c004/c004';
import { C005 } from './pages/c005/c005';
import { C006 } from './pages/c006/c006';
import { GlobalError } from './pages/global-error/global-error';
import { SendPasswordReset } from './pages/send-password-reset/send-password-reset';
import { View } from './pages/view/view';
import { A032 } from './pages/a032/a032';
import { GlobalLayout1 } from './pages/global-layout1/global-layout1';
import { authGuard } from './store/auth.guard';
import { WebServiceEnd } from './pages/web-service-end/web-service-end';
import { A003 } from './pages/a003/a003';
import { A004 } from './pages/a004/a004';
import { A027 } from './pages/a027/a027';
import { A027_02 } from './pages/a027_02/a027_02';
import { A027_04 } from './pages/a027_04/a027_04';
import { AccountSelection } from './pages/account-selection/account-selection';
import { IpErrorDaikin } from './pages/ip-error-daikin/ip-error-daikin';
import { CompletionNotification } from './pages/completion-notification/completion-notification';
import { PDFDownload } from './pages/pdf-download/pdf-download';
import { A007_03 } from './pages/a007_03/a007_03';
import { A043 } from './pages/a043/a043';
// import { c002Guard } from './pages/c002/c002.guard';

export const routes: Routes = [
  { path: '', component: A001 },
  { path: 'A001', component: A001 },
  { path: 'A003', component: A003 },
  { path: 'A004', component: A004 },
  {
    path: 'A006',
    component: A006,
    title: '契約照会 | 三井住友ファイナンス＆リース SECOND PLUS',
  },
  {
    path: 'A007_03',
    component: A007_03,
    title: "電子契約書特約文言",
  },
  { path: 'A027', component: A027 },
  {
    path: 'A027_02',
    component: A027_02,
    title: '郵便番号・住所検索 | 三井住友ファイナンス＆リース SECOND PLUS',
  },
  { path: 'A027_04', component: A027_04 },
  { path: 'SendPasswordResetL', component: SendPasswordReset },
  { path: 'Top_page_store', component: TopPageStore },
  { path: 'tel', component: A026 },
  { path: 'A026', component: A026 },
  { path: 'A043', 
    component: A043,
    title: 'ログイン | 三井住友ファイナンス＆リース SECOND PLUS',
  },
  { path: 'apply', component: A007 },
  { path: 'payment', component: B008 },
  { path: 'inquiry', component: A025 },
  { path: 'C002', component: C002 },
  { path: 'password', component: A023 },
  { path: 'mail', component: A024 },
  { path: 'C003', component: Store, canActivate: [authGuard] },
  { path: 'store_a014', component: A014 },
  { path: 'assist', component: Assist },
  { path: 'honten_contract', component: SearchShiten },
  { path: 'honten_payment', component: B008 },
  { path: 'PreApp', component: Gup },
  { path: 'busyo', component: A022 },
  { path: 'store_a018', component: A018 },
  { path: 'A035', component: A035 },
  { path: 'relogin', component: C000 },
  { path: 'index', component: A001 },
  { path: 'book', component: A041 },
  { path: 'C004', component: C004 },
  { path: 'C005', component: C005 },
  { path: 'C006', component: C006 },
  {
    path: 'Account_selection',
    component: AccountSelection,
    title: 'アカウント選択 | 三井住友ファイナンス＆リース SECOND PLUS',
    canActivate: [authGuard],
  },
  {
    path: 'Completion_notification',
    component: CompletionNotification,
    title: 'パスワード再設定完了 | 三井住友ファイナンス＆リース SECOND PLUS',
  },
  {
    path: 'PDFDownload',
    component: PDFDownload,
    title: 'ファイルダウンロード',
  },
  { path: 'GlobalError', component: GlobalError },
  { path: 'view', component: View },
  { path: 'A032', component: A032 },
  { path: 'GlobalLayout1', component: GlobalLayout1 },
  { path: 'dbUnable', component: WebServiceEnd },
  { path: 'iperr_daikin', component: IpErrorDaikin },
];


