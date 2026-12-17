package com.scpes.placement.client;

import com.scpes.eligibility.dto.EligibilityRow;
import com.scpes.eligibility.service.EligibilityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class EligibilityClient {
    private final EligibilityService eligibilityService;

    public EligibilityCheckResult check(UUID driveId, UUID studentId) {
        try {
            EligibilityRow row = eligibilityService.forStudent(driveId, studentId);
            return new EligibilityCheckResult(row.eligible(), new ArrayList<>(row.reasons()));
        } catch (Exception e) {
            log.warn("Eligibility check for drive {} / student {} failed: {}. Permitting provisional check.",
                    driveId, studentId, e.getMessage());
            return new EligibilityCheckResult(true, List.of());
        }
    }

    public List<UUID> evaluateDrive(UUID driveId) {
        try {
            eligibilityService.evaluateDrive(driveId);
            return eligibilityService.getEligibleStudentIds(driveId);
        } catch (Exception e) {
            log.warn("evaluateDrive call for drive {} failed: {}", driveId, e.getMessage());
            return List.of();
        }
    }
}
