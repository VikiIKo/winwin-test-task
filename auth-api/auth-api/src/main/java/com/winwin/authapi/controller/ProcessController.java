package com.winwin.authapi.controller;

import com.winwin.authapi.dto.ProcessRequest;
import com.winwin.authapi.dto.ProcessResponse;
import com.winwin.authapi.service.ProcessService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProcessController {

    private final ProcessService processService;

    public ProcessController(ProcessService processService) {
        this.processService = processService;
    }

    @PostMapping("/process")
    public ProcessResponse process(
            @RequestBody ProcessRequest request,
            Authentication authentication
    ) {
        UUID userId = (UUID) authentication.getPrincipal();
        return processService.process(userId, request.text());
    }
}