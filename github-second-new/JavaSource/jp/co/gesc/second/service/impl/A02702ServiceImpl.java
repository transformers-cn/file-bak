//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.HtmlUtility;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtility;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.second.dao.A02702Dao;
import jp.co.gesc.second.service.A02702Service;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 
 * File Name: A027ServiceImpl.java (ＷＥＢ申込(企業情報入力)サービス実装)
 * 
 * Created: 2008/7/16 Original Author: TengXiaoJun(DHC)
 * 
 * Classification: GE Confidential
 * 
 * ----------------------------------------------------------- [VSS HISTORY]
 * Last Check In $Date: 2009/11/03 22:40:48 $ Last Modify $Modtime: $ $Workfile: $
 * $Revision: 1.3 $ $Author: dhconadmin $
 * ----------------------------------------------------------- Version When Who
 * Why ----------------------------------------------------------- 1.0 2008/7/16
 * TengXiaoJun 新規作成 2.0 2010/04/08 HUDONG ITO対応（WEB申込－企業情報入力） 3.0 2010/04/27
 * HUDONG ITO対応（WEB申込－物件情報入力） 4.0 2010/05/25 HUDONG ITO対応（WEB申込－20100525変更） 5.0
 * 2010/06/15 HUDONG ITO対応（WEBサービス－実装UNT002） 6.0 2011/06/14 HUDONG
 * SBK[0008200008](SECONDWeb申込み電話番号バリデーションチェック追加対応) 7.0 2012/04/18 HUDONG
 * 「漢字・カナ」住所入力の対応 8.0 2012/07/12 HUDONG WEB申込-名称入力のチェック強化対応 9.0 2012/06/22
 * HUDONG TDB引用（WEBサービス－実装）
 */
