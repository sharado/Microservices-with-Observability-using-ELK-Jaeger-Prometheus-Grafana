package com.sharad.gatewayservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller1 {
    private static Logger logger = LoggerFactory.getLogger(Controller1.class);

    @GetMapping("/")
    public String home() {
        logger.info("gateway service");
        return "Welcome to the Gateway Service!";

        /*String traceId = UUID.randomUUID().toString();
        request.addHeader("X-Trace-Id", traceId);
        MDC.put("traceId", traceId);

        String traceId = request.getHeader("X-Trace-Id");
        MDC.put("traceId", traceId);*/
    }
}
