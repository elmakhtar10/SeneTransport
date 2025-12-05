package model.abonnement;

public class AbonnementAnnuel extends Abonnement{

    public AbonnementAnnuel(double prix) {
        super(prix, 365);
    }

    @Override
    public String getType() {
        return "Annuel";
    }

    @Override
    public String toString() {
        return "Code: "+getCode()+", "+"Prix: "+getPrix()+", "
                +"Duree Jours: "+getDureeJours()+", "
                +"Type Abonnement: "+getType();
    }
}
