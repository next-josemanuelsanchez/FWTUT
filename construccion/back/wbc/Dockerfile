FROM registry.madrid.es/infraestructura/plcon/custom-images/wildfly26:11.0
USER root
ARG WAR_FILE=target/*.war
ARG WILDFLY_HOME=/opt/jboss/wildfly
ADD ${WAR_FILE} ${WILDFLY_HOME}/standalone/deployments/app.war
RUN chmod -R 755 /opt/jboss/wildfly/bin
# RUN chmod -R 777 /opt/jboss/wildfly/standalone/data
# RUN chmod -R 777 /opt/jboss/wildfly/standalone/log
RUN chmod -R 777 /opt/jboss/wildfly/standalone/


ENTRYPOINT ["/bin/bash", "-c", "./opt/jboss/wildfly/bin/standalone.sh -b 0.0.0.0 -c standalone-full.xml"]
