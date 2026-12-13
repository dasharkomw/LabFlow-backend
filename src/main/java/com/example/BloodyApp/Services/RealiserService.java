package com.example.BloodyApp.Services;

import com.example.BloodyApp.Interfaces.RealiserInterface;
import com.example.BloodyApp.dto.RealiserDTO;
import com.example.BloodyApp.entities.Realiser;
import com.example.BloodyApp.repositories.RealiserRep;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class RealiserService implements RealiserInterface {
    private final RealiserRep realiserRep;

    private RealiserDTO toDto(Realiser r){
        return new RealiserDTO(r.getId(),
                r.getTypeAnalyse().getRefTypeAnalyse(),
                r.getTypeAnalyse().getTypeAnalyse(),
                r.getEchantillon().getCodeEchantillon(),
                r.getEchantillon().getClient().getName(),
                r.getDateRealisation());
    }

    @Override
    public List<RealiserDTO> getRealiser() {
        return realiserRep.findAll().stream().map(this::toDto).toList();
    }
    @Override
    public RealiserDTO getRealiserById(Integer id){
        return realiserRep.findById(id).map(this::toDto).orElse(null);
    }
    @Override
    public Realiser saveRealiser(Realiser realiser){
        return realiserRep.save(realiser);
    }
    @Override
    public Realiser setRealiser(Integer id,Realiser realiser){
        Realiser real = realiserRep.findById(id).orElse(null);
        if (real!=null){
            real.setTypeAnalyse(realiser.getTypeAnalyse());
            real.setEchantillon(realiser.getEchantillon());
            real.setDateRealisation(realiser.getDateRealisation());
            return realiserRep.save(real);
        }
        return null;
    }
    @Override
    public void deleteRealiser(Integer id){
        realiserRep.deleteById(id);
    }
    @Override
    public List<RealiserDTO> findByEchantillon(int codeEchantillon){
        return realiserRep.findByEchantillonCodeEchantillon(codeEchantillon).stream().map(this::toDto).toList();
    }
    @Override
    public List<RealiserDTO> findByTypeAnalyse(int refTypeAnalyse){
        return realiserRep.findByTypeAnalyseRefTypeAnalyse(refTypeAnalyse).stream().map(this::toDto).toList();
    }
    @Override
    public List<RealiserDTO> getByClientName(String name){
        return realiserRep.findByEchantillonClientNameContainingIgnoreCase(name).stream().map(this::toDto).toList();
    };
}
