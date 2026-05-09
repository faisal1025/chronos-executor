package com.chronos.Executor.service;

import com.chronos.Executor.entity.Job;
import com.chronos.Executor.entity.ScriptPayload;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Service
public class ScriptJobExecutor {

    public void execute(Job job) {

        ScriptPayload payload =
                (ScriptPayload) job.getPayload();

        try {

            ProcessBuilder processBuilder =
                    new ProcessBuilder();

            // Windows
            processBuilder.command(
                    "cmd.exe",
                    "/c",
                    payload.getCommand()
            );

            // Linux version
            // processBuilder.command(
            //         "sh",
            //         "-c",
            //         payload.getCommand()
            // );

            processBuilder.redirectErrorStream(true);

            Process process =
                    processBuilder.start();

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    process.getInputStream()
                            )
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

            int exitCode =
                    process.waitFor();

            System.out.println(
                    "Script executed with exit code: "
                            + exitCode
            );

        } catch (Exception ex) {

            throw new RuntimeException(
                    "Failed to execute script job",
                    ex
            );
        }
    }
}