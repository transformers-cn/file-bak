import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';

import { environment } from '../../environments/environment';
import {
  ApiResponse,
  CodeItem,
  Medicine,
  MedicineListResult,
  MedicineSaveRequest
} from '../models/api.models';

/**
 * 失效日期计算：生产日期 + 保质期（月）
 * 如 2026-01-01 + 24个月 = 2028-01-01
 */
export function calcExpiryDate(productionDate: string, shelfLifeMonths: number): string {
  if (!productionDate || shelfLifeMonths == null) {
    return '';
  }
  let months = shelfLifeMonths;
  if (typeof months === 'string') {
    months = parseInt(months as unknown as string, 10);
  }
  const [y, m, d] = productionDate.split('-').map(Number);
  const date = new Date(y, m - 1 + months, d);
  const mm = ('0' + (date.getMonth() + 1)).slice(-2);
  const dd = ('0' + date.getDate()).slice(-2);
  return `${date.getFullYear()}-${mm}-${dd}`;
}

/**
 * 药品相关 API（URL 前缀取自 environment.apiBaseUrl）
 *
 *  GET    {apiBaseUrl}/medicalRecord/search-medical-record              药品检索（列表）
 *  POST   {apiBaseUrl}/medicalRecord/save-medical-record                新增药品
 *  POST   {apiBaseUrl}/medicalRecord/update-medical-record              编辑药品
 *  POST   {apiBaseUrl}/medicalRecord/delete-medical-record              删除药品
 *  GET    {apiBaseUrl}/common/codes/search-by-Id                        码表查询
 */
@Injectable({ providedIn: 'root' })
export class MedicineService {

  private readonly baseUrl = `${environment.apiBaseUrl}/medicalRecord/search-medical-record`;
  private readonly codeSearchByIdUrl = `${environment.apiBaseUrl}/common/codes/search-by-Id`;
  private readonly saveUrl = `${environment.apiBaseUrl}/medicalRecord/save-medical-record`;
  private readonly updateUrl = `${environment.apiBaseUrl}/medicalRecord/update-medical-record`;
  private readonly deleteUrl = `${environment.apiBaseUrl}/medicalRecord/delete-medical-record`;
  private readonly updateMedicalRecordForPerdayUrl = `${environment.apiBaseUrl}/medicalRecord/update-medical-record-for-perday`;

  constructor(private http: HttpClient) {}

  /** 药品检索：按药品名称模糊查询 */
  search(userId: string, medicineName: string): Observable<MedicineListResult> {
    return this.http
      .get<ApiResponse<MedicineListResult>>(this.baseUrl, { params: { userId: userId, medicineName: medicineName || '' } })
      .pipe(map(res => res.data));
  }

  /** 新增药品 */
  create(req: MedicineSaveRequest, userId: string): Observable<Medicine> {

    const medicine: Medicine = {
      userId,
      medicineId: '',
      medicineName: req.medicineName,
      manufacturer: req.manufacturer,
      productionDate: req.productionDate,
      shelfLifeMonths: req.shelfLifeMonths,
      expiryDate: calcExpiryDate(req.productionDate, req.shelfLifeMonths),
      remainingQuantity: req.addQuantity,
      tabletsPerBox: req.tabletsPerBox,
      intakeTimeCode: req.intakeTimeCode,
      intakeFlgCode: req.intakeFlgCode,
      dailyTimes: req.dailyTimes,
      tabletsPerTime: req.tabletsPerTime,
      tabletsCountAll: 0,
      remark: req.remark
    };

    return this.http
      .post<ApiResponse<Medicine>>(this.saveUrl, { ...medicine, userId })
      .pipe(map(res => res.data));
  }

  /** 编辑药品（新增数量按累加处理） */
  update(medicineId: string, req: MedicineSaveRequest, userId: string): Observable<Medicine> {

    const updated: Medicine = {
      userId: userId,
      medicineId: medicineId,
      medicineName: req.medicineName,
      manufacturer: req.manufacturer,
      productionDate: req.productionDate,
      shelfLifeMonths: req.shelfLifeMonths,
      expiryDate: calcExpiryDate(req.productionDate, req.shelfLifeMonths),
      remainingQuantity: req.addQuantity,
      tabletsPerBox: req.tabletsPerBox,
      intakeTimeCode: req.intakeTimeCode,
      intakeFlgCode: req.intakeFlgCode,
      dailyTimes: req.dailyTimes,
      tabletsPerTime: req.tabletsPerTime,
      tabletsCountAll: 0,
      remark: req.remark
    };
    return this.http
      .post<ApiResponse<Medicine>>(this.updateUrl, { ...updated })
      .pipe(map(res => res.data));
  }

  /** 删除药品 */
  remove(medicineId: string, userId: string): Observable<boolean> {

    const removeMedicine: { userId: string; medicineId: string } = {
      userId: userId,
      medicineId: medicineId
    };
    return this.http
      .post<ApiResponse<boolean>>(this.deleteUrl, { ...removeMedicine })
      .pipe(map(res => res.data));
  }

  /** 获取吃药时间区分码表 */
  getIntakeTimeCodes(): Observable<CodeItem[]> {
    return this.http
      .get<ApiResponse<CodeItem[]>>(this.codeSearchByIdUrl, { params: { codeTypeId: '001' } })
      .pipe(map(res => res.data));
  }

  /** 获取是否继续服用区分码表 */
  getIntakeFlgCodes(): Observable<CodeItem[]> {
    return this.http
      .get<ApiResponse<CodeItem[]>>(this.codeSearchByIdUrl, { params: { codeTypeId: '002' } })
      .pipe(map(res => res.data));
  }

  /** 根据区分ID获取区分名称 */
  static codeName(codes: CodeItem[], codeId: string): string {
    const found = codes.find(c => c.codeId === codeId);
    return found ? found.codeName : codeId;
  }

  /** 更新每日服用药品数量 */
  updateMedicalRecordForPerday(userId: string): Observable<ApiResponse<boolean>> {
    const updateMedicalRecordForPerday: { userId: string } = {
      userId: userId
    };
    return this.http
      .post<ApiResponse<boolean>>(this.updateMedicalRecordForPerdayUrl, { ...updateMedicalRecordForPerday });
  }
}
