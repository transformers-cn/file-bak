import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { IncludeHeaderNewStore } from '../include-header-new-store/include-header-new-store';
import { IncludeFooterNewStore } from '../include-footer-new-store/include-footer-new-store';

@Component({
  selector: 'app-a023',
  standalone: true,
  imports: [IncludeHeaderNewStore, IncludeFooterNewStore],
  templateUrl: './a023.html',
  styleUrl: './a023.scss',
})
export class A023 {

  ceType: any = "";

  constructor(private readonly route: ActivatedRoute){}
  ngOnInit(): void {
    this.ceType = this.route.snapshot.queryParamMap.get('ceType');
  }

}
