package model.impl;

import model.entity.AbstractEntity;

import java.time.LocalDateTime;

public class Person extends AbstractEntity {
    String firstName;
    String lastName;
    LocalDateTime birthDate;

    public Person(String firstName, String lastName, LocalDateTime birthDate) {
        super();
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDateTime getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDateTime birthDate) {
        this.birthDate = birthDate;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String getInfo() {
        return "Person: " + getFullName() + ", born: " + birthDate;
    }
}
