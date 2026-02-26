//package cn.ac.iscas.common.mybatis.extension.tableinfo;
//
//import com.baomidou.mybatisplus.core.metadata.TableInfo;
//import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
//import jakarta.annotation.PostConstruct;
//import org.springframework.stereotype.Component;
//
//import java.lang.reflect.Field;
//import java.util.Map;
//
///**
// *
// * @author zhuquanwen
// * @version 1.0
// * @date 2026/2/24 16:02
// */
//@Component
//public class CustomTableInfoConfig {
//    /**
//     * 初始化时替换 TableInfoHelper 中的表信息缓存
//     */
//    @PostConstruct
//    @SuppressWarnings("unchecked")
//    public void replaceTableInfo() throws Exception {
//        // 获取 TableInfoHelper 中的静态缓存 Map
//        Field tableInfoCacheField = TableInfoHelper.class.getDeclaredField("TABLE_INFO_CACHE");
//        tableInfoCacheField.setAccessible(true);
//        Map<Class<?>, TableInfo> originalCache = (Map<Class<?>, TableInfo>) tableInfoCacheField.get(null);
//
//        // 遍历缓存，替换为自定义 TableInfo
//        for (Map.Entry<Class<?>, TableInfo> entry : originalCache.entrySet()) {
//            originalCache.put(entry.getKey(), new CustomTableInfo(entry.getValue()));
//        }
//        System.out.println(111);
//    }
//}
