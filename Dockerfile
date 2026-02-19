#FROM registry.cn-hangzhou.aliyuncs.com/synapse-zz/docker-base:v1
FROM openjdk:8u92-jdk-alpine
#FROM java:8-jdk-alpine

ENV TZ=Asia/Shanghai

RUN apk add --no-cache tzdata && \
    ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime && \
    echo "Asia/Shanghai" > /etc/timezone

#RUN /bin/cp /usr/share/zoneinfo/Asia/Shanghai /etc/localtime \&& echo 'Asia/Shanghai' >/etc/timezone

WORKDIR /opt/

COPY start.sh ruoyi-admin/target/*.jar /opt/

#RUN apk add --update ttf-dejavu fontconfig

RUN chmod +x start.sh

CMD ["./start.sh"]