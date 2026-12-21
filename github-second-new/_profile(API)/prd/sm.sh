export SM_SMREGHOST_CLASSPATH=/apps/s002/lib/springbootlibs/smagentapi.jar:/apps/s002/lib/springbootlibs/cryptoj.jar:/apps/s002/lib/springbootlibs/smjavasdk2.jar:

prd01
export SM_SMREGHOST_CLASSPATH=/apps/s002/lib/springbootlibs/smagentapi.jar:/apps/s002/lib/springbootlibs/cryptoj.jar:/apps/s002/lib/springbootlibs/smjavasdk2.jar:
/opt/IBM/WebSphere/java_1.7_64/bin/java -Dcom.ca.siteminder.sdk.agentapi.enableDebug="true" -classpath $SM_SMREGHOST_CLASSPATH com.ca.siteminder.sdk.agentapi.SmRegHost -i 3.241.129.157 -hc prod_hostconf -hn api_prod_01_tr -u smartseconduser -p smartuser  -f /apps/s002/config/SECOND/SmHost.conf -cf ONLY -o
api_prod_01_tr
smartsecond_prod_01_agent


export SM_SMREGHOST_CLASSPATH=/apps/s002/lib/springbootlibs/smagentapi.jar:/apps/s002/lib/springbootlibs/cryptoj.jar:/apps/s002/lib/springbootlibs/smjavasdk2.jar:
/opt/IBM/WebSphere/java_1.7_64/bin/java -Dcom.ca.siteminder.sdk.agentapi.enableDebug="true" -classpath $SM_SMREGHOST_CLASSPATH com.ca.siteminder.sdk.agentapi.SmRegHost -i 3.241.129.157 -hc prod_hostconf -hn api_prod_02_tr -u smartseconduser -p smartuser  -f /apps/s002/config/SECOND/SmHost.conf -cf ONLY -o
api_prod_02_tr
smartsecond_prod_02_agent

policyserver="3.241.129.157,44441,44442,44443"
policyserver="3.241.133.117,44441,44442,44443"

3.241.129.157
3.241.133.117