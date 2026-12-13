package com.example.BloodyApp.Interfaces;

import com.example.BloodyApp.dto.ClientDTO;
import com.example.BloodyApp.entities.Client;
import java.util.List;

public interface ClientInterface {
    List<ClientDTO> getClient();
    ClientDTO getClientById(Integer id);
    Client saveClient(Client client);
    Client setClient(Integer id, Client client);
    void deleteClient(Integer id);
    List<ClientDTO> getByName(String name);


}
