import { Component } from '@angular/core';

@Component({
  selector: 'app-dropdown-panel',
  template: `
    <div class="panel">
      <div class="panel-item">选项 A</div>
      <div class="panel-item">选项 B</div>
      <div class="panel-item">选项 C</div>
    </div>
  `,
  styles: [`
    .panel {
      background: white;
      border-radius: 8px;
      box-shadow: 0 4px 16px rgba(0,0,0,0.15);
      padding: 8px 0;
      min-width: 160px;
    }
    .panel-item {
      padding: 8px 16px;
      cursor: pointer;
    }
    .panel-item:hover { background: #f5f5f5; }
  `]
})
export class DropdownPanelComponent {}