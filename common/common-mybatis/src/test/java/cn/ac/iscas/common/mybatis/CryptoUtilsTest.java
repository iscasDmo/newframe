package cn.ac.iscas.common.mybatis;

import cn.ac.iscas.common.mybatis.toolkit.CryptoKeys;
import com.baomidou.dynamic.datasource.toolkit.CryptoUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/21 9:48
 */

class CryptoUtilsTest {
    @Test
    void createKeys() {
        String[] strings = CryptoUtils.genKeyPair(512);
        String publicKey = strings[0];
        String privateKey = strings[1];
        System.out.println(publicKey);
        System.out.println(privateKey);
        Assertions.assertNotNull(publicKey);
    }


    @Test
    void testEncryptAndDecrypt() throws Exception {
        // 测试
        String password = "123456";
        String encryptedPassword = CryptoUtils.encrypt(CryptoKeys.PUBLIC_KEY, password);
        System.out.println(encryptedPassword);
        String decryptedPassword = CryptoUtils.decrypt(CryptoKeys.PRIVATE_KEY, encryptedPassword);
        System.out.println(decryptedPassword);
        Assertions.assertNotNull(decryptedPassword);
    }
}
