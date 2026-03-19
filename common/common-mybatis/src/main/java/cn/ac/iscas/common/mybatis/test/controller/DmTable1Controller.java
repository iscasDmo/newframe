package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.test.db2.model.DmTable1;
import cn.ac.iscas.common.mybatis.test.db2.service.DmTable1Service;
import cn.ac.iscas.common.template.common.ResponseEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/24 13:23
 */
@RestController
@RequestMapping("/test/dmTable1")
@RequiredArgsConstructor
//@ConditionalOnMybatis
public class DmTable1Controller {
    private final DmTable1Service dmTable1Service;

    @GetMapping("/page")
    public ResponseEntity<List<DmTable1>> page(int pageNumber, int pageSize) {
        Page<DmTable1> page = dmTable1Service.testPage(pageNumber, pageSize);
        return ResponseEntity.ok(page.getRecords());
    }

    @GetMapping("/list")
    public ResponseEntity<List<DmTable1>> list() {
        List<DmTable1> dmTable1s = dmTable1Service.list();
        return ResponseEntity.ok(dmTable1s);
    }
}
