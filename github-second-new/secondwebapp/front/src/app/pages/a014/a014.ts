import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-a014',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './a014.html',
  styleUrl: './a014.scss',
})
export class A014 {
  
  stateFlag: any = "";
  clickCount: any = "";
  ceType: any = "";

  constructor(private readonly route: ActivatedRoute){}
  ngOnInit(): void {
    this.stateFlag = this.route.snapshot.queryParamMap.get('stateFlag');
    this.clickCount = this.route.snapshot.queryParamMap.get('clickCount');
    this.ceType = this.route.snapshot.queryParamMap.get('ceType');
  }


}
