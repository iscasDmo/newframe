package cn.ac.iscas.common.web.controller.common;


import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.web.util.SpringUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zhuquanwen
 */
@SuppressWarnings({"unused", "rawtypes"})
@RestController
@Tag(name = "全局异常处理")
public class ErrorPageController {
    @Value("${spring.servlet.multipart.max-file-size:10485760000}")
    private String maxFileSize;

    @RequestMapping(value = "/401", produces = {MediaType.APPLICATION_JSON_VALUE}, method = {RequestMethod.GET, RequestMethod.OPTIONS})
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseEntity to401() {
        return new ResponseEntity(401, "未登录");
    }

    @RequestMapping(value = "/403", produces = {MediaType.APPLICATION_JSON_VALUE}, method = {RequestMethod.GET, RequestMethod.OPTIONS})
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ResponseEntity to403() {
        return new ResponseEntity(403, "没有权限");
    }

    @RequestMapping(value = "/404", produces = {MediaType.APPLICATION_JSON_VALUE}, method = {RequestMethod.GET, RequestMethod.OPTIONS})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity to404() {
        return new ResponseEntity(404, "找不到资源");
    }

    @RequestMapping(value = "/502", produces = {MediaType.APPLICATION_JSON_VALUE}, method = {RequestMethod.GET, RequestMethod.OPTIONS})
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    public ResponseEntity to502() {
        return new ResponseEntity(502, "网关错误");
    }

    @RequestMapping(value = "/400", produces = {MediaType.APPLICATION_JSON_VALUE}, method = {RequestMethod.GET, RequestMethod.OPTIONS})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity to400() {
        return new ResponseEntity(400, "请求无效");
    }

    @RequestMapping(value = "/500", produces = {MediaType.APPLICATION_JSON_VALUE}, method = {RequestMethod.GET, RequestMethod.OPTIONS})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity to500() throws Throwable {
        HttpServletRequest request = SpringUtils.getRequest();
        Object attribute = request.getAttribute("jakarta.servlet.error.exception");
//        //如果是文件太大了异常 抛处错误给前台
//        if (attribute instanceof IllegalStateException) {
//            IllegalStateException exception = (IllegalStateException) attribute;
//            Throwable cause = exception.getCause();
//            //TODO 这里耦合的Undertow的包，如果以后替为tomcat这段要删除或作其他处理
//            if (cause != null && cause.getClass().getName().equals("io.undertow.server.handlers.form.MultiPartParserDefinition$FileTooLargeException")) {
//                throw Exceptions.baseException("文件大小超过限制，最大限制" + maxFileSize, ((Exception) attribute).getMessage());
//            }
//        } else if (attribute instanceof AuthenticationRuntimeException) {
//            throw (AuthenticationRuntimeException) attribute;
//        }
        throw (Throwable) attribute;
    }

}
