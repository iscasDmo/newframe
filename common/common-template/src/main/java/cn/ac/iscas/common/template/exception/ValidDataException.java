package cn.ac.iscas.common.template.exception;

/**
 *
 * @author zhuquanwen
 * @date 2018/9/6 19:13
 * 
 */
public class ValidDataException extends BaseException {
    public ValidDataException() {
    }

    public ValidDataException(String message) {
        super(message);
    }

    public ValidDataException(String message, String msgDetail) {
        super(message, msgDetail);
    }

    public ValidDataException(String message, Throwable cause) {
        super(message, cause);
    }

    public ValidDataException(Throwable cause) {
        super(cause);
    }

    public ValidDataException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
