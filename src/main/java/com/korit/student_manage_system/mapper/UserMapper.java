package com.korit.student_manage_system.mapper;

import com.korit.student_manage_system.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.Optional;

@Mapper
public interface UserMapper {
    Optional<User> getUserByUserId(Integer userId);
    Optional<User> getUserByUsername(String username);
    void addUser(User user);
    void changePassword(User user);
    void removeStudent(Integer userId);
}
