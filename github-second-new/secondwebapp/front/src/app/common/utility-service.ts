import { Injectable } from "@angular/core";
import { SearchCommonForm } from '../model';

@Injectable({ providedIn: 'root' })
export class UtilityService {
  //**    UNICODE中に半角文字と全角文字の対照テーブル　ONE　*/
  readonly BDictionary: number[][] = [
    [0x0020, 0x3000], //         :
    [0x2015, 0x2015], // ―
    [0x2010, 0x2010], // ‐
    [0xff0d, 0xff0d], // －
    [0x0021, 0xff01], //      !  :  ！
    [0x0022, 0x2033], //      "  :  ″
    [0x0023, 0xff03], //      #  :  ＃
    [0x0024, 0xff04], //      $  :  ＄
    [0x0025, 0xff05], //      %  :  ％
    [0x0026, 0xff06], //      &  :  ＆
    [0x0027, 0x2019], //      '  :  ’
    [0x0028, 0xff08], //      (  :  （
    [0x0029, 0xff09], //      )  :  ）
    [0x002a, 0xff0a], //      *  :  ＊
    [0x002b, 0xff0b], //      +  :  ＋
    [0x002c, 0xff0c], //      ,  :  ，
    [0x002d, 0xff0d], //      -  :  －
    [0x002e, 0xff0e], //      .  :  ．
    [0x002f, 0xff0f], //      /  :  ／
    [0x0030, 0xff10], //      0  :  ０
    [0x0031, 0xff11], //      1  :  １
    [0x0032, 0xff12], //      2  :  ２
    [0x0033, 0xff13], //      3  :  ３
    [0x0034, 0xff14], //      4  :  ４
    [0x0035, 0xff15], //      5  :  ５
    [0x0036, 0xff16], //      6  :  ６
    [0x0037, 0xff17], //      7  :  ７
    [0x0038, 0xff18], //      8  :  ８
    [0x0039, 0xff19], //      9  :  ９
    [0x003a, 0xff1a], //      :  :  ：
    [0x003b, 0xff1b], //      ;  :  ；
    [0x003c, 0xff1c], //      <  :  ＜
    [0x003d, 0xff1d], //      =  :  ＝
    [0x003e, 0xff1e], //      >  :  ＞
    [0x003f, 0xff1f], //      ?  :  ？
    [0x0040, 0xff20], //      @  :  ＠
    [0x0041, 0xff21], //      A  :  Ａ
    [0x0042, 0xff22], //      B  :  Ｂ
    [0x0043, 0xff23], //      C  :  Ｃ
    [0x0044, 0xff24], //      D  :  Ｄ
    [0x0045, 0xff25], //      E  :  Ｅ
    [0x0046, 0xff26], //      F  :  Ｆ
    [0x0047, 0xff27], //      G  :  Ｇ
    [0x0048, 0xff28], //      H  :  Ｈ
    [0x0049, 0xff29], //      I  :  Ｉ
    [0x004a, 0xff2a], //      J  :  Ｊ
    [0x004b, 0xff2b], //      K  :  Ｋ
    [0x004c, 0xff2c], //      L  :  Ｌ
    [0x004d, 0xff2d], //      M  :  Ｍ
    [0x004e, 0xff2e], //      N  :  Ｎ
    [0x004f, 0xff2f], //      O  :  Ｏ
    [0x0050, 0xff30], //      P  :  Ｐ
    [0x0051, 0xff31], //      Q  :  Ｑ
    [0x0052, 0xff32], //      R  :  Ｒ
    [0x0053, 0xff33], //      S  :  Ｓ
    [0x0054, 0xff34], //      T  :  Ｔ
    [0x0055, 0xff35], //      U  :  Ｕ
    [0x0056, 0xff36], //      V  :  Ｖ
    [0x0057, 0xff37], //      W  :  Ｗ
    [0x0058, 0xff38], //      X  :  Ｘ
    [0x0059, 0xff39], //      Y  :  Ｙ
    [0x005a, 0xff3a], //      Z  :  Ｚ
    [0x005b, 0xff3b], //      [  :  ［
    [0x005c, 0xff3c], //      \  :  ＼
    [0x005d, 0xff3d], //      ]  :  ］
    [0x005e, 0xff3e], //      ^  :  ＾
    [0x005f, 0xff3f], //      _  :  ＿
    [0x0060, 0xff40], //      `  :  ｀
    [0x0061, 0xff41], //      a  :  ａ
    [0x0062, 0xff42], //      b  :  ｂ
    [0x0063, 0xff43], //      c  :  ｃ
    [0x0064, 0xff44], //      d  :  ｄ
    [0x0065, 0xff45], //      e  :  ｅ
    [0x0066, 0xff46], //      f  :  ｆ
    [0x0067, 0xff47], //      g  :  ｇ
    [0x0068, 0xff48], //      h  :  ｈ
    [0x0069, 0xff49], //      i  :  ｉ
    [0x006a, 0xff4a], //      j  :  ｊ
    [0x006b, 0xff4b], //      k  :  ｋ
    [0x006c, 0xff4c], //      l  :  ｌ
    [0x006d, 0xff4d], //      m  :  ｍ
    [0x006e, 0xff4e], //      n  :  ｎ
    [0x006f, 0xff4f], //      o  :  ｏ
    [0x0070, 0xff50], //      p  :  ｐ
    [0x0071, 0xff51], //      q  :  ｑ
    [0x0072, 0xff52], //      r  :  ｒ
    [0x0073, 0xff53], //      s  :  ｓ
    [0x0074, 0xff54], //      t  :  ｔ
    [0x0075, 0xff55], //      u  :  ｕ
    [0x0076, 0xff56], //      v  :  ｖ
    [0x0077, 0xff57], //      w  :  ｗ
    [0x0078, 0xff58], //      x  :  ｘ
    [0x0079, 0xff59], //      y  :  ｙ
    [0x007a, 0xff5a], //      z  :  ｚ
    [0x007b, 0xff5b], //      {  :  ｛
    [0x007c, 0xff5c], //      |  :  ｜
    [0x007d, 0xff5d], //      }  :  ｝
    [0x007e, 0xff5e], //      ~  :  ～
    [0xff61, 0x3002], //      ｡  :  。
    [0xff62, 0x300c], //      ｢  :  「
    [0xff63, 0x300d], //      ｣  :  」
    [0xff64, 0x3001], //      ､  :  、
    [0xff65, 0x30fb], //      ･  :  ・
    [0xff66, 0x30f2], //      ｦ  :  ヲ
    [0xff67, 0x30a1], //      ｧ  :  ァ
    [0xff68, 0x30a3], //      ｨ  :  ィ
    [0xff69, 0x30a5], //      ｩ  :  ゥ
    [0xff6a, 0x30a7], //      ｪ  :  ェ
    [0xff6b, 0x30a9], //      ｫ  :  ォ
    [0xff6c, 0x30e3], //      ｬ  :  ャ
    [0xff6d, 0x30e5], //      ｭ  :  ュ
    [0xff6e, 0x30e7], //      ｮ  :  ョ
    [0xff6f, 0x30c3], //      ｯ  :  ッ
    [0xff70, 0x30fc], //      ｰ  :  ー
    [0xff71, 0x30a2], //      ｱ  :  ア
    [0xff72, 0x30a4], //      ｲ  :  イ
    [0xff73, 0x30a6], //      ｳ  :  ウ
    [0xff74, 0x30a8], //      ｴ  :  エ
    [0xff75, 0x30aa], //      ｵ  :  オ
    [0xff76, 0x30ab], //      ｶ  :  カ
    [0xff77, 0x30ad], //      ｷ  :  キ
    [0xff78, 0x30af], //      ｸ  :  ク
    [0xff79, 0x30b1], //      ｹ  :  ケ
    [0xff7a, 0x30b3], //      ｺ  :  コ
    [0xff7b, 0x30b5], //      ｻ  :  サ
    [0xff7c, 0x30b7], //      ｼ  :  シ
    [0xff7d, 0x30b9], //      ｽ  :  ス
    [0xff7e, 0x30bb], //      ｾ  :  セ
    [0xff7f, 0x30bd], //      ｿ  :  ソ
    [0xff80, 0x30bf], //      ﾀ  :  タ
    [0xff81, 0x30c1], //      ﾁ  :  チ
    [0xff82, 0x30c4], //      ﾂ  :  ツ
    [0xff83, 0x30c6], //      ﾃ  :  テ
    [0xff84, 0x30c8], //      ﾄ  :  ト
    [0xff85, 0x30ca], //      ﾅ  :  ナ
    [0xff86, 0x30cb], //      ﾆ  :  ニ
    [0xff87, 0x30cc], //      ﾇ  :  ヌ
    [0xff88, 0x30cd], //      ﾈ  :  ネ
    [0xff89, 0x30ce], //      ﾉ  :  ノ
    [0xff8a, 0x30cf], //      ﾊ  :  ハ
    [0xff8b, 0x30d2], //      ﾋ  :  ヒ
    [0xff8c, 0x30d5], //      ﾌ  :  フ
    [0xff8d, 0x30d8], //      ﾍ  :  ヘ
    [0xff8e, 0x30db], //      ﾎ  :  ホ
    [0xff8f, 0x30de], //      ﾏ  :  マ
    [0xff90, 0x30df], //      ﾐ  :  ミ
    [0xff91, 0x30e0], //      ﾑ  :  ム
    [0xff92, 0x30e1], //      ﾒ  :  メ
    [0xff93, 0x30e2], //      ﾓ  :  モ
    [0xff94, 0x30e4], //      ﾔ  :  ヤ
    [0xff95, 0x30e6], //      ﾕ  :  ユ
    [0xff96, 0x30e8], //      ﾖ  :  ヨ
    [0xff97, 0x30e9], //      ﾗ  :  ラ
    [0xff98, 0x30ea], //      ﾘ  :  リ
    [0xff99, 0x30eb], //      ﾙ  :  ル
    [0xff9a, 0x30ec], //      ﾚ  :  レ
    [0xff9b, 0x30ed], //      ﾛ  :  ロ
    [0xff9c, 0x30ef], //      ﾜ  :  ワ
    [0xff9d, 0x30f3], //      ﾝ  :  ン
    [0xff9e, 0x309b], //      ﾞ  :  ゛
    [0xff9f, 0x309c], //      ﾟ  :  ゜
  ];

