package com.example.BloodyApp.Controllers;

import com.example.BloodyApp.Services.RealiserService;
import com.example.BloodyApp.dto.RealiserDTO;
import com.example.BloodyApp.entities.Realiser;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/realiser")
@AllArgsConstructor
public class RealiserController {
    private final RealiserService realiserService;
    @GetMapping
    public List<RealiserDTO> getRealiser(){
        return realiserService.getRealiser();
    }
    @GetMapping("/{id}")
    public RealiserDTO getRealiserById(@PathVariable Integer id){
        return realiserService.getRealiserById(id);
    }
    @PostMapping
    public Realiser saveRealiser(@RequestBody Realiser realiser){
        return realiserService.saveRealiser(realiser);
    }
    @PutMapping("/{id}")
    public Realiser setRealiser(@PathVariable Integer id, @RequestBody Realiser realiser){
        return realiserService.setRealiser(id,realiser);
    }
    @DeleteMapping("/{id}")
    public void deleteRealiser(@PathVariable Integer id){
        realiserService.deleteRealiser(id);
    }
    @GetMapping("/echantillon/{codeEchantillon}")
    public List<RealiserDTO> getRealiserByEchantillon(@PathVariable Integer codeEchantillon){
        return realiserService.findByEchantillon(codeEchantillon);
    }
    @GetMapping("/type-analyse/{refTypeAnalyse}")
    public List<RealiserDTO> getRealiserByTypeAnalyse(@PathVariable int refTypeAnalyse){
        return realiserService.findByTypeAnalyse(refTypeAnalyse);
    }
    @GetMapping("/search/{name}")
    public List<RealiserDTO> getByClientName(@PathVariable String name){
        return realiserService.getByClientName(name);
}
}
