package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.test.db1.service.MysqlTable2Service;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.view.table.ComboboxData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zqw
 * @since 2025-11-21
 */
@RestController
@RequestMapping("/test/mysqlTable2")
//@ConditionalOnMybatis
public class MysqlTable2Controller {
    @Autowired
    private MysqlTable2Service mysqlTable2Service;

    @GetMapping("/children")
    public ResponseEntity<List<ComboboxData<Void>>> children() {
        return ResponseEntity.ok(List.of(ComboboxData.builder(Void.class).setValue("1").setLabel("李四").build()));
    }

}
