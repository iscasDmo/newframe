FROM 172.16.10.160:88/library/java-alpine:21
LABEL maintainer=biz
ADD biz-0.0.1-SNAPSHOT.jar app.jar
ENV TimeZone=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TimeZone /etc/localtime && echo $TimeZone > /etc/timezone
EXPOSE 7901
ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "-XX:+UseZGC", "--add-opens=java.base/java.lang=ALL-UNNAMED", "--add-opens=java.base/java.lang.reflect=ALL-UNNAMED", "--add-opens=java.sql/java.sql=ALL-UNNAMED",  "app.jar"]

