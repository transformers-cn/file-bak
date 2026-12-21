import { Component} from '@angular/core';
import { CommonEvent } from '../../common/common-event';
import { GoogleAnalyticsService } from '../../service/google-analytics-service';


@Component({
  selector: 'app-include-header-C002',
  standalone: true,
  imports: [],
  templateUrl: './include-header-C002.html',
  styleUrl: './include-header-C002.css',
})
export class IncludeHeaderC002 {

    constructor(
        private comEvent: CommonEvent,
        private googleEvent: GoogleAnalyticsService
    ){}

    AccountSearch(){
        this.comEvent.openWin('C005')
    }

    logout():void{
        this.googleEvent.sendEvents("geEventCommon","「ログアウト」ボタン押下");
    }


}
