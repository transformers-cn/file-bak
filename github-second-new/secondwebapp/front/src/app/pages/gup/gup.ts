import { Component, Output, EventEmitter, NgZone, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { GupStore } from './gup.store';

@Component({
  selector: 'app-gup',
  standalone: true,
  imports: [CommonModule],
  providers : [GupStore],
  templateUrl: './gup.html',
  styleUrl: './gup.scss',
})
export class Gup {
  @Output() closeEvent = new EventEmitter<void>();
  constructor(private router:Router, private ngZone:NgZone){}
  readonly store = inject(GupStore);

  onClose() {
      this.closeEvent.emit();
  }

}
