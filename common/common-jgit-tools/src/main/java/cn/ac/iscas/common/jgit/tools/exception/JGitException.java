package cn.ac.iscas.common.jgit.tools.exception;

/**
 *
 * @author zhuquanwen

 * @date 2021/11/24 10:29

 */
public class JGitException extends Exception {
    public JGitException() {
        super();
    }

    public JGitException(String message) {
        super(message);
    }

    public JGitException(String message, Throwable cause) {
        super(message, cause);
    }

    public JGitException(Throwable cause) {
        super(cause);
    }
}
