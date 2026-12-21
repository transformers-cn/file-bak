import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-show-error-message',
  standalone: true,
  templateUrl: './show-error-message.html',
  styleUrl: './show-error-message.scss'
})
export class showErrorMessage {

  @Input() message: string = '';
}
