package model.abonnement;

public class AbonnementMensuel extends Abonnement{
    public AbonnementMensuel(double prix){
        super(prix, 30);
    }

    @Override
    public String getType(){
        return "Mensuel";
    }

    @Override
    public String toString() {
        return "Code: "+getCode()+", "+"Prix: "+getPrix()
                +", "+"Duree Jours: "+getDureeJours()
                +", "+"Type Abonnement: "+getType();
    }


}
