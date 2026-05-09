package com.chronos.Executor.service;

import com.chronos.Executor.entity.Job;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class JobConsumer {

    private final JobExecutionService jobExecutionService;

    public JobConsumer(JobExecutionService jobExecutionService) {
        this.jobExecutionService = jobExecutionService;
    }

    @KafkaListener(
            topics = "job_to_execute",
            groupId = "execution-service"
    )
    public void consume(Job job) {

        jobExecutionService.execute(job);
    }
}