package com.example.BloodyApp.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Realiser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "ref_Type")
    private TypeAnalyse typeAnalyse;

    @ManyToOne
    @JoinColumn(name = "Code_Echantillon" )
    private Echantillon echantillon;

    private LocalDate dateRealisation;
}