package jp.co.gesc.base.web.form;

import java.util.List;

import jp.co.gesc.base.util.CsvExecutorFactory;

import org.apache.struts.upload.FormFile;


public class BaseUploadActionForm extends BaseActionForm {

	protected FormFile csvFile;
	protected List csvList;

	public FormFile getCsvFile() {
		return csvFile;
	}

	public void setCsvFile(FormFile csvFile) {
		this.csvFile = csvFile;
	}

	public List getCsvList() {
		if (csvList == null) {
			csvList = CsvExecutorFactory.createCsvReader(0).execute(csvFile);
		}
		return csvList;
	}
}
