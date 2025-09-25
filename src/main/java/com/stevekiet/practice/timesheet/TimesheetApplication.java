package com.stevekiet.practice.timesheet;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class TimesheetApplication {
    private static final Logger log = LoggerFactory.getLogger(TimesheetApplication.class);


    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(TimesheetApplication.class, args);
        printAppInfo(context);
    }


    private static void printAppInfo(ConfigurableApplicationContext context) {
        Environment env = context.getEnvironment();

        String appName = env.getProperty("spring.application.name", "TimesheetApplication");
        String envName = env.getProperty("spring.profiles.active", "default");
        String port = env.getProperty("server.port", "8080");
        String contextPath = env.getProperty("server.servlet.context-path", "/");

        log.info("\n----------------------------------------------------------\n" +
                        "    Application '{}' is running!\n" +
                        "    Environment   : {}\n" +
                        "    Port          : {}\n" +
                        "    Servlet Path  : {}\n" +
                        "----------------------------------------------------------",
                appName, envName, port, contextPath);
    }
}
