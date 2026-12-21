package jp.co.gesc.second.api.dao.impl;

import java.util.List;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.api.dao.APIMessageDao;
import jp.co.gesc.second.api.model.Message;

/**
*
* File Name: APIMessagesGetDaoImpl.java (起動お知らせ検索)
*
* Created: 2017/4/20
* Original Author: LD
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0        2017/4/20        LD            新規作成
**/
public class APIMessageDaoImpl extends SqlMapClientDaoSupport implements APIMessageDao {
        @Override
    public List<Message> getMessages() {
        // TODO 自動生成されたメソッド・スタブ
        return getSqlMapClientTemplate().queryForList("getMessages", null);
    }

        @Override
        public List<Message> getTopMessages() {
            // TODO 自動生成されたメソッド・スタブ
            return getSqlMapClientTemplate().queryForList("getTopMessages", null);
        }

}