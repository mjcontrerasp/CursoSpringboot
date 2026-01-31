package com.iescastelar.cursodaniel.controllers;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.iescastelar.cursodaniel.dto.Greeting;

@RestController
public class GreetingController {

  private static final String template = "Hola, %s!";
  private final AtomicLong counter = new AtomicLong();

  @GetMapping("/greeting")
  public Greeting greeting(@RequestParam(defaultValue = "Mundo") String nombre) {
    return new Greeting(counter.incrementAndGet(), String.format(template, nombre));
  }

}
