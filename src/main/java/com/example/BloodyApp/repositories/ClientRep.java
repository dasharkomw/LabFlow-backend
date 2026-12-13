package com.example.BloodyApp.repositories;

import com.example.BloodyApp.dto.ClientDTO;
import com.example.BloodyApp.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ClientRep extends JpaRepository<Client,Integer> {
    List<Client> findByNameContainingIgnoreCase(String name);
}
