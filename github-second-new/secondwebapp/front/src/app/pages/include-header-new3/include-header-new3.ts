import { Component, inject } from '@angular/core';
import { GlobalStore } from '../../store/global.store';

@Component({
  selector: 'app-include-header-new3',
  standalone: true,
  templateUrl: './include-header-new3.html',
  styleUrl: './include-header-new3.scss'
})
export class IncludeHeaderNew3 {

    // シグナルストアの取得
  readonly globalStore = inject(GlobalStore);



}
