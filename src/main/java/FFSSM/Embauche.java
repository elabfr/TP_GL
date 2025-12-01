package FFSSM;

import java.time.LocalDate;

import lombok.Getter;

@Getter
public class Embauche {

    private final LocalDate debut;
    private LocalDate fin;

    private final DiplomeDeMoniteur employe;
    private final Club employeur;

    public Embauche(LocalDate debut, DiplomeDeMoniteur employe, Club employeur) {
        this.debut = debut;
        this.employe = employe;
        this.employeur = employeur;
        this.fin = null;
    }

    public void terminer(LocalDate fin) {
        this.fin = fin;
    }

    public boolean estTerminee() {
        return fin != null;
    }
}
