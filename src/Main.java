import controller.abonnement.AbonnementController;
import controller.souscription.SouscriptionController;
import controller.usager.UsagerController;
import model.abonnement.AbonnementEtudiant;
import view.abonnement.AbonnementView;
import view.souscription.SouscriptionView;
import view.usager.UsagerView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AbonnementController abonnementController = new AbonnementController();
        UsagerController usagerController = new UsagerController();
        SouscriptionController souscriptionController = new SouscriptionController(usagerController);

        AbonnementView abonnement = new AbonnementView(abonnementController);
        UsagerView usager = new UsagerView(usagerController);
        SouscriptionView souscription = new SouscriptionView(souscriptionController,
                                                            usagerController,
                                                            abonnementController);
        Scanner scanner = new Scanner(System.in);

        int choix;
        do{
            System.out.println("=== MENU PRINCIPAL ===");
            System.out.println("1. Ajouter un abonnement");
            System.out.println("2. Ajouter un usager");
            System.out.println("3. Souscrire un abonnement");
            System.out.println("4. Afficher les abonnements d’un usager");
            System.out.println("5. Lister tous les usagers ");
            System.out.println("6. Lister tous les abonnements");
            System.out.println("7. Rechercher un abonnement par type");
            System.out.println("8. Calculer le prix moyen des abonnements");
            System.out.println("9. Afficher le total des revenus");
            System.out.println("0. Quitter");
            System.out.print("Faite votre choix: ");
            choix = scanner.nextInt();
            scanner.nextLine();
            switch (choix){
                case 1 -> abonnement.ajouterAbonnement();
                case 2 -> usager.ajouterUsager();
                case 3 -> souscription.souscrire();
                case 4 -> souscription.listerAbonnementUsager();
                case 5 -> usager.listerUsager();
                case 6 -> abonnement.afficherAbonnements();
                case 7 -> abonnement.rechercherParType();
                case 8 -> abonnement.calculerPrixMoyen();
                case 9 -> souscription.totalRevenuActuel();
                case 0 -> System.out.println("Au revoir...");
                default -> System.out.println("Choix invalide");
            }
        }while(choix != 0);
    }
}
