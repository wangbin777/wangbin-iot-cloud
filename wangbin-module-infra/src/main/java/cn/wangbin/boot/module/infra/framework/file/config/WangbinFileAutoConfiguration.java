package cn.wangbin.boot.module.infra.framework.file.config;

import cn.wangbin.boot.module.infra.framework.file.core.client.FileClientFactory;
import cn.wangbin.boot.module.infra.framework.file.core.client.FileClientFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 文件配置类
 *
 * @author w源码
 */
@Configuration(proxyBeanMethods = false)
public class WangbinFileAutoConfiguration {

    @Bean
    public FileClientFactory fileClientFactory() {
        return new FileClientFactoryImpl();
    }

}
