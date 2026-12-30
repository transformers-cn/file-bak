package jp.co.smfl.second.service;

import jp.co.smfl.second.dto.UN1M058Dto;

public interface A039Service {

	/**
	 * IPチェック要否判断。
	 * メモ：A043の機能を使用しました（A043開発時に下記の関連ソースは現行環境からもらって、新環境にCopyする）
	 * 
	 * @param un1m058vo
	 * @return
	 */
	public boolean getIPCneckKbnByStore(UN1M058Dto un1m058vo);
}
