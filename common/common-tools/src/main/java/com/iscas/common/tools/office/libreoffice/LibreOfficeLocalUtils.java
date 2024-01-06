package com.iscas.common.tools.office.libreoffice;

import org.jodconverter.core.document.DefaultDocumentFormatRegistry;
import org.jodconverter.core.document.DocumentFormat;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.local.LocalConverter;
import org.jodconverter.local.office.LocalOfficeManager;

import java.io.InputStream;
import java.io.OutputStream;

/**
 * 参考：<a href="https://blog.csdn.net/zhongjianboy/article/details/133338074">参考</a>
 * <p>
 * LibreOffice本地转换工具类
 * 必须与libreoffice在一台机器运行
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 16:28
 */
public class LibreOfficeLocalUtils {
    /**
     * 单任务过期时间
     */
    private static final long TASK_EXECUTION_TIMEOUT = 5 * 1000 * 60L;
    /**
     * 任务过期时间
     */
    private static final long TASK_QUEUE_TIMEOUT = 1000 * 60 * 60L;
    /**
     * 可执行的最大任务数
     */
    private static final int MAX_TASKS_PER_PROCESS = 1000;

    private static LocalOfficeManager manager;

    private static LocalConverter localConverter;

    private LibreOfficeLocalUtils() {
    }

    /**
     * 初始化本地LibreOffice转换器连接
     *
     * @param librePath libreoffice安装目录
     * @param ports     部署端口
     * @date 2024/1/6
     */
    public static void init(String librePath, int[] ports) throws OfficeException {
        LocalOfficeManager.Builder builder = LocalOfficeManager.builder();
        // 设置本地Office地址，推荐LibreOffice
        builder.officeHome(librePath);
        // 部署主机，本地启动
        builder.hostName("127.0.0.1");
        // 部署端口，可以设置多个
        builder.portNumbers(ports);
        // 单任务过期时间 默认:120000 2分钟
        builder.taskExecutionTimeout(TASK_EXECUTION_TIMEOUT);
        // 任务过期时间 默认:30000 3 秒
        builder.taskQueueTimeout(TASK_QUEUE_TIMEOUT);
        // 可以执行的最大任务数，默认200
        builder.maxTasksPerProcess(MAX_TASKS_PER_PROCESS);
        // 构建
        manager = builder.build();
        // 启动
        manager.start();
        localConverter = LocalConverter.builder().officeManager(manager).build();

    }

//    public static void main(String[] args) throws OfficeException, InterruptedException {
//        LibreOfficeLocalUtils.init("D:/libreoffice", new int[]{9991, 9992});
//        Thread.sleep(1000000L);
//    }

    public static void stop() throws OfficeException {
        manager.stop();
    }

    public static LocalConverter getConvert() {
        return localConverter;
    }

    public static LocalOfficeManager getManager() {
        return manager;
    }

    /**
     * 转换
     *
     * @param is           待转换的文件输入流
     * @param srcFormat    待转换文件的格式  DefaultDocumentFormatRegistry.PDF等
     * @param os           转换后目标文件的输出流
     * @param targetFormat 目标文件的文件的格式
     * @date 2024/1/6
     */
    public static void convert(InputStream is, DocumentFormat srcFormat, OutputStream os, DocumentFormat targetFormat) throws OfficeException {
        localConverter.convert(is).as(srcFormat).to(os).as(targetFormat).execute();
    }

    /**
     * docx转为pdf
     *
     * @param is           待转换的文件输入流
     * @param os           转换后目标文件的输出流
     * @date 2024/1/6
     */
    public static void docx2Pdf(InputStream is, OutputStream os) throws OfficeException {
        localConverter.convert(is).as(DefaultDocumentFormatRegistry.DOCX)
                .to(os).as(DefaultDocumentFormatRegistry.PDF).execute();
    }

    /**
     * word转为PNG图片
     *
     * @param is           待转换的文件输入流
     * @param os           转换后目标文件的输出流
     * @date 2024/1/6
     */
    public static void docx2Png(InputStream is, OutputStream os) throws OfficeException {
        localConverter.convert(is).as(DefaultDocumentFormatRegistry.DOCX)
                .to(os).as(DefaultDocumentFormatRegistry.PNG).execute();
    }

}
