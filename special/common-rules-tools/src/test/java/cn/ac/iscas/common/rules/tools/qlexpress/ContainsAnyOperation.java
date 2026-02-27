package cn.ac.iscas.common.rules.tools.qlexpress;

import com.ql.util.express.Operator;

import java.util.Arrays;
import java.util.List;

/**
 * 自定义操作函数
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/11/7 16:58
 */

public class ContainsAnyOperation extends Operator {
    @Override
    public Object executeInner(Object[] params) throws Exception {
        if (params == null || params.length < 2) {
            throw new Exception("参数个数必须大于2");
        }
        String str = params[0].toString();
        List<String> listStrs = Arrays.stream(params).skip(1)
                .map(String::valueOf).toList();
        for (String listStr : listStrs) {
            if (str.contains(listStr)) {
                return true;
            }
        }
        return false;
    }
}
