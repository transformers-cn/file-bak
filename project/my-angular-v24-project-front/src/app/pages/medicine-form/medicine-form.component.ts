import { Component, EventEmitter, OnInit, Output, inject, input, signal, output } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { AuthService } from '../../services/auth.service';
import { CodeItem, Medicine, MedicineSaveRequest } from '../../models/api.models';
import { calcExpiryDate, MedicineService } from '../../services/medicine.service';

/**
 * 新增/编辑 药品 POP 弹窗（两个功能共用本画面）
 * 确定：数据保存到列表；取消：关闭页面，数据废弃，列表内容不变。
 */
@Component({
  selector: 'app-medicine-form-modal',
  imports: [FormsModule],
  templateUrl: './medicine-form.component.html',
  styleUrl: './medicine-form.component.css'
})
export class MedicineFormComponent implements OnInit {

  readonly medicine = input<Medicine | null>(null);
  readonly intakeTimeCodes = input<CodeItem[]>([]);
  readonly intakeFlgCodes = input<CodeItem[]>([]);
  // @Output() saved = new EventEmitter<void>();
  // @Output() closed = new EventEmitter<void>();
  saved = output<void>();
  closed = output<void>();

  private readonly medicineService = inject(MedicineService);
  private readonly auth = inject(AuthService);

  form: MedicineSaveRequest = this.emptyForm();
  readonly errorMsg = signal('');
  readonly submitting = signal(false);

  ngOnInit(): void {
    const m = this.medicine();
    if (m) {
      this.form = {
        medicineName: m.medicineName,
        manufacturer: m.manufacturer,
        productionDate: m.productionDate,
        shelfLifeMonths: Number(m.shelfLifeMonths),
        addQuantity: 0,
        tabletsPerBox: Number(m.tabletsPerBox),
        intakeTimeCode: m.intakeTimeCode,
        intakeFlgCode: m.intakeFlgCode,
        dailyTimes: Number(m.dailyTimes),
        tabletsPerTime: Number(m.tabletsPerTime),
        remark: m.remark
      };
    }
  }

  get isEdit(): boolean {
    return !!this.medicine();
  }

  /** 失效日期 = 生产日期 + 保质期（实时计算，只读展示） */
  get expiryDate(): string {
    return calcExpiryDate(this.form.productionDate, this.form.shelfLifeMonths);
  }

  onMaskClick(event: MouseEvent): void {
    // 点击遮罩不关闭，防止误操作丢失输入，仅×/取消按钮关闭
    event.stopPropagation();
  }

  submit(): void {
    this.errorMsg.set('');
    const f = this.form;
    if (!f.medicineName || !f.medicineName.trim()) {
      this.errorMsg.set('请输入药品名称');
    } else if (!f.productionDate) {
      this.errorMsg.set('请选择生产日期');
    } else if (!f.shelfLifeMonths || f.shelfLifeMonths <= 0) {
      this.errorMsg.set('请输入有效的保质期');
    } else if (f.addQuantity == null || f.addQuantity < 0) {
      if (f.intakeFlgCode && f.intakeFlgCode === '001') {
        this.errorMsg.set('请输入有效的新增数量');
      }
    } else if (!f.tabletsPerBox || f.tabletsPerBox <= 0) {
      this.errorMsg.set('请输入有效的单盒药品数量');
    } else if (!f.intakeTimeCode) {
      this.errorMsg.set('请选择吃药时间区分');
    } else if (!f.intakeFlgCode) {
      this.errorMsg.set('请选择是否继续服用区分');
    } else if (!f.dailyTimes || f.dailyTimes <= 0) {
      this.errorMsg.set('请输入有效的每日吃药次数');
    } else if (!f.tabletsPerTime || f.tabletsPerTime <= 0) {
      this.errorMsg.set('请输入有效的每次吃药数量');
    } else {
      this.submitting.set(true);
      const payload: MedicineSaveRequest = { ...f, medicineName: f.medicineName.trim() };
      const user = this.auth.getLoginUser();
      const current = this.medicine();
      if (current) {
        this.medicineService.update(current.medicineId, payload, user ? user.userId : '')
          .subscribe(() => this.saved.emit());
      } else {
        this.medicineService.create(payload, user ? user.userId : '')
          .subscribe(() => this.saved.emit());
      }
    }
  }

  private emptyForm(): MedicineSaveRequest {
    return {
      medicineName: '',
      manufacturer: '',
      productionDate: '',
      shelfLifeMonths: null as unknown as number,
      addQuantity: 1,
      tabletsPerBox: null as unknown as number,
      intakeTimeCode: '',
      intakeFlgCode: '',
      dailyTimes: null as unknown as number,
      tabletsPerTime: null as unknown as number,
      remark: ''
    };
  }
  save() {
    // 执行保存逻辑...
    this.saved.emit();
  }

  close() {
    // 执行关闭逻辑...
    this.closed.emit();
  }
}