  /** UNICODE中に半角文字と全角文字の対照テーブル　TWO　*/
  readonly DbDictionary: number[][] = [
    [0x2010, 0x002d], //  ‐  :  -
    [0x2015, 0x002d], //  ー  :  -
    [0x2019, 0x0027], //  ’  :  '
    [0x2033, 0x0022], //  ″  :  "
    [0x3000, 0x0020], //  　  :
    [0x3001, 0xff64], //  、  :  ､
    [0x3002, 0xff61], //  。  :  ｡
    [0x300c, 0xff62], //  「  :  ｢
    [0x300d, 0xff63], //  」  :  ｣
    [0x309b, 0xff9e], //  ゛  :  ﾞ
    [0x309c, 0xff9f], //  ゜  :  ﾟ
    [0x30a1, 0xff67], //  ァ  :  ｧ
    [0x30a2, 0xff71], //  ア  :  ｱ
    [0x30a3, 0xff68], //  ィ  :  ｨ
    [0x30a4, 0xff72], //  イ  :  ｲ
    [0x30a5, 0xff69], //  ゥ  :  ｩ
    [0x30a6, 0xff73], //  ウ  :  ｳ
    [0x30a7, 0xff6a], //  ェ  :  ｪ
    [0x30a8, 0xff74], //  エ  :  ｴ
    [0x30a9, 0xff6b], //  ォ  :  ｫ
    [0x30aa, 0xff75], //  オ  :  ｵ
    [0x30ab, 0xff76], //  カ  :  ｶ
    [0x30ad, 0xff77], //  キ  :  ｷ
    [0x30af, 0xff78], //  ク  :  ｸ
    [0x30b1, 0xff79], //  ケ  :  ｹ
    [0x30b3, 0xff7a], //  コ  :  ｺ
    [0x30b5, 0xff7b], //  サ  :  ｻ
    [0x30b7, 0xff7c], //  シ  :  ｼ
    [0x30b9, 0xff7d], //  ス  :  ｽ
    [0x30bb, 0xff7e], //  セ  :  ｾ
    [0x30bd, 0xff7f], //  ソ  :  ｿ
    [0x30bf, 0xff80], //  タ  :  ﾀ
    [0x30c1, 0xff81], //  チ  :  ﾁ
    [0x30c3, 0xff6f], //  ッ  :  ｯ
    [0x30c4, 0xff82], //  ツ  :  ﾂ
    [0x30c6, 0xff83], //  テ  :  ﾃ
    [0x30c8, 0xff84], //  ト  :  ﾄ
    [0x30ca, 0xff85], //  ナ  :  ﾅ
    [0x30cb, 0xff86], //  ニ  :  ﾆ
    [0x30cc, 0xff87], //  ヌ  :  ﾇ
    [0x30cd, 0xff88], //  ネ  :  ﾈ
    [0x30ce, 0xff89], //  ノ  :  ﾉ
    [0x30cf, 0xff8a], //  ハ  :  ﾊ
    [0x30d2, 0xff8b], //  ヒ  :  ﾋ
    [0x30d5, 0xff8c], //  フ  :  ﾌ
    [0x30d8, 0xff8d], //  ヘ  :  ﾍ
    [0x30db, 0xff8e], //  ホ  :  ﾎ
    [0x30de, 0xff8f], //  マ  :  ﾏ
    [0x30df, 0xff90], //  ミ  :  ﾐ
    [0x30e0, 0xff91], //  ム  :  ﾑ
    [0x30e1, 0xff92], //  メ  :  ﾒ
    [0x30e2, 0xff93], //  モ  :  ﾓ
    [0x30e3, 0xff6c], //  ャ  :  ｬ
    [0x30e4, 0xff94], //  ヤ  :  ﾔ
    [0x30e5, 0xff6d], //  ュ  :  ｭ
    [0x30e6, 0xff95], //  ユ  :  ﾕ
    [0x30e7, 0xff6e], //  ョ  :  ｮ
    [0x30e8, 0xff96], //  ヨ  :  ﾖ
    [0x30e9, 0xff97], //  ラ  :  ﾗ
    [0x30ea, 0xff98], //  リ  :  ﾘ
    [0x30eb, 0xff99], //  ル  :  ﾙ
    [0x30ec, 0xff9a], //  レ  :  ﾚ
    [0x30ed, 0xff9b], //  ロ  :  ﾛ
    [0x30ef, 0xff9c], //  ワ  :  ﾜ
    [0x30f2, 0xff66], //  ヲ  :  ｦ
    [0x30f3, 0xff9d], //  ン  :  ﾝ
    [0x30fb, 0xff65], //  ・  :  ･
    [0x30fc, 0xff70], //  ー  :  ｰ
    [0xff01, 0x0021], //  ！  :  !
    [0xff03, 0x0023], //  ＃  :  #
    [0xff04, 0x0024], //  ＄  :  $
    [0xff05, 0x0025], //  ％  :  %
    [0xff06, 0x0026], //  ＆  :  &
    [0xff08, 0x0028], //  （  :  (
    [0xff09, 0x0029], //  ）  :  )
    [0xff0a, 0x002a], //  ＊  :  *
    [0xff0b, 0x002b], //  ＋  :  +
    [0xff0c, 0x002c], //  ，  :  ,
    [0xff0d, 0x002d], //  －  :  -
    [0xff0e, 0x002e], //  ．  :  .
    [0xff0f, 0x002f], //  ／  :  /
    [0xff10, 0x0030], //  ０  :  0
    [0xff11, 0x0031], //  １  :  1
    [0xff12, 0x0032], //  ２  :  2
    [0xff13, 0x0033], //  ３  :  3
    [0xff14, 0x0034], //  ４  :  4
    [0xff15, 0x0035], //  ５  :  5
    [0xff16, 0x0036], //  ６  :  6
    [0xff17, 0x0037], //  ７  :  7
    [0xff18, 0x0038], //  ８  :  8
    [0xff19, 0x0039], //  ９  :  9
    [0xff1a, 0x003a], //  ：  :  :
    [0xff1b, 0x003b], //  ；  :  ;
    [0xff1c, 0x003c], //  ＜  :  <
    [0xff1d, 0x003d], //  ＝  :  =
    [0xff1e, 0x003e], //  ＞  :  >
    [0xff1f, 0x003f], //  ？  :  ?
    [0xff20, 0x0040], //  ＠  :  @
    [0xff21, 0x0041], //  Ａ  :  A
    [0xff22, 0x0042], //  Ｂ  :  B
    [0xff23, 0x0043], //  Ｃ  :  C
    [0xff24, 0x0044], //  Ｄ  :  D
    [0xff25, 0x0045], //  Ｅ  :  E
    [0xff26, 0x0046], //  Ｆ  :  F
    [0xff27, 0x0047], //  Ｇ  :  G
    [0xff28, 0x0048], //  Ｈ  :  H
    [0xff29, 0x0049], //  Ｉ  :  I
    [0xff2a, 0x004a], //  Ｊ  :  J
    [0xff2b, 0x004b], //  Ｋ  :  K
    [0xff2c, 0x004c], //  Ｌ  :  L
    [0xff2d, 0x004d], //  Ｍ  :  M
    [0xff2e, 0x004e], //  Ｎ  :  N
    [0xff2f, 0x004f], //  Ｏ  :  O
    [0xff30, 0x0050], //  Ｐ  :  P
    [0xff31, 0x0051], //  Ｑ  :  Q
    [0xff32, 0x0052], //  Ｒ  :  R
    [0xff33, 0x0053], //  Ｓ  :  S
    [0xff34, 0x0054], //  Ｔ  :  T
    [0xff35, 0x0055], //  Ｕ  :  U
    [0xff36, 0x0056], //  Ｖ  :  V
    [0xff37, 0x0057], //  Ｗ  :  W
    [0xff38, 0x0058], //  Ｘ  :  X
    [0xff39, 0x0059], //  Ｙ  :  Y
    [0xff3a, 0x005a], //  Ｚ  :  Z
    [0xff3b, 0x005b], //  ［  :  [
    [0xff3c, 0x005c], //  ＼  :  \
    [0xff3d, 0x005d], //  ］  :  ]
    [0xff3e, 0x005e], //  ＾  :  ^
    [0xff3f, 0x005f], //  ＿  :  _
    [0xff40, 0x0060], //  ｀  :  `
    [0xff41, 0x0061], //  ａ  :  a
    [0xff42, 0x0062], //  ｂ  :  b
    [0xff43, 0x0063], //  ｃ  :  c
    [0xff44, 0x0064], //  ｄ  :  d
    [0xff45, 0x0065], //  ｅ  :  e
    [0xff46, 0x0066], //  ｆ  :  f
    [0xff47, 0x0067], //  ｇ  :  g
    [0xff48, 0x0068], //  ｈ  :  h
    [0xff49, 0x0069], //  ｉ  :  i
    [0xff4a, 0x006a], //  ｊ  :  j
    [0xff4b, 0x006b], //  ｋ  :  k
    [0xff4c, 0x006c], //  ｌ  :  l
    [0xff4d, 0x006d], //  ｍ  :  m
    [0xff4e, 0x006e], //  ｎ  :  n
    [0xff4f, 0x006f], //  ｏ  :  o
    [0xff50, 0x0070], //  ｐ  :  p
    [0xff51, 0x0071], //  ｑ  :  q
    [0xff52, 0x0072], //  ｒ  :  r
    [0xff53, 0x0073], //  ｓ  :  s
    [0xff54, 0x0074], //  ｔ  :  t
    [0xff55, 0x0075], //  ｕ  :  u
    [0xff56, 0x0076], //  ｖ  :  v
    [0xff57, 0x0077], //  ｗ  :  w
    [0xff58, 0x0078], //  ｘ  :  x
    [0xff59, 0x0079], //  ｙ  :  y
    [0xff5a, 0x007a], //  ｚ  :  z
    [0xff5b, 0x007b], //  ｛  :  {
    [0xff5c, 0x007c], //  ｜  :  |
    [0xff5d, 0x007d], //  ｝  :  }
    [0xff5e, 0x007e], //  ～  :  ~
  ];

