package com.korit.student_manage_system.service.admin;

import com.korit.student_manage_system.dto.admin.AddJournalReqDto;
import com.korit.student_manage_system.dto.ApiRespDto;
import com.korit.student_manage_system.dto.admin.ModifyJournalReqDto;
import com.korit.student_manage_system.entity.StdtJrnl;
import com.korit.student_manage_system.repository.StdtJrnlRepository;
import com.korit.student_manage_system.security.model.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class JournalService {
    @Autowired
    private StdtJrnlRepository stdtJrnlRepository;

    public ApiRespDto<?> getJournal(Integer stdtJrnlId, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        return new ApiRespDto<>("success", "단건 조회", stdtJrnlRepository.getJournal(stdtJrnlId));
    }

    public ApiRespDto<?> getJournalList(Integer userId, Principal principal) {
        return new ApiRespDto<>("success", "전체 조회", stdtJrnlRepository.getJournalList(userId));
    }

    public ApiRespDto<?> addJournal(AddJournalReqDto addJournalReqDto, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        stdtJrnlRepository.addJournal(addJournalReqDto.toEntity());
        return new ApiRespDto<>("success", "일지 추가 완료", null);
    }

    public ApiRespDto<?> modifyJournal(ModifyJournalReqDto modifyJournalReqDto, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        Optional<StdtJrnl> foundStdtJrnl = stdtJrnlRepository.getJournal(modifyJournalReqDto.getStdtJrnlId());
        if (foundStdtJrnl.isEmpty()) {
            return new ApiRespDto<>("failed", "조회된 일지가 없습니다.", null);
        }

        stdtJrnlRepository.modifyJournal(modifyJournalReqDto.toEntity());
        return new ApiRespDto<>("success", "일지 수정 완료", null);
    }

    public ApiRespDto<?> removeJournal(Integer stdtJrnlId, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        stdtJrnlRepository.removeJournal(stdtJrnlId);
        return new ApiRespDto<>("success", "일지 삭제 완료", null);
    }
}
