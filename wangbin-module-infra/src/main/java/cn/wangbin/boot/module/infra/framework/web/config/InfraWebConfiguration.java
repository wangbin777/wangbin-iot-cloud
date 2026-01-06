package cn.wangbin.boot.module.infra.framework.web.config;

import cn.wangbin.boot.framework.swagger.config.WangbinSwaggerAutoConfiguration;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * infra 模块的 web 组件的 Configuration
 *
 * @author w源码
 */
@Configuration(proxyBeanMethods = false)
public class InfraWebConfiguration {

    /**
     * infra 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi infraGroupedOpenApi() {
        return WangbinSwaggerAutoConfiguration.buildGroupedOpenApi("infra");
    }

}
