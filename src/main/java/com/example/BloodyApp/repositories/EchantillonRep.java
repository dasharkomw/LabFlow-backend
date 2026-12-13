package com.example.BloodyApp.repositories;

import com.example.BloodyApp.entities.Echantillon;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EchantillonRep extends JpaRepository <Echantillon,Integer>{
    List<Echantillon> findByClientCodeClient(int codeClient);
    List<Echantillon> findByClientNameContainingIgnoreCase(String name);


}
