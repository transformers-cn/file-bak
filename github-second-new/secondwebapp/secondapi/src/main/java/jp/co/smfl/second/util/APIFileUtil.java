package jp.co.smfl.second.util;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;
import java.security.Security;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jp.co.smfl.base.util.SystemConstantPropertyUtil;

public class APIFileUtil {
	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());

    @SuppressWarnings("resource")
    public byte[] getContent(String filePath) throws IOException {
        File file = new File(filePath);
        long fileSize = file.length();
        if (fileSize > Integer.MAX_VALUE) {
            System.out.println("file too big...");
            return null;
        }
        FileInputStream fi = new FileInputStream(file);
        byte[] buffer = new byte[(int) fileSize];
        int offset = 0;
        int numRead = 0;
        while (offset < buffer.length && (numRead = fi.read(buffer, offset, buffer.length - offset)) >= 0) {
            offset += numRead;
        }

        if (offset != buffer.length) {
            throw new IOException("Could not completely read file " + file.getName());
        }
        fi.close();
        return buffer;
    }

    /**
     * the traditional io way
     *
     * @param filename
     * @return
     * @throws IOException
     */
    public static byte[] toByteArrayByIO(String filename) throws IOException {

        File f = new File(filename);
        if (!f.exists()) {
            throw new FileNotFoundException(filename);
        }

        ByteArrayOutputStream bos = new ByteArrayOutputStream((int) f.length());
        BufferedInputStream in = null;
        try {
            in = new BufferedInputStream(new FileInputStream(f));
            int buf_size = 1024;
            byte[] buffer = new byte[buf_size];
            int len = 0;
            while (-1 != (len = in.read(buffer, 0, buf_size))) {
                bos.write(buffer, 0, len);
            }
            return bos.toByteArray();
        } finally {
            try {
                in.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            bos.close();
        }
    }

    /**
     * NIO way
     *
     * @param filename
     * @return
     * @throws IOException
     */
    public static byte[] toByteArrayByNIO(String filename) throws IOException {

        File f = new File(filename);
        if (!f.exists()) {
            throw new FileNotFoundException(filename);
        }

        FileChannel channel = null;
        FileInputStream fs = null;
        try {
            fs = new FileInputStream(f);
            channel = fs.getChannel();
            ByteBuffer byteBuffer = ByteBuffer.allocate((int) channel.size());
            while ((channel.read(byteBuffer)) > 0) {
                // do nothing
                // System.out.println("reading");
            }
            return byteBuffer.array();
        } finally {
            try {
                channel.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                fs.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Mapped File way MappedByteBuffer
     *
     * @param filename
     * @return
     * @throws IOException
     */
    @SuppressWarnings("resource")
    public static byte[] toByteArrayByMap(String filename) throws IOException {

        FileChannel fc = null;

        fc = new RandomAccessFile(filename, "r").getChannel();
        try {
            MappedByteBuffer byteBuffer = fc.map(MapMode.READ_ONLY, 0, fc.size()).load();
            System.out.println(byteBuffer.isLoaded());
            byte[] result = new byte[(int) fc.size()];
            if (byteBuffer.remaining() > 0) {
                // System.out.println("remain");
                byteBuffer.get(result, 0, byteBuffer.remaining());
            }
            return result;
        } finally {
            try {
                fc.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * SMS_API
     *
     * @param phoneNumber
     * @param message
     * @return
     * @throws Exception
     */
    public void sendPasswordByAossms(String phoneNumber, String message) {
		BufferedReader in = null;
		// mod by LD 2023.05.19  ワンデイパスワードが送信されない際のログ追加対応 Start
		//StringBuffer result = null;
		StringBuffer result = new StringBuffer();
		// mod by LD 2023.05.19  ワンデイパスワードが送信されない際のログ追加対応 End
		String messageSum = "";
		String minute = SystemConstantPropertyUtil.getInstance().getPropertyString("VALIDATION_EFFECTIVE_TIME");
		messageSum = messageSum +"１day パスワード：";
		messageSum = messageSum + message;
		messageSum = messageSum +"こちらの番号をSMART　SECONDへ入力してください。";
		messageSum = messageSum +"有効期限は"+minute+"分です";
		messageSum = messageSum +"（三井住友ファイナンス＆リース）";

		// パラメータ取得
		String token = SystemConstantPropertyUtil.getInstance().getPropertyString("AOSSMS_PARAM_TOKEN");
		String clientId = SystemConstantPropertyUtil.getInstance().getPropertyString("AOSSMS_PARAM_CLIENDID");
		String smsCode = SystemConstantPropertyUtil.getInstance().getPropertyString("AOSSMS_PARAM_SMSCODE");
		String charset = SystemConstantPropertyUtil.getInstance().getPropertyString("AOSSMS_PARAM_CHARSET");
		if (phoneNumber == null){
			phoneNumber = "";
		}
		phoneNumber = phoneNumber.replace("+", "%2B");
		// add by LD 2023.05.19  ワンデイパスワードが送信されない際のログ追加対応 Start
		logger.info("SMS送信開始：" + phoneNumber);
		// add by LD 2023.05.19  ワンデイパスワードが送信されない際のログ追加対応 End
		try {
			messageSum = URLEncoder.encode(messageSum, "UTF-8");
			// mod by LD 2019.02.26   大和冷機のSMSアドレス対応 Start
			//String path = "https://api-int-qa.i.smflc.co.jp/sms/p11/api/mt.json?token=" + token + "&clientId=" + clientId + "&smsCode=" + smsCode + "&message=" + messageSum + "&phoneNumber="+ phoneNumber + "&charset=" + charset + "UTF-8";
			String smsUrl= SystemConstantPropertyUtil.getInstance().getPropertyString("AOSSMS_URL");
			//String path = smsUrl + "?token=" + token + "&clientId=" + clientId + "&smsCode=" + smsCode + "&message=" + messageSum + "&phoneNumber="+ phoneNumber + "&charset=" + charset + "UTF-8";
			// mod by LD 2019.02.26   大和冷機のSMSアドレス対応 End
			
			//リクエストパラメータを生成
			StringBuilder param = new StringBuilder();
			param.append("token="+token);
			param.append("&clientId="+clientId);
			param.append("&smsCode="+smsCode);
			param.append("&message="+messageSum);
			param.append("&phoneNumber="+phoneNumber);
			
			Security.setProperty("ssl.SocketFactory.provider", "com.ibm.jsse2.SSLSocketFactoryImpl");
			Security.setProperty("ssl.ServerSocketFactory.provider", "com.ibm.jsse2.SSLServerSocketFactoryImpl");
			System.setProperty("https.protocols", "TLSv1.2");
			
			URL url = new URL(smsUrl);
			HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
			if (conn instanceof HttpsURLConnection) {
				SSLContext sc = SSLContext.getInstance("TLSv1.2");
				sc.init(null, new TrustManager[]{new TrustAnyTrustManager()}, new java.security.SecureRandom());
				((HttpsURLConnection) conn).setSSLSocketFactory(sc.getSocketFactory());
				((HttpsURLConnection) conn).setHostnameVerifier(new TrustAnyHostnameVerifier());
			  }
			conn.setDoOutput(true);
			conn.setRequestMethod("POST");
			//conn.setRequestProperty("connection", "Keep-Alive");
			//conn.setRequestProperty("Content-Type","application/json;charset=utf-8");
			conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;");
			OutputStreamWriter out = new OutputStreamWriter(conn.getOutputStream());
			out.write(param.toString());
			out.close();
			conn.connect();
			// mod by LD 2023.05.19  ワンデイパスワードが送信されない際のログ追加対応 Start
//			result = new StringBuffer();
//			in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
//			String line;
//			while((line = in.readLine())!=null) {
//				result.append(line);
//			}
			int status = conn.getResponseCode();
			if (status == HttpsURLConnection.HTTP_OK) {
					in = new BufferedReader(new InputStreamReader(conn.getInputStream(),"UTF-8"));
					String line;
					while((line = in.readLine())!=null) {
						result.append(line); 
					}
			}else {
				logger.error("SMS送信失敗：" + phoneNumber + "　" + "HTTPレスポンスコード:" + status);
			}
			logger.info(result.toString());
			// mod by LD 2023.05.19  ワンデイパスワードが送信されない際のログ追加対応 End
		} catch (Exception e) {
			e.printStackTrace();
			// mod by LD 2023.05.19  ワンデイパスワードが送信されない際のログ追加対応 Start
			logger.error(e);
			// mod by LD 2023.05.19  ワンデイパスワードが送信されない際のログ追加対応 End
		} finally {
			try {
				if(in != null)
					in.close();
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}
    }

}
