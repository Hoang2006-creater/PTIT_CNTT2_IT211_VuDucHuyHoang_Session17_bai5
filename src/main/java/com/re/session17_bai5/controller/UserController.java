package com.re.session17_bai5.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class UserController {

    @GetMapping("/{userId}")
    @PreAuthorize("#userId == authentication.name or hasRole('ADMIN')")
    public String viewProfile(@PathVariable String userId) {
        return "Thông tin profile của " + userId;
    }

    @PutMapping("/{userId}")
    @PreAuthorize("#userId == authentication.name")
    public String updateProfile(@PathVariable String userId) {
        return "Profile của " + userId + " đã được cập nhật.";
    }

    @GetMapping("/all")
    @Secured("ROLE_ADMIN")
    public String listAllUsers() {
        return "Danh sách toàn bộ người dùng (chỉ ADMIN).";
    }

    @GetMapping("/stats")
    @Secured("ROLE_ADMIN")
    public String systemStats() {
        return "Thống kê hệ thống cho ADMIN.";
    }
}
