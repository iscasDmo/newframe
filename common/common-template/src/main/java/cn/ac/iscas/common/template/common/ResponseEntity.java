package cn.ac.iscas.common.template.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Objects;

/**
 * @author zhuquanwen
 * @date 2017/12/25 16:41
 **/
@SuppressWarnings("AlibabaLowerCamelCaseVariableNaming")
@Data
@ToString(callSuper = true)
@Accessors(chain = true)
@AllArgsConstructor
public class ResponseEntity<T> implements Serializable {

    /**
     * http状态码
     */
    @Schema(title = "状态码", description = "200：正常；401：未登陆；403：没有权限；400：请求参数校验失败；500：服务器内部错误")
    protected Integer status = 200;
    /**
     * 给予用户提示的信息
     */
    @Schema(title = "用户提示信息", description = "如果为非200的返回，可以将此message提示给用户")
    protected String message;

    /**
     * 出现错误的详细描述(调试)
     */
    @Schema(title = "描述", description = "错误详细描述")
    protected String desc;

    /**
     * 异常堆栈信息
     * */
    @Schema(title = "异常栈信息", description = "后端的异常栈信息，如果过长，只截取前面一部分")
    protected String stackTrace;

    /**
     * 返回值
     */
    protected T value;

    /**
     * 访问URL
     */
    @Schema(title = "请求URI")
    protected String requestURL;

    /**
     * 当前接口访问耗时
     * */
    @Schema(title = "耗时(毫秒)")
    protected long tookInMillis;

    public ResponseEntity(Integer status, String message) {
        super();
        this.status = status;
        this.message = message;
    }

    public ResponseEntity() {
        super();
        this.message = "操作成功";
    }

    public ResponseEntity(String message){
        super();
        this.message = message;
    }

    public static <T> ResponseEntity<T> ok(T value) {
        return Objects.isNull(value) ? new ResponseEntity<>() : new ResponseEntity<T>().setValue(value);
    }

    public static <T> ResponseEntity<T> ok() {
        return ok(null);
    }

    public static ResponseEntity<Void> error(int status, String message, Exception e) {
        ResponseEntity<Void> res = new ResponseEntity<>(status, message);
        res.setDesc(e.getMessage());
        return res;
    }


}
