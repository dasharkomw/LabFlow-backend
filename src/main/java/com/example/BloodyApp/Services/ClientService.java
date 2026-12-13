package com.example.BloodyApp.Services;

import com.example.BloodyApp.dto.ClientDTO;
import com.example.BloodyApp.entities.Client;
import com.example.BloodyApp.repositories.ClientRep;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.BloodyApp.Interfaces.ClientInterface;

import java.util.List;

@Service
@AllArgsConstructor
public class ClientService implements ClientInterface{
    private final ClientRep clientRep;
    private ClientDTO toDto(Client c){
        return new ClientDTO(c.getCodeClient(),c.getName(),c.getCpClient(),c.getVilleClient(),c.getTel());
    }
    @Override
    public List<ClientDTO> getClient() {
        return clientRep.findAll().stream().map(this::toDto).toList();
    }
    @Override
    public ClientDTO getClientById(Integer id){
        return clientRep.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public Client saveClient(Client client){
        return clientRep.save(client);
    }
    @Override
    public Client setClient(Integer id, Client client) {
        Client cli = clientRep.findById(id).orElse(null);
        if(cli != null){
            cli.setName(client.getName());
            cli.setCpClient(client.getCpClient());
            cli.setVilleClient(client.getVilleClient());
            cli.setTel(client.getTel());
            return clientRep.save(cli);
        }
        return null;
    }

    @Override
    public void deleteClient(Integer id){
        clientRep.deleteById(id);
    }
    @Override
    public List<ClientDTO> getByName(String name){
        return clientRep.findByNameContainingIgnoreCase(name).stream().map(this::toDto).toList();
    };

}
