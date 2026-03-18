package cn.ac.iscas.common.k8s.tools.util;

import cn.ac.iscas.common.k8s.tools.K8sClient;
import cn.ac.iscas.common.k8s.tools.cfg.K8sConfig;
import cn.ac.iscas.common.k8s.tools.exception.K8sClientException;
import cn.ac.iscas.common.k8s.tools.model.node.KcNode;
import cn.ac.iscas.common.k8s.tools.model.node.KcNodeBaseInfoTaint;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 *
 * @author zhuquanwen

 * @date 2019/12/2 14:24

 */
class KcNodeUtilsTests {

    @BeforeEach
    void before() {
        //初始化
        K8sConfig k8sConfig = new K8sConfig();
        k8sConfig.setApiServerPath("https://192.168.100.94:6443")
                .setCaPath("C:\\Users\\Administrator\\Desktop\\ca.crt")
                .setToken("eyJhbGciOiJSUzI1NiIsImtpZCI6IiJ9.eyJpc3MiOiJrdWJlcm5ldGVzL3NlcnZpY2VhY2NvdW50Iiwia3ViZXJuZXRlcy5pby9zZXJ2aWNlYWNjb3VudC9uYW1lc3BhY2UiOiJkZWZhdWx0Iiwia3ViZXJuZXRlcy5pby9zZXJ2aWNlYWNjb3VudC9zZWNyZXQubmFtZSI6ImNsdXN0ZXItYWRtaW4tZGFzaGJvYXJkLXNhLXRva2VuLXhzcWo4Iiwia3ViZXJuZXRlcy5pby9zZXJ2aWNlYWNjb3VudC9zZXJ2aWNlLWFjY291bnQubmFtZSI6ImNsdXN0ZXItYWRtaW4tZGFzaGJvYXJkLXNhIiwia3ViZXJuZXRlcy5pby9zZXJ2aWNlYWNjb3VudC9zZXJ2aWNlLWFjY291bnQudWlkIjoiMTE1MzMzYTYtMjY2Mi00NmQyLTkxMDItMDI5N2Q2YmIyMzBlIiwic3ViIjoic3lzdGVtOnNlcnZpY2VhY2NvdW50OmRlZmF1bHQ6Y2x1c3Rlci1hZG1pbi1kYXNoYm9hcmQtc2EifQ.syjMBQAQYVlR50m2cNKb-eOPIBZbop2bhw1fT4limqJv_JvIZgqwnH4kD1yFMGmUn39XIdwEfAY5r2PCky99YbJ-JkMdnAm-A_9nNoU1-muK2c28oks07UZI2KZf_lTjlwbNAm-6CEb3rgozSCLhHvqlQka_cxHUa4xqWH2D7BCWZj-n1uYQkjdEezi-jyM-OEiP5RKScElvEBb2UbQWQnLVcJMpryEqFKwCrPbTI3Cz0J2i67R4ffYMG22app4Ucl3QthVWlt8I89F2P-J_7PT0L1LvZUf3wAn34YE722Po_E328gC35mS9sHgC-AqwdfejcEq3I1srKWrKcbtGEQ");
        K8sClient.setConfig(k8sConfig);
    }

    /**
     *
     * 获取所有Nodes
     */
    @Test
    void getNodes() throws K8sClientException {
        List<KcNode> nodes = KcNodeUtils.getNodes();
        System.out.println(nodes);
        Assertions.assertNotNull(nodes);
    }

    /**
     *
     * 编辑某个节点的污点
     */
    @Test
    void editTaint() throws K8sClientException {
        KcNodeBaseInfoTaint kcTaint = new KcNodeBaseInfoTaint();
        kcTaint.setKey("node-role.kubernetes.io/master")
                .setValue(null)
                .setEffect("NoSchedule");
        KcNodeUtils.editTaint("master", kcTaint);
        Assertions.assertTrue(true);
    }

    /**
     *
     * 在某个节点新增污点
     */
    @Test
    void addTaint() throws K8sClientException {
        KcNodeBaseInfoTaint kcTaint = new KcNodeBaseInfoTaint();
        kcTaint.setKey("efg")
                .setValue("wegwe")
                .setEffect("NoSchedule");
        KcNodeUtils.addTaint("node3", kcTaint);
        Assertions.assertTrue(true);
    }

    /**
     *
     * 在某个节点删除污点
     */
    @Test
    void deleteTaint() throws K8sClientException {
        KcNodeUtils.deleteTaint("node3", "efg");
        Assertions.assertTrue(true);
    }

    /**
     *
     * 判断某个节点是否存在
     */
    @Test
    void exsistsTaint() {
        boolean master = KcNodeUtils.checkNodeExsits("master1");
        System.out.println(master);
        Assertions.assertTrue(master);
    }

    /**
     *
     * 为某个节点新增label
     */
    @Test
    void addLabel() throws K8sClientException {
        KcNodeUtils.addLabel("node3", new String[]{"aaa", "bbb"});
        Assertions.assertTrue(true);
    }

    /**
     *
     * 为某个节点编辑label
     */
    @Test
    void editLabel() throws K8sClientException {
        KcNodeUtils.editLabel("node3", new String[]{"aaa", "ccc"});
        Assertions.assertTrue(true);
    }

    /**
     *
     * 为某个节点删除label
     */
    @Test
    void deleteLabel() throws K8sClientException {
        KcNodeUtils.deleteLabel("node3", "aaa");
        Assertions.assertTrue(true);
    }

    /**
     *
     * 为某个节点新增annotation
     */
    @Test
    void addAnnotation() throws K8sClientException {
        KcNodeUtils.addAnnotation("node3", new String[]{"aaa", "bbb"});
        Assertions.assertTrue(true);
    }

    /**
     *
     * 为某个节点编辑annotation
     */
    @Test
    void editAnnotation() throws K8sClientException {
        KcNodeUtils.editAnnotation("node3", new String[]{"aaa", "ccc"});
        Assertions.assertTrue(true);
    }

    /**
     *
     * 为某个节点删除annotation
     */
    @Test
    void deleteAnnotation() throws K8sClientException {
        KcNodeUtils.deleteAnnotation("node3", "aaa");
        Assertions.assertTrue(true);
    }
}
