package cn.ac.iscas.common.web.autoconfigure.cors;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;


/**
 * @author zhuquanwen
 */
@ConfigurationProperties(prefix = "iscas.cors")
@Data
@NoArgsConstructor
public class CorsProps {
    /**允许的跨域源*/
    private String allowedOriginPatterns = "*";
    /**是否允许携带 Cookie（true 时 allowedOriginPatterns 不能为 *，需指定具体源）*/
    private String allowedCredentials = "false";
    /**允许的请求方法*/
    private String allowedMethods = "POST, GET, PUT, DELETE, OPTIONS";
    /**允许的请求头（* 表示所有）*/
    private String allowedHeaders = "Content-Type, Data-Type, Access-Control-Allow-Headers, Authorization, X-Requested-With, Accept, DataType, responseType";
    /**允许的响应头*/
    private String allowedExposedHeaders = "content-disposition, x-traceId-header";
    /**预检请求缓存时间（秒），避免频繁发 OPTIONS 请求*/
    private String maxAge = "3600";
}
