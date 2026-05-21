package br.com.zenon.fraud.dtos;

public class Origin {

    String nameOrig;
    Double oldbalanceOrg;
    Double newbalanceOrig;

    public Origin(String nameOrig, Double oldbalanceOrg, Double newbalanceOrig) {
        this.nameOrig = nameOrig;
        this.oldbalanceOrg = oldbalanceOrg;
        this.newbalanceOrig = newbalanceOrig;
    }

    @Override
    public String toString() {
        return "Origin{" +
                "name='" + nameOrig + '\'' +
                ", oldbalanceOrg=" + oldbalanceOrg +
                ", newbalanceOrig=" + newbalanceOrig +
                '}';
    }
}
