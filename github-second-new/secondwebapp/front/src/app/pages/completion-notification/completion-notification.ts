import { Component, OnInit } from "@angular/core";
import { IncludeFooterNew7 } from "../include-footer-new7/include-footer-new7";
import { IncludeHeadernew4 } from "../include-header-new4/include-header-new4";

@Component({
  imports: [IncludeFooterNew7,IncludeHeadernew4],
  selector: 'app-completion-notification',
  styleUrl: './completion-notification.scss',
  templateUrl: './completion-notification.html',
})
export class CompletionNotification implements OnInit {

    ngOnInit(): void {
        // 何もしない
    }

}