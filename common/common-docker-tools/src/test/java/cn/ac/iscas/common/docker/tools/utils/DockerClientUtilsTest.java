package cn.ac.iscas.common.docker.tools.utils;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.CreateContainerResponse;
import com.github.dockerjava.api.model.AccessMode;
import com.github.dockerjava.api.model.Container;
import cn.ac.iscas.common.docker.tools.model.CreateContainerReq;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author zhuquanwen

 * @date 2021/9/14 16:25

 */
class DockerClientUtilsTest {
    private DockerClient dockerClient = null;

    @BeforeEach
    void init() throws URISyntaxException {
        dockerClient = DockerClientUtils.connectDocker("tcp://172.16.10.163:2375");
    }

    /**
     * 测试获取连接
     */
    @Test
    void testDockerClient() throws URISyntaxException {
        DockerClient client = DockerClientUtils.connectDocker("tcp://172.16.10.163:2375", "1.40");
        Assertions.assertNotNull(client);
    }

    /**
     * 测试创建容器
     */
    @Test
    void testCreateDocker() {
        CreateContainerResponse containerRes = DockerClientUtils.createContainer(dockerClient,
                new CreateContainerReq()
                        .setImageName("nginx:latest")
                        .setPorts(Arrays.asList(new CreateContainerReq.Port().setBindPort(8080).setExposedPort(80)))
                        .setContainerName("nginx-test")
                        .setEnvs(Arrays.asList("key1=val1", "key2=val2"))
                .setBindVolumes(Arrays.asList(new CreateContainerReq.BindVolume().setBind("/tmp").setVol("/tmp").setAccessMode(AccessMode.DEFAULT)))
        );
        System.out.println(containerRes);
        Assertions.assertNotNull(containerRes);
    }

    /**
     * 测试启动容器
     */
    @Test
    void testStartDocker() {
        DockerClientUtils.startContainer(dockerClient, "a1dddcde0097");
        Assertions.assertTrue(true);
    }

    /**
     * 测试停止容器
     */
    @Test
    void testStopDocker() {
        DockerClientUtils.stopContainer(dockerClient, "a1dddcde0097");
        Assertions.assertTrue(true);
    }

    /**
     * 测试删除容器
     */
    @Test
    void testRemoveDocker() {
        DockerClientUtils.removeContainer(dockerClient, "a1dddcde0097");
        Assertions.assertTrue(true);
    }

    /**
     * 测试运行容器
     */
    @Test
    void testRunDocker() {
        CreateContainerReq createContainerReq = new CreateContainerReq()
                .setImageName("nginx:latest")
                .setPorts(Arrays.asList(new CreateContainerReq.Port().setBindPort(8080).setExposedPort(80)))
                .setContainerName("nginx-test")
                .setEnvs(Arrays.asList("key1=val1", "key2=val2"))
                .setBindVolumes(Collections.singletonList(new CreateContainerReq.BindVolume().setBind("/tmp").setVol("/tmp").setAccessMode(AccessMode.DEFAULT)));
        DockerClientUtils.runContainer(dockerClient, createContainerReq );
        Assertions.assertTrue(true);
    }

    /**
     * 测试查询容器信息
     */
    @Test
    void testListDocker() {
        List<Container> containers = DockerClientUtils.listContainer(dockerClient);
        System.out.println(containers);
        Assertions.assertNotNull(containers);
    }

    /**
     * 测试创建镜像
     * */
    @Test
    void testBuildImage() {
        DockerClientUtils.buildImage(dockerClient, new File("D:/文档资料/_部署安装/离线安装k8s/17、部署cpaas-manager/前后台打镜像/20210402/frontend"),
                "test", "0.0.2");
        Assertions.assertTrue(true);
    }

}