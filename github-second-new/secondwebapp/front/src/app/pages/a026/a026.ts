import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-a026',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './a026.html',
  styleUrl: './a026.scss',
})
export class A026 {
  ankUkehou: any = "";
  sinkiFlg: any = "";

  constructor(private readonly route: ActivatedRoute){}
  ngOnInit(): void {
    this.ankUkehou = this.route.snapshot.queryParamMap.get('ankUkehou');
    this.sinkiFlg = this.route.snapshot.queryParamMap.get('sinkiFlg');
  }




}
