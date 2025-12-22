package cn.ac.iscas.common.web.test.controller;

import cn.ac.iscas.common.template.common.ResponseEntity;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2022/2/21 14:29
 * @since jdk1.8
 */
@RestController
@RequestMapping("/api/sign")
public class ApiSignControllerTest {

    @GetMapping("/t1")
    public ResponseEntity t1(HttpServletRequest request, String username, String password) throws IOException {
        return ResponseEntity.ok("username=" + username + "&password=" + password);
    }

    @PostMapping("/t2")
    public ResponseEntity t2(HttpServletRequest request, @RequestBody Map<String, Object> body) throws IOException {
        return ResponseEntity.ok(body);
    }
}
