package cn.ac.iscas.common.clamav.tools.exception;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/8/7 9:56
 */
public class ClamAVClientException extends Exception {
    public ClamAVClientException() {
    }

    public ClamAVClientException(String message) {
        super(message);
    }

    public ClamAVClientException(String message, Throwable cause) {
        super(message, cause);
    }

    public ClamAVClientException(Throwable cause) {
        super(cause);
    }

    public ClamAVClientException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
