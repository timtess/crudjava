package com.trustbanc.crudassessment.controller;

import com.trustbanc.crudassessment.ws.AdditionRequest;
import com.trustbanc.crudassessment.ws.AdditionResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class SoapAdditionController {
    private static final String NAMESPACE_URI = "http://com.trustbanc.crudassessment/addition";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AdditionRequest")
    @ResponsePayload
    public AdditionResponse add(@RequestPayload AdditionRequest request) {
        AdditionResponse response = new AdditionResponse();
        response.setResult(request.getNum1() + request.getNum2());
        return response;
    }
}
