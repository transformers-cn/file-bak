package jp.co.gesc.second.api.dao;
import java.util.List;

import jp.co.gesc.second.api.model.Message;

/**
*
* File Name: APIMessagesGetDao.java (起動お知らせ検索)
*
* Created: 2017/4/20
* Original Author: LD
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0        2017/4/20        LD            新規作成
**/
public interface APIMessageDao {

    public List<Message> getMessages();

    public List<Message> getTopMessages();

}