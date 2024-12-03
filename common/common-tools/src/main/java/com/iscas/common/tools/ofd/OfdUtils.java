package com.iscas.common.tools.ofd;

import org.ofdrw.converter.ConvertHelper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/12/3 10:41
 */

public class OfdUtils {
    private OfdUtils() {
    }

    /**
     * 将odf转为pdf
     * @since jdk1.8
     * @date 2024/12/3
     * @param is ofd的输入流
     * @param os pdf的输出流
     * @return void
     */
    public static void convert2Pdf(InputStream is, OutputStream os) throws IOException {
        ConvertHelper.toPdf(is, os);
    }

}
