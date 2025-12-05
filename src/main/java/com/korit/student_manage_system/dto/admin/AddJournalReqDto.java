package com.korit.student_manage_system.dto.admin;

import com.korit.student_manage_system.entity.Cls;
import com.korit.student_manage_system.entity.StdtJrnl;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddJournalReqDto {
    private Integer userId;
    private String jrnlContent;

    public StdtJrnl toEntity() {
        return StdtJrnl.builder()
                .userId(userId)
                .jrnlContent(jrnlContent)
                .build();
    }

}
