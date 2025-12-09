package cn.ac.iscas.common.mybatis.test.controller;

import cn.ac.iscas.common.mybatis.test.service.TestTransactionService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2025/11/21 11:05
 */
@RestController
@RequestMapping("/test/transaction")
@RequiredArgsConstructor
//@ConditionalOnMybatis
public class TestTransactionController {
    private final TestTransactionService testTransactionService;

    @GetMapping("/single")
    public ResponseEntity<List<Map<String, Object>>> testSingleTransaction() {
        return ResponseEntity.ok(testTransactionService.testSingleTransaction());
    }

    @GetMapping("/multi")
    public ResponseEntity<Void> testMultiTransaction() {
        testTransactionService.testMultiTransaction();
        return ResponseEntity.ok();
    }

}
