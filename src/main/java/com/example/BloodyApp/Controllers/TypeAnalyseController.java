package com.example.BloodyApp.Controllers;

import com.example.BloodyApp.Services.TypeAnalyseService;
import com.example.BloodyApp.dto.TypeAnalyseDTO;
import com.example.BloodyApp.entities.TypeAnalyse;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@AllArgsConstructor
@RequestMapping("/type-analyse")
public class TypeAnalyseController {
    private final TypeAnalyseService typeAnalyseService;
    @GetMapping
    public List<TypeAnalyseDTO> getTypeAnalyse(){
        return typeAnalyseService.getTypeAnalyse();
    }
    @GetMapping("/{id}")
    public TypeAnalyseDTO getTypeAnalyseById(@PathVariable Integer id){
        return typeAnalyseService.getTypeAnalyseById(id);
    }
    @PostMapping()
    public TypeAnalyse saveTypeAnalyse(@RequestBody TypeAnalyse typeAnalyse){
        return typeAnalyseService.saveTypeAnalyse(typeAnalyse);
    }
    @PutMapping("/{id}")
    public TypeAnalyse setTypeAnalyse(@PathVariable Integer id, @RequestBody TypeAnalyse typeAnalyse){
        return typeAnalyseService.setTypeAnalyse(id,typeAnalyse);
    }
    @DeleteMapping("/{id}")
    public void deleteTypeAnalyse(@PathVariable Integer id){
        typeAnalyseService.deleteTypeAnalyse(id);
    }
    @GetMapping("/search/{typeAnalyse}")
    public List<TypeAnalyseDTO> getByTypeAnalyse(@PathVariable String typeAnalyse){
        return typeAnalyseService.getByTypeAnalyse(typeAnalyse);
    }
}