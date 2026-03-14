package com.example.demo.controller;

import java.util.logging.Logger;

import com.example.demo.service.SseLogHandler;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import org.example.math.MyBigNumber;

@RestController
public class AddTwoNumberStreamController {

    @GetMapping("/addtwonumber/stream")
    public SseEmitter stream(String number1, String number2) {

        SseEmitter emitter = new SseEmitter();

        new Thread(() -> {
            try {

                Logger logger = Logger.getLogger(MyBigNumber.class.getName());

                SseLogHandler handler = new SseLogHandler(emitter);
                logger.addHandler(handler);

                MyBigNumber myBigNumber = new MyBigNumber();
                String result = myBigNumber.sum(number1, number2);

                emitter.send("Result: " + result);
                emitter.complete();

                logger.removeHandler(handler);

            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        }).start();

        return emitter;
    }
}