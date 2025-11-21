package cn.ac.iscas.common.tools.core.object;

/**
 *
 * @author zhuquanwen
 * @date 2020/3/18 15:53
 * 
 */
public enum TestEnum {
    A(1, "xxx"),
    B(2, "yyy");
    private int val;
    private String desc;

    public int getVal() {
        return val;
    }

    public String getDesc() {
        return desc;
    }
    TestEnum(int val, String desc) {
        this.val = val;
        this.desc = desc;
    }
}
