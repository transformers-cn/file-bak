package jp.co.smfl.second.util;

import java.io.StringWriter;
import java.util.Map;

import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.servlet.ServletContext;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.FreeMarkerPropertyUtil;
import jp.co.smfl.base.util.MailInfo;
import jp.co.smfl.base.util.MailPropertyUtil;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.SendMail;

public class MailUtil {
	
	public static boolean sendMail(String mailTo, String titleKey, Map map, String templateName, ServletContext context)
            throws Exception {

        MailInfo mailInfo = new MailInfo();
        mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_HOST));
        mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_FROM));
        mailInfo.setSubject(MessagePropertyUtil.getInstance().getEncodeProperty(titleKey));
        mailInfo.setContent(getMailContent(map, templateName, context));
        mailInfo.setTo(mailTo);

        // メールアドレスに送信する
        if (mailInfo.getTo() != null && !"".equals(mailInfo.getTo())) {
//            SendMail.sendMail(mailInfo);
            return true;
        }
        return false;

    }
    
    // add by ld 2018.02.24 SMART SECOND書類画像送信完了後メール送信  Start
    public static boolean sendMailForCc(String mailTo, String ccMail, String titleKey, Map map, String templateName, ServletContext context)
            throws Exception {

        MailInfo mailInfo = new MailInfo();
        mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_HOST));
        mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_FROM));
        mailInfo.setSubject(MessagePropertyUtil.getInstance().getEncodeProperty(titleKey));
        mailInfo.setContent(getMailContent(map, templateName, context));
        mailInfo.setTo(mailTo);
        mailInfo.setCc(ccMail);

        // メールアドレスに送信する
        if (mailInfo.getTo() != null && !"".equals(mailInfo.getTo())) {
            SendMail.sendMail(mailInfo);
            return true;
        }
        return false;
    }
    // add by ld 2018.02.24 SMART SECOND書類画像送信完了後メール送信  End

    private static String getMailContent(Map map, String templateName, ServletContext context) throws Exception {
        StringWriter out = new StringWriter();
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_34);
        cfg.setSettings(FreeMarkerPropertyUtil.getInstance().getProperties());
        cfg.setClassLoaderForTemplateLoading(Thread.currentThread().getContextClassLoader(), "/templates/");

        Template t = cfg.getTemplate(templateName);

        t.process(map, out);

        return out.toString();

    }
}
