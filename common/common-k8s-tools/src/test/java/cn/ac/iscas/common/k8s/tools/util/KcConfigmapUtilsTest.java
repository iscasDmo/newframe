package cn.ac.iscas.common.k8s.tools.util;

import cn.ac.iscas.common.k8s.tools.K8sClient;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.file.Files;
import java.util.Map;

/**
 * KcConfigmapUtils Tester.
 *
 * @author <Authors name>

 * @since <pre>6月 10, 2021</pre>
 */
class KcConfigmapUtilsTest {

    @BeforeEach
    void before() throws Exception {
        //初始化
        String configYAML = String.join("\n", Files.readAllLines(new File("C:\\ideaProjects\\cpaas-manager\\kube-config").toPath()));
        io.fabric8.kubernetes.client.Config config = io.fabric8.kubernetes.client.Config.fromKubeconfig(configYAML);
        config.setTrustCerts(true);
        K8sClient.setFabric8Config(config);
    }

    /**
     * Method: getConfigMapData(String namespace, String name)
     */
    @Test
    void testGetConfigMapData() {
        Map<String, String> aDefault = KcConfigmapUtils.getConfigMapData("default", "rocketmq-config");
        System.out.println(aDefault);
        Assertions.assertNotNull(aDefault);
    }
} 
