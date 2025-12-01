package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class Plongeur extends Personne {

    @Getter @Setter
    private int niveau;

    @Getter @Setter
    private GroupeSanguin groupe;

    private List<Licence> licences = new ArrayList<>();

    public Plongeur(String numeroINSEE, String nom, String prenom, String adresse,
                    String telephone, LocalDate naissance,
                    int niveau, GroupeSanguin groupe) {

        super(nom);
        this.numeroINSEE = numeroINSEE;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.naissance = naissance;

        this.niveau = niveau;
        this.groupe = groupe;
    }

 
    public void ajouteLicence(Licence l) {
        licences.add(l);
        l.setPossesseur(this);
    }

    /**
     * Retourne la **dernière licence valide** à une date donnée.
     * @param d la date à tester
     * @return la licence valide ou null.
     */
    public Licence licenceValide(LocalDate d) {
        Licence derniere = null;

        for (Licence l : licences) {
            if (l.estValide(d)) {
                if (derniere == null || l.getDelivrance().isAfter(derniere.getDelivrance())) {
                    derniere = l;
                }
            }
        }
        return derniere;
    }

    public List<Licence> getLicences() {
        return licences;
    }
}
