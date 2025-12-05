package com.korit.student_manage_system.controller.student;

import com.korit.student_manage_system.dto.ChangePasswordReqDto;
import com.korit.student_manage_system.security.model.Principal;
import com.korit.student_manage_system.service.student.StudentAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student/account")
public class StudentAccountController {
    @Autowired
    private StudentAccountService studentAccountService;

    @PostMapping("/change/password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordReqDto changePasswordReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(studentAccountService.changePassword(changePasswordReqDto, principal));
    }
}
