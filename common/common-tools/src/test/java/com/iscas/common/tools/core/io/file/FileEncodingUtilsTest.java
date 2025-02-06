package com.iscas.common.tools.core.io.file;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/2/6 11:07
 */

class FileEncodingUtilsTest {

    @Test
    void getEncode() throws IOException {
        File file = new File("c:/tmp/test.txt");
        String encode = FileEncodingUtils.getEncode(file);
        System.out.println(encode);
        byte[] bytes = Files.readAllBytes(file.toPath());
        System.out.println(new String(bytes, encode));
    }

}