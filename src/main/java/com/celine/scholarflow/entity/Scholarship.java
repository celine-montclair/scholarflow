package com.celine.scholarflow.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "scholarships")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Scholarship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String university;

    @Column(nullable = false)
    private String country;

    private Double amount;
}