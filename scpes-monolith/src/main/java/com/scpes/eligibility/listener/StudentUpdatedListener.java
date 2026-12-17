package com.scpes.eligibility.listener;

import com.scpes.common.event.DomainEvent;
import com.scpes.eligibility.entity.ProcessedEventEntity;
import com.scpes.eligibility.repository.ProcessedEventRepository;
import com.scpes.eligibility.service.EligibilityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class StudentUpdatedListener {
    private final EligibilityService service;
    private final ProcessedEventRepository processed;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true,
            condition = "#evt.topic() == 'student.academic.updated'")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void on(DomainEvent evt) {
        if (processed.existsById(evt.eventId())) {
            return;
        }
        try {
            Object idVal = evt.payload().get("studentId");
            if (idVal != null) {
                UUID studentId = UUID.fromString(idVal.toString());
                service.reEvaluateStudentForOpenDrives(studentId);
            }
            processed.save(new ProcessedEventEntity(evt.eventId()));
        } catch (Exception e) {
            log.warn("Error processing student.academic.updated event: {}", e.getMessage());
        }
    }
}
