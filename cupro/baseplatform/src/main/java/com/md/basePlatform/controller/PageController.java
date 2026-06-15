package com.md.basePlatform.controller;

import com.md.basePlatform.domain.Uav;
import com.md.basePlatform.service.impl.UavServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 页面路由控制器 — 返回 Thymeleaf 页面
 */
@Controller
public class PageController {

    private final UavServiceImpl uavService;

    public PageController(UavServiceImpl uavService) {
        this.uavService = uavService;
    }

    @GetMapping("/")
    public String root(HttpSession session) {
        return "redirect:/drones";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/drones")
    public String droneList() {
        return "drones";
    }

    @GetMapping("/drones/edit/{id}")
    public String droneEdit(@PathVariable Long id, ModelMap mmap) {
        Uav uav = uavService.selectById(id);
        mmap.put("uav", uav);
        return "drone-edit";
    }
}
