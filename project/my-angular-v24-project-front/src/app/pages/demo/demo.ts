import { Component, inject } from '@angular/core';

import { PopService } from '../pop.service';

@Component({
  imports: [],
  selector: 'app-demo',
  styleUrl: './demo.css',
  templateUrl: './demo.html',
})
export class Demo {
  private popService = inject(PopService);

  async open() {
    const result = await this.popService.open({
      title: '我的弹窗',
      content: '这是通过数据传递进来的内容'
    });
    console.log('弹窗关闭，结果：', result);
  }
}
