package com.korit.student_manage_system.controller.student;

import com.korit.student_manage_system.dto.student.CancelClassReqDto;
import com.korit.student_manage_system.dto.student.JoinClassReqDto;
import com.korit.student_manage_system.security.model.Principal;
import com.korit.student_manage_system.service.student.StudentClsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/cls")
public class StudentClsController {
    @Autowired
    private StudentClsService studentClsService;

    @GetMapping("/get")
    public ResponseEntity<?> getStdtClassList(@RequestParam Integer userId, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(studentClsService.getStdtClassList(userId, principal));
    }

    @PostMapping("/join")
    public ResponseEntity<?> joinClass(@RequestBody JoinClassReqDto joinClassReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(studentClsService.joinClass(joinClassReqDto, principal));
    }

    @PostMapping("/cancel")
    public ResponseEntity<?> cancelClass(@RequestBody CancelClassReqDto cancelClassReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(studentClsService.cancelClass(cancelClassReqDto, principal));
    }
}
