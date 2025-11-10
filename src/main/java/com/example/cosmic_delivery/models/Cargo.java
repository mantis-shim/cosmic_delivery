package com.example.cosmic_delivery.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Cargo {
    private String name;
    private Planet destination;
    private Planet source;
    private int reward;
}
