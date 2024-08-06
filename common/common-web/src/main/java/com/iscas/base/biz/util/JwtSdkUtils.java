package com.iscas.base.biz.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

/**
 * 解析JWT的sdk
 * <p>
 * 获取jwk的地址：http://192.168.50.49:8654/uaa/oauth2/jwks
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/8/6 17:38
 */
public class JwtSdkUtils {

    private JwtSdkUtils() {
    }

    /**
     * 通过JWK获取公钥
     *
     * 例如如下JWK，可以通过http://<ip>:<port>/uaa/oauth2/jwks获取jwk
     * {
     *     "keys": [
     *         {
     *             "kty": "RSA",
     *             "nbf": 1722837980,
     *             "e": "AQAB",
     *             "kid": "data-middle-office",
     *             "exp": 2353557980,
     *             "iat": 1722837980,
     *             "n": "k9qb8Y2x0VK2Dr9t1Td3xCoFau4xqObMvNw_HcH-yiw1SfslHAWUz63XZWHZNjb53VuL1Jh7gMKJRU_xdaGIws2R5nZneG7KveAUCMwxDC-f04q4q5YCoIlZQeJ4yPACE3A3gILcl9fwkXOinwPcHFZofirnwuAOuyf6Ejzi3TX8rKYjcVVelJ-cIlwNsV_zOEzW7TBNfdwEPbxiq1ROC_JQnWl04m6g21iQukvWqDdhra-esxCVEJtdqggyi0xQQgMTx2ryHb4aCEYp9pqrJDNG9uz10IPS3sOlb17x7TjnBs7apXr-qGRhzUFg35FM-3zIFsrCuKt36XI2P6mmAw"
     *         }
     *     ]
     * }
     *
     * @param n jwk中的n
     * @param e jwk中的e
     * @return java.security.interfaces.RSAPublicKey
     * @date 2024/8/6
     */
    public static RSAPublicKey getRsaPublicKeyFromJwk(String n, String e) throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] modulusDecoded = Base64.getUrlDecoder().decode(n);
        byte[] exponentDecoded = Base64.getUrlDecoder().decode(e);
        RSAPublicKeySpec spec = new RSAPublicKeySpec(
                new BigInteger(1, modulusDecoded),
                new BigInteger(1, exponentDecoded)
        );

        KeyFactory factory = KeyFactory.getInstance("RSA");
        return (RSAPublicKey) factory.generatePublic(spec);
    }

    /**
     * 通过JWK获取公钥
     *
     * 例如如下JWK，可以通过http://<ip>:<port>/uaa/oauth2/jwks获取jwk
     * {
     *     "keys": [
     *         {
     *             "kty": "RSA",
     *             "nbf": 1722837980,
     *             "e": "AQAB",
     *             "kid": "data-middle-office",
     *             "exp": 2353557980,
     *             "iat": 1722837980,
     *             "n": "k9qb8Y2x0VK2Dr9t1Td3xCoFau4xqObMvNw_HcH-yiw1SfslHAWUz63XZWHZNjb53VuL1Jh7gMKJRU_xdaGIws2R5nZneG7KveAUCMwxDC-f04q4q5YCoIlZQeJ4yPACE3A3gILcl9fwkXOinwPcHFZofirnwuAOuyf6Ejzi3TX8rKYjcVVelJ-cIlwNsV_zOEzW7TBNfdwEPbxiq1ROC_JQnWl04m6g21iQukvWqDdhra-esxCVEJtdqggyi0xQQgMTx2ryHb4aCEYp9pqrJDNG9uz10IPS3sOlb17x7TjnBs7apXr-qGRhzUFg35FM-3zIFsrCuKt36XI2P6mmAw"
     *         }
     *     ]
     * }
     *
     * @param n jwk中的n
     * @param e jwk中的e
     * @return String
     * @date 2024/8/6
     */
    public static String getRsaPublicKeyStrFromJwk(String n, String e) throws NoSuchAlgorithmException, InvalidKeySpecException {
        RSAPublicKey publicKey = getRsaPublicKeyFromJwk(n, e);
        return Base64.getEncoder().encodeToString(publicKey.getEncoded());
    }

    /**
     * 通过公钥解析JWT token
     * @date 2024/8/6
     * @param token token
     * @param publicKey 公钥
     * @return com.auth0.jwt.interfaces.DecodedJWT
     */
    public static DecodedJWT verifierRsaToken(String token, PublicKey publicKey) {
        Algorithm algorithm = Algorithm.RSA256((RSAPublicKey) publicKey, null);
        JWTVerifier verifier = JWT.require(algorithm).build();
        return verifier.verify(token);
    }

    /**
     * 通过公钥字符串解析JWT token
     * @date 2024/8/6
     * @param token token
     * @param publicKeyStr 公钥
     * @return com.auth0.jwt.interfaces.DecodedJWT
     */
    public static DecodedJWT verifierRsaToken(String token, String publicKeyStr) throws NoSuchAlgorithmException, InvalidKeySpecException {
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(Base64.getDecoder().decode(publicKeyStr));
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PublicKey publicKey = keyFactory.generatePublic(keySpec);
       return verifierRsaToken(token, publicKey);
    }

    /**
     * 通过公钥字符串解析JWT token
     * @date 2024/8/6
     * @param token token
     * @param n jwt中的n
     * @param e jwt中的e
     * @return com.auth0.jwt.interfaces.DecodedJWT
     */
    public static DecodedJWT verifierRsaToken(String token, String n, String e) throws NoSuchAlgorithmException, InvalidKeySpecException {
        return verifierRsaToken(token, getRsaPublicKeyFromJwk(n, e));
    }


    private static byte[] concatenate(byte[] a, byte[] b) {
        byte[] result = new byte[a.length + b.length];
        System.arraycopy(a, 0, result, 0, a.length);
        System.arraycopy(b, 0, result, a.length, b.length);
        return result;
    }

    public static void main(String[] args) throws NoSuchAlgorithmException, InvalidKeySpecException {
        System.out.println(verifierRsaToken("eyJraWQiOiJkYXRhLW1pZGRsZS1vZmZpY2UiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImF1ZCI6ImdvdmVybmFuY2UiLCJuYmYiOjE3MjI5MzUxOTMsInNjb3BlIjpbImFsbCJdLCJpc3MiOiJodHRwOi8vMTkyLjE2OC41MC40OTo4NjU0L3VhYSIsImV4cCI6MTcyNTUyNzE5MywiaWF0IjoxNzIyOTM1MTkzLCJqdGkiOiI2NjI2OWU2MC0xMzgwLTRiYTMtYjFhZC0wNThiYTIyMmE5MjkiLCJhdXRob3JpdGllcyI6WyJhbGwiLCJTVVBFUiJdfQ.S1rSH_HRLe35Fid3zJKb9DUjTsaWbeD1EecDc42XCBfwy_q8SMpkORASWLXj3QYqT1iTEnF0QeDfzLv30zK0asxW91W0epBGflf9haR9P-fkbq5b6Nr4WMJabyOOqsGvjWva_zNqKGd3NUcN8U0KMhHEGL26bLr4dI_WZ5ayLqcu-O8mXDCsuw9idOX435wOw3ZtMC-Pg-FwH0mCDJqE4iC67KHkgmFecFS4ITHV9mdFFGprA6fgJ0bOuQR2FFb3rC1X7XLvR_sGgMWDIT7Hog2nEsgHVnI5IFFcUBIhmoVvKGevrCKwfXjkcV1kE6IwV0hEFSG1miP8fYFhdbsdjQ",
                "k9qb8Y2x0VK2Dr9t1Td3xCoFau4xqObMvNw_HcH-yiw1SfslHAWUz63XZWHZNjb53VuL1Jh7gMKJRU_xdaGIws2R5nZneG7KveAUCMwxDC-f04q4q5YCoIlZQeJ4yPACE3A3gILcl9fwkXOinwPcHFZofirnwuAOuyf6Ejzi3TX8rKYjcVVelJ-cIlwNsV_zOEzW7TBNfdwEPbxiq1ROC_JQnWl04m6g21iQukvWqDdhra-esxCVEJtdqggyi0xQQgMTx2ryHb4aCEYp9pqrJDNG9uz10IPS3sOlb17x7TjnBs7apXr-qGRhzUFg35FM-3zIFsrCuKt36XI2P6mmAw",
                "AQAB").getClaims());
    }

}
