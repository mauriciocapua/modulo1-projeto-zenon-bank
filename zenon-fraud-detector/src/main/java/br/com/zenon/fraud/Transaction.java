package br.com.zenon.fraud;

public record Transaction(
        Integer step,
        Type type,
        Double amount,
        String nameOrig,
        Double oldbalanceOrg,
        Double newbalanceOrig,
        String nameDest,
        Double oldbalanceDest,
        Double newbalanceDest,
        boolean isFraud,
        boolean isFlaggedFraud) {
}
