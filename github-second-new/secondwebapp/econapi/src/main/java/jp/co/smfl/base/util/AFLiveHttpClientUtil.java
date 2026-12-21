package jp.co.smfl.base.util;

//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.InputStream;
import java.net.URISyntaxException;
//import java.net.URLEncoder;
//import java.nio.channels.FileChannel;
//import java.nio.charset.StandardCharsets;
//import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
//import java.util.UUID;
import javax.net.ssl.SSLContext;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
//import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.HttpClientConnectionManager;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
//import org.apache.http.entity.ContentType;
//import org.apache.http.entity.mime.HttpMultipartMode;
//import org.apache.http.entity.mime.MultipartEntityBuilder;
//import org.apache.http.entity.mime.content.FileBody;
//import org.apache.http.entity.mime.content.StringBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.protocol.HTTP;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.ssl.TrustStrategy;
import org.apache.http.util.EntityUtils;
import org.springframework.http.HttpHeaders;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.constant.SystemConstantMessage;
//import jp.co.gesc.base.simple.parser.ParseException;
import jp.co.smfl.base.simple.JSONObject;
import jp.co.smfl.base.simple.parser.JSONParser;

/**
 * 概要： AFLiveHttpClientUtil.java（リテール電子契約化PJ）
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class AFLiveHttpClientUtil {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	/** assetForceApiパス */
	private String assetForceApiUrl = SystemConstantMessage.getPropertyString("ASSET_FORCE_PATH");
	/** LiveApiパス */
	private String liveApiUrl = SystemConstantMessage.getPropertyString("ASSET_FORCE_LIVE_PATH");
	/** authassetforceapiパス */
	private String authAssetForceApiUrl = SystemConstantMessage.getPropertyString("AUTH_ASSET_FORCE_PATH");

	/**
	 * AFW認証処理
	 * 
	 * @param sanyoAgent
	 * @param userName   AFWのユーザ
	 * @param password   AFWのパスワード
	 * @return 認証成功の場合 AFWのTOKEN情報 認証失敗の場合 ErrorMessage情報
	 * @throws Exception
	 */
	public Map<String, Object> assetForceLogin(String userName, String password, String sanyoAgent) throws Exception {
		if (logger.isDebugEnabled()) {
			logger.debug("---- Start　AFW認証処理 ----");
			logger.debug("----userName:" + userName + "----");
			logger.debug("----sanyoAgent:" + sanyoAgent + "----");
		}
		// assetForce登録URL
		String loginURL = assetForceApiUrl + SystemConstantMessage.getPropertyString("ASSET_FORCE_SIGNIN");
		Map<String, String> params = new HashMap<>();

		// AFWユーザー
		params.put("userName", userName);
		// パスワード
		params.put("password", password);
		params.put("code", "");

		// AFW認証処理を行う
		String json = doHttpsPostByMap(loginURL, params, "UTF-8", null);
		JSONObject jsonObject;
		Map<String, Object> valueMap = new HashMap<>();

		jsonObject = (JSONObject) new JSONParser().parse(json);
		// 認証成功の場合
		if (StringUtil.equals(String.valueOf(jsonObject.get("code")), "0")
				&& StringUtil.equals((String) jsonObject.get("msg"), "SUCCESS")) {
			valueMap.put("state", jsonObject.get("msg"));
			JSONObject mapToken = (JSONObject) jsonObject.get("mapToken");
			if (mapToken.containsKey("refreshToken")) {
				valueMap.put(SystemConstant.ASSET_FORCE_ACCESSTOKEN, mapToken.get("accessToken"));
				valueMap.put(SystemConstant.ASSET_FORCE_REFRESHTOKEN, mapToken.get("refreshToken"));
				if (logger.isDebugEnabled()) {
					logger.debug("----ACCESSTOKEN:" + mapToken.get("accessToken") + "----");
					logger.debug("----REFRESHTOKEN:" + mapToken.get("refreshToken") + "----");
					logger.debug("----AFW認証処理 認証成功----");
				}
			} else {
				if (logger.isDebugEnabled()) {
					logger.debug("----TICKET:" + mapToken.get("ticket") + "----");
					logger.debug("----AFW複数のテナントID自動認証処理----");
				}
				boolean processFlag = false;
				String tenantId = "";
				List<JSONObject> tenants = (List<JSONObject>) jsonObject.get("tenants");
				List<HashMap<String, String>> syagaiTenantId = new ArrayList<HashMap<String, String>>();
				for (JSONObject tenant : tenants) {
					// 社内テナントIDが存在する場合、社内テナントIDが設定する。上記以外の場合、エラー。
					if (StringUtil.equals((String) tenant.get("tenantId"), SystemConstantPropertyUtil.getInstance()
							.getPropertyString(SystemConstant.ASSET_FORCE_SYANAI_TENANTID))) {
						if (logger.isDebugEnabled()) {
							logger.debug("----社内テナントID：" + tenant.get("tenantId") + " テナント名：" + tenant.get("tenantName")
									+ "----");
						}

						tenantId = (String) tenant.get("tenantId");
						processFlag = true;
					} else {
						if (logger.isDebugEnabled()) {
							logger.debug("----サプライヤテナントID：" + tenant.get("tenantId") + " テナント名："
									+ tenant.get("tenantName") + "----");
						}
						HashMap<String, String> tenantMap = new HashMap<>();
						tenantMap.put("tenantId", (String) tenant.get("tenantId"));
						tenantMap.put("tenantName", (String) tenant.get("tenantName"));
						syagaiTenantId.add(tenantMap);
					}
					;
				}

				// 社外場合
				if (StringUtil.equals(sanyoAgent, "0")) {
					// テナントIDが2以上、エラー。
					if (syagaiTenantId.size() > 1) {
						valueMap.put("state", "ERROR");
						String message = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR547);
						for (HashMap<String, String> tenant : syagaiTenantId) {
							if (!StringUtil.equals((String) tenant.get("tenantId"), SystemConstantPropertyUtil
									.getInstance().getPropertyString(SystemConstant.ASSET_FORCE_SYANAI_TENANTID))) {
								message += "\n テナントID：" + tenant.get("tenantId") + " テナント名：" + tenant.get("tenantName");
							}
							;
						}
						valueMap.put("message", message);
						if (logger.isDebugEnabled()) {
							logger.debug("----MESSAGE:" + valueMap.get("message") + "----");
							logger.debug("----AFW認証処理 認証失敗----");
							logger.debug("---- End　AFW認証処理 ----");
						}
						return valueMap;
					}
					tenantId = (String) syagaiTenantId.get(0).get("tenantId");

					// Tokenを取得する
					Map<String, Object> getToken = getToken((String) mapToken.get("ticket"), tenantId);
					if (logger.isDebugEnabled()) {
						logger.debug("---- End　AFW認証処理 ----");
					}
					return getToken;

					// 社内場合
				} else {
					if (processFlag) {
						Map<String, Object> getToken = getToken((String) mapToken.get("ticket"), tenantId);
						if (logger.isDebugEnabled()) {
							logger.debug("---- End　AFW認証処理 ----");
						}
						return getToken;
					} else {
						valueMap.put("state", "ERROR");
						valueMap.put("message",
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR546));
						if (logger.isDebugEnabled()) {
							logger.debug("----MESSAGE:" + valueMap.get("message") + "----");
							logger.debug("----AFW認証処理 認証失敗----");
						}
					}
				}
			}
			// 認証失敗の場合
		} else {
			valueMap.put("state", "ERROR");
			valueMap.put("message", jsonObject.get("msg"));
			if (logger.isDebugEnabled()) {
				logger.debug("----MESSAGE:" + jsonObject.get("msg") + "----");
				logger.debug("----AFW認証処理 認証失敗----");
			}
		}

		if (logger.isDebugEnabled()) {
			logger.debug("---- End　AFW認証処理 ----");
		}
		return valueMap;
	}

	private Map<String, Object> getToken(String ticket, String tenantId) throws Exception {
		Map<String, Object> valueMap = new HashMap<>();

		// assetForceのgetTokenURL
		String getIdUrl = assetForceApiUrl + SystemConstantMessage.getPropertyString("ASSET_FORCE_GETTOKEN");
		if (logger.isDebugEnabled()) {
			logger.debug("---- Start　テナントIDのToken取得処理 ----");
			logger.debug("＞＞＞＞AFLiveHttpClientUtil.getToken＞＞＞＞URL= " + getIdUrl);
			logger.debug("＞＞＞＞AFLiveHttpClientUtil.getToken＞＞＞＞ticket= " + ticket);
			logger.debug("＞＞＞＞AFLiveHttpClientUtil.getToken＞＞＞＞テナントID= " + tenantId);
		}

		try {
			URIBuilder builder = new URIBuilder(getIdUrl);
			builder.setParameter("ticket", ticket);
			builder.setParameter("tenantId", tenantId);

			HttpGet get = new HttpGet(builder.build());
			CloseableHttpClient httpClient = null;
			HttpResponse rs = null;

			try {
				httpClient = getHttpClientObject();
				rs = httpClient.execute(get);

				logger.debug("＞＞＞＞AFLiveHttpClientUtil.getToken＞＞＞＞StatusCode=" + rs.getStatusLine().getStatusCode());
				logger.debug(
						"＞＞＞＞AFLiveHttpClientUtil.getToken＞＞＞＞ReasonPhrase=" + rs.getStatusLine().getReasonPhrase());

				JSONObject jsonObject;
				jsonObject = (JSONObject) new JSONParser().parse(EntityUtils.toString(rs.getEntity()));

				if (StringUtil.equals(String.valueOf(jsonObject.get("code")), "0")
						&& StringUtil.equals((String) jsonObject.get("msg"), "SUCCESS")) {
					valueMap.put("state", jsonObject.get("msg"));
					JSONObject mapToken = (JSONObject) jsonObject.get("mapToken");
					valueMap.put(SystemConstant.ASSET_FORCE_ACCESSTOKEN, mapToken.get("accessToken"));
					valueMap.put(SystemConstant.ASSET_FORCE_REFRESHTOKEN, mapToken.get("refreshToken"));
					if (logger.isDebugEnabled()) {
						logger.debug("----ACCESSTOKEN:" + mapToken.get("accessToken") + "----");
						logger.debug("----REFRESHTOKEN:" + mapToken.get("refreshToken") + "----");
						logger.debug("----テナントIDのToken取得処理 成功----");
					}
				} else {
					valueMap.put("state", "ERROR");
					valueMap.put("message", jsonObject.get("msg"));
					if (logger.isDebugEnabled()) {
						logger.error("---- テナントIDのToken取得処理 ERROR: " + valueMap.get("message") + "----");
					}
				}

				if (logger.isDebugEnabled()) {
					logger.debug("---- End　テナントIDのToken取得処理 ----");
				}
				return valueMap;
			} catch (Exception e) {
				logger.error("＞＞＞＞AFLiveHttpClientUtil.getToken＞＞＞＞AFLへ送信失敗。Exception＞＞＞＞[", e);
				logger.error("引数：url=" + getIdUrl);
				logger.error("引数：ticket=" + ticket);
				logger.error("引数：tenantId=" + tenantId);
				throw e;
			} finally {
				httpClient.close();
			}
		} catch (URISyntaxException e1) {
			logger.error("＞＞＞＞AFLiveHttpClientUtil.getToken＞＞＞＞URIBuilder失敗。Exception＞＞＞＞[", e1);
			throw e1;
		}
	}

	/**
	 * Token有効期限チェック処理 // 20231030 mod by xulongfei for 認証用API修正 start //* @param
	 * request
	 * 
	 * @param accessToken
	 * @param zoneId      // 20231030 mod by xulongfei for 認証用API修正 end @return
	 *                    チェック成功の場合 true チェック失敗の場合 false
	 * @throws Exception
	 */
	public boolean checkOauth(String accessToken, String zoneId) throws Exception {
		// checkAuthURL
		String checkAuthURL = assetForceApiUrl + SystemConstantMessage.getPropertyString("ASSET_FORCE_CHECKOAUTH")
				+ accessToken;
		Map<String, String> header = new HashMap<>();
		// APIKEAY
		header.put("X-Z-ID", zoneId);
		if (logger.isDebugEnabled()) {
			logger.debug("----X-Z-ID:" + zoneId + "----");
		}
		boolean result = false;
		String json = doHttpsPostByMap(checkAuthURL, null, "UTF-8", header);
		JSONObject jsonObject;

		jsonObject = (JSONObject) new JSONParser().parse(json);
		logger.debug("----トーケン有効チェックresponse:" + jsonObject.toString() + "----");
		// Token有効の場合
		if (StringUtil.equals(String.valueOf(jsonObject.get("code")), "0")) {
			result = true;
			if (logger.isDebugEnabled()) {
				logger.debug("----assetForceToken有効期限チェック アクセストークン有効----");
			}
		} else {
			if (logger.isDebugEnabled()) {
				logger.debug("----assetForceToken有効期限チェック アクセストークン失効----");
			}
		}

		return result;
	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * Token更新処理
//	 * 
//	 * @param refreshToken key
//	 * @return 更新成功の場合 accessToken 更新失敗の場合 ""
//	 * @throws Exception
//	 */
//	private String refreshToken(String refreshToken) throws Exception {
//		if (logger.isDebugEnabled()) {
//			logger.debug("---- Start　assetForceToken更新処理 ----");
//		}
//		String accessToken = "";
//		// 更新TokenURL
//		String refreshTokenURL = assetForceApiUrl + SystemConstantMessage.getPropertyString("ASSET_FORCE_REFRESH");
//		Map<String, String> params = new HashMap<>();
//
//		// リフレッシュトークン
//		params.put("refreshToken", refreshToken);
//		String json = doHttpsPostByMap(refreshTokenURL, params, "UTF-8", null);
//
//		JSONObject jsonObject;
//
//		try {
//			jsonObject = (JSONObject) new JSONParser().parse(json);
//			// Token更新成功の場合
//			if (StringUtil.equals(String.valueOf(jsonObject.get("code")), "0")) {
//				JSONObject mapToken = (JSONObject) jsonObject.get("mapToken");
//				accessToken = (String) mapToken.get("accessToken");
//				if (logger.isDebugEnabled()) {
//					logger.debug("----ACCESSTOKEN:" + mapToken.get("accessToken") + "----");
//					logger.debug("----assetForceToken更新処理 アクセストークン更新成功----");
//				}
//			}
//			;
//		} catch (ParseException e) {
//			logger.error("＞＞＞＞AFLiveHttpClientUtil.refreshToken＞＞＞＞TOKEN取得失敗。Exception＞＞＞＞", e);
//			logger.error("引数：refreshToken=" + refreshToken);
//			logger.error("変数：refreshTokenURL=" + refreshTokenURL);
//			if (logger.isDebugEnabled()) {
//				logger.debug("---- Error　assetForceToken更新処理 ----");
//			}
//		}
//		if (logger.isDebugEnabled()) {
//			logger.debug("---- End　assetForceToken更新処理 ----");
//		}
//		return accessToken;
//	}

	private static Long prevTimeMillis;

	/**
	 * ファイルID値を生成する
	 * 
	 * @return
	 */
	public static Long generateID() {
		// ランダム値(6桁) を生成する
		String random = Double.toString(Math.random());
		random = random.substring(2, 8);
		// timeMillis (13桁) を取得する
		Long timeMillis = new Date().getTime();
		if (prevTimeMillis == timeMillis) {
			++timeMillis;
		}
		prevTimeMillis = timeMillis;
		Long timeMillisRandomID = Long.parseLong(timeMillis + random);
		return timeMillisRandomID;
	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * 添付ファイルmd5Hashを取得する
//	 * 
//	 * @param mitumorisyoFile
//	 * @return
//	 * @throws Exception
//	 */
//	private String getMD5Hex(File mitumorisyoFile) throws Exception {
//		String md5Hash = "";
//		InputStream fis = null;
//		try {
//			fis = new FileInputStream(mitumorisyoFile);
//			MessageDigest md = MessageDigest.getInstance("MD5");
//			byte[] buff = new byte[4096];
//			int len = 0;
//			while ((len = fis.read(buff, 0, buff.length)) >= 0) {
//				md.update(buff, 0, len);
//			}
//			byte[] hash = md.digest();
//			StringBuffer ret = new StringBuffer(hash.length * 2);
//			for (int i = 0; i < hash.length; i++) {
//				String tmp = Integer.toHexString(hash[i] & 0xFF);
//				if (tmp.length() == 1) {
//					ret.append("0");
//				}
//				ret.append(tmp);
//			}
//
//			md5Hash = ret.toString();
//			if (logger.isDebugEnabled()) {
//				logger.debug("---- ファイルを転送処理  添付ファイルmd5Hash取得: " + md5Hash + "----");
//			}
//			return md5Hash;
//
//		} catch (Exception e) {
//			logger.error("＞＞＞＞AFLiveHttpClientUtil.transferFile＞＞＞＞ファイルmd5Hash失敗。Exception＞＞＞＞", e);
//			logger.error("引数：ファイル名=" + mitumorisyoFile.getName());
//			throw e;
//		} finally {
//			try {
//				fis.close();
//			} catch (IOException e) {
//				logger.error("＞＞＞＞AFLiveHttpClientUtil.transferFile＞＞＞＞ファイルclose失敗。Exception＞＞＞＞", e);
//				logger.error("引数：ファイル名=" + mitumorisyoFile.getName());
//				throw e;
//			}
//		}
//	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * ファイルを転送する
//	 * 
//	 * @param mitumorisyoFile
//	 * @param id
//	 * @param md5Hash
//	 * @param accessToken
//	 * @param fileName
//	 * @param cookie
//	 * @return
//	 * @throws Exception
//	 */
//	private Map<String, Object> upLoadFile(File mitumorisyoFile, Long id, String md5Hash, String fileId,
//			String accessToken, String fileName, String cookie) throws Exception {
//		if (logger.isDebugEnabled()) {
//			logger.debug("---- Start ファイル転送----");
//		}
//		// 限界ID
//		String BOUNDARY = UUID.randomUUID().toString();
//		// 添付ファイルパス
//		String transferUrl = liveApiUrl + SystemConstantMessage.getPropertyString("ASSET_FORCE_LIVE_UPLOAD")
//				+ "?type=document&id=" + String.valueOf(id);
//
//		FileBody bin = new FileBody(mitumorisyoFile, ContentType.create("multipart/form-data", "UTF-8"), fileId);
//		fileName = URLEncoder.encode(fileName, "UTF-8");
//
//		if (logger.isDebugEnabled()) {
//			logger.debug("---- ファイル転送　Encoderファイル名：　" + fileName + " ----");
//		}
//
//		HttpEntity params = MultipartEntityBuilder.create().setMode(HttpMultipartMode.BROWSER_COMPATIBLE)
//				.setBoundary(BOUNDARY).setCharset(StandardCharsets.UTF_8).addPart(md5Hash, bin)
//				.addPart(fileId + "_filename", new StringBody(fileName, ContentType.create("text/plain", "UTF-8")))
//				.build();
//
//		Map<String, String> header = new HashMap<>();
//
//		// ヘッダー情報を設定する
//		header.put(HTTP.CONTENT_TYPE, "multipart/form-data;boundary=--" + BOUNDARY);
//
//		header.put("token", accessToken);
//
//		header.put(HttpHeaders.COOKIE, cookie);
//
//		String json = doHttpsPostByFile(transferUrl, params, "UTF-8", header);
//
//		JSONObject jsonObject;
//		Map<String, Object> valueMap = new HashMap<>();
//
//		jsonObject = (JSONObject) new JSONParser().parse(json);
//		if (!jsonObject.containsKey("errors")) {
//			valueMap.put("state", "SUCCESS");
//		} else {
//			valueMap.put("state", "ERROR");
//			List<Object> resultMessage = (List<Object>) jsonObject.get("errors");
//			if (resultMessage != null && resultMessage.size() > 0) {
//				valueMap.put("message", ((JSONObject) resultMessage.get(0)).get("message"));
//			}
//			if (logger.isDebugEnabled()) {
//				logger.debug("---- ファイル転送　ERROR：　" + valueMap.get("message") + " ----");
//			}
//		}
//
//		if (logger.isDebugEnabled()) {
//			logger.debug("---- End　ファイル転送 ----");
//		}
//
//		return valueMap;
//	}

	/**
	 * テナントIDを取得する
	 * 
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getNetworkId(String token, String zoneId) throws Exception {

		Map<String, Object> valueMap = new HashMap<>();

		String getIdUrl = assetForceApiUrl + SystemConstantMessage.getPropertyString("ASSET_FORCE_GETBYID");
		if (logger.isDebugEnabled()) {
			logger.debug("---- Start　テナントIDの取得処理 ----");
			logger.debug("＞＞＞＞AFLiveHttpClientUtil.getNetworkId＞＞＞＞asseccToken= " + token);
			logger.debug("＞＞＞＞AFLiveHttpClientUtil.getNetworkId＞＞＞＞zoneId= " + zoneId);
			logger.debug("＞＞＞＞AFLiveHttpClientUtil.getNetworkId＞＞＞＞URL= " + getIdUrl);
		}

		try {
			URIBuilder builder = new URIBuilder(getIdUrl);
			builder.setParameter("token", token);

			HttpGet get = new HttpGet(builder.build());
			get.addHeader("X-Z-ID", zoneId);
			CloseableHttpClient httpClient = null;
			HttpResponse rs = null;

			try {
				httpClient = getHttpClientObject();
				rs = httpClient.execute(get);

				logger.debug(
						"＞＞＞＞AFLiveHttpClientUtil.getNetworkId＞＞＞＞StatusCode=" + rs.getStatusLine().getStatusCode());
				logger.debug("＞＞＞＞AFLiveHttpClientUtil.getNetworkId＞＞＞＞ReasonPhrase="
						+ rs.getStatusLine().getReasonPhrase());

				JSONObject jsonObject;
				jsonObject = (JSONObject) new JSONParser().parse(EntityUtils.toString(rs.getEntity()));

				logger.debug("----・テナントIDを獲得response:" + jsonObject.toString() + "----");
				if (StringUtil.equals(String.valueOf(jsonObject.get("code")), "0")) {
					valueMap.put("state", "SUCCESS");
					JSONObject data = (JSONObject) jsonObject.get("data");
					valueMap.put("tenantId", (String) data.get("tenantId"));
					if (logger.isDebugEnabled()) {
						logger.debug("---- テナントIDの取得処理  テナントID: " + valueMap.get("tenantId") + "----");
					}
				} else {
					valueMap.put("state", "ERROR");
					valueMap.put("message", jsonObject.get("msg"));
					if (logger.isDebugEnabled()) {
						logger.error("---- テナントIDの取得処理 ERROR: " + valueMap.get("message") + "----");
					}
				}

				if (logger.isDebugEnabled()) {
					logger.debug("---- End　テナントIDの取得処理 ----");
				}
				return valueMap;
			} catch (Exception e) {
				logger.error("＞＞＞＞AFLiveHttpClientUtil.getNetworkId＞＞＞＞AFLへ送信失敗。Exception＞＞＞＞[", e);
				logger.error("引数：url=" + getIdUrl);
				logger.error("引数：token=" + token);
				logger.error("引数：zoneId=" + zoneId);
				throw e;
			} finally {
				httpClient.close();
			}
		} catch (URISyntaxException e1) {
			logger.error("＞＞＞＞AFLiveHttpClientUtil.getNetworkId＞＞＞＞URIBuilder失敗。Exception＞＞＞＞[", e1);
			throw e1;
		}
	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * 添付情報を設定する
//	 * 
//	 * @param id
//	 * @param businessNm
//	 * @param tenantId
//	 * @param file
//	 * @param md5Hash
//	 * @param fileId2
//	 * @return
//	 */
//	private String getUpdateDocumentParam(String id, String businessNm, String tenantId, File file, String md5Hash,
//			String fileId) {
//		if (logger.isDebugEnabled()) {
//			logger.debug("---- Start　添付情報の設定処理 ----");
//		}
//		JSONObject param = new JSONObject();
//		param.put("id", id);
//		param.put("folder", businessNm);
//		param.put("title", "電子契約");
//		param.put("message", "文書の本文");
//		param.put("networkId", tenantId);
//		param.put("createdAt", "");
//		param.put("updatedAt", "");
//
//		List<JSONObject> attachments = new ArrayList<JSONObject>();
//		JSONObject attachment = new JSONObject();
//		attachment.put("id", fileId);
//		attachment.put("lastModified", file.lastModified());
//		attachment.put("md5Hash", md5Hash);
//		attachment.put("name", file.getName());
//		attachment.put("size", file.length());
//		attachments.add(attachment);
//
//		param.put("attachments", attachments);
//		if (logger.isDebugEnabled()) {
//			logger.debug("---- End　添付情報の設定処理 ----");
//		}
//		return param.toJSONString();
//	}

	/**
	 * 伝送契約情報
	 * 
	 * @param infoData
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> transmissionContract(Map<String, String> infoData, String accessToken, String cookie)
			throws Exception {

		if (logger.isDebugEnabled()) {
			logger.debug("---- Start　契約情報の転送処理 ----");
			logger.debug("---- 契約情報の転送処理 accessToken:" + accessToken + "----");
			logger.debug("---- 契約情報の転送処理 data:" + infoData + "----");
		}
		String transferUrl = liveApiUrl
				+ SystemConstantMessage.getPropertyString("ASSET_FORCE_LIVE_TRANSMISSIONCONTRACT");
		Map<String, String> header = new HashMap<>();
		header.put(HTTP.CONTENT_TYPE, "application/x-www-form-urlencoded");
		header.put("token", accessToken);
		header.put(HttpHeaders.COOKIE, cookie);

		String json = doHttpsPostByMap(transferUrl, infoData, "UTF-8", header);
		JSONObject jsonObject;
		Map<String, Object> valueMap = new HashMap<>();

		jsonObject = (JSONObject) new JSONParser().parse(json);
		if (!jsonObject.containsKey("errors")) {
			valueMap.put("state", "SUCCESS");
			valueMap.put("formId", jsonObject.get("formId"));
		} else {
			valueMap.put("state", "ERROR");
			List<Object> resultMessage = (List<Object>) jsonObject.get("errors");
			if (resultMessage != null && resultMessage.size() > 0) {
				valueMap.put("message", ((JSONObject) resultMessage.get(0)).get("message"));
			}
			if (logger.isDebugEnabled()) {
				logger.debug("---- 契約情報の転送処理 ERROR:" + valueMap.get("message") + "----");
			}
		}
		if (logger.isDebugEnabled()) {
			logger.debug("---- End　契約情報の転送処理 ----");
		}
		return valueMap;
	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * ファイルデータを取得する
//	 * 
//	 * @param mitumorisyo ファイルパス
//	 * @throws Exception
//	 */
//	private File getFileData(String mitumorisyo, String fileName) throws Exception {
//		// 文書区分が見積書の場合、下記格納場所のファイルサイズを取得し、明細情報一覧に設定する
//		String filePath = SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ITO_FILE_PATH_OTHER)
//				+ mitumorisyo;
//		String copyFilePath = (SystemConstantPropertyUtil.getInstance()
//				.getPropertyString(SystemConstant.SECOND_TO_AFL_TEMP_PATH) + mitumorisyo);
//		logger.debug("ファイルコピー元：" + filePath);
//		logger.debug("ファイルコピー先：" + copyFilePath);
//		File loadfile = new File(filePath);
//		File copyDir = new File(copyFilePath);
//		if (!copyDir.exists() && !copyDir.isDirectory()) {
//			copyDir.mkdirs();
//		}
//		File target = new File(copyFilePath + File.separator + fileName);
//		if (target.exists()) {
//			target.delete();
//		}
//		FileChannel inputChannel = null;
//		FileChannel outputChannel = null;
//		try {
//			inputChannel = new FileInputStream(loadfile).getChannel();
//			outputChannel = new FileOutputStream(target).getChannel();
//			outputChannel.transferFrom(inputChannel, 0, inputChannel.size());
//		} catch (IOException e) {
//			logger.debug("引数mitumorisyo：" + mitumorisyo);
//			logger.debug("引数fileName：" + fileName);
//			logger.error("getFileData", e);
//		} finally {
//			inputChannel.close();
//			outputChannel.close();
//		}
//		return target;
//	}

	/**
	 * POST
	 * 
	 * @param url
	 * @param formData
	 * @param charset
	 * @param header
	 * @return
	 * @throws Exception
	 */
	private String doHttpsPostByMap(String url, Map<String, String> formData, String charset,
			Map<String, String> header) throws Exception {
		logger.debug("＞＞＞＞AFLiveHttpClientUtil.doHttpsPostByMap＞＞＞＞URL=" + url);
		HttpPost post = new HttpPost(url);
		CloseableHttpClient httpClient = getHttpClientObject();
		HttpResponse rs = null;

		try {
			if (formData != null) {
				List<NameValuePair> params = new ArrayList<NameValuePair>();
				for (Entry<String, String> per : formData.entrySet()) {
					params.add(new BasicNameValuePair(per.getKey(), per.getValue()));
				}
				UrlEncodedFormEntity entity = new UrlEncodedFormEntity(params, charset);
				post.setEntity(entity);
			}

			if (header != null) {
				for (Entry<String, String> per : header.entrySet()) {
					if (StringUtils.equals(per.getKey(), HTTP.CONTENT_TYPE)) {
						post.addHeader(per.getKey(), per.getValue() + ";charset=" + charset);
					} else {
						post.addHeader(per.getKey(), per.getValue());
					}
				}
			}
			rs = httpClient.execute(post);
			logger.debug(
					"＞＞＞＞AFLiveHttpClientUtil.doHttpsPostByMap＞＞＞＞StatusCode=" + rs.getStatusLine().getStatusCode());
			if (!StringUtil.equals(String.valueOf(rs.getStatusLine().getStatusCode()), "200")) {
				if ((StringUtil.equals(String.valueOf(rs.getStatusLine().getStatusCode()), "500")
						|| StringUtil.equals(String.valueOf(rs.getStatusLine().getStatusCode()), "400")
						|| StringUtil.equals(String.valueOf(rs.getStatusLine().getStatusCode()), "404"))
						&& url.endsWith(SystemConstantMessage.getPropertyString("AUTH_ASSET_FORCE_TOKEN_GENERATE"))) {
					return EntityUtils.toString(rs.getEntity());
				}
				logger.error("＞＞＞＞AFLiveHttpClientUtil.doHttpsPostByMap＞＞＞＞ReasonPhrase="
						+ rs.getStatusLine().getReasonPhrase());
				throw new Exception(rs.getStatusLine().getReasonPhrase());
			}

			return EntityUtils.toString(rs.getEntity());
		} catch (Exception e) {
			logger.error("＞＞＞＞AFLiveHttpClientUtil.doHttpsPostByMap＞＞＞＞AFLへ送信失敗。Exception＞＞＞＞[", e);
			logger.error("引数：url=" + url);
			logger.error("引数：formData=" + formData);
			logger.error("引数：charset=" + charset);
			for (Entry<String, String> per : header.entrySet()) {
				logger.error("引数：header[" + per.getKey() + "]=" + per.getValue());
			}
		} finally {
			httpClient.close();
		}
		return null;
	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * POSTファイル
//	 * 
//	 * @param url
//	 * @param formData
//	 * @param charset
//	 * @param header
//	 * @return
//	 */
//	private String doHttpsPostByFile(String url, HttpEntity formData, String charset, Map<String, String> header)
//			throws Exception {
//		logger.debug("＞＞＞＞AFLiveHttpClientUtil.doHttpsPostByFile＞＞＞＞URL=" + url);
//		HttpPost post = new HttpPost(url);
//		CloseableHttpClient hc = null;
//		HttpResponse rs = null;
//		try {
//			hc = getHttpClientObject();
//			if (formData != null) {
//				post.setEntity(formData);
//			}
//			if (header != null) {
//				for (Entry<String, String> per : header.entrySet()) {
//					post.addHeader(per.getKey(), per.getValue());
//				}
//			}
//			rs = hc.execute(post);
//
//			logger.debug(
//					"＞＞＞＞AFLiveHttpClientUtil.doHttpsPostByFile＞＞＞＞StatusCode=" + rs.getStatusLine().getStatusCode());
//			if (!StringUtil.equals(String.valueOf(rs.getStatusLine().getStatusCode()), "200")) {
//				logger.error("＞＞＞＞AFLiveHttpClientUtil.doHttpsPostByFile＞＞＞＞ReasonPhrase="
//						+ rs.getStatusLine().getReasonPhrase());
//				throw new Exception(rs.getStatusLine().getReasonPhrase());
//			}
//			return EntityUtils.toString(rs.getEntity());
//		} catch (Exception e) {
//			logger.error("＞＞＞＞AFLiveHttpClientUtil.doHttpsPostByFile＞＞＞＞AFLへ送信失敗。Exception＞＞＞＞[", e);
//			logger.error("引数：url=" + url);
//			logger.error("引数：formData=file...");
//			logger.error("引数：charset=" + charset);
//			for (Entry<String, String> per : header.entrySet()) {
//				logger.error("引数：header[" + per.getKey() + "]=" + per.getValue());
//			}
//		} finally {
//			hc.close();
//		}
//		return null;
//	}

	/**
	 * ClientConnectionManager設定
	 * 
	 * @return
	 * @throws Exception
	 */
	private HttpClientConnectionManager buildIgnoreSSLConnManager() throws Exception {
		SSLContext sslContext = SSLContextBuilder.create().loadTrustMaterial(null, new TrustStrategy() {
			@Override
			public boolean isTrusted(X509Certificate[] chain, String authType) {
				return true;
			}
		}).build();
		SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);
		Registry<ConnectionSocketFactory> socketFacotryRegistry = RegistryBuilder.<ConnectionSocketFactory>create()
				.register("http", PlainConnectionSocketFactory.getSocketFactory()).register("https", sslsf).build();
		PoolingHttpClientConnectionManager cm = new PoolingHttpClientConnectionManager(socketFacotryRegistry);
		return cm;
	}

	/**
	 * HttpCLient Instance取得
	 * 
	 * @return
	 * @throws Exception
	 */
	private CloseableHttpClient getHttpClientObject() throws Exception {
		RequestConfig requestConfig = RequestConfig.custom().setConnectTimeout(90000) // 接続Timeout
				.setSocketTimeout(90000) // 読み取りTimeout
				.setProxy(new HttpHost("DCProxyYMT-qa.iqa.smfl.co.jp", 443)) // proxy設定
				.build();
		return HttpClients.custom().setConnectionManager(buildIgnoreSSLConnManager())
				.setDefaultRequestConfig(requestConfig).build();
	}

	/**
	 * 引落口座情報連携
	 * 
	 * @param params
	 * @param token
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> postBankAccountData(Map<String, String> params, String token) throws Exception {
		if (logger.isDebugEnabled()) {
			logger.debug("---- 引落口座情報連携 Start　----");
			logger.debug("---- 引落口座情報連携 data:" + params + "----");
		}
		String transferUrl = liveApiUrl + SystemConstantMessage.getPropertyString("ASSET_FORCE_LIVE_POSTBANKDATA");
		Map<String, String> header = new HashMap<>();
		header.put(HTTP.CONTENT_TYPE, "application/x-www-form-urlencoded");
		header.put("token", token);
		String json = doHttpsPostByMap(transferUrl, params, "UTF-8", header);
		JSONObject jsonObject;
		Map<String, Object> valueMap = new HashMap<>();

		jsonObject = (JSONObject) new JSONParser().parse(json);
		if (!jsonObject.containsKey("errors")) {
			valueMap.put("state", "SUCCESS");
		} else {
			valueMap.put("state", "ERROR");
			List<Object> resultMessage = (List<Object>) jsonObject.get("errors");
			if (resultMessage != null && resultMessage.size() > 0) {
				valueMap.put("message", ((JSONObject) resultMessage.get(0)).get("message"));
			}
			if (logger.isDebugEnabled()) {
				logger.debug("---- 引落口座情報連携 ERROR:" + valueMap.get("message") + "----");
			}
		}
		if (logger.isDebugEnabled()) {
			logger.debug("---- 引落口座情報連携 End　----");
		}
		return valueMap;
	}

	/**
	 * AFW認証処理
	 * 
	 * @param sanyoAgent
	 * @param userName   AFWのユーザ
	 * @param password   AFWのパスワード
	 * @return 認証成功の場合 AFWのTOKEN情報 認証失敗の場合 ErrorMessage情報
	 * @throws Exception
	 */
	public Map<String, Object> assetForceLoginByApikey(String userName, String sanyoAgent) throws Exception {
		if (logger.isDebugEnabled()) {
			logger.debug("---- Start　AFW認証処理 ----");
			logger.debug("----userName:" + userName + "----");
			logger.debug("----sanyoAgent:" + sanyoAgent + "----");
		}
		String loginURL = authAssetForceApiUrl
				+ SystemConstantMessage.getPropertyString("AUTH_ASSET_FORCE_TOKEN_GENERATE");
		Map<String, String> params = new HashMap<>();

		// AFWユーザー
		params.put("userName", userName);

		Map<String, String> header = new HashMap<>();

		// APIKEAY
		header.put("APIkey", SystemConstantMessage.getPropertyString("ASSET_FORCE_APIKEY"));

		// AFW認証処理を行う
		String json = doHttpsPostByMap(loginURL, params, "UTF-8", header);
		JSONObject jsonObject;
		Map<String, Object> valueMap = new HashMap<>();

		jsonObject = (JSONObject) new JSONParser().parse(json);
		logger.debug("----AFW認証処理response:" + jsonObject.toString() + "----");

		// 認証成功の場合
		if (StringUtil.equals((String) jsonObject.get("message"), "success")) {
			valueMap.put("state", "SUCCESS");
			if (!StringUtil.isBlank(jsonObject.get("token"))) {
				// テナントIDを取得する
				String tennantId;
				Map<String, Object> data = getNetworkId((String) jsonObject.get("token"),
						(String) jsonObject.get("zoneId"));
				if ("SUCCESS".equals(data.get("state"))) {
					tennantId = (String) data.get("tenantId");
					// 社内場合
					if ("1".equals(sanyoAgent)) {
						// ユーザーテナントID != 社内テナントID、エラー。
						if (!StringUtil.equals(tennantId, SystemConstantPropertyUtil.getInstance()
								.getPropertyString(SystemConstant.ASSET_FORCE_SYANAI_TENANTID))) {
							valueMap.put("state", "ERROR");
							valueMap.put("message",
									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR558));
							if (logger.isDebugEnabled()) {
								logger.debug("----MESSAGE:" + valueMap.get("message") + "----");
								logger.debug("----AFW認証処理 認証失敗----");
							}
							return valueMap;
						}
						// 社外場合
					} else {
						// ユーザーテナントID ＝ 社内テナントID、エラー。
						if (StringUtil.equals(tennantId, SystemConstantPropertyUtil.getInstance()
								.getPropertyString(SystemConstant.ASSET_FORCE_SYANAI_TENANTID))) {
							valueMap.put("state", "ERROR");
							valueMap.put("message",
									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR559));
							if (logger.isDebugEnabled()) {
								logger.debug("----MESSAGE:" + valueMap.get("message") + "----");
								logger.debug("----AFW認証処理 認証失敗----");
							}
							return valueMap;
						}
					}
					// テナントID取得を失敗場合
				} else {
					valueMap.put("state", "ERROR");
					valueMap.put("message", data.get("message"));
					if (logger.isDebugEnabled()) {
						logger.debug("----MESSAGE:" + valueMap.get("message") + "----");
						logger.debug("----AFW認証処理 テナントID取得失敗----");
					}
					return valueMap;
				}
				valueMap.put(SystemConstant.ASSET_FORCE_ACCESSTOKEN, jsonObject.get("token"));
				valueMap.put(SystemConstant.ASSET_FORCE_ZONEID, jsonObject.get("zoneId"));
				if (logger.isDebugEnabled()) {
					logger.debug("----ACCESSTOKEN:" + valueMap.get(SystemConstant.ASSET_FORCE_ACCESSTOKEN) + "----");
					logger.debug("----ZONEID:" + valueMap.get(SystemConstant.ASSET_FORCE_ZONEID) + "----");
					logger.debug("----AFW認証処理 認証成功----");
				}
			} else if (!StringUtil.isBlank(jsonObject.get("tenantList"))) {
				if (logger.isDebugEnabled()) {
					logger.debug("----AFW複数のテナントID自動認証処理----");
				}
				boolean processFlag = false;
				String tenantId = "";
				List<JSONObject> tenants = (List<JSONObject>) jsonObject.get("tenantList");
				List<HashMap<String, String>> syagaiTenantId = new ArrayList<HashMap<String, String>>();
				for (JSONObject tenant : tenants) {
					// 社内テナントIDが存在する場合、社内テナントIDが設定する。上記以外の場合、エラー。
					if (StringUtil.equals((String) tenant.get("tenantId"), SystemConstantPropertyUtil.getInstance()
							.getPropertyString(SystemConstant.ASSET_FORCE_SYANAI_TENANTID))) {
						if (logger.isDebugEnabled()) {
							logger.debug("----社内テナントID：" + tenant.get("tenantId") + " テナント名：" + tenant.get("tenantName")
									+ "----");
						}

						tenantId = (String) tenant.get("tenantId");
						processFlag = true;
					} else {
						if (logger.isDebugEnabled()) {
							logger.debug("----サプライヤテナントID：" + tenant.get("tenantId") + " テナント名："
									+ tenant.get("tenantName") + "----");
						}
						HashMap<String, String> tenantMap = new HashMap<>();
						tenantMap.put("tenantId", (String) tenant.get("tenantId"));
						tenantMap.put("tenantName", (String) tenant.get("tenantName"));
						syagaiTenantId.add(tenantMap);
					}
					;
				}

				// 社外場合
				if (StringUtil.equals(sanyoAgent, "0")) {
					// テナントIDが2以上、エラー。
					if (syagaiTenantId.size() > 1) {
						valueMap.put("state", "ERROR");
						String message = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR547);
						for (HashMap<String, String> tenant : syagaiTenantId) {
							if (!StringUtil.equals((String) tenant.get("tenantId"), SystemConstantPropertyUtil
									.getInstance().getPropertyString(SystemConstant.ASSET_FORCE_SYANAI_TENANTID))) {
								message += "\r\n テナントID：" + tenant.get("tenantId") + " テナント名："
										+ tenant.get("tenantName");
							}
							;
						}
						valueMap.put("message", message);
						if (logger.isDebugEnabled()) {
							logger.debug("----MESSAGE:" + valueMap.get("message") + "----");
							logger.debug("----AFW認証処理 認証失敗----");
							logger.debug("---- End　AFW認証処理 ----");
						}
						return valueMap;
					}
					tenantId = (String) syagaiTenantId.get(0).get("tenantId");
					params.put("tenantId", tenantId);
					json = doHttpsPostByMap(loginURL, params, "UTF-8", header);
					JSONObject getTokenObject;
					Map<String, Object> getToken = new HashMap<>();

					getTokenObject = (JSONObject) new JSONParser().parse(json);
					logger.debug("----AFW認証処理response:" + getTokenObject.toString() + "----");
					// Tokenを取得する
					if (StringUtil.equals((String) getTokenObject.get("message"), "success")) {
						getToken.put("state", "SUCCESS");
						if (!StringUtil.isBlank(getTokenObject.get("token"))) {
							getToken.put(SystemConstant.ASSET_FORCE_ACCESSTOKEN, getTokenObject.get("token"));
							getToken.put(SystemConstant.ASSET_FORCE_ZONEID, getTokenObject.get("zoneId"));
							if (logger.isDebugEnabled()) {
								logger.debug("----ACCESSTOKEN:" + getToken.get(SystemConstant.ASSET_FORCE_ACCESSTOKEN)
										+ "----");
								logger.debug("----ZONEID:" + getToken.get(SystemConstant.ASSET_FORCE_ZONEID) + "----");
								logger.debug("----AFW認証処理 認証成功----");
							}
						}
					} else {
						getToken.put("state", "ERROR");
						if (getTokenObject.containsKey("msg")) {
							getToken.put("message", getTokenObject.get("msg"));
						} else {
							getToken.put("message", getTokenObject.get("message"));
						}
						if (logger.isDebugEnabled()) {
							logger.debug("----MESSAGE:" + getToken.get("message") + "----");
							logger.debug("----AFW認証処理 認証失敗----");
						}
					}
					if (logger.isDebugEnabled()) {
						logger.debug("---- End　AFW認証処理 ----");
					}
					return getToken;

					// 社内場合
				} else {
					if (processFlag) {
						params.put("tenantId", tenantId);
						json = doHttpsPostByMap(loginURL, params, "UTF-8", header);
						JSONObject getTokenObject;
						Map<String, Object> getToken = new HashMap<>();

						getTokenObject = (JSONObject) new JSONParser().parse(json);
						logger.debug("----AFW認証処理response:" + getTokenObject.toString() + "----");
						// Tokenを取得する
						if (StringUtil.equals((String) getTokenObject.get("message"), "success")) {
							getToken.put("state", "SUCCESS");
							if (!StringUtil.isBlank(getTokenObject.get("token"))) {
								getToken.put(SystemConstant.ASSET_FORCE_ACCESSTOKEN, getTokenObject.get("token"));
								getToken.put(SystemConstant.ASSET_FORCE_ZONEID, getTokenObject.get("zoneId"));
								if (logger.isDebugEnabled()) {
									logger.debug("----ACCESSTOKEN:"
											+ getToken.get(SystemConstant.ASSET_FORCE_ACCESSTOKEN) + "----");
									logger.debug(
											"----ZONEID:" + getToken.get(SystemConstant.ASSET_FORCE_ZONEID) + "----");
									logger.debug("----AFW認証処理 認証成功----");
								}
							}
						} else {
							getToken.put("state", "ERROR");
							if (getTokenObject.containsKey("msg")) {
								getToken.put("message", getTokenObject.get("msg"));
							} else {
								getToken.put("message", getTokenObject.get("message"));
							}
							if (logger.isDebugEnabled()) {
								logger.debug("----MESSAGE:" + getToken.get("message") + "----");
								logger.debug("----AFW認証処理 認証失敗----");
							}
						}
						if (logger.isDebugEnabled()) {
							logger.debug("---- End　AFW認証処理 ----");
						}
						return getToken;
					} else {
						valueMap.put("state", "ERROR");
						valueMap.put("message",
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR558));

						if (logger.isDebugEnabled()) {
							logger.debug("----MESSAGE:" + valueMap.get("message") + "----");
							logger.debug("----AFW認証処理 認証失敗----");
						}
					}
				}

			}
		} else {
			valueMap.put("state", "ERROR");
			if (jsonObject.containsKey("msg")) {
				valueMap.put("message", jsonObject.get("msg"));
			} else {
				valueMap.put("message", jsonObject.get("message"));
			}
			if (logger.isDebugEnabled()) {
				logger.debug("----MESSAGE:" + valueMap.get("message") + "----");
				logger.debug("----AFW認証処理 認証失敗----");
			}
		}

		if (logger.isDebugEnabled()) {
			logger.debug("---- End　AFW認証処理 ----");
		}

		return valueMap;
	}

	/**
	 * zoneIdを取得する
	 * 
	 * @param token
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getZoneId(String token) throws Exception {

		Map<String, Object> valueMap = new HashMap<>();
		String getIdUrl = authAssetForceApiUrl
				+ SystemConstantMessage.getPropertyString("AUTH_ASSET_FORCE_TOKEN_CHECK");
		if (logger.isDebugEnabled()) {
			logger.debug("---- Start　zoneIdの取得処理 ----");
			logger.debug("＞＞＞＞AFLiveHttpClientUtil.getZoneId＞＞＞＞asseccToken= " + token);
		}

		try {
			URIBuilder builder = new URIBuilder(getIdUrl);
			builder.setParameter("token", token);

			HttpGet get = new HttpGet(builder.build());
			CloseableHttpClient httpClient = null;
			HttpResponse rs = null;

			try {
				httpClient = getHttpClientObject();
				rs = httpClient.execute(get);

				logger.debug("＞＞＞＞AFLiveHttpClientUtil.getZoneId＞＞＞＞StatusCode=" + rs.getStatusLine().getStatusCode());
				logger.debug(
						"＞＞＞＞AFLiveHttpClientUtil.getZoneId＞＞＞＞ReasonPhrase=" + rs.getStatusLine().getReasonPhrase());

				JSONObject jsonObject;
				jsonObject = (JSONObject) new JSONParser().parse(EntityUtils.toString(rs.getEntity()));

				logger.debug("----トーケンチェック（zoneId取得）response:" + jsonObject.toString() + "----");
				if (!jsonObject.containsKey("msg")) {
					if (jsonObject.containsKey("zoneId")) {
						valueMap.put("state", "SUCCESS");
						valueMap.put("zoneId", String.valueOf(jsonObject.get("zoneId")));
						if (logger.isDebugEnabled()) {
							logger.debug("---- zoneIdの取得処理  zoneId: " + valueMap.get("zoneId") + "----");
						}
					} else {
						// デフォルトとしてZone1を使う
						valueMap.put("state", "SUCCESS");
						valueMap.put("zoneId", "");
						if (logger.isDebugEnabled()) {
							logger.debug("---- zoneIdの取得処理 zoneId: なし" + "----");
						}
					}
				} else {
					valueMap.put("state", "ERROR");
					valueMap.put("message", jsonObject.get("msg"));
					if (logger.isDebugEnabled()) {
						logger.debug("---- zoneIdの取得処理  TOKEN認証失敗----");
					}
				}

				if (logger.isDebugEnabled()) {
					logger.debug("---- End　zoneIdの取得処理 ----");
				}
				return valueMap;
			} catch (Exception e) {
				logger.error("＞＞＞＞AFLiveHttpClientUtil.getZoneId＞＞＞＞AFLへ送信失敗。Exception＞＞＞＞[", e);
				logger.error("引数：url=" + getIdUrl);
				logger.error("引数：token=" + token);
				throw e;
			} finally {
				httpClient.close();
			}
		} catch (URISyntaxException e1) {
			logger.error("＞＞＞＞AFLiveHttpClientUtil.getZoneId＞＞＞＞URIBuilder失敗。Exception＞＞＞＞[", e1);
			throw e1;
		}
	}
}