  /** UNICODE中に半角文字と全角文字の対照テーブル　THREE　*/
  readonly DbDictionary2: number[][] = [
    [0x30ac, 0xff76, 0xff9e], //  ガ  :  ｶﾞ
    [0x30ae, 0xff77, 0xff9e], //  ギ  :  ｷﾞ
    [0x30b0, 0xff78, 0xff9e], //  グ  :  ｸﾞ
    [0x30b2, 0xff79, 0xff9e], //  ゲ  :  ｹﾞ
    [0x30b4, 0xff7a, 0xff9e], //  ゴ  :  ｺﾞ
    [0x30b6, 0xff7b, 0xff9e], //  ザ  :  ｻﾞ
    [0x30b8, 0xff7c, 0xff9e], //  ジ  :  ｼﾞ
    [0x30ba, 0xff7d, 0xff9e], //  ズ  :  ｽﾞ
    [0x30bc, 0xff7e, 0xff9e], //  ゼ  :  ｾﾞ
    [0x30be, 0xff7f, 0xff9e], //  ゾ  :  ｿﾞ
    [0x30c0, 0xff80, 0xff9e], //  ダ  :  ﾀﾞ
    [0x30c2, 0xff81, 0xff9e], //  ヂ  :  ﾁﾞ
    [0x30c5, 0xff82, 0xff9e], //  ヅ  :  ﾂﾞ
    [0x30c7, 0xff83, 0xff9e], //  デ  :  ﾃﾞ
    [0x30c9, 0xff84, 0xff9e], //  ド  :  ﾄﾞ
    [0x30d0, 0xff8a, 0xff9e], //  バ  :  ﾊﾞ
    [0x30d1, 0xff8a, 0xff9f], //  パ  :  ﾊﾟ
    [0x30d3, 0xff8b, 0xff9e], //  ビ  :  ﾋﾞ
    [0x30d4, 0xff8b, 0xff9f], //  ピ  :  ﾋﾟ
    [0x30d6, 0xff8c, 0xff9e], //  ブ  :  ﾌﾞ
    [0x30d7, 0xff8c, 0xff9f], //  プ  :  ﾌﾟ
    [0x30d9, 0xff8d, 0xff9e], //  ベ  :  ﾍﾞ
    [0x30da, 0xff8d, 0xff9f], //  ペ  :  ﾍﾟ
    [0x30dc, 0xff8e, 0xff9e], //  ボ  :  ﾎﾞ
    [0x30dd, 0xff8e, 0xff9f], //  ポ  :  ﾎﾟ
    [0x30f4, 0xff73, 0xff9e], //  ヴ  :  ｳﾞ
  ];

