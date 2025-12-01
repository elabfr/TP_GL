package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DiplomeDeMoniteur {

    private final int numeroDiplome;
    private final Plongeur possesseur;

    private List<Embauche> embauches = new ArrayList<>();

    public DiplomeDeMoniteur(Plongeur possesseur, int numeroDiplome) {
        this.numeroDiplome = numeroDiplome;
        this.possesseur = possesseur;
    }

    public Plongeur getPossesseur() {
        return possesseur;
    }

    public int getNumeroDiplome() {
        return numeroDiplome;
    }

    /**
     * Retourne l'employeur actuel du moniteur.
     * - S'il n'a jamais été embauché → null
     * - Si la dernière embauche a une date de fin → null
     * - Sinon → employeur de cette embauche
     */
    public Club employeurActuel() {
        if (embauches.isEmpty()) {
            return null;
        }

        Embauche derniere = embauches.get(embauches.size() - 1);

        if (derniere.getFin() != null) {
            return null;
        }

        return derniere.getEmployeur();
    }

    /**
     * Enregistre une nouvelle embauche.
     * Si une embauche précédente est en cours, elle est automatiquement fermée.
     */
    public void nouvelleEmbauche(Club employeur, LocalDate debutNouvelle) {

        // si le moniteur avait déjà une embauche en cours → on la clôture
        Club empActuel = employeurActuel();
        if (empActuel != null) {
            Embauche actuelle = embauches.get(embauches.size() - 1);
            actuelle.terminer(debutNouvelle.minusDays(1));
        }

        Embauche nouvelle = new Embauche(debutNouvelle, this, employeur);
        embauches.add(nouvelle);
    }

    /**
     * Renvoie la liste complète des embauches du moniteur.
     */
    public List<Embauche> emplois() {
        return embauches;
    }
}
