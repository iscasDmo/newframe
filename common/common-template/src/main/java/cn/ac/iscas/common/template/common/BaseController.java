package cn.ac.iscas.common.template.common;


import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.tree.TreeResponse;

/**
 * Controller基础控制类
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2018/7/16
 * @since jdk1.8
 */
@SuppressWarnings({"rawtypes", "unused"})
public class BaseController {
    private static final ResponseEntity<Void> EMPTY_RES = new ResponseEntity<>();

    /**
     * 获取空的返回
     * @since jdk11
     * @date 2022/5/24
     * @return cn.ac.iscas.dmo.template.common.ResponseEntity
     */
    public ResponseEntity<Void> emptyRes() {
        return BaseController.EMPTY_RES;
    }

    /**
     * 获取返回模板
     * @since jdk1.8
     * @date 2018/7/16
     * @return cn.ac.iscas.template.common.ResponseEntity
     */
    public ResponseEntity getResponse() {
        return new ResponseEntity();
    }


    /**
     * 获取返回模板
     * @since jdk1.8
     * @date 2018/7/16
     * @param tClass 返回的泛型Class
     * @return cn.ac.iscas.template.common.ResponseEntity
     */
    @SuppressWarnings("unused")
    public <T> ResponseEntity<T> getResponse(Class<T> tClass) {
        return new ResponseEntity<>();
    }

    /**
     * 获取树返回模板
     * @since jdk1.8
     * @date 2021/11/27
     * @return cn.ac.iscas.template.common.TreeResponse
     */
    public TreeResponse getTreeResponse() {
        return new TreeResponse();
    }

    /**
     * 获取表头返回模板
     * @since jdk1.8
     * @date 2021/11/27
     * @return cn.ac.iscas.template.common.TableHeaderResponse
     */
    public TableHeaderResponse getTableHeaderResponse() {
        return new TableHeaderResponse();
    }

    /**
     * 获取表返回模板
     * @since jdk1.8
     * @date 2021/11/27
     * @return cn.ac.iscas.template.common.TableResponse
     */
    public TableResponse getTableResponse() {
        return new TableResponse();
    }

}
