import { Component } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-c000',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './c000.html',
  styleUrl: './c000.scss',
})
export class C000 {}
