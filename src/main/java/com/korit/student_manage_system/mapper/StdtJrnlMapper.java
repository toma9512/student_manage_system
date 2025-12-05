package com.korit.student_manage_system.mapper;

import com.korit.student_manage_system.entity.StdtJrnl;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface StdtJrnlMapper {
    Optional<StdtJrnl> getJournal(Integer stdtJrnlId);
    List<StdtJrnl> getJournalList(Integer userId);
    int addJournal(StdtJrnl stdtJrnl);
    void modifyJournal(StdtJrnl stdtJrnl);
    void removeJournal(Integer stdtJrnlId);
}
