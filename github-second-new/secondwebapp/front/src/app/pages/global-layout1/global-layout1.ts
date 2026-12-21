import { Component } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  selector: 'app-global-layout1',
  styleUrl: './global-layout1.scss',
  templateUrl: './global-layout1.html',
})
export class GlobalLayout1 {}
