package cn.ac.iscas.common.aspose.tools;

import cn.ac.iscas.common.aspose.exception.AsposeRuntimeException;
import com.aspose.words.License;

import java.io.InputStream;

/**
 * @author zhuquanwen

 * @date 2022/7/9 12:53

 */
public class LicenseUtils {
    private LicenseUtils() {
    }

    private static final String LICENSE_FILE_NAME = "license.xml";

    /**
     * 初始化license
     *
     * @date 2022/7/9

     */
    public static void initLicense() {
        initWordsLicense();
        initCellsLicense();
        initPdfLicense();
    }

    public static License initWordsLicense() {
        try (InputStream is = ConvertUtils.class.getClassLoader().getResourceAsStream(LICENSE_FILE_NAME)) {
            License wordLicense = new License();
            wordLicense.setLicense(is);
            return wordLicense;
        } catch (Exception e) {
            throw new AsposeRuntimeException("获取license出错", e);
        }
    }

    public static com.aspose.cells.License initCellsLicense() {

        try (InputStream is = ConvertUtils.class.getClassLoader().getResourceAsStream(LICENSE_FILE_NAME)) {
            com.aspose.cells.License excelLicense = new com.aspose.cells.License();
            excelLicense.setLicense(is);
            return excelLicense;
        } catch (Exception e) {
            throw new AsposeRuntimeException("获取license出错", e);
        }

    }

    public static com.aspose.pdf.License initPdfLicense() {
        try (InputStream is = ConvertUtils.class.getClassLoader().getResourceAsStream(LICENSE_FILE_NAME)) {
            com.aspose.pdf.License pdfLicense = new com.aspose.pdf.License();
            pdfLicense.setLicense(is);
            return pdfLicense;
        } catch (Exception e) {
            throw new AsposeRuntimeException("获取license出错", e);
        }

    }
}
