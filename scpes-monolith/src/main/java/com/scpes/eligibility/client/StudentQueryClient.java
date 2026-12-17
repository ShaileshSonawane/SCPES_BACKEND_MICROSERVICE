package com.scpes.eligibility.client;

import com.scpes.eligibility.model.StudentSnapshot;
import com.scpes.student.entity.AcademicRecord;
import com.scpes.student.entity.Student;
import com.scpes.student.entity.VerificationStatus;
import com.scpes.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class StudentQueryClient {
    private final StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<StudentSnapshot> fetchVerified(Integer passoutYear, Set<String> allowedBranches) {
        List<StudentSnapshot> snapshots = new ArrayList<>();
        for (Student s : studentRepository.findAll()) {
            AcademicRecord a = s.getAcademicRecord();
            if (a == null || a.getVerificationStatus() != VerificationStatus.VERIFIED) {
                continue;
            }
            if (passoutYear != null && passoutYear > 0 && s.getPassoutYear() != passoutYear) {
                continue;
            }
            if (allowedBranches != null && !allowedBranches.isEmpty() && !allowedBranches.contains(s.getBranch())) {
                continue;
            }

            UUID studentId = s.getUserId() != null ? s.getUserId() : s.getId();
            snapshots.add(new StudentSnapshot(
                    studentId,
                    s.getBranch() != null ? s.getBranch() : "",
                    s.getPassoutYear(),
                    a.getTenthPct() != null ? a.getTenthPct().doubleValue() : 0.0,
                    a.getTwelfthPct() != null ? a.getTwelfthPct().doubleValue() : 0.0,
                    a.getCgpa() != null ? a.getCgpa().doubleValue() : 0.0,
                    a.getActiveBacklogs(),
                    a.getBacklogHistory(),
                    a.getGapYears(),
                    s.getSkills() != null ? new HashSet<>(s.getSkills()) : Set.of(),
                    false,
                    0.0
            ));
        }
        log.info("Fetched {} verified student snapshots directly in-process", snapshots.size());
        return snapshots;
    }
}
