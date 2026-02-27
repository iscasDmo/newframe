package an.ac.iscas.common.sms.tools.exception;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/24 10:16
 */
public class SmsException extends Exception {
    public SmsException() {
    }

    public SmsException(String message) {
        super(message);
    }

    public SmsException(String message, Throwable cause) {
        super(message, cause);
    }

    public SmsException(Throwable cause) {
        super(cause);
    }

    public SmsException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
