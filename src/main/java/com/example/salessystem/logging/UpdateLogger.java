package com.example.salessystem.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UpdateLogger {
    // يجب أن تكون هذه الفئة Logged
    private static final Logger LOGGER = LoggerFactory.getLogger(UpdateLogger.class);

    public void logUpdate(String operationType, String details) {
        String logMessage = String.format("[%s] - Operation: %s - Details: %s",
                LocalDateTime.now(), operationType, details);

        // يمكن تغيير المستوى إلى INFO أو ERROR حسب الحاجة
        LOGGER.warn("SALE_OPERATION_LOG: {}", logMessage);
    }
}