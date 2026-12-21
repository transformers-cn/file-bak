//Classification: GE Confidential
package jp.co.gesc.base.util;

import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.exception.LocalRuntimeException;
import jp.co.gesc.second.valueobject.CropListVO;


/**
*
* File Name: UtlElementConverterForNayose.java (取引名称の名寄せロジック)
*　　　　 
* Created: 2010/05/19
* Original Author: JiangYun(DHC)
* 
* Classification: GE Confidential
*-----------------------------------------------------------
*　Version       When                 Who                     Why
*-----------------------------------------------------------
*	1.0		    2010/05/19			JiangYun(DHC)    　		新規作成
*	2.0			2012/07/12			HUDONG					WEB申込-名称入力のチェック強化対応
*	3.0			2013/04/19			SunJiaYang				法人格については「相互保険組合」に追加
*	14.0		2014/04/18			SunJiaYang				GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
**/

/***********************************************************
* 名寄せロジックのアプリケーションからのIFを実装。

* CommonNayoseクラスを呼び出し名寄せを行うクラス。

************************************************************/
public class UtlElementConverterForNayose {
	
	// AS取引先名称の削除対象特殊文字

	private static final String ASuniqueChar = "!#$%&=~|+*<>?_/;:@.,?｢｣･｡､()" + "\'" + "\"" + "\\";
	
	// AS用ﾁﾞ→ｼﾞ、ﾂﾞ→ｽﾞに変換するためのメンバ

	private static final String[] didu = {"ﾁﾞ", "ﾂﾞ", "ｵｵ", "ﾄｵ", "ﾓｵ", "ｺｵ", "ﾉｵ", "ﾖｵ", "ｿｵ", "ﾎｵ", "ﾛｵ", "ﾄﾞｵ", "ｺﾞｵ", "ｿﾞｵ", "ﾎﾞｵ"};
	private static final String[] zizu = {"ｼﾞ", "ｽﾞ", "ｵｳ", "ﾄｳ", "ﾓｳ", "ｺｳ", "ﾉｳ", "ﾖｳ", "ｿｳ", "ﾎｳ", "ﾛｳ", "ﾄﾞｳ", "ｺﾞｳ", "ｿﾞｳ", "ﾎﾞｳ"};
	
	/* 取引先、事業所名称の名寄せ用メンバ */
	// 半角数字を全角数字に変換するためのメンバ

	private static final String hanNumber = "1234567890";
	private static final String zenNumber = "１２３４５６７８９０";
	
	// 半角カナ濁音を全角カナ濁音に変換するメンバ

	private static final String[] hanKanaDakuon = {"ｳﾞ","ｶﾞ","ｷﾞ","ｸﾞ","ｹﾞ","ｺﾞ","ｻﾞ","ｼﾞ","ｽﾞ","ｾﾞ","ｿﾞ",
										"ﾀﾞ","ﾁﾞ","ﾂﾞ","ﾃﾞ","ﾄﾞ","ﾊﾞ","ﾊﾟ","ﾋﾞ","ﾋﾟ","ﾌﾞ","ﾌﾟ",
										"ﾍﾞ","ﾍﾟ","ﾎﾞ","ﾎﾟ"};
	private static final String[] zenKanaDakuon = {"ヴ","ガ","ギ","グ","ゲ","ゴ","ザ","ジ","ズ","ゼ","ゾ",
										"ダ","ジ","ズ","デ","ド","バ","パ","ビ","ピ","ブ","プ",
										"ベ","ペ","ボ","ポ"};
	
	// 全角カタカナ文字＋濁音の修正
	private static final String [] befZenKanaDakuon = {"ウﾞ","カﾞ","キﾞ","クﾞ","ケﾞ","コﾞ","サﾞ","シﾞ","スﾞ",
											"セﾞ","ソﾞ","タﾞ","チﾞ","ツﾞ","テﾞ","トﾞ","ハﾞ","ハﾟ",
											"ヒﾞ","ヒﾟ","フﾞ","フﾟ","ヘﾞ","ヘﾟ","ホﾞ","ホﾟ"};
		
	// 全角ひらがな文字＋濁音を修正するメンバ

	private static final String[] befZenHiraDakuon = {"うﾞ","かﾞ","きﾞ","くﾞ","けﾞ","こﾞ","さﾞ","しﾞ","すﾞ",
											"せﾞ","そﾞ","たﾞ","ちﾞ","つﾞ","てﾞ","とﾞ","はﾞ","ひﾞ",
											"ふﾞ","へﾞ","ほﾞ","はﾟ","ひﾟ","ふﾟ","へﾟ","ほﾟ"};
	private static final String[] aftZenHiraDakuon = {"ヴ","が","ぎ","ぐ","げ","ご","ざ","じ","ず","ぜ","ぞ",
											"だ","ぢ","づ","で","ど","ば","び","ぶ","べ","ぼ","ぱ",
											"ぴ","ぷ","ぺ","ぽ"};
											
	/* 揺らぎ文字統一では修正できない複数からなる記号の変換 */
	// 半角シングルコート×２「''」を全角ダブルクォート「”」、

	// 半角三点リーダ「…」を全角三点リーダにするためのメンバ

	private static final String[] hanOtherSymbol = {"\'\'", "…"};
	private static final String[] zenOtherSymbol = {"”", "・・・"};
	
	// 記号の全角変換、および統一用メンバ

	private static final String halfSymbol = "｢｣[]{}『』《》【】〔〕≪≫〈〉,､.｡･”’`‘!#$%&" 
									+ "()*+-‐ｰ/:;<=>?@^_|~ﾞﾟ"
									+ "\"" + " ";
	private static final String fullSymbol = "「」［］｛｝「」＜＞［］［］＜＞＜＞，、．。・””””！＃＄％＆"
									+"（）＊＋－－ー／：；＜＝＞？＠＾＿｜～゛゜" 
									+ "”" + "　";
	// 取引先、事業所の削除対象特殊文字

	private static final String uniqueChar = "「」｛｝「」＜＞［］，、．。・”！＃＄％＆（）＊＋－／：" + 
									"；＜＝＞？＠＾＿｜～゛゜" + "　";
									
	// 英語半角大文字を全角大文字に変換するためのメンバ

	private static final String hanEnglish = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	private static final String zenEnglish = "ＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ";
	
	//英語半角小文字を全角小文字に変換するためのメンバ

	private static final String hanSmallEnglish = "abcdefghijklmnopqrstuvwxyz";
	private static final String zenSmallEnglish = "ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚ";
	
	// 半角カタカナを全角カタカナに変換するためのメンバ

	public static final String hanKana = "ｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜｦﾝﾞﾟ";
	private static final String zenKana = "アイウエオカキクケコサシスセソタチツテトナニヌネノ゛゜" 
								 + "ハヒフヘホマミムメモヤユヨラリルレロワヲン";
		
	// 半角カタカナ小文字を半角カタカナ大文字に変換するためのメンバ

	private static final String kanaKomoji = "ｧｨｩｪｫｬｭｮｯｰ";
	private static final String kanaOhmoji = "ｱｲｳｴｵﾔﾕﾖﾂー";
	
	// 全角ひらがな小文字を全角ひらがな大文字に変換するためのメンバ

	private static final String hiraKomoji = "ぁぃぅぇぉゃゅょっ";
	private static final String hiraOhmoji = "あいうえおやゆよつ";
	
	// 全角カタカナ小文字を全角ひらがな大文字に変換するためのメンバ

	private static final String zenKanaKomoji = "ァィゥェォャュョッ";
	private static final String zenKanaOhmoji = "アイウエオヤユヨツ";
		
	//半角演算子を全角演算子に変換するためのメンバ

	private static final String singelCharOperator = " !\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~｡｢｣､･";
	private static final String doubleCharOperator = "　！″＃＄％＆’（）＊＋，－．／：；＜＝＞？＠［＼］＾＿｀｛｜｝～。「」、・";
	
