package br.com.zenon.fraud.dtos;

public class Recipient extends Origin {
    public Recipient(String s, Double aDouble, Double aDouble1) {
        super(s, aDouble, aDouble1);
    }

    @Override
    public String toString() {
        return "Recipient{" +
                "name='" + nameOrig + '\'' +
                ", oldbalanceOrg=" + oldbalanceOrg +
                ", newbalanceOrig=" + newbalanceOrig +
                '}';
    }
}
