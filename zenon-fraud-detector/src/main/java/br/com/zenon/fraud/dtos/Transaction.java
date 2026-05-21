package br.com.zenon.fraud.dtos;

public record Transaction(
        Integer step,
        Type type,
        Double amount,
        Origin originCustomer,
        Recipient recipientCustomer,
        boolean isFraud,
        boolean isFlaggedFraud) {
}
