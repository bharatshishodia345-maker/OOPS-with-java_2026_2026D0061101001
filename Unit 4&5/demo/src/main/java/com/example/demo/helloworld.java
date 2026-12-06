package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class helloworld {

    private static final Logger logger =
            LoggerFactory.getLogger(helloworld.class);

    public String display() {

        logger.info("display() method called");

        return "Hello World";
    }
}