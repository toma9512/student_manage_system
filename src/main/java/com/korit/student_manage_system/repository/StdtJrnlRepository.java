package com.korit.student_manage_system.repository;

import com.korit.student_manage_system.entity.StdtJrnl;
import com.korit.student_manage_system.mapper.StdtJrnlMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StdtJrnlRepository {
    @Autowired
    private StdtJrnlMapper stdtJrnlMapper;

    public Optional<StdtJrnl> getJournal(Integer stdtJrnlId) {
        return stdtJrnlMapper.getJournal(stdtJrnlId);
    }

    public List<StdtJrnl> getJournalList(Integer userId) {
        return stdtJrnlMapper.getJournalList(userId);
    }

    public void addJournal(StdtJrnl stdtJrnl) {
        stdtJrnlMapper.addJournal(stdtJrnl);
    }

    public void modifyJournal(StdtJrnl stdtJrnl) {
        stdtJrnlMapper.modifyJournal(stdtJrnl);
    }

    public void removeJournal(Integer stdtJrnlId) {
        stdtJrnlMapper.removeJournal(stdtJrnlId);
    }
}
