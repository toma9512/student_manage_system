package com.korit.student_manage_system.dto.admin;

import com.korit.student_manage_system.entity.StdtJrnl;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ModifyJournalReqDto {
    private Integer stdtJrnlId;
    private String jrnlContent;

    public StdtJrnl toEntity() {
        return StdtJrnl.builder()
                .stdtJrnlId(stdtJrnlId)
                .jrnlContent(jrnlContent)
                .build();
    }
}
