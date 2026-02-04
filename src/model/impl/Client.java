package model.impl;

import model.ClientStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Client extends Person {
    String clientCode;
    LocalDate registrationDate;
    ClientStatus status;

    public Client(String firstName,
                  String lastName,
                  String clientCode,
                  LocalDate birthDate,
                  LocalDate registrationDate,
                  ClientStatus status) {
        super(firstName, lastName, birthDate);
        this.clientCode = clientCode;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public String getClietnName() {
        return "Имя- " + getFirstName()  + " Фамилия- "  + getLastName();
    }

    public String getClientCode() {
        return clientCode;
    }

    public void setClientCode(String clientCode) {
        this.clientCode = clientCode;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public ClientStatus getStatus() {
        return status;
    }

    public void setStatus(ClientStatus status) {
        this.status = status;
    }
}
