import { Component} from '@angular/core';
import { COMPANY_DOMAIN_URL, PRIVACY_INFROMATION_URL } from '../../constants/system.constant';

@Component({
  selector: 'app-include-footer-new7',
  standalone: true,
  imports: [],
  templateUrl: './include-footer-new7.html',
  styleUrl: './include-footer-new7.scss',
})
export class IncludeFooterNew7 {

    readonly COMPANY_DOMAIN_URL = COMPANY_DOMAIN_URL;
    readonly PRIVACY_INFROMATION_URL = PRIVACY_INFROMATION_URL;
}
