package controller.souscription;

import controller.usager.UsagerController;
import model.abonnement.Abonnement;
import model.abonnement.AbonnementDejaSouscritException;
import model.souscription.Souscription;
import model.usager.Usager;
import model.usager.UsagerInexistantException;
import view.abonnement.AbonnementView;

import java.util.ArrayList;
import java.util.List;

public class SouscriptionController {

    List<Souscription> souscriptionList = new ArrayList<>();
    private UsagerController usagerController;
    public SouscriptionController(UsagerController usagerController){
        this.usagerController = usagerController;
    }
    private boolean isSubscriptionPurchased(String idUsager, Abonnement abonnement,
                                            List<Souscription> souscriptionList){
        for(Souscription souscription : souscriptionList){
            if(souscription.getUsager().getNumeroId().equalsIgnoreCase(idUsager)
               && souscription.getAbonnement().getCode().equalsIgnoreCase(abonnement.getCode())){
                return true;
            }
        }
        return false;
    }

    public void souscrire(String idUsager, Abonnement abonnement){
        if(isSubscriptionPurchased(idUsager, abonnement, souscriptionList)){
            throw new AbonnementDejaSouscritException("L'usager a deja pris un abonnement "+abonnement.getType());
        }
        Usager usager = rechercherUsagerById(idUsager);
        if(usager == null){
            throw new UsagerInexistantException("L'usager n'existe pas, veuillez le creer.");
        }
        Souscription souscription = new Souscription(abonnement, usager);
        souscriptionList.add(souscription);
    }

    private Usager rechercherUsagerById(String idUsager){

        List<Usager> usagers = usagerController.getUsagerList();
        for(Usager usager : usagers){
            if(usager.getNumeroId().equalsIgnoreCase(idUsager)){
                return usager;
            }
        }
        return null;
    }

    public List<Abonnement> abonnementsUsager(String idUsager){
        if(souscriptionList.isEmpty()){
            System.out.println("Il n'y pas encore de souscription");
            return null;
        }
        List<Abonnement> abonnements = new ArrayList<>();
        for(Souscription souscription : souscriptionList){
            if(souscription.getUsager().getNumeroId().equalsIgnoreCase(idUsager)){
                abonnements.add(souscription.getAbonnement());
            }
        }
        return abonnements;
    }

    public int nombreTotalSouscriptions(){
        if(souscriptionList.isEmpty()){
            System.out.println("Il n'y pas encore de souscription");
            return 0;
        }
        return souscriptionList.size();
    }

    public double totalRevenuActuel(){
        if(souscriptionList.isEmpty()){
            System.out.println("Il n'y pas encore de souscription");
            return 0;
        }
        double somme = 0;
        for(Souscription souscription : souscriptionList){
            somme += souscription.getAbonnement().getPrix();
        }
        return somme;
    }
}
