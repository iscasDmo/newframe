package com.iscas.base.biz.test.filter;

import com.iscas.base.biz.test.controller.ApiSignControllerTest;
import com.iscas.base.biz.util.SignApiUtils;
import com.iscas.templet.exception.AuthorizationRuntimeException;
import com.iscas.templet.exception.Exceptions;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Objects;
import java.util.UUID;

/**
 * 注意，如果使用此过滤器测试，需要将requestbody.replaced.enabled 设置为true
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2022/2/21 15:52
 * @since jdk1.8
 */
@Component
@ConditionalOnBean(ApiSignControllerTest.class)
public class ApiSignFilterTest extends OncePerRequestFilter {

    static String appPrivateKey = "MIIEvwIBADANBgkqhkiG9w0BAQEFAASCBKkwggSlAgEAAoIBAQDHIaIbkrKQZGmP15ecUkxI1ozy99Q5W4ir" +
            "vWOSeU57VSkI0m4AbVa/dVfFt6MwO9rExg4Sri3ppeuACyAxS32TKVEdnvwf308q/QEB/44i8bwdB9Lj+B8HucwS2GpChJzbJdoZtea" +
            "B8K8vc+xpp76clpSvDbswjhYXH4fe+ocdRsyciQSYfcFAighb9+Y5nywLXebfapZSKi54a9wQxgDAwYxHXX7hs+7B0jwfO03Ju8btCN" +
            "d8JC9Y67WUFs+PYIIwJ7NYdE3od8KstJh3jtiOhLAuXJk92ydImVXazlScQdvdiX6016ezEZVN/1ioUAWG6wmIWX0eDsEUZTdnqH3tAg" +
            "MBAAECggEAH4xdkX7BWYz/CHIArByBx3xuYkQPVHMDCSp9LwSXAYUxdhtYoCqydqzRlhqM+SRSeaBjNGRyE7VcxTF+DTFHmNwP5OB+U1J" +
            "eyZHB6h4h17lysyq9J670w5WVFltBIn6+Fx49GpuuBGIsbxkvmGGiGk7lCYLkaEHqkAlHznTkmSeJ0RSjbJUxa9KZCcr87YLyMAZYQFKs08ss" +
            "KsXqNIhzXyCeLhxkg6ZsJtm28yLef1nj6gugl1yKKkt1Zapapq7rIyTmar5pzR4UnbETWrt3lKV0kXZxd2RbGeEiuEOkhZQO7RBuuFEfFv" +
            "ccOBCDr35vA35Z90MaqDk0+rubkn5hhQKBgQDfGKF3kyrPUniEuM5MhVbYyjnsEjSRXLPiJ9JxHcDMDu7ZfY5URDydIi/37Et5QjKv+n1" +
            "JNAL8nzMfNPPgBVyySDQcfmTqhzjU1LUIVCB4o2vhlY071T+Go92qUOjRKBMNrY6pJ3DtRnoF3JkoYRuxPubACK7LjMcS14GeOmsxVwKBgQ" +
            "DkgCuWjp3GYztVbEc+UWREfIXhcGioj/qzOqEJcx14KblR8o0MlVseHHG5anD2B/UZg2JKhzhpK1f+dwJh5Cqshgr5QuzIZ+GQhw+vzRER4Vtl" +
            "kNJAV/g/LHtBMFaQqfFNPDNAcODpanEquF1khfmP7NsNLP6ZUqhsrgtPpqUsWwKBgQCf7QQyt6jEnhYO7nvUlvE+zxjehd5xJcc9o9ZTiEShA0" +
            "NtXXgeKBxbeBpy20zvS+kSBbqyMzrA5U68XDVGrhFZLDFPC7xD81NmHmT353avhFbdi1uHPMMhPW61nPKInPWrpHLUB5YIQbFPamfQbmxvjuvT" +
            "VWYYPH6onxwn1TDqWQKBgQC/61sw8IZaK9yZCgHouKoTz9cPG7/73DqAMT0y16on1DugNa38pLHMX62xQ1Kvgs19aVm0KVDbHJmi1Eh++gpRr6A" +
            "l7e09Aet13cryKLYuo26FpxbBDmImhXDctwHuLZ7L9UVC2cw+oLV+YS2oEdMj7JerwF/zXXazGZfMhbZzwwKBgQCZQHUk9AIuhl8auqOk/TWhECVB" +
            "jkFpFtc+4y3JC3p2Y+LbVKi0J946Mk1/3dhDHbsYRu+BBCePPM58cr9MJtUVXtXBkxSqSkT95znPKRuVahRP8ECSvtsMYbxi8EyS7f8iYpTKWclrrfA" +
            "xVTuvjMcW8ToNhZpCZ2+a8ixpR0ElDA==";
    String appPublicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxyGiG5KykGRpj9eXnFJMSNaM8vfUOVuIq71jknlOe1UpCNJuAG1Wv3VXxbej" +
            "MDvaxMYOEq4t6aXrgAsgMUt9kylRHZ78H99PKv0BAf+OIvG8HQfS4/gfB7nMEthqQoSc2yXaGbXmgfCvL3Psaae+nJaUrw27MI4WFx+H3vqHHUbMnIkEm" +
            "H3BQIoIW/fmOZ8sC13m32qWUioueGvcEMYAwMGMR11+4bPuwdI8HztNybvG7QjXfCQvWOu1lBbPj2CCMCezWHRN6HfCrLSYd47YjoSwLlyZPdsnSJ" +
            "lV2s5UnEHb3Yl+tNensxGVTf9YqFAFhusJiFl9Hg7BFGU3Z6h97QIDAQAB";

