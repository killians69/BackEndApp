package com.example.demo.service;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

public class SseLogHandler extends Handler {

    private final SseEmitter emitter;

    public SseLogHandler(SseEmitter emitter) {
        this.emitter = emitter;
    }

    @Override
    public void publish(LogRecord record) {
        try {
            emitter.send(record.getMessage());
        } catch (Exception e) {
            emitter.completeWithError(e);
        }
    }

    @Override
    public void flush() {}

    @Override
    public void close() {}
}
