package cn.ac.iscas.common.minio.tools;

import io.minio.MinioClient;

/**
 * minio-client工具类
 * @author zhuquanwen

 * @date 2021/6/4 9:51
 
 */
public class MinioClientUtils {
    private MinioClientUtils() {}

    public static MinioClient getClient(String endpoint, String accessKey, String secretKey) {
        return MinioClient.builder()
                .endpoint(endpoint)
                .credentials(accessKey, secretKey)
                .build();
    }

}