	// ﾆﾂﾎﾟﾝ→ﾆﾎﾝに変換するためのメンバ

	private static final String nippon = "ﾆﾂﾎﾟﾝ";
	private static final String nihon = "ﾆﾎﾝ"; 
	
	// ADD BY HUDONG 20120712 FOR S0120012 START
    //協同組合名称を含める法人格を特殊処理
    public static final String[] specialcheckKanji = {"農業協同組合","漁業協同組合","生活協同組合","協同組合連合会"};
    public static final String[] specialcheckKanna = {"(ﾉｳｷﾖｳ)","(ｷﾞﾖｷﾖｳ)","(ｾｲｷﾖｳ)",
        "ﾉｳｷﾞﾖｳｷﾖｳﾄﾞｳｸﾐｱｲ","ｷﾞﾖｷﾞﾖｳｷﾖｳﾄﾞｳｸﾐｱｲ","ｾｲｶﾂｷﾖｳﾄﾞｳｸﾐｱｲ",
        "ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳｶｲ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳｶ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳ",
        "ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚ"};
    public static final String[] maespecialcheckKanna = {"ﾉｳｷﾖｳ)","ｷﾞﾖｷﾖｳ)","ｾｲｷﾖｳ)","ｼﾕｳｷﾖｳ)"};

	// 以外の後漢字
	private static final String[] exceptEndKanji = {"事業団", "協同組合", "生産組合"};
	
    // 以外の後ｶﾅ
    // private static final String[] exceptEndKana = {"(ｷﾖｳ)","ｷﾖｳ)","(ｷﾖｳ","ｷﾖｳﾄﾞｳｸﾐｱｲ", "ｼﾞﾀﾞﾝ", "ｼﾞｷﾞﾖｳﾀﾞﾝ", "ｲｼﾔ", "ｾｲｻﾝｸﾐｱｲ"};

	
    // 法人格-協同組合
    public static final String HOUJINNKAKU_KYOUDOU = "16";
    
	// 正式法人格（漢字）チェック用リスト
	public static final String[] corpName = {"医療法人財団","（医財）","医財）","医財","医療法人社団","（医社）","（医社",
                                                "医社）","医社","特定医療法人財団","特定医療法人社団","社会医療法人財団",
                                                "社会医療法人社団","特別医療法人","特定医療法人","社会医療法人","医療法人",
                                                "（医）","（医","医）","（イ）","株式会社","（株）","（株","株）","（カ）","㈱", "有限責任監査法人", "監査法人","（監）",
                                                "大学共同利用機関法人","国立大学法人","公立大学法人","準学校法人","（学）","（学法）",
                                                "企業組合","（企）","（企","企）","生活協同組合","農業協同組合","漁業協同組合",
                                                "（生協）","（生協","生協）","（協業）",
                                                "協業組合","協同組合連合会","協同組合","（協）","協連","共済組合",
                                                "一般財団法人","一般社団法人","公益財団法人","財団法人","（財）","合資会社","（合資）","（資）",
                                                "（合）","合同会社","公益社団法人","社団法人","（社）","宗教法人","（宗）","商連","信金","信用金庫",
                                                "信用組合","商工組合連合会","相互会社","（相）","（農）",
                                                "農事組合法人","農業組合法人","農法","社会福祉法人","（福）","合名会社",
                                                "（名）","有限会社","有限公司","（有）","（ユ）","労金","労働金庫","ＩＮＣ．","．ＬＴＤ",
                                                // ADD BY SUNJIAYANG 20130422 FOR S0130032（「相互保険組合」、「相保組」）
                                                "健康保険組合","健保組","相互保険組合","相保組","森林組合連合会",
                                                "森林組合","事業団","事団","生産組合","特許業務法人",
                                                "管理組合法人","厚生保護法人","更生保護法人","行政書士法人","司法書士法人",
                                                "社会保険労務士法人","証券会員制法人","職業訓練法人","税理士法人","土地家屋調査士法人",
                                                "特定非営利活動法人","地方独立行政法人","独立行政法人","不動産投資法人","投資法人","弁護士法人",
                                                "無限責任中間法人","有限責任中間法人","労働組合","労組","特定目的会社","有限責任事業組合"
                                                };
	
	// 前法人格（漢字）チェック用リスト
	private static final String[] maeCorp = {"イ）","カ）","学）","学法）","漁協）","農協）","協）","財）","合資）","資）","合）",
								"社）","宗）", "相）","農）","福）","名）","有）","ユ）","（遡及）","監）", "特許）",
								// ADD BY SUNJIAYANG 20130422 FOR S0130032（「相保）」）
								"同）", "大）", "特非）", "労組）", "健保）", "相保）", "協組）", "共済）", "独）",
								"行）", "司）", "税）", "弁）", "更保）","協業","ＬＬＰ）"};
	
	// 後法人（漢字）チェック用リスト
	private static final String[] atoCorp = {"（イ","（カ","（学","（学法","（協","（財","（合資","（資",
									"（合","（社","（宗","（名","（有","（ユ","（福","（相","（監","学校法人"};
	
    // 正式法人格（カナ）チェック用用リスト

//    public static final String[] corpNameKana = {"(ｻﾞｲ)",".ｻﾞｲ.","*ｻﾞｲ*","(ｻﾞｲ ",".ｻﾞｲ ","*ｻﾞｲ ","(ｶﾝ)","(ｶﾞｸ)",".ｶﾞｸ.",
//                                            "*ｶﾞｸ*","(ｶﾞｸ ",".ｶﾞｸ ","*ｶﾞｸ ","(ｼﾕｳ)",".ｼﾕｳ.","*ｼﾕｳ*","(ｼﾕｳ ",
//                                            ".ｼﾕｳ ","*ｼﾕｳ ","(ｶﾌﾞ)",".ｶﾌﾞ.","*ｶﾌﾞ*","(ｼﾔ)",".ｼﾔ.","*ｼﾔ*","(ｼﾔ ",
//                                            ".ｼﾔ ","*ｼﾔ ","(ﾌｸ)",".ﾌｸ.","*ﾌｸ*","(ﾌｸ ",".ﾌｸ ","*ﾌｸ ","(ｶ ",".ｶ ","*ｶ ",
//                                            "(ｶ)",".ｶ.","*ｶ*","(ﾕ ",".ﾕ ","*ﾕ ","(ﾕ)",".ﾕ.","*ﾕ*","(ﾒ ",".ﾒ ","*ﾒ ",
//                                            "(ﾒ)",".ﾒ.","*ﾒ*","(ｼ ",".ｼ ","*ｼ ","(ｼ)",".ｼ.","*ｼ*","(ｲ ",".ｲ ","*ｲ ",
//                                            "(ｲ)",".ｲ.","*ｲ*","(ｿｳ)","(ｿ ",".ｿ ","*ｿ ","(ｿ)",".ｿ.","*ｿ*","(ｷﾖｳﾄﾞｳｸﾐｱｲ)",
//                                            "(ﾉｳｷﾖｳ)","(ｷﾞﾖｷﾖｳ)","(ｾｲｷﾖｳ)","ﾉｳｷﾞﾖｳｷﾖｳﾄﾞｳｸﾐｱｲ","ｷﾞﾖｷﾞﾖｳｷﾖｳﾄﾞｳｸﾐｱｲ","ｾｲｶﾂｷﾖｳﾄﾞｳｸﾐｱｲ",
//                                            "(ｷﾖｳ)","(ｷ)",
//                                            "ｼﾔﾛｳｼ","ｼﾞﾕﾝｶﾞﾂｺｳﾎｳｼﾞﾝ","ｼﾖｸｷﾞﾖｳｸﾚﾝﾎｳｼﾞﾝ","ﾀﾞｲｶﾞｸｷﾖｳﾄﾞｳﾘﾖｳｷｶﾝﾎｳｼﾞﾝ","ﾄﾁｶｵｸﾁﾖｳｻｼﾎｳｼﾞﾝ","ﾕｳｹﾞﾝｾｷﾆﾝｼﾞｷﾞﾖｳｸﾐｱｲ",
//                                            "ｼｬﾛｳｼ","ｼﾞﾕﾝｶﾞｯｺｳﾎｳｼﾞﾝ","ｼｮｸｷﾞｮｳｸﾚﾝﾎｳｼﾞﾝ","ﾀﾞｲｶﾞｸｷｮｳﾄﾞｳﾘﾖｳｷｶﾝﾎｳｼﾞﾝ","ﾄﾁｶｵｸﾁｮｳｻｼﾎｳｼﾞﾝ","ﾕｳｹﾞﾝｾｷﾆﾝｼﾞｷﾞｮｳｸﾐｱｲ",
//                                            "ﾌﾄﾞｳｻﾝﾄｳｼﾎｳｼﾞﾝ","ﾄｳｼﾎｳｼﾞﾝ","ﾄｸﾍﾞﾂｲﾘﾖｳﾎｳｼﾞﾝ","ﾄｸﾃｲｲﾘﾖｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ","ﾄｸﾃｲｲﾘﾖｳﾎｳｼﾞﾝ","ﾕｳｹﾞﾝｺﾝｽ",
//                                            "ｼﾔｶｲｲﾘﾖｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ","ｼﾔｶｲｲﾘﾖｳﾎｳｼﾞﾝ","ｼｬｶｲｲﾘﾖｳﾎｳｼﾞﾝ",
//                                            "ｲﾂﾊﾟﾝｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ","ｺｳｴｷｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ","ﾄｸﾃｲｲﾘｮｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ","ｼｬｶｲｲﾘｮｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ","ｺｳｴｷｼﾔﾀﾞﾝﾎｳｼﾞﾝ","ﾄｸﾃｲﾓｸﾃｷｶｲｼﾔ","ｾｲｻﾝｸﾐｱｲ"};
	
