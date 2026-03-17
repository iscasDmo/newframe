package cn.ac.iscas.common.harbor.tools.model;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * Harbor健康状况
 *
 * @author zhuquanwen

 * @date 2020/12/8 18:52
 
 */
@Data
@Accessors(chain = true)
public class ModuleHealth {
    /**组件名称*/
    private String name;
    /**组件名称*/
    private String status;
}
