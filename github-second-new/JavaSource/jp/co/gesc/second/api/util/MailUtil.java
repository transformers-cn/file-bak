package jp.co.gesc.second.api.util;

import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Map;

import javax.servlet.ServletContext;

import freemarker.template.Configuration;
import freemarker.template.Template;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.FreeMarkerPropertyUtil;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.SendMail;

public class MailUtil {

    public static boolean sendMail(String mailTo, String titleKey, Map map, String templateName, ServletContext context)
            throws Exception {

        SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
        MailInfo mailInfo = new MailInfo();
        mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_HOST));
        mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_FROM));
        mailInfo.setSubject(MessagePropertyUtil.getInstance().getEncodeProperty(titleKey));
        mailInfo.setContent(getMailContent(map, templateName, context));
        mailInfo.setTo(mailTo);

        // メールアドレスに送信する
        if (mailInfo.getTo() != null && !"".equals(mailInfo.getTo())) {
            SendMail.sendMail(mailInfo);
            return true;
        }
        return false;

    }
    
    // add by ld 2018.02.24 SMART SECOND書類画像送信完了後メール送信  Start
    public static boolean sendMailForCc(String mailTo, String ccMail, String titleKey, Map map, String templateName, ServletContext context)
            throws Exception {

        SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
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
        Configuration cfg = new Configuration();
        Class cls = Class.forName("org.apache.struts.action.Action");
        cfg.setSettings(FreeMarkerPropertyUtil.getInstance().getProperties());
        cfg.setServletContextForTemplateLoading(context, "WEB-INF/templates");

        Template t = cfg.getTemplate(templateName);

        t.process(map, out);

        return out.toString();

    }
}
