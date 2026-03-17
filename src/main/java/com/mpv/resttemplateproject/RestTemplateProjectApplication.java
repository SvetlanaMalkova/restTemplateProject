package com.mpv.resttemplateproject;

import com.mpv.resttemplateproject.model.User;
import com.mpv.resttemplateproject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;

@SpringBootApplication
public class RestTemplateProjectApplication implements CommandLineRunner {

    @Autowired
    private UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(RestTemplateProjectApplication.class, args);
    }

    @Override
    public void run(String... args){

        userService.getAllUser();
        System.out.println("Session ID: " + userService.getSessionId());

        User newUser = new User();
        newUser.setId(3L);
        newUser.setName("James");
        newUser.setLastName("Brown");
        newUser.setAge((byte) 40);
        ResponseEntity<String> postResponse = userService.addUser(newUser);

        User updatedUser = new User();
        updatedUser.setId(3L);
        updatedUser.setName("Thomas");
        updatedUser.setLastName("Shelby");
        updatedUser.setAge((byte) 30);
        ResponseEntity<String> putResponse = userService.updateUser(3L, updatedUser);

        ResponseEntity<String> deleteResponse = userService.deleteUser(3L);

        System.out.println(postResponse.getBody() + putResponse.getBody() + deleteResponse.getBody());
    }
}