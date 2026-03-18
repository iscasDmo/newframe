package cn.ac.iscas.common.security.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.security.NoSuchAlgorithmException;

/**
 *
 *
 * @author zhuquanwen
 * @date 2021/3/14 13:36
 * 
 */
class Sha256UtilsTests {

    @Test
    void test() throws NoSuchAlgorithmException {
        String sha256Str = Sha256Utils.encrypt("123456");
        System.out.println(sha256Str);
        Assertions.assertNotNull(sha256Str);
    }


    @Test
    void test2() {
        String iscas = Sha256Utils.hmacEncrypt("iscas", "123456");
        System.out.println(iscas);
        Assertions.assertNotNull(iscas);
    }

    @Test
    void test3() {
        String sha = Sha256Utils.hmacEncrypt("iscas", "123456");
        System.out.println(sha);
        boolean res = Sha256Utils.hmacVerify("iscas", "123456", sha);
        Assertions.assertTrue(res);
    }
}
