package com.kiet.student.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/student")
public class StudentController {
    @GetMapping ("/{id}")
    public String getUser(@PathVariable Long id){
        return "User" + id;
    }


@PostMapping 
public String createUser(@RequestBody String user){
    return "Created: " + user;
}

@PutMapping ("/{id}")
public String updateUser(@PathVariable  Long id,@RequestBody String user){
    return  "Updated: " + user; 
}

@DeleteMapping ("/{id}")
public  String deleteUser(@PathVariable Long id){
    return  "Delete: " + id;
}
}


