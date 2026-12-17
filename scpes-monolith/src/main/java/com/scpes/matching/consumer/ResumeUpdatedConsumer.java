package com.scpes.matching.consumer;

import com.scpes.common.event.DomainEvent;
import com.scpes.matching.service.ResumeParserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class ResumeUpdatedConsumer {
    private final ResumeParserService parserService;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true,
            condition = "#event.topic() == 'resume.updated'")
    public void onResumeUpdated(DomainEvent event) {
        try {
            Map<String, Object> payload = event.payload();
            if (payload != null && payload.containsKey("studentId") && payload.containsKey("fileUrl")) {
                UUID studentId = UUID.fromString(payload.get("studentId").toString());
                String fileUrl = payload.get("fileUrl").toString();
                log.info("Received resume.updated event for student {} at path {}", studentId, fileUrl);
                parserService.parseFromPath(studentId, fileUrl);
                log.info("Successfully parsed and stored resume skills for student {}", studentId);
            }
        } catch (Exception e) {
            log.error("Failed to parse resume from domain event: {}", e.getMessage(), e);
        }
    }
}
