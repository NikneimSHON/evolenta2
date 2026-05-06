package org.example.location.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

@Entity
@EqualsAndHashCode
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer personId;
    private String city;
    private String country;
    private Double latitude;
    private Double longitude;

}