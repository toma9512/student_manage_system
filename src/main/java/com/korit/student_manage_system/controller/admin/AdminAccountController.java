package com.korit.student_manage_system.controller.admin;

import com.korit.student_manage_system.dto.ChangePasswordReqDto;
import com.korit.student_manage_system.security.model.Principal;
import com.korit.student_manage_system.service.admin.AdminAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/account")
public class AdminAccountController {
    @Autowired
    private AdminAccountService adminAccountService;

    @PostMapping("/change/password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordReqDto changePasswordReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(adminAccountService.changePassword(changePasswordReqDto, principal));
    }

    @PostMapping("/remove/student")
    public ResponseEntity<?> removeStudent(@RequestParam Integer userId, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(adminAccountService.removeStudent(userId, principal));
    }
}
