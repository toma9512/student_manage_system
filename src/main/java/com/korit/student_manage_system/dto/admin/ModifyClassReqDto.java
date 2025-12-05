package com.korit.student_manage_system.dto.admin;

import com.korit.student_manage_system.entity.Cls;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ModifyClassReqDto {
    private Integer clsId;
    private String clsName;
    private String clsDscpt;

    public Cls toEntity() {
        return Cls.builder()
                .clsId(clsId)
                .clsName(clsName)
                .clsDscpt(clsDscpt)
                .build();
    }
}
