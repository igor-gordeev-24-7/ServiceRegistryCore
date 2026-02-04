package model.impl;

import model.ContractStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Contract {
    private String contractNumber;
    private Client client;
    private ContractStatus contractStatus;
    private BigDecimal amount;
    private LocalDate startDate;
    private LocalDate endDate;

    public Contract(String contractNumber, Client client, ContractStatus contractStatus, BigDecimal amount, LocalDate startDate, LocalDate endDate) {
        this.contractNumber = contractNumber;
        this.client = client;
        this.contractStatus = contractStatus;
        this.amount = amount;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getContractNumber() {
        return contractNumber;
    }

    public Client getClient() {
        return client;
    }


    public String getClientFullName() {
        return client.getClietnName();
    }

    public ContractStatus getContractStatus() {
        return contractStatus;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public boolean isActive() {
        LocalDate today = LocalDate.now();
        return isActiveOnDate(today);
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void setContractStatus(ContractStatus contractStatus) {
        this.contractStatus = contractStatus;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public boolean isActiveOnDate(LocalDate date) {
        if  (startDate == null) {
            return false;
        }

        if (date.isBefore(startDate)) {
            return false;
        }

        if (endDate == null) {
            return true;
        }

        if (date.isAfter(endDate)) {
            return false;
        }

        return true;
    }
}
