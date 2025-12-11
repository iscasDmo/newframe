package cn.ac.iscas.common.web.model.auth;

import lombok.Data;

import java.io.Serializable;
import java.security.Principal;

/**
 *
 * @author zhuquanwen
 * @date 2025/12/11 15:54
 */
@Data
public class BaseUser implements Principal, Serializable {
    private String username;

    @Override
    public String getName() {
        return username;
    }

}
