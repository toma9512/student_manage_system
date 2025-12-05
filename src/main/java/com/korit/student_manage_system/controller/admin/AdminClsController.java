package com.korit.student_manage_system.controller.admin;

import com.korit.student_manage_system.dto.admin.ModifyClassReqDto;
import com.korit.student_manage_system.dto.admin.AddClassReqDto;
import com.korit.student_manage_system.security.model.Principal;
import com.korit.student_manage_system.service.admin.AdminClsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/cls")
public class AdminClsController {
    @Autowired
    private AdminClsService adminClsService;

    @GetMapping("/get")
    public ResponseEntity<?> getClassList(@AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(adminClsService.getClassList(principal));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addClass(@RequestBody AddClassReqDto addClassReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(adminClsService.addClass(addClassReqDto, principal));
    }

    @PostMapping("/modify")
    public ResponseEntity<?> modifyClass(@RequestBody ModifyClassReqDto modifyClassReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(adminClsService.modifyClass(modifyClassReqDto, principal));
    }

    @PostMapping("/remove")
    public ResponseEntity<?> removeClass(@RequestParam Integer clsId, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(adminClsService.removeClass(clsId, principal));
    }
}
