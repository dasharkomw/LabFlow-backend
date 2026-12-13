package com.example.BloodyApp.dto;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class EchantillonDTO {
    private Integer codeEchantillon;
    private LocalDate dateEntree;
    private Integer codeClient;
    private String clientName;
}
