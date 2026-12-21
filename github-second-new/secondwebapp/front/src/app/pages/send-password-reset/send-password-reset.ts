import { Component, inject, OnInit, } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';
import { Title } from '@angular/platform-browser';

@Component({
  selector: 'app-send-password-reset',
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './send-password-reset.html',
  styleUrl: './send-password-reset.scss',
})
export class SendPasswordReset implements OnInit {
  private readonly title = inject(Title);

  // 初期処理
  ngOnInit() {
    this.title.setTitle('パスワード再設定依頼作成 | 三井住友ファイナンス＆リース SECOND PLUS');
  }
  
}
