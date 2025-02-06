package com.iscas.common.tools.core.io.file;

import org.mozilla.universalchardet.UniversalDetector;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;

/**
 * 文件编码工具类
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/2/6 10:58
 */

public class FileEncodingUtils {
    private static final int DEFAULT_LENGTH = 4096;
    private static final int LIMIT = 50;
    private FileEncodingUtils() {}

    public static String getEncode(String filePath) throws IOException {
        return getEncode(new File(filePath));
    }

    public static String getEncode(File file) throws IOException {
        int len = Math.min(DEFAULT_LENGTH, (int) file.length());
        byte[] content = new byte[len];
        try (InputStream fis = Files.newInputStream(file.toPath())) {
            fis.read(content, 0, len);
        }
        return getEncode(content);
    }

    public static String getEncode(byte[] content) {
        if (content != null && content.length <= LIMIT) {
            return SimpleEncodingDetects.getJavaEncode(content);
        }
        UniversalDetector detector = new UniversalDetector(null);
        detector.handleData(content, 0, content.length);
        detector.dataEnd();
        String charsetName = detector.getDetectedCharset();
        if (charsetName == null) {
            charsetName = Charset.defaultCharset().name();
        }
        return charsetName;
    }
}
