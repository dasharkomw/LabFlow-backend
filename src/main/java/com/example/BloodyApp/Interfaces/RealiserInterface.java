package com.example.BloodyApp.Interfaces;
import com.example.BloodyApp.dto.RealiserDTO;
import com.example.BloodyApp.entities.Realiser;

import java.util.List;
public interface RealiserInterface {
    List<RealiserDTO> getRealiser();
    List<RealiserDTO> getByClientName(String name);
    RealiserDTO getRealiserById(Integer id);
    Realiser saveRealiser(Realiser realiser);
    Realiser setRealiser(Integer id,Realiser realiser);
    void deleteRealiser(Integer id);
    List <RealiserDTO> findByEchantillon(int codeEchantillon);
    List <RealiserDTO> findByTypeAnalyse(int refTypeAnalyse);
}