  // 全角文字を半角文字に転換すること
  searchSingle(charA: any) {
    let low = 0;
    let high = this.DbDictionary.length;
    let mid = Math.floor(high / 2);
    let tempChar;
    tempChar = charA.charCodeAt(0);
    //半角文字ならば、直接に戻す
    if (this.isByteChar(charA)) return charA;
    //全角文字は対応の半角文字があれば転換する
    while (low <= high && mid < this.DbDictionary.length) {
      if (tempChar < this.DbDictionary[mid][0]) {
        high = mid - 1;
        mid = Math.floor((low + high) / 2);
      } else if (tempChar > this.DbDictionary[mid][0]) {
        low = mid + 1;
        mid = Math.floor((low + high) / 2);
      } else {
        return String.fromCharCode(this.DbDictionary[mid][1]);
      }
    }

    //「ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴ」の時
    //「ｶﾞｷﾞｸﾞｹﾞｺﾞｻﾞｼﾞｽﾞｾﾞｿﾞﾀﾞﾁﾞﾂﾞﾃﾞﾄﾞﾊﾞﾋﾞﾌﾞﾍﾞﾎﾞﾊﾟﾋﾟﾌﾟﾍﾟﾎﾟｳﾞ」に転換する
    low = 0;
    high = this.DbDictionary2.length;
    mid = Math.floor(high / 2);
    tempChar = charA.charCodeAt(0);
    while (low <= high && mid < this.DbDictionary2.length) {
      if (tempChar < this.DbDictionary2[mid][0]) {
        high = mid - 1;
        mid = Math.floor((low + high) / 2);
      } else if (tempChar > this.DbDictionary2[mid][0]) {
        low = mid + 1;
        mid = Math.floor((low + high) / 2);
      } else {
        return (
          String.fromCharCode(this.DbDictionary2[mid][1]) +
          String.fromCharCode(this.DbDictionary2[mid][2])
        );
      }
    }

    //全角文字は対応の半角文字がなければ "?" を戻す
    return charA;
  }

  // 半角文字であるかどうかの判断
  isByteChar(charA: any): boolean {
    let low = 0;
    let high = this.BDictionary.length;
    let mid = Math.floor(high / 2);
    let tempChar = charA.charCodeAt(0);
    while (low <= high && mid < this.BDictionary.length) {
      if (tempChar < this.BDictionary[mid][0]) {
        high = mid - 1;
        mid = Math.floor((low + high) / 2);
      } else if (tempChar > this.BDictionary[mid][0]) {
        low = mid + 1;
        mid = Math.floor((low + high) / 2);
      } else {
        return true;
      }
    }
    return false;
  }

  // 全角文字を半角文字に転換すること
  searchDouble(charA: any) {
    let low = 0;
    let high = this.BDictionary.length;
    let mid = Math.floor(high / 2);
    let tempChar;
    tempChar = charA.charCodeAt(0);

    //半角文字は対応の全角文字があれば転換する
    while (low <= high && mid < this.BDictionary.length) {
      if (tempChar < this.BDictionary[mid][0]) {
        high = mid - 1;
        mid = Math.floor((low + high) / 2);
      } else if (tempChar > this.BDictionary[mid][0]) {
        low = mid + 1;
        mid = Math.floor((low + high) / 2);
      } else {
        return String.fromCharCode(this.BDictionary[mid][1]);
      }
    }
    charA = this.modifyDouble(charA);
    //全角文字である時直接に戻す
    return charA;
  }

