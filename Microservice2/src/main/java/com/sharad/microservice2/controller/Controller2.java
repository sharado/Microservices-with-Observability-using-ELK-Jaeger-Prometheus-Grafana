package com.sharad.microservice2.controller;
import com.sharad.microservice2.MyProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@Slf4j
public class Controller2 {

    @Autowired
    MyProperties myProperties;

    @Value("${server.port}")
    private String port;

    @GetMapping("/mic2")
    public String getMessage(@RequestHeader(value = "service-name",required = false) String serviceName) {
        StringBuilder response = new StringBuilder();
        log.info("Invoked GET /mic2");
        for(Map.Entry<String, String> entry : myProperties.getProperties().entrySet()) {
            String s = "Key: " + entry.getKey() + ", Value: " + entry.getValue();
            log.info(s);
            response.append(s).append("\n");
        }
        return myProperties.toString() + "\n Service name from Header: " + serviceName + "port = "+port;
    }

}
