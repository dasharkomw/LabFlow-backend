package com.example.BloodyApp.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.math.BigDecimal;

import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TypeAnalyse {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer refTypeAnalyse;
    private String designation;
    private String typeAnalyse;
    private BigDecimal prixTypeAnalyse;
}
