package cn.ac.iscas.common.k8s.tools.util;

import cn.ac.iscas.common.k8s.tools.K8sClient;
import cn.ac.iscas.common.k8s.tools.model.secret.KcSecret;
import io.fabric8.kubernetes.client.Config;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.text.ParseException;
import java.util.List;

/**
 *
 * @author zhuquanwen

 * @date 2021/2/18 16:06
 
 */
class KcSecretUtilsTests {
    @BeforeEach
    void before() throws IOException {
        //初始化
        String configYAML = String.join("\n", Files.readAllLines(new File("C:\\ideaProjects\\cpaas-manager\\kube-config").toPath()));
        Config config = Config.fromKubeconfig(configYAML);
        config.setTrustCerts(true);
        K8sClient.setFabric8Config(config);
    }

    @Test
    void testList() throws ParseException, UnsupportedEncodingException {
        List<KcSecret> kcSecrets = KcSecretUtils.getSecrets("default");
        kcSecrets.forEach(System.out::println);
        Assertions.assertNotNull(kcSecrets);
    }
}