  //濁点と半濁点（全角）の変換
  modifyDouble(strVariable: any) {
    strVariable = strVariable.replace(/ガ/g, 'ガ');
    strVariable = strVariable.replace(/ギ/g, 'ギ');
    strVariable = strVariable.replace(/グ/g, 'グ');
    strVariable = strVariable.replace(/ゲ/g, 'ゲ');
    strVariable = strVariable.replace(/ゴ/g, 'ゴ');
    strVariable = strVariable.replace(/ザ/g, 'ザ');
    strVariable = strVariable.replace(/ジ/g, 'ジ');
    strVariable = strVariable.replace(/ズ/g, 'ズ');
    strVariable = strVariable.replace(/ゼ/g, 'ゼ');
    strVariable = strVariable.replace(/ゾ/g, 'ゾ');
    strVariable = strVariable.replace(/ダ/g, 'ダ');
    strVariable = strVariable.replace(/ヂ/g, 'ヂ');
    strVariable = strVariable.replace(/ヅ/g, 'ヅ');
    strVariable = strVariable.replace(/デ/g, 'デ');
    strVariable = strVariable.replace(/ド/g, 'ド');
    strVariable = strVariable.replace(/バ/g, 'バ');
    strVariable = strVariable.replace(/パ/g, 'パ');
    strVariable = strVariable.replace(/ビ/g, 'ビ');
    strVariable = strVariable.replace(/ピ/g, 'ピ');
    strVariable = strVariable.replace(/ブ/g, 'ブ');
    strVariable = strVariable.replace(/プ/g, 'プ');
    strVariable = strVariable.replace(/ベ/g, 'ベ');
    strVariable = strVariable.replace(/ペ/g, 'ペ');
    strVariable = strVariable.replace(/ボ/g, 'ボ');
    strVariable = strVariable.replace(/ポ/g, 'ポ');
    strVariable = strVariable.replace(/ヴ/g, 'ヴ');
    strVariable = strVariable.replace(/カ゛/g, 'ガ');
    strVariable = strVariable.replace(/キ゛/g, 'ギ');
    strVariable = strVariable.replace(/ク゛/g, 'グ');
    strVariable = strVariable.replace(/ケ゛/g, 'ゲ');
    strVariable = strVariable.replace(/コ゛/g, 'ゴ');
    strVariable = strVariable.replace(/サ゛/g, 'ザ');
    strVariable = strVariable.replace(/シ゛/g, 'ジ');
    strVariable = strVariable.replace(/ス゛/g, 'ズ');
    strVariable = strVariable.replace(/セ゛/g, 'ゼ');
    strVariable = strVariable.replace(/ソ゛/g, 'ゾ');
    strVariable = strVariable.replace(/タ゛/g, 'ダ');
    strVariable = strVariable.replace(/チ゛/g, 'ヂ');
    strVariable = strVariable.replace(/ツ゛/g, 'ヅ');
    strVariable = strVariable.replace(/テ゛/g, 'デ');
    strVariable = strVariable.replace(/ト゛/g, 'ド');
    strVariable = strVariable.replace(/ハ゛/g, 'バ');
    strVariable = strVariable.replace(/ハ゜/g, 'パ');
    strVariable = strVariable.replace(/ヒ゛/g, 'ビ');
    strVariable = strVariable.replace(/ヒ゜/g, 'ピ');
    strVariable = strVariable.replace(/フ゛/g, 'ブ');
    strVariable = strVariable.replace(/フ゜/g, 'プ');
    strVariable = strVariable.replace(/ヘ゛/g, 'ベ');
    strVariable = strVariable.replace(/ヘ゜/g, 'ペ');
    strVariable = strVariable.replace(/ホ゛/g, 'ボ');
    strVariable = strVariable.replace(/ホ゜/g, 'ポ');
    strVariable = strVariable.replace(/ウ゛/g, 'ヴ');
    return strVariable;
  }

  spaceReplaceHan(charA: any) {
    let reg = /\s+/g;
    charA = charA.replace(reg, ' ');
    return charA;
  }

  spaceReplaceZen(charA: any) {
    let reg = /[\u3000]+/g;
    charA = charA.replace(reg, ' ');
    return charA;
  }

  // 非空チェック
  checkEmpty(checkStr: string): boolean {
    checkStr = checkStr.trim();
    if (checkStr == null || checkStr == '' || checkStr == 'null') {
      return true;
    } else {
      return false;
    }
  }

  nullToBlank(strVal: string) {
    strVal = strVal.trim();
    if (null == strVal || '' == strVal || 'null' == strVal) {
      return '';
    } else {
      return strVal;
    }
  }

  // ひらがなをカタカナに変換する
  hira2kata(strVal: string): string {
    if (!strVal) return '';
    return strVal.replace(/[\u3041-\u3096]/g, (idx) =>
      String.fromCharCode(idx.charCodeAt(0) + 0x60),
    );
  }

  // 半角文字と全角文字の混在する文字列を全角文字の文字列に転換する。
  async byteToDoubleByte(val: string) {
    let returnVal = '';
    for (let i = 0; i < val.length; i++) {
      returnVal = returnVal + this.searchDouble(val.charAt(i));
    }
    //戻る値
    return returnVal;
  }

  // 半角文字と全角文字の混在する文字列を半角文字の文字列に転換する。
  async doubleByteToByte(val: string) {
    let returnVal = '';
    for (let i = 0; i < val.length; i++) {
      returnVal = returnVal + this.searchSingle(val.charAt(i));
    }
    //戻る値
    return returnVal;
  }

  // カタカナ、英字の小文字⇒大文字変換
  async onblurSmallKana(obj: string) {
    let beforeWords = 'ｧｨｩｪｫヶｯｬｭｮｰ';
    let afterWords = 'ｱｲｳｴｵｹﾂﾔﾕﾖ-';
    let objValue = obj.toUpperCase();
    // 変換しなければならない文字列を指定文字列に変換する
    objValue = this.replaceWord(objValue, beforeWords, afterWords);
    return objValue;
  }

