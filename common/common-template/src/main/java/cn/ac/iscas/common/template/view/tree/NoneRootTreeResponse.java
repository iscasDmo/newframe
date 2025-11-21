package cn.ac.iscas.common.template.view.tree;

import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * 没有根目录的树
 * @author zhuquanwen
 * @date 2024/12/06
 **/
@SuppressWarnings("rawtypes")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Accessors(chain = true)
public class NoneRootTreeResponse extends ResponseEntity<List<TreeResponseData>> implements Serializable{

    /**重写*/
    @Override
    public NoneRootTreeResponse setValue(List<TreeResponseData> treeResponseDatas) {
        this.value = treeResponseDatas;
        return this;
    }

    public static NoneRootTreeResponse ok(List<TreeResponseData> treeResponseDatas) {
        return new NoneRootTreeResponse().setValue(treeResponseDatas);
    }

}
