import { Component, EventEmitter, OnInit, Output, inject, input, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { AuthService } from '../../services/auth.service';
import { User } from '../../models/api.models';
import { UserService } from '../../services/user.service';

/**
 * 新增/编辑 用户 POP 弹窗（两个功能共用本画面）
 * 确定：数据保存到列表；取消：关闭页面，数据废弃，列表内容不变。
 */
@Component({
  selector: 'app-user-manage-form',
  imports: [FormsModule],
  templateUrl: './user-manage-form.component.html',
  styleUrl: './user-manage-form.component.css'
})
export class UserManageFormComponent implements OnInit {

  readonly user = input<User | null>(null);
  @Output() saved = new EventEmitter<void>();
  @Output() closed = new EventEmitter<void>();

  private readonly userService = inject(UserService);
  private readonly auth = inject(AuthService);

  form: User = this.emptyForm();
  readonly errorMsg = signal('');
  readonly submitting = signal(false);

  strictEmailRegex = /^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*$/;
  isValidEmail(email: string): boolean {
    return this.strictEmailRegex.test(email);
  }

  ngOnInit(): void {
    const m = this.user();
    if (m) {
      this.form = {
        id: m.id,
        name: m.name,
        age: Number(m.age),
        email: m.email,
        loginId: m.loginId,
        loginPassword: m.loginPassword
      };
    }
  }

  get isEdit(): boolean {
    return !!this.user();
  }

  onMaskClick(event: MouseEvent): void {
    // 点击遮罩不关闭，防止误操作丢失输入，仅×/取消按钮关闭
    event.stopPropagation();
  }

  submit(): void {
    this.errorMsg.set('');
    const f = this.form;
    if (!f.name || !f.name.trim()) {
      this.errorMsg.set('请输入用户名称');
    } else if (!f.loginId || !f.loginId.trim()) {
      this.errorMsg.set('请输入用户名称（登录用）');
    } else if (!f.loginPassword || !f.loginPassword.trim()) {
      this.errorMsg.set('请输入密码');
    } else if (f.email !== null && f.email !== '' && !this.isValidEmail(f.email)) {
      this.errorMsg.set('请输入正确的邮件地址。');
    } else {
      this.submitting.set(true);
      if (this.user()) {
        this.userService.update(f)
          .subscribe(() => this.saved.emit());
      } else {
        this.userService.create(f)
          .subscribe(() => this.saved.emit());
      }
    }
  }

  private emptyForm(): User {
    return {
      id: '',
      name: '',
      age: 0,
      email: '',
      loginId: '',
      loginPassword: ''
    };
  }
}
