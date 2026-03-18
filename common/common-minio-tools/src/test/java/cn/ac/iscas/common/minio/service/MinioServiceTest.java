package cn.ac.iscas.common.minio.service;

import io.minio.errors.*;

import java.io.*;

import cn.ac.iscas.common.minio.exception.MinioServiceException;
import io.minio.Result;
import io.minio.StatObjectResponse;

import io.minio.http.Method;
import io.minio.messages.Bucket;
import io.minio.messages.Item;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author zhuquanwen

 * @date 2021/6/4 17:20

 */
class MinioServiceTest {
    private MinioService minioService;

    @BeforeEach
    void before() {
        minioService = new MinioService();
        minioService.init("http://127.0.0.1:9000", "minioadmin", "minioadmin");
    }

    /**
     * 判断存储桶是否存在
     */
    @Test
    void testExsitsBucket() throws MinioServiceException {
        boolean exists = minioService.bucketExists("aaa");
        Assertions.assertFalse(exists);
    }

    /**
     * 创建存储桶
     */
    @Test
    void makeBucket() throws MinioServiceException {
        boolean exists = minioService.bucketExists("my-bucket");
        if (exists) {
            try {
                minioService.makeBucket("my-bucket");
            } catch (Exception e) {
                Assertions.assertTrue(e instanceof MinioServiceException);
            }
        } else {
            minioService.makeBucket("my-bucket");
        }
        Assertions.assertTrue(true);
    }

    /**
     * 测试列出所有存储桶
     */
    @Test
    void listBuckets() throws MinioServiceException {
        List<Bucket> buckets = minioService.listBuckets();
        Optional.ofNullable(buckets)
                .ifPresent(list -> list.forEach(System.out::println));
        Assertions.assertNotNull(buckets);
    }

    /**
     * 测试删除存储桶
     */
    @Test
    void removeBucket() throws MinioServiceException {
        minioService.makeBucket("test-1001");
        minioService.removeBucket("test-1001");
        Assertions.assertTrue(true);
    }

