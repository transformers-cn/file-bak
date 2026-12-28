import { Component, Inject, Optional } from '@angular/core';
import { POP_DATA, PopData, PopResult } from './pop-token';

@Component({
  selector: 'app-pop-content',
  template: `
    <div class="pop-body">
      <h3>{{ data?.title }}</h3>
      <p>{{ data?.content }}</p>
      <!-- <input [(ngModel)]="inputValue" placeholder="输入一些内容..." /> -->
    </div>
    <div class="pop-footer">
      <button (click)="close('confirm')">确定</button>
      <button (click)="close('cancel')">取消</button>
    </div>
  `,
  styles: [`
    :host {
      display: flex;
      flex-direction: column;
      height: 100%;
      background: #fff;
    }
    .pop-body {
      flex: 1;
      padding: 16px;
      overflow: auto;
    }
    .pop-footer {
      padding: 12px 16px;
      border-top: 1px solid #eee;
      text-align: right;
    }
    .pop-footer button {
      margin-left: 8px;
    }
  `]
})
export class PopContentComponent {
  inputValue = 'confirm data';

  constructor(
    @Optional() @Inject(POP_DATA) public data: PopData | null,
    @Optional() @Inject('POP_CLOSE_CALLBACK') private closeCallback?: (r: PopResult) => void
  ) {}

  close(action: PopResult['action']) {
    this.closeCallback?.({ action, payload: this.inputValue });
  }
}