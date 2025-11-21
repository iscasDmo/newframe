package cn.ac.iscas.common.template.view.tree;

import cn.ac.iscas.common.template.exception.Exceptions;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2017/12/25 17:21
 **/
@SuppressWarnings("unused")
@Data
@ToString(callSuper = true)
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TreeResponseData<T> implements Serializable, Cloneable {

    @Schema(title = "显示名称")
    protected String label;

    @Schema(title = "对应ID", description = "目前ID与value一致")
    protected Object id;

    @Schema(title = "值", description = "目前ID与value一致")
    protected Object value;

    @Schema(title = "是否展开", description = "默认不展开")
    protected Boolean expanded = false;

    @Schema(title = "是否可选", description = "默认可选")
    protected Boolean selectable = true;

    @Schema(title = "是否选中", description = "默认不选中")
    protected Boolean selected = false;

    @Schema(title = "子节点", description = "子节点")
    protected List<TreeResponseData<T>> children = new ArrayList<>();

    @Schema(title = "前台path", description = "前台path")
    protected String path;

    @Schema(title = "是否为叶子节点", description = "是否为叶子节点")
    protected boolean isLeaf;

    /**
     * 当前节点对应的值(实体对象值)
     */
    protected T data;

    @Schema(title = "树的层级")
    protected Integer level;

    public static <T> TreeResponseDataBuilder<T> builder(Class<T> clazz) {
        return new TreeResponseDataBuilder<T>();
    }

    public static class TreeResponseDataBuilder<T> {
        private  TreeResponseData<T> treeResponseData = new TreeResponseData<>();

        public TreeResponseDataBuilder<T> setLabel(String label) {
            treeResponseData.label = label;
            return this;
        }

        public TreeResponseDataBuilder<T> setId(Object id) {
            treeResponseData.id = id;
            return this;
        }

        public TreeResponseDataBuilder<T> setValue(Object value) {
            treeResponseData.value = value;
            return this;
        }

        public TreeResponseDataBuilder<T> setExpanded(Boolean expanded) {
            treeResponseData.expanded = expanded;
            return this;
        }

        public TreeResponseDataBuilder<T> setSelectable(Boolean selectable) {
            treeResponseData.selectable = selectable;
            return this;
        }

        public TreeResponseDataBuilder<T> setSelected(Boolean selected) {
            treeResponseData.selected = selected;
            return this;
        }

        public TreeResponseDataBuilder<T> setChildren(List<TreeResponseData<T>> children) {
            treeResponseData.children = children;
            return this;
        }

        public TreeResponseDataBuilder<T> setPath(String path) {
            treeResponseData.path = path;
            return this;
        }

        public TreeResponseDataBuilder<T> setPath(boolean isLeaf) {
            treeResponseData.isLeaf = isLeaf;
            return this;
        }

        public TreeResponseDataBuilder<T> setData(T data) {
            treeResponseData.data = data;
            return this;
        }

        public TreeResponseDataBuilder<T> setLevel(Integer level) {
            treeResponseData.level = level;
            return this;
        }

        public TreeResponseData<T> build() {
            return treeResponseData;
        }

    }

    public static <T> TreeResponseData<T> newInstance(Class<T> tClass) {
        return newInstance(true, tClass);
    }

    public static <T> TreeResponseData<T> newInstance(boolean childIsNull, Class<T> tClass) {
        TreeResponseData<T> treeData = new TreeResponseData<>();
        if (!childIsNull) {
            treeData.setChildren(new ArrayList<>());
        }
        return treeData;
    }

    @SuppressWarnings({"rawtypes", "MethodDoesntCallSuperMethod"})
    @Override
    public TreeResponseData clone() {

        ByteArrayOutputStream byteOut;
        ObjectOutputStream objOut = null;
        ByteArrayInputStream byteIn;
        ObjectInputStream objIn = null;
        try {
            byteOut = new ByteArrayOutputStream();
            objOut = new ObjectOutputStream(byteOut);
            objOut.writeObject(this);
            byteIn = new ByteArrayInputStream(byteOut.toByteArray());
            objIn = new ObjectInputStream(byteIn);
            return (TreeResponseData) objIn.readObject();
        } catch (IOException e) {
            throw Exceptions.runtimeException("Clone Object failed in IO.", e);
        } catch (ClassNotFoundException e) {
            throw Exceptions.runtimeException("Class not found.", e);
        } finally {
            try {
                if (objOut != null) {
                    objOut.close();
                }
                if (objIn != null) {
                    objIn.close();
                }
            } catch (IOException ignored) {
            }
        }
    }
}
