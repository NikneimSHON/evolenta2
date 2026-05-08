package org.example.weather.entity;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "weather")
public class Weather {
    private int id;
    private String main;
    private String description;
    private String icon;
}