    String appId = "test";
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {

        String requestURI = request.getRequestURI();
        String url = StringUtils.substringAfter(requestURI, request.getContextPath());
        if (StringUtils.equalsAny(url, "/api/sign/t1", "/api/sign/t2")) {
            String token = request.getHeader("Authorization");
            if (token == null) {
                throw new AuthorizationRuntimeException("请求头中未携带参数:Authorization");
            }
            // Authorization的结构：DMOAPI-SHA256-RSA2048 appId="xxxx",nonce_str="xxxx",signature="xxxx",timestamp="xxxxx"
            String protocol = StringUtils.substringBefore(token, " ");
            String str = StringUtils.substringAfter(token, " ");
            String[] splitStrs = str.split(",");
            String appId = null;
            String nonceStr = null;
            String signature = null;
            String timestamp = null;
            for (String splitStr : splitStrs) {
                splitStr = splitStr.trim();
                if (splitStr.contains("=")) {
                    String key = StringUtils.substringBefore(splitStr, "=");
                    String value = StringUtils.substringAfter(splitStr, "=");
                    value = StringUtils.substringBetween(value, "\"", "\"");
                    if ("appId".equals(key)) {
                        appId = value;
                    } else if ("nonce_str".equals(key)) {
                        nonceStr = value;
                    } else if ("signature".equals(key)) {
                        signature = value;
                    } else if ("timestamp".equals(key)) {
                        timestamp = value;
                    }
                }
            }
            if (StringUtils.isBlank(appId)) {
                throw new AuthorizationRuntimeException("签名信息中缺少appId");
            }
            if (StringUtils.isBlank(nonceStr)) {
                throw new AuthorizationRuntimeException("签名信息中缺少nonce_str");
            }
            if (StringUtils.isBlank(signature)) {
                throw new AuthorizationRuntimeException("签名信息中缺少signature");
            }
            if (StringUtils.isBlank(timestamp)) {
                throw new AuthorizationRuntimeException("签名信息中缺少timestamp");
            }
            // 校验签名时间
            checkTimestamp(timestamp);

            // 校验重放攻击
            checkOnce(nonceStr);

            // 生成hash
            String uri = (request.getContextPath() + request.getServletPath()).replaceAll("//+", "/");
            String queryString = request.getQueryString();
            if (StringUtils.isNotBlank(queryString)) {
                uri += "?" + queryString;
            }
            String body = "";
            if (!"DELETE".equalsIgnoreCase(request.getMethod()) &&
                    !"GET".equalsIgnoreCase(request.getMethod())) {
                ServletInputStream inputStream = request.getInputStream();
                if (Objects.nonNull(inputStream)) {
                    byte[] bytes = inputStream.readAllBytes();
                    if (Objects.nonNull(bytes)) {
                        body = new String(bytes, StandardCharsets.UTF_8);
                    }
                }
            }

            try {
                String hash = SignApiUtils.createHash(request.getMethod(), uri, body, nonceStr, Long.parseLong(timestamp));
                // 这里的publicKey 应该与appId匹配,这里略 todo
                byte[] keyBytes = Base64.getDecoder().decode(appPublicKey);
                X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                PublicKey publicKey = keyFactory.generatePublic(keySpec);

                // 校验签名
                Signature sig = Signature.getInstance("SHA256withRSA");
                sig.initVerify(publicKey);
                sig.update(hash.getBytes(StandardCharsets.UTF_8));
                signature = signature.replace(" ", "+");
                signature = signature.replace("%20", "+");
                boolean verify = sig.verify(Base64.getDecoder().decode(signature));
                if (!verify) {
                    throw new AuthorizationRuntimeException("API签名校验失败");
                }
            } catch (NoSuchAlgorithmException | InvalidKeySpecException
                     | InvalidKeyException | SignatureException e) {
                throw new RuntimeException(e);
            }
        }
        chain.doFilter(request, response);
    }

    private void checkOnce(String nonceStr) {
        // todo 防止重放攻击，使得签名只能被用一次
    }

    private void checkTimestamp(String timestamp) {
        long time = Long.parseLong(timestamp);
        long diff = System.currentTimeMillis() - time;
        // 大于10分钟认为过期了
        if (diff > 10 * 60 * 1000) {
            throw new AuthorizationRuntimeException("timestamp已超时，签名失效");
        }
    }

    public static void main(String[] args) throws NoSuchAlgorithmException, InvalidKeySpecException, SignatureException, InvalidKeyException {
        // 测试生成验签请求头
        String url = "/demo/api/sign/t1";
        String username = URLEncoder.encode("张三", StandardCharsets.UTF_8);
        String password = URLEncoder.encode("123456", StandardCharsets.UTF_8);
        String token = SignApiUtils.createToken("test", "GET", url + "?username=" + username
                        + "&password=" + password, "", UUID.randomUUID().toString(), System.currentTimeMillis(), appPrivateKey);
        System.out.println(token);
    }



}
