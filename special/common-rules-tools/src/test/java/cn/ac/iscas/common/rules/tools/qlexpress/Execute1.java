package cn.ac.iscas.common.rules.tools.qlexpress;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/11/7 15:11
 */

public class Execute1 implements IExecute{
    @Override
    public int execute(int a, int b) {
        throw new RuntimeException("234");
//        return a + b;
    }
}
