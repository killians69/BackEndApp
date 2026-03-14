package com.example.demo.service;

import com.example.demo.dto.request.AddtwonumberRequest;
import com.example.demo.dto.response.AddtwonumberResponse;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.math.MyBigNumber;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddtownumberService {

    public AddtwonumberResponse addTwoNumber(AddtwonumberRequest addtwonumberRequest) {
        String number1 = addtwonumberRequest.getNumber1();
        String number2 = addtwonumberRequest.getNumber2();
        MyBigNumber myBigNumber = new MyBigNumber();
        String result = myBigNumber.sum(number1, number2);
        AddtwonumberResponse addtwonumberResponse = new AddtwonumberResponse();
        addtwonumberResponse.setResult(result);
        return addtwonumberResponse;
    }

}
