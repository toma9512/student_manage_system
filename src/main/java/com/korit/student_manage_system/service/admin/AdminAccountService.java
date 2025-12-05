package com.korit.student_manage_system.service.admin;

import com.korit.student_manage_system.dto.ApiRespDto;
import com.korit.student_manage_system.dto.ChangePasswordReqDto;
import com.korit.student_manage_system.entity.User;
import com.korit.student_manage_system.repository.UserRepository;
import com.korit.student_manage_system.security.model.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminAccountService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public ApiRespDto<?> changePassword(ChangePasswordReqDto changePasswordReqDto, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        if (!changePasswordReqDto.getUserId().equals(principal.getUserId())) {
            return new ApiRespDto<>("failed", "잘못된 접근입니다.", null);
        }

        Optional<User> foundUser = userRepository.getUserByUserId(changePasswordReqDto.getUserId());
        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "회원 정보를 찾을 수 없습니다.", null);
        }

        if (!bCryptPasswordEncoder.matches(changePasswordReqDto.getOldPassword(), principal.getPassword())) {
            return new ApiRespDto<>("failed", "현재 비밀번호가 일치하지 않습니다.", null);
        }

        if (bCryptPasswordEncoder.matches(changePasswordReqDto.getNewPassword(), principal.getPassword())) {
            return new ApiRespDto<>("failed", "새 비밀번호와 현재 비밀번호가 일치합니다.", null);
        }

        userRepository.changePassword(changePasswordReqDto.toEntity(bCryptPasswordEncoder));

        return new ApiRespDto<>("success", "비밀번호 변경 성공", null);
    }

    public ApiRespDto<?> removeStudent(Integer userId, Principal principal) {
        if (principal.getUserRoles().get(0).getRoleId() != 1) {
            return new ApiRespDto<>("failed", "접근 권한이 없습니다.", null);
        }

        Optional<User> foundUser = userRepository.getUserByUserId(userId);
        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "회원 정보를 조회할 수 없습니다.", null);
        }
        User user = foundUser.get();
        if (user.getUserRoles().get(0).getRoleId() == 1) {
            return new ApiRespDto<>("failed", "관리자 계정은 삭제 불가능합니다,", null);
        }

        userRepository.removeStudent(userId);

        return new ApiRespDto<>("success", "학생 정보 삭제 성공", null);
    }
}
