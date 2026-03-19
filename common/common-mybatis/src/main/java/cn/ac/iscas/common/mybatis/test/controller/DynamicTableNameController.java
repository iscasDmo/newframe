package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.extension.aop.DynamicTableNameHolder;
import cn.ac.iscas.common.mybatis.test.db1.model.DynamicTableName;
import cn.ac.iscas.common.mybatis.test.db1.service.DynamicTableNameService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/25 14:29
 */
@RestController
@RequestMapping("/test/dynamicTableName")
//@ConditionalOnMybatis
@RequiredArgsConstructor
public class DynamicTableNameController {
    private final DynamicTableNameService dynamicTableNameService;
    @GetMapping("/2025")
    public ResponseEntity<List<DynamicTableName>> table2025() {
        try {
            DynamicTableNameHolder.set("dynamic_table_name_2025");
            return ResponseEntity.ok(dynamicTableNameService.list());
        } finally {
            DynamicTableNameHolder.remove();
        }

    }

    @GetMapping("/2026")
    public ResponseEntity<List<DynamicTableName>> table2026() {
        try {
            DynamicTableNameHolder.set("dynamic_table_name_2026");
            return ResponseEntity.ok(dynamicTableNameService.list());
        } finally {
            DynamicTableNameHolder.remove();
        }

    }
}
