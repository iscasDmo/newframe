package cn.ac.iscas.biz.business.controller;

import cn.ac.iscas.common.web.util.SpringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *

 * @author zhuquanwen
 * @date 2026/3/16 16:57
 */
@RestController
@RequestMapping
public class IpController {
    @GetMapping("/test-ip")
    public String getIp() {
        return SpringUtils.getRemoteAddr();
    }
}
