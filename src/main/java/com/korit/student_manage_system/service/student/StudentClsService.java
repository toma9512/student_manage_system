package com.korit.student_manage_system.service.student;

import com.korit.student_manage_system.dto.ApiRespDto;
import com.korit.student_manage_system.dto.student.CancelClassReqDto;
import com.korit.student_manage_system.dto.student.JoinClassReqDto;
import com.korit.student_manage_system.repository.StdtClsRepository;
import com.korit.student_manage_system.security.model.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentClsService {
    @Autowired
    private StdtClsRepository stdtClsRepository;

    public ApiRespDto<?> getStdtClassList(Integer userId, Principal principal) {
        if (!principal.getUserId().equals(userId)) {
            return new ApiRespDto<>("failed", "잘못된 접근입니다.", null);
        }

        return new ApiRespDto<>("success", "수업 전체 조회", stdtClsRepository.getStdtClassList(userId));
    }

    public ApiRespDto<?> joinClass(JoinClassReqDto joinClassReqDto, Principal principal) {
        if (!principal.getUserId().equals(joinClassReqDto.getUserId())) {
            return new ApiRespDto<>("failed", "잘못된 접근입니다.", null);
        }

        stdtClsRepository.joinClass(joinClassReqDto.toEntity());
        return new ApiRespDto<>("success", "수업 추가 성공", null);
    }

    public ApiRespDto<?> cancelClass(CancelClassReqDto cancelClassReqDto, Principal principal) {
        if (!principal.getUserId().equals(cancelClassReqDto.getUserId())) {
            return new ApiRespDto<>("failed", "잘못된 접근입니다.", null);
        }

        stdtClsRepository.cancelClass(cancelClassReqDto.toEntity());
        return new ApiRespDto<>("success", "수업 취소 성공", null);
    }
}
