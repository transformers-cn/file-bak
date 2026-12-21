import { Component, signal, inject, OnDestroy, effect } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { GlobalStore } from './store/global.store';
import { AuthStore } from './store/auth.store';

@Component({
  selector: 'app-root',
  imports: [
    RouterOutlet
  ],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('secondWeb');
  readonly global = inject(GlobalStore);
  store = inject(AuthStore);

}

// export class App implements OnDestroy {
//   ws: WebSocket | null = null;
//   store = inject(AuthStore);
//   constructor() {
//     effect(() => {
//       if (this.store.user()) {
//         console.log("call effect()");
//         const protocal = window.location.protocol === 'https:' ? 'wss:' : 'ws:';
//         this.ws = new WebSocket(`${protocal}//${window.location.host}/ws/heartbeat`);
//       } else {
//         if (this.ws) this.ws.close();
//       }
//     });
//   }

//   ngOnDestroy() {
//     console.log("call ngOnDestroy()");
//     if (this.ws) this.ws.close();
//   }
// }