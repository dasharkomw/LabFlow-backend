package com.example.BloodyApp.dto;
import java.math.BigDecimal;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
public class TypeAnalyseDTO {
    private Integer refTypeAnalyse;
    private String designation;
    private  String typeAnalyse;
    private BigDecimal prixTypeAnalyse;
}
