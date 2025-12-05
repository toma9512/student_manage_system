package com.korit.student_manage_system.controller.student;

import com.korit.student_manage_system.dto.SigninReqDto;
import com.korit.student_manage_system.dto.student.SignupReqDto;
import com.korit.student_manage_system.service.student.StudentAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/auth")
public class StudentAuthController {
    @Autowired
    private StudentAuthService studentAuthService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupReqDto signupReqDto) {
        return ResponseEntity.ok(studentAuthService.signup(signupReqDto));
    }

    @GetMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninReqDto signinReqDto) {
        return ResponseEntity.ok((studentAuthService.signin(signinReqDto)));
    }
}