	 public static final String[] corpNameKana = {"(ｻﾞｲ)",".ｻﾞｲ.","*ｻﾞｲ*","(ｻﾞｲ ",".ｻﾞｲ ","*ｻﾞｲ ","(ｶﾝ)","(ｶﾞｸ)",".ｶﾞｸ.",
         										"*ｶﾞｸ*","(ｶﾞｸ ",".ｶﾞｸ ","*ｶﾞｸ ","(ｼﾕｳ)",".ｼﾕｳ.","*ｼﾕｳ*","(ｼﾕｳ ",
         										".ｼﾕｳ ","*ｼﾕｳ ","(ｶﾌﾞ)",".ｶﾌﾞ.","*ｶﾌﾞ*","(ｼﾔ)",".ｼﾔ.","*ｼﾔ*","(ｼﾔ ",
         										".ｼﾔ ","*ｼﾔ ","(ﾌｸ)",".ﾌｸ.","*ﾌｸ*","(ﾌｸ ",".ﾌｸ ","*ﾌｸ ","(ｶ ",".ｶ ","*ｶ ",
         										"(ｶ)",".ｶ.","*ｶ*","(ﾕ ",".ﾕ ","*ﾕ ","(ﾕ)",".ﾕ.","*ﾕ*","(ﾒ ",".ﾒ ","*ﾒ ",
         										"(ﾒ)",".ﾒ.","*ﾒ*","(ｼ ",".ｼ ","*ｼ ","(ｼ)",".ｼ.","*ｼ*","(ｲ ",".ｲ ","*ｲ ",
         										"(ｲ)",".ｲ.","*ｲ*","(ｿｳ)","(ｿ ",".ｿ ","*ｿ ","(ｿ)",".ｿ.","*ｿ*","(ｷﾖｳﾄﾞｳｸﾐｱｲ)",
         										"(ﾉｳｷﾖｳ)","(ｷﾞﾖｷﾖｳ)","(ｾｲｷﾖｳ)","ﾉｳｷﾞﾖｳｷﾖｳﾄﾞｳｸﾐｱｲ","ｷﾞﾖｷﾞﾖｳｷﾖｳﾄﾞｳｸﾐｱｲ","ｾｲｶﾂｷﾖｳﾄﾞｳｸﾐｱｲ",
         										"(ｷﾖｳ)","(ｷ)",
         										"ｼﾔﾛｳｼ","ｼﾞﾕﾝｶﾞﾂｺｳﾎｳｼﾞﾝ","ｼﾖｸｷﾞﾖｳｸﾚﾝﾎｳｼﾞﾝ","ﾀﾞｲｶﾞｸｷﾖｳﾄﾞｳﾘﾖｳｷｶﾝﾎｳｼﾞﾝ","ﾄﾁｶｵｸﾁﾖｳｻｼﾎｳｼﾞﾝ","ﾕｳｹﾞﾝｾｷﾆﾝｼﾞｷﾞﾖｳｸﾐｱｲ",
         										"ｼｬﾛｳｼ","ｼﾞﾕﾝｶﾞｯｺｳﾎｳｼﾞﾝ","ｼｮｸｷﾞｮｳｸﾚﾝﾎｳｼﾞﾝ","ﾀﾞｲｶﾞｸｷｮｳﾄﾞｳﾘﾖｳｷｶﾝﾎｳｼﾞﾝ","ﾄﾁｶｵｸﾁｮｳｻｼﾎｳｼﾞﾝ","ﾕｳｹﾞﾝｾｷﾆﾝｼﾞｷﾞｮｳｸﾐｱｲ",
         										"ﾌﾄﾞｳｻﾝﾄｳｼﾎｳｼﾞﾝ","ﾄｳｼﾎｳｼﾞﾝ","ﾄｸﾍﾞﾂｲﾘﾖｳﾎｳｼﾞﾝ","ﾄｸﾃｲｲﾘﾖｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ","ﾄｸﾃｲｲﾘﾖｳﾎｳｼﾞﾝ","ﾕｳｹﾞﾝｺﾝｽ",
         										"ｼﾔｶｲｲﾘﾖｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ","ｼﾔｶｲｲﾘﾖｳﾎｳｼﾞﾝ","ｼｬｶｲｲﾘﾖｳﾎｳｼﾞﾝ",
         										"ｲﾂﾊﾟﾝｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ","ｺｳｴｷｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ","ﾄｸﾃｲｲﾘｮｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ","ｼｬｶｲｲﾘｮｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ","ｺｳｴｷｼﾔﾀﾞﾝﾎｳｼﾞﾝ","ﾄｸﾃｲﾓｸﾃｷｶｲｼﾔ"};

    // 前法人格（カナ）チェック用リスト

//    private static final String[] maeCorpKana = {"ｻﾞｲﾀﾞﾝ)","ｻﾞｲ)","ｻﾞｲ.","ｻﾞｲ*","ｶﾞﾂｺｳ)","ｼﾕｳｷﾖｳ)","ｼﾕｳ)","ｼﾕｳ.","ｼﾕｳ*",
//                                                    "ｶﾌﾞ)","ｶﾌﾞ.","ｶﾌﾞ*","ｼﾔ)","ｼﾔ.","ｼﾔ*","ｼﾔｶｲﾌｸｼ)","ﾌｸ)","ﾌｸ.","ﾌｸ*","ｶﾝｻ)","ｶﾝ)","(ｶ)","*ｶ*", 
//                                                    "ｶ)","ｶ.","ｶ*","ﾕ)","ﾕ.","ﾕ*","ｼ)","ｼ.","ｼ*","ｿｳ)","ｿ)","ｿ.","ｿ*","ﾒ)",
//                                                    "ﾒ.","ﾒ*","ｲﾘﾖｳ)ｼﾔﾀﾞﾝ","ｲﾘﾖｳ)ｻﾞｲﾀﾞﾝ","ｲﾘﾖｳ)","ｲ)","ｲ.","ｲ*","KK","ﾄﾂｷﾖ)","ｷ)","ﾉｳｷﾖｳ)","ｷﾞﾖｷﾖｳ)","ｾｲｷﾖｳ)","ｷﾖｳ)"};
	 
