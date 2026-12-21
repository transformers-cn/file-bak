package jp.co.gesc.base.jqgrid;

import java.util.List;

//import org.apache.poi.hssf.record.formula.functions.T;
import org.apache.poi.ss.formula.functions.T;

public class JqGridData<T> {

	/** Total number of pages */
	private int total;

	/** The current page number */
	private int page;

	/** Total number of records */
	private int records;

	/** The actual data */
	private List<T> rows;

	public JqGridData(int total, int page, int records, List<T> rows) {
		this.total = total;
		this.page = page;
		this.records = records;
		this.rows = rows;
	}

	public int getTotal() {
		return total;
	}

	public int getPage() {
		return page;
	}

	public int getRecords() {
		return records;
	}

	public List<T> getRows() {
		return rows;
	}
}
