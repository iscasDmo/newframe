package com.iscas.common.tools.ofd;

import org.junit.jupiter.api.Test;

import java.io.*;
import java.net.URL;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/12/3 10:47
 */

public class OdfUtilsTest {

    /**
     * ofd转为pdf
     * */
    @Test
    public void test() throws IOException {
        URL ofds = OdfUtilsTest.class.getResource("/ofd");
        String path = ofds.getPath();
        File file = new File(path);
        for (File ofdFile : file.listFiles()) {
            try (
                    InputStream is = new FileInputStream(ofdFile);
                    OutputStream os = new FileOutputStream("c:/tmp/" + ofdFile.getName().replace(".ofd", ".pdf"));
            ) {
                OfdUtils.convert2Pdf(is, os);
            }
        }
    }
}
