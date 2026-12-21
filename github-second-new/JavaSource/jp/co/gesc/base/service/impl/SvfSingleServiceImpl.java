package jp.co.gesc.base.service.impl;

import java.io.File;
import java.util.Iterator;
import java.util.Map;

//import jp.co.fit.vfreport.Vrw32;
import jp.co.fit.vfreport.SvfrClient;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.exception.LocalRuntimeException;
import jp.co.gesc.base.service.SvfSingleService;
import jp.co.gesc.base.util.ConvertUtility;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SvfPropertyUtil;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: SvfSingleServiceImpl.java (PDF生成、出力クラスの基底クラス。)
*　　　　 
* Created: 2008/8/10
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:51:05 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/8/10		Will(DHC)		新規作成
*　 2.0     2013/11/25		sunjiayang    　GEA2_SECOND　GUの作成
**/
public class SvfSingleServiceImpl implements SvfSingleService {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(this.getClass());

	/** PDFオブジェクト * */
//	protected Vrw32 svf = null;
	protected SvfrClient svf = null;

	/** PDFReportConfig オブジェクト * */
	protected SvfPropertyUtil config = null;

	/** SVF Form File 格納ディレクトリ */
	private String svfFormDir = null;

	/** 帳票ファイル格納ディレクトリ */
	private String outDir = null;

	/** Output File Name */
	private String fileName = null;

	/** SVF Form File Name */
	private String svfFormFileName = null;

	/** ログインユーザー */
	private String currentUser = null;

	/** 出力中のページ番号 */
	private int _page;

	/** 出力中の明細番号 */
	private int _line;

	/** １ページ当たりの明細数 */
	private int _linePerPage;
	
	private static final int LINE_INFINITY = 2000000000;
	
