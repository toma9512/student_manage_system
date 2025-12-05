package com.korit.student_manage_system.repository;

import com.korit.student_manage_system.entity.StdtCls;
import com.korit.student_manage_system.mapper.StdtClsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StdtClsRepository {
    @Autowired
    private StdtClsMapper stdtClsMapper;

    public List<StdtCls> getStdtClassList(Integer userId) {
        return stdtClsMapper.getStdtClassList(userId);
    }

    public void joinClass(StdtCls stdtCls) {
        stdtClsMapper.joinClass(stdtCls);
    }

    public void cancelClass(StdtCls stdtCls) {
        stdtClsMapper.cancelClass(stdtCls);
    }
}
