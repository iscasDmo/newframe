package cn.ac.iscas.common.security.tools;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * AES 加解密工具类（GCM模式，解决SonarQube padding警告）
 * 采用 AES-128-GCM 模式（认证加密，无需填充，防padding oracle攻击）
 */
public class AesUtils {

    private AesUtils() {

    }

    // 算法名称
    private static final String ALGORITHM = "AES";
    // GCM模式（无填充，自带认证加密）
    private static final String CIPHER_MODE = "AES/GCM/NoPadding";
    // 密钥长度（128位，Java默认支持）
    private static final int KEY_SIZE = 128;
    // GCM初始化向量（IV）长度（推荐12字节，符合NIST标准）
    private static final int IV_LENGTH = 12;
    // GCM认证标签长度（128位，默认值，越高越安全）
    private static final int TAG_LENGTH = 128;

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    /**
     * 生成 AES 128位密钥（Base64编码）
     * @return Base64编码的密钥字符串
     * @throws NoSuchAlgorithmException 算法不存在异常
     */
    public static String generateAesKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM);
        keyGenerator.init(KEY_SIZE, SECURE_RANDOM);
        SecretKey secretKey = keyGenerator.generateKey();
        return Base64.getEncoder().encodeToString(secretKey.getEncoded());
    }

    /**
     * 生成GCM模式专用IV（12字节，Base64编码）
     * @return Base64编码的IV字符串
     */
    public static String generateIV() {
        byte[] iv = new byte[IV_LENGTH];
        SECURE_RANDOM.nextBytes(iv);
        return Base64.getEncoder().encodeToString(iv);
    }

    /**
     * AES-GCM 加密（无填充，自带完整性校验）
     * @param content 待加密明文
     * @param key     Base64编码的AES密钥
     * @param iv      Base64编码的GCM-IV
     * @return Base64编码的加密结果（密文+认证标签）
     * @throws Exception 加密异常
     */
    public static String encrypt(String content, String key, String iv) throws Exception {
        // 解码密钥和IV
        byte[] keyBytes = Base64.getDecoder().decode(key);
        byte[] ivBytes = Base64.getDecoder().decode(iv);
        
        // 初始化密钥和GCM参数
        SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, ALGORITHM);
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(TAG_LENGTH, ivBytes);
        
        // 初始化加密器（GCM模式无需填充）
        Cipher cipher = Cipher.getInstance(CIPHER_MODE);
        cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec, gcmParameterSpec);
        
        // 执行加密（GCM会自动附加认证标签到密文末尾）
        byte[] encryptedBytes = cipher.doFinal(content.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    /**
     * AES-GCM 解密（验证完整性，防篡改）
     * @param encryptedContent Base64编码的加密内容（密文+认证标签）
     * @param key              Base64编码的AES密钥
     * @param iv               Base64编码的GCM-IV
     * @return 解密后的明文
     * @throws Exception 解密异常（含完整性校验失败）
     */
    public static String decrypt(String encryptedContent, String key, String iv) throws Exception {
        // 解码密钥、IV和加密内容
        byte[] keyBytes = Base64.getDecoder().decode(key);
        byte[] ivBytes = Base64.getDecoder().decode(iv);
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedContent);
        
        // 初始化密钥和GCM参数
        SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, ALGORITHM);
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(TAG_LENGTH, ivBytes);
        
        // 初始化解密器
        Cipher cipher = Cipher.getInstance(CIPHER_MODE);
        cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, gcmParameterSpec);
        
        // 执行解密（自动验证认证标签，篡改会抛异常）
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }

}