/*
 * This software is distributed under following license based on modified BSD
 * style license.
 * ----------------------------------------------------------------------
 * 
 * Copyright 2003 The T-Struts Project. All rights reserved.
 * 
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 * 
 * 1. Redistributions of source code must retain the above copyright notice,
 *    this list of conditions and the following disclaimer. 
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 * 
 * THIS SOFTWARE IS PROVIDED BY THE T-STRUTS PROJECT ``AS IS'' AND ANY EXPRESS
 * OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES
 * OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED. IN
 * NO EVENT SHALL THE T-STRUTS PROJECT OR CONTRIBUTORS BE LIABLE FOR ANY
 * DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF
 * THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 * 
 * The views and conclusions contained in the software and documentation are
 * those of the authors and should not be interpreted as representing official
 * policies, either expressed or implied, of the T-Struts Project.
 */
package jp.co.gesc.base.web.action.token;

import java.util.Vector;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServletRequest;

import org.apache.struts.taglib.html.Constants;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 二重送信防止機能使用時に、キャッシュからのリクエストかを判定するクラス。<p>
 * 
 */

public class TokenControl{

	/**
	 * TransactionControl実装クラスで使用できるorg.apache.commons.logging.Logの実装です。
	 */
	protected static final Log log = LogFactory.getLog(TokenControl.class);

	/** 二重送信防止用のキー */
	private String tokenId = null;
	
	/** サーブレットパス */
	private String servletPath=null; 
	
	/** TokenId格納領域 */	
	private Vector tokenList = null;
	
	/** セッションで保存している二重送信防止用のキーの個数 */
	private final int tokenedMax = 10; 
	
    public TokenControl(){
    }
    
	/**
	 * 二重送信防止機能使用時に、キャッシュからのリクエストかを判定するメソッド。<p>
	 * Sessionに格納されているtokenId+ServletURLと、Hidden項目TokenTokenで送信されるキーが同じであるか判定する。<br>
	 * Sessionに格納されているTokenTokenとHidden項目で送信されるキーが同じ場合、キャッシュと判断しFalseを返す。<br>
	 * Hidden項目のTransactionTokenがリクエストに入っていない場合（アドレスバーからの直接入力など）も、Falseを返す。<br>
	 * @param request HTTPリクエスト
	 * @exception IOException
	 * @exception ServletException
	 */    
	public boolean checkTokenId(HttpServletRequest request) {
		
		//リクエストから上がってきたtokenIdを取得する
		tokenId =(String) request.getParameter(Constants.TOKEN_KEY);		

		if(tokenId==null){
			return false;
		}
		
		//ServletPathを取得する
		String servletPath =(String) request.getServletPath();		
			
		//ServletPathとtokenIdからKeyを生成する
		String key = servletPath + tokenId;
		
		HttpSession session =  request.getSession();
		synchronized (session){
			
			//セッションからtokenId情報取得
			tokenList = (Vector)session.getAttribute("TokenList");

			if(tokenList != null){
				int existKey = tokenList.indexOf(key);				
				if(existKey != -1){					
					return false;
				}
			}
		}
		return true;
	}	

	public void saveTokenId(HttpServletRequest request) {

		//ServletPathを取得する
		servletPath =(String) request.getServletPath();
				
		//リクエストから上がってきたtransactionIdを取得する
		String reqTokenId =(String) request.getParameter(Constants.TOKEN_KEY);
		
		//ServletPathとtransactionIdからKeyを生成する
		String key = servletPath + reqTokenId;
		
		HttpSession session =  request.getSession();
		
		synchronized (session){
			
			//セッションからToken情報取得
			tokenList = (Vector)session.getAttribute("TokenList");

			if(tokenList != null){
				//キューを使用
				if( tokenList.size() < tokenedMax ) {
					tokenList.add( key );
				} else {
					tokenList.remove( tokenList.firstElement() );
					tokenList.add( key );
				}
			}else{
				tokenList = new Vector(tokenedMax);
				tokenList.add(key);
			}

			session.setAttribute("TokenList",tokenList);
		}								
	}

	/**
	 * 二重送信防止機能使用時に、二重送信を利用しないためにメソッドを作成。<p>
	 * Sessionに格納されているtokenId+ServletURLと、Hidden項目でリスト項目から対応の項目を削除<br>
	 * このメソッドには二重送信を利用しない前に呼び出す。<br>
	 * @param request HTTPリクエスト
	 * @exception IOException
	 * @exception ServletException
	 */    
	public void deleteTokenId(HttpServletRequest request) {

		//ServletPathを取得する
		servletPath =(String) request.getServletPath();
		
		//リクエストから上がってきたtransactionIdを取得する
		String reqTokenId =(String) request.getParameter(Constants.TOKEN_KEY);
		
		//ServletPathとtransactionIdからKeyを生成する
		String key = servletPath + reqTokenId;
		
		HttpSession session =  request.getSession();
		
		synchronized (session){
			
			//セッションからToken情報取得
			tokenList = (Vector)session.getAttribute("TokenList");
			
			if(tokenList != null){
				int existKey = tokenList.indexOf(key);
				
				if(existKey != -1){
					tokenList.remove(existKey);
				}
			}
			
		}								
	}

}