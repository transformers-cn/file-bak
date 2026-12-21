export SM_SMREGHOST_CLASSPATH=/apps/s002/lib/springbootlibs/smagentapi.jar:/apps/s002/lib/springbootlibs/cryptoj.jar:/apps/s002/lib/springbootlibs/smjavasdk2.jar:
/opt/IBM/WebSphere/java_1.7_64/bin/java -Dcom.ca.siteminder.sdk.agentapi.enableDebug="true" -classpath $SM_SMREGHOST_CLASSPATH com.ca.siteminder.sdk.agentapi.SmRegHost -i 3.241.133.123 -hc devstg_hostconf -hn api_dev_01_tr -u smartseconduser -p CSC_00csc -f /apps/s002/config/SECOND/SmHost.conf -cf ONLY -o
api_dev_01_tr
smartsecond_dev_01_agent