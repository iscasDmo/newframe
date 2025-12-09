package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.mapper.common.DynamicMapper;
import cn.ac.iscas.common.mybatis.test.db1.model.MysqlTable1;
import cn.ac.iscas.common.mybatis.test.db1.service.MysqlTable1Service;
import cn.ac.iscas.common.template.common.ResponseEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
@RequestMapping("/test/mysqlTable1")
//@ConditionalOnMybatis
public class MysqlTable1Controller {
    @Autowired
    private MysqlTable1Service mysqlTable1Service;

    @PutMapping
    public ResponseEntity<Void> add(@RequestBody MysqlTable1 demoTable1) {
        mysqlTable1Service.save(demoTable1);
        return ResponseEntity.ok();
    }

    @PostMapping
    public ResponseEntity<Void> edit(@RequestBody MysqlTable1 demoTable1) {
        mysqlTable1Service.updateById(demoTable1);
        return ResponseEntity.ok();
    }

    @GetMapping("/list")
    public ResponseEntity<List<MysqlTable1>> list() {
        List<MysqlTable1> demoTable1s = mysqlTable1Service.list();
        return ResponseEntity.ok(demoTable1s);
    }

    @GetMapping("/page")
    public ResponseEntity<List<MysqlTable1>> page(int pageNumber, int pageSize) {
        Page<MysqlTable1> page = mysqlTable1Service.page(new Page<>(pageNumber, pageSize));
        return ResponseEntity.ok(page.getRecords());
    }

    @GetMapping("/truncate")
    public ResponseEntity<Void> truncate() {
        ((DynamicMapper)mysqlTable1Service.getBaseMapper()).truncate();
        return ResponseEntity.ok();
    }

    @GetMapping("/listAll")
    public ResponseEntity<List<MysqlTable1>> listAll() {
        List<MysqlTable1> demoTable1s = mysqlTable1Service.listAll();
        return ResponseEntity.ok(demoTable1s);
    }

}
