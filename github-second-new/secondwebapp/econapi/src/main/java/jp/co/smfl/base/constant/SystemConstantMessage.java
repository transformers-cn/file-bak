package jp.co.smfl.base.constant;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jp.co.smfl.base.exception.LocalRuntimeException;
import jp.co.smfl.base.util.BasePropertyUtil;

/**
 * 概要： SystemConstantMessage.java
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
@Component
public class SystemConstantMessage {
	public final static Properties PROPERTIES = new Properties();

	/** propertiesファイル **/
	private String PATH_FILE = "path.properties";
	private String SYSTEM_FILE = "systemConstant.properties";

	@PostConstruct
	public void init() {

		InputStream in = null;

		localInit();

		String temPathFile = getPropertyString("SERVER_PATH") + SYSTEM_FILE;
		if (BasePropertyUtil.isWindows()) {
			temPathFile = BasePropertyUtil.getConfigDir() + SYSTEM_FILE;
		}
		try {
			in = new BufferedInputStream(new FileInputStream(temPathFile));
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		}

		if (in == null) {

			in = this.getClass().getClassLoader().getResourceAsStream(SYSTEM_FILE);
		}

		try {

			PROPERTIES.load(in);

		} catch (IOException e) {

			throw new LocalRuntimeException(MessageConstant.ERROR004, "プロパティファイルは正常にロードできません。", e);

		}

	}

	public void localInit() {

		InputStream in = null;

		in = this.getClass().getResourceAsStream(PATH_FILE);

		if (in == null) {

			in = this.getClass().getClassLoader().getResourceAsStream(PATH_FILE);
		}

		try {

			PROPERTIES.load(in);

		} catch (IOException e) {

			throw new LocalRuntimeException(MessageConstant.ERROR004, "プロパティファイルは正常にロードできません。", e);

		}

	}

	public static String getPropertyString(String argKey) {

		// 初期処理（nullオブジェクトのチェック)
		if (argKey == null) {

			return null;

		}

		// 設定値を取得
		String attribute = PROPERTIES.getProperty(argKey);

		return attribute;

	}

}
