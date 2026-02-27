package cn.ac.iscas.common.rules.tools.aviator;

import com.googlecode.aviator.runtime.function.AbstractFunction;
import com.googlecode.aviator.runtime.function.FunctionUtils;
import com.googlecode.aviator.runtime.type.AviatorBoolean;
import com.googlecode.aviator.runtime.type.AviatorObject;

import java.util.Map;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/11/7 17:35
 */

public class ContainsAnyFunction extends AbstractFunction {
    @Override
    public String getName() {
        return "containsAny";
    }

    @Override
    public AviatorObject call(Map<String, Object> env, AviatorObject arg1, AviatorObject arg2, AviatorObject arg3) {
        String str = FunctionUtils.getStringValue(arg1, env);
        String str1 = FunctionUtils.getStringValue(arg2, env);
        String str2 = FunctionUtils.getStringValue(arg3, env);
        return AviatorBoolean.valueOf(str.contains(str1) || str.contains(str2));
    }



}
