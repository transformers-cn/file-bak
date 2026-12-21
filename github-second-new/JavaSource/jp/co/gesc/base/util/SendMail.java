package jp.co.gesc.base.util;

import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.internet.MimeUtility;

/**
*
* File Name: SendMail.java (お問い合わせ窓口)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:50:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/

public class SendMail {
	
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
			message.setSubject( MimeUtility.encodeText(subject,"utf-8","B")); 
			
		} else {
			
			message.setSubject("");
			
		}

		String to = mailInfo.getTo();
		InternetAddress[] addrTo = new InternetAddress().parse(to);
		
		message.addRecipients(Message.RecipientType.TO, addrTo);
		// 20160926 Add by YinDedong for FX注文書対応 Start
		if(!StringUtil.isBlank(mailInfo.getBcc())){
			InternetAddress[] addrBcc = new InternetAddress().parse(mailInfo.getBcc());
			message.addRecipients(Message.RecipientType.BCC, addrBcc);
		}
		// 20160926 Add by YinDedong for FX注文書対応 End
		
		//add by ld 2018.02.24 SMART SECOND書類画像送信完了後メール送信  Start
		if(!StringUtil.isBlank(mailInfo.getCc())){
			InternetAddress[] addrCc = new InternetAddress().parse(mailInfo.getCc());
			message.addRecipients(Message.RecipientType.CC, addrCc);
		}
		//add by ld 2018.02.24 SMART SECOND書類画像送信完了後メール送信  End
		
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
			message.setSubject( MimeUtility.encodeText(subject,"utf-8","B")); 
			
		} else {
			
			message.setSubject("");
			
		}

		String to = mailInfo.getTo();
		InternetAddress[] addrTo = new InternetAddress().parse(to);
		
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
		InternetAddress[] addrTo = new InternetAddress().parse(to);
		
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
	
	// Added by Digital Marketing Start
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
			message.setSubject( MimeUtility.encodeText(subject,"utf-8","B")); 
			
		} else {
			
			message.setSubject("");
			
		}

		String to = mailInfo.getTo();
		InternetAddress[] addrTo = new InternetAddress().parse(to);
		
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
	// Added by Digital Marketing End
	
	/**
	 * 2018/07/18 add by ShanYi
	 * HTML書式に送信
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
			message.setSubject( MimeUtility.encodeText(subject,"utf-8","B")); 
			
		} else {
			
			message.setSubject("");
			
		}

		String to = mailInfo.getTo();
		InternetAddress[] addrTo = new InternetAddress().parse(to);
		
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

		// 2018/08 add by Shan Start
		// 添附ファイルを追加
		if(!StringUtil.isBlank(fileNames)){
			for (String fileName : fileNames) {
				MimeBodyPart mbp2 = new MimeBodyPart();
				FileDataSource fds = new FileDataSource(fileName);
				mbp2.setDataHandler(new DataHandler(fds));
				mbp2.setFileName(MimeUtility.encodeWord(fds.getName()));
				multipart.addBodyPart(mbp2);
			}
		}
		// 2018/08 add by Shan End
		
		message.setContent(multipart);

		// Send the message
		Transport.send(message);
		
	}

}