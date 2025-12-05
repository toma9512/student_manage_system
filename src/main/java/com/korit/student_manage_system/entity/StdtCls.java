package com.korit.student_manage_system.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StdtCls {
    private Integer stdtClsId;
    private Integer userId;
    private Integer clsId;
    private LocalDateTime createDt;
    private LocalDateTime updateDt;

    private Cls cls;
}
