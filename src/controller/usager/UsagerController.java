package controller.usager;

import model.usager.Usager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UsagerController {

    List<Usager> usagerList = new ArrayList<>();

    public void ajouterUsager(Usager usager){
        usagerList.add(usager);
    }

    public Usager rechercherUsager(String id){
        for(Usager usager : usagerList){
            if(usager.getNumeroId().equalsIgnoreCase(id)){
                return usager;
            }
        }
        return null;
    }

    public List<Usager> rechercherParNom(String nom){
        List<Usager> usagers = new ArrayList<>();
        for(Usager usager : usagerList){
            if(usager.getNom().equalsIgnoreCase(nom)){
                usagers.add(usager);
            }
        }
        return usagers;
    }

    public Set<String> listerEmails(){
        Set<String> emails = new HashSet<>();
        for(Usager usager : usagerList){
            emails.add(usager.getEmail());
        }
        return emails;
    }

    public List<Usager> getUsagerList(){
        return usagerList;
    }
}
