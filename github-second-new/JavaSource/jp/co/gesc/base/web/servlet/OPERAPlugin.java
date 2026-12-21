package jp.co.gesc.base.web.servlet;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.servlet.GenericServlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

//import org.apache.commons.io.IOUtils;
import jp.co.gesc.base.simple.JSONArray;
import jp.co.gesc.base.simple.JSONObject;
import jp.co.gesc.base.simple.parser.JSONParser;
import jp.co.gesc.base.simple.parser.ParseException;

//import com.ge.capital.japan.utils.StringUtils;

public class OPERAPlugin extends GenericServlet {

	private static final long serialVersionUID = 1L;

	private String url = null;

	private String username = null;

	private String password = null;

	private Set<String> grantedAccessUris;

	private DataSource dataSource;

	@Override
	public void init(ServletConfig config) throws ServletException {
		url = config.getInitParameter("url");
		username = config.getInitParameter("username");
		password = config.getInitParameter("password");
		grantedAccessUris = new HashSet<String>();

		String access = config.getInitParameter("granted-access");
		if (access != null && access.trim().length() > 0) {
			String[] uris = access.split(",");
			for (int i = 0; i < uris.length; i++) {
				grantedAccessUris.add(uris[i].trim());
			}
		}

		// 取引先システム用
		if(username.equals("CustomerSystem")){
			initDataSource(config);
		}		
	}

