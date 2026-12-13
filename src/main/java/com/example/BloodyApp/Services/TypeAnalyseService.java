package com.example.BloodyApp.Services;

import com.example.BloodyApp.Interfaces.TypeAnalyseInterface;
import com.example.BloodyApp.dto.TypeAnalyseDTO;
import com.example.BloodyApp.entities.TypeAnalyse;
import com.example.BloodyApp.repositories.TypeAnalyseRep;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TypeAnalyseService implements TypeAnalyseInterface {
    private final TypeAnalyseRep typeAnalyseRep;
    private TypeAnalyseDTO toDto(TypeAnalyse t){
        return new TypeAnalyseDTO(t.getRefTypeAnalyse(),t.getDesignation(),t.getTypeAnalyse(),t.getPrixTypeAnalyse());
    }
    @Override
    public List<TypeAnalyseDTO> getTypeAnalyse(){
        return typeAnalyseRep.findAll().stream().map(this::toDto).toList();
    }
    @Override
    public TypeAnalyseDTO getTypeAnalyseById(Integer id){
        return typeAnalyseRep.findById(id).map(this::toDto).orElse(null);
    }
    @Override
    public TypeAnalyse saveTypeAnalyse(TypeAnalyse typeAnalyse){
        return typeAnalyseRep.save(typeAnalyse);
    }
    @Override
    public TypeAnalyse setTypeAnalyse(Integer id, TypeAnalyse typeAnalyse){
        TypeAnalyse tipo = typeAnalyseRep.findById(id).orElse(null);
        if (tipo != null){
            tipo.setDesignation(typeAnalyse.getDesignation());
            tipo.setTypeAnalyse(typeAnalyse.getTypeAnalyse());
            tipo.setPrixTypeAnalyse(typeAnalyse.getPrixTypeAnalyse());
            return typeAnalyseRep.save(tipo);
        }
        return null;
    }
    @Override
    public void deleteTypeAnalyse(Integer id){
        typeAnalyseRep.deleteById(id);
    }
    @Override
    public List<TypeAnalyseDTO> getByTypeAnalyse(String typeAnalyse){
        return typeAnalyseRep.findByTypeAnalyseContainingIgnoreCase(typeAnalyse).stream().map(this::toDto).toList();
    };
}
