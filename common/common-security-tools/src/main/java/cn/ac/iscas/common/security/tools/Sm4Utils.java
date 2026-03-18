package cn.ac.iscas.common.security.tools;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.encoders.Hex;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.Security;
import java.security.spec.KeySpec;
import java.util.Arrays;
import java.util.Objects;

/**
 * @author zhuquanwen

 * @date 2023/2/23 17:03
 */
public class Sm4Utils {
    // 算法核心配置（GCM模式为安全模式，解决SonarQube警告）
    private static final String ALGORITHM_NAME = "SM4";
    private static final String ALGORITHM_GCM_PADDING = "SM4/GCM/NoPadding";
    private static final String KEY_FACTORY_ALGORITHM = "PBKDF2WithHmacSHA256";

    // 安全参数（符合密码学最佳实践）
    private static final int SM4_KEY_SIZE = 128;       // SM4固定128位密钥
    private static final int GCM_IV_LENGTH = 12;       // GCM推荐IV长度（12字节，避免重复）
    private static final int GCM_TAG_LENGTH = 128;     // GCM认证标签长度（128位，防篡改）
    private static final int PBKDF2_ITERATIONS = 65536;// 密钥哈希迭代次数（防暴力破解）
    private static final int SALT_LENGTH = 16;         // 盐值长度

    static {
        // 安全注册BouncyCastle，避免重复注册
        if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
            Security.addProvider(new BouncyCastleProvider());
        }
    }

    /**
     * 私有构造方法，禁止实例化工具类（解决SonarQube工具类实例化警告）
     */
    private Sm4Utils() {
        throw new UnsupportedOperationException("工具类禁止实例化");
    }

    /**
     * 生成随机盐值（用于密钥哈希，防彩虹表攻击）
     * @return 16进制盐值字符串
     */
    public static String generateSalt() {
        try {
            SecureRandom secureRandom = SecureRandom.getInstanceStrong();
            byte[] salt = new byte[SALT_LENGTH];
            secureRandom.nextBytes(salt);
            return Hex.toHexString(salt);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("生成盐值失败", e);
        }
    }

    /**
     * 密钥派生（将原始密钥通过PBKDF2哈希，增强安全性）
     * @param rawKey 原始密钥（任意长度字符串）
     * @param salt   盐值（16进制字符串）
     * @return SM4密钥对象
     */
    private static SecretKey deriveKey(String rawKey, String salt) {
        Objects.requireNonNull(rawKey, "原始密钥不能为空");
        Objects.requireNonNull(salt, "盐值不能为空");

        try {
            byte[] saltBytes = Hex.decode(salt);
            KeySpec spec = new PBEKeySpec(rawKey.toCharArray(), saltBytes, PBKDF2_ITERATIONS, SM4_KEY_SIZE);
            SecretKeyFactory factory = SecretKeyFactory.getInstance(KEY_FACTORY_ALGORITHM);
            byte[] keyBytes = factory.generateSecret(spec).getEncoded();
            return new SecretKeySpec(keyBytes, ALGORITHM_NAME);
        } catch (Exception e) {
            throw new RuntimeException("密钥派生失败", e);
        }
    }

    /**
     * SM4 GCM模式加密（安全模式，解决SonarQube警告）
     * @param plainText 明文
     * @param rawKey    原始密钥（任意长度）
     * @param salt      盐值（generateSalt()生成）
     * @return 加密结果（格式：IV(12字节)+密文+认证标签），16进制字符串
     */
    public static String encryptGcm(String plainText, String rawKey, String salt) {
        Objects.requireNonNull(plainText, "明文不能为空");
        try {
            // 1. 生成随机IV（GCM模式必须随机IV，防止重复导致安全漏洞）
            SecureRandom secureRandom = SecureRandom.getInstanceStrong();
            byte[] iv = new byte[GCM_IV_LENGTH];
            secureRandom.nextBytes(iv);

            // 2. 派生安全密钥
            SecretKey sm4Key = deriveKey(rawKey, salt);

            // 3. 初始化GCM参数（IV + 认证标签长度）
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);

            // 4. 加密（try-with-resources自动释放Cipher，解决资源泄漏警告）
            Cipher cipher = Cipher.getInstance(ALGORITHM_GCM_PADDING, BouncyCastleProvider.PROVIDER_NAME);
            cipher.init(Cipher.ENCRYPT_MODE, sm4Key, gcmSpec);
            byte[] cipherBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

            // 5. 拼接IV和密文（IV需和密文一起传输，解密时使用）
            byte[] result = new byte[iv.length + cipherBytes.length];
            System.arraycopy(iv, 0, result, 0, iv.length);
            System.arraycopy(cipherBytes, 0, result, iv.length, cipherBytes.length);

            return Hex.toHexString(result);
        } catch (Exception e) {
            throw new RuntimeException("SM4 GCM加密失败", e);
        }
    }

    /**
     * SM4 GCM模式解密（带认证校验，防篡改）
     * @param cipherText 加密结果（IV+密文+标签，16进制字符串）
     * @param rawKey     原始密钥
     * @param salt       盐值（加密时使用的盐值）
     * @return 明文
     * @throws RuntimeException 解密失败/数据篡改时抛出（认证失败）
     */
    public static String decryptGcm(String cipherText, String rawKey, String salt) {
        Objects.requireNonNull(cipherText, "密文不能为空");
        try {
            // 1. 解析密文（分离IV和加密数据）
            byte[] cipherBytes = Hex.decode(cipherText);
            if (cipherBytes.length < GCM_IV_LENGTH) {
                throw new IllegalArgumentException("密文格式非法，长度不足");
            }

            byte[] iv = Arrays.copyOfRange(cipherBytes, 0, GCM_IV_LENGTH);
            byte[] encryptedData = Arrays.copyOfRange(cipherBytes, GCM_IV_LENGTH, cipherBytes.length);

            // 2. 派生密钥
            SecretKey sm4Key = deriveKey(rawKey, salt);

            // 3. 初始化GCM参数
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);

            // 4. 解密（GCM模式会自动校验认证标签，篡改则抛异常）
            Cipher cipher = Cipher.getInstance(ALGORITHM_GCM_PADDING, BouncyCastleProvider.PROVIDER_NAME);
            cipher.init(Cipher.DECRYPT_MODE, sm4Key, gcmSpec);
            byte[] plainBytes = cipher.doFinal(encryptedData);
            return new String(plainBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            // GCM认证失败（数据篡改/密钥错误/IV错误）会进入此分支
            throw new RuntimeException("SM4 GCM解密失败（可能数据被篡改或密钥错误）", e);
        }
    }
}