	 private static final String[] maeCorpKana = {"ｻﾞｲﾀﾞﾝ)","ｻﾞｲ)","ｻﾞｲ.","ｻﾞｲ*","ｶﾞﾂｺｳ)","ｼﾕｳｷﾖｳ)","ｼﾕｳ)","ｼﾕｳ.","ｼﾕｳ*",
         											"ｶﾌﾞ)","ｶﾌﾞ.","ｶﾌﾞ*","ｼﾔ)","ｼﾔ.","ｼﾔ*","ｼﾔｶｲﾌｸｼ)","ﾌｸ)","ﾌｸ.","ﾌｸ*","ｶﾝｻ)","ｶﾝ)","(ｶ)","*ｶ*", 
         											"ｶ)","ｶ.","ｶ*","ﾕ)","ﾕ.","ﾕ*","ｼ)","ｼ.","ｼ*","ｿｳ)","ｿ)","ｿ.","ｿ*","ﾒ)",
         											"ﾒ.","ﾒ*","ｲﾘﾖｳ)ｼﾔﾀﾞﾝ","ｲﾘﾖｳ)ｻﾞｲﾀﾞﾝ","ｲﾘﾖｳ)","ｲ)","ｲ.","ｲ*","KK","ﾄﾂｷﾖ)","ｷ)","ﾉｳｷﾖｳ)","ｷﾞﾖｷﾖｳ)","ｾｲｷﾖｳ)","ｷﾖｳ)","ｾｲｻﾝｸﾐｱｲ"};

	// 後法人格（カナ）チェック用リスト
//	public static final String[] atoCorpKana = {"ﾛｳﾄﾞｿｳｸﾐｱｲ","ﾛｳﾄﾞｳｸﾐｱｲ","ﾛｳﾄﾞｳｸ","ﾛｳﾄﾞｳｷﾝｺ","ﾛｳｸﾐ","ﾛｳｷﾝ","ﾕｳｹﾞﾝｶﾞｲｼﾔ","ﾕｳｹﾞﾝｶｲｼﾔ","ﾉｳｼﾞｸﾐｱｲﾎｳｼﾞﾝ",
//                                                    "ﾉｳｼﾞｸﾐｱｲ","ﾄﾂｷﾖｷﾞﾖｳﾑﾎｳｼﾞﾝ","ﾁﾎｳﾄﾞｸﾘﾂｷﾞﾖｳｾｲﾎｳｼﾞﾝ","ﾄﾞｸﾘﾂｷﾞﾖｳｾｲﾎｳｼﾞﾝ","ｿｳｺﾞｶﾞｲｼﾔ","ｿｳｺﾞｶｲｼﾔ","ｾﾞｲﾘｼﾎｳｼﾞﾝ","ｼﾝﾘﾝｸﾐｱｲﾚﾝｺﾞｳｶｲ",
//                                                    "ｼﾝﾘﾝｸﾐｱｲ","ｼﾝﾖｳｸﾐｱｲ","ｼﾝﾖｳｷﾝｺ","ｼﾝｿ","ｼﾝｷﾝ","ｼﾖｳｺｳｸﾐｱｲﾚﾝｺﾞｳｶｲ","ｼﾖｳｺｳｸﾐｱｲﾚﾝｺﾞｳｶ",
//                                                    "ｼﾖｳｺｳｸ","ｼﾕｳｷﾖｳﾎｳｼﾞﾝ","ｼﾔﾀﾞﾝﾎｳｼﾞﾝ","ｼﾔｶｲﾌｸｼﾎｳｼﾞﾝ","ｼﾎｳｼﾖｼﾎｳｼﾞﾝ","ｼﾞﾀﾞﾝ","ｼﾞｷﾞﾖｳﾀﾞﾝ",
//                                                    "ｼﾞｷﾞﾖｳﾀﾞ","ｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ","ｺﾞｳﾒｲｶﾞｲｼﾔ","ｺﾞｳﾒｲｶｲｼﾔ","ｺﾞｳﾄﾞｳｶﾞｲｼﾔ","ｺﾞｳｼｶﾞｲｼﾔ","ｺﾞｳｼｶｲｼﾔ","ｹﾝｺｳﾎｹﾝｸﾐｱｲ","ｹﾝｺｳﾎｹﾝｸﾐ",
//                                                    "ｹﾝｺｳﾎｹﾝｸﾐｱｲ","ｹﾝｺｳｸ","(ﾉｳｷﾖｳ","(ｷﾞﾖｷﾖｳ","(ｾｲｷﾖｳ","ｷﾖｳﾚﾝ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳｶｲ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳｶ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺ",
//                                                    "ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚ","ｷﾖｳﾄﾞｳｸﾐｱｲ","ｷﾖｳﾄﾞｳｸﾐｱ","ｷﾖｳﾄﾞｳｸﾐ","ｷﾖｳﾄﾞｳｸﾐ","ｷﾞﾖｳｾｲｼﾖｼﾎｳｼﾞﾝ","ｷﾖｳｻｲｸﾐｱｲ","ｷｮｳｻｲｸﾐｱｲ",
//                                                    "ｷﾖｳｷﾞﾖｸﾐｱｲ","ｷﾖｳｷﾞﾖｳｸﾐｱｲ","ｷﾖｳｷﾞ","ｷｷﾞﾖｳｸﾐｱｲ","ｷｳｷﾞ","ｶﾝﾘｸﾐｱｲﾎｳｼﾞﾝ",
//                                                    "ﾕｳｹﾞﾝｾｷﾆﾝｶﾝｻﾎｳｼﾞﾝ","ｶﾝｻﾎｳｼﾞﾝ","ｶﾌﾞｼｷｶﾞｲｼﾔ","ｶﾌﾞｼｷｶｲｼﾔ",
//                                                    "ｶﾞﾂｺｳﾎｳｼﾞﾝ","ｲﾘﾖｳﾎｳｼﾞﾝ","ｲｼﾔ","YK","SH","KR","KIK","KGK","KDK","GSK","GK","(ﾒｲ","(ﾅ",
//                                                    "(ﾄﾞｳ","(ｿｳ","(ｼﾝｿ","(ｼﾝｸﾐ","(ｼﾝｷﾝ","(ｼﾝ","(ｺﾞ","(ｹﾝｺｳｸ","(ｷﾖｳﾚﾝ","(ｷﾖｳﾄﾞｳ","(ｷﾖｳｸﾐ","(ｷﾖｳｷﾞﾖｳ","(ｷﾖｳｱｲ","(ｷﾖｳ","(ｷﾞﾖｳ","(ｷｷﾞﾖｳ",
//                                                    "(ｷ","(ｶﾝ","(ｶﾌﾞ","（ﾎｺﾞ","(ｷﾞﾖ","(ﾀﾞｲ","(ｼﾎｳ","(ｾﾞｲ","(ﾄｸﾋ","(ﾄﾞｸ","(ﾍﾞﾝ","(ﾁﾕｳ","(ﾉｳ","(ﾄﾞ"};
	 
