package jp.co.gesc.base.web.form;

import java.util.ArrayList;
import java.util.Iterator;

import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.StringUtil;

import org.springframework.beans.support.PagedListHolder;

/**
 * Searchパターンの基底クラス。
 * 全てのアプリケーションに共通に行われる機能を提供する。
 */
public class BaseSearchActionForm extends BaseActionForm {

	/** 一覧オブジェクト **/
	private PagedListHolder pageList;
	/** ソート項目 **/
	private String orderBy;
	/**検索結果レコード件数  **/
	private String itemsCount;
	/**  検索ページ  **/
	private String pageCountNum;
	/**  検索ページ(MIN) **/
	private String minPageNum;
	/**  検索ページ(MAX) **/
	private String maxPageNum;
	/**  ページ(MAX) **/
	private String maxPageCount;
	

    /**
     * 一覧データを含むオブジェクトのセットメソッド
     * ページごと最大表示件数も一緒に設定
     *
     * @param pageList 
     */
	public void setPageList(PagedListHolder pageList) {
		this.pageList = pageList;
		if (pageList != null) {
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			
			//結果件数を設定する。
			itemsCount = pageList.getSource().size() + "";

		} else {
			this.itemsCount = "0";
		}
	}

	/**
	 * ページごと最大表示件数の設定
	 */
	public void setPageSize(String group) {
		if (pageList != null) {
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			//プロパティファイルから一つページに表示最大行数の読み出し
			int pageSize = 0;
			if ("ALL".equals(group)) {
				pageSize = pageList.getSource().size();

				// 表示最大行数の読み出しの場合、追加したNULLオブジェクトを削除する
				Iterator it = pageList.getSource().iterator();
				ArrayList arrObjs = new ArrayList();
				while (it.hasNext()) {
					Object objItem = it.next();
					if (objItem == null) {
						arrObjs.add(objItem);
					}
				}
				pageList.getSource().removeAll(arrObjs);
			} else {
				String strPageSize = env.getPropertyString(group
						+ "_PAGE_MAX_ROW");
				if ((StringUtil.isBlank(strPageSize))
						|| (!NumberUtil.isDigits(strPageSize))) {
					pageSize = env.getPropertyInt("DEFAULT_PAGE_MAX_ROW");
				} else {
					pageSize = NumberUtil.toInt(strPageSize);
					if (pageSize <= 0) {
						pageSize = env.getPropertyInt("DEFAULT_PAGE_MAX_ROW");
					}
				}

				int intRecordSize = pageList.getSource().size();
				int intPageSize = pageSize;
				int intLeftNum = intRecordSize % intPageSize;

				// ページ件数不足の場合、nullを追加する。
				if (intLeftNum != 0) {
					for (int i = intLeftNum; i < intPageSize; i++) {
						pageList.getSource().add(null);
					}
				}

			}
			pageList.setPageSize(pageSize);
		}
	}

	/**
	 * 前、次、先頭、最後ボタンの処理
	 */
	public void setPageFunction() {
		if (pageList != null) {
			//次ページへ遷移
			if ("NEX".equals(mode)) {
				pageList.setPage(Integer.parseInt(this.pageCountNum));
				this.pageCountNum = String.valueOf(Integer.parseInt(this.pageCountNum) + 1);
				if ((Integer.parseInt(this.maxPageNum)) <= Integer.parseInt(this.maxPageCount)) {
					this.minPageNum = String.valueOf(Integer.parseInt(this.minPageNum) + 1);
					this.maxPageNum = String.valueOf(Integer.parseInt(this.maxPageNum) + 1);
				}
				//pageList.nextPage();
				
			//前ページへ遷移
			} else if ("PRE".equals(mode)){
				pageList.setPage(Integer.parseInt(this.pageCountNum)-2);
				this.pageCountNum = String.valueOf(Integer.parseInt(this.pageCountNum) - 1);
				if (Integer.parseInt(this.minPageNum) > 1) {
					this.maxPageNum = String.valueOf(Integer.parseInt(this.maxPageNum) - 1);	
					this.minPageNum = String.valueOf(Integer.parseInt(this.minPageNum) - 1);
				}
				//pageList.previousPage();
			//先頭ページへ遷移
			} else if ("STA".equals(mode)) {
				while (!pageList.isFirstPage()) {
					pageList.previousPage();
				}
			//最後ページへ遷移
			} else if ("END".equals(mode)){
				while (!pageList.isLastPage()) {
					pageList.nextPage();
				}
			} else if("NUM".equals(mode)) {
				pageList.setPage(Integer.valueOf(this.pageCountNum) -1);
			}
		}
	}

	/**
     * カレントのページ数を返す
     */
	public String getPage() {
		String ret = "0";
		if (pageList != null) {
			int page = pageList.getPage()+1;
			ret = page + "";
		}
		return ret;
	}

	/**
     * レコード件数の合計を返す
     */
	public String getItemsCount() {
		return this.itemsCount;
	}

	/**
     * 総ページ数を返す
     */
	public String getPagesCount() {
		String ret = "0";
		if (pageList != null) {
			ret = pageList.getPageCount() + "";
		}
		return ret;
	}
	
	/**
     * 一覧対象を返す
     */
	public PagedListHolder getPageList() {
		return pageList;
	}
	public String getOrderBy() {
		return orderBy;
	}
	public void setOrderBy(String orderBy) {
		this.orderBy = orderBy;
	}
	public String getPageCountNum() {
		return pageCountNum;
	}

	public void setPageCountNum(String pageCountNum) {
		this.pageCountNum = pageCountNum;
	}

	public String getMaxPageNum() {
		return maxPageNum;
	}

	public void setMaxPageNum(String maxPageNum) {
		this.maxPageNum = maxPageNum;
	}

	public String getMinPageNum() {
		return minPageNum;
	}

	public void setMinPageNum(String minPageNum) {
		this.minPageNum = minPageNum;
	}
	public String getMaxPageCount() {
		return maxPageCount;
	}

	public void setMaxPageCount(String maxPageCount) {
		this.maxPageCount = maxPageCount;
	}

}
