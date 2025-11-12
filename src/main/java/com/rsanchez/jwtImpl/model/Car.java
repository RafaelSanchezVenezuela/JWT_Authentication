package com.rsanchez.jwtImpl.model;

import lombok.Data;

@Data
public class Car {
    private String marca;
    private String modelo;
    private int anio;

    public Car(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }
}
