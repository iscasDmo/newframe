package com.iscas.common.tools.office.libreoffice;

import org.jodconverter.core.document.DefaultDocumentFormatRegistry;
import org.jodconverter.core.document.DocumentFormat;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.office.OfficeManager;
import org.jodconverter.remote.RemoteConverter;
import org.jodconverter.remote.office.RemoteOfficeManager;

import java.io.InputStream;
import java.io.OutputStream;

/**
 * 需要先安装libreoffice-online
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 13:40
 */
public class LibreOfficeRemoteUtils {
    private LibreOfficeRemoteUtils() {
    }

    private static OfficeManager officeManager;

    private static RemoteConverter converter;

    /**
     * 初始化
     *
     * @param url libreoffice-online的地址
     * @return void
     * @date 2024/1/6
     * @since jdk1.8
     */
    public static void init(String url) throws OfficeException {

//        SslConfig sslConfig = new SslConfig();
//        sslConfig.setEnabled(true);
//        sslConfig.setTrustStore("/path/to/the/truststore.p12");
//        sslConfig.setTrustStorePassword("Password of the TrustStore");
//        officeManager =
//                RemoteOfficeManager.builder()
//                        .urlConnection("http://127.0.0.1:8104")
////                        .sslConfig(sslConfig)
//                        .build();
//        converter = RemoteConverter.builder().officeManager(officeManager).formatRegistry(DefaultDocumentFormatRegistry.getInstance()).build();

        officeManager = RemoteOfficeManager.make(url);
        officeManager.start();
        converter = RemoteConverter.make(officeManager);
    }

    public static RemoteConverter getConverter() {
        return converter;
    }

    public static OfficeManager getOfficeManager() {
        return officeManager;
    }


    /**
     * docx转换为pdf
     *
     * @param is 待转换的输入流
     * @param os 转换后的输出流
     * @date 2024/1/6
     */
    public static void docx2Pdf(InputStream is, OutputStream os) throws OfficeException {
        convert(is, DefaultDocumentFormatRegistry.DOCX, os, DefaultDocumentFormatRegistry.PDF);
    }

    /**
     * 转换
     *
     * @param is           待转换的输入流
     * @param srcFormat    待转换文件的格式
     * @param os           转换后的输出流
     * @param targetFormat 转换后文件的格式
     * @date 2024/1/6
     */
    public static void convert(InputStream is, DocumentFormat srcFormat,
                               OutputStream os, DocumentFormat targetFormat) throws OfficeException {
        converter.convert(is).as(srcFormat)
                .to(os).as(targetFormat)
                .execute();
    }


}
