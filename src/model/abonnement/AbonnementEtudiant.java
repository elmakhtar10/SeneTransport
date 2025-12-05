package model.abonnement;

public class AbonnementEtudiant extends Abonnement{
    int remise;
    public AbonnementEtudiant(double prix, int dureeJours, int remise) {
        super(prix, dureeJours);
        this.remise = remise;
    }

    @Override
    public String getType() {
        return "Etudiant";
    }

    @Override
    public String toString() {
        return "Code: "+getCode()+", "+"Prix: "+getPrix()+", "
                +"Duree Jours: "+getDureeJours()+", "
                +"Type Abonnement: "+getType()
                +", "+"Remise: "+this.remise+"%";
    }

}
