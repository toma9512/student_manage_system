package com.korit.student_manage_system.repository;

import com.korit.student_manage_system.entity.Cls;
import com.korit.student_manage_system.mapper.ClsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClsRepository {
    @Autowired
    private ClsMapper clsMapper;

    public List<Cls> getClassList() {
        return clsMapper.getClassList();
    }

    public void addClass(Cls cls) {
        clsMapper.addClass(cls);
    }

    public void modifyClass(Cls cls) {
        clsMapper.modifyClass(cls);
    }

    public void removeClass(Integer clsId) {
        clsMapper.removeClass(clsId);
    }
}
