package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.test.model.DemoTable1;
import cn.ac.iscas.common.mybatis.test.service.DemoTable1Service;
import cn.ac.iscas.common.template.common.ResponseEntity;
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
@RequestMapping("/test/demoTable1")
public class DemoTable1Controller {
    @Autowired
    private DemoTable1Service demoTable1Service;

    @PutMapping
    public ResponseEntity<Void> add(@RequestBody DemoTable1 demoTable1) {
        demoTable1Service.save(demoTable1);
        return ResponseEntity.ok();
    }

    @PostMapping
    public ResponseEntity<Void> edit(@RequestBody DemoTable1 demoTable1) {
        demoTable1Service.updateById(demoTable1);
        return ResponseEntity.ok();
    }

    @GetMapping
    public ResponseEntity<List<DemoTable1>> search() {
        List<DemoTable1> demoTable1s = demoTable1Service.list();
        return ResponseEntity.ok(demoTable1s);
    }

}
