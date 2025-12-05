package model.souscription;

import model.abonnement.Abonnement;
import model.usager.Usager;

public class Souscription {
    private Abonnement abonnement;
    private Usager usager;

    public Abonnement getAbonnement() {
        return abonnement;
    }

    public void setAbonnement(Abonnement abonnement) {
        this.abonnement = abonnement;
    }

    public Usager getUsager() {
        return usager;
    }

    public void setUsager(Usager usager) {
        this.usager = usager;
    }

    public Souscription(Abonnement abonnement, Usager usager) {
        this.abonnement = abonnement;
        this.usager = usager;
    }
}
