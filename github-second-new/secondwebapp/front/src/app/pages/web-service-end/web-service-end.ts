import { Component, inject } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  imports: [],
  standalone: true,
  selector: 'app-web-service-end',
  styleUrl: './web-service-end.scss',
  templateUrl: './web-service-end.html',
})

export class WebServiceEnd {
  private readonly route =  inject(ActivatedRoute);
  private readonly router = inject(Router);

}
