package com.example.BloodyApp.Interfaces;
import java.util.List;

import com.example.BloodyApp.dto.TypeAnalyseDTO;
import com.example.BloodyApp.entities.TypeAnalyse;

public interface TypeAnalyseInterface {
    List<TypeAnalyseDTO> getTypeAnalyse();
    TypeAnalyseDTO getTypeAnalyseById(Integer id);
    TypeAnalyse saveTypeAnalyse(TypeAnalyse typeAnalyse);
    TypeAnalyse setTypeAnalyse(Integer id, TypeAnalyse typeanalyse);
    void deleteTypeAnalyse(Integer id);
    List<TypeAnalyseDTO> getByTypeAnalyse(String typeAnalyse);
}
