package Interceptor;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Plugin;
import org.apache.ibatis.plugin.Signature;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.SystemMetaObject;

/**
 * 概要： SQL監視クラス
 * 作成者： wd807033
 * 作成日: 2026/09/10
 * 変更履歴：
 *    2026/09/10 wd807033 新規作成
 *
 */
@Intercepts({
	@Signature(type = StatementHandler.class,
			method = "update",
			args = {Statement.class})
})
public class SqlCaptureInterceptor implements Interceptor {

	public static final List<String> sqlList = new ArrayList<>();

	@Override
	public Object intercept(Invocation invocation) throws Throwable {
		Object target = invocation.getTarget();
		MetaObject metaObject = SystemMetaObject.forObject(target);

		// SQLを取得
		String sql = metaObject.getValue("delegate.boundSql.sql").toString();
		sqlList.add(sql);
		return invocation.proceed();
	}

	@Override
	public Object plugin(Object target) {
		return Plugin.wrap(target, this);
	}

	@Override
	public void setProperties(Properties properties) {
	}

}
