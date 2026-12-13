package com.example.BloodyApp.Controllers;

import com.example.BloodyApp.Services.ClientService;
import com.example.BloodyApp.dto.ClientDTO;
import com.example.BloodyApp.entities.Client;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200/")
@RestController
@AllArgsConstructor
@RequestMapping("/client")
public class ClientController {
    private final ClientService clientService;
    @GetMapping
    public List<ClientDTO> getClient(){
        return clientService.getClient();
    }
    @GetMapping("/{id}")
    public ClientDTO getClientById(@PathVariable Integer id){
        return clientService.getClientById(id);
    }
    @PostMapping()
    public Client saveClient(@RequestBody Client client){
        return clientService.saveClient(client);
    }
    @PutMapping("/{id}")
    public Client setClient(@PathVariable Integer id, @RequestBody Client client){
        return clientService.setClient(id,client);
    }
    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Integer id){
        clientService.deleteClient(id);
    }
    @GetMapping("/search/{name}")
    public List<ClientDTO> getByName(@PathVariable String name){
        return clientService.getByName(name);
}}
