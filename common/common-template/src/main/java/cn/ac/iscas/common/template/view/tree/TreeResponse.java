package cn.ac.iscas.common.template.view.tree;

import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author zhuquanwen
 * @date 2017/12/25 17:19
 **/
@SuppressWarnings("rawtypes")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Accessors(chain = true)
public class TreeResponse<T> extends ResponseEntity<TreeResponseData<T>> implements Serializable{

    /**重写*/
    @Override
    public TreeResponse<T> setValue(TreeResponseData<T> treeResponseData) {
        this.value = treeResponseData;
        return this;
    }

    public static <T> TreeResponse<T> ok(TreeResponseData<T> treeResponseData) {
        return new TreeResponse<T>().setValue(treeResponseData);
    }

}
