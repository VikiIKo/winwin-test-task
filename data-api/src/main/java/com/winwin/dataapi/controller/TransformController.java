package com.winwin.dataapi.controller;

import com.winwin.dataapi.dto.TransformRequest;
import com.winwin.dataapi.dto.TransformResponse;
import com.winwin.dataapi.service.TransformService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TransformController {

    private final TransformService transformService;

    public TransformController(TransformService transformService) {
        this.transformService = transformService;
    }

    @PostMapping("/transform")
    public TransformResponse transform(@RequestBody TransformRequest request) {
        return new TransformResponse(transformService.transform(request.text()));
    }
}