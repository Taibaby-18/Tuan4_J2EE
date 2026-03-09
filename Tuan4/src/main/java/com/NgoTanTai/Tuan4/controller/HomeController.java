package com.NgoTanTai.Tuan4.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Dùng RestController để in thẳng text ra trình duyệt cho lẹ, khỏi cần file HTML
public class HomeController {

    @GetMapping("/home")
    public String home(Authentication authentication) {
        // Lấy quyền (role) của tài khoản đang đăng nhập
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("UNKNOWN");

        // Spring Security tự động thêm tiền tố ROLE_ vào trước tên role
        if (role.equals("ROLE_ADMIN")) {
            return "<h1>Giao diện của ADMIN</h1><p>Chào sếp, sếp có toàn quyền quản trị!</p>";
        } else if (role.equals("ROLE_USER")) {
            return "<h1>Giao diện của USER</h1><p>Chào bạn, bạn đang đăng nhập với tư cách khách hàng.</p>";
        } else {
            return "Xin chào!";
        }
    }
}