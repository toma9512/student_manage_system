package com.korit.student_manage_system.mapper;

import com.korit.student_manage_system.entity.StdtCls;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StdtClsMapper {
    List<StdtCls> getStdtClassList(Integer userId);
    void joinClass(StdtCls stdtCls);
    void cancelClass(StdtCls stdtCls);
}