	 public static final String[] atoCorpKana = {"ﾛｳﾄﾞｿｳｸﾐｱｲ","ﾛｳﾄﾞｳｸﾐｱｲ","ﾛｳﾄﾞｳｸ","ﾛｳﾄﾞｳｷﾝｺ","ﾛｳｸﾐ","ﾛｳｷﾝ","ﾕｳｹﾞﾝｶﾞｲｼﾔ","ﾕｳｹﾞﾝｶｲｼﾔ","ﾉｳｼﾞｸﾐｱｲﾎｳｼﾞﾝ",
         											"ﾉｳｼﾞｸﾐｱｲ","ﾄﾂｷﾖｷﾞﾖｳﾑﾎｳｼﾞﾝ","ﾁﾎｳﾄﾞｸﾘﾂｷﾞﾖｳｾｲﾎｳｼﾞﾝ","ﾄﾞｸﾘﾂｷﾞﾖｳｾｲﾎｳｼﾞﾝ","ｿｳｺﾞｶﾞｲｼﾔ","ｿｳｺﾞｶｲｼﾔ","ｾﾞｲﾘｼﾎｳｼﾞﾝ","ｼﾝﾘﾝｸﾐｱｲﾚﾝｺﾞｳｶｲ",
         											"ｼﾝﾘﾝｸﾐｱｲ","ｼﾝﾖｳｸﾐｱｲ","ｼﾝﾖｳｷﾝｺ","ｼﾝｿ","ｼﾝｷﾝ","ｼﾖｳｺｳｸﾐｱｲﾚﾝｺﾞｳｶｲ","ｼﾖｳｺｳｸﾐｱｲﾚﾝｺﾞｳｶ",
         											"ｼﾖｳｺｳｸ","ｼﾕｳｷﾖｳﾎｳｼﾞﾝ","ｼﾔﾀﾞﾝﾎｳｼﾞﾝ","ｼﾔｶｲﾌｸｼﾎｳｼﾞﾝ","ｼﾎｳｼﾖｼﾎｳｼﾞﾝ",
         											"ｼﾞｷﾞﾖｳﾀﾞ","ｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ","ｺﾞｳﾒｲｶﾞｲｼﾔ","ｺﾞｳﾒｲｶｲｼﾔ","ｺﾞｳﾄﾞｳｶﾞｲｼﾔ","ｺﾞｳｼｶﾞｲｼﾔ","ｺﾞｳｼｶｲｼﾔ","ｹﾝｺｳﾎｹﾝｸﾐｱｲ","ｹﾝｺｳﾎｹﾝｸﾐ",
         											// ADD BY SUNJIAYANG 20130422 FOR S0130032（「ｿｳｺﾞﾎｹﾝｸﾐｱｲ」、「ｿｳｺﾞﾎｹﾝｸﾐ」、「ｿｳｸﾐ」）
         											"ｹﾝｺｳﾎｹﾝｸﾐｱｲ","ｹﾝｺｳｸ","ｿｳｺﾞﾎｹﾝｸﾐｱｲ","ｿｳｺﾞﾎｹﾝｸﾐ","ｿｳｸﾐ","(ﾉｳｷﾖｳ","(ｷﾞﾖｷﾖｳ","(ｾｲｷﾖｳ","ｷﾖｳﾚﾝ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳｶｲ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳｶ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞｳ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺﾞ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝｺ",
         											"ｷﾖｳﾄﾞｳｸﾐｱｲﾚﾝ","ｷﾖｳﾄﾞｳｸﾐｱｲﾚ","ｷﾖｳﾄﾞｳｸﾐｱ","ｷﾖｳﾄﾞｳｸﾐ","ｷﾖｳﾄﾞｳｸﾐ","ｷﾞﾖｳｾｲｼﾖｼﾎｳｼﾞﾝ","ｷﾖｳｻｲｸﾐｱｲ","ｷｮｳｻｲｸﾐｱｲ",
         											"ｷﾖｳｷﾞﾖｸﾐｱｲ","ｷﾖｳｷﾞﾖｳｸﾐｱｲ","ｷﾖｳｷﾞ","ｷｷﾞﾖｳｸﾐｱｲ","ｷｳｷﾞ","ｶﾝﾘｸﾐｱｲﾎｳｼﾞﾝ",
         											"ﾕｳｹﾞﾝｾｷﾆﾝｶﾝｻﾎｳｼﾞﾝ","ｶﾝｻﾎｳｼﾞﾝ","ｶﾌﾞｼｷｶﾞｲｼﾔ","ｶﾌﾞｼｷｶｲｼﾔ",
         											"ｶﾞﾂｺｳﾎｳｼﾞﾝ","ｲﾘﾖｳﾎｳｼﾞﾝ","YK","SH","KR","KIK","KGK","KDK","GSK","GK","(ﾒｲ","(ﾅ",
         											// ADD BY SUNJIAYANG 20130422 FOR S0130032（「(ｿｳｸﾐ」） 
         											"(ﾄﾞｳ","(ｿｳ","(ｼﾝｿ","(ｼﾝｸﾐ","(ｼﾝｷﾝ","(ｼﾝ","(ｺﾞ","(ｹﾝｺｳｸ","(ｿｳｸﾐ","(ｷﾖｳﾚﾝ","(ｷﾖｳﾄﾞｳ","(ｷﾖｳｸﾐ","(ｷﾖｳｷﾞﾖｳ","(ｷﾖｳｱｲ","(ｷﾞﾖｳ","(ｷｷﾞﾖｳ",
         											"(ｷ","(ｶﾝ","(ｶﾌﾞ","（ﾎｺﾞ","(ｷﾞﾖ","(ﾀﾞｲ","(ｼﾎｳ","(ｾﾞｲ","(ﾄｸﾋ","(ﾄﾞｸ","(ﾍﾞﾝ","(ﾁﾕｳ","(ﾉｳ","(ﾄﾞ"};
	
    // ADD BY HUDONG 20120712 FOR S0120012 END
    //法人格漢字削除用リスト

	public static final String[] allCorpName = { "大学共同利用機関法人", "社会保険労務士法人",
            "土地家屋調査士法人", "特定非営利活動法人", "無限責任中間法人", "有限責任中間法人", 
            "有限責任監査法人","特定医療法人財団","特定医療法人社団","社会医療法人財団",
            "社会医療法人社団","地方独立行政法人","有限責任事業組合","森林組合連合会",
            "協同組合連合会","商工組合連合会", "証券会員制法人", "不動産投資法人", "医療法人財団", "医療法人社団", "社会福祉法人",
            "健康保険組合", "特許業務法人", "管理組合法人", "厚生保護法人", "行政書士法人", "国立大学法人", "公立大学法人",
            "司法書士法人", "職業訓練法人", "独立行政法人", "特別医療法人", "特定医療法人", "特定目的会社","生活協同組合", "農業組合法人",
            "農業協同組合","漁業協同組合","社会医療法人","一般財団法人","一般社団法人","公益財団法人","公益社団法人",
            "農事組合法人", "準学校法人", "税理士法人", "弁護士法人", "更生保護法人","（ＡＦＳ）", "無効データ", "株式会社",
            "有限会社", "有限公司","合資会社", "合名会社", "合同会社","財団法人", "社団法人", "宗教法人", "医療法人", "学校法人",
            "相互会社", "監査法人", "企業組合", "協同組合", "協業組合", "共済組合", "商工組合", "信用金庫",
            "信用組合", "森林組合", "生産組合", "労働組合", "労働金庫", "投資法人", "（医財）", "（医社）", "（学法）",
            "（生協）", "（協業）", "（合資）", "ＩＮＣ．", "．ＬＴＤ", "使用不可", "使用禁止", "（遡及）",
            "健保組", "特許）", "事業団", "その他", "医財）", "（医社", "医社）", "（医）", "（イ）",
            "（株）", "（カ）", "（監）", "（学）", "（企）", "（生協", "生協）", "（協）", "（財）",
            "（資）", "（合）", "（社）", "（宗）", "（相）", "（農）", "（福）", "（名）", "（有）",
            "（ユ）", "（％）", "学法）", "合資）", "（学法", "（合資", "株）", "有）", "資）", "名）",
            "財）", "社）", "宗）", "医）", "医財", "医社", "学）", "福）", "相）", "監）", "企）",
            "協）", "協業", "共済", "協連", "商工", "商連", "信金", "信組", "森組", "労組", "農法", "事団", "生産",
            "労金", "（医", "（株", "（企", "本社", "イ）", "カ）", "合）", "農）", "ユ）", "（イ",
            "（カ", "（学", "（協", "（財", "（資", "（合", "（社", "（宗", "（有", "㈱", "㏍",
            "㈲", "?" };
    
    //法人格カナ削除用リスト

