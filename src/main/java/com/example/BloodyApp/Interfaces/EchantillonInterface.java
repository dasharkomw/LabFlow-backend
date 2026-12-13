package com.example.BloodyApp.Interfaces;

import com.example.BloodyApp.dto.EchantillonDTO;
import com.example.BloodyApp.entities.Echantillon;
import java.util.List;

public interface EchantillonInterface {
    List<EchantillonDTO> getEchantillon();
    EchantillonDTO getEchantillonById(Integer id);
    Echantillon saveEchantillon(Echantillon echantillon);
    Echantillon setEchantillon(Integer id, Echantillon echantillon);
    void deleteEchantillon(Integer id);
    List<Echantillon> getEchantillonByClient(int codeClient);
    List<EchantillonDTO> getByClientName(String name);
}