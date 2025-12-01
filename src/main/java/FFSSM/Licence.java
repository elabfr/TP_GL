package FFSSM;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

public class Licence {

    @Getter @Setter
    private Plongeur possesseur;

    @Getter
    private String numero;

    @Getter @Setter
    private LocalDate delivrance;

    @Getter @Setter
    private Club club;

    public Licence(Plongeur possesseur, String numero, LocalDate delivrance, Club club) {
        this.possesseur = possesseur;
        this.numero = numero;
        this.delivrance = delivrance;
        this.club = club;
    }

    public boolean estValide(LocalDate d) {
        LocalDate fin = delivrance.plusYears(1);
        return !d.isAfter(fin);
    }
}