    private static final String[] allCorpNameKana = { "ｼﾔｶｲｲﾘﾖｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ", "ﾕｳｹﾞﾝｾｷﾆﾝｼﾞｷﾞﾖｳｸﾐｱｲ", "ﾕｳｹﾞﾝｾｷﾆﾝｼﾞｷﾞｮｳｸﾐｱｲ", "ﾄｸﾃｲｲﾘｮｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ", "ﾄｸﾃｲｲﾘﾖｳﾎｳｼﾞﾝｻﾞｲﾀﾞﾝ",
    		"ｷﾞﾖｷﾞﾖｳｷﾖｳﾄﾞｳｸﾐｱｲ", "ﾉｳｷﾞﾖｳｷﾖｳﾄﾞｳｸﾐｱｲ", "ｼﾖｳｺｳｸﾐｱｲﾚﾝｺﾞｳｶｲ", "ﾄﾞｸﾘﾂｷﾞﾖｳｾｲﾎｳｼﾞﾝ", "ｼﾝﾘﾝｸﾐｱｲﾚﾝｺﾞｳｶｲ", "ｲﾂﾊﾟﾝｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ", "ｺｳｴｷｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ", "ｺｳｴｷｼﾔﾀﾞﾝﾎｳｼﾞﾝ",
            "ﾄﾂｷﾖｷﾞﾖｳﾑﾎｳｼﾞﾝ", "ﾉｳｼﾞｸﾐｱｲﾎｳｼﾞﾝ", "ｼﾔｶｲｲﾘﾖｳﾎｳｼﾞﾝ","ｼﾔｶｲﾌｸｼﾎｳｼﾞﾝ", "ﾄｸﾃｲﾓｸﾃｷｶｲｼﾔ","ｲﾘﾖｳ)ｻﾞｲﾀﾞﾝ",
            "ｹﾝｺｳﾎｹﾝｸﾐｱｲ", "ｷﾖｳｷﾞﾖｳｸﾐｱｲ", "ｻﾞｲﾀﾞﾝﾎｳｼﾞﾝ", "ｼﾕｳｷﾖｳﾎｳｼﾞﾝ",
            "ｲﾘﾖｳ)ｼﾔﾀﾞﾝ", "ｶﾌﾞｼｷｶﾞｲｼﾔ", "ｶﾞﾂｺｳﾎｳｼﾞﾝ", "ｷﾖｳﾄﾞｳｸﾐｱｲ",
            "ｼﾔﾀﾞﾝﾎｳｼﾞﾝ", "ｺﾞｳﾄﾞｳｶﾞｲｼﾔ", "ｺﾞｳﾒｲｶﾞｲｼﾔ", "ﾕｳｹﾞﾝｶﾞｲｼﾔ", "ｿｳｺﾞｶﾞｲｼﾔ", "ｷﾖｳｻｲｸﾐｱｲ",
            "ｼﾖｳｺｳｸﾐｱｲ", "ｼﾞｷﾞﾖｳﾀﾞﾝ", "ﾉｳｼﾞｸﾐｱｲ)", "ｲﾘﾖｳﾎｳｼﾞﾝ", "ｶﾌﾞｼｷｶｲｼﾔ",
            "ｷｷﾞﾖｳｸﾐｱｲ", "ｺﾞｳｼｶﾞｲｼﾔ", "ｺﾞｳﾒｲｶｲｼﾔ", "ﾕｳｹﾞﾝｶｲｼﾔ", "ｼﾔｶｲﾌｸｼ)",
            "ｼﾝﾖｳｸﾐｱｲ", "ｼﾝﾘﾝｸﾐｱｲ", "ｾｲｻﾝｸﾐｱｲ", "ﾛｳﾄﾞｳｷﾝｺ", "ｶﾝｻﾎｳｼﾞﾝ",
            "ｺﾞｳｼｶｲｼﾔ", "ﾕｳｹﾞﾝｺﾝｽ", "ｿｳｺﾞｶｲｼﾔ", "ｻﾞｲﾀﾞﾝ)", "ｼﾕｳｷﾖｳ)", "ｼﾝﾖｳｷﾝｺ", "ｶﾞﾂｺｳ)", "(ﾉｳｷﾖｳ", "(ｷﾞﾖｷﾖｳ",
            "ｷﾖｳｷﾞ", "ｷﾖｳｻｲ", "ｷﾖｳﾚﾝ", "ｹﾝｺｳｸ", "ｼﾖｳｺｳ", "ｼﾖｳﾚﾝ", "ｼﾞﾀﾞﾝ",
            "ﾄﾂｷﾖ)", "(ｻﾞｲ)", "(ｼﾕｳ)", "(ｶﾞｸ)", "(ｷﾖｳ)", "ｲﾘﾖｳ)", ".ｻﾞｲ.",
            "*ｻﾞｲ*", ".ｶﾞｸ.", "*ｶﾞｸ*", ".ｼﾕｳ.", "*ｼﾕｳ*", "(ｶﾌﾞ)", ".ｶﾌﾞ.",
            "*ｶﾌﾞ*", "ｻﾞｲ)", "ｼﾕｳ)", "ｲｻﾞｲ", "ｶﾞｸ)", "ｷﾖｳ)", "ｼﾝｷﾝ", "ｼﾝｸﾐ",
            "ｾｲｻﾝ", "ﾛｳｷﾝ", "(ﾄﾞｸ", "（ﾎｺﾞ", "(ｼﾔ)", "(ｿｳ)", "(ｶﾝ)", "(ｻﾞｲ", "(ｼﾕｳ", "(ｶﾞｸ",
            "(ﾌｸ)", "(ｷﾖｳ", "ｶﾝｻ)", ".ｻﾞｲ", "*ｻﾞｲ", ".ｶﾞｸ", "*ｶﾞｸ", ".ｼﾕｳ",
            "*ｼﾕｳ", ".ｼﾔ.", "*ｼﾔ*", ".ﾌｸ.", "*ﾌｸ*", "ｻﾞｲ.", "ｻﾞｲ*", "ｶﾞｸ.",
            "ｶﾞｸ*", "ｼﾕｳ.", "ｼﾕｳ*", "ｶﾌﾞ)", "ｶﾌﾞ.", "ｶﾌﾞ*", "ｼﾔ)", "ｲｼﾔ",
            "ﾌｸ)", "ｿｳ)", "ｶﾝ)", "ｼﾝｿ", "(ｶ)", "(ﾕ)", "(ｼ)", "(ﾒ)", "(ｲ)",
            "(ﾌｸ", "(ｷ)", "(ｼﾔ", "(ｿｳ", "(ｶﾝ", "GSK", "KIK", "KDK", "KGK",
            "ｻﾞｲ", ".ｼﾔ", "*ｼﾔ", ".ﾌｸ", "*ﾌｸ", ".ｶ.", "*ｶ*", ".ﾕ.", "*ﾕ*",
            ".ﾒ.", "*ﾒ*", ".ｼ.", "*ｼ*", ".ｲ.", "*ｲ*", "(ｿ)", ".ｿ.", "*ｿ*",
            "ｼﾔ.", "ｼﾔ*", "ﾌｸ.", "ﾌｸ*", "ｶ)", "ﾕ)", "ｼ)", "ﾒ)", "ｲ)", "ｷ)",
            "(ｶ", "(ﾕ", "(ｼ", "(ﾒ", "(ｲ", "(ｷ", "KK", "YK", "GK", "SH", "KR",
            ".ｶ", "*ｶ", ".ﾕ", "*ﾕ", ".ﾒ", "*ﾒ", ".ｼ", "*ｼ", ".ｲ", "*ｲ", "(ｿ",
            ".ｿ", "*ｿ", "ｶ.", "ｶ*", "ﾕ.", "ﾕ*", "ｼ.", "ｼ*", "ｿ)", "ｿ.", "ｿ*",
            "ﾒ.", "ﾒ*", "ｲ.", "ｲ*", "ｶ " };
	
									
	// 半角スペース
	private static final String hankakuSpace = " ";
	
	public static final String specialChar = "￠";

