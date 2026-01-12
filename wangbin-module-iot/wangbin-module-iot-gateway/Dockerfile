# 使用官方的OpenJDK 17镜像作为基础镜像
FROM eclipse-temurin:21-jre

# 设置工作目录
WORKDIR /app

# 复制构建好的JAR文件到容器中
COPY target/wangbin-module-iot-gateway.jar app.jar

# 暴露端口
# MQTT端口
EXPOSE 1883
# HTTP端口
EXPOSE 58080

# 设置环境变量
ENV SPRING_PROFILES_ACTIVE=prod

# 运行JAR文件
ENTRYPOINT ["java", "-jar", "app.jar"]