import { InjectionToken, Type } from '@angular/core';

export interface PopData {
  title: string;
  content?: string;
  requestDto?: any;
}

export interface PopResult {
  action: 'confirm' | 'cancel' | 'closed';
  payload?: any;
}

export const POP_DATA = new InjectionToken<PopData>('POP_DATA');
export const POP_CLOSE_CALLBACK = new InjectionToken<(r: PopResult) => void>('POP_CLOSE_CALLBACK');

/**  PopComponent  */
export type PopComponentType<T = any> = Type<T>;