	/**
	 * コンストラクタ。 XMLから、form・query・PDFFileのファイル格納ディレクトリ、
	 * 印刷データベースの接続文字列・ユーザ名・パスワードを取得し、 SVF印刷サーバ初期化を行う。
	 * 
	 * @param reportServerAddress
	 *            接続サーバーのIPアドレス
	 */
	public void initialize(String userid) {
		// SVF関数返り値
		int ret = 0;
		this.currentUser = userid;
		try {

			config = SvfPropertyUtil.getInstance();
			//start
			// 接続アドレス取得
			String serverURL = config.getPropertyString(SystemConstant.SVF_DEFAULT_HOSTURL);
			if (logger.isDebugEnabled()) {
				logger.debug("プリンタサーバーの接続アドレス："+serverURL);
			}

//			svf = new Vrw32();
			svf = new SvfrClient(serverURL);
			//end
			// SVF Library初期化
			ret = svf.VrInit();
			if (ret < 0) {
				svf.close();
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"メソッド(VrInit())から不正な戻り値(" + ret + ")が返されました");
			}

			// SVF Formファイル格納ディレクトリ指定
			svfFormDir = config.getPropertyString(SystemConstant.SVF_FORM_DIR_KEY);
			if (StringUtil.isBlank(svfFormDir)) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"formファイル格納ディレクトリ文字が不正です");
			}

			// SVF PDF格納ディレクトリ指定
			outDir = config.getPropertyString(SystemConstant.SVF_PDF_DIR);
			if (StringUtil.isBlank(outDir)) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"PDFファイル格納ディレクトリが設定されていません");
			}
		} catch (LocalRuntimeException le) {
			throw le;
		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(SVFGenerator)で例外が発生しました。", e);
		}
	}

	/**
	 * SVF帳票オブジェクトに対し、値の設定を行うメソッド。
	 * 
	 * @param String
	 *            key セットするフィールド
	 * @param String
	 *            value セットする値
	 * @return None 返り値なし
	 */
	public void VrsOut(String key, String value) {

		// SVF関数返り値
		int ret = 0;
		try {
			if ((null != key) && (null != value)) {
				ret = svf.VrsOut(key, value);
				if (ret != 0) {
					throw new LocalRuntimeException(MessageConstant.ERROR008,
							"メソッド(VrsOut())から不正な戻り値(" + ret + ")が返されました");
				}
			} else if (null == key) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"引数で渡されたStringオブジェクト(key)がnullです。");
			} else if (null == value) {
				 throw new LocalRuntimeException(MessageConstant.ERROR008,
				 		"引数で渡されたStringオブジェクト(value)がnullです。");
			}

		} catch (LocalRuntimeException le) {
			throw le;
		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(setFieldValue)で例外が発生しました。", e);
		}
	}

	/**
	 * SVF帳票オブジェクトに対し、値の設定を行うメソッド。
	 * 
	 * @param String
	 *            key セットするフィールド
	 * @param String
	 *            value セットする値
	 * @return None 返り値なし
	 */
	public void VrsOut(String key, long value) {
		VrsOut(key, ConvertUtility.toString(value));
	}

	/**
	 * SVF帳票オブジェクトフィールドに値の設定を行うメソッド。
	 * 
	 * @param elements
	 *            元素集合
	 * @return None 返り値なし
	 */
	public void VrsOut(Map elements) {

		// SVF関数返り値
		int ret = 0;

		try {
			Iterator ite = elements.keySet().iterator();
			while (ite.hasNext()) {
				ret = svf.VrsOut(ite.next().toString(), (String) elements
						.get(ite.next().toString()));
				if (ret != 0) {
					throw new LocalRuntimeException(MessageConstant.ERROR008,
							"メソッド(VrsOut())から不正な戻り値(" + ret + ")が返されました");
				}
			}
		} catch (LocalRuntimeException le) {
			throw le;
		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(setFieldValue)で例外が発生しました。", e);
		}
	}

	/**
	 * SVF帳票オブジェクトフィールドに値の設定を行うメソッド。
	 * 
	 * @param elements
	 *            元素集合
	 * @return None 返り値なし
	 */
	public void VrsOutPagination(Map elements) {

		// SVF関数返り値
		int ret = 0;

		try {
			Iterator ite = elements.keySet().iterator();
			while (ite.hasNext()) {
				ret = svf.VrsOut(ite.next().toString(), (String) elements
						.get(ite.next().toString()));
				if (ret != 0) {
					throw new LocalRuntimeException(MessageConstant.ERROR008,
							"メソッド(VrsOut())から不正な戻り値(" + ret + ")が返されました");
				}
			}
		} catch (LocalRuntimeException le) {
			throw le;
		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(setFieldValue)で例外が発生しました。", e);
		}
	}

	/**
	 * SVF帳票オブジェクトに対し、テンプレートファイルの設定を行うメソッド。
	 * 
	 * @param String
	 *            value テンプレートファイル
	 * @param String
	 *            mode 出力形式(PDF)
	 * @return None 返り値なし
	 */
	public void VrSetForm(String svfFormName, int mode) {

		// SVF関数返り値
		int ret = 0;

		try {
			if (null != svfFormName) {
				if (mode == 0) {
					if (logger.isDebugEnabled()) {
						logger.debug(" シーケンシャルモードでPDF出力を行います。");
					}
				} else if (mode == 1) {
					if (logger.isDebugEnabled()) {
						logger.debug(" ランダムモードでPDF出力を行います。");
					}
				} else if (mode == 4) {
					if (logger.isDebugEnabled()) {
						logger.debug(" レポートモードでPDF出力を行います。");
					}
				} else if (mode == 5) {
					if (logger.isDebugEnabled()) {
						logger.debug(" レポートモード（ソート）でPDF出力を行います。");
					}
				} else {
					throw new LocalRuntimeException(MessageConstant.ERROR008,
							"引数で渡されたFORM出力モード(mode=" + mode + ")に該当するものはありません。");
				}

//				this.svfFormFileName = this.svfFormDir + svfFormName;
				this.svfFormFileName =  svfFormName;

				logger.debug("svfFormFileName=" + svfFormFileName);
				ret = svf.VrSetForm(this.svfFormDir + svfFormName,mode);
				if (ret != 0) {
					throw new LocalRuntimeException(MessageConstant.ERROR008,
							"メソッド(VrSetForm())から不正な戻り値(" + ret + ")が返されました。");
				}
			} else {

				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"引数で渡されたStringオブジェクト(value)がnullです。");
			}
		} catch (LocalRuntimeException le) {
			throw le;
		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(setPdfFormFile)で例外が発生しました。", e);
		}
	}

	/**
	 * 明細レコードにデータを出力しおえたことをSVFに指示します。 この関数はVrSetForm関数の出力モードが「４」または「５」の時に
	 * 有効です。出力モードが「０」または「１」のときは何もしないで正常（０） を返します。
	 * 
	 * @return None 返り値なし
	 */
	public void VrEndRecord() {

		/** デバッグ用文字列 * */
		String thisMethod = "setEndRecord()";
		/** SVF関数返り値 * */
		int ret = 0;

		try {
			ret = svf.VrEndRecord();
			if (ret != 0) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"メソッド(VrEndRecord())から不正な戻り値(" + ret + ")が返されました");
			}
		} catch (LocalRuntimeException le) {
			throw le;

		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008, "メソッド("
					+ thisMethod + ")で例外が発生しました。", e);
		}
	}

	/**
	 * SVF帳票オブジェクトに対し、ページの終了位置を設定するメソッド。 出力したデータの印刷を開始します。この関数はVrSetForm関数の
	 * 出力モードが「０」または「１」のとき有効です。 VrSetForm関数の出力モードが「４」または「５」の時は何もせず 正常（０）を返します。
	 * 
	 * @return None 返り値なし
	 */
	public void VrEndPage() {

		/** SVF関数返り値 * */
		int ret = 0;

		try {
			ret = svf.VrEndPage();
			if (ret != 0) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"メソッド(VrEndPage())から不正な戻り値(" + ret + ")が返されました");
			}

		} catch (LocalRuntimeException le) {
			throw le;

		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(setEndPage)で例外が発生しました。", e);
		}
	}

	/**
	 * 出力PDFファイルをSVFに設定するメソッド
	 * 
	 * @param String
	 *            value テンプレートファイル
	 * @return None 返り値なし
	 */
	public void VrSetSpoolFileName2(String fileDir, String uid, String fileName) {

		/** SVF関数返り値 * */
		int ret = 0;

		try {

			if (StringUtil.isEmpty(fileName)) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"setPDFFileNameで引数で渡されたfileNameがnullです。");
			} else {
				
				String temp = fileName + "_" + uid + "_" + getRandomString(8);

				// createPdfFile()メソッドにPDFファイル名をの戻り値として返してくる;
				this.fileName = outDir + temp + SystemConstant.PDFSUFFIX;

				logger.debug("VrSetSpoolFileName2=" + fileDir + this.fileName);
				File outputDir = new File(fileDir + outDir);
				// Dir
				logger.debug("fileDir=" + outputDir);
				logger.debug("outputDir.isDirectory()="
						+ outputDir.isDirectory());
				if (!outputDir.isDirectory()) {
					boolean flag = outputDir.mkdirs();
					logger.debug("flag=" + flag);
				}
				ret = svf.VrSetSpoolFileName2(fileDir + this.fileName);
				logger.debug("fileName=" + this.fileName);
				if (ret != 0) {
					throw new LocalRuntimeException(MessageConstant.ERROR008,
							"メソッド(VrSetSpoolFileName2())から不正な戻り値(" + ret
									+ ")が返されました");
				}
			}
		} catch (LocalRuntimeException le) {
			throw le;

		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(setPDFFileName)で例外が発生しました。", e);
		}
	}

	/**
	 * フォームの実行を行う。 設定完了のフォームを吐き出す。
	 */
	public void VrPrint() {

		if (logger.isDebugEnabled()) {
			logger.debug("commitReport始動");
		}
		// SVF関数返り値
		int ret = 0;
		try {
			// 帳票作成実行
			ret = svf.VrPrint();
			if (ret != 0) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"メソッド(VrPrint())から不正な戻り値(" + ret + ")が返されました");
			}
		} catch (LocalRuntimeException le) {
			throw le;
		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(commitReport)で例外が発生しました。", e);
		}
	}

	/**
	 * レポートライターモードで指定した帳票の印刷を実行する。 合わせてSVFの終了処理を行う。
	 */
	public void VrQuit() {

		if (logger.isDebugEnabled()) {
			logger.debug("generateReport Start");
		}
		/** SVF関数返り値 * */
		int ret = 0;
		try {
			// 終了処理
			ret = svf.VrQuit();
			if (ret < 0) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"メソッド(VrQuit())から不正な戻り値(" + ret + ")が返されました");
			}
		} catch (LocalRuntimeException le) {
			throw le;
		} catch (Exception e) {
			e.printStackTrace();
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(generateReport)で例外が発生しました。", e);
		} finally {
			svf.close();
		}
	}

	/**
	 * PDFのURLパスを生成する
	 * 
	 * @return PDFのURLパス
	 */
	public String getFileName() {
		return fileName;
	}

	public String getCurrentUser() {
		return currentUser;
	}

	public void setCurrentUser(String currentUser) {
		this.currentUser = currentUser;
	}

	/**
	 * 乱数文字列を生成する。 <BR>
	 * 乱数を利用して指定桁数の不規則な文字列を生成する。 文字列は英小文字と数字から構成する。 <BR>
	 * 桁数が乱数の精度を超えて大きい場合 文字列の終わりの方は 0 が並ぶことになる。 つまり桁数の指定は乱数の精度の範囲でのみ意味を持つ。
	 * 
	 * @param length
	 *            生成する文字列の桁数
	 * @return 不規則な文字列
	 */
	private String getRandomString(int length) {
		String charTable = new String("0123456789abcdefghijklmnopqrstuvwxyz");

		StringBuffer randStr = new StringBuffer(length);
		int multiVal = charTable.length();
		double randVal = Math.random();
		for (int cnt = 0; cnt < length; cnt++) {
			randVal *= multiVal;
			randStr.append(charTable.charAt(((int) randVal) % multiVal));
		}
		return randStr.toString();
	}

