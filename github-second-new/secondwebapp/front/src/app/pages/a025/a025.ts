import { Component } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-a025',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './a025.html',
  styleUrl: './a025.scss',
})
export class A025 {}
