package cn.ac.iscas.common.template.exception;

/**
 *
 * @author zhuquanwen
 * @date 2018/9/5 15:39
 * 
 */
@SuppressWarnings("unused")
public class LoginException extends BaseException {
    public LoginException() {
    }

    public LoginException(String message) {
        super(message);
    }

    public LoginException(String message, String msgDetail) {
        super(message, msgDetail);
    }

    public LoginException(String message, Throwable cause) {
        super(message, cause);
    }

    public LoginException(Throwable cause) {
        super(cause);
    }

    public LoginException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