  // 小文字⇒大文字変換
  async onblurSmallMoji(obj: string) {
    let beforeWords = 'ぁぃぅぇぉゃゅょっァィゥェォャュョッｧｨｩｪｫヶｯｬｭｮ';
    let afterWords = 'あいうえおやゆよつアイウエオヤユヨツアイウエオケツヤユヨ';
    let objValue = obj.toUpperCase();
    // 変換しなければならない文字列を指定文字列に変換する
    objValue = this.replaceWord(objValue, beforeWords, afterWords);
    return objValue;
  }

  // 変換しなければならない文字列を指定文字列に変換する
  replaceWord(word: string, beforeWord: string, afterWord: string) {
    for (let i = 0; i < word.length; i++) {
      let c = word.charAt(i);
      let len1 = beforeWord.indexOf(c);
      if (len1 > -1) {
        word = word.replace(c, afterWord.charAt(len1));
      }
    }
    return word;
  }

  changeColor(inputObj: HTMLInputElement) {
    if (inputObj.value != 'YYYY/MM/DD') {
      inputObj.style.color = 'black';
    } else {
      inputObj.style.color = '#b2b2b2';
    }
  }

  // 当日以降の判断
  chkFutureDate(strDate: string): boolean {
    let date = new Date();
    let year = date.getFullYear();
    let month = date.getMonth() + 1;
    let day: string | number = date.getDate();
    if (day.toString().length < 2) {
      day = '0' + day;
    }
    let nowDate = String(year) + String(month) + String(day);
    while (strDate.indexOf('/') > -1) {
      strDate = strDate.replace('/', '');
    }
    if (parseInt(nowDate) <= parseInt(strDate)) {
      return true;
    } else {
      return false;
    }
  }

  // 入力された文字列、半角に変換できる文字を半角文字に変換する カタカナ/数字/英語
  changeZenkakuToHankaku(word: string): string {
    // 返す文字列
    let ret = '';
    //濁音と清音全角
    let zenStr1 = 'ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴ';
    //濁音と半濁音半角
    let hanStr1 = 'ｶﾞｷﾞｸﾞｹﾞｺﾞｻﾞｼﾞｽﾞｾﾞｿﾞﾀﾞﾁﾞﾂﾞﾃﾞﾄﾞﾊﾞﾋﾞﾌﾞﾍﾞﾎﾞﾊﾟﾋﾟﾌﾟﾍﾟﾎﾟｳﾞ';
    //全角カタカナ、数字、英語（濁音と半濁音全角を除く）
    let zenStr2 =
      'ー−アイウエオカキクケコサシスセソタチツテトナニヌネノハヒフヘホマミムメモヤユヨラリルレロワヲン' +
      'ＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚ０１２３４５６７８９ァィゥェォャュョッ゛゜　';
    //半角カタカナ、数字、英語（濁音と半濁音半角を除く）
    let hanStr2 =
      'ｰ-ｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜｦﾝABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789ｧｨｩｪｫｬｭｮｯﾞﾟ ';
    for (let i = 0; i < word.length; i++) {
      let c = word.charAt(i);
      let len1 = zenStr1.indexOf(c);
      //濁音或いは半濁音の場合
      if (len1 > -1) {
        ret = ret + hanStr1.charAt(2 * len1);
        ret = ret + hanStr1.charAt(2 * len1 + 1);
      }
      //その他場合
      else {
        let len2 = zenStr2.indexOf(c);
        if (len2 > -1) {
          ret = ret + hanStr2.charAt(len2);
        }
        //変換できない文字の場合
        else {
          ret = ret + c;
        }
      }
    }
    return ret;
  }

  // 入力日付が正規の日付かを確認する。
  checkCorrectDate(year: string, month: string, day: string): boolean {
    let yearValue = year.replace(/(\s|　)/g, '');
    let monthValue = month.replace(/(\s|　)/g, '');
    let dayValue = day.replace(/(\s|　)/g, '');
    let dateValue = yearValue + monthValue + dayValue;
    let yearRepValue = '';
    let monthRepValue = '';
    let dayRepValue = '';
    if (dateValue.length > 0) {
      // 入力年月日を半角数字に変換。数字でないものはそのまま
      let tmpDate = '';
      let diff = '０'.charCodeAt(0) - '0'.charCodeAt(0);
      for (let i = 0; i < dateValue.length; i++) {
        let ch = dateValue.charAt(i);
        if (ch >= '０' && ch <= '９') {
          tmpDate += String.fromCharCode(ch.charCodeAt(0) - diff);
        } else {
          tmpDate += ch;
        }
      }
      // 半角数字に全て変換できたかチェック
      let resultCnt = 0;
      if (!/^\d+$/.test(tmpDate)) {
        resultCnt++;
      }
      // 半角数字に全て変換できなかった場合(数字以外の入力あり)
      if (resultCnt > 0) {
        return false;
      } else {
        // 半角数字に全て変換できた場合
        if (isNaN(Number(tmpDate))) {
          return false;
        } else {
          yearRepValue = this.changeZenkakuToHankaku(year);
          monthRepValue = this.changeZenkakuToHankaku(month);
          dayRepValue = this.changeZenkakuToHankaku(day);
          // 入力された年が正の数であることを確認
          if (Number(yearRepValue) < 1 || Number(yearRepValue) > 9999) {
            return false;
          }
          // 入力された年が1868年以上2500年未満であることを確認
          if (Number(yearRepValue) < 1868 || Number(yearRepValue) >= 2500) {
            return false;
          }
          // 入力された月が1〜12までの数字であることを確認
          if (Number(monthRepValue) > 12 || Number(monthRepValue) < 1) {
            return false;
          }
          // 入力された日付が正の整数であることを確認
          let parseday = parseInt(dayRepValue, 10);
          if (parseday != Number(dayRepValue)) {
            return false;
          }
          if (Number(dayRepValue) < 1) {
            return false;
          }
          // 存在する日付かをチェック
          if (Number(yearRepValue) === 1) {
            if (Number(monthRepValue) === 1) {
              if (parseday >= 1 && parseday <= 7) {
                return false;
              }
            }
          }
          // 大の月、小の月チェック
          let smonth = [4, 6, 9, 11];
          let mflag = false;
          // 入力された月が小の月（2月を除く）である場合、入力された日付が30以下であることを確認
          for (let i = 0; i < smonth.length; i++) {
            if (Number(monthRepValue) == smonth[i]) {
              if (Number(dayRepValue) > 30) {
                return false;
              }
              mflag = true;
            }
          }
          // 入力された月が小の月（2月を除く）でない場合、入力された日付が31以下であることを確認
          if (!mflag && Number(monthRepValue) !== 2) {
            if (Number(dayRepValue) > 31) {
              return false;
            }
            mflag = true;
          }
          // 入力された月が2月である場合、入力された年がうるう年かどうかを確認
          if (!mflag) {
            let checkleap = false;
            let leapyear = Number(yearRepValue) + 1988;
            // 入力された年が4の倍数である場合「checkleap」をtrueにする
            let checkyear = leapyear / 4;
            let parsecheck = parseInt(checkyear.toString(), 10);
            if (checkyear === parsecheck) {
              checkleap = true;
            }
            // 入力された年が100の倍数である場合「checkleap」をfalseにする
            checkyear = leapyear / 100;
            parsecheck = parseInt(checkyear.toString(), 10);
            if (checkyear === parsecheck) {
              checkleap = false;
            }
            // 入力された年が400の倍数である場合「checkleap」をtrueにする
            checkyear = leapyear / 400;
            parsecheck = parseInt(checkyear.toString(), 10);
            if (checkyear === parsecheck) {
              checkleap = true;
            }
            if (checkleap) {
              if (Number(dayRepValue) > 29) {
                return false;
              }
            } else {
              if (Number(dayRepValue) > 28) {
                return false;
              }
            }
          }
        }
      }
    }
    return true;
  }

