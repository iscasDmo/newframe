package cn.ac.iscas.common.k8s.tools;

import cn.ac.iscas.common.template.exception.BaseRuntimeException;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.http.HttpClient;
import io.fabric8.kubernetes.client.http.HttpRequest;
import io.fabric8.kubernetes.client.http.HttpResponse;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * K8S自定义访问请求<br/>
 * 从KubernetesClient中获取OkHttpClient，然后访问集群
 *
 *
 * @author zhuquanwen

 * @date 2020/12/23 14:50

 */
@SuppressWarnings("unused")
public class K8sCustomUtils {
    private K8sCustomUtils() {}

    /**
     * GET请求
     * */
    public static String doGet(String url) throws IOException, InterruptedException {
        return getStrResult(url);
    }

    /**
     * POST请求
     * */
    public static String doPost(String url) throws IOException, InterruptedException {
        return getStrResult(url);
    }

    private static String getStrResult(String url) throws IOException, InterruptedException {
        KubernetesClient kc = K8sClient.getInstance();
        HttpClient httpClient = kc.getHttpClient();
        HttpRequest httpRequest = httpClient.newHttpRequestBuilder()
                .uri(url).build();
        CompletableFuture<HttpResponse<String>> responseFuture = httpClient.sendAsync(httpRequest, String.class);
        HttpResponse<String> response = null;
        try {
            response = responseFuture.get();
        } catch (ExecutionException e) {
            throw new BaseRuntimeException(e);
        }
        return response.bodyString();
    }
}
