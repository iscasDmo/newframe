package cn.ac.iscas.common.web.config.norepeat.submit;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 *
 *
 * @author zhuquanwen
 * @date 2019/5/27 22:03
 */
@Data
@AllArgsConstructor
public class NoRepeatSubmitBean {
    private NoRepeatSubmitLockType lockType;
}