  // 日付の判断
  chkFormatDate(strDate: string): string {
    let errInfo =
      '正しい日付で入力してください:\n' +
      '例：\n' +
      '- YYYY/MM/DD\n' +
      '- YYYY-MM-DD\n' +
      '- YYYYMMDD\n';
    if (strDate !== '') {
      strDate = strDate.replace(/[^0-9]/g, '');
      let year = strDate.substring(0, 4);
      let month = strDate.substring(4, 6);
      let day = strDate.substring(6);
      if (
        year !== '' &&
        month !== '' &&
        day !== '' &&
        year.length === 4 &&
        month.length === 2 &&
        day.length === 2
      ) {
        if (this.checkCorrectDate(year, month, day)) {
          return year + '/' + month + '/' + day;
        } else {
          alert(errInfo);
          return '';
        }
      } else {
        alert(errInfo);
        return '';
      }
    } else {
      return '';
    }
  }

  // 非カンマ編集 指定された文字列からカンマを取り除いた文字列を返します。
  numCommaDel(val: any): string {
    let str = String(val); // 入力文字列を取得
    let len = str.length; // 入力文字列長を取得
    let ret = ''; // ワークバッファをクリア
    // レングスがゼロの場合は、即リターン
    if (len === 0) return '';
    // 文字列の最後からループ
    for (let i = len - 1; i >= 0; i--) {
      // １文字を取得
      let ch = str.charAt(i);
      // カンマ？
      if (ch === ',') {
        // カンマなら次の文字のチェックへ
        continue;
      }
      // カンマでないならワークバッファへコピー
      ret = ch + ret;
    }
    return ret;
  }

  // 入力された数字に３桁毎にカンマを挿入する。この関数の引数は、FORMオブジェクトではなく、value値を渡す。
  numCommaSet(value: any): string {
    let str = String(value); // 入力文字列を取得
    let len = str.length;
    let ret = ''; // ワークバッファをクリア
    // レングスがゼロの場合は、即リターン
    if (len == 0) return '';
    // 文字列の最後からループ
    for (let i = len - 1; i >= 0; i--) {
      // １文字を取得
      let ch = str.charAt(i);
      // カンマ？
      if (ch == ',') {
        // カンマなら次の文字のチェックへ
        continue;
      }
      // カンマでないならワークバッファへコピー
      ret = ch + ret;
    }

    value = Number(ret) + '';
    if (isNaN(value)) {
      return ret;
    }
    len = value.length;
    if (len == 0) return '';

    // 文字列型に変換
    let strNum = '' + value;
    // 小数点の位置を求める
    let pos = strNum.indexOf('.');
    // 小数点が見つからなかった時
    if (pos < 0) {
      // 仮想的な小数点の位置とする
      pos = strNum.length;
    }
    // 小数点の桁と小数点より右側の文字列
    let result = strNum.substring(pos, strNum.length);
    // (10 ^ i) の位について
    for (let i = 0; i < pos; i++) {
      // (10 ^ i) の位のひとつの桁の数字
      let c = strNum.substring(pos - 1 - i, pos - 1 - i + 1);
      // 数字以外のもの(符合など)が見つかった
      if (c < '0' || c > '9') {
        // 残りを全部付加する
        result = strNum.substring(0, pos - i) + result;
        break;
      }
      // 3 桁ごと、ただし初回は除く
      if (i > 0 && i % 3 == 0) {
        // カンマを付加する
        result = ',' + result;
      }
      // 数字を一桁追加する。
      result = c + result;
    }
    return result;
  }

  // 全角文字列であるかどうかの判断
  chkZenkakuAll(strValue: string): boolean {
    let strLength = strValue.length;
    for (let j = 0; j < strLength; j++) {
      let c = strValue.charAt(j);
      if (this.isByteChar(c)) {
        return false;
      }
    }
    return true;
  }

  // 半角文字と全角文字の混在する
  checkZenkakuFullCode(charA: string): boolean {
    if (!charA) return false;
    let tempChar = charA.charCodeAt(0);
    // ========1バイトコード（半角文字）チェック========
    // ASCII文字
    if (0x0020 <= tempChar && tempChar <= 0x007e) {
      return true;
    } else if (0xff61 <= tempChar && tempChar <= 0xff9f) {
      return true;
    }
    // ========（全角文字）チェック========
    if (this.chkZenkakuAll(charA)) {
      return true;
    }
    return false;
  }

  // 清音処理
  fnConvertForSearch(srcStr: string) {
    let specialWords = ',.･:;';
    let beforeWords = 'ｱｲｳｴｵｹﾂﾔﾕﾖｰ';
    let afterWords = 'ｱｲｳｴｵｹﾂﾔﾕﾖ-';

    /* 企業名(ｶ */
    let beforechg = srcStr;
    //対象文字列首尾のスペースを取捨てる、全角の英数字を半角の英数字に転換する
    beforechg = this.changeZenkakuToHankaku(this.fnTrimSpace(beforechg.toUpperCase()));
    // 特殊文字削除"',.･:;"の削除
    beforechg = this.delSpecialWords(beforechg, specialWords);
    // 変換しなければならない文字列を指定文字列に変換する
    beforechg = this.replaceWord(beforechg, beforeWords, afterWords);
    return beforechg;
  }

  // ＳＰＡＣＥ処理
  fnTrimSpace(srcStr: string) {
    let wrkStr = srcStr.replace(/[ 　][ 　]*/g, '　');
    wrkStr = wrkStr.replace(/^　/, '');
    wrkStr = wrkStr.replace(/　$/, '');
    return wrkStr;
  }

