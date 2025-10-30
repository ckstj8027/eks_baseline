package com.example.logbaseline;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LogIngestController {

    private static final Logger logger = LoggerFactory.getLogger(LogIngestController.class);
    private final LogProcessingService logProcessingService;
    private final ObjectMapper objectMapper; // JSON 수동 파싱을 위해 ObjectMapper 주입

    public LogIngestController(LogProcessingService logProcessingService, ObjectMapper objectMapper) {
        this.logProcessingService = logProcessingService;
        this.objectMapper = objectMapper;
    }

    @PostMapping("/log/ingest")
    public void ingestLogs(@RequestBody String rawBody) { // 1. 요청을 순수 문자열로 받습니다.
        try {
            // 2. 문자열을 List<LogRecord>로 직접 파싱을 시도합니다.
            List<LogRecord> logRecords = objectMapper.readValue(rawBody, new TypeReference<List<LogRecord>>() {});
            logProcessingService.processLogs(logRecords); // 성공 시 서비스 로직 호출
        } catch (JsonProcessingException e) {
            // 3. 파싱 실패 시, 원본 데이터를 에러 로그로 남깁니다.
            logger.error("Failed to parse incoming log data. Raw Body: {}", rawBody, e);
        }
    }
}
