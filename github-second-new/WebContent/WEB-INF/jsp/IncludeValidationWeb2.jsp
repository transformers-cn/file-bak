<%@ page contentType="text/html;charset=Windows-31J" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix="logic" %>
<logic:notEmpty name="errors">
<div id="obj_valitation_error">
	<div class="GEFSTitleSpacer">
		<table width="100%" height="0" border="0" cellpadding="0" cellspacing="0"></table>
	</div>
	<div style="position:relative; left:0px; width:590px; z-index:3; height: 23px;">
		<TABLE cellpadding="3" cellspacing="3">			
			<logic:iterate id="error" name="errors">
				<TR> 
					<TD class="f12">
						<B><FONT color="BLUE"><bean:write name="error"/></FONT></B>
					</TD>
				</TR> 
			</logic:iterate>
		</TABLE>	
	</div>
</div>
</logic:notEmpty>
	