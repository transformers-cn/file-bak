import { Component, OnInit } from "@angular/core";
import { COMPANY_DOMAIN_URL, PRIVACY_INFROMATION_URL } from "../../constants/system.constant";

@Component({
  imports: [],
  selector: 'app-completion-notification',
  styleUrl: './completion-notification.scss',
  templateUrl: './completion-notification.html',
})
export class CompletionNotification implements OnInit {

    readonly COMPANY_DOMAIN_URL = COMPANY_DOMAIN_URL;
    readonly PRIVACY_INFROMATION_URL = PRIVACY_INFROMATION_URL;

    ngOnInit(): void {
        // 何もしない
    }

}