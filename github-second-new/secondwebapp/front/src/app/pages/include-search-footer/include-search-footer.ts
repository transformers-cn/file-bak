import { Component, Input, Output, EventEmitter, computed } from '@angular/core';
import { SearchCommonForm } from '../../model';

export interface PageEvent {
  num: number;
  btnNm: string;
}

@Component({
  selector: 'app-include-search-footer',
  standalone: true,
  templateUrl: './include-search-footer.html',
  styleUrl: './include-search-footer.scss'
})
export class IncludeSearchFooter {
 @Input() form: SearchCommonForm = {
    /** 検索ページ  **/
    pageCountNum: 1,
    /** 検索ページ(MIN) **/
    minPageNum: 1,
    /** 検索ページ(MAX) **/
    maxPageNum: 6,
    /** ページ(MAX数) **/
    maxPageCount: 8,
    /** 総ページ数 **/
    pagesCount: 8,
  }

  @Output() pageChanged = new EventEmitter<PageEvent>();

  ngOnChanges() {
    this.pageNumbers (this.form);
  }

  pageNumbers (searchForm: SearchCommonForm) {
    const { minPageNum, maxPageNum } = searchForm;
    if (minPageNum > maxPageNum) return [];

    const pages: number[] = [];
    for (let i = minPageNum; i <= maxPageNum-1; i++) {
      pages.push(i);
    }
    return pages;
  }

  goToPage(page: number): void {
    if (page != this.form.pageCountNum) {
      this.pageChanged.emit({num: page, btnNm: 'NUM'});
    }
  }

  goToPreviousPage(): void {
    if (this.form.pageCountNum > 1) {
      this.pageChanged.emit({num: this.form.pageCountNum - 1, btnNm: 'PRE'});
    }
  }

  goToNextPage(): void {
    if (this.form.pageCountNum < this.form.pagesCount) {
      this.pageChanged.emit({num: this.form.pageCountNum + 1, btnNm: 'NEX'});
    }
  }
}
