package com.iscas.biz.dataease;

import cn.hutool.core.io.resource.ClassPathResource;
import com.iscas.base.biz.autoconfigure.okhttp.OkHttpProps;
import com.iscas.base.biz.service.common.OkHttpCustomClient;
import com.iscas.common.web.tools.json.JsonUtils;
import org.apache.commons.collections4.MapUtils;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/6 9:43
 */
public class DataeaseTests {
    private OkHttpCustomClient client = new OkHttpCustomClient(new OkHttpProps());
    @Test
    public void getImg() throws IOException {
        File file = new File("d:/tmp/templates/upload");
        ClassPathResource classPathResource = new ClassPathResource("templates.json");
        InputStream stream = classPathResource.getStream();
        Map<String, Object> map = JsonUtils.fromJson(stream, Map.class);
        Map<String, Object> data = (Map<String, Object>) map.get("data");
        List<Map<String, Object>> contents = (List<Map<String, Object>>) data.get("content");
        for (Map<String, Object> content : contents) {
            String thumbnail = (String) content.get("thumbnail");
            String thumbnailLast = thumbnail.substring("${serverUrl}/templates/upload/".length());
            String[] strs = thumbnailLast.split("/");
            String year = strs[0];
            String month = strs[1];
            String img = strs[2];
            img = URLDecoder.decode(img, StandardCharsets.UTF_8);
            File filex = new File(file, year);
            filex = new File(filex, month);
            if (!filex.exists()) {
                filex.mkdirs();
            }
            thumbnail = thumbnail.replace("${serverUrl}", "https://dataease.io");
            filex = new File(filex, img);
            if (!filex.exists()) {
                InputStream is = client.doDownload(thumbnail);
                try (OutputStream os = new FileOutputStream(filex)) {
                    System.out.println("存储图片：" + filex.getAbsolutePath());
                    is.transferTo(os);
                }
            }
            Map<String, String> metas = (Map<String, String>) content.get("metas");
            if (MapUtils.isNotEmpty(metas)) {
                String themeRepo = metas.get("theme_repo");
                String repoUrl = "https://dataease.io/templates" + themeRepo;
                themeRepo = themeRepo.substring("/upload/".length());
                String[] rs = themeRepo.split("/");
                String year2 = rs[0];
                String month2 = rs[1];
                String fileName = rs[2];
                File filey = new File(file, year2);
                filey = new File(filey, month2);
                if (!filey.exists()) {
                    filey.mkdirs();
                }
                fileName = URLDecoder.decode(fileName, StandardCharsets.UTF_8);
                filey = new File(filey, fileName);
                if (!filey.exists()) {
                    InputStream is2 = client.doDownload(repoUrl);
                    try (OutputStream os = new FileOutputStream(filey)) {
                        System.out.println("存储DET：" + filey.getAbsolutePath());
                        is2.transferTo(os);
                    }
                }
            }
        }
    }
}
