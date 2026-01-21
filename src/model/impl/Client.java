package model.impl;

import model.ClientStatus;

import java.time.LocalDate;

public class Client extends Person {
    String clientCode;
    LocalDate registrationDate;
    ClientStatus status;
    List<Contract> contracts;
}
