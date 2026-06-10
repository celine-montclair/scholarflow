package com.celine.scholarflow.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CandidateController {

    @GetMapping("/candidate")
    public String candidate() {

        return "Área CANDIDATE liberada";
    }
}