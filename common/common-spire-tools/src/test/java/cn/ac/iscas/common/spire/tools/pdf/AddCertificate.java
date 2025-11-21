package cn.ac.iscas.common.spire.tools.pdf;

import com.spire.pdf.PdfDocument;
import com.spire.pdf.graphics.PdfImage;
import com.spire.pdf.security.GraphicMode;
import com.spire.pdf.security.PdfCertificate;
import com.spire.pdf.security.PdfCertificationFlags;
import com.spire.pdf.security.PdfSignature;

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class AddCertificate {
    public static void main(String[]args){
        //加载PDF文档
        PdfDocument doc = new PdfDocument();
        doc.loadFromFile("c:/tmp/极光PDF使用帮助.pdf");

        //加载pfx证书，及证书秘钥
        PdfCertificate cert = new PdfCertificate("C:/ideaProjects/untitled/src/main/resources/mykeystore.pfx","123456");

        //添加数字签名到指定页面，并设置其位置和大小
        PdfSignature signature = new PdfSignature(doc, doc.getPages().get(2), cert, "MySignature");
        Rectangle2D rect = new Rectangle2D.Float();
        rect.setFrame(new Point2D.Float((float) doc.getPages().get(0).getActualSize().getWidth() - 340, (float) doc.getPages().get(0).getActualSize().getHeight() - 230), new Dimension(280, 150));
        signature.setBounds(rect);

//        //设置签名为图片加文本模式
//        signature.setGraphicMode(GraphicMode.Sign_Image_And_Sign_Detail);
//        //设置签名的内容
//        signature.setNameLabel("签字者：");
//        signature.setName("Mia");
//        signature.setContactInfoLabel("联系电话：");
//        signature.setContactInfo("02881705109");
//        signature.setDateLabel("日期：");
//        signature.setDate(new java.util.Date());
//        signature.setLocationInfoLabel("地点：");
//        signature.setLocationInfo("成都");
//        signature.setReasonLabel("原因：");
//        signature.setReason("文档所有者");
//        signature.setDistinguishedNameLabel("DN: ");
//        signature.setDistinguishedName(signature.getCertificate().get_IssuerName().getName());
//        signature.setSignImageSource(PdfImage.fromFile("c:/tmp/test.jpg"));
//        //设置签名的字体
//        signature.setSignDetailsFont(new PdfTrueTypeFont(new Font("Arial Unicode MS", Font.PLAIN, 9)));

        //设置签名为图片加文本模式
        signature.setGraphicMode(GraphicMode.Sign_Image_Only);
        signature.setSignImageSource(PdfImage.fromFile("c:/tmp/test.jpg"));

        //设置文档权限为禁止更改
        signature.setDocumentPermissions(PdfCertificationFlags.Forbid_Changes);
        signature.setCertificated(true);

        //保存文档
        doc.saveToFile("c:/tmp/test.pdf");
        doc.close();
    }
}