package com.md.basePlatform.controller;

import com.md.basePlatform.common.Result;
import com.md.basePlatform.domain.Uav;
import com.md.basePlatform.exception.ServiceException;
import com.md.basePlatform.service.impl.UavServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API 控制器 — 全部以 /api 开头
 */
@RestController
@RequestMapping("/api")
public class ApiController {

    private final UavServiceImpl uavService;

    public ApiController(UavServiceImpl uavService) {
        this.uavService = uavService;
    }

    // ===== 登录认证 =====

    @PostMapping("/login")
    public Result<String> login(@RequestBody LoginForm form, HttpSession session) {
        if ("admin".equals(form.getUsername()) && "admin".equals(form.getPassword())) {
            session.setAttribute("user", "admin");
            return Result.success("登录成功");
        }
        throw new ServiceException("用户名或密码错误");
    }

    @GetMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.invalidate();
        return Result.success();
    }

    // ===== 无人机 CRUD =====

    @GetMapping("/drones")
    public Result<List<Uav>> list(@RequestParam(required = false) String keyword) {
        List<Uav> list = uavService.selectList(keyword);
        return Result.success(list);
    }

    @PostMapping("/drones")
    public Result<Uav> autoGenerate() {
        Uav uav = uavService.generateRandom();
        return Result.success(uav);
    }

    @PostMapping("/drones/manual")
    public Result<Uav> manualCreate(@RequestBody Uav uav) {
        uavService.insert(uav);
        return Result.success(uav);
    }

    @GetMapping("/drones/{id}")
    public Result<Uav> getById(@PathVariable Long id) {
        return Result.success(uavService.selectById(id));
    }

    @PutMapping("/drones/{id}")
    public Result<Uav> update(@PathVariable Long id, @RequestBody Uav uav) {
        uav.setId(id);
        uavService.update(uav);
        return Result.success(uav);
    }

    @DeleteMapping("/drones/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        uavService.deleteById(id);
        return Result.success();
    }

    // ===== 登录表单 =====

    static class LoginForm {
        private String username;
        private String password;
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
