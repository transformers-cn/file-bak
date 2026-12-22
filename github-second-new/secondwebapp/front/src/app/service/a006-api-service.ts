import { HttpClient, HttpResponse } from '@angular/common/http';
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { BusinessMessages, LoginResponseDto } from '../model';
import {
  A006_DODWNCSV_API_URL,
  A006_DWN_API_URL,
  A006_GETDIGITALORDERFILEID_API_URL,
  A006_GETORDERFILEFLAG_API_URL,
  A006_INIT_API_URL,
  A006_SEL_API_URL,
  A006_SINKIMOSIKOMI_API_URL, A006POPUP_CITATION_API_URL,
  A006POPUP_INIT_API_URL,
  A006POPUP_SEL_API_URL,
} from '../constants/api.url.constant';

export interface A006ResponseInfo {
  nextPage: string;
  errorKbn: string;
  businessMessages: BusinessMessages[];
  a006ResponseDto: A006ResponseDto;
}

export interface A006RequestDto {
  /** 最大検索件数 */
  maxRows: number;
  /** 検索ページ */
  searchPage: number;
  /** 検索契約者名 */
  search_hojin: string;
  /** 検索電話番号１ */
  search_denwa1: string;
  /** 検索電話番号２ */
  search_denwa2: string;
  /** 検索電話番号３ */
  search_denwa3: string;
  searchData: string;
  /** ログイン情報 */
  loginInfo: LoginResponseDto | null;
  /** 申込区分 */
  mowuSikomiKbSelect: string;
  /** 遷移元フラグ（isContractFlg　1： A006契約照会画面、2：A006既契約引用Popup） */
  isContractFlg: string;
  /** 承認番号 */
  aplNo: string;
  /** 画面選択するサプライヤCD */
  searchStoreCD: string;
  /** モード */
  mode: string;
  /** 完了予定月 */
  kanryoNengetsu: string;
  /** 都道府県 */
  knjTdkanji: string;
  /** 申込年月 */
  ankMouym: string;
  /** 整理番号 */
  ankSeino: string;
  /** 電話番号１ */
  ankTelno1: string;
  /** 電話番号２ */
  ankTelno2: string;
  /** 電話番号３ */
  ankTelno3: string;
  /** 注文番号 */
  ankTyumonNo: string;
  /** 電子注文日From */
  orderfileIssueDateFrom: string;
  /** 電子注文日To */
  orderfileIssueDateTo: string;
  /** 電子注文日From */
  orderfileAmountFrom: string;
  /** 電子注文日To */
  orderfileAmountTo: string;
  /** 電子契約区分 */
  digitalcontractFlag: string;
  /** 電子注文区分 */
  digitalorderfileFlag: string;
  /** サプライヤの電子注文区分 */
  storeDigitalorderfileFlag: string;
  /** メンテナンス業務手数料From */
  mf_subtotalFrom: string;
  /** メンテナンス業務手数料To */
  mf_subtotalTo: string;
  /** 手数料From */
  hdl_subtotalFrom: string;
  /** 手数料To */
  hdl_subtotalTo: string;
  /** 他請求From */
  cxl_subtotalFrom: string;
  /** 他請求To */
  cxl_subtotalTo: string;
  /** ステータス */
  contractState: string;
  /** サプライヤ検索POP選択したCD */
  selectedSplCd: string;
  /** サプライヤ検索POP選択した内容 */
  chooseStoreArea: string;
  /** サプライヤ検索POPの「確定」ボタンがクリックされたかどうか*/
  popupSubmitFlg: string;
  /** 引用ボタンflag */
  flag: string;
  /** 解約フラグ */
  kaiFlg: string;
  /** csvボタンflag */
  csvFlag: string;
  /** テーブル更新日付 */
  ankTblksnymd: string;
  /** 検索用契約者名 */
  kensakuKeiyakusyaName: string;
  /** 検索用法人名 */
  knjKenkeinam: string;
  /** 検索用市区郡町村 */
  knjSkkanji: string;
  /** 検索用電話番号 */
  ankKentelno: string;
  /** 契約照会の新規審査申込のフラグ */
  sinkiFlg: string;
  /** 判断用契約者名（フリカナ） */
  knjKenkeinamFlg: string;
  /* 完了予定月 */
  kanryoNengetsuCollectionSelect: CTSDto[];
  /* 都道府県 */
  knjTdkanjiCollectionSelect: CTSDto[];
  /* ステータス */
  stateListCollectionSelect: CTSDto[];
  /* ストア検索 */
  storeListCollectionSelect: CTSDto[];
  /* 電子契約区分 */
  digitalcontractListCollectionSelect: CTSDto[];
  /* 電子注文区分 */
  digitalorderfileListCollectionSelect: CTSDto[];
  /** 契約内容照会Dto */
  a006Dto: A006Dto;
  /** 実体bean「A027Dto01」 */
  a027Dto01: A027Dto01;
  /** 実体bean「A026Dto01」 */
  a026Dto01: A026Dto01;
  /** 前回レスポンス */
  previousResponse: A006ResponseDto;
}

