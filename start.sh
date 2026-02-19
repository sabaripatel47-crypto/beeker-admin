#! /bin/sh

java -jar ruoyi-admin.jar -XX:-OmitStackTraceInFastThrow --spring.profiles.active=${env} --server.port=${servicePort} -Djava.security.egd=file:/dev/./urandom