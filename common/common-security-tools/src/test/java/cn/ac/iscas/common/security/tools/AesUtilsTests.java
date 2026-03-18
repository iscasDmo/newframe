package cn.ac.iscas.common.security.tools;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * AES加解密测试类
 * @author zhuquanwen
 **/
class AesUtilsTests {

    /**
     * 测试AES 默认加密解密
     * */
    @Test
    void aesEncrpty() throws Exception {
        // 生成密钥和IV
        String aesKey = AesUtils.generateAesKey();
        String iv = AesUtils.generateIV();
        System.out.println("AES密钥（Base64）：" + aesKey);
        System.out.println("GCM-IV（Base64）：" + iv);

        // 待加密明文
        String plainText = "Hello, AES-GCM Encryption! 测试中文";
        System.out.println("\n原始明文：" + plainText);
        Assertions.assertNotNull(plainText);

        // 加密
        String encryptedText = AesUtils.encrypt(plainText, aesKey, iv);
        System.out.println("加密后内容（Base64）：" + encryptedText);
        Assertions.assertNotNull(encryptedText);

        // 解密
        String decryptedText = AesUtils.decrypt(encryptedText, aesKey, iv);
        System.out.println("解密后内容：" + decryptedText);
        Assertions.assertNotNull(decryptedText);
    }

}
