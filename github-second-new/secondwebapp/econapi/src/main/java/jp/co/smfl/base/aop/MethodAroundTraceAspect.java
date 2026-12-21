package jp.co.smfl.base.aop;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

/**
 * 概要： AOPのAroundアドバイスクラス(代理されるメソッドの実行時間を監視する。)
 * 作成者： wd807033
 * 作成日: 2026/09/10
 * 変更履歴：
 *    2026/09/10 wd807033 新規作成
 *
 */
@Aspect
@Component
public class MethodAroundTraceAspect {

	/** Log4jの定義 */
	private static final Log logger = LogFactory.getLog(MethodAroundTraceAspect.class);

	public static ThreadLocal<Boolean> aspectInvoked = ThreadLocal.withInitial(() -> false);

	@Pointcut("execution(* jp.co.smfl.base.service..*.*(..)) || execution(* jp.co.smfl.second.service..*.*(..))")
	public void pointCut() {
	}

	/**
	 * <P>
	 * Processメソッドの前後に、「XXX該当メソッドが始動・終了しました」のようなメッセージを出力し、 該当メソッドの運行時間も出力する。
	 * </P>
	 *
	 * @param pjp プロシーディングジョインポイント AOPインターセプト対象のメソッド情報を格納
	 *            proceed()メソッドにより元の業務メソッドを実行する
	 */
	@Around("pointCut()")
	public Object around(ProceedingJoinPoint pjp) throws Throwable {

		aspectInvoked.set(true);

		// トランザクションを監視
		if (TransactionSynchronizationManager.isActualTransactionActive()) {
			TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
				@Override
				public void afterCompletion(int status) {
					ThreadLocalHolder.setTxStatus(status);
				}
			});
		}

		MethodSignature signature = (MethodSignature) pjp.getSignature();
		String methodName = signature.getMethod().getName();
		String className = pjp.getTarget().getClass().getName();

		if (logger.isInfoEnabled()) {
			logger.debug("*** Start : " + methodName + " of class [" + className + "]");
		}
		// メソッド実行の開始時間
		long startTime = System.currentTimeMillis();
		// メソッドの読み出し
		Object returnObject = pjp.proceed();
		// メソッド実行の終了時間
		long endTime = System.currentTimeMillis();
		if (logger.isInfoEnabled()) {
			logger.debug("*** End : " + methodName + " of class [" + className + "] 実行時間=" + (endTime - startTime)
					+ "ミリ秒 ***");
		}
		return returnObject;
	}

}