	private void initDataSource(ServletConfig config) {
		final String dataSourceName = "java:comp/env/jdbc/fsjds1";
		try {
			Context ctx = new InitialContext();
			dataSource = (DataSource) ctx.lookup(dataSourceName);
		} catch (NamingException e) {
			e.printStackTrace();
		}

		if (dataSource == null) {
			throw new IllegalStateException(dataSourceName);
		}
	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

		final HttpServletRequest request = (HttpServletRequest) req;
		final HttpServletResponse response = (HttpServletResponse) res;

		final String requestMethod = request.getMethod().toUpperCase();
		final boolean hasBody = (requestMethod.equals("POST") || requestMethod.equals("PUT"));

		String accessUrl = request.getRequestURI().substring(request.getRequestURI().indexOf("/opera/", 2) + 7);
		// opera-client.jsを取得する場合、Opera2システムを接続可をテストします。
		// 1.接続可の場合、そのまま行きます。
		// 2.仮opera-client.jsを返します、どのfunctionをアクセスしても、warningメッセージを返します。
		if (accessUrl.equals("js/opera-client.js")) {
			boolean isConnect = false;
			URL u = new URL(url);
			try {
				HttpURLConnection con = (HttpURLConnection) u.openConnection();
				if (con.getResponseCode() == 200) {
					isConnect = true;
					con.disconnect();
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

			if (!isConnect) {
				response.setCharacterEncoding("UTF-8");
				PrintWriter out = response.getWriter();
				out.println("var _opera = {};");
				out.println("(function(g, o) {");
				out.println("	o.getCorporateRegistration = function(cn, uid, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
				out.println("	o.getExternalCorporateInfo = function(name, address, telephone, postCode, industry, branch, closed, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
//				out.println("	o.getExternalCorporate = function(name, address, telephone, postCode, industry, branch, closed, latitude, longtitude, distance, comp, fail) {");
//				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
//				out.println("	};");
				out.println("	o.getExternalCorporate = function(params, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
				out.println("	o.getInternalCorporateInfo = function(name, address, telephone, postCode, industry, branch, closed, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
				out.println("	o.getInternalCorporateInfoNew = function(name, address, telephone, postCode, industry, branch, closed, associateCorporate, associateTDB, associateTSR, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
				out.println("	o.getInternalCorporate = function(name, address, telephone, postCode, industry, branch, closed, associateCorporate, associateTDB, associateTSR, latitude, longtitude, distance, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
				out.println("	o.getTSRInfoByNumber = function(number, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
				out.println("	o.getTDBInfoByNumber = function(number, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
				out.println("	o.getCorporateDetailByCorporateNumber = function(corporateNumber, comp, fail) {");
				out.println("		fail('OPERAシステムはメンテンナンス中です。');");
				out.println("	};");
				out.println("})(window, _opera);");
				out.println();
				out.println("var opera = {};");
				out.println("opera.create = function() {");
				out.println("	return _opera;");
				out.println("};");
				out.flush();
				return;
			}
		}

		HttpURLConnection conn = null;
		try {

			boolean canAccess = false;
			for (String grantedAccessUri : grantedAccessUris) {
				if (grantedAccessUri.contains("{}")) {
					String[] subUrls = grantedAccessUri.split("\\{\\}");
					canAccess = true;
					int i = 1;
					for (String subUrl : subUrls) {
						if (i == 1) {
							if (!accessUrl.startsWith(subUrl)) {
								canAccess = false;
								break;
							}
						} else if (i == subUrls.length) {
							if (!accessUrl.endsWith(subUrl)) {
								canAccess = false;
								break;
							}
						} else {
							if (!accessUrl.contains(subUrl)) {
								canAccess = false;
								break;
							}
						}
						i++;
					}
					if (canAccess) {
						break;
					}
				} else if (grantedAccessUri.equals(accessUrl)) {
					canAccess = true;
					break;
				}
			}
			if (!canAccess) {
				response.sendError(403);
				return;
			}
			String urlStr = url + accessUrl + (request.getQueryString() != null ? "?" + request.getQueryString() : "");
			System.out.println(urlStr);

			final URL url = new URL(urlStr);
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod(requestMethod);

			final Enumeration<String> headers = request.getHeaderNames();
			while (headers.hasMoreElements()) {
				final String headerName = headers.nextElement();
				final Enumeration<String> values = request.getHeaders(headerName);
				while (values.hasMoreElements()) {
					if (headerName.equals("user-agent")) {
						System.setProperty("http.agent", "");
						conn.addRequestProperty(headerName, "OperaClient/1.0 Version/(X11) ClientAccess Unix");
						break;
					}
					final String value = values.nextElement();
					conn.addRequestProperty(headerName, value);
				}
			}

			conn.addRequestProperty("j_username", username);
			conn.addRequestProperty("j_password", password);

			conn.setUseCaches(false);
			conn.setDoInput(true);
			conn.setDoOutput(hasBody);
			conn.connect();
			if (hasBody) {
				pipe(request.getInputStream(), conn.getOutputStream());
			}

			response.setStatus(conn.getResponseCode());
			for (Map.Entry<String, List<String>> entry : conn.getHeaderFields().entrySet()) {
				final List<String> values = entry.getValue();
				for (String value : values) {
					if (entry.getKey() != null) {
						response.setHeader(entry.getKey(), value);
					}

				}
			}

			response.setCharacterEncoding("UTF-8");
			Boolean isGzip = "gzip".equals(conn.getContentEncoding());
			// 取引先システム限定で、住所情報から住所コード及び以下名を算出する
			if (username.equals("CustomerSystem") && 
					accessUrl.startsWith("secure/corporate-registration/") && 
					accessUrl.endsWith("json")) {
				InputStream in = conn.getInputStream();
				if (isGzip) {
					in = new GZIPInputStream(conn.getInputStream());
				}

				Connection con = null;
				try {
					con = dataSource.getConnection();
					JSONObject ROOT = parseJSONResponse(in);
					JSONArray officers = (JSONArray) ROOT.get("officers");
					for (int i = 0; i < officers.size(); i++) {
						JSONObject officer = (JSONObject) officers.get(i);
						populateAddressCodeAndStreetName(con, officer);
					}

					pipe(new ByteArrayInputStream(ROOT.toJSONString().getBytes("UTF-8")), response.getOutputStream());
				} catch (SQLException e) {
					e.printStackTrace();
					response.setStatus(500);
				} catch (Exception e) {
					e.printStackTrace();
					response.setStatus(500);
				} finally {
					ResourceUtils.closeSafely(con);
				}

			} else {
//				if (isGzip) {
//					pipe(new GZIPInputStream(conn.getInputStream()), response.getOutputStream());
//				} else {
					pipe(conn.getInputStream(), response.getOutputStream());
//				}
			}

		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			response.setStatus(500);
		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(504);
		} finally {
			if (conn != null) {
				conn.disconnect();
			}
		}

	}

	@SuppressWarnings("unchecked")
	private void populateAddressCodeAndStreetName(Connection con, JSONObject officer) {
		String postCode = (String) officer.get("postCode");
		// 住所情報なし
		if (InternalStringUtils.isEmpty(postCode)) {
			return;
		}

		String city = (String) officer.get("city");
		String town = (String) officer.get("town");
		String street = (String) officer.get("street");
//		String prefectureKatakana = InternalStringUtils.convertFullWitdhToHalfWidthKatakana((String) officer.get("prefectureKana"));
//		String cityKatakana = InternalStringUtils.convertFullWitdhToHalfWidthKatakana((String) officer.get("cityKana"));
//		String townKatakana = InternalStringUtils.convertFullWitdhToHalfWidthKatakana((String) officer.get("townKana"));
		String prefectureKatakana = (String) officer.get("prefectureKana");
		String cityKatakana = (String) officer.get("cityKana");
		String townKatakana = (String) officer.get("townKana");
		
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = con.prepareStatement("SELECT QANJ1, QANJ2, QANJ3, QACD1, QACD2, QACD3 FROM FSJDLIB.TAZ002 WHERE QANK1=? AND QANK2=? AND QANK3=?");
			pstmt.setString(1, prefectureKatakana);
			pstmt.setString(2, cityKatakana);
			pstmt.setString(3, townKatakana);
			rs = pstmt.executeQuery();
			if (!rs.next()) {
				ResourceUtils.closeSafely(rs);
				ResourceUtils.closeSafely(pstmt);

				pstmt = con.prepareStatement("SELECT QANJ1, QANJ2, QANJ3, QACD1, QACD2, QACD3 FROM FSJDLIB.TAZ002 WHERE QANK1=? AND QANK2=?");
				pstmt.setString(1, prefectureKatakana);
				pstmt.setString(2, cityKatakana);
				rs = pstmt.executeQuery();

				if (!rs.next()) {
					ResourceUtils.closeSafely(rs);
					ResourceUtils.closeSafely(pstmt);

					pstmt = con.prepareStatement("SELECT QANJ1, QANJ2, QANJ3, QACD1, QACD2, QACD3 FROM FSJDLIB.TAZ002 WHERE QANK1=?");
					pstmt.setString(1, prefectureKatakana);
					rs = pstmt.executeQuery();
					if (!rs.next()) {
						throw new IllegalArgumentException("存在しない都道府県カナが設定されています。実際の値： " + prefectureKatakana);
					} else {
						officer.put("street", city + town + street);
						officer.put("addressCode", rs.getString("QACD1") + rs.getString("QACD2") + rs.getString("QACD3"));
					}
				} else {
					officer.put("street", town + street);
					officer.put("addressCode", rs.getString("QACD1") + rs.getString("QACD2") + rs.getString("QACD3"));
				}
			} else {
				officer.put("street", street);
				officer.put("addressCode", rs.getString("QACD1") + rs.getString("QACD2") + rs.getString("QACD3"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			ResourceUtils.closeSafely(rs);
			ResourceUtils.closeSafely(pstmt);
		}
	}

	private JSONObject parseJSONResponse(InputStream in) throws IOException, ParseException {
//		String theString = IOUtils.toString(in, "UTF-8"); 
//		System.out.println(theString);
		JSONObject object = (JSONObject) new JSONParser().parse(new InputStreamReader(in, "UTF-8"));
		return object;
	}

	private void pipe(InputStream in, OutputStream out) {
		int b = -1;
		try {
			while ((b = in.read()) > -1) {
				out.write(b);
				//2017.12.06 性能向上の為、While外に移動
				//out.flush();
			}
			out.flush();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static class InternalStringUtils {

		private static final Map<String, String> FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP = new HashMap<String, String>();

		private static final Map<String, String> FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP = new HashMap<String, String>();

		static {
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ァ", "ｧ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ア", "ｱ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ィ", "ｨ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("イ", "ｲ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ゥ", "ｩ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ウ", "ｳ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ェ", "ｪ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("エ", "ｴ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ォ", "ｫ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("オ", "ｵ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("カ", "ｶ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ガ", "ｶﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("キ", "ｷ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ギ", "ｷﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ク", "ｸ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("グ", "ｸﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ケ", "ｹ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ゲ", "ｹﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("コ", "ｺ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ゴ", "ｺﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("サ", "ｻ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ザ", "ｻﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("シ", "ｼ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ジ", "ｼﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ス", "ｽ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ズ", "ｽﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("セ", "ｾ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ゼ", "ｾﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ソ", "ｿ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ゾ", "ｿﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("タ", "ﾀ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ダ", "ﾀﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("チ", "ﾁ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヂ", "ﾁﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ッ", "ｯ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ツ", "ﾂ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヅ", "ﾂﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("テ", "ﾃ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("デ", "ﾃﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ト", "ﾄ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ド", "ﾄﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ナ", "ﾅ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ニ", "ﾆ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヌ", "ﾇ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ネ", "ﾈ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ノ", "ﾉ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ハ", "ﾊ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("バ", "ﾊﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("パ", "ﾊﾟ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヒ", "ﾋ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ビ", "ﾋﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ピ", "ﾋﾟ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("フ", "ﾌ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ブ", "ﾌﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("プ", "ﾌﾟ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヘ", "ﾍ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ベ", "ﾍﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ペ", "ﾍﾟ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ホ", "ﾎ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ボ", "ﾎﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ポ", "ﾎﾟ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("マ", "ﾏ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ミ", "ﾐ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ム", "ﾑ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("メ", "ﾒ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("モ", "ﾓ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ャ", "ｬ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヤ", "ﾔ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ュ", "ｭ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ユ", "ﾕ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ョ", "ｮ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヨ", "ﾖ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ラ", "ﾗ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("リ", "ﾘ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ル", "ﾙ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("レ", "ﾚ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ロ", "ﾛ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヮ", "ヮ"); // 半角なし
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ワ", "ﾜ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヰ", "ｲ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヱ", "ｴ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヲ", "ｦ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ン", "ﾝ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヴ", "ｳﾞ");
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヵ", "ヵ"); // 半角なし
			FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.put("ヶ", "ヶ"); // 半角なし

			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("０", "0");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("１", "1");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("２", "2");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("３", "3");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("４", "4");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("５", "5");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("６", "6");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("７", "7");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("８", "8");
			FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.put("９", "9");
		}

		public static boolean isEmpty(String str) {
			return (str == null || str.trim().length() == 0);
		}

		public static String convertFullWitdhToHalfWidthKatakana(String katakana) {
			if (isEmpty(katakana)) {
				return katakana;
			}

			StringBuilder b = new StringBuilder();
			for (char c : katakana.toCharArray()) {
				if (FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.containsKey(String.valueOf(c))) {
					b.append(FULL_WIDTH_TO_HALF_WIDTH_KATAKANA_MAP.get(String.valueOf(c)));
				} else if (FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.containsKey(String.valueOf(c))) {
					b.append(FULL_WIDTH_TO_HALF_WIDTH_NUMBER_MAP.get(String.valueOf(c)));
				} else {
					System.err.println(c + " が変換できない！");
				}
			}
			return b.toString();
		}

	}

	private static class ResourceUtils {

		public static final void closeSafely(ResultSet rs) {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException ignore) {
				}
				rs = null;
			}
		}

		public static final void closeSafely(PreparedStatement pstmt) {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException ignore) {
				}
				pstmt = null;
			}
		}

		public static final void closeSafely(Connection con) {
			if (con != null) {
				try {
					con.close();
				} catch (SQLException ignore) {
				}
				con = null;
			}
		}

	}

}
