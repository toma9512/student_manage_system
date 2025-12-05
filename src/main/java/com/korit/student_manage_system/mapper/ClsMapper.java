package com.korit.student_manage_system.mapper;

import com.korit.student_manage_system.entity.Cls;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClsMapper {
    List<Cls> getClassList();
    void addClass(Cls cls);
    void modifyClass(Cls cls);
    void removeClass(Integer clsId);
}
