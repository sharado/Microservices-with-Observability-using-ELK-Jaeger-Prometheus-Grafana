package com.sharad.microservice1.controller;

import com.sharad.microservice1.MyProperties;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Slf4j
@RestController
public class Controller1 {

    @Autowired
    MyProperties myProperties;

    @Autowired
    Tracer tracer;

    @Autowired
    RestClient restClient;

    @GetMapping("/mic1")
    public String getMessage(@RequestHeader(value = "service-name",required = false) String serviceName) {
        StringBuilder response = new StringBuilder();
        log.info("Invoked GET /mic1");
        for(Map.Entry<String, String> entry : myProperties.getProperties().entrySet()) {
            String s = "Key: " + entry.getKey() + ", Value: " + entry.getValue();
            log.info(s);
            response.append(s).append("\n");
        }
        String op = restClient.get().uri("http://localhost:6666/mic2").retrieve().body(String.class);
        return myProperties.toString() + "\n Service name from Header: " + serviceName + "\n" + op;
    }

    @GetMapping("/fail")
    public String fail() {
        log.info("Invoked GET /fail");
        Span span = tracer.currentSpan().name("My-Span");

        try {
            throw new RuntimeException("Payment failed!");
        } catch (Exception e) {

            if (span != null) {
                span.tag("error", "true");
                span.tag("error.message", e.getMessage());
                span.error(e);   // 👈 IMPORTANT
            }

            throw e;
        }
        finally {
            span.end();
        }

    }

}
