import { InjectionToken, Type } from '@angular/core';

export interface PopData {
  title: string;
  content?: string;
}

export interface PopResult {
  action: 'confirm' | 'cancel' | 'closed';
  payload?: any;
}

export const POP_DATA = new InjectionToken<PopData>('POP_DATA');
export const POP_CLOSE_CALLBACK = new InjectionToken<(r: PopResult) => void>('POP_CLOSE_CALLBACK');

/** 调用方传入的组件类型，需实现 PopComponent 接口（可选） */
export type PopComponentType<T = any> = Type<T>;
