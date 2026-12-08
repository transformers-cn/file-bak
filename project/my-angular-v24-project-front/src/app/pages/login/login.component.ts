import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  username = '';
  password = '';
  errorMsg = signal('');
  loading = signal(false);

  constructor(private auth: AuthService, private router: Router) {}

  login(): void {
    this.errorMsg.set('');
    if (!this.username || !this.password) {
      this.errorMsg.set('请输入用户名和密码');
      return;
    }
    this.loading.set(true);
    this.auth.login({ username: this.username, password: this.password }).subscribe(result => {
      this.loading.set(false);
      if (result) {
        this.auth.saveSession(result);
        if (this.username === 'admin') {
          this.router.navigate(['/user']);
        } else {
          this.router.navigate(['/medicines']);
        }
      } else {
        this.errorMsg.set('用户名或密码错误');
      }
    });
  }
}
