package jp.co.gesc.base.aop;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * AOPのAroundアドバイスクラス
 * 代理されるメソッドの実行時間を監視する。
 *
 */
public class MethodAroundTraceAdvice implements MethodInterceptor {
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

    /**
     * <P>Processメソッドの前後に、「XXX該当メソッドが始動・終了しました」のようなメッセージを出力し、
     * 該当メソッドの運行時間も出力する。</P>
     *
     * @param invocation コールされるメソッドの反射クラス 
     */
	public Object invoke(MethodInvocation invocation) throws Throwable {
		String methodName = invocation.getMethod().getName();
		String className = invocation.getThis().getClass().getName();
		if (logger.isInfoEnabled()) {			
			logger.debug("*** Start : " + methodName + " of class [" + className + "]");
		}
		//メソッド実行の開始時間
		long startTime = System.currentTimeMillis();
		//メソッドの読み出し
		Object returnObject = invocation.proceed();
		//メソッド実行の終了時間
		long endTime = System.currentTimeMillis();
		if (logger.isInfoEnabled()) {
			logger.debug("*** End : " + methodName	+ " of class [" + className + "] 実行時間="+(endTime-startTime)+"ミリ秒 ***");
		}
		return returnObject;
	}
}
