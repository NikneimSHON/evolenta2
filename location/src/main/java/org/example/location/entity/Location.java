package org.example.location.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

@Entity
@EqualsAndHashCode
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "locations", uniqueConstraints = @UniqueConstraint(columnNames = "name"))
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Double latitude;
    private Double longitude;

}