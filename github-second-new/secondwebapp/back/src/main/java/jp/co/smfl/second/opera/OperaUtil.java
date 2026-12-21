package jp.co.smfl.second.opera;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
//import java.net.URL;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import jp.co.smfl.second.dto.CorporateInfoResponseDto;
import jp.co.smfl.second.dto.CorporateNumberResponseDto;
import jp.co.smfl.second.dto.TsrNumberResponseDto;
import lombok.extern.slf4j.Slf4j;

/**
 * 概要： OperaUtil.java (Opera実装) 
 * 
 * 作成者： wd807033 
 * 作成日: 2026/12/02
 *  変更履歴：
 * 2026/12/02 wd807033 新規作成
 * 
 */
@Slf4j
public class OperaUtil {
	private static String j_username = "";
	private static String j_password = "";
	private static String url = "";
	private static String filePath = "";

	public static String getTsrNumbers(String number) throws IOException, OperaConnectionException {

		String strUrl = url + "/secure/tsr-numbers.json?" + "number="
				+ (number == null ? "" : URLEncoder.encode(number, StandardCharsets.UTF_8));
		String result = getDataFromOpera(strUrl);
		return result;
	}

	public static List<CorporateInfoResponseDto> getCorporateExternals(String name, // 商号又は名称
			String address, // 所在地
			String telephone, // 電話番号
			String postCode, // 郵便番号
			String industry, // 業種
			boolean branch, // 支店を含む
			boolean closed, // 閉鎖を含む
			String sortOrder, // 昇降順
			boolean isPositiveOrder, // isPositiveOrder
			String prefecture // 都道府県都道府県
	) throws IOException, OperaConnectionException {

		String corpExtUrl = url + "secure/corporate-external.json?" + "name="
				+ (name == null ? "" : URLEncoder.encode(name, StandardCharsets.UTF_8)) // 商号又は名称
				+ "&address=" + (address == null ? "" : URLEncoder.encode(address, StandardCharsets.UTF_8)) // 所在地
				+ "&telephone=" + (telephone == null ? "" : URLEncoder.encode(telephone, StandardCharsets.UTF_8)) // 電話番号
				+ "&postCode=" + (postCode == null ? "" : URLEncoder.encode(postCode, StandardCharsets.UTF_8)) // 郵便番号
				+ "&industry=" + (industry == null ? "" : URLEncoder.encode(industry, StandardCharsets.UTF_8)) // 業種
				+ "&branch=" + (branch ? "true" : "false") // 支店を含む
				+ "&closed=" + (closed ? "true" : "false") // 閉鎖を含む
				+ "&sortOrder=" + (sortOrder == null ? "" : URLEncoder.encode(sortOrder, StandardCharsets.UTF_8)) // 昇降順
				+ "&isPositiveOrder=" + (isPositiveOrder ? "true" : "false") // isPositiveOrder
				+ "&prefecture=" + (prefecture == null ? "" : URLEncoder.encode(prefecture, StandardCharsets.UTF_8)) // 都道府県
				; 

		String result = getDataFromOpera(corpExtUrl);
		return (new Gson()).fromJson(result, new TypeToken<List<CorporateInfoResponseDto>>() {
		}.getType());
	}

	/**
	 * TSR詳細
	 * 
	 * @param dunsNumber Duns#
	 * @return CorporateTSR
	 * @throws IOException
	 * @throws OperaConnectionException
	 */
	public static TsrNumberResponseDto getCorporateTSR(String dunsNumber) throws IOException, OperaConnectionException {
		String corpRegUrl = url + "/secure/tsr-number.json?" + "number="
				+ (dunsNumber == null ? "" : URLEncoder.encode(dunsNumber, StandardCharsets.UTF_8));
		String result = getDataFromOpera(corpRegUrl);
		GsonBuilder gb = new GsonBuilder();
		gb.registerTypeAdapter(java.util.Date.class, new DateSerializer()).setDateFormat(DateFormat.LONG);
		gb.registerTypeAdapter(java.util.Date.class, new DateDeserializer()).setDateFormat(DateFormat.LONG);
		return gb.create().fromJson(result.toString(), TsrNumberResponseDto.class);
	}

