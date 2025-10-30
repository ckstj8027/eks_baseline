package com.example.logbaseline;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LogIngestController {

    private static final Logger logger = LoggerFactory.getLogger(LogIngestController.class);
    private final LogProcessingService logProcessingService;
    private final ObjectMapper objectMapper;
    private final SimpMessagingTemplate messagingTemplate;

    public LogIngestController(LogProcessingService logProcessingService, ObjectMapper objectMapper, SimpMessagingTemplate messagingTemplate) {
        this.logProcessingService = logProcessingService;
        this.objectMapper = objectMapper;
        this.messagingTemplate = messagingTemplate;
    }

    @PostMapping("/log/ingest/application")
    public void ingestApplicationLogs(@RequestBody String rawBody) {
        logger.info("Received [application] raw request body: {}", rawBody);
        try {
            List<LogRecord> logRecords = objectMapper.readValue(rawBody, new TypeReference<List<LogRecord>>() {});
            logProcessingService.processLogs(logRecords);
            for (LogRecord record : logRecords) {
                if (record != null && record.getLog() != null) {
                    messagingTemplate.convertAndSend("/topic/logs/application", record.getLog());
                }
            }
        } catch (JsonProcessingException e) {
            logger.error("Failed to parse [application] log data.", e);
        }
    }

    @PostMapping("/log/ingest/dataplane")
    public void ingestDataplaneLogs(@RequestBody String rawBody) {
        logger.info("Received [dataplane] raw request body: {}", rawBody);
        try {
            List<LogRecord> logRecords = objectMapper.readValue(rawBody, new TypeReference<List<LogRecord>>() {});
            for (LogRecord record : logRecords) {
                if (record != null && record.getLog() != null) {
                    messagingTemplate.convertAndSend("/topic/logs/dataplane", record.getLog());
                }
            }
        } catch (JsonProcessingException e) {
            logger.error("Failed to parse [dataplane] log data.", e);
        }
    }

    @PostMapping("/log/ingest/host")
    public void ingestHostLogs(@RequestBody String rawBody) {
        logger.info("Received [host] raw request body: {}", rawBody);
        try {
            List<LogRecord> logRecords = objectMapper.readValue(rawBody, new TypeReference<List<LogRecord>>() {});
            for (LogRecord record : logRecords) {
                if (record != null && record.getLog() != null) {
                    messagingTemplate.convertAndSend("/topic/logs/host", record.getLog());
                }
            }
        } catch (JsonProcessingException e) {
            logger.error("Failed to parse [host] log data.", e);
        }
    }
}
