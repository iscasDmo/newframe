package cn.ac.iscas.common.web.tools;

import cn.ac.iscas.common.web.tools.http.CustomHttpClient;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 *
 * @author zhuquanwen
 * @date 2021/11/29 21:41
 * 
 */
class CustomHttpClientTest {
    private CustomHttpClient httpClient;

    @BeforeEach
    void before() {
        httpClient = new CustomHttpClient(new CustomHttpClient.HttpClientProps());
    }

    @Test
    void testGet1() throws IOException, InterruptedException {
        String res = httpClient.doGet("https://www.baidu.com");
        System.out.println(res);
        Assertions.assertNotNull(res);
    }

    @Test
    void testCustomCert() throws IOException, InterruptedException {
        File file = new File("C:\\soft\\nginx\\nginx-1.24.0\\conf\\cert.pem");
        byte[] bytes = Files.readAllBytes(file.toPath());
        CustomHttpClient.HttpClientProps props = new CustomHttpClient.HttpClientProps();
        props.setCustomCertBytes(List.of(bytes));
        httpClient = new CustomHttpClient(props);
        String res = httpClient.doGet("https://localhost/DataCenter");
        System.out.println(res);
        Assertions.assertNotNull(res);
    }

    @Test
    void testGet2() throws IOException, InterruptedException {
        String res = httpClient.doGet("http://www.baidu.com", Map.of("Content-Type","text/html"));
        System.out.println(res);
        Assertions.assertNotNull(res);
    }

    @Test
    void testGet3() throws IOException, InterruptedException {
        String res = httpClient.doGet("http://www.baidu.com", Map.of("Content-Type","text/html"), 10000);
        System.out.println(res);
        Assertions.assertNotNull(res);
    }

    @Test
    void testGet4() throws IOException, InterruptedException {
        String res1 = httpClient.doGet("http://www.baidu.com", Map.of("Content-Type","text/html"), 10000, String.class);
        System.out.println(res1);

        byte[] bytes = httpClient.doGet("http://www.baidu.com", Map.of("Content-Type","text/html"), 10000, byte[].class);
        System.out.println(new String(bytes, StandardCharsets.UTF_8));

        InputStream is = httpClient.doGet("http://localhost:7901/demo/111", Map.of("Content-Type","application/json"), 10000, InputStream.class);
        System.out.println(new String(is.readAllBytes(), StandardCharsets.UTF_8));
        Assertions.assertNotNull(is);
    }

    @Test
    void testGet5() throws IOException, InterruptedException {
        HttpResponse<String> res1 = httpClient.doGetResponse("http://www.baidu.com", Map.of("Content-Type", "text/html"), 10000, String.class);
        System.out.println(res1.statusCode() + "::" + res1.body());

        HttpResponse<byte[]> res2 = httpClient.doGetResponse("http://www.baidu.com", Map.of("Content-Type","text/html"), 10000, byte[].class);
        System.out.println(res2.statusCode() + "::" + new String(res2.body(), StandardCharsets.UTF_8));

        HttpResponse<InputStream> res3 = httpClient.doGetResponse("http://localhost:7901/demo/111", Map.of("Content-Type","application/json"), 10000, InputStream.class);
        System.out.println(res3.statusCode() + "::" + new String(res3.body().readAllBytes(), StandardCharsets.UTF_8));
        Assertions.assertNotNull(res3);
    }

    @Test
    void testGetAsync1() throws InterruptedException {
        CompletableFuture<HttpResponse<byte[]>> future = httpClient.doGetByteResponseAsync("https://www.baidu.com", Map.of("Content-Type", "text/html"),
                10000);
        future.thenApply(HttpResponse::body)
                .thenAccept(body -> {
                    System.out.println(new String(body, StandardCharsets.UTF_8));
                });
        Thread.currentThread().join(10000);
        Assertions.assertTrue(true);
    }

    @Test
    void testGetAsync2() throws InterruptedException {
        CompletableFuture<HttpResponse<String>> future = httpClient.doGetStringResponseAsync("https://www.baidu.com", Map.of("Content-Type", "text/html"),
                10000);
        future.thenApply(HttpResponse::body)
                .thenAccept(System.out::println);
        Thread.currentThread().join(10000);
        Assertions.assertTrue(true);
    }

