import { Component } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-search-shiten',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './search-shiten.html',
  styleUrl: './search-shiten.scss',
})
export class SearchShiten {}