	/**
	 * 法人詳細
	 * 
	 * @param corporateNumber 法人番号
	 * @return CorporateDB
	 * @throws IOException
	 * @throws OperaConnectionException
	 */
	public static CorporateNumberResponseDto getCorporateDB(String corporateNumber) throws IOException, OperaConnectionException {
		String corpRegUrl = url + "/secure/corporate-number.json?" + "number="
				+ (corporateNumber == null ? "" : URLEncoder.encode(corporateNumber, StandardCharsets.UTF_8));
		String result = getDataFromOpera(corpRegUrl);
		GsonBuilder gb = new GsonBuilder();
		gb.registerTypeAdapter(java.util.Date.class, new DateSerializer()).setDateFormat(DateFormat.LONG);
		gb.registerTypeAdapter(java.util.Date.class, new DateDeserializer()).setDateFormat(DateFormat.LONG);
		return gb.create().fromJson(result.toString(), CorporateNumberResponseDto.class);
	}

	private static String getDataFromOpera(String url) throws IOException, OperaConnectionException {

		log.debug("opera request url:" + url);

		HttpURLConnection conn = (HttpURLConnection) (new URL(url)).openConnection();
		conn.setRequestMethod("GET");
		conn.addRequestProperty("j_username", j_username);
		conn.addRequestProperty("j_password", j_password);
		conn.addRequestProperty("accept-encoding", "gzip");
		conn.addRequestProperty("connection", "Keep-Alive");
		conn.addRequestProperty("user-agent", "OperaClient/1.0 Version/(X11) ClientAccess Unix");

		for (Map.Entry<String, List<String>> entry : conn.getRequestProperties().entrySet()) {
			final List<String> values = entry.getValue();
			for (String value : values) {
				log.debug("opera request head:" + entry.getKey() + ":" + value);
			}
		}

		conn.connect();

		log.debug("opera response code:" + conn.getResponseCode());

		for (Map.Entry<String, List<String>> entry : conn.getHeaderFields().entrySet()) {
			final List<String> values = entry.getValue();
			for (String value : values) {
				log.debug("opera response head:" + entry.getKey() + ":" + value);
			}
		}

		if (HttpURLConnection.HTTP_OK == conn.getResponseCode()) {
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			if ("gzip".equals(conn.getContentEncoding())) {
				pipe(new GZIPInputStream(conn.getInputStream()), baos);
			} else {
				pipe(conn.getInputStream(), baos);
			}
			log.debug("opera response result:" + baos.toString());
			log.debug("opera response result:" + baos.toString("UTF-8"));
			return baos.toString("UTF-8");
			// Http error
		} else {
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			if ("gzip".equals(conn.getContentEncoding())) {
				pipe(new GZIPInputStream(conn.getErrorStream()), baos);
			} else {
				pipe(conn.getErrorStream(), baos);
			}
			log.debug("opera response result:" + baos.toString());
			log.debug("opera response result:" + baos.toString("UTF-8"));
			throw new OperaConnectionException("Opera Server error! httpStatus:" + conn.getResponseCode());
		}

	}

	// in->out
	private static void pipe(InputStream in, OutputStream out) throws IOException {

		int b = -1;
		try {
			while ((b = in.read()) > -1) {
				out.write(b);
				out.flush();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

class DateDeserializer implements JsonDeserializer<java.util.Date> {

	public Date deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
			throws JsonParseException {
		return new java.util.Date(json.getAsJsonPrimitive().getAsLong());
	}
}

class DateSerializer implements JsonSerializer<Date> {
	public JsonElement serialize(Date src, Type typeOfSrc, JsonSerializationContext context) {
		return new JsonPrimitive(src.getTime());
	}
}