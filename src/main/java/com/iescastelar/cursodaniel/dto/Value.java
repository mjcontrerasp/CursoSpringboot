package com.iescastelar.cursodaniel.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Record para representar el valor en la petición REST
@JsonIgnoreProperties(ignoreUnknown = true)
public record Value(Integer id, String quote) { }
