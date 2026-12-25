import { Component, OnInit, inject, signal, ElementRef, ViewChild } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import { User } from '../../models/api.models';
import { AuthService } from '../../services/auth.service';
import { UserService } from '../../services/user.service';
import { UserManageFormComponent } from '../user-manage-form/user-manage-form.component';


import { PopService } from '../pop.service';

@Component({
  selector: 'app-user-manage-list',
  imports: [FormsModule, UserManageFormComponent],
  templateUrl: './user-manage-list.component.html',
  styleUrl: './user-manage-list.component.css'
})
export class UserListComponent implements OnInit {

  private readonly userService = inject(UserService);
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);

  userId = '';
  userName = '';
  searchKeyword = '';
  readonly userList = signal<User[]>([]);
  readonly loading = signal(false);

  readonly errorMsg = signal('');

  readonly modalVisible = signal(false);
  readonly editingUser = signal<User | null>(null);

  ngOnInit(): void {
    this.errorMsg.set('');
    const user = this.auth.getLoginUser();
    this.userId = user ? user.userId : '';
    if (!user) {
      this.router.navigate(['/login']);
      return;
    }
    this.userName = user.userName;

    this.search();
  }

  /** 检索 */
  search(): void {
    this.loading.set(true);

    this.userService.search(this.searchKeyword.trim()).subscribe(result => {
      this.userList.set(result as unknown as User[]);
      this.loading.set(false);
    });
  }

  /** 重置检索条件并重新查询 */
  reset(): void {
    this.errorMsg.set('');
    this.searchKeyword = '';
    this.search();
  }

  /** 打开新增 POP */
  openCreate(): void {
    this.errorMsg.set('');
    this.editingUser.set(null);
    this.modalVisible.set(true);
  }

  /** 打开编辑 POP */
  openEdit(item: User): void {
    this.errorMsg.set('');
    this.editingUser.set(item);
    this.modalVisible.set(true);
  }

  closeModal(): void {
    this.errorMsg.set('');
    this.modalVisible.set(false);
    this.editingUser.set(null);
  }

  onSaved(): void {
    this.errorMsg.set('');
    this.closeModal();
    this.search();
  }

  /** 删除：先提示确认，再从列表删除 */
  confirmDelete(item: User): void {
    this.errorMsg.set('');
    if (window.confirm(`确定要删除用户「${item.name}」吗？`)) {
      this.userService.deleteUser(Number(item.id));
      setTimeout(() => {
        this.search();
      }, 1000);
    }
  }
  
  private popService = inject(PopService);

  async open() {
    const result = await this.popService.open({
      title: '我的弹窗',
      content: '这是通过数据传递进来的内容'
    });
    console.log('弹窗关闭，结果：', result);
  }
}
