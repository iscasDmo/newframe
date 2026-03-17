package cn.ac.iscas.common.k8s.tools.model.volume;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.LinkedHashMap;

/**
 *
 * @author zhuquanwen

 * @date 2019/12/9 14:51

 */
@SuppressWarnings("Lombok")
@Data
@Accessors(chain = true)
public class KcVoSecreteParam extends KcVolumeParam {
    /**
     * secret
     * */
    private String secret;

    /**
     * key to path
     * */
    private LinkedHashMap<String, String> keyToPath;

}
