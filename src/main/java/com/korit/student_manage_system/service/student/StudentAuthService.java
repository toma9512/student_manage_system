package com.korit.student_manage_system.service.student;

import com.korit.student_manage_system.dto.ApiRespDto;
import com.korit.student_manage_system.dto.SigninReqDto;
import com.korit.student_manage_system.dto.student.SignupReqDto;
import com.korit.student_manage_system.entity.User;
import com.korit.student_manage_system.entity.UserRole;
import com.korit.student_manage_system.repository.UserRepository;
import com.korit.student_manage_system.repository.UserRoleRepository;
import com.korit.student_manage_system.security.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentAuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    public ApiRespDto<?> signup(SignupReqDto signupReqDto) {
        Optional<User> foundUser = userRepository.getUserByUsername(signupReqDto.getUsername());
        if (foundUser.isPresent()) {
            return new ApiRespDto<>("failed", "중복된 username", null);
        }

        Optional<User> optionalUser = userRepository.addUser(signupReqDto.toEntity(bCryptPasswordEncoder));
        if (optionalUser.isEmpty()) {
            return new ApiRespDto<>("failed", "회원 가입 중 문제가 발생했습니다.", null);
        }
        User user = optionalUser.get();

        UserRole userRole = UserRole.builder()
                .userId(user.getUserId())
                .roleId(2)
                .build();
        userRoleRepository.addUserRole(userRole);

        return new ApiRespDto<>("success", "학생 회원 가입 성공",  null);
    }

    public ApiRespDto<?> signin(SigninReqDto signinReqDto) {
        Optional<User> foundUser = userRepository.getUserByUsername(signinReqDto.getUsername());
        if (foundUser.isEmpty()) {
            return new ApiRespDto<>("failed", "회원 정보가 잘못되었습니다.", null);
        }

        if (!bCryptPasswordEncoder.matches(signinReqDto.getPassword(), foundUser.get().getPassword())) {
            return new ApiRespDto<>("failed", "회원 정보가 잘못되었습니다.", null);
        }

        String accessToken = jwtUtils.generateAccessToken(foundUser.get().getUserId().toString());

        return new ApiRespDto<>("success", "로그인 성공", accessToken);
    }
}
