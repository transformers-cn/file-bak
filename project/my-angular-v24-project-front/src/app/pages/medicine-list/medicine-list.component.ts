import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import {CdkDrag} from '@angular/cdk/drag-drop';

import { CodeItem, Medicine } from '../../models/api.models';
import { AuthService } from '../../services/auth.service';
import { MedicineService } from '../../services/medicine.service';
import { MedicineFormComponent } from '../medicine-form/medicine-form.component';

@Component({
  selector: 'app-medicine-list',
  imports: [FormsModule, DecimalPipe, MedicineFormComponent, CdkDrag],
  templateUrl: './medicine-list.component.html',
  styleUrl: './medicine-list.component.css',
})
export class MedicineListComponent implements OnInit {

  private readonly medicineService = inject(MedicineService);
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);

  userId = '';
  userName = '';
  searchKeyword = '';
  readonly list = signal<Medicine[]>([]);
  intakeTimeCodes: CodeItem[] = [];
  intakeFlgCodes: CodeItem[] = [];
  readonly loading = signal(false);

  readonly errorMsg = signal('');

  readonly modalVisible = signal(false);
  dragPosition = {x: 500, y: -500};
  readonly cdkDragVisible = signal(false);
  readonly editingMedicine = signal<Medicine | null>(null);

  /** 剩余数量阈值：小于等于该值时提示购买 */
  private readonly LOW_STOCK_THRESHOLD = 1;
  /** 失效日期距今不足该天数时高亮提醒 */
  private readonly EXPIRY_WARNING_DAYS = 90;

  ngOnInit(): void {
    this.errorMsg.set('');
    const user = this.auth.getLoginUser();
    this.userId = user ? user.userId : '';
    if (!user) {
      this.router.navigate(['/login']);
      return;
    }
    this.userName = user.userName;
    this.medicineService.getIntakeTimeCodes().subscribe(codes => {
      this.intakeTimeCodes = codes;
    });
    this.medicineService.getIntakeFlgCodes().subscribe(codes => {
      this.intakeFlgCodes = codes;
    });
    this.search();
  }

  /** 检索 */
  search(): void {
    this.loading.set(true);
    this.medicineService.search(this.userId, this.searchKeyword.trim()).subscribe(result => {
      this.list.set(result.list);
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
    this.editingMedicine.set(null);
    this.modalVisible.set(true);
  }

  /** 打开编辑 POP */
  openEdit(item: Medicine): void {
    this.errorMsg.set('');
    this.editingMedicine.set(item);
    this.modalVisible.set(true);
  }

  closeModal(): void {
    this.errorMsg.set('');
    this.modalVisible.set(false);
    this.editingMedicine.set(null);
  }

  onSaved(): void {
    this.errorMsg.set('');
    this.closeModal();
    this.search();
  }

  /** 删除：先提示确认，再从列表删除 */
  confirmDelete(item: Medicine): void {
    this.errorMsg.set('');
    if (window.confirm(`确定要删除药品「${item.medicineName}」吗？`)) {
      const user = this.auth.getLoginUser();
      this.medicineService.remove(item.medicineId, user ? user.userId : '').subscribe(() => this.search());
    }
  }

  /** 低库存提示列表 */
  readonly lowStockList = computed(() =>
    this.list()
      .filter(m => Number(m.remainingQuantity) <= this.LOW_STOCK_THRESHOLD)
      .map(m => m.medicineName)
  );

  intakeTimeName(code: string): string {
    return MedicineService.codeName(this.intakeTimeCodes, code);
  }

  intakeFlgCodesName(code: string): string {
    return MedicineService.codeName(this.intakeFlgCodes, code);
  }

  /** 失效日期距今不足阈值天数 */
  isExpiringSoon(expiryDate: string): boolean {
    if (!expiryDate) {
      return false;
    }
    const diff = new Date(expiryDate).getTime() - Date.now();
    return diff >= 0 && diff <= this.EXPIRY_WARNING_DAYS * 24 * 3600 * 1000;
  }

  todayIntakeConfirm(): void {
    let msg = '请确认今天下面的药都已经按时服用 \n' + ' \n';

    this.list().forEach((item: Medicine) => {
      if (item.intakeFlgCode === '001') {
        msg = msg + item.medicineName
          + '每天' + item.dailyTimes + '次，'
          + '每次' + item.tabletsPerTime + '片/粒 \n';
      }
    });

    if (window.confirm(msg)) {
      const user = this.auth.getLoginUser();
      const userId = user ? user.userId : '';

      this.medicineService.updateMedicalRecordForPerday(userId).subscribe(
        res => {
          this.errorMsg.set('');
          if (res.code === -1) {
            this.errorMsg.set(res.message);
          }
          // 正常处理数据
          this.search();
        }
      );
    }
  }
  openCdkDrag(){
    this.cdkDragVisible.set(true);
  }
  closeCdkDrag(){
    this.cdkDragVisible.set(false);
  }
  todayIntakeConfirmCdkDrag(): void {
      const user = this.auth.getLoginUser();
      const userId = user ? user.userId : '';

      this.medicineService.updateMedicalRecordForPerday(userId).subscribe(
        res => {
          this.errorMsg.set('');
          if (res.code === -1) {
            this.errorMsg.set(res.message);
          }
          // 正常处理数据
          this.search();
          this.closeCdkDrag();
        }
      );
  }
}
