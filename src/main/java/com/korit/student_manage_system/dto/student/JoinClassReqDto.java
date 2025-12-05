package com.korit.student_manage_system.dto.student;

import com.korit.student_manage_system.entity.StdtCls;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JoinClassReqDto {
    private Integer userId;
    private Integer clsId;

    public StdtCls toEntity() {
        return StdtCls.builder()
                .userId(userId)
                .clsId(clsId)
                .build();
    }
}
