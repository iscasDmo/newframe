package com.iscas.common.tools.office.pdfbox;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/6 21:00
 */
public class PdfboxUtils {
    private PdfboxUtils() {}

    public static void pdf2Png(InputStream is, String outputDir) throws IOException {
        // 创建文档
        PDDocument document = PDDocument.load(is);
        // 读取文档
        PDFRenderer pdfRenderer = new PDFRenderer(document);
        // 将文档每一张图片存入
        for (int i = 0; i < document.getNumberOfPages(); i++) {
            BufferedImage bufferedImage = pdfRenderer.renderImageWithDPI(i, 600);
            ImageIO.write(bufferedImage, "PNG", new File(outputDir + File.separator + i + ".png"));
        }
    }
}
