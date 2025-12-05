package view.usager;

import controller.usager.UsagerController;
import model.abonnement.Abonnement;
import model.usager.Usager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class UsagerView {

    UsagerController usagerController;
    public UsagerView(UsagerController usagerController){
        this.usagerController = usagerController;
    }
    Scanner scanner = new Scanner(System.in);

    private Usager scanUsagerInformation(){
        int age;
        System.out.println("Entrez votre nom: ");
        String nom = scanner.nextLine();
        System.out.println("Entrez votre email: ");
        String email = scanner.nextLine();
        while(!email.contains("@") || !email.contains(".")){
            System.out.println("Entrez votre email: ");
            email = scanner.nextLine();
        }
        do{
            System.out.println("Entrez votre age: ");
            age = scanner.nextInt();
        }while(age < 16);
        scanner.nextLine();
        return new Usager(nom, email, age);
    }

    public void ajouterUsager(){
        Usager usager = scanUsagerInformation();
        usagerController.ajouterUsager(usager);
        System.out.println("Usager ajouter avec succes✅");
    }

    public void rechercherUsager(){
        System.out.println("Entrez l'id de l'usager: ");
        String id = scanner.nextLine();
        Usager usager = usagerController.rechercherUsager(id);
        System.out.println(usager);
    }

    public void rechercherParNom(){
        System.out.println("Entrez le nom a rechercher: ");
        String nom = scanner.nextLine();
        List<Usager> usagers = usagerController.rechercherParNom(nom);
        displayList(usagers);
    }

    public void listerUsager(){
        List<Usager> usagers = usagerController.getUsagerList();
        for(Usager usager : usagers){
            System.out.println(usager);
        }
    }

    private void displayList(List<Usager> listes){
        for(Usager liste : listes){
            System.out.println(liste);
        }
    }

    public void listerEmails(){
        Set<String> emails = usagerController.listerEmails();
        for(String email : emails){
            System.out.println(email);
        }
    }

}
