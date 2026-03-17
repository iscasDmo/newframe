package cn.ac.iscas.common.minio.exception;

/**
 *
 * @author zhuquanwen

 * @date 2021/6/4 17:11
 
 */
public class MinioServiceException extends Exception {
    public MinioServiceException() {
        super();
    }

    public MinioServiceException(String message) {
        super(message);
    }

    public MinioServiceException(String message, Throwable cause) {
        super(message, cause);
    }

    public MinioServiceException(Throwable cause) {
        super(cause);
    }
}