	/*******************************************************
	* 取引名称カナの名寄せロジック
	* 
	*
	* @param		String
	* @return		String
	* @exception	LocalException
	*******************************************************/
	public static String TorihikiKanaNayose(String torihikisakiName) throws LocalRuntimeException {
		

		// 取引先名カナ文字列、もしくは事業所名カナ文字列がnullの場合、アベンドさせる
		if(torihikisakiName == null) {
			torihikisakiName = "";
		}

		// 取引先名カナ文字列と事業所名カナ文字列が""の場合、そのまま返す
		if(torihikisakiName.equals("")) {
			return torihikisakiName;
		}

		// 名寄せ保持用メンバ

		String nayoseName = torihikisakiName;

		try {
			// 全角を半角に変換
			nayoseName = CommonNayose.convertChar(nayoseName,  doubleCharOperator,singelCharOperator);
			
			/* 法人格削除処理 */
			nayoseName = CommonNayose.deleteCorp(nayoseName, allCorpNameKana);

			// 特殊文字削除"!"#$%&'=~|+*<>?_/;:\@.,?｢｣･｡､()"の削除
			nayoseName = CommonNayose.deleteUniqueChar(nayoseName, ASuniqueChar);
	
			// 半角カタカナ小文字を半角カタカナ大文字に変換
			nayoseName = CommonNayose.convertChar(nayoseName, kanaKomoji, kanaOhmoji);
			
			// ﾁﾞ→ｼﾞ、ﾂﾞ→ｽﾞに変換
			nayoseName = CommonNayose.convertString(nayoseName, didu, zizu);
			
			// ﾆﾂﾎﾟﾝ→ﾆﾎﾝに変換
			nayoseName = CommonNayose.convertString(nayoseName, nippon, nihon);
	
			// 半角スペースを削除
			nayoseName = CommonNayose.deleteUniqueChar(nayoseName, hankakuSpace);
			
		} catch (Exception ex){
			//AS取引カナ名寄せに失敗した場合

			throw new LocalRuntimeException( MessageConstant.ERROR011, "法人カナ名寄せに失敗しました。");
		}
		return nayoseName;
	}
	/*******************************************************
	* 取引先名の名寄せロジック
	* 
	*
	* @param		String
	* @return		String
	* @exception 	LocalException
	*******************************************************/
	public static String TorihikisakiNayose(String name) throws LocalRuntimeException {

		// 文字列がnullの場合、アベンドさせる
		if(name == null) {
			name = "";
		}

		// 文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		String nayoseName = name;
		
		try{
			// 半角カタカナ小文字を半角カタカナ大文字に変換
			nayoseName = CommonNayose.convertChar(nayoseName, kanaKomoji, kanaOhmoji);
			
			// 半角数字を全角数字に変換
			nayoseName = CommonNayose.convertChar(nayoseName, hanNumber, zenNumber);
			
			// 英語小文字を大文字に変換
			nayoseName = nayoseName.toUpperCase();
			
			// 英語半角大文字を全角大文字に変換
			nayoseName = CommonNayose.convertChar(nayoseName, hanEnglish, zenEnglish);
			
			// ﾆﾂﾎﾟﾝ→ﾆﾎﾝに変換
			nayoseName = CommonNayose.convertString(nayoseName, nippon, nihon);
			
			// 半角カタカナを全角カタカナに変換
			nayoseName = CommonNayose.convertChar(nayoseName, hanKana, zenKana);
			
			// ひらがな小文字を大文字に変換
			nayoseName = CommonNayose.convertChar(nayoseName, hiraKomoji, hiraOhmoji);
			
			// カタカナ小文字を大文字に変換
			nayoseName = CommonNayose.convertChar(nayoseName, zenKanaKomoji, zenKanaOhmoji);
			
			// 半角カナ濁音を全角カナ濁音に変換する
			nayoseName = CommonNayose.convertString(nayoseName, hanKanaDakuon, zenKanaDakuon);
			
			// 全角ひらがな文字＋濁音の修正
			nayoseName = 
				CommonNayose.convertString(nayoseName, befZenHiraDakuon, aftZenHiraDakuon);
			
			// 全角カタカナ文字＋濁音の修正
			nayoseName = 
				CommonNayose.convertString(nayoseName, befZenKanaDakuon, zenKanaDakuon);
				
			/* 半角シングルコート×2「''」を全角ダブルクォート「”」に、

			 * 半角三点リーダを全角三点リーダに変換する
			 */
			nayoseName = 
				CommonNayose.convertString(nayoseName, hanOtherSymbol, zenOtherSymbol);
				
			// 記号の全角変換、および統一
			nayoseName = CommonNayose.convertChar(nayoseName, halfSymbol, fullSymbol);

			/* 法人格削除処理 */
			nayoseName = CommonNayose.deleteCorp(nayoseName, allCorpName);
			
			// 特殊文字を削除
			nayoseName = CommonNayose.deleteUniqueChar(nayoseName, uniqueChar);
		} catch (Exception ex){
			//取引先名寄せに失敗した場合

			throw new LocalRuntimeException( MessageConstant.ERROR012, "法人名寄せに失敗した。");
		}
		return nayoseName;
	}
	//yuyinyin add 2010/03/10--start//
	/*******************************************************
	* 企業名カナの名寄せロジック
	* 
	*
	* @param		String
	* @return		String
	* @exception	LocalException
	*******************************************************/
	public static String KigyouKanaNayose(String kigyouName) throws LocalRuntimeException {
		// 企業名カナ文字列がnullの場合、アベンドさせる
		if(kigyouName == null) {
			kigyouName = "";
		}

		// 取引先名カナ文字列と事業所名カナ文字列が""の場合、そのまま返す
		if(kigyouName.equals("")) {
			return kigyouName;
		}

		// 名寄せ保持用メンバ

		String nayoseName = kigyouName;

		try {
			//法人格カナ削除処理

			nayoseName = CommonNayose.deleteCorp(nayoseName, allCorpNameKana);
			// 前方と後方の半角スペースを削除
			nayoseName = StringUtil.trimer(' ', nayoseName);
		} catch (Exception ex){
			//AS取引カナ名寄せに失敗した場合

			throw new LocalRuntimeException( MessageConstant.ERROR011, "企業カナ名寄せに失敗しました。");
		}
		return nayoseName;
	}
	
	/*******************************************************
	* 企業名の名寄せロジック
	* 
	*
	* @param		String
	* @return		String
	* @exception	LocalException
	*******************************************************/
	public static String KigyouNayose(String name) throws LocalRuntimeException {

		// 文字列がnullの場合、アベンドさせる
		if(name == null) {
			name = "";
		}

		// 文字列が""の場合、そのまま返す
		if(name.equals("")) {
			return name;
		}
		String nayoseName = name;
		
		try{
			// 法人格削除処理

			nayoseName = CommonNayose.deleteCorp(nayoseName, allCorpName);
			// 前方と後方の全角スペースを削除
			nayoseName = StringUtil.trimer('　', nayoseName);
		} catch (Exception ex){
			//取引先名寄せに失敗した場合

			throw new LocalRuntimeException( MessageConstant.ERROR012, "企業名寄せに失敗した。");
		}
		return nayoseName;
	}
    /*******************************************************
     * 電話番号の名寄せロジック
     * 
     * 
     * @param String
     * @return String
     * @exception LocalException
     *******************************************************/
    public static String DenwaBangouNayose(String name)
            throws LocalRuntimeException {

        // 文字列がnullの場合、アベンドさせる
        if (name == null) {
            name = "";
        }

        // 文字列が""の場合、そのまま返す
        if (name.equals("")) {
            return name;
        }
        String nayoseName = name;

        try {
            // 特殊文字("-")を削除
            nayoseName = CommonNayose.deleteUniqueChar(nayoseName, "-");
        } catch (Exception ex) {
            // 電話番号寄せに失敗した場合

            throw new LocalRuntimeException(MessageConstant.ERROR012,"電話番号寄せに失敗した。");
        }
        return nayoseName;
    }
	//yuyinyin add 2010/03/10--end//
	
