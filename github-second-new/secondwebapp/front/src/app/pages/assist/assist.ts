import { Component } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-assist',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './assist.html',
  styleUrl: './assist.scss',
})
export class Assist {}
