<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<logic:notEmpty name="errors">
<div id="obj_valitation_error">
		<table border="0" cellpadding="0" cellspacing="0" >
			<logic:iterate id="error" name="errors">
				<TR> 
					<TD class="f12" align="left">
						<B><FONT color="RED"><bean:write name="error"/></FONT></B>
					</TD>
				</TR>
			</logic:iterate>
		</table>
</div>
</logic:notEmpty>
