package com.example.BloodyApp.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Echantillon {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer codeEchantillon;
    private LocalDate dateEntree;

    @ManyToOne
    @JoinColumn(name = "code_Client")
    private Client client;

    // Echantillon.java (child, one new field for the next level)
    @OneToMany(mappedBy = "echantillon", cascade = CascadeType.REMOVE)
    @JsonIgnore
    private List<Realiser> realisers = new ArrayList<>();
}
