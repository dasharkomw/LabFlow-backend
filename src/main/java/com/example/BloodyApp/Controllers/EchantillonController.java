package com.example.BloodyApp.Controllers;

import com.example.BloodyApp.Services.EchantillonService;
import com.example.BloodyApp.dto.EchantillonDTO;
import com.example.BloodyApp.entities.Echantillon;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/echantillon")
@AllArgsConstructor
public class EchantillonController {
    private final EchantillonService echantillonService;
    @GetMapping
    public List<EchantillonDTO>getEchantillon(){
        return echantillonService.getEchantillon();
    }
    @GetMapping("/{id}")
    public EchantillonDTO getEchantillonById(@PathVariable Integer id){
        return echantillonService.getEchantillonById(id);
    }
    @PostMapping()
    public Echantillon saveEchantillon(@RequestBody Echantillon echantillon){
        return echantillonService.saveEchantillon(echantillon);
    }
    @PutMapping("/{id}")
    public Echantillon setEchantillon(@PathVariable Integer id, @RequestBody Echantillon echantillon){
        return echantillonService.setEchantillon(id,echantillon);
    }
    @DeleteMapping("/{id}")
    public void deleteEchantillon(@PathVariable Integer id){
        echantillonService.deleteEchantillon(id);
    }
    @GetMapping("/client/{codeClient}")
    public List<Echantillon> getEchantillonByClient(@PathVariable int codeClient){
        return echantillonService.getEchantillonByClient(codeClient);
    }
    @GetMapping("/search/{name}")
    public List<EchantillonDTO> getByClientName(@PathVariable String name){
        return echantillonService.getByClientName(name);
    }
}
