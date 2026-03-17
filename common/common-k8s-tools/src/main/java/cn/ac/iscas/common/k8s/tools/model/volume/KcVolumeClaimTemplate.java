package cn.ac.iscas.common.k8s.tools.model.volume;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;

/**
 * 存储卷声明
 *
 * @author zhuquanwen

 * @date 2021/3/22 19:19
 
 */
@Data
@Accessors(chain = true)
public class KcVolumeClaimTemplate {
    /**名称*/
    private String name;

    /**存储类*/
    private String storageClass;

    /**读写模式*/
    private List<String> accessModes = new ArrayList<>();

    /**资源大小(GB)*/
    private double storage;

}