//	Add by sunjiayang for GEA2_SECOND　GUの作成 2013/11/25 Start
	/**
	 * ページ数を取得
	 * SVF帳票オブジェクトに対し、ページの出力を設定するメソッド。
	 * 出力モードが「０」に時、ページを出力しない。
	 * 出力モードが「１」に時、ページを出力します。
	 *
	 * @return pageNumber ページ数
	 */
	public void VrPage(String Page) {

		/** SVF関数返り値 * */
		int ret = 0;

		try {
			ret = svf.VrPage(Page);
			if (ret != 0) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"メソッド(VrPage())から不正な戻り値(" + ret + ")が返されました");
			}

		} catch (LocalRuntimeException le) {
			throw le;

		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(setEndPage)で例外が発生しました。", e);
		}
	}
//	Add by sunjiayang for GEA2_SECOND　GUの作成 2013/11/25 End
	
	/**
	 * ページ数を取得
	 * 
	 * @return pageNumber ページ数
	 */
//	public int getPage() {
//		/** SVF関数返り値 * */
//		int ret = 0;
//		int pageNumber;
//		StringBuffer buffer = new StringBuffer();
//		try {
//			// ページ数を取得
//			ret = svf.VrGetAttribute("", "TotalPageCount", buffer);
//			if (ret < 0) {
//				throw new LocalRuntimeException(MessageConstant.ERROR008,
//						"メソッド(getPage())から不正な戻り値(" + ret + ")が返されました");
//			}
//		} catch (LocalRuntimeException le) {
//			throw le;
//
//		} catch (Exception e) {
//			throw new LocalRuntimeException(MessageConstant.ERROR008,
//					"メソッド(setEndPage)で例外が発生しました。", e);
//		}
//		pageNumber = Integer.parseInt(buffer.toString()) + 1;
//		return pageNumber;
//	}

	/**
	 * 出力フィールドを太字にします。 <BR>
	 * 太字で出力したい時にこのメソッドを呼び出します。
	 */
	public final void setBoldField(String argFieldName) {
		setBold(argFieldName, true);
	}

	/**
	 * 太字にした出力フィールドを元に戻します。
	 */
	public final void resetBoldField(String argFieldName) {
		setBold(argFieldName, false);
	}

	/**
	 * 出力フィールドの太字属性を設定します。
	 */
	private void setBold(String argFieldName, boolean isBold) {
		/** SVF関数返り値 * */
		int ret = 0;
		try {
			// 終了処理
			ret = svf.VrAttribute(argFieldName,
					("Bold=" + (isBold ? "1" : "0")));
			if (ret < 0) {
				throw new LocalRuntimeException(MessageConstant.ERROR008,
						"メソッド(setBold())から不正な戻り値(" + ret + ")が返されました");
			}
		} catch (LocalRuntimeException le) {
			throw le;

		} catch (Exception e) {
			throw new LocalRuntimeException(MessageConstant.ERROR008,
					"メソッド(setBold)で例外が発生しました。", e);
		}
	}
	

	/**
	 * ＰＤＦ出力の終了処理を行います。
	 */
	public void close() {
		VrQuit();
		clear();
	}

	/**
	 * クラスの初期化を行います。
	 */
	private void clear() {
		svf = null;
		resetPage();
		resetLine();
		resetLinePerPage();
	}

	/**
	 * ページ番号を初期化します。
	 */
	private void resetPage() {
		_page = 0;
		resetLine();
	}

	/**
	 * 現在のページ番号を取得します。
	 */
	public int getPage() {
		return _page;
	}

	/**
	 * 明細行番号を設定します。
	 */
	private void setLine(int argLine) {
		_line = argLine;
	}

	/**
	 * 明細行番号を取得します。
	 */
	private int getLine() {
		return _line;
	}

	/**
	 * ページ当りの明細数を取得します。
	 */
	private int getLinePerPage() {
		return _linePerPage;
	}

	/**
	 * 明細行番号を初期化します。
	 */
	private void resetLine() {
		setLine(0);
	}

	/**
	 * ページ当りの明細数を初期化します。 <BR>
	 * 明細数を上限なしで初期化します。 <BR>
	 * 実際には非常に大きな値を設定します。 万一その値を超えるようなことがあれば改ページが行われます。
	 */
	private void resetLinePerPage() {
		setLinePerPage(LINE_INFINITY);
	}

	/**
	 * ページ当りの明細数を設定します。
	 */
	public void setLinePerPage(int argLine) {
		_linePerPage = argLine;
	}

	/**
	 * 出力明細数がページ当りの明細数以上になったかどうかを判定します。
	 */
	public boolean isLineOverflow() {
		return (getLine() >= getLinePerPage());
	}

	/**
	 * 明細行番号をインクリメントします。
	 */
	public void inclementLine() {
		_line++;
	}

	/**
	 * 改ページ処理を行います。
	 */
	public void nextPage(int mode) {
		VrPrint();
		VrSetForm(this.svfFormFileName, mode);
		newPage();
	}

	/**
	 * 改ページ処理を行います。
	 */
	private void newPage() {
		inclementPage();
	}

	/**
	 * ページ番号をインクリメントします。
	 */
	private void inclementPage() {
		_page++;
		resetLine();
	}

    /**
     *  ページの終了を設定します。
     *  <BR>このメソッドを呼び出すと
     *      次の明細出力前にヘッダ出力が行われます。
     */
    public void  restartPage( )
    {
        if ( getPage() > 0 )
        {
            resetPage( );
        }
    }
}
