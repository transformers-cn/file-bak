import { Component } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-a041',
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './a041.html',
  styleUrl: './a041.scss',
})
export class A041 {}
