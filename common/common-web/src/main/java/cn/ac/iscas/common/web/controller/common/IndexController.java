package cn.ac.iscas.common.web.controller.common;

import cn.ac.iscas.common.tools.core.runtime.RuntimeUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 首页
 * @author zhuquanwen
 * @date 2021/6/4 10:34
 */
@SuppressWarnings("unused")
@Controller
public class IndexController {

    @GetMapping("/")
    @ResponseBody
    public String index() {
        return "welcome visit newframe，PID:" + RuntimeUtils.getCurrentPid();
    }

    @GetMapping("/help")
    public String help() {
        return "index";
    }
}
