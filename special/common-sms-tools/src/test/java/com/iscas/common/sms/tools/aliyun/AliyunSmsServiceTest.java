package com.iscas.common.sms.tools.aliyun;

import com.iscas.common.sms.tools.exception.SmsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/24 10:19
 */
class AliyunSmsServiceTest {

    private AliyunSmsService smsService;

    @BeforeEach
    public void before() throws SmsException {
        smsService = new AliyunSmsService();
        smsService.init("xxx", "xxx");
    }

    @Test
    public void testSend() throws SmsException {
        smsService.send("18500971310", "阿里云短信测试", "SMS_154950909",
                "{\"code\":\"" + 54321 + "\"}");
    }

}