	/*******************************************************
	* 入力内容中に含まれる半角文字を全角文字に置き換える
	* 
	*
	* @param		String
	* @return		String
	* @exception	LocalException
	*******************************************************/
	public static String converseSingleToDouble(String singelString) throws LocalRuntimeException {
		String doubleString = "";
		
		if (StringUtil.isEmpty(singelString)) {
			return singelString;
		}
		
		try{
			//対象文字列首尾のスペースを削除
			doubleString = StringUtil.trim(singelString);
			
			//半角文字と全角文字の混在する文字列を全角文字の文字列に転換する。

			// 半角演算子を全角演算子に変換
			doubleString = CommonNayose.convertChar(doubleString, singelCharOperator, doubleCharOperator);
			
			// 半角数字を全角数字に変換
			doubleString = CommonNayose.convertChar(doubleString, hanNumber, zenNumber);
			
			// 英語半角大文字を全角大文字に変換
			doubleString = CommonNayose.convertChar(doubleString, hanEnglish, zenEnglish);
			
			// 英語半角小文字を全角小文字に変換
			doubleString = CommonNayose.convertChar(doubleString, hanSmallEnglish, zenSmallEnglish);
			
			// 半角カタカナ小文字を半角カタカナ大文字に変換
			doubleString = CommonNayose.convertChar(doubleString, kanaKomoji, kanaOhmoji);
			
			// 半角カタカナを全角カタカナに変換zenKana
			doubleString = CommonNayose.convertChar(doubleString, hanKana, zenKana);
			
			// 入力内容は全角の”～”時，”～”から”－”になります

			doubleString = CommonNayose.convertChar(doubleString, "～", "－");
		} catch (Exception ex){
			//失敗した場合

			//TODO
		}
		
		return doubleString;
	}
	
	// ADD BY HUDONG 20120712 FOR S0120012 START
	/*******************************************************
    * 漢字（取引先・事業所・企業名）の法人格漢字チェック
    * 
    * @param        String　法人格
    * @param        String　法人名漢字
    * @return       法人格がなし場合、true、以外の場合、false
    *******************************************************/
    public static boolean checkCorpKanji(String houjinkaku, String name) {
        // 文字列がnull以外の場合、下記のチェックを実行する。
        if(!StringUtil.isEmpty(name)) {
            int i = 0;
            //農業協同組合,漁業協同組合,生活協同組合,協同組合連合会など特別チェック
            for (i = 0; i < specialcheckKanji.length; i++) {
                if (name.startsWith(specialcheckKanji[i]) || name.endsWith(specialcheckKanji[i])) {
                    return false;
                }
            }
            // 法人格が「協同組合」の時、法人格漢字に「協同組合」がある場合、エラー
            if (HOUJINNKAKU_KYOUDOU.equals(houjinkaku)) {
                if (name.startsWith("協同組合") || name.endsWith("協同組合")) {
                    return false;
                }
            }
            // 以外の後漢字をチェックしない
            for (i = 0; i < exceptEndKanji.length; i++) {
                if (name.endsWith(exceptEndKanji[i])) {
                    name = name.substring(0, name.lastIndexOf(exceptEndKanji[i]));
                    break;
                }
            }
            
            if (StringUtil.isEmpty(name)) {
                return true;
            }
            /* 正式法人格（漢字）のチェック */
            for (i = 0; i < corpName.length; i++) {
                if (name.startsWith(corpName[i]) || name.endsWith(corpName[i])) {
                    return false;
                }
            }
            /* 前法人格（漢字）のチェック */
            for (i = 0; i < maeCorp.length; i++) {
                if (name.startsWith(maeCorp[i])) {
                    return false;
                }
            }
            /* 後法人格（漢字）のチェック */
            for (i = 0; i < atoCorp.length; i++) {
                if (name.endsWith(atoCorp[i])) {
                    return false;
                }
            }
        }
        return true;
    }
    
    /*******************************************************
     * カナ（取引先・事業所・企業名）の法人格カナチェック
     * 
     * @param        String　法人格
     * @param        String　法人名カナ
     * @return       法人格がなし場合、true、以外の場合、false
     *******************************************************/
     public static boolean checkCorpKana(String houjinkaku, String name) {
         // 文字列がnull以外の場合、下記のチェックを実行する。
         if(!StringUtil.isEmpty(name)) {
             
             //農業協同組合,漁業協同組合,生活協同組合,協同組合連合会など特別チェック
             int i = 0;
             for (i = 0; i < specialcheckKanna.length; i++) {
                 if (name.startsWith(specialcheckKanna[i]) || name.endsWith(specialcheckKanna[i])) {
                     return false;
                 }
             }
             for (i = 0; i < maespecialcheckKanna.length; i++) {
                 if (name.startsWith(maespecialcheckKanna[i])) {
                     return false;
                 }
             }
             
             // 法人格が「協同組合」の時、法人格ｶﾅに「ｷﾖｳ)」、(ｷﾖｳ)、(ｷﾖｳ又は ｷﾖｳﾄﾞｳｸﾐｱｲ がある場合、エラー
             if (HOUJINNKAKU_KYOUDOU.equals(houjinkaku)) {
                 if ((name.startsWith("ｷﾖｳ)") || name.endsWith("ｷﾖｳ)"))
                         || (name.startsWith("(ｷﾖｳ)") || name.endsWith("(ｷﾖｳ)"))
                         || (name.startsWith("(ｷﾖｳ") || name.endsWith("(ｷﾖｳ"))
                         || (name.startsWith("ｷﾖｳﾄﾞｳｸﾐｱｲ") || name.endsWith("ｷﾖｳﾄﾞｳｸﾐｱｲ"))) {
                     return false;
                 }
             }
             
             // 以外の後ｶﾅをチェックしない
//             for (i = 0; i < exceptEndKana.length; i++) {
//                 if (name.endsWith(exceptEndKana[i])) {
//                     name = name.substring(0, name.lastIndexOf(exceptEndKana[i]));
//                     break;
//                 }
//             }
             /* 正式法人格（カナ）のチェック */
             for (i = 0; i < corpNameKana.length; i++) {
                 if (name.startsWith(corpNameKana[i]) || name.endsWith(corpNameKana[i])) {
                     return false;
                 }
             }
             /* 前法人格（カナ）のチェック */
             for (i = 0; i < maeCorpKana.length; i++) {
                 if (name.startsWith(maeCorpKana[i])) {
                     return false;
                 }
             }
             /* 後法人格（カナ）のチェック */
             for (i = 0; i < atoCorpKana.length; i++) {
                 if (name.endsWith(atoCorpKana[i])) {
                     return false;
                 }
             }
         }
         return true;
     }
     // ADD BY HUDONG 20120712 FOR S0120012 END
     // Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
 	/*******************************************************
      * 見做し法人チェック
      * 
      * @param        List　法人格
      * @param        String　法人名
      * @return       法人格がなし場合、true、以外の場合、false
      *******************************************************/
      public static boolean checkCorpNm(List<CropListVO> corpList,String name) {
    	  
    	  for(int i =0;i<corpList.size();i++){
			  CropListVO croplistvo = corpList.get(i);
    		  if(croplistvo.getKnjKeinam()!=null && !"".equals(croplistvo.getKnjKeinam())){
	    		  /* 前法人格（カナ）のチェック */
	    		  if(name.startsWith(croplistvo.getKnjKeinam())){
	    			  if(name.startsWith(croplistvo.getKnjKeinam()+"　")){
	    				  return true;
	    			  }
	    		  }
	    		  /* 後法人格（カナ）のチェック */
	    		  if(name.endsWith(croplistvo.getKnjKeinam())){
	    			  if(name.endsWith("　"+croplistvo.getKnjKeinam())){
	    				  return true;
	    			  }
	    		  }
    		  }
    	  }
    	  
          return false;
      }
     // Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
}