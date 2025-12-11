package cn.ac.iscas.common.web.config.norepeat.submit;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/11 13:52
 */

public class NoRepeatSubmits {
    public static final Map<String, String> REQUESTS = new ConcurrentHashMap<>();
}
