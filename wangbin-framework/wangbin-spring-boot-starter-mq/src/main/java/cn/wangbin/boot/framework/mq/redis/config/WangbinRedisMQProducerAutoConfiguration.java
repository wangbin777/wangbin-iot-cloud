package cn.wangbin.boot.framework.mq.redis.config;

import cn.wangbin.boot.framework.mq.redis.core.RedisMQTemplate;
import cn.wangbin.boot.framework.mq.redis.core.interceptor.RedisMessageInterceptor;
import cn.wangbin.boot.framework.redis.config.WangbinRedisAutoConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;

/**
 * Redis 消息队列 Producer 配置类
 *
 * @author w源码
 */
@Slf4j
@AutoConfiguration(after = WangbinRedisAutoConfiguration.class)
public class WangbinRedisMQProducerAutoConfiguration {

    @Bean
    public RedisMQTemplate redisMQTemplate(StringRedisTemplate redisTemplate,
                                           List<RedisMessageInterceptor> interceptors) {
        RedisMQTemplate redisMQTemplate = new RedisMQTemplate(redisTemplate);
        // 添加拦截器
        interceptors.forEach(redisMQTemplate::addInterceptor);
        return redisMQTemplate;
    }

}
