package com.iescastelar.cursodaniel.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iescastelar.cursodaniel.dto.Quote;
import com.iescastelar.cursodaniel.dto.Value;

import java.util.Random;

@RestController
public class ApiRandomController {

    @GetMapping("/api/random")
    public Quote randomQuote() {
        int id = new Random().nextInt(100);
        return new Quote("success", new Value(id, "Really loving Spring Boot, makes stand alone Spring apps easy."));
    }

}
