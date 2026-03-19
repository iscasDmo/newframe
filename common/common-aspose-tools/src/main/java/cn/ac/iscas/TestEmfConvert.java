package cn.ac.iscas;

import com.aspose.imaging.Image;
import com.aspose.imaging.License;
import com.aspose.imaging.fileformats.emf.EmfImage;
import com.aspose.imaging.fileformats.png.PngColorType;
import com.aspose.imaging.imageoptions.EmfRasterizationOptions;
import com.aspose.imaging.imageoptions.PngOptions;

import java.io.FileInputStream;
import java.io.InputStream;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/11 10:06
 */

public class TestEmfConvert {
    static void main() {
        try (InputStream is = TestEmfConvert.class.getClassLoader().getResourceAsStream("Aspose.license.lic")) {
            com.aspose.imaging.License license = new License();
            license.setLicense(is);
        } catch (Exception e) {
            throw new RuntimeException("获取license出错", e);
        }

        // EMF 转为PNG
        String inputEmfPath = "d:/user.emf";
        String outputPngPath = "d:/output.png";

        try (InputStream is = new FileInputStream(inputEmfPath);
             EmfImage emfImage = (EmfImage) Image.load(is);
             EmfRasterizationOptions rasterizationOptions = new EmfRasterizationOptions()) {
            // 设置画布尺寸（与原EMF一致）
            rasterizationOptions.setPageWidth(emfImage.getWidth());
            rasterizationOptions.setPageHeight(emfImage.getHeight());
            // 设置背景色（可选，默认透明）
            rasterizationOptions.setBackgroundColor(com.aspose.imaging.Color.getWhite());
            // 设置分辨率（可选，默认96dpi）
//            rasterizationOptions.setResolution(96);

            // PNG格式选项
            try (PngOptions pngOptions = new PngOptions()) {
                pngOptions.setColorType(PngColorType.TruecolorWithAlpha);
                pngOptions.setCompressionLevel(6);
                // 关键：将光栅化选项绑定到PNG选项
                pngOptions.setVectorRasterizationOptions(rasterizationOptions);

                // 执行转换
                emfImage.save(outputPngPath, pngOptions);

                emfImage.save(outputPngPath, pngOptions);
            }
            System.out.println("转换成功！");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

}
