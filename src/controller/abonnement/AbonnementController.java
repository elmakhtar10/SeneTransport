package controller.abonnement;

import model.abonnement.Abonnement;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AbonnementController {

    private List<Abonnement> abonnementList = new ArrayList<>();

    public void ajouterAbonnement(Abonnement abonnement){
        abonnementList.add(abonnement);
    }

    public Abonnement rechercherParCode(String code){
        for(Abonnement abonnement : abonnementList){
            if(abonnement.getCode().equalsIgnoreCase(code)){
                return abonnement;
            }
        }
        return null;
    }

    public List<Abonnement> rechercherParType(String type){
        List<Abonnement> abonnements = new ArrayList<>();
        for(Abonnement abonnement : abonnementList){
            if(abonnement.getType().equalsIgnoreCase(type)){
                abonnements.add(abonnement);
            }
        }
        return abonnements;
    }

    public double calculerPrixMoyen(){
        double somme = 0;
        for(Abonnement abonnement : abonnementList){
            somme += abonnement.getPrix();
        }
        return somme / abonnementList.size();
    }

    public List<Abonnement> trierParPrixAsc(){
        abonnementList.sort(Comparator.comparingDouble(Abonnement::getPrix));
        return abonnementList;
    }

    public void afficherAbonnements(){
        for(Abonnement abonnement : abonnementList){
            System.out.println(abonnement);
        }
    }

    public List<Abonnement> getAbonnementList(){
        return abonnementList;
    }
}
