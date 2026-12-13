package com.example.BloodyApp.Services;
import com.example.BloodyApp.entities.Echantillon;
import com.example.BloodyApp.repositories.EchantillonRep;
import com.example.BloodyApp.Interfaces.EchantillonInterface;
import com.example.BloodyApp.dto.EchantillonDTO;
import java.util.List;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class EchantillonService implements EchantillonInterface {
    private final EchantillonRep echantillonRep;
    private EchantillonDTO toDto(Echantillon e){
        return new EchantillonDTO(
        e.getCodeEchantillon(),
        e.getDateEntree(),
        e.getClient() == null ? null : e.getClient().getCodeClient(),
        e.getClient() == null ? null : e.getClient().getName());
    }
    @Override
    public List<EchantillonDTO> getEchantillon(){
    return echantillonRep.findAll().stream().map(this::toDto).toList();
    }
    @Override
    public EchantillonDTO getEchantillonById(Integer id){
        return echantillonRep.findById(id).map(this::toDto).orElse(null);
    };
    @Override
    public Echantillon saveEchantillon(Echantillon echantillon){
        return echantillonRep.save(echantillon);
    };
    @Override
    public Echantillon setEchantillon(Integer id, Echantillon echantillon){
        Echantillon echan = echantillonRep.findById(id).orElse(null);
        if(echan != null){
            echan.setDateEntree(echantillon.getDateEntree());
            echan.setClient(echantillon.getClient());
            return echantillonRep.save(echan);
        }
        return null;
    }
    @Override
    public void deleteEchantillon(Integer id){
        echantillonRep.deleteById(id);
    };
    @Override
    public List<Echantillon> getEchantillonByClient(int codeClient){
        return echantillonRep.findByClientCodeClient(codeClient);
    }
    @Override
    public List<EchantillonDTO> getByClientName(String name){
        return echantillonRep.findByClientNameContainingIgnoreCase(name).stream().map(this::toDto).toList();
    };

}
