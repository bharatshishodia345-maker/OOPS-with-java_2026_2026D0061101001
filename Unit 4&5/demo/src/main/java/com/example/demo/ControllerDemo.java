package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerDemo {
    @Autowired
    helloworld hw;

    @GetMapping("/gethello")
    public String getthelloworld() {
        return hw.display();
    }

    @GetMapping("/{id}")
    public String gethelloworldid(@PathVariable int id){
        return  "Hello World with " + id;
    }

}
