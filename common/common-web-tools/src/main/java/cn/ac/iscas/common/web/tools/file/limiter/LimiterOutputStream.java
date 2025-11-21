package cn.ac.iscas.common.web.tools.file.limiter;

import java.io.IOException;
import java.io.OutputStream;

/**
 * 自己定义一个输出流继承OutputStream
 *
 * @author zhuquanwen
 * @date 2018/7/14 21:34
 * 
 */
public class LimiterOutputStream extends OutputStream {
    private final OutputStream os;
    private final BandWidthLimiter bandwidthLimiter;
    public LimiterOutputStream(OutputStream os, BandWidthLimiter bandwidthLimiter) {
        this.os = os;
        this.bandwidthLimiter = bandwidthLimiter;
    }
    @Override
    public void write(int b) throws IOException {
        if (bandwidthLimiter != null) {
            bandwidthLimiter.limitNextBytes();
        }
        this.os.write(b);
    }
    @SuppressWarnings("NullableProblems")
    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        if (bandwidthLimiter != null) {
            bandwidthLimiter.limitNextBytes(len);
        }
        this.os.write(b, off, len);
    }

}
