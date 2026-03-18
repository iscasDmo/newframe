package cn.ac.iscas.common.aspose.exception;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/3/17 16:28
 */

public class AsposeRuntimeException extends RuntimeException {
    public AsposeRuntimeException() {
        super();
    }

    public AsposeRuntimeException(String message) {
        super(message);
    }

    public AsposeRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }

    public AsposeRuntimeException(Throwable cause) {
        super(cause);
    }
}
