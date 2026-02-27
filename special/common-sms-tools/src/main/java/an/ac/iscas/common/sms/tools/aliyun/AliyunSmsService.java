package an.ac.iscas.common.sms.tools.aliyun;

import com.aliyun.dysmsapi20170525.models.SendSmsResponse;
import com.aliyun.dysmsapi20170525.models.SendSmsResponseBody;
import com.aliyun.teautil.models.RuntimeOptions;
import an.ac.iscas.common.sms.tools.exception.SmsException;

import java.util.Objects;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2023/12/24 10:03
 */
public class AliyunSmsService {
    private static final String ENDPOINT = "dysmsapi.aliyuncs.com";

    private com.aliyun.dysmsapi20170525.Client client;

    public com.aliyun.dysmsapi20170525.Client getClient() {
        return client;
    }

    /**
     * 初始化aliyun-sms客户端
     *
     * @param accessKeyId     阿里云上申请的key
     * @param accessKeySecret 阿里云上申请的密钥
     * @date 2023/12/24
     */
    public void init(String accessKeyId, String accessKeySecret) throws SmsException {
        com.aliyun.teaopenapi.models.Config config = new com.aliyun.teaopenapi.models.Config()
                .setAccessKeyId(accessKeyId)
                .setAccessKeySecret(accessKeySecret);
        // 访问的域名
        config.endpoint = ENDPOINT;
        try {
            client = new com.aliyun.dysmsapi20170525.Client(config);
        } catch (Exception e) {
            throw new SmsException("初始化sms客户端出错:" + e.getMessage(), e);
        }
    }

    public void send(String phone, String signName, String templateCode, String templateParamJson) throws SmsException {
        com.aliyun.dysmsapi20170525.models.SendSmsRequest sendSmsRequest = new com.aliyun.dysmsapi20170525.models.SendSmsRequest()
                .setPhoneNumbers(phone)
                .setTemplateCode(templateCode)
                .setTemplateParam(templateParamJson)
                .setSignName(signName);

        SendSmsResponse sendSmsResponse;
        try {
            sendSmsResponse = client.sendSmsWithOptions(sendSmsRequest, new RuntimeOptions());
        } catch (Exception e) {
            throw new SmsException("向短信网关发送消息失败:" + e.getMessage(), e);
        }
        SendSmsResponseBody body = sendSmsResponse.getBody();
        String sendCode = body.getCode();
        if (!Objects.equals("OK", sendCode)) {
            throw new SmsException("验证码发送失败:" + body.getMessage());
        }
    }

}