export interface A026Dto01 {}

export interface A027Dto01 {}

export interface A006ResponseDto {
  /**検索結果レコード件数  **/
  itemsCount: number;
  /**  検索ページ  **/
  pageCountNum: number;
  /**  検索ページ(MIN) **/
  minPageNum: number;
  /**  検索ページ(MAX) **/
  maxPageNum: number;
  /**  ページ(MAX) **/
  maxPageCount: number;
  /** 表示件数 **/
  pageSize: number;
  /* 検索一覧リスト */
  a006List: A006Dto[];
  /* 完了予定月 */
  kanryoNengetsuCollectionSelect: CTSDto[];
  /* 都道府県 */
  knjTdkanjiCollectionSelect: CTSDto[];
  /* ステータス */
  stateListCollectionSelect: CTSDto[];
  /* 電子契約区分 */
  digitalcontractListCollectionSelect: CTSDto[];
  /* 電子注文区分 */
  digitalorderfileListCollectionSelect: CTSDto[];
  /* ストア検索 */
  storeListCollectionSelect: CTSDto[];
  /* ログインサプライヤCD */
  loginCD_hasKeiyaku: string;
  /* 部署選択リストの件数 */
  storeListSize: string;
  /* 検索条件「メンテナンス業務手数料」の入力欄が表示要否フラグ（1：表示要、0：表示不要） */
  searchInput_mf: string;
  /* 検索条件「手数料等」の入力欄が表示要否フラグ（1：表示要、0：表示不要） */
  searchInput_hdl: string;
  /* 検索条件「他請求」の入力欄が表示要否フラグ（1：表示要、0：表示不要） */
  searchInput_cxl: string;
  /* csvボタンflag */
  csvFlag: string;
  /* 引用ボタンflag */
  flag: string;
  /* テーブル更新日付 */
  ankTblksnymd: string;
  /* 支払完了 */
  kanryoNengetsu: string;
  /* 検索契約者名 */
  kensakuKeiyakusyaName: string;
  /* 検索用都道府県 */
  knjTdkanji: string;
  /* 検索用市区郡町村 */
  knjSkkanji: string;
  /* ステータス */
  contractState: string;
  /* 検索結果 */
  searchDataResult: string;
  /* 電子ダウンロードコード */
  digitalorderfileId: string;
  /* 1：電子注文利用＝可、0：電子注文利用＝不可 */
  orderFileFlag: string;
  /* ステータス */
  state: boolean;
  /* メッセージフラグ */
  msgflg: string;
}

export interface CTSDto {
  elementID: string;
  elementName: string;
  elementCode: string;
}

