package cn.wangbin.boot.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目的启动类
 * @author 芋道源码
 */
@SuppressWarnings("SpringComponentScan") // 忽略 IDEA 无法识别 ${wangbin.info.base-package}
@SpringBootApplication(scanBasePackages = {"${wangbin.info.base-package}.server", "${wangbin.info.base-package}.module"})
public class WangbinServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(WangbinServerApplication.class, args);
//        new SpringApplicationBuilder(WangbinServerApplication.class)
//                .applicationStartup(new BufferingApplicationStartup(20480))
//                .run(args);

    }

}
