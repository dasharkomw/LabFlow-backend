package com.example.BloodyApp.repositories;

import com.example.BloodyApp.entities.Realiser;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RealiserRep extends JpaRepository <Realiser,Integer> {
List<Realiser> findByEchantillonCodeEchantillon(int codeEchantillon);
List<Realiser> findByTypeAnalyseRefTypeAnalyse(int refTypeAnalyse);
List<Realiser> findByEchantillonClientNameContainingIgnoreCase(String name);
}
