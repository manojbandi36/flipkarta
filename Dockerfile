From ubuntu:latest
RUN apt-get update
RUN apt-get install openjdk-21-jdk -y
ADD apache-tomcat-10.1.63.tar.gz /root
COPY /target/flipkarta.war /root/apache-tomcat-10.1.63/webapps
ENTRYPOINT sh /root/apache-tomcat-10.1.63/bin/startup.sh && bash
