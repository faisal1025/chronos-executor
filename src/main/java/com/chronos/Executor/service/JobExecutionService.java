package com.chronos.Executor.service;

import com.chronos.Executor.entity.Job;
import org.springframework.stereotype.Service;

@Service
public class JobExecutionService {
    private final EmailJobExecutor emailJobExecutor;
    private final HttpJobExecutor httpJobExecutor;
    private final ScriptJobExecutor scriptJobExecutor;

    public JobExecutionService(
            EmailJobExecutor emailJobExecutor,
            HttpJobExecutor httpJobExecutor,
            ScriptJobExecutor scriptJobExecutor
    ) {
        this.emailJobExecutor = emailJobExecutor;
        this.httpJobExecutor = httpJobExecutor;
        this.scriptJobExecutor = scriptJobExecutor;
    }

    public void execute(Job job) {

        switch (job.getJobType()) {

            case EMAIL -> emailJobExecutor.execute(job);

            case HTTP -> httpJobExecutor.execute(job);

            case SCRIPT -> scriptJobExecutor.execute(job);

            default -> throw new RuntimeException("Invalid job type");
        }
    }
}
