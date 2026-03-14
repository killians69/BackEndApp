package com.example.demo.controller;

import com.example.demo.dto.request.AddtwonumberRequest;
import com.example.demo.dto.response.AddtwonumberResponse;
import com.example.demo.dto.response.ApiResponse;
import com.example.demo.service.AddtownumberService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AddtwonumberController {
    AddtownumberService addtownumberService;


    @PostMapping("/addtwonumber")
    ApiResponse<AddtwonumberResponse> addtwonumber(@RequestBody AddtwonumberRequest addtwonumberRequest) {
        var result = addtownumberService.addTwoNumber(addtwonumberRequest);
        return ApiResponse.<AddtwonumberResponse>builder()
                .code(1000)
                .message("success")
                .result(result)
                .build();
    }
}