export interface A006Dto {
  kiKan: string;
  /** 区分 */
  flag: string;
  /** 契約営業部コード */
  ankKeieigcd: string;
  /** 契約番号 */
  ankKeino: string;
  /** 契約番号 */
  ankKeino1: string;
  /** 業務区分 */
  ankGkbn: string;
  /** 検収番号 */
  ankKenno: string;
  /** サーバ更新日付 */
  ankSvksnymd: string;
  /** ストアコード */
  ankStrcd: string;
  /** マスタ種別 */
  ankMshu: string;
  /** 相手先契約営業部コード */
  ankAkeieigcd: string;
  /** 相手先契約番号 */
  ankAkeino: string;
  /** 契約者名 */
  knjKeinam: string;
  /** 検索用契約者名 */
  knjKenkeinam: string;
  /** 検索用契約者名カナ、個人変換後で検索 */
  knjKenkeinam_Kojin: string;
  /** 郵便番号 */
  ankZipno: string;
  /** 住所 */
  knjJusho: string;
  /** 電話番号 */
  ankTelno: string;
  /** 電話番号1 */
  ankTelno1: string;
  /** 電話番号2 */
  ankTelno2: string;
  /** 電話番号3 */
  ankTelno3: string;
  /** 屋号 */
  knjYago: string;
  /** 顧客番号 */
  ankKokno: string;
  /** 契約日 */
  ankKeiymd: string;
  /** 頭金 */
  numAtamakin: string;
  /** 差引残高 */
  numSashizan: string;
  /** クレジット料 */
  numCreryo: string;
  /** 契約金額 */
  numKeikin: string;
  /** 月額 */
  numGetgak: string;
  /** 契約回数 */
  numKeicnt: string;
  /** 支払日 */
  ankShihabi: string;
  /** 商品名 */
  knjHinnam: string;
  /** 制度 */
  knjSeido: string;
  /** 完了年月 */
  ankKanym: string;
  /** 想定残高（前） */
  numSotzanzen: string;
  /** 想定残高（後） */
  numSotzango: string;
  /** 想定残高（後）(DBへ取得後に編集しない) */
  numSotzangoDb: string;
  /** 検索用電話番号 */
  ankKentelno: string;
  /** 個人法人区分 */
  ankKohokbn: string;
  /** 契約者名表示区分 */
  ankKeinamkbn: string;
  /** 申込年月,注文番号前 */
  ankMouym: string;
  /** 整理番号,注文番号後 */
  ankSeino: string;
  /** 検索用現在年月 */
  nengetsu: string;
  /** 検索用前年月 */
  zennengetsu: string;
  /** 検索用ストアコード */
  storeCode: string;
  /** 検索用完了予定月 */
  kanryoNengetsu: string;
  /** 検索用契約者名 */
  kensakuKeiyakusyaName: string;
  /** 検索用都道府県 */
  knjTdkanji: string;
  /** 検索用市区郡町村 */
  knjSkkanji: string;
  /** 検索用注文番号 */
  ankTyumonNo: string;
  /** 検索用法人区分 */
  houjinKubun: string;
  /** テーブル更新日付 */
  ankTblksnymd: string;
  /** 備考 */
  biko: string;
  /** 検索用申込日西暦 */
  ankMouymSei: string;
  /** 検索用申込日和暦 */
  ankMouymWa: string;
  /** 本社コード */
  sumCd: string;
  // 月額/支払総額
  moneyAmt: string;
  /** ITO取引先コード */
  applicantNo: string;
  /** 外部申込担当者コード */
  gaibutantouCd: string;
  /** 検索用支店/営業所 */
  searchShiten: string;
  /** 事業所名 */
  knjjiGyosyonamn: string;
  /** 住所 */
  storeAddress: string;
  /** フラグ(1:本店集計) */
  hotenFlag: string;
  /** ステータス(契約) */
  anksts_a: string;
  constKnjbushukjnm: string;
  constAnkkata: string;
  /** 本店ストアコード */
  ankHontencd: string;
  /** ステータス(契約照会画面で検索条件) */
  contractState: string;
  /** ストア検索(契約照会画面で検索条件) */
  searchStoreCD: string;
  /** 満了日 */
  ankmanriobi: string;
  /** 満了日指定 */
  manriobishitei: string;
  /** 更新したダミー日付 */
  anktblksnymd: string;
  /** 完了年月(DBから値) */
  ankkanym_DB: string;
  // 賃借人（甲） 勤務先部署名カナ
  syakukinmuKana: string;
  // 見做し法人フラグ
  cropFlg: string;
  /** 物件一覧 */
  itemSub: A006SubDto[];
  /** 選択ボタンフラグ */
  selBtnFlg: string;
  /** 解約フラグ */
  closeFlg: string;
  /** 契約番号（引数） */
  ankKeino_p: string;
  /** 税率区分 */
  taxkbn: string;
  /** ストア名 */
  knjstrnamn: string;
  /** 検索用サプライヤコード１３桁 */
  searchAnkSplCd13: string;
  /** CSVダウンロード用：入力引数.起動メニュー制御（社内社外区分） */
  sanyoAgent: string;
  /** 検索用サプライヤ本社コード */
  searchAnkSplhonhanCd: string;
  /** 検索用サプライヤ営業所コード */
  searchAnkSplbuegyCd: string;
  /** サプライヤ本社コード */
  ankSplhonhanCd: string;
  /** サプライヤ営業所コード */
  ankSplbuegyCd: string;
  /** 契約番号（統合前） */
  ankKeiOld: string;
  /** 顧客取引先番号 */
  cuspayNo: string;
  /** 顧客取引先部署番号 */
  cuspayDepNo: string;
  /** 保守契約区分（メンテ有無） */
  mfstcntckbnMntpre: string;
  /** 代理受領 */
  agencyrecv: string;
  /** 再リース回数 */
  numleasecnt: string;
  /** 販売店名 */
  dealernm: string;
  /** 供給先名１ */
  supplynm1: string;
  /** 供給先名2 */
  supplynm2: string;
  /** 様式番号 */
  yoshikiNo: string;
  /** 提携マス番号 */
  coopmsNo: string;
  /** 様式種類 */
  torihikisyuruikbn: string;
  /** 様式名称 */
  indYoshikiName: string;
  /** 保守契約区分（メンテ有無）表示 */
  mfstcntckbnMntpreNm: string;
  /** 代理受領表示 */
  agencyrecvNm: string;
  /** is daikin flag */
  daikinFlag: string;
  /** 月額（初回） */
  getGakfst: string;
  /** 検収日 */
  ankKenmd: string;
  /** 検索用グループコード */
  searchAnkSplGrpCd: string;
  /** 入力引数・検収開始日 */
  inAnkkenmdFr: string;
  /** 入力引数・検収終了日 */
  inAnkkenmdTo: string;
  /** 入力引数・満了開始日 */
  inAnkmanriobiFr: string;
  /** 入力引数・満了終了日 */
  inAnkmanriobiTo: string;
  /** 参照範囲区分 */
  ankRange: string;
  /** 呼出元画面区分 (契約照会) */
  isContractFlg: string;
  /** 旧契約番号 */
  ankKeinoOld: string;
  /** SECOND取引種類区分 */
  sec_torihikisyuruikbn: string;
  zangoMsg: string;
  /** サプライヤコード */
  supplierCd: string;
  /** サプライヤ名 */
  supplierName: string;
  /** SECOND利用区分 */
  ankSecondRkbn: string;
  /* 電子契約区分 */
  digitalcontractFlag: string;
  /* 電子注文区分 */
  digitalorderfileFlag: string;
  /* 電子注文日検索用 */
  orderfileIssueDateTo: string;
  orderfileIssueDateFrom: string;
  /* 電子注文金額検索用 */
  orderfileAmountTo: string;
  orderfileAmountFrom: string;
  /* 電子契約区分表示名 */
  digitalcontractNm: string;
  /* 電子注文区分表示名 */
  digitalorderfileNm: string;
  /* 電子注文書ダウンロード区分 */
  orderfileDownloadFlag: string;
  /* 電子注文項目表示区分 */
  digitalorderfileShowFlag: string;
  /* 添付ファイル区分 */
  aplfileFlag: string;
  /* 電子注文書ID */
  digitalorderfileId: string;
  /* 電子注文日 */
  orderfileIssueDate: string;
  /* 電子注文金額 */
  orderfileAmount: string;
  /* 消費税 */
  sumItemPriceTax: string;
  /* サプライヤの電子注文区分 */
  storeDigitalorderfileFlag: string;
  /** メンテナンス業務手数料（税抜） */
  mf_subtotal: string;
  /** メンテナンス業務手数料（税抜）From */
  mf_subtotalFrom: string;
  /** メンテナンス業務手数料（税抜）To */
  mf_subtotalTo: string;
  /** 手数料（税抜） */
  hdl_subtotal: string;
  /** 手数料（税抜）From */
  hdl_subtotalFrom: string;
  /** 手数料（税抜）To */
  hdl_subtotalTo: string;
  /** 他請求（税抜） */
  cxl_subtotal: string;
  /** 他請求（税抜）From */
  cxl_subtotalFrom: string;
  /** 他請求（税抜）To */
  cxl_subtotalTo: string;
  /** 「メンテナンス業務手数料」の表示有無(1：表示、0：非表示) */
  mf_showFlg: string;
  /** 「手数料等」の表示有無(1：表示、0：非表示) */
  hdl_showFlg: string;
  /** 「他請求」の表示有無(1：表示、0：非表示) */
  cxl_showFlg: string;
  /** SQL検索条件に保守料の有無(1：有、0：無) */
  searchExists_mf: string;
  /** SQL検索条件に手数料の有無(1：有、0：無) */
  searchExists_hdl: string;
  /** SQL検索条件に他請求の有無(1：有、0：無) */
  searchExists_cxl: string;
}

