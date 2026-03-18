package an.ac.iscas.common.sms.tools.aliyun;

import an.ac.iscas.common.sms.tools.exception.SmsException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @author zhuquanwen

 * @date 2023/12/24 10:19
 */
class AliyunSmsServiceTest {

    private AliyunSmsService smsService;

    @BeforeEach
    void before() throws SmsException {
        smsService = new AliyunSmsService();
        smsService.init("xxx", "xxx");
    }

    @Test
    void testSend() throws SmsException {
        smsService.send("18500971310", "阿里云短信测试", "SMS_154950909",
                "{\"code\":\"" + 54321 + "\"}");
        Assertions.assertTrue(true);
    }

}