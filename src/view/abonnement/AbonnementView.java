package view.abonnement;

import controller.abonnement.AbonnementController;
import model.abonnement.Abonnement;
import model.abonnement.AbonnementAnnuel;
import model.abonnement.AbonnementEtudiant;
import model.abonnement.AbonnementMensuel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AbonnementView {
    private Scanner scanner = new Scanner(System.in);
    private AbonnementController abonnementController;

    public AbonnementView(AbonnementController abonnementController){
        this.abonnementController = abonnementController;
    }
    public void ajouterAbonnement(){

        int choix = afficherMenuSelonType();
        Abonnement abonnement = creerAbonnementSelonType(choix);

        if(abonnement == null){
            System.out.println("Impossible de creer un abonnement.");
            return;
        }

        abonnementController.ajouterAbonnement(abonnement);
        System.out.println("Abonnement effectuer avec succes✅");
    }

    private int afficherMenuSelonType(){
        System.out.println("1. Abonnement Mensuel: ");
        System.out.println("2. Abonnement Annuel: ");
        System.out.println("3. Abonnement Etudiant: ");
        System.out.print("Choisir votre type d'abonnement: ");
        return scanner.nextInt();
    }

    private Abonnement creerAbonnementSelonType(int choix){
        double prix;
        int dureeJours;
        int remise;
        switch(choix){
            case 1 ->{
                prix = scanPrice("Entrez le prix de l'abonnement: ");
                return new AbonnementMensuel(prix);
            }
            case 2 -> {
                prix = scanPrice("Entrez le prix de l'abonnement: ");
                return new AbonnementAnnuel(prix);
            }
            case 3 -> {
                prix = scanPrice("Entrez le prix de l'abonnement: ");
                dureeJours = scanSubscriptionDuration("Entrez la duree de l'abonnement: ");
                remise = scanDiscount("Entrez la remise pour l'etudiant: ");

                return new AbonnementEtudiant(prix, dureeJours, remise);
            }
            default -> System.out.println("Choix invalide");
        }
        return null;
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

    public void afficherAbonnements(){
        abonnementController.afficherAbonnements();
    }

    public void rechercherParCode(){
        if(abonnementController.getAbonnementList().isEmpty()){
            System.out.println("La liste est vide.");
            return;
        }
        System.out.print("Entrez le code");
        String code = scanner.nextLine();
        Abonnement abonnements = abonnementController.rechercherParCode(code);
        if(abonnements == null){
            System.out.println("Ce code n'existe pas.");
            return;
        }
        System.out.println(abonnements);
    }

    public void rechercherParType(){
        if(abonnementController.getAbonnementList().isEmpty()){
            System.out.println("La liste est vide.");
            return;
        }
        System.out.println("1. Annuel");
        System.out.println("2. Mensuel");
        System.out.println("3. Etudiant");
        System.out.print("Choisir le type d'abonnement: ");
        int choix = scanner.nextInt();
        List<Abonnement> abonnements = new ArrayList<>();
        switch (choix){
            case 1 -> {
                abonnements = abonnementController.rechercherParType("Annuel");
                if(abonnements.isEmpty()){
                    System.out.println("Il n'y a pas encore d'abonnement Annuel");
                    return;
                }
                displayList(abonnements);
            }
            case 2 -> {
                abonnements = abonnementController.rechercherParType("Mensuel");
                if(abonnements.isEmpty()){
                    System.out.println("Il n'y a pas encore d'abonnement Annuel");
                    return;
                }
                displayList(abonnements);
            }
            case 3 -> {
                abonnements = abonnementController.rechercherParType("Etudiant");
                if(abonnements.isEmpty()){
                    System.out.println("Il n'y a pas encore d'abonnement Annuel");
                    return;
                }
                displayList(abonnements);

            }
            default -> System.out.println("Choix invalide");
        }
    }
    private void displayList(List<Abonnement> abonnements){
        for(Abonnement abonnement : abonnements){
            System.out.println(abonnement);
        }
    }

    public void calculerPrixMoyen(){
        if(abonnementController.getAbonnementList().isEmpty()){
            System.out.println("La liste est vide.");
            return;
        }
        double prixMoyen = abonnementController.calculerPrixMoyen();
        System.out.println("Le prix moyen est : "+prixMoyen);
    }

    public void trierParPrixAsc(){
        List<Abonnement> abonnements = abonnementController.trierParPrixAsc();
        for(Abonnement abonnement : abonnements){
            int index = abonnements.indexOf(abonnement)+1;
            System.out.println(index+"- "+abonnement);
        }
    }

    public Abonnement getSubscriptionByType(String type){
        for(Abonnement abonnement : abonnementController.getAbonnementList()){
            if(abonnement.getType().equalsIgnoreCase(type)){
                return abonnement;
            }
        }
        return null;
    }
}
