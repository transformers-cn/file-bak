import { Component } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-a007',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './a007.html',
  styleUrl: './a007.scss',
})
export class A007 {}
