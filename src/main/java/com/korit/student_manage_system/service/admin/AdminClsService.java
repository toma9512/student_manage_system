package com.korit.student_manage_system.service.admin;

import com.korit.student_manage_system.dto.ApiRespDto;
import com.korit.student_manage_system.dto.admin.ModifyClassReqDto;
import com.korit.student_manage_system.dto.admin.AddClassReqDto;
import com.korit.student_manage_system.repository.ClsRepository;
import com.korit.student_manage_system.security.model.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminClsService {
    @Autowired
    private ClsRepository clsRepository;

    public ApiRespDto<?> getClassList(Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        return new ApiRespDto<>("success", "수업 목록 조회", clsRepository.getClassList());
    }

    public ApiRespDto<?> addClass(AddClassReqDto addClassReqDto, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        clsRepository.addClass(addClassReqDto.toEntity());

        return new ApiRespDto<>("success", "수업 추가 완료", null);
    }

    public ApiRespDto<?> modifyClass(ModifyClassReqDto modifyClassReqDto, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        clsRepository.modifyClass(modifyClassReqDto.toEntity());

        return new ApiRespDto<>("success", "수업 수정 완료", null);
    }

    public ApiRespDto<?> removeClass(Integer clsId, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        clsRepository.removeClass(clsId);

        return new ApiRespDto<>("success", "수업 삭제 성공", null);
    }
}
