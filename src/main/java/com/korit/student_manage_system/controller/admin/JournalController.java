package com.korit.student_manage_system.controller.admin;

import com.korit.student_manage_system.dto.admin.AddJournalReqDto;
import com.korit.student_manage_system.dto.admin.ModifyJournalReqDto;
import com.korit.student_manage_system.security.model.Principal;
import com.korit.student_manage_system.service.admin.JournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/journal")
public class JournalController {
    @Autowired
    private JournalService journalService;

    @GetMapping("/get")
    private ResponseEntity<?> getJournal(@RequestParam Integer stdtJrnlId, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(journalService.getJournal(stdtJrnlId, principal));
    }

    @GetMapping("/getList")
    public ResponseEntity<?> getJournalList(@RequestParam Integer userId, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(journalService.getJournalList(userId, principal));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addJournal(@RequestBody AddJournalReqDto addJournalReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(journalService.addJournal(addJournalReqDto, principal));
    }

    @PostMapping("/modify")
    public ResponseEntity<?> modifyJournal(@RequestBody ModifyJournalReqDto modifyJournalReqDto, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(journalService.modifyJournal(modifyJournalReqDto, principal));
    }

    @PostMapping("/remove")
    public ResponseEntity<?> removeJournal(@RequestParam Integer stdtJrnlId, @AuthenticationPrincipal Principal principal) {
        return ResponseEntity.ok(journalService.removeJournal(stdtJrnlId, principal));
    }
}