export interface A006SubDto {
  /** 物件番号 */
  ankbushucd: string;
  /** 商品名 */
  knjbushukjnm: string;
  /** メーカー */
  knjmekanm: string;
  /** 製造番号 */
  ankseizaonum: string;
  /** 型式 */
  ankkata: string;
  /** 台数 */
  numtaisuu: string;
  /** 設置先 */
  knjsechijusho: string;
  /** 検収番号 */
  ankkenno: string;
  /** ステータス(物件) */
  anksts_b: string;
  /** 残価 */
  ankzanka: string;
}

export interface PageEvent {
  num: number;
  btnNm: string;
}

@Injectable({ providedIn: 'root' })
export class A006ApiService {
  private readonly http = inject(HttpClient);

  doInit(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006_INIT_API_URL, a006RequestDto);
  }

  doSearch(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006_SEL_API_URL, a006RequestDto);
  }

  doSinkiMosikomi(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006_SINKIMOSIKOMI_API_URL, a006RequestDto);
  }

  doDwn(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006_DWN_API_URL, a006RequestDto);
  }

  exportCsv(a006RequestDto: A006RequestDto): Observable<HttpResponse<Blob>> {
    return this.http.post(A006_DODWNCSV_API_URL, a006RequestDto, {
      responseType: 'blob',
      observe: 'response',
    });
  }

  doGetOrderFileFlag(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006_GETORDERFILEFLAG_API_URL, a006RequestDto);
  }

  doGetDigitalorderfileId(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006_GETDIGITALORDERFILEID_API_URL, a006RequestDto);
  }

  doPopupInit(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006POPUP_INIT_API_URL, a006RequestDto);
  }

  doPopupSearch(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006POPUP_SEL_API_URL, a006RequestDto);
  }

  doPopupCitation(a006RequestDto: A006RequestDto): Observable<A006ResponseInfo> {
    return this.http.post<A006ResponseInfo>(A006POPUP_CITATION_API_URL, a006RequestDto);
  }
}
