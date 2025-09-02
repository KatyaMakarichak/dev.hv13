
package com.spacetravel.service;

import com.spacetravel.dao.ClientDaoService;
import com.spacetravel.entity.Client;

public class ClientCrudService {
    private final ClientDaoService dao;

    public ClientCrudService(ClientDaoService dao) {
        this.dao = dao;
    }

    public void createClient(String name) {
        if (name == null || name.length() < 3 || name.length() > 200) {
            throw new ValidationException("Client name must be between 3 and 200 characters.");
        }
        Client client = new Client();
        client.setName(name);
        dao.save(client);
    }
}
