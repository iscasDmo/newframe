package cn.ac.iscas.common.template.exception;

/**
 * 权限校验错误
 * @author zhuquanwen
 * @date 2018/10/26 17:54
 * 
 */
@SuppressWarnings(value = "unused")
public class AuthorizationRuntimeException extends BaseRuntimeException {
    public AuthorizationRuntimeException() {
    }

    public AuthorizationRuntimeException(String message) {
        super(message);
    }

    public AuthorizationRuntimeException(String message, String msgDetail) {
        super(message, msgDetail);
    }

    public AuthorizationRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }

    public AuthorizationRuntimeException(Throwable cause) {
        super(cause);
    }

    public AuthorizationRuntimeException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
