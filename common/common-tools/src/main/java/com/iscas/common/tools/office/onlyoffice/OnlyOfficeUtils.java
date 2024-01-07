package com.iscas.common.tools.office.onlyoffice;

import cn.hutool.core.util.XmlUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.iscas.common.tools.core.security.MD5Utils;
import org.apache.commons.lang3.StringUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 21:32
 */
public class OnlyOfficeUtils {
    private static String endpoint;


    private OnlyOfficeUtils() {
    }

    public static void docx2Pdf(String onlyOfficeEndpoint, String docxUrl, OutputStream os) throws NoSuchAlgorithmException, IOException {
        String postStr = "{\n" +
                "    \"async\": false,\n" +
                "    \"filetype\": \"docx\",\n" +
                "    \"key\": \"@key@\",\n" +
                "    \"outputtype\": \"pdf\",\n" +
                "    \"title\": \"@title@\",\n" +
                "    \"url\": \"@docxUrl@\"\n" +
                "}";
        String key = MD5Utils.md5(docxUrl + UUID.randomUUID());
        postStr = postStr.replace("@docxUrl@", docxUrl)
                .replace("@title@", UUID.randomUUID() +".docx")
                .replace("@key@", key);

        String url = onlyOfficeEndpoint + "/ConvertService.ashx";
        HttpURLConnection httpConn = null;
        try {
            httpConn = postJson(url, postStr);

            // 获得响应状态
            int responseCode = httpConn.getResponseCode();
            if (HttpURLConnection.HTTP_OK == responseCode) {
                // 当正确响应时处理数据
                StringBuffer sb = new StringBuffer();
                String readLine;
                try (BufferedReader br = new BufferedReader(new InputStreamReader(httpConn.getInputStream(), StandardCharsets.UTF_8))) {
                    while ((readLine = br.readLine()) != null) {
                        sb.append(readLine).append("\n");
                    }
                }
                String resStr = sb.toString();
                if (JSONUtil.isTypeJSON(resStr)) {
                    JSONObject object = JSONUtil.parseObj(resStr);
                    Object percent = object.get("percent");
                    String fileUrl = (String) object.get("fileUrl");
                    if (Objects.equals(100, percent) && Objects.nonNull(fileUrl)) {
                        // 下载
                        download(fileUrl, os);
                    } else {
                        throw new RuntimeException("转换出错：" + resStr);
                    }

                }
//                if (resStr.contains("<FileUrl>")) {
//                    String downloadUrl = StringUtils.substringBetween(resStr, "<FileUrl>", "</FileUrl>");
//                    // 下载
//                    download(downloadUrl, os);
//
//                } else {
//                    throw new RuntimeException("转换出错:" + resStr);
//                }
            } else {
                throw new RuntimeException("转换出错,http状态码：" + responseCode);
            }
        } finally {
            if (httpConn != null) {
                httpConn.disconnect();
            }
        }

    }


    private static HttpURLConnection postJson(String url, String postStr) throws IOException {
        // POST参数
        URL url1 = new URL(url);
        HttpURLConnection httpConn = (HttpURLConnection) url1.openConnection();
        // 使用 URL 连接进行输出
        httpConn.setDoOutput(true);
        // 使用 URL 连接进行输入
        httpConn.setDoInput(true);
        // 忽略缓存
        httpConn.setUseCaches(false);
        // 设置URL请求方法
        httpConn.setRequestMethod("POST");
        byte[] input = postStr.getBytes(StandardCharsets.UTF_8);
        httpConn.setRequestProperty("Content-length", "" + input.length);
        httpConn.setRequestProperty("Content-Type", "application/json");
        httpConn.setRequestProperty("Accept", "application/json");
        // 维持长连接
//        httpConn.setRequestProperty("Connection", "Keep-Alive");
        httpConn.setRequestProperty("Charset", "UTF-8");

        try (OutputStream os = httpConn.getOutputStream()) {
            os.write(input);
            os.flush();
        }
        return httpConn;
    }

    private static void download(String downUrl, OutputStream os) throws IOException {
        URL url = new URL(downUrl);
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) url.openConnection();
//        conn.connect();
//
//        // 打印HTTP header
//        Map headers = conn.getHeaderFields();
//        Set<String> keys = headers.keySet();
//        for(String key : keys) {
//            System.out.println(key + " ----------------------------- " + conn.getHeaderField(key));
//        }
//        // 转换编码
//        String contentDisposition = URLDecoder.decode(conn.getHeaderField("content-Disposition"), StandardCharsets.UTF_8);
//        System.out.println(contentDisposition);
//        // 匹配文件名
//        Pattern pattern = Pattern.compile(".*fileName=(.*)");
//        Matcher matcher = pattern.matcher(contentDisposition);
//        System.out.println(matcher.groupCount());
//        System.out.println(matcher.matches());
//        System.out.println(matcher.group(1));
            InputStream stream = conn.getInputStream();
            stream.transferTo(os);
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }
}
