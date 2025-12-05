package com.korit.student_manage_system.controller.admin;

import com.korit.student_manage_system.dto.SigninReqDto;
import com.korit.student_manage_system.dto.admin.SignupReqDto;
import com.korit.student_manage_system.service.admin.AdminAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/auth")
public class AdminAuthController {
    @Autowired
    private AdminAuthService adminAuthService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupReqDto signupReqDto) {
        return ResponseEntity.ok(adminAuthService.signup(signupReqDto));
    }

    @GetMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninReqDto signinReqDto) {
        return ResponseEntity.ok(adminAuthService.signin(signinReqDto));
    }
}
