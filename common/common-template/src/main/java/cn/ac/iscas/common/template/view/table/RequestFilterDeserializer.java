package cn.ac.iscas.common.template.view.table;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/12/5 11:12
 */

public class RequestFilterDeserializer extends JsonDeserializer<Map<String, List>> {

    private ObjectMapper objMapper = new ObjectMapper();

    @Override
    public Map<String, List> deserialize(JsonParser jsonParser, DeserializationContext context) throws IOException {
        Map<String, Object> map = objMapper.readValue(jsonParser, Map.class);
        Map<String, List> result = new HashMap<>();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object val = entry.getValue();
            if (!(val instanceof List)) {
                List list = new ArrayList();
                list.add(val);
                val = list;
            }
            result.put(entry.getKey(), (List) val);
        }
        return result;
    }
}