  // 特殊文字列を削除する
  delSpecialWords(word: string, specialwords: string) {
    let ret = word;
    for (let i = 0; i < word.length; i++) {
      let c = word.charAt(i);
      let len1 = specialwords.indexOf(c);
      if (len1 > -1) {
        ret = ret.replace(c, '');
      }
    }
    return ret;
  }

  chkDoubleByte(word: string) {
    let parent = /^[　＆．’・，＃（）＊‐ー−／゛゜０-９Ａ-Ｚａ-ｚ\u30A0-\u30FF]*$/;
    if (parent.test(word)) {
      return true;
    } else {
      return false;
    }
  }

  changToHolder(input: HTMLInputElement) {
    if (input.value == '') {
      input.value = 'YYYY/MM/DD';
      input.style.color = '#b2b2b2';
    }
  }

  setErrorMessage(el: HTMLElement, message: string) {
    const p = document.createElement('p');
    p.className = 'gesecond-error';
    p.textContent = message;
    el.parentElement?.appendChild(p);
  }

  nullToEmpty(value: any) {
    return value === null || value === undefined ? '' : value;
  }

  copyAllPropsWithNullToEmpty<S extends object, T extends object>(source: S, target: T): T {
    for (const key of Object.keys(source) as (keyof S)[]) {
      if (!(key in target)) continue;

      const value = source[key];
      (target as any)[key] = value === null || value === undefined ? '' : value;
    }
    return target;
  }

  popupWrapper() {
    const wrapper = document.createElement('div');
    wrapper.id = 'popup-wrapper';
    document.body.appendChild(wrapper);
    wrapper.style.height = `${document.body.clientHeight}px`;
  }

  async formatKana(inputObj: HTMLInputElement) {
    inputObj.value = this.hira2kata(inputObj.value);
    inputObj.value = await this.byteToDoubleByte(inputObj.value);
    inputObj.value = await this.spaceReplaceZen(inputObj.value);
  }

  async formatVal(inputObj: HTMLInputElement) {
    inputObj.value = await this.doubleByteToByte(inputObj.value);
    inputObj.value = await this.onblurSmallKana(inputObj.value);
  }

  formatDate(inputObj: HTMLInputElement) {
    this.changeColor(inputObj);
    inputObj.value = this.chkFormatDate(inputObj.value);
  }

  removeComma(inputObj: HTMLInputElement) {
    inputObj.value = this.numCommaDel(inputObj.value);
  }

  async addComma(inputObj: HTMLInputElement) {
    const temp = await this.doubleByteToByte(inputObj.value);
    inputObj.value = this.numCommaSet(temp);
    inputObj.value = await this.onblurSmallKana(inputObj.value);
  }

  resolveFileName(disposition: string | null, fallback: string): string {
    if (!disposition) return fallback;
    const utf8 = disposition.match(/filename\*\s*=\s*UTF-8''([^;]+)/i);
    if (utf8?.[1]) return decodeURIComponent(utf8[1]);
    const m = disposition.match(/filename\s*=\s*"?([^";]+)"?/i);
    return m?.[1] ?? fallback;
  }

  readonly item_bgcolor_checked = '#e7f2ff';
  readonly item_bgcolor_unchecked = '#ffffff';

  allCheckboxClick() {
    const allCheckbox = document.getElementById('allCheckbox') as HTMLInputElement | null;
    if (allCheckbox) {
      if (allCheckbox.checked) {
        document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
          el.checked = true;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_checked;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
      } else {
        document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
          el.checked = false;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeNameAll').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
        document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        });
      }
    }
  }

  itemCheckboxClick() {
    var hasAllChecked = true;
    var index = 0;
    document.querySelectorAll<HTMLInputElement>('.item-checkbox').forEach((el) => {
      const elSpan = document.getElementById('storeName-' + index) as HTMLTextAreaElement;
      if (el.checked) {
        elSpan.style.backgroundColor = this.item_bgcolor_checked;
      } else {
        hasAllChecked = false;
        elSpan.style.backgroundColor = this.item_bgcolor_unchecked;
      }
      index = index + 1;
    });

    if (hasAllChecked) {
      const elAllCheckbox = document.getElementById('allCheckbox') as HTMLInputElement;
      elAllCheckbox.checked = true;
      document.querySelectorAll<HTMLInputElement>('.div-item-storeNameAll').forEach((el) => {
        if (el) {
          el.style.backgroundColor = this.item_bgcolor_checked;
        }
      });
      document.querySelectorAll<HTMLElement>('.div-item-storeName').forEach((el) => {
        if (el) {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        }
      });
    } else {
      const elAllCheckbox = document.getElementById('allCheckbox') as HTMLInputElement;
      elAllCheckbox.checked = false;
      document.querySelectorAll<HTMLInputElement>('.div-item-storeNameAll').forEach((el) => {
        if (el) {
          el.style.backgroundColor = this.item_bgcolor_unchecked;
        }
      });
    }
  }

  // ページ条件設定
  setPageData(
    btnNm: string,
    totalCount: number,
    currentPage: number,
    maxRows: number,
    pageChange: SearchCommonForm,
  ) {
    let pagesCount = Math.max(1, Math.ceil(totalCount / maxRows));
    let btnCount = pagesCount < 5 ? pagesCount : 5;
    let maxPageNum = pageChange.maxPageNum;
    let minPageNum = pageChange.minPageNum;
    if (btnNm === 'NUM') {
      // 何も設定しない
    } else if (btnNm === 'PRE') {
      minPageNum = minPageNum - 1;
      maxPageNum = maxPageNum - 1;
      if (minPageNum <= 1) {
        minPageNum = 1;
        maxPageNum = minPageNum + btnCount;
      }
    } else if (btnNm === 'NEX') {
      minPageNum = minPageNum + 1;
      maxPageNum = maxPageNum + 1;
      if (maxPageNum >= pagesCount + 1) {
        maxPageNum = pagesCount + 1;
        minPageNum = maxPageNum - btnCount;
      }
    } else {
      minPageNum = 1;
      maxPageNum = minPageNum + btnCount;
    }
    let maxPageCount = maxPageNum;
    if (maxPageCount >= pagesCount) {
      maxPageCount = pagesCount + 1;
    }

    pageChange = {
      pageCountNum: currentPage,
      minPageNum: minPageNum,
      maxPageNum: maxPageNum,
      pagesCount: pagesCount,
      maxPageCount: maxPageCount,
    };
    return pageChange;
  }
}
