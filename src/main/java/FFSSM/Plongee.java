package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Plongee {

    private Site lieu;
    private DiplomeDeMoniteur chefDePalanquee;
    private LocalDate date;
    private int profondeur;
    private int duree;

    private List<Plongeur> palanquee = new ArrayList<>();

    public Plongee(Site lieu, DiplomeDeMoniteur chefDePalanquee,
                   LocalDate date, int profondeur, int duree) {

        this.lieu = lieu;
        this.chefDePalanquee = chefDePalanquee;
        this.date = date;
        this.profondeur = profondeur;
        this.duree = duree;
    }

    /**
     * Ajoute un plongeur à la palanquée.
     */
    public void ajouteParticipant(Plongeur participant) {
        if (!palanquee.contains(participant)) {
            palanquee.add(participant);
        }
    }

    /**
     * Une plongée est conforme si tous les plongeurs de la palanquée
     * ont une licence valide à la date de la plongée.
     */
    public boolean estConforme() {
        for (Plongeur p : palanquee) {
            Licence l = p.licenceValide(this.date);
            if (l == null) {
                return false;
            }
        }
        return true;
    }

    // Getters utiles

    public LocalDate getDate() {
        return date;
    }

    public List<Plongeur> getPalanquee() {
        return palanquee;
    }

    public Site getLieu() {
        return lieu;
    }

    public DiplomeDeMoniteur getChefDePalanquee() {
        return chefDePalanquee;
    }

    public int getProfondeur() {
        return profondeur;
    }

    public int getDuree() {
        return duree;
    }
}
