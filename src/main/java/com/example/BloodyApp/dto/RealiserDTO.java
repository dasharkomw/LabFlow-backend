package com.example.BloodyApp.dto;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class RealiserDTO {
    private Integer id;
    private Integer refTypeAnalyse;
    private String typeAnalyse;
    private Integer codeEchantillon;
    private String clientName;
    private LocalDate dateRealisation;
}