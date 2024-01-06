package com.iscas.common.tools.office.libreoffice;

import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;
import org.apache.commons.exec.ExecuteException;
import org.apache.commons.exec.ExecuteResultHandler;

import java.io.File;
import java.util.UUID;
import java.util.concurrent.Semaphore;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 16:16
 */
public class LibreOfficeCommandUtils {
    private LibreOfficeCommandUtils() {}

    /**
     *  将一个文件转为pdf
     * @date 2024/1/6
     * @param libreofficePath libreoffice目录，到program目录
     * @param officeFile 原始文件
     * @return java.io.File 转换后生成的临时pdf文件
     */
    public static File convertToPdf(String libreofficePath, File officeFile) throws Exception {
        DefaultExecutor exec = new DefaultExecutor();
        File tempFolder = new File(System.getProperty("java.io.tmpdir"), "office2pdf-" + UUID.randomUUID());
        // 同步等待
        Semaphore semaphore = new Semaphore(1);
        semaphore.acquire();
        ExecuteResultHandler erh = new ExecuteResultHandler() {
            @Override
            public void onProcessComplete(int i) {
                semaphore.release();
                //转换完成逻辑
            }

            @Override
            public void onProcessFailed(ExecuteException e) {
                semaphore.release();
                //转换失败逻辑
                e.printStackTrace();
            }
        };
        String command = libreofficePath + File.separator + "soffice --invisible --convert-to pdf --outdir \"" + tempFolder.getAbsolutePath() + "\" \"" + officeFile.getAbsolutePath() + "\"";
        System.out.println("执行office文件转换任务，命令为" + command);
        exec.execute(CommandLine.parse(command), erh);
        // 等待执行完成
        semaphore.acquire();
        File file = new File(tempFolder.getAbsolutePath() + File.separator + officeFile.getName().substring(0, officeFile.getName().indexOf(".")) + ".pdf");
        if (!file.exists()) {
            // 转换失败逻辑
            throw new Exception("转换失败");
        }
        return file;
    }
}