public class A02702ServiceImpl extends BaseBusinessServiceImpl implements
		A02702Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	private String className = getClass().getName();

	/** 商品名表示切り替えScript用. 名称リスト */
	private String menuItem = "";

	/** 商品名表示切り替えScript用. 値リスト */
	private String menuValue = "";

	/** 商品名表示切り替えScript用. 数リスト */
	private String menuCount = "";

	// MOD BY HUDONG 20100408 FOR ITO START
	private A02702Dao a02702dao;

	// MOD BY HUDONG 20100408 FOR ITO END

	/**
	 * @return a02702dao
	 */
	public A02702Dao geta02702dao() {
		return a02702dao;
	}

	/**
	 * @param a02702dao
	 *            設定する a020702dao
	 */
	public void seta02702dao(A02702Dao a02702dao) {
		this.a02702dao = a02702dao;
	}

	// MOD BY HUDONG 20100408 FOR ITO START
	/**
	 * <p>
	 * 郵便番号によって住所を探します
	 * </p>
	 * 
	 * @param a027vo01
	 * @return A027VO01
	 */
	public List getAddrList(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getAddrList");
		A027VO02 addrBean = new A027VO02();

		// 郵便番号は検索条件に格納する。
		addrBean.setAnkZip(a027vo01.getZipNo1() + a027vo01.getZipNo2());
		// 都道府県は検索条件に格納する。
		addrBean.setAnktokencd(a027vo01.getKnjtkk1());
		// 市区町村は検索条件に格納する。
		addrBean.setAnkjis(a027vo01.getKnjskk1());

		// 番地、マンション・ビル名は検索条件に格納する。
		addrBean.setKnjMckanji(a027vo01.getKeiJuSho_N3());

		// 住所情報を検索しだす。
		List addrList = a02702dao.getAddrList(addrBean);
		if (addrList != null && addrList.size() > 0) {
			//町域漢字地名の文字化け対処
			Iterator it = addrList.iterator();
			while (it.hasNext()) {
				A027VO02 obj = (A027VO02)it.next();
				obj.setZipNo1(obj.getAnkZip().substring(0, 3));
				obj.setZipNo2(obj.getAnkZip().substring(3));
				obj.setKnjMckanji(StringUtility.formatKnjMckanji(obj.getKnjMckanji()));								
			}
		}

		logger.debug("going out " + className + ".getAddrList");
		return addrList;
	}

	// MOD BY HUDONG 20100408 FOR ITO END

	/**
	 * 処理を初期化します
	 * 
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 init(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".init");

		if (a027vo01.getKnjtkk() == null) {
			a027vo01.setKnjtkk(a02702dao.getKnjSkkanjiList01());
		}

		if (a027vo01.getKnjskk() == null) {
			a027vo01.setKnjskk(a02702dao.getKnjSkkanjiList02());
		}

		// 市区町村表示切り替えScript用の各種リストを作成する.
		this.createMenu(a027vo01);
		// 市区町村選択optionの初期表示を返す.
		this.getFormatHinNemOption(a027vo01);

		logger.debug("going out " + className + ".init");

		return a027vo01;
	}

	/**
	 * 商品名表示切り替えScript用の各種リストを作成する.
	 */
	private void createMenu(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".createMenu");

		String elementID = "";
		String buf1 = "";
		String buf2 = "";
		int count = 0;
		List knjskk = a027vo01.getKnjskk();
		if (knjskk != null) {
			elementID = ((CTSVO) knjskk.get(0)).getElementID();

			menuItem += "[\"\"],";
			menuValue += "[\"\"],";
			menuCount += "1,";

			count = 0;
			buf1 = "[";
			buf2 = "[";

			for (int index = 0; index < knjskk.size(); index++) {
				CTSVO table = (CTSVO) knjskk.get(index);

				if (!elementID.equals(table.getElementID())) {
					menuItem += buf1 + "],";
					menuValue += buf2 + "],";
					menuCount += String.valueOf(count) + ", ";

					elementID = table.getElementID();
					count = 0;
					buf1 = "[";
					buf2 = "[";
				}
				if (buf1.length() == 1) {
					buf1 += "\"\"";
					buf2 += "\"\"";
					count++;
				}

				if (buf1.length() > 1) {
					buf1 += ",";
					buf2 += ",";
				}
				buf1 += "\"" + HtmlUtility.encode(table.getElementName())
						+ "\"";
				buf2 += "\"" + table.getElementCode() + "\"";
				count++;

			}

			menuItem += buf1 + "]";
			menuValue += buf2 + "]";
			menuCount += String.valueOf(count);
		}

		// to a027vo01
		a027vo01.setMenuItem(menuItem);
		a027vo01.setMenuValue(menuValue);
		a027vo01.setMenuCount(menuCount);

		logger.debug("going out " + className + ".createMenu");
	}

	public void getFormatHinNemOption(A027VO01 a027vo01) {
		logger.debug("going into " + className + ".getFormatHinNemOption");

		String ret = ""; // 戻り値
		String kbn = ""; // 都道府県
		String value = ""; // 市区町村
		List knjskk = a027vo01.getKnjskk();

		kbn = a027vo01.getKnjtkk1();
		value = a027vo01.getKnjskk1();

		if (knjskk != null) {
			for (int index = 0; index < knjskk.size(); index++) {
				CTSVO table = (CTSVO) knjskk.get(index);
				
				if (kbn.equals(table.getElementID())) {
					if("".equals(ret)){
						ret += "<option value=\"" + "\" style=\"color:#000000;\"" + ">" + " ";
					}
					
					ret += "<option value=\"" + table.getElementCode()
							+ "\" style=\"color:#000000;\"";

					if (value != null && !"".equals(value)
							&& value.equals(table.getElementCode())) {
						ret += " selected";
					}
					ret += ">";
					ret += HtmlUtility.encode(table.getElementName()) + " ";
				}
			}
		}

		a027vo01.setKnjskkOption(ret);

		logger.debug("going out " + className + ".getFormatHinNemOption");
	}

	/**
	 * セットメセッジ
	 */
	public void setMessage(String err) {

		addBusinessMessage(err);

	}

	// ADD BY ShanYi FOR AMLプロセス 20161223 start
	@Override
	public List getAddressByShikucdAndZipno(A027VO02 a027vo02) {
		return a02702dao.getAddressByShikucdAndZipno(a027vo02);
	}
	// ADD BY ShanYi FOR AMLプロセス 20161223 end
}