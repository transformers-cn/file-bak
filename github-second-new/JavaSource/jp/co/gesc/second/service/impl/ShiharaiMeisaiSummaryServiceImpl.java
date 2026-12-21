package jp.co.gesc.second.service.impl;

import java.util.ArrayList;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.service.CodeMeishoHenkanService;
import jp.co.gesc.second.service.ShiharaiMeisaiSummaryService;
import jp.co.gesc.second.valueobject.A010VO;
import jp.co.gesc.second.valueobject.MeisaiSummaryVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 
 * File Name: ShiharaiMeisaiSummaryServiceImpl.java (集計情報分類、加算)
 *　　　　 
* Created: 2008/08/01
* Original Author: Will(DHC)
*
* Classification: GE Confidential
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:
* Last Modify $Modtime:
* $Workfile:
* $Revision:
* $Author:
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2008/08/01		Will(DHC)    　新規作成
*　2.0		 2010/4/8		JiangYun	　 課税額、手形、支払券を外し、債権外名称を取得する方法変更
**/
public class ShiharaiMeisaiSummaryServiceImpl implements
		ShiharaiMeisaiSummaryService {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(this.getClass());

	private CodeMeishoHenkanService codeMeishoHenkanService;

	/**
	 * 明細の情報をサマリ情報に追加します。
	 * 
	 * @param ioSumList
	 *            (I/O) サマリ情報 (ArrayList[])
	 * @param a010VO
	 *            (IN) 支払予定明細情報
	 */
	public void summaryMeisai(ArrayList ioSumList, A010VO a010VO) {
		// 集計するグループのサマリデータを取得する
		MeisaiSummaryVO summary = getSummaryData(ioSumList, a010VO);
		if (summary == null) {
			try {
				// グループ内で初のデータ(既存のグループが無い)なら作成する
				summary = new MeisaiSummaryVO();
				setSummaryKey(summary, a010VO);
				ioSumList.add(summary);
			} catch (Exception excp) {
				logger.debug("Get summary name failed (key="
						+ summary.getSummaryKey() + "): " + excp.toString());
			}

		}

		// 集計情報に、明細の情報を加える
		summaryAll(summary, a010VO);
	}

	/**
	 * この情報の集計キーを設定します。 併せて集計情報名も設定されます。
	 * 
	 * @param summary サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private void setSummaryKey(MeisaiSummaryVO summary, A010VO inMeisai) {
		summary.setSummaryKey(extractSummaryKey(inMeisai));
		
		// EDIT BY JiangYun 債権外名称はDBから直接に取得するため、下記方法を外す 20100408 START  
		summary.setSummaryName(extractSummaryKey(inMeisai));	
		// EDIT BY JiangYun 債権外名称はDBから直接に取得するため、下記方法を外す 20100408 END
	}

	/**
	 * 支払明細から集計キーを生成します。 <BR>
	 * 支払予定実績明細(A010VO) から集計キーを取得します。 現在は債権外コード毎に集計するため
	 * 債権外コードを集計キーとして取得します。
	 * 
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  
	private String extractSummaryKey(A010VO inMeisai) {
		return StringUtil.nullToNegative(inMeisai.getAnkSainm());
	// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END  
	}

	/**
	 * 支払明細から集計名称を生成します。 <BR>
	 * 支払予定実績明細(A010VO) から集計名称を取得します。
	 * 
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	// EDIT BY JiangYun 債権外名称はDBから直接に取得するため、下記方法を外す 20100408 START 

	// EDIT BY JiangYun 債権外名称はDBから直接に取得するため、下記方法を外す 20100408 END
	/**
	 * 集計情報分類  (集計キー=債権外コード)
	 * 
	 * @param inSumList  サマリ情報
	 * @param a010VO  支払予定実績明細情報(集計元の情報)
	 * @return  bull
	 */
	private MeisaiSummaryVO getSummaryData(ArrayList inSumList, A010VO a010VO) {
		for (int idx = 0; idx < inSumList.size(); idx++) {
			MeisaiSummaryVO sumData = (MeisaiSummaryVO) inSumList.get(idx);
			if (isSummaryTarget(sumData, a010VO))
				return sumData;
		}
		return null;
	}

	/**
	 * この情報に集計すべき明細かどうかを判定します。 <BR>
	 * この MeisaiSummaryVO に集計して良い明細情報かどうかを 判定します。 <BR>
	 * 判定は集計キーにより行います。 つまり、支払予定実績明細(A010VO) から取得した集計キーが
	 * このインスタンスの集計キーと一致するかどうかを判定します。 一致すれば支払明細はこのインスタンスに集計すべき情報と判断され true
	 * が返されます。 一致しなければこのインスタンスに集計してはならない情報と判断され false が返されます。
	 * 
	 * @param sumData サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 * @return true：集計対象／false：対象外
	 */
	private boolean isSummaryTarget(MeisaiSummaryVO sumData, A010VO a010VO) {
		return (sumData.getSummaryKey() == extractSummaryKey(a010VO));
	}

	/**
	 * 全ての情報を集計します。 <BR>
	 * このメソッドは個別の集計メソッド(sum～) と次の点が異なります。
	 * <UL>
	 * <LI>集計キーを判定します。 集計キーが異なる場合 つまり集計対象外の場合は集計を行いません。 個別の集計メソッドではこの判定を行いません。
	 * 
	 * @param summary   サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 * @return true ：集計を行いました／ false：集計対象外の情報につき集計を行いませんでした
	 */
	private boolean summaryAll(MeisaiSummaryVO summary, A010VO inMeisai) {
		if (isSummaryTarget(summary, inMeisai)) {
			sumGoukeiKingaku(summary, inMeisai);
			sumUchiwake(summary, inMeisai);
			sumShouhiZei(summary, inMeisai);
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 合計金額を集計します。
	 * 
	 * @param summary   サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private void sumGoukeiKingaku(MeisaiSummaryVO summary, A010VO inMeisai) {
		if (needSumGoukeiKingaku(inMeisai))
			addGoukeiKingaku(summary, inMeisai);
	}

	/**
	 * 合計金額を集計して良いかどうかを判定します。
	 * 
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private boolean needSumGoukeiKingaku(A010VO inMeisai) {
		return true; // 無条件に集計する
	}

	/**
	 * 合計金額を無条件に加算します。
	 * 
	 * @param summary   サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private void addGoukeiKingaku(MeisaiSummaryVO summary, A010VO inMeisai) {
		summary.setGoukeiKingaku(summary.getGoukeiKingaku()
				+ NumberUtil.toLong(inMeisai.getNumHShihagak().replaceAll(",", "")));
	}

	/**
	 * 内訳を集計します。
	 * 
	 * @param summary   サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private void sumUchiwake(MeisaiSummaryVO summary, A010VO inMeisai) {
		if (needSumUchiwake(inMeisai))
			addUchiwake(summary, inMeisai);
	}

	/**
	 * 内訳を集計して良いかどうかを判定します。
	 * 
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private boolean needSumUchiwake(A010VO inMeisai) {
		return true; // 無条件に集計する
	}

	/**
	 * 内訳を無条件に加算します。
	 * 
	 * @param summary   サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private void addUchiwake(MeisaiSummaryVO summary, A010VO inMeisai) {
		// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  
			summary.setUchiwake(summary.getUchiwake()
					+ NumberUtil.toLong(inMeisai.getNumStrFutan().replaceAll(",", "")));

		
		// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END  
	}

	/**
	 * 消費税額を集計します。
	 * 
	 * @param summary   サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private void sumShouhiZei(MeisaiSummaryVO summary, A010VO inMeisai) {
		if (needSumShouhiZei(inMeisai))
			addShouhiZei(summary, inMeisai);
	}

	/**
	 * 消費税額を集計して良いかどうかを判定します。
	 * 
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private boolean needSumShouhiZei(A010VO inMeisai) {
		return true;
		// EDIT BY JiangYun 課税非課税区分はDBにてないので、外す 20100408 START  
		
		// EDIT BY JiangYun 課税非課税区分はDBにてないので、外す 20100408 END 
	}

	/**
	 * 消費税額を無条件に加算します。
	 * 
	 * @param summary   サマリ情報
	 * @param inMeisai
	 *            (IN) 支払予定実績明細情報(集計元の情報)
	 */
	private void addShouhiZei(MeisaiSummaryVO summary, A010VO inMeisai) {
		// EDIT BY JiangYun 課税額はDBにてないので、外す 20100408 START 
		summary.setShouhiZei(summary.getShouhiZei());
		// EDIT BY JiangYun 課税額はDBにてないので、外す 20100408 START  
		summary.setShouhiZeiKasan(true);
	}

	/**
	 * 内訳として出力すべき集計かどうかを判定します。 <BR>
	 * 次の条件をすべて満たす場合に出力対象となります。
	 * <UL>
	 * <LI>集計キー(債権外コード)が設定されていて "00" 以外
	 * <LI>内訳の金額が０でない
	 * <LI>消費税の合計が０でない
	 * </UL>
	 * 
	 * @param summary   サマリ情報
	 * @return true：出力対象／false：対象外
	 */
	public boolean isPrintSummary(MeisaiSummaryVO summary) {
		// EDIT BY JiangYun SummaryKeyのデータタイプはint→String へ変更　 20100408 START  
		return (((summary.getSummaryKey() != "0") && (summary.getSummaryKey() != "-1")) && ((summary
				.getUchiwake() != 0) || (summary.getShouhiZei() != 0)));
		// EDIT BY JiangYun SummaryKeyのデータタイプはint→String へ変更　 20100408 END  
	}

	/**
	 * @return the codeMeishoHenkanService
	 */
	public CodeMeishoHenkanService getCodeMeishoHenkanService() {
		return codeMeishoHenkanService;
	}

	/**
	 * @param codeMeishoHenkanService
	 *            the codeMeishoHenkanService to set
	 */
	public void setCodeMeishoHenkanService(
			CodeMeishoHenkanService codeMeishoHenkanService) {
		this.codeMeishoHenkanService = codeMeishoHenkanService;
	}

}