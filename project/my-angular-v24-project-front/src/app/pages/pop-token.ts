import { InjectionToken } from '@angular/core';

export interface PopData {
  title: string;
  content: string;
}

export interface PopResult {
  action: 'confirm' | 'cancel' | 'closed';
  payload?: any;
}

export const POP_DATA = new InjectionToken<PopData>('POP_DATA');