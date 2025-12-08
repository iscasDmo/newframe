package cn.ac.iscas.common.mybatis.toolkit;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import cn.ac.iscas.common.template.view.tree.TreeResponseData;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 生成树的工具类
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/12/6 17:28
 */
@Component
public class TreeOperateUtils {

    public static List<TreeResponseData<Map>> createTree(DynamicMapper dynamicMapper, String tableName, String valueCol,
                                                         String pValueCol, String labelCol) {
        String sql = "SELECT * FROM " + tableName;
        List<Map> list = dynamicMapper.selectBySql(sql);
        Map<Object, List<Map<String, Object>>> groupMap = new HashMap<>();
        // 以pid为key，分组
        list.forEach(map -> {
            Object o = map.get(pValueCol);
            groupMap.putIfAbsent(o, new ArrayList<>()).add(map);
        });

        // 生成TreeResponseData
        Map<Object, List<TreeResponseData<Map>>> treeMap = new HashMap<>();
        groupMap.forEach((k, children) -> {
            List<TreeResponseData<Map>> treeResponseDataList = children.stream()
                    .map(child -> TreeResponseData.builder(Map.class)
                    .setLabel((String) child.get(labelCol))
                    .setValue(child.get(valueCol))
                    .build()).toList();
            treeMap.put(k, new ArrayList<>(treeResponseDataList));
        });
        return doCreateTree(treeMap, null, valueCol);
    }

    private static List<TreeResponseData<Map>> doCreateTree(Map<Object, List<TreeResponseData<Map>>> treeMap,
                                                            Object pid, Object valueCol) {
        List<TreeResponseData<Map>> treeResponseDataList = treeMap.get(pid);
        if (CollectionUtils.isNotEmpty(treeResponseDataList)) {
            for (TreeResponseData<Map> mapTreeResponseData : treeResponseDataList) {
                // 构建子节点
                Object id = mapTreeResponseData.getData().get(valueCol);
                List<TreeResponseData<Map>> subTreeResponseDataList = doCreateTree(treeMap, id, valueCol);
                if (CollectionUtils.isNotEmpty(subTreeResponseDataList)) {
                    mapTreeResponseData.setChildren(subTreeResponseDataList);
                }
            }
            return treeResponseDataList;
        }
        return null;
    }
}
