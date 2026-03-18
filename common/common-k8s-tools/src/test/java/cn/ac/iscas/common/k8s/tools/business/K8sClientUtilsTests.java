package cn.ac.iscas.common.k8s.tools.business;

import cn.ac.iscas.common.k8s.tools.exception.K8sClientException;
import cn.ac.iscas.common.k8s.tools.model.deployment.KcDeployment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 *
 * @author zhuquanwen

 * @date 2019/12/15 10:40

 */
class K8sClientUtilsTests {
    @BeforeEach
    void before() {
        K8sClientUtils.initClient();
    }

    /**
     * 测试删除deployment
     * */
    @Test
    void delete() {
        K8sClientUtils.stopServer("thisisatest");
        Assertions.assertTrue(true);
    }

    /**
     * 测试创建deployment
     * */
    @Test
    void start() throws K8sClientException {
        K8sClientUtils.startDeployment("thisisatest", "172.16.10.80:80/helloworld:0.0.4", 8080, 30, null);
        Assertions.assertTrue(true);
    }

    /**
     * 测试获取deployment
     * */
    @Test
    void get() throws K8sClientException {
        List<KcDeployment> servers = K8sClientUtils.getServers();
        System.out.println(servers);
        Assertions.assertNotNull(servers);
    }
}
