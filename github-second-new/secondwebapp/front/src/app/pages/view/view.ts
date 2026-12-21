import { Component, OnInit, OnDestroy, inject} from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { Subscription } from 'rxjs';
import { InternalLoginStore } from './internalLogin.store';

@Component({
  imports: [],
  providers: [InternalLoginStore],
  selector: 'app-view',
  styleUrl: './view.scss',
  templateUrl: './view.html',
})
export class View implements OnInit, OnDestroy{

  readonly store = inject(InternalLoginStore);

  private sub: Subscription | undefined;

  constructor(private route: ActivatedRoute, private http: HttpClient) {}

  // モード
  mode: string = '';
  // サプライヤ本社コード
  itoSplHonhanCd: string = '';
  // サプライヤ営業所コード
  itoSplBuegyCd: string = '';
  // 整理番号
  ankseirino: string = '';

  ngOnInit(): void {
    this.sub = this.route.queryParams.subscribe((params: Params) => {
      this.mode = params['mode'] || '';
      this.itoSplHonhanCd = params['splHonhanCd'] || '';
      this.itoSplBuegyCd = params['splBuegyCd'] || '';
      this.ankseirino = params['ankseirino'] || '';

      if (this.mode == 'ITOclick') {
        // ITOログイン
        this.store.toExternalSystemLogin(this.mode, this.ankseirino, this.itoSplHonhanCd, this.itoSplBuegyCd);
      } else {
        // 社員ログイン
        this.store.toInternalLogin();
        
      }
    });
  }

  ngOnDestroy(): void {
    if (this.sub) {
      this.sub.unsubscribe();
    }
  }


}
