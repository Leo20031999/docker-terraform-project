package com.project.demo.objects;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "example")
@Getter
@Setter
@NoArgsConstructor
@ToString
@EqualsAndHashCode(of = "id")
public class Example {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false, length = 255)
    private String description;
}
