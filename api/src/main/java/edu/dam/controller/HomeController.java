package edu.dam.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpSessionRequiredException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpResponse;

@RestController
public class HomeController {

    @GetMapping("/home")
    public ResponseEntity<String> home(){
        return ResponseEntity.ok().body("DAMDAM DIGITAL ASSETS MANAGEMENTE SYSTEM");
    }
}
