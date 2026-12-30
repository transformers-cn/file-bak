import { Component, inject, Input, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { IncludeFooterNew2 } from '../include-footer-new2/include-footer-new2';
import { IncludeFooterNew7 } from '../include-footer-new7/include-footer-new7';
import { UtilityService } from '../../common/utility-service';
import { BusinessMessages } from '../../model';

@Component({
  imports: [IncludeFooterNew2, IncludeFooterNew7],
  standalone: true,
  selector: 'app-global-error',
  styleUrl: './global-error.scss',
  templateUrl: './global-error.html',
})
export class GlobalError implements OnInit {
  private readonly route = inject(ActivatedRoute);
  private readonly router = inject(Router);
  readonly utilityService = inject(UtilityService);

  isFromMS: string = '';
  @Input() errorCode: string = '';
  @Input() messages: BusinessMessages[] = [];

  ngOnInit(): void {
    if (this.errorCode == '') {
      this.errorCode = this.utilityService.nullToEmpty(
        this.route.snapshot.queryParamMap.get('errorCode'),
      );
    }
  }

  async loadInitForm(): Promise<void> {
    await this.router.navigate(['/index']);
  }
}
