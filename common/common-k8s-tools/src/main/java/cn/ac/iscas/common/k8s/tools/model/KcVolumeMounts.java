package cn.ac.iscas.common.k8s.tools.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 挂载点
 *
 * @author zhuquanwen

 * @date 2019/12/9 14:37
 
 */
@Data
@Accessors(chain = true)
public class KcVolumeMounts {

    /**
     * 名称
     * */
    private String name;

    /**
     * 挂载在容器内的目录
     * */
    private String mountPath;

    /**
     * 子目录
     * */
    private String subPath;

    /**
     * 读写模式
     * */
    private boolean readOnly = false;

}
