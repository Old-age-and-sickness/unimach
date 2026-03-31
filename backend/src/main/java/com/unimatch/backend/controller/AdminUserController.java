package com.unimatch.backend.controller;

import com.unimatch.backend.domain.User;
import com.unimatch.backend.service.AdminUserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/users")
public class AdminUserController {

    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    @PostMapping("/{userId}/suspend")
    public User suspendUser(@PathVariable Long userId) {
        return adminUserService.suspendUser(userId);
    }

    @PostMapping("/{userId}/unsuspend")
    public User unsuspendUser(@PathVariable Long userId) {
        return adminUserService.unsuspendUser(userId);
    }
}