package jp.co.smfl.second.service;

import java.io.IOException;
import java.util.function.Supplier;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 現行ソース：　APIAction.java
 * 新ソース：　APIService.java
 */
public interface APIService {
	
	public Object handle(HttpServletRequest request, HttpServletResponse response, Supplier<Object> action) throws IOException;

	public void writeJsonString(HttpServletResponse response, Object object) throws IOException;
	
	// TODO　他のメソッドは対応APIの開発者を実装します。
}
