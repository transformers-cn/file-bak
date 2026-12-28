import { Routes } from '@angular/router';

import { LoginComponent } from './pages/login/login.component';
import { ShellComponent } from './layout/shell/shell.component';
import { MedicineListComponent } from './pages/medicine-list/medicine-list.component';
import { UserListComponent } from './pages/user-manage-list/user-manage-list.component';
import { Demo } from './pages/demo/demo';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  {
    path: '',
    component: ShellComponent,
    children: [
      { path: 'demo', component: Demo },
      { path: 'medicines', component: MedicineListComponent },
      { path: 'user', component: UserListComponent },
      { path: '', redirectTo: 'login', pathMatch: 'full' },
      { path: '**', redirectTo: 'login' }
    ]
  }
];
