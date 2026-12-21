package jp.co.gesc.second.valueobject;

public class ErrorLogVo {
	
	/** ログ履歴No*/
	private String lognum;
	
	/** 申込、審査結果のシーケンスNo*/
	private String numseq;
	
	/** 調査依頼管理No.*/
	private String iraino;
	
	/** 処理名*/
	private String syorinm;
	
	/** エラー表題*/
	private String errortitle;
	
	/** エラー内容*/
	private String errormsg;
	
	/** エラー発生日付*/
	private String errordt;

	public String getErrordt() {
		return errordt;
	}

	public void setErrordt(String errordt) {
		this.errordt = errordt;
	}

	public String getErrormsg() {
		return errormsg;
	}

	public void setErrormsg(String errormsg) {
		this.errormsg = errormsg;
	}

	public String getErrortitle() {
		return errortitle;
	}

	public void setErrortitle(String errortitle) {
		this.errortitle = errortitle;
	}

	public String getIraino() {
		return iraino;
	}

	public void setIraino(String iraino) {
		this.iraino = iraino;
	}

	public String getLognum() {
		return lognum;
	}

	public void setLognum(String lognum) {
		this.lognum = lognum;
	}

	public String getNumseq() {
		return numseq;
	}

	public void setNumseq(String numseq) {
		this.numseq = numseq;
	}

	public String getSyorinm() {
		return syorinm;
	}

	public void setSyorinm(String syorinm) {
		this.syorinm = syorinm;
	}
}
