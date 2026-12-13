package com.example.BloodyApp.repositories;

import com.example.BloodyApp.entities.TypeAnalyse;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TypeAnalyseRep extends JpaRepository <TypeAnalyse,Integer>{
    List<TypeAnalyse> findByTypeAnalyseContainingIgnoreCase(String typeAnalyse);
}
