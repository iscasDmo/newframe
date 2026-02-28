package cn.ac.iscas.common.clamav.tools;

import cn.ac.iscas.common.clamav.tools.exception.ClamAVClientException;
import fi.solita.clamav.ClamAVClient;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/8/7 9:38
 */
public class ClamAVUtils {
    private static ClamAVClient clamAVClient;

    private ClamAVUtils() {
    }

    /**
     * 初始化
     *
     * @param ipAddress 服务ip
     * @param port      服务端口
     * @param timeout   超时时间(毫秒)
     * @date 2024/8/7
     */
    public static void init(String ipAddress, int port, int timeout) {
        clamAVClient = new ClamAVClient(ipAddress, port, timeout);
    }

    /**
     * 测试与服务的连通
     * @since jdk1.8
     * @date 2024/8/7
     * @return boolean
     */
    public static boolean ping() throws IOException {
        return clamAVClient.ping();
    }

    /**
     * 扫描
     * @since jdk1.8
     * @date 2024/8/7
     * @param is 输入流
     * @return cn.ac.iscas.common.clamav.tools.ClamAVResEnum
     */
    public static ClamAVResEnum scan(InputStream is) throws ClamAVClientException, IOException {
        byte[] scan = clamAVClient.scan(is);
        String res = new String(scan, StandardCharsets.UTF_8);
        for (ClamAVResEnum value : ClamAVResEnum.values()) {
            if (value.getCode().equals(res)) {
                return value;
            }
        }
        throw new ClamAVClientException("未获取到所需的扫描的结果,响应内容为:" + res);
    }

    /**
     * 扫描
     * @since jdk1.8
     * @date 2024/8/7
     * @param bytes 文件的字节数组
     * @return cn.ac.iscas.common.clamav.tools.ClamAVResEnum
     */
    public static ClamAVResEnum scan(byte[] bytes) throws ClamAVClientException, IOException {
        ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
        return scan(bais);
    }

}
