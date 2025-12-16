package com.example.demo.jobs;

import com.example.demo.util.UsernameGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class LogJob {

    private static final Logger log = LoggerFactory.getLogger(LogJob.class);


    @Scheduled(cron = "*/15 * * * * *")
    public void run() {

        log.info("Hello world!");

        // job logic here
        String randomUserName = UsernameGenerator.generate(10);
        log.debug(randomUserName + " did something");
    }
}