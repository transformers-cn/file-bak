package jp.co.gesc.base.aop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.support.TransactionSynchronization;

import Interceptor.SqlCaptureInterceptor;
import jp.co.smfl.base.aop.MethodAroundTraceAspect;
import jp.co.smfl.base.aop.ThreadLocalHolder;
import jp.co.smfl.base.dto.LogCommandDto;
import jp.co.smfl.base.service.LogCommandService;

/**
 * 概要： AOPのJunitテストクラス
 * 作成者： wd807033
 * 作成日: 2026/09/11
 * 変更履歴：
 *    2026/09/11 wd807033 新規作成
 *
 */
@SpringBootTest
@ActiveProfiles("test")
public class MethodAroundTraceAspectTest {

	@Autowired
	private LogCommandService logCommandService;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Test
	void testSuccess() {
		MethodAroundTraceAspect.aspectInvoked.set(false);
		SqlCaptureInterceptor.sqlList.clear();

		// テストデータ
		LogCommandDto logCommandDto = new LogCommandDto();
		logCommandDto.setAnkAppId("Login");
		logCommandDto.setAnkEndTime("");
		logCommandDto.setAnkLogDate("");
		logCommandDto.setAnkOutSideFlag("0");
		logCommandDto.setAnkProccessType(null);
		logCommandDto.setAnkReserved1("業務処理中　ID：999999");
		logCommandDto.setAnksplbuegycd("SJ11");
		logCommandDto.setAnksplhonhancd("002205000");
		logCommandDto.setAnkStartTime("");
		logCommandDto.setAnkStoreCode(null);
		logCommandDto.setAnkTimeSum("");
		logCommandDto.setAnkUserId("002205000SJ11001");
		logCommandDto.setAnkUsing("");
		logCommandDto.setKnjAppName("ログイン");
		logCommandDto.setKnjStoreName("取引先　００２２０５０００株式会社 ＳＪ１１");
		logCommandDto.setKnjUserName("テスト");

		logCommandService.insertAccessLog(logCommandDto);
		// AOP検証
		assertTrue(MethodAroundTraceAspect.aspectInvoked.get());

		// SQL検証
		List<String> sqlList = SqlCaptureInterceptor.sqlList;
		boolean sqlCheckMethod = sqlList.stream().anyMatch(s -> s.contains("INSERT INTO"));
		assertTrue(sqlCheckMethod);
		boolean sqlCheckTable = sqlList.stream().anyMatch(s -> s.contains("UN1M005"));
		assertTrue(sqlCheckTable);

		// Transaction 検証
		Integer txStatus = ThreadLocalHolder.getTxStatus();
		assertEquals(TransactionSynchronization.STATUS_COMMITTED, txStatus);

		// 登録結果検証
		Map<String, Object> rowInsert = jdbcTemplate.queryForMap("SELECT * FROM UN1M005 WHERE ANKRESERVED1 = ?",
				logCommandDto.getAnkReserved1());
		assertNotNull(rowInsert);
		assertEquals(logCommandDto.getAnkReserved1(), rowInsert.get("ANKRESERVED1"));

	}

	@Test
	void testFailure() {
		// テストデータ
		LogCommandDto logCommandDto = new LogCommandDto();
		Assertions.assertThrows(DataAccessException.class, () -> {
			logCommandService.insertAccessLog(logCommandDto);
		});

		// Transaction 検証
		Integer txStatus = ThreadLocalHolder.getTxStatus();
		assertEquals(TransactionSynchronization.STATUS_ROLLED_BACK, txStatus);

	}

	@AfterEach
	void deleteData() {
		// 検証完了、テストデータを削除
		jdbcTemplate.update("DELETE FROM UN1M005 WHERE ANKRESERVED1 = ?", "業務処理中　ID：999999");
		List<Map<String, Object>> rowCheck = jdbcTemplate.queryForList("SELECT * FROM UN1M005 WHERE ANKRESERVED1 = ?",
				"業務処理中　ID：999999");
		assertEquals(0, rowCheck.size());

		ThreadLocalHolder.clear();

	}

}
