package view.souscription;

import controller.abonnement.AbonnementController;
import controller.souscription.SouscriptionController;
import controller.usager.UsagerController;
import model.abonnement.*;
import model.souscription.Souscription;
import model.usager.Usager;
import model.usager.UsagerInexistantException;
import view.abonnement.AbonnementView;
import view.usager.UsagerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SouscriptionView {

    Scanner scanner = new Scanner(System.in);
    SouscriptionController souscriptionController;
    UsagerController usagerController;
    AbonnementController abonnementController;

    public SouscriptionView(SouscriptionController souscriptionController,
                            UsagerController usagerController,
                            AbonnementController abonnementController){
        this.souscriptionController = souscriptionController;
        this.usagerController = usagerController;
        this.abonnementController = abonnementController;
    }

    public void souscrire() {
        System.out.println("=== SOUSCRIPTION ===");
        System.out.print("Entrez l'id de l'usager: ");
        String idUsager = scanner.nextLine();

        try {
            int choix = afficherMenuSelonType();
            String type = getType(choix);
            Abonnement abonnement = getSubscriptionType(type);

            if (abonnement == null) {
                System.out.println("Impossible de creer un abonnement.");
                return;
            }
            souscriptionController.souscrire(idUsager, abonnement);
            System.out.println("Usager souscris avec succes ✅");
        } catch (AbonnementDejaSouscritException | UsagerInexistantException e) {
            System.out.println(e.getMessage());
        }
    }


    private Abonnement getSubscriptionType(String type){
        List<Abonnement> abonnementList = abonnementController.getAbonnementList();
        for(Abonnement abonnement : abonnementList){
            if(abonnement.getType().equalsIgnoreCase(type)){
                return abonnement;
            }
        }
        return null;
    }

    private String getType(int choix){
        String type = switch (choix) {
            case 1 -> "Mensuel";
            case 2 -> "Annuel";
            case 3 -> "Etudiant";
            default -> null;
        };
        return type;
    }

    private int afficherMenuSelonType(){
        System.out.println("1. Abonnement Mensuel: ");
        System.out.println("2. Abonnement Annuel: ");
        System.out.println("3. Abonnement Etudiant: ");
        System.out.print("Choisir votre type d'abonnement: ");
        return scanner.nextInt();
    }

    private double scanPrice(String message){
        System.out.print(message);
        double prix = scanner.nextDouble();
        while(prix < 0){
            System.out.println("Le prix doit etre superieur a 0.");
            System.out.print(message);
            prix = scanner.nextDouble();
        }
        return prix;
    }

    private int scanSubscriptionDuration(String message){

        System.out.print(message);
        int dureeJours = scanner.nextInt();
        while (dureeJours < 7){
            System.out.println("La duree de l'abonnement doit etre superieur ou egal a 7 jours.");
            System.out.print(message);
            dureeJours = scanner.nextInt();
        }
        return dureeJours;
    }

    private int scanDiscount(String message){

        System.out.print(message);
        int remise = scanner.nextInt();
        while (remise < 0 || remise > 50){
            System.out.println("La remise doit etre comprise entre 0 et 50%");
            System.out.print(message);
            remise = scanner.nextInt();
        }
        return remise;
    }

    public void listerAbonnementUsager(){
        System.out.print("Entrez l'id de l'usager: ");
        String usagerId = scanner.nextLine();
        List<Abonnement> abonnements = souscriptionController.abonnementsUsager(usagerId);
        for(Abonnement abonnement : abonnements){
            System.out.println(abonnement);
        }
    }

    public void nombreTotalSouscriptions(){
        System.out.println(souscriptionController.nombreTotalSouscriptions());
    }

    public void totalRevenuActuel(){
        System.out.println("Le revenu total actuel est: "+souscriptionController.totalRevenuActuel());
    }
}
