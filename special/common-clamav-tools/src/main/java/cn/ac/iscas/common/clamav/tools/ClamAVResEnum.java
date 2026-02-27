package cn.ac.iscas.common.clamav.tools;

import lombok.Getter;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/8/7 9:48
 */
@Getter
public enum ClamAVResEnum {
    /**文件无病毒*/
    OK("stream: OK\u0000","ok",1,"文件无病毒"),
    /**文件太大*/
    ALLOCATE_MEMORY("stream: Can't allocate memory ERROR\u0000","allocate_memory",-1,"文件超出杀毒服务最大文件限制"),
    /**有病毒*/
    INFECTED("stream:INFECTED ","Infected",-1,"文件存在病毒");

    private String code;
    private String msg;
    private Integer result;
    private String desc;

    ClamAVResEnum(String code, String msg, Integer result, String desc) {
        this.code = code;
        this.msg = msg;
        this.result = result;
        this.desc = desc;
    }
}
