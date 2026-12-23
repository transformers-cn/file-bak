import { Component, inject } from '@angular/core';
import { ModalRef, NG2_MODAL_DATA } from 'ng2-multi-modal';

@Component({
  selector: 'app-my-edit',
  standalone: true,
  template: `
    <p>收到数据：{{ data.id }}</p>
    <button (click)="save()">保存并返回</button>
  `,
})
export class ConfirmDialogComponent {
  // 接收调用方传进来的 data
  readonly data = inject<{ id: number }>(NG2_MODAL_DATA);
  
  // 拿到当前窗口的引用，用来关闭并回传结果
  readonly ref = inject<ModalRef<string>>(ModalRef);

  save() {
    // 点击按钮时，关闭窗口并把结果传回去
    this.ref.close('保存成功');
  }
}