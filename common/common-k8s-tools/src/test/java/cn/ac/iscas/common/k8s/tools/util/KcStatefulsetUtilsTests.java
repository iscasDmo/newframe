package cn.ac.iscas.common.k8s.tools.util;

import cn.ac.iscas.common.k8s.tools.K8sClient;
import cn.ac.iscas.common.k8s.tools.exception.K8sClientException;
import cn.ac.iscas.common.k8s.tools.model.statefulset.KcStatefulset;
import io.fabric8.kubernetes.client.Config;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

/**
 *
 * @author zhuquanwen

 * @date 2020/03/22 14:24

 */
class KcStatefulsetUtilsTests {

    @BeforeEach
    void before() throws IOException {
        //初始化
        String configYAML = String.join("\n", Files.readAllLines(new File("D:\\ideaProjects\\cpaas-manager\\kube-config").toPath()));
        Config config = Config.fromKubeconfig(configYAML);
        config.setTrustCerts(true);
        K8sClient.setFabric8Config(config);
    }

    /**
     *
     * 获取所有Statefulset
     */
    @Test
    void getStatefulsets() throws K8sClientException {
        List<KcStatefulset> kcStatefulsets = KcStatefulsetUtils.getStatefulset("default");
        System.out.println(kcStatefulsets);
        Assertions.assertNotNull(kcStatefulsets);
    }

}
