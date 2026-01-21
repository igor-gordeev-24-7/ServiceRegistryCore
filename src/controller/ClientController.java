package controller;

import model.impl.Client;

import java.util.ArrayList;
import java.util.List;

public class ClientController {
    List<Client> clients;

    public ClientController(List<Client> clients) {
        this.clients = clients;
    }

    public ClientController() {
        this.clients = new ArrayList<>();
    }
}
