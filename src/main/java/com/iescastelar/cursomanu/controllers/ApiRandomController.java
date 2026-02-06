package com.iescastelar.cursomanu.controllers;

import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iescastelar.cursomanu.dto.Quote;
import com.iescastelar.cursomanu.dto.Value;

@RestController
public class ApiRandomController {

    @GetMapping("/api/random")
    public Quote randomQuote() {
        int id = new Random().nextInt(100);
        return new Quote("success", new Value(id, "Esto es algo random de la API"));
    }

}
