/**
 * @file charConversion.ts
 * @description 文字変換ユーティリティ関数群（CommonFunction.js カテゴリ6 文字変換 の移行まとめ）
 *
 * @exports
 * - convertToCapitalLetter  : 半角英小文字 → 半角英大文字
 * - doubleByteToByte        : 全角文字 → 半角文字
 * - onblurSmallMoji         : 小文字カナ（ひらがな・全角・半角）→ 大文字カナ ＋ 英字大文字化
 * - onblurSmallKana         : 半角小文字カナ → 半角大文字カナ ＋ 英字大文字化
 */

// ============================================================
// 内部ヘルパー関数（非公開）
// ============================================================

/**
 * 1. 関数名：replaceWord()
 * 2. 機能説明：文字列中の各文字を変換テーブルに従って1文字ずつ置換する
 *             onblurSmallMoji / onblurSmallKana から共用される内部関数
 * 3. 引数：word, string
 *         beforeWord, string
 *         afterWord, string
 * 4. 戻り値：変換後の文字列
 * 5. 備考：beforeWord と afterWord は同インデックス対応
 */
function replaceWord(word: string, beforeWord: string, afterWord: string): string {
  let result = word;
  for (let i = 0; i < result.length; i++) {
    const c = result.charAt(i);
    const idx = beforeWord.indexOf(c);
    if (idx > -1) {
      result = result.replace(c, afterWord.charAt(idx));
    }
  }
  return result;
}

// ─────────────────────────────────────────────
// 変換テーブル（全角→半角 対照テーブル）
// 原典: CommonFunction.js L.2460-2651
// ─────────────────────────────────────────────
const DB_DICTIONARY: ReadonlyArray<readonly [number, number]> = [
  [0x2010, 0x002d], //  ‐  :  -
  [0x2015, 0x002d], //  ー  :  -
  [0x2019, 0x0027], //  '  :  '
  [0x2033, 0x0022], //  ″  :  "
  [0x3000, 0x0020], //  　  :  (space)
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

// ─────────────────────────────────────────────
// 変換テーブル（濁音・半濁音 対照テーブル）
// 原典: CommonFunction.js L.2653-2679
// ─────────────────────────────────────────────
const DB_DICTIONARY2: ReadonlyArray<readonly [number, number, number]> = [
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

/**
 * 1. 関数名：searchSingle()
 * 2. 機能説明：1文字を全角→半角に変換する
 * 3. 引数：charA, string
 * 4. 戻り値：変換後の文字列（半角1文字、または濁音・半濁音の場合は半角2文字）
 * 5. 備考：変換できない文字はそのまま返す
 */
function searchSingle(charA: string): string {
  const code = charA.charCodeAt(0);

  if (code <= 0x00ff) {
    return charA;
  }

  // DB_DICTIONARY を二分探索
  let low = 0;
  let high = DB_DICTIONARY.length - 1;
  while (low <= high) {
    const mid = Math.floor((low + high) / 2);
    const entry = DB_DICTIONARY[mid];
    if (code < entry[0]) {
      high = mid - 1;
    } else if (code > entry[0]) {
      low = mid + 1;
    } else {
      return String.fromCharCode(entry[1]);
    }
  }

  // DB_DICTIONARY2（濁音・半濁音）を二分探索
  low = 0;
  high = DB_DICTIONARY2.length - 1;
  while (low <= high) {
    const mid = Math.floor((low + high) / 2);
    const entry = DB_DICTIONARY2[mid];
    if (code < entry[0]) {
      high = mid - 1;
    } else if (code > entry[0]) {
      low = mid + 1;
    } else {
      return String.fromCharCode(entry[1]) + String.fromCharCode(entry[2]);
    }
  }

  // 変換不可文字はそのまま返す
  return charA;
}

// ============================================================
// 公開関数
// ============================================================

/**
 * 1. 関数名：convertToCapitalLetter()
 * 2. 機能説明：半角英小文字を半角英大文字に変換する
 * 3. 引数：word, string
 * 4. 戻り値：変換後の文字列
 * 5. 備考：全角英字（ａ-ｚ）は変換しない
 */
export function convertToCapitalLetter(word: string): string {
  return word.replace(/[a-z]/g, char => char.toUpperCase());
}

/**
 * 1. 関数名：doubleByteToByte()
 * 2. 機能説明：全角・半角混在文字列を半角文字列に変換する
 * 3. 引数：strVariable, string
 * 4. 戻り値：変換後の文字列
 * 5. 備考：変換できない文字はそのまま返す
 *          濁音・半濁音は半角2文字（例：ガ → ｶﾞ）に変換される
 */
export function doubleByteToByte(strVariable: string): string {
  let result = '';
  for (let i = 0; i < strVariable.length; i++) {
    result += searchSingle(strVariable.charAt(i));
  }
  return result;
}

/**
 * 1. 関数名：onblurSmallMoji()
 * 2. 機能説明：小文字カナ（全角カタカナ・半角カタカナ）を大文字カナに変換し、
 *             英字を大文字に変換する
 * 3. 引数：value, string
 * 4. 戻り値：変換後の文字列
 * 5. 備考：onblurアクション用
 */
export function onblurSmallMoji(value: string): string {
  const beforeWords = 'ァィゥェォャュョッｧｨｩｪｫヶｯｬｭｮ';
  const afterWords  = 'アイウエオヤユヨツアイウエオケツヤユヨ';

  let result = value.toUpperCase();
  result = replaceWord(result, beforeWords, afterWords);
  return result;
}

/**
 * 1. 関数名：onblurSmallKana()
 * 2. 機能説明：半角小文字カナを半角大文字カナに変換し、英字を大文字に変換する
 * 3. 引数：value, string
 * 4. 戻り値：変換後の文字列
 * 5. 備考：onblurアクション用
 *          変換対象は半角のみ（ひらがな・全角カタカナは変換しない）
 */
export function onblurSmallKana(value: string): string {
  const beforeWords = 'ｧｨｩｪｫヶｯｬｭｮｰ';
  const afterWords  = 'ｱｲｳｴｵｹﾂﾔﾕﾖ-';

  let result = value.toUpperCase();
  result = replaceWord(result, beforeWords, afterWords);
  return result;
}