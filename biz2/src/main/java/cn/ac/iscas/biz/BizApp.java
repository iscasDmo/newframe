package cn.ac.iscas.biz;

import cn.ac.iscas.common.mybatis.config.enable.EnableMapWrapperFactory;
import cn.ac.iscas.common.mybatis.mapwrapper.MapWrapperType;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.util.StopWatch;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/11/19 17:50
 */
@SpringBootApplication(scanBasePackages = {"cn.ac.iscas"})
@MapperScan("cn.ac.iscas.**.mapper")
@EnableMapWrapperFactory(type = MapWrapperType.LOWERCASE)
@EnableCaching
@EnableScheduling
//@EnableQuartz
public class BizApp extends SpringBootServletInitializer {

    static void main(String[] args) {
        StopWatch stopWatch = new StopWatch("appStart");
        stopWatch.start();
        SpringApplication springApplication = new SpringApplication(BizApp.class);
        springApplication.run(args);
        stopWatch.stop();
        afterStartSetting(stopWatch);
    }

    /**
     * 重写configure
     *
     * @param builder builder
     * @return SpringApplicationBuilder
     */
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        StopWatch stopWatch = new StopWatch("appStart");
        stopWatch.start();
        SpringApplicationBuilder sources = builder.sources(BizApp.class);
        stopWatch.stop();
        afterStartSetting(stopWatch);
        return sources;
    }

    /**
     * 启动后的一些处理
     * */
    private static void afterStartSetting(StopWatch stopWatch) {
//        Environment env = SpringUtils.getBean(Environment.class);
//        String serverPort = env.getProperty("server.port");
//        String contextPath = env.getProperty("server.servlet.context-path");
//        log.info(">>>>>>>>>>>>服务已启动，启动耗时：{}秒,进程号:[{}],端口号:[{}]<<<<<<<<<<<<", stopWatch.getTotalTimeSeconds(), RuntimeUtils.getCurrentPid(), serverPort);
//        try {
//            InetAddress localHost = Inet4Address.getLocalHost();
//            String hostAddress = localHost.getHostAddress();
//            log.info(">>>>>>>>>>>>服务访问地址:http://{}:{}{}<<<<<<<<<<<<", hostAddress, serverPort, contextPath);
//            log.info(">>>>>>>>>>>>springdoc地址1:http://{}:{}{}/swagger.html<<<<<<<<<<<<", hostAddress, serverPort, contextPath);
//            log.info(">>>>>>>>>>>>springdoc地址2:http://{}:{}{}/doc.html<<<<<<<<<<<<", hostAddress, serverPort, contextPath);
//        } catch (UnknownHostException e) {
//            log.warn("获取本机IP出错", e);
//        }
//        try (OutputStream os = new FileOutputStream("newframe.pid")) {
//            IoUtil.writeUtf8(os, true, RuntimeUtils.getCurrentPid());
//        } catch (IOException e) {
//            throw Exceptions.runtimeException(e);
//        }
    }
}
