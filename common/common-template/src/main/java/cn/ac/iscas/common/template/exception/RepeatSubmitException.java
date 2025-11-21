package cn.ac.iscas.common.template.exception;

/**
 *
 * @author zhuquanwen
 * @date 2019/5/27 22:24
 * 
 */
@SuppressWarnings("unused")
public class RepeatSubmitException extends BaseException {
    @Override
    public void setMsgDetail(String msgDetail) {
        super.setMsgDetail(msgDetail);
    }

    @Override
    public String getMsgDetail() {
        return super.getMsgDetail();
    }

    public RepeatSubmitException() {
        super();
    }

    public RepeatSubmitException(String message) {
        super(message);
    }

    public RepeatSubmitException(String message, String msgDetail) {
        super(message, msgDetail);
    }

    public RepeatSubmitException(String message, String msgDetail, Throwable e) {
        super(message, msgDetail, e);
    }

    public RepeatSubmitException(String message, Throwable cause) {
        super(message, cause);
    }

    public RepeatSubmitException(Throwable cause) {
        super(cause);
    }

    protected RepeatSubmitException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
