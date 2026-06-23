package com.example.springjwtapi.web;


import org.springframework.web.bind.annotation.*;


@RestController
public class TestController {


    @GetMapping("/api/user/profile")
    public String userProfile() {

        return "Bienvenue USER : accès autorisé avec JWT";

    }


    @GetMapping("/api/admin/test")
    public String adminTest() {

        return "Bienvenue ADMIN : accès autorisé avec JWT";

    }


}