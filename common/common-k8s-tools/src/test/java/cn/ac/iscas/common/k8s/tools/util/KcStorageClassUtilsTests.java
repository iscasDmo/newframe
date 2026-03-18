package cn.ac.iscas.common.k8s.tools.util;

import cn.ac.iscas.common.k8s.tools.K8sClient;
import cn.ac.iscas.common.k8s.tools.model.storageclass.KcStorageClass;
import io.kubernetes.client.openapi.ApiClient;
import io.kubernetes.client.util.Config;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

/**
 * storageclassUtils 测试
 *
 * @author zhuquanwen

 * @date 2021/3/15 11:09

 */
class KcStorageClassUtilsTests {

    @BeforeEach
    void apiClient() {
        ApiClient kubeApiClient = null;
        try {
            kubeApiClient = Config.fromConfig("C:\\ideaProjects\\cpaas-manager\\kube-config");
        } catch (IOException e) {
            e.printStackTrace();
        }
        kubeApiClient.setConnectTimeout(1800000);
        kubeApiClient.setReadTimeout(1800000);
        kubeApiClient.setWriteTimeout(1800000);
        io.kubernetes.client.openapi.Configuration.setDefaultApiClient(kubeApiClient);
    }

    @BeforeEach
    void before() throws IOException {
        //初始化
        String configYAML = String.join("\n", Files.readAllLines(new File("C:\\ideaProjects\\cpaas-manager\\kube-config").toPath()));
        io.fabric8.kubernetes.client.Config config = io.fabric8.kubernetes.client.Config.fromKubeconfig(configYAML);
        config.setTrustCerts(true);
        K8sClient.setFabric8Config(config);

    }


    @Test
    void testListAll() {
        List<KcStorageClass> kcStorageClasses = KcStorageClassUtils.listAll();
        Assertions.assertNotNull(kcStorageClasses);
    }


}
