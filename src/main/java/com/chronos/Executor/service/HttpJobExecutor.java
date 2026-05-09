package com.chronos.Executor.service;

import com.chronos.Executor.entity.HttpPayload;
import com.chronos.Executor.entity.Job;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.Map;


@Service
public class HttpJobExecutor {

    private final WebClient webClient;

    private final ObjectMapper objectMapper;

    public HttpJobExecutor(
            WebClient webClient,
            ObjectMapper objectMapper
    ) {
        this.webClient = webClient;
        this.objectMapper = objectMapper;
    }

    public void execute(Job job) {

        HttpPayload payload =
                (HttpPayload) job.getPayload();

        try {

            Map<String, String> headersMap =
                    payload.getHeadersJson() != null
                            ? objectMapper.readValue(
                            payload.getHeadersJson(),
                            new TypeReference<>() {}
                    )
                            : Collections.emptyMap();

            WebClient.RequestBodySpec request =
                    webClient.method(
                                    HttpMethod.valueOf(
                                            payload.getMethod()
                                                    .toUpperCase()
                                    )
                            )
                            .uri(payload.getUrl())
                            .contentType(MediaType.APPLICATION_JSON);

            headersMap.forEach(request::header);

            String response =
                    request.bodyValue(
                                    payload.getBody() != null
                                            ? payload.getBody()
                                            : ""
                            )
                            .retrieve()
                            .bodyToMono(String.class)
                            .block();

            System.out.println(
                    "HTTP Job Executed Successfully"
            );

            System.out.println(response);

        } catch (Exception ex) {

            throw new RuntimeException(
                    "Failed to execute HTTP job",
                    ex
            );
        }
    }
}