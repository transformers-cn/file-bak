import { Component } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-a035',
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './a035.html',
  styleUrl: './a035.scss',
})
export class A035 {}
