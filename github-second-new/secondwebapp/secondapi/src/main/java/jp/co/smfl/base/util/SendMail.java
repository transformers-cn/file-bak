package jp.co.smfl.base.util;

import java.nio.charset.StandardCharsets;
import java.util.Properties;

import jakarta.activation.DataHandler;
import jakarta.activation.FileDataSource;
import jakarta.mail.Message;
import jakarta.mail.Multipart;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.internet.MimeUtility;

/**
 * 概要： SendMail.java(メール送信共通)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class SendMail {
	static String IS_MAIL_TEST = MailPropertyUtil.getInstance().getPropertyString("IS_MAIL_TEST");
	static String TEST_MAIL_LIST = MailPropertyUtil.getInstance().getPropertyString("TEST_MAIL_LIST");
	static String TEST_MAIL_LOCAL = MailPropertyUtil.getInstance().getPropertyString("TEST_MAIL_LOCAL");

	private static String checkTestMail(String to) {
		System.out.println("**********send to 元データ>>>" + to);
		if ("0".equals(IS_MAIL_TEST)) {
			return to;
		}
		String[] send_to_list = to.split(",");
		boolean gotoTest = false;
		for (String sendTo : send_to_list) {
			if (!TEST_MAIL_LIST.toLowerCase().contains(sendTo.toLowerCase())) {
				gotoTest = true;
				break;
			}
		}
		if (gotoTest) {
			System.out.println("**********send to TEST_MAIL_LOCAL >>>" + TEST_MAIL_LOCAL);
			return TEST_MAIL_LOCAL;
		} else {
			System.out.println("**********send to >>>" + to);
			return to;
		}
	}

	public static void sendMail(MailInfo mailInfo) throws Exception {

		Properties props = System.getProperties();

		// Setup mail server
		props.put("mail.smtp.host", MailPropertyUtil.getInstance().getPropertyString("MAIL_HOST"));
		props.put("mail.smtp.port", MailPropertyUtil.getInstance().getPropertyString("MAIL_PORT"));
		// Get session
		Session session = Session.getInstance(props, null);

		// Define message
		MimeMessage message = new MimeMessage(session);

		message.setFrom(new InternetAddress(mailInfo.getFrom()));

		String subject = mailInfo.getSubject();
		if (subject != null) {
			message.setSubject(MimeUtility.encodeText(subject, StandardCharsets.UTF_8.name(), "B"));

		} else {

			message.setSubject("");

		}

		String to = mailInfo.getTo();
		to = checkTestMail(to);
		InternetAddress[] addrTo = InternetAddress.parse(to);

		message.addRecipients(Message.RecipientType.TO, addrTo);
		if (!StringUtil.isBlank(mailInfo.getBcc())) {
			InternetAddress[] addrBcc = InternetAddress.parse(checkTestMail(mailInfo.getBcc()));
			message.addRecipients(Message.RecipientType.BCC, addrBcc);
		}

		if (!StringUtil.isBlank(mailInfo.getCc())) {
			InternetAddress[] addrCc = InternetAddress.parse(checkTestMail(mailInfo.getCc()));
			message.addRecipients(Message.RecipientType.CC, addrCc);
		}

		Multipart multipart = new MimeMultipart();

		MimeBodyPart messageBodyPart = new MimeBodyPart();

		String content = null;

		if (mailInfo.getContent() == null) {

			content = "";

		} else {

			content = mailInfo.getContent();

		}

		messageBodyPart.setContent(content, "text/plain; charset=\"UTF-8\"");

		multipart.addBodyPart(messageBodyPart);

		message.setContent(multipart);

		// Send the message
		Transport.send(message);

	}

	public static void sendMail(MailInfo mailInfo, String[] fileNames) throws Exception {

		Properties props = System.getProperties();

		// Setup mail server
		props.put("mail.smtp.host", MailPropertyUtil.getInstance().getPropertyString("MAIL_HOST"));
		props.put("mail.smtp.port", MailPropertyUtil.getInstance().getPropertyString("MAIL_PORT"));
		// Get session
		Session session = Session.getInstance(props, null);

		// Define message
		MimeMessage message = new MimeMessage(session);

		message.setFrom(new InternetAddress(mailInfo.getFrom()));

		String subject = mailInfo.getSubject();
		if (subject != null) {
			message.setSubject(MimeUtility.encodeText(subject, StandardCharsets.UTF_8.name(), "B"));

		} else {

			message.setSubject("");

		}

		String to = mailInfo.getTo();
		to = checkTestMail(to);
		InternetAddress[] addrTo = InternetAddress.parse(to);

		message.addRecipients(Message.RecipientType.TO, addrTo);
		Multipart multipart = new MimeMultipart();

		MimeBodyPart messageBodyPart = new MimeBodyPart();

		String content = null;

		if (mailInfo.getContent() == null) {

			content = "";

		} else {

			content = mailInfo.getContent();

		}

		messageBodyPart.setContent(content, "text/plain; charset=\"UTF-8\"");

		multipart.addBodyPart(messageBodyPart);

		for (String fileName : fileNames) {
			MimeBodyPart mbp2 = new MimeBodyPart();
			FileDataSource fds = new FileDataSource(fileName);
			mbp2.setDataHandler(new DataHandler(fds));
			mbp2.setFileName(MimeUtility.encodeWord(fds.getName()));
			multipart.addBodyPart(mbp2);
		}

		message.setContent(multipart);

		// Send the message
		Transport.send(message);

	}

	public static void sendMobileMail(MailInfo mailInfo) throws Exception {

		Properties props = System.getProperties();

		// Setup mail server
		props.put("mail.smtp.host", MailPropertyUtil.getInstance().getPropertyString("MAIL_HOST"));
		props.put("mail.smtp.port", MailPropertyUtil.getInstance().getPropertyString("MAIL_PORT"));
		// Get session
		Session session = Session.getInstance(props, null);

		// Define message
		MimeMessage message = new MimeMessage(session);

		message.setFrom(new InternetAddress(mailInfo.getFrom()));

		String subject = mailInfo.getSubject();
		if (subject != null) {

			subject = new String(subject.getBytes("shift_jis"));
			message.setSubject(subject);

		} else {

			message.setSubject("");

		}

		String to = mailInfo.getTo();
		to = checkTestMail(to);
		InternetAddress[] addrTo = InternetAddress.parse(to);

		message.addRecipients(Message.RecipientType.TO, addrTo);
		Multipart multipart = new MimeMultipart();

		MimeBodyPart messageBodyPart = new MimeBodyPart();

		String content = null;

		if (mailInfo.getContent() == null) {

			content = "";

		} else {

			content = mailInfo.getContent();

		}
		messageBodyPart.addHeaderLine("Content-Type: text/plain; charset=\"shift_jis\"");
		messageBodyPart.addHeaderLine("Content-Transfer-Encoding: base64");

		messageBodyPart.setContent(content, "text/plain; charset=\"shift_jis\"");

		multipart.addBodyPart(messageBodyPart);

		message.setContent(multipart);

		// Send the message
		Transport.send(message);

	}

	public static void sendMail(MailInfo mailInfo, String personal) throws Exception {

		Properties props = System.getProperties();

		// Setup mail server
		props.put("mail.smtp.host", MailPropertyUtil.getInstance().getPropertyString("MAIL_HOST"));
		props.put("mail.smtp.port", MailPropertyUtil.getInstance().getPropertyString("MAIL_PORT"));
		// Get session
		Session session = Session.getInstance(props, null);

		// Define message
		MimeMessage message = new MimeMessage(session);

		message.setFrom(new InternetAddress(mailInfo.getFrom(), personal));

		String subject = mailInfo.getSubject();
		if (subject != null) {
			message.setSubject(MimeUtility.encodeText(subject, StandardCharsets.UTF_8.name(), "B"));

		} else {

			message.setSubject("");

		}

		String to = mailInfo.getTo();
		to = checkTestMail(to);
		InternetAddress[] addrTo = InternetAddress.parse(to);

		message.addRecipients(Message.RecipientType.TO, addrTo);
		Multipart multipart = new MimeMultipart();

		MimeBodyPart messageBodyPart = new MimeBodyPart();

		String content = null;

		if (mailInfo.getContent() == null) {

			content = "";

		} else {

			content = mailInfo.getContent();

		}

		messageBodyPart.setContent(content, "text/plain; charset=\"UTF-8\"");

		multipart.addBodyPart(messageBodyPart);

		message.setContent(multipart);

		// Send the message
		Transport.send(message);

	}

	/**
	 * 2018/07/18 add by ShanYi HTML書式に送信
	 * 
	 * @param mailInfo
	 * @throws Exception
	 */
	public static void sendMailForHtml(MailInfo mailInfo, String[] fileNames) throws Exception {

		Properties props = System.getProperties();

		// Setup mail server
		props.put("mail.smtp.host", MailPropertyUtil.getInstance().getPropertyString("MAIL_HOST"));
		props.put("mail.smtp.port", MailPropertyUtil.getInstance().getPropertyString("MAIL_PORT"));
		// Get session
		Session session = Session.getInstance(props, null);

		// Define message
		MimeMessage message = new MimeMessage(session);

		message.setFrom(new InternetAddress(mailInfo.getFrom()));

		String subject = mailInfo.getSubject();
		if (subject != null) {
			message.setSubject(MimeUtility.encodeText(subject, StandardCharsets.UTF_8.name(), "B"));

		} else {

			message.setSubject("");

		}

		String to = mailInfo.getTo();
		to = checkTestMail(to);
		InternetAddress[] addrTo = InternetAddress.parse(to);

		message.addRecipients(Message.RecipientType.TO, addrTo);

		Multipart multipart = new MimeMultipart();

		MimeBodyPart messageBodyPart = new MimeBodyPart();

		String content = null;

		if (mailInfo.getContent() == null) {

			content = "";

		} else {

			content = mailInfo.getContent();

		}

		messageBodyPart.setContent(content, "text/html; charset=\"UTF-8\"");

		multipart.addBodyPart(messageBodyPart);

		// 添附ファイルを追加
		if (!StringUtil.isBlank(fileNames)) {
			for (String fileName : fileNames) {
				MimeBodyPart mbp2 = new MimeBodyPart();
				FileDataSource fds = new FileDataSource(fileName);
				mbp2.setDataHandler(new DataHandler(fds));
				mbp2.setFileName(MimeUtility.encodeWord(fds.getName()));
				multipart.addBodyPart(mbp2);
			}
		}

		message.setContent(multipart);

		// Send the message
		Transport.send(message);

	}

}