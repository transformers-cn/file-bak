import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-a024',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './a024.html',
  styleUrl: './a024.scss',
})
export class A024 {
  ceType: any = "";

  constructor(private readonly route: ActivatedRoute){}
  ngOnInit(): void {
    this.ceType = this.route.snapshot.queryParamMap.get('ceType');
  }

}
