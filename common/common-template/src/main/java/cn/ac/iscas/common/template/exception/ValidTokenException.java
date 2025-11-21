package cn.ac.iscas.common.template.exception;

/**
 * 不支持的Token异常
 *
 * @author zhuquanwen
 * @date 2018/7/16 22:21
 * 
 */
@SuppressWarnings("unused")
public class ValidTokenException extends BaseException {
    public ValidTokenException() {
        super();
    }

    public ValidTokenException(String message) {
        super(message);
    }

    public ValidTokenException(String message, String msgDetail) {
        super(message, msgDetail);
    }

    public ValidTokenException(String message, String msgDetail, Throwable e) {
        super(message, msgDetail, e);
    }

    public ValidTokenException(String message, Throwable cause) {
        super(message, cause);
    }

    public ValidTokenException(Throwable cause) {
        super(cause);
    }

    protected ValidTokenException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