    /**
     * 测试查询存储桶中的对象
     */
    @Test
    void listObjects() throws MinioServiceException {
        Iterable<Result<Item>> results = minioService.listObjects("test-abc", "gra", false);
        if (results != null) {
            results.forEach(result -> {
                Item item = null;
                try {
                    item = result.get();
                    System.out.println(item);
                } catch (ErrorResponseException e) {
                    e.printStackTrace();
                } catch (InsufficientDataException e) {
                    e.printStackTrace();
                } catch (InternalException e) {
                    e.printStackTrace();
                } catch (InvalidKeyException e) {
                    e.printStackTrace();
                } catch (InvalidResponseException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (NoSuchAlgorithmException e) {
                    e.printStackTrace();
                } catch (ServerException e) {
                    e.printStackTrace();
                } catch (XmlParserException e) {
                    e.printStackTrace();
                }
            });
        }
        Assertions.assertTrue(true);
    }

    /**
     * 获取存储策略
     * */
    @Test
    void getBucketPolicy() throws MinioServiceException {
        String bucketPolicy = minioService.getBucketPolicy("test-readonly");
        System.out.println(bucketPolicy);
        Assertions.assertNotNull(bucketPolicy);
    }

    /**
     * 设置存储策略
     * */
    @Test
    void setBucketPolicy() throws MinioServiceException {
        minioService.setBucketPolicy("test-readonly",
                "{\"Version\":\"2012-10-17\",\"Statement\":[{\"Effect\":\"Allow\",\"Principal\":{\"AWS\":[\"*\"]},\"Action\":[\"s3:GetBucketLocation\"],\"Resource\":[\"arn:aws:s3:::test-readonly\"]},{\"Effect\":\"Allow\",\"Principal\":{\"AWS\":[\"*\"]},\"Action\":[\"s3:ListBucket\"],\"Resource\":[\"arn:aws:s3:::test-readonly\"],\"Condition\":{\"StringEquals\":{\"s3:prefix\":[\"aaa\"]}}},{\"Effect\":\"Allow\",\"Principal\":{\"AWS\":[\"*\"]},\"Action\":[\"s3:GetObject\"],\"Resource\":[\"arn:aws:s3:::test-readonly/aaa*\",\"arn:aws:s3:::test-readonly/work*\"]}]}");
        Assertions.assertTrue(true);
    }

    /**
     * 获取对象状态
     * */
    @Test
    void stateObject() throws MinioServiceException {
        StatObjectResponse statObjectResponse = minioService.statObject("test-readonly", "aaa/hostsxx");
        Assertions.assertNotNull(statObjectResponse);
    }

    /**
     * 以流的形式下载一个对象
     * */
    @Test
    void getObject() throws IOException, MinioServiceException {
        File file = File.createTempFile("host", ".txt");
        file.deleteOnExit();
        InputStream inputStream = minioService.getObject("test-readonly", "aaa/hosts", 0L);
        OutputStream outputStream = new FileOutputStream(file);
        int len = 1024;
        byte[] buff = new byte[len];
        while ((len = inputStream.read(buff)) > 0) {
            outputStream.write(buff, 0, len);
        }
        outputStream.close();
        Files.delete(file.toPath());
        Assertions.assertTrue(true);
    }

    /**
     * 以流形式下载一个对象，断点续传
     * */
    @Test
    void getObject2() throws IOException, MinioServiceException {
        File file = File.createTempFile("host", ".txt");
        file.deleteOnExit();
        InputStream inputStream = minioService.getObject("test-readonly",
                "aaa/hosts", 0L, 10L);
        OutputStream outputStream = new FileOutputStream(file);
        int len = 1024;
        byte[] buff = new byte[len];
        while ((len = inputStream.read(buff)) > 0) {
            outputStream.write(buff, 0, len);
        }
        outputStream.close();
        Files.delete(file.toPath());
        Assertions.assertTrue(true);
    }

    /**
     * 以流形式下载一个对象
     * */
    @Test
    void getObject3() throws IOException, MinioServiceException {
        File file = File.createTempFile("host", ".txt");
        file.deleteOnExit();
        minioService.getObject("test-readonly",
                "aaa/hosts", file);
        Files.delete(file.toPath());
        Assertions.assertTrue(true);
    }

    /**
     * 上传
     * */
    @Test
    void putObject() throws MinioServiceException {
        String str = "test";
        ByteArrayInputStream bais = new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
        minioService.putObject("test-readonly", "aaa/bbb/test.txt", bais, -1L, 1024 * 1024 * 10L,
                "application/octet-stream;charset=utf-8");
        Assertions.assertTrue(true);
    }

    /**
     * 上传2
     * */
    @Test
    void putObject2() throws MinioServiceException, FileNotFoundException {
        String str = "D:\\BaiduNetdiskDownload\\seata-samples-dubbo.zip";

        minioService.putObject("test-readonly", "aaa/bbb/seata-samples-dubbo.zip",
                new FileInputStream(str), -1L, 1024 * 1024 * 10L,
                "application/octet-stream;charset=utf-8");
        Assertions.assertTrue(true);
    }

    /**
     * 上传3
     * */
    @Test
    void putObject3() throws MinioServiceException, IOException {
        String str = "D:\\项目\\红盾测试\\系统流程.jpg";

        minioService.putObject("test-readonly", "aaa/bbb/系统流程2.jpg",
                str, "application/octet-stream;charset=utf-8");
        Assertions.assertTrue(true);
    }

    /**
     * 拷贝
     * */
    @Test
    void copyObject() throws MinioServiceException {
        minioService.copyObject("test-abc", "aaa/bbb/ccc/系统流程.jpg",
                "test-readonly", "aaa/bbb/系统流程2.jpg");
        Assertions.assertTrue(true);
    }

    /**
     * 删除
     * */
    @Test
    void removeObject() throws MinioServiceException {
        minioService.removeObject("test-abc", "aaa/bbb/ccc/系统流程.jpg");
        Assertions.assertTrue(true);
    }

    /**
     * 删除多个
     * */
    @Test
    void removeObjects() throws MinioServiceException {
        minioService.removeObject("test-abc", Arrays.asList("aaa/bbb/ccc/系统流程.jpg", "aaa/bbb/ccc/系统流程2.jpg"));
        Assertions.assertTrue(true);
    }

    /**
     * 生成临时URL
     * */
    @Test
    void getPresignedObjectUrl() throws MinioServiceException {
        String url1 = minioService.getPresignedObjectUrl("test1", "grafana-svc.yaml",
                Method.GET, 100);
        System.out.println(url1);

        String url2 = minioService.getPresignedObjectUrl("test1", "grafana-aaa.yaml",
                Method.POST, 100);
        System.out.println(url2);

        String url3 = minioService.getPresignedObjectUrl("test1", "ms.txt",
                Method.DELETE, 100);
        System.out.println(url3);
        Assertions.assertTrue(true);
    }
}