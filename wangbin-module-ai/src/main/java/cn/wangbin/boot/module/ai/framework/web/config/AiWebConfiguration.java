package cn.wangbin.boot.module.ai.framework.web.config;

import cn.wangbin.boot.framework.swagger.config.WangbinSwaggerAutoConfiguration;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ai 模块的 web 组件的 Configuration
 *
 * @author w源码
 */
@Configuration(proxyBeanMethods = false)
public class AiWebConfiguration {

    /**
     * ai 模块的 API 分组
     */
    @Bean
    public GroupedOpenApi aiGroupedOpenApi() {
        return WangbinSwaggerAutoConfiguration.buildGroupedOpenApi("ai");
    }

}
