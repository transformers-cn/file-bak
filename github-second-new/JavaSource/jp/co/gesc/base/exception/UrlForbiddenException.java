package jp.co.gesc.base.exception;

import javax.servlet.ServletException;

public class UrlForbiddenException extends ServletException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String errorMessage = "";
	
	public UrlForbiddenException(String errorMessage){
		this.errorMessage = errorMessage;
	}
	
	public String toString(){
		return errorMessage;
	}
	
	public String getMessage(){
		return errorMessage;
	}
}
