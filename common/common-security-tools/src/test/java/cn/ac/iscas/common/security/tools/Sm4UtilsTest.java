package cn.ac.iscas.common.security.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author zhuquanwen
 * @date 2023/2/23 17:16
 */
class Sm4UtilsTest {

    /**
     * 默认秘钥加密
     * */
    @Test
    void encrypt() throws Exception {
        // 原始密钥（任意长度，无需强制16字节）
        String rawKey = "mySecureKey123456";
        // 生成随机盐值（建议保存到配置/数据库，加密和解密使用同一个盐值）
        String salt = Sm4Utils.generateSalt();
        // 明文
        String plainText = "测试SM4 GCM加解密";

        // 加密
        String cipherText = Sm4Utils.encryptGcm(plainText, rawKey, salt);
        System.out.println("GCM加密结果：" + cipherText);

        // 解密
        String decryptedText = Sm4Utils.decryptGcm(cipherText, rawKey, salt);
        System.out.println("GCM解密结果：" + decryptedText);

        // 验证一致性
        if (!plainText.equals(decryptedText)) {
            throw new RuntimeException("加解密结果不一致");
        }
        System.out.println("加解密验证通过！");
        Assertions.assertTrue(true);
    }
}