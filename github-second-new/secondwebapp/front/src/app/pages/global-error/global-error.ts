import { Component, inject } from '@angular/core';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';
import { ActivatedRoute, Router } from '@angular/router';

type GlobalErrorType = 'DATABASE_ERROR' | 'VALIDATION_ERROR' | 'NETWORK_ERROR' | 'INTERNAL_ERROR' | 'FORBIDDEN' | 'CSRF_INVALID';
const errorTypes: GlobalErrorType[] = [
    'DATABASE_ERROR',
    'VALIDATION_ERROR',
    'NETWORK_ERROR',
    'INTERNAL_ERROR',
    'FORBIDDEN',
    'CSRF_INVALID'
];
const errorMessages: Record<GlobalErrorType, { title: string; message: string }> = {
  DATABASE_ERROR: {
    title: 'データーバースエラー',
    message: 'A database error occurred. Please tyr again later.'
  },
  VALIDATION_ERROR: {
    title: 'Invalid request',
    message: 'The request could not be processed.Please check your input and tyr again.'
  },
  NETWORK_ERROR: {
    title: 'Connection error',
    message: 'The service could not be reached. Check your connection and tyr again.'
  },
  INTERNAL_ERROR: {
    title: 'Unexpected error',
    message: '想定外のエラーが発生しました。<br>ブラウザを閉じて、もう一度ログインしてください。'
  },
  FORBIDDEN: {
    title: 'Access denied',
    message: 'You do not have permission to access this.resource.'
  },
  CSRF_INVALID: {
    title: 'Request validation failed',
    message: 'The security check for this request failed. Reload the page and try again/'
  }
}

@Component({
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  standalone: true,
  selector: 'app-global-error',
  styleUrl: './global-error.scss',
  templateUrl: './global-error.html',
})
export class GlobalError {
  private readonly route =  inject(ActivatedRoute);
  private readonly router = inject(Router);
  readonly error = this.getError();
  
  
  async loadInitForm(): Promise<void> {
    await this.router.navigate(['/index']);
  }

  private getError(): { title: string; message: string } {
    const authError = this.route.snapshot.queryParamMap.get('authError');
    console.log("GlobalError getError()=" + authError)
    if (authError === 'TOKEN_EXPIRED') {
      return {
        title: '',
        message: 'ERR01'
      };
    }
    const requestedType = this.route.snapshot.queryParamMap.get('type');
    const errorType = errorTypes.find((type) => type === requestedType);
    return errorType ? errorMessages[errorType] : errorMessages.INTERNAL_ERROR;
  }
}
