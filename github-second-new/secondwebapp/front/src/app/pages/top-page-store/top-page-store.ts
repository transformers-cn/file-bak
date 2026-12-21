import { AfterViewInit, Component, OnDestroy, inject, signal, ChangeDetectorRef, OnInit } from '@angular/core';
import { finalize, Subscription, timer } from 'rxjs';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Router } from '@angular/router';
import { Title, DomSanitizer } from '@angular/platform-browser';
import { HoverEffect } from '../../common/hover-effect';
import { CommonEvent } from '../../common/common-event';
import { TopStore } from './top.store';
import { CommonModule, NgStyle } from '@angular/common';
import { Gup } from '../gup/gup';

interface InitResponse {
  url: string;
}

@Component({
  selector: 'app-top-page-store',
  standalone: true,
  imports: [HoverEffect, IncludeHeaderNewStore, IncludeFooterNewStore, NgStyle, CommonModule, Gup],
  providers : [TopStore],
  templateUrl: './top-page-store.html',
  styleUrl: './top-page-store.scss',
})

export class TopPageStore implements OnInit {
  constructor(private readonly router: Router, private readonly comEvent: CommonEvent, private http: HttpClient, private cdr: ChangeDetectorRef){}
  private readonly title = inject(Title);
  readonly store = inject(TopStore);

  // 満了予定契約一覧画面表示フラグ
  showGup: boolean = false;
  // 「満了予定契約一覧はこちら」ポップアップ表示フラグ
  visible: boolean = false;

  ngOnInit(): void {
    this.title.setTitle('トップページ | 三井住友ファイナンス＆リース SECOND PLUS');
        // 満了予定契約一覧画面表示の判断
        const queryParams = {
          userAnkSplHonhanCd: this.store.userAnksplhonhancd() ?? ''
        };
        if (this.store.gupDisplayFlg() === '1') {
          this.http.get<InitResponse>('/api/isHonsyaFx', {params: queryParams})
            .subscribe({
              next: (res) => {
                if (res.url === "success") {
                  this.showGup = true;
                  this.cdr.detectChanges();
                } else if (res.url === "A035") {
                  this.router.navigate(['/A035']);
                }
              },
            });
        }
      } 

  ngAfterViewInit(): void {
    if (this.store.alert() !== '' && this.store.alert() !== null) {
      setTimeout(() => {
        alert(this.store.alert());
      });
    }
    if (this.store.alert2() !== '' && this.store.alert2() !== null) {
      setTimeout(() => {
        alert(this.store.alert2());
      }); 
    }

    // loginFromA022をクリア
    setTimeout(() => {
      this.store.clearLoginFromA022();
    }, 0); 

  }
 
  // 画面へ遷移
  openWin(flag: string): void {
    this.store.openWin(flag);
  }

  // マウスを「営業支援」の上に移動すると、「満了予定契約一覧はこちら」ポップアップが表示される
  onMouseEnter = () => {
      this.visible = true;
  }

  // マウスが「営業支援」から離れた場合、または画面上の任意の箇所をマウスクリックした場合、「満了予定契約一覧はこちら」ポップアップを閉鎖する
  handleGlobalClick(event: MouseEvent, tipWrap: HTMLElement) {
    if (!tipWrap.contains(event.target as HTMLElement)) {
        this.visible = false;
    }
  }

  // 満了予定契約一覧画面を開く
  handleGupOpen() {
    this.showGup = true;
  }

  // 満了予定契約一覧画面を閉じる
  handleGupClose() {
    this.showGup = false;
  }
  
}
