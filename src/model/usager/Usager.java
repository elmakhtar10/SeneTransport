package model.usager;

import model.abonnement.Abonnement;

import java.util.List;
import java.util.UUID;

public class Usager {


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumeroId() {
        return numeroId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    private String numeroId;
    private String nom;
    private String email;
    int age;
    public Usager(String nom, String email,int age){
        this.numeroId = getUniqueId();
        this.nom = nom;
        this.email = email;
        this.age = age;
    }

    private String getUniqueId(){
        return UUID.randomUUID().toString().substring(0,8);
    }

    public String toString(){
        return "Id: "+numeroId+", "+"Nom: "+nom+", "+"Email: "+email+", "+"Age: "+age;
    }


}
