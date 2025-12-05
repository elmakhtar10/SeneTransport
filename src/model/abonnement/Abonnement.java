package model.abonnement;

import java.util.UUID;

public abstract class Abonnement {

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String getCode() {
        return code;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public void setDureeJours(int dureeJours) {
        this.dureeJours = dureeJours;
    }

    private String code;
    private double prix;
    private int dureeJours;
    public Abonnement(double prix, int dureeJours){
        this.code = generateCode();
        this.prix = prix;
        this.dureeJours = dureeJours;
    }

    public abstract String getType();
    public abstract String toString();

    private String generateCode(){
        return UUID.randomUUID().toString().substring(0,8);
    }
}
