package com.winwin.authapi.service;

import com.winwin.authapi.dto.ProcessResponse;
import com.winwin.authapi.dto.TransformRequest;
import com.winwin.authapi.entity.ProcessingLog;
import com.winwin.authapi.repository.ProcessingLogRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.util.UUID;

@Service
public class ProcessService {

    private final RestClient restClient;
    private final ProcessingLogRepository logRepository;
    private final String dataApiUrl;
    private final String internalToken;

    public ProcessService(
            RestClient restClient,
            ProcessingLogRepository logRepository,
            @Value("${app.data-api.url}") String dataApiUrl,
            @Value("${app.data-api.internal-token}") String internalToken
    ) {
        this.restClient = restClient;
        this.logRepository = logRepository;
        this.dataApiUrl = dataApiUrl;
        this.internalToken = internalToken;
    }

    public ProcessResponse process(UUID userId, String text) {
        ProcessResponse remoteResponse = restClient.post()
                .uri(dataApiUrl + "/api/transform")
                .header("X-Internal-Token", internalToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(new TransformRequest(text))
                .retrieve()
                .body(ProcessResponse.class);

        String resultText = remoteResponse != null ? remoteResponse.result() : "";

        ProcessingLog log = new ProcessingLog(userId, text, resultText, Instant.now());
        logRepository.save(log);

        return new ProcessResponse(resultText);
    }
}