    @Test
    void testGetAsync3() throws InterruptedException {
        CompletableFuture<HttpResponse<InputStream>> future = httpClient.doGetInputStreamResponseAsync("https://www.baidu.com", Map.of("Content-Type", "text/html"),
                10000);
        future.thenApply(HttpResponse::body)
                .thenAccept(is -> {
                    try {
                        System.out.println(new String(is.readAllBytes(), "utf-8"));
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
        Thread.currentThread().join(10000);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost1() throws IOException, InterruptedException {
        HttpResponse<String> response = httpClient.doPostResponse("http://localhost:7901/demo/tx2", Map.of(), "{\n" +
                "    \"pageNumber\":1,\n" +
                "    \"pageSize\":20\n" +
                "}", 10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }

    @Test
    void testPost2() throws IOException, InterruptedException {
        HttpResponse<String> response = httpClient.doPostResponse("http://localhost:7901/demo/tx2", Map.of(), HttpRequest.BodyPublishers.ofString("{\n" +
                "    \"pageNumber\":1,\n" +
                "    \"pageSize\":20\n" +
                "}"), 10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }

    @Test
    void testPost3() throws IOException, InterruptedException {
        String res = httpClient.doPost("http://localhost:7901/demo/tx2", Map.of(), "{\n" +
                "    \"pageNumber\":1,\n" +
                "    \"pageSize\":20\n" +
                "}", 10000, String.class);
        System.out.println(res);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost4() throws IOException, InterruptedException {
        String res = httpClient.doPost("http://localhost:7901/demo/tx2", Map.of(), "{\n" +
                "    \"pageNumber\":1,\n" +
                "    \"pageSize\":20\n" +
                "}", 10000, String.class);
        System.out.println(res);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost5() throws IOException, InterruptedException {
        String res = httpClient.doPost("http://localhost:7901/demo/tx2", Map.of(), "{\n" +
                "    \"pageNumber\":1,\n" +
                "    \"pageSize\":20\n" +
                "}", 10000);
        System.out.println(res);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost6() throws IOException, InterruptedException {
        String res = httpClient.doPost("http://localhost:17902/demo/tx2", Map.of(), "{\n" +
                "    \"pageNumber\":1,\n" +
                "    \"pageSize\":20\n" +
                "}");
        System.out.println(res);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost7() throws IOException, InterruptedException {
        String res = httpClient.doPost("http://localhost:7901/demo/tx2", "{\n" +
                "    \"pageNumber\":1,\n" +
                "    \"pageSize\":20\n" +
                "}");
        System.out.println(res);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost8() throws IOException, InterruptedException {
        HttpResponse<String> response = httpClient.doPostResponse("http://localhost:17902/demo/tx9", null, Map.of("key", "中", "value", 1),
                10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }

    @Test
    void testPost9() throws IOException, InterruptedException {
        String result = httpClient.doPost("http://localhost:17902/demo/tx9", null, Map.of("key", "中", "value", 1),
                10000, String.class);
        System.out.println(result);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost10() throws IOException, InterruptedException {
        String result = httpClient.doPost("http://localhost:17902/demo/tx9", null, Map.of("key", "中", "value", 1),
                10000);
        System.out.println(result);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost11() throws IOException, InterruptedException {
        String result = httpClient.doPost("http://localhost:17902/demo/tx9", null, Map.of("key", "中", "value", 1));
        System.out.println(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void testPost12() throws IOException, InterruptedException {
        String result = httpClient.doPost("http://localhost:17902/demo/tx9", Map.of("key", "中", "value", 1));
        System.out.println(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void testPost13() throws InterruptedException {
        CompletableFuture<HttpResponse<byte[]>> future = httpClient.doPostByteResponseAsync("http://localhost:17902/demo/tx9", null, Map.of("key", "中", "value", 1), 10000);
        future.thenApply(HttpResponse::body)
                .thenAccept(bytes -> {
                    System.out.println(new String(bytes, StandardCharsets.UTF_8));
                });
        Thread.currentThread().join(10000);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost14() throws InterruptedException {
        CompletableFuture<HttpResponse<InputStream>> future = httpClient.doPostInputStreamResponseAsync("http://localhost:17902/demo/tx9", null, Map.of("key", "中", "value", 1), 10000);
        future.thenApply(HttpResponse::body)
                .thenAccept(is -> {
                    try {
                        System.out.println(new String(is.readAllBytes(), StandardCharsets.UTF_8));
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
        Thread.currentThread().join(10000);
        Assertions.assertTrue(true);
    }

    @Test
    void testPost15() throws InterruptedException {
        CompletableFuture<HttpResponse<String>> future = httpClient.doPostStringResponseAsync("http://localhost:17902/demo/tx9", null, Map.of("key", "中", "value", 1), 10000);
        future.thenApply(HttpResponse::body)
                .thenAccept(System.out::println);
        Thread.currentThread().join(10000);
        Assertions.assertTrue(true);
    }
    @Test
    void testPost16() throws InterruptedException, ExecutionException {
        CompletableFuture<HttpResponse<String>> future = httpClient.doPostStringResponseAsync("http://localhost:17902/demo/tx2", Map.of(), "{\n" +
                "    \"pageNumber\":1,\n" +
                "    \"pageSize\":20\n" +
                "}", 10000);
        System.out.println(future.get().body());
        Assertions.assertTrue(true);
    }


    @Test
    void testUpload1() throws IOException, InterruptedException {
        HashMap<String, Object> formMap = new HashMap<>();
        formMap.put("file", new CustomHttpClient.FileInfo<File>(new File("d:/aaa.txt"), "aaa.txt"));
        HttpResponse<String> response = httpClient.doUploadResponse("http://localhost:17902/demo/tx7", null, formMap, 10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }

    @Test
    void testUpload2() throws IOException, InterruptedException {
        HashMap<String, Object> formMap = new HashMap<>();
        formMap.put("file", new CustomHttpClient.FileInfo<File>(new File("d:/aaa.doc"), "啦啦啦.doc"));
        formMap.put("key", "中国");
        HttpResponse<String> response = httpClient.doUploadResponse("http://localhost:17902/demo/tx10", null, formMap, 10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }

    @Test
    void testUpload3() throws IOException, InterruptedException {
        HashMap<String, Object> formMap = new HashMap<>();
        formMap.put("file", new CustomHttpClient.FileInfo[] {new CustomHttpClient.FileInfo<File>(new File("d:/aaa.txt"), "啦啦啦.txt"),
                new CustomHttpClient.FileInfo<File>(new File("d:/aaa.doc"), "aaa.doc")});
        formMap.put("key", "中国");
        HttpResponse<String> response = httpClient.doUploadResponse("http://localhost:17902/demo/tx11", null, formMap, 10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }

    @Test
    void testUpload4() throws IOException, InterruptedException {
        HashMap<String, Object> formMap = new HashMap<>();
        formMap.put("file", new CustomHttpClient.FileInfo[] {new CustomHttpClient.FileInfo<String>("d:/aaa.txt", "啦啦啦.txt"),
                new CustomHttpClient.FileInfo<File>(new File("d:/aaa.doc"), "aaa.doc")});
        formMap.put("key", "中国");
        HttpResponse<String> response = httpClient.doUploadResponse("http://localhost:17902/demo/tx11", null, formMap, 10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }

    @Test
    void testUpload5() throws IOException, InterruptedException {
        HashMap<String, Object> formMap = new HashMap<>();
        formMap.put("file", new CustomHttpClient.FileInfo[] {new CustomHttpClient.FileInfo<byte[]>(Files.readAllBytes(new File("d:/aaa.txt").toPath()), "啦啦啦.txt"),
                new CustomHttpClient.FileInfo<File>(new File("d:/aaa.doc"), "aaa.doc")});
        formMap.put("key", "中国");
        HttpResponse<String> response = httpClient.doUploadResponse("http://localhost:17902/demo/tx11", null, formMap, 10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }

    @Test
    void testUpload6() throws IOException, InterruptedException {
        HashMap<String, Object> formMap = new HashMap<>();
        formMap.put("file", new CustomHttpClient.FileInfo[] {new CustomHttpClient.FileInfo<InputStream>(new FileInputStream(new File("d:/aaa.txt")), "啦啦啦.txt"),
                new CustomHttpClient.FileInfo<File>(new File("d:/aaa.doc"), "aaa.doc")});
        formMap.put("key", "中国");
        HttpResponse<String> response = httpClient.doUploadResponse("http://localhost:17902/demo/tx11", null, formMap, 10000, String.class);
        System.out.println(response.body());
        Assertions.assertTrue(true);
    }


    @Test
    void testUpload7() throws IOException, InterruptedException, ExecutionException {
        HashMap<String, Object> formMap = new HashMap<>();
        formMap.put("file", new CustomHttpClient.FileInfo[] {new CustomHttpClient.FileInfo<InputStream>(new FileInputStream(new File("d:/aaa.txt")), "啦啦啦.txt"),
                new CustomHttpClient.FileInfo<File>(new File("d:/aaa.doc"), "aaa.doc")});
        formMap.put("key", "中国");
        CompletableFuture<HttpResponse<String>> future = httpClient.doUploadStringResponseAsync("http://localhost:17902/demo/tx11", null, formMap, 10000);
        System.out.println(future.get());
        Assertions.assertTrue(true);
    }

    @Test
    void testDownload1() throws IOException, InterruptedException {
        HttpRequest httpRequest = httpClient.buildGetRequest("http://localhost:17902/demo/tx12", null, 10000);
        Path path = httpClient.doDownload(httpRequest, "d:/bbb.txt");
        System.out.println(Files.readString(path));
        Assertions.assertTrue(true);
    }

    @Test
    void testDownload2() throws IOException, InterruptedException {
        HttpRequest httpRequest = httpClient.buildGetRequest("http://localhost:17902/demo/tx12", null, 10000);
        HttpResponse<Path> httpResponse = httpClient.doDownloadResponse(httpRequest, "d:/bbb.txt");
        System.out.println(httpResponse.statusCode() + "::::" + Files.readString(httpResponse.body()));
        Assertions.assertTrue(true);
    }

    @Test
    void testPut1() throws IOException, InterruptedException {
        String result = httpClient.doPut("http://localhost:17902/demo/tx13?key=中国", "d:/bbb.txt");
        System.out.println(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void testPut2() throws IOException, InterruptedException {
        String result = httpClient.doPut("http://localhost:17902/demo/tx14", Map.of("key", "微软", "value", 5));
        System.out.println(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void testPut3() throws IOException, InterruptedException {
        String result = httpClient.doPut("http://localhost:17902/demo/tx13?key=中国", null, "d:/bbb.txt");
        System.out.println(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void testPut4() throws IOException, InterruptedException {
        String result = httpClient.doPut("http://localhost:17902/demo/tx14", null, Map.of("key", "微软", "value", 5));
        System.out.println(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void testPut5() throws IOException, InterruptedException {
        String result = httpClient.doPut("http://localhost:17902/demo/tx13?key=中国", null, "d:/bbb.txt", 10000);
        System.out.println(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void testPut6() throws IOException, InterruptedException {
        String result = httpClient.doPut("http://localhost:17902/demo/tx14", null, Map.of("key", "微软", "value", 5), 1000);
        System.out.println(result);
        Assertions.assertNotNull(result);
    }

    @Test
    void testPut7() throws IOException, InterruptedException {
        byte[] bytes = httpClient.doPut("http://localhost:17902/demo/tx13?key=中国", null, "d:/bbb.txt", 10000, byte[].class);
        System.out.println(new String(bytes, StandardCharsets.UTF_8));
        Assertions.assertNotNull(bytes);
    }

    @Test
    void testPut8() throws IOException, InterruptedException {
        InputStream inputStream = httpClient.doPut("http://localhost:17902/demo/tx14", null, Map.of("key", "微软", "value", 5), 1000, InputStream.class);
        System.out.println(new String(inputStream.readAllBytes(), StandardCharsets.UTF_8));
        Assertions.assertNotNull(inputStream);
    }

    @Test
    void testPut9() throws IOException, InterruptedException {
        HttpResponse<byte[]> httpResponse = httpClient.doPutResponse("http://localhost:17902/demo/tx13?key=中国", null, "d:/bbb.txt", 10000, byte[].class);
        System.out.println(new String(httpResponse.body(), StandardCharsets.UTF_8));
        Assertions.assertNotNull(httpResponse);
    }

    @Test
    void testPut10() throws IOException, InterruptedException {
        HttpResponse<InputStream> is = httpClient.doPutResponse("http://localhost:17902/demo/tx14", null, Map.of("key", "微软", "value", 5), 1000, InputStream.class);
        System.out.println(new String(is.body().readAllBytes(), StandardCharsets.UTF_8));
        Assertions.assertNotNull(is);
    }

    @Test
    void testPut11() throws IOException, InterruptedException {
        HttpResponse<InputStream> is = httpClient.doPutResponse("http://localhost:17902/demo/tx13?key=11", null, HttpRequest.BodyPublishers.ofString("wegweg"), 1000, InputStream.class);
        System.out.println(new String(is.body().readAllBytes(), StandardCharsets.UTF_8));
        Assertions.assertNotNull(is);
    }

    @Test
    void testPut12() throws InterruptedException, ExecutionException {
        CompletableFuture<HttpResponse<byte[]>> future = httpClient.doPutByteResponseAsync("http://localhost:17902/demo/tx14", null, Map.of("key", "微软", "value", 5), 1000);
        System.out.println(new String(future.get().body(), StandardCharsets.UTF_8));
        Assertions.assertNotNull(future);
    }

    @Test
    void testPut13() throws InterruptedException, ExecutionException {
        CompletableFuture<HttpResponse<String>> future = httpClient.doPutStringResponseAsync("http://localhost:17902/demo/tx13?key=11", null, "12", 1000);
        System.out.println(future.get().body());
        Assertions.assertNotNull(future);
    }

    @Test
    void testDelete1() throws IOException, InterruptedException {
        String res = httpClient.doDelete("http://localhost:17902/demo/tx15");
        System.out.println(res);
        Assertions.assertNotNull(res);
    }

    @Test
    void testDelete2() throws IOException, InterruptedException {
        String res = httpClient.doDelete("http://localhost:17902/demo/tx15", Map.of("a", "b"));
        System.out.println(res);
        Assertions.assertNotNull(res);
    }

    @Test
    void testDelete3() throws IOException, InterruptedException {
        String res = httpClient.doDelete("http://localhost:17902/demo/tx15", Map.of("a", "b"), 10000);
        System.out.println(res);
        Assertions.assertNotNull(res);
    }

    @Test
    void testDelete4() throws IOException, InterruptedException {
        byte[] res = httpClient.doDelete("http://localhost:17902/demo/tx15", Map.of("a", "b"), 10000, byte[].class);
        System.out.println(res);
        Assertions.assertNotNull(res);
    }

    @Test
    void testDelete5() throws IOException, InterruptedException {
        HttpResponse<byte[]> res = httpClient.doDeleteResponse("http://localhost:17902/demo/tx15", Map.of("a", "b"), 10000, byte[].class);
        System.out.println(res.body());
        Assertions.assertNotNull(res);
    }

    @Test
    void testDelete6() throws IOException, InterruptedException, ExecutionException {
        CompletableFuture<HttpResponse<InputStream>> future = httpClient.doDeleteInputStreamResponseAsync("http://localhost:17902/demo/tx15", Map.of("a", "b"), 10000);
        InputStream is = future.get().body();
        System.out.println(Arrays.toString(is.readAllBytes()));
        Assertions.assertNotNull(is);
    }

    @Test
    void testDelete7() throws InterruptedException, ExecutionException {
        CompletableFuture<HttpResponse<byte[]>> future = httpClient.doDeleteByteResponseAsync("http://localhost:17902/demo/tx15", Map.of("a", "b"), 10000);
        byte[] bytes = future.get().body();
        System.out.println(new String(bytes));
        Assertions.assertNotNull(bytes);
    